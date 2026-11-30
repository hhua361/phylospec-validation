# Findings

Engine problems found by this suite, with how they were confirmed and where they are fixed.

## BEAST X: operator tuning that never settles biases sampled arguments

Found by `prior/hierarchical` on 2026-11-30 (PhyloSpec `main` @ `5ec84ab8`, BEAST X 10.5.0).

**Symptom.** With BEAST X, `xGamma` (Gamma with a sampled shape) and `xExponential`
(Exponential with a sampled rate) came out 3–5 standard errors too low; BEAST 3 was correct.
The hyperparameters were also biased, although their own priors are fixed, and the pivots
x·rate ~ Exp(1) and 2x − shape (mean 0) failed, so x did not follow its sampled argument.

**Minimal reproduction.** [`findings/beastx-operator-tuning.xml`](findings/beastx-operator-tuning.xml)
is the XML PhyloSpec writes for

```
PositiveReal k ~ Gamma(shape=10.0, rate=5.0)
PositiveReal x ~ Gamma(shape=k, rate=2.0)
```

It is standard BEAST X: two `gammaDistributionModel`s, one `scaleOperator` per parameter.
The exact answer is E[x] = 1 and E[k] = 2. Run directly with BEAST X, 20M steps per run:

| Setting | Runs | Mean of x | Combined z (x) |
| --- | --- | --- | --- |
| As written (tuning on, default `log` schedule) | 3 | 0.9645 (−3.6%) | −11.0 |
| `autoOptimize="false"` on each operator (scale factor 0.75) | 7 | 1.0001 | +0.18 |
| Scale factors fixed at the tuned values (0.15, 0.25) | 8 | 0.9971 | −1.55 |
| Tuning on, `optimizationSchedule="linear"` | 7 | 0.9949 (−0.5%) | −2.51 |
| Tuning on, `optimizationSchedule="sqrt"` | 3 | 0.9920 | −2.54 |
| Random-walk operators instead of scale operators | 3 | 1.0048 | +1.47 |

`autoOptimize="false"` on the `mcmc` element has no effect; the same seed gives the same trace.

**Cause.** BEAST X tunes every adaptable operator after each step by
1/transform(count) × (acceptance − 0.234) (`MarkovChain.adaptAcceptanceProbability`). The
default transform is `log` (`OperatorSchedule.DEFAULT_TRANSFORM`), so after ten million steps
the tuning still moves by about 1/log(10⁷) ≈ 0.06 per step. Adaptive MCMC keeps the target
distribution only if the adaptation dies out; here it keeps following the recent state, which
the acceptance of a dependent parameter depends on. The model and the operators are correct:
with the tuning fixed, the same XML gives the exact answer.

**Fix.** PhyloSpec's BEAST X integration uses the `linear` schedule (1/count) in memory and in
the exported XML (`<operators id="operators" optimizationSchedule="linear">`), merged in
[CODEPhylo/phylospec#169](https://github.com/CODEPhylo/phylospec/pull/169) (`main` @ `f05ea96b`).
It removes most of the bias while keeping the tuning, which
random-walk operators need on real data. A residual of about −0.5% (z −2.5 over 7 runs) is not
explained yet; it is below what `prior/hierarchical` can detect at 10M steps. With the CLI
built from `main` @ `f05ea96b`, all 118 checks of the six passing examples pass, and the
`prior/hierarchical` pivots are within 1.5 standard errors on both engines.

**Open.** Whether the residual is real (more runs of `linear` and of fixed small scale
factors), and whether to report the `log` default to BEAST X: models built in BEAUti may use
the same schedule.
