# prior/clade-calibration

Template T3, tree prior: `prior/yule` with the age of one clade calibrated. A Yule tree on 8
taxa with birth rate 2 is sampled without data, and

```
NonNegativeReal aeHeight = mrca(clade=["a", "e"], tree=tree) observed between [0.8, 1.2]
```

multiplies its density by a Uniform(0.8, 1.2) density of the age of the common ancestor of `a`
and `e`. The calibrated age and the root age are logged and compared with their exact moments.

| Logged value | Definition | Mean | Variance |
| --- | --- | --- | --- |
| `aeHeight` | `mrca(clade=["a", "e"], tree)`, calibrated | 0.965440 | 0.012431 |
| `rootHeight` | `rootAge(tree)` | 1.032783 | 0.040553 |

Without the calibration these would be 0.604337 / 0.148515 and 0.858929 / 0.131856, the values
of `prior/yule`: the calibration moves both ages up and narrows them.

BEAST 3 does not support clade calibrations, so only BEAST X runs this example.

## Where the expected values come from

The calibration keeps the Yule density on the trees whose `a`–`e` ancestor is in [0.8, 1.2] and
removes the others, so the posterior is the Yule distribution conditioned on that event.

As in `prior/yule`, going back in time from the 8 tips the time spent with k lineages is
Exp(2k), independently for k = 8, ..., 2, and each step joins a uniformly chosen pair of
lineages. The taxa are exchangeable, so `a` and `e` behave like `a` and `b` there: they join at
the step from k to k − 1 lineages with probability
p_k = (1 / C(k, 2)) Πⱼ₌ₖ₊₁⁸ (1 − 1 / C(j, 2)). Their ancestor's age is then
Sₖ = Σⱼ₌ₖ⁸ Exp(2j), whose density is a sum of exponentials (hypoexponential), and the root age
is Sₖ + Tₖ, with Tₖ = Σⱼ₌₂ᵏ⁻¹ Exp(2j) independent of Sₖ.

Each moment is therefore Σₖ p_k ∫ g(h) fₖ(h) dh over [0.8, 1.2], divided by the mass
Σₖ p_k ∫ fₖ(h) dh = 0.192880 of the interval, with g(h) = h or h² for `aeHeight` and
E[(h + Tₖ)] or E[(h + Tₖ)²] for `rootHeight`. The integrals are computed numerically (Simpson's
rule, converged to every printed digit). Two checks:

- Over [0, ∞) the same sums give the `prior/yule` values to within 1e-11.
- A simulation of Yule histories kept when the `a`–`e` age falls in [0.8, 1.2] (200,000 kept)
  agrees with every moment within about one standard error.

## Why `a` and `e`

In the default BEAST X starting tree, a balanced tree over the taxa in order, `a` and `e` are on
either side of the root at height 3, outside the calibration. BEAST X starts from the tree in
its XML, so before [PhyloSpec #175](https://github.com/CODEPhylo/phylospec/pull/175) the initial
posterior was zero and BEAST X stopped. The starting tree now makes every calibrated clade
monophyletic and starts its ancestor in the middle of its calibration (1.0 here), with an
uncalibrated root at twice that height (2.0). See [the findings](../../../reports/findings.md).

## Density check

At 1,001 samples of a short run, the logged prior minus the Yule density at birth rate 2 is the
same constant in every sample (spread 1e-14): 8 log 2, the Yule normalisation BEAST X uses, plus
log 2.5 = −log(1.2 − 0.8), the Uniform calibration density. BEAST X adds the calibration to the
prior, as for root calibrations in `tree/calibration`.

## Mixing

A 1,000,000-step trial gives about 870 effective samples out of 901 for `aeHeight` and about 900 for
`rootHeight`, with every sampled `aeHeight` in [0.8, 1.2]. 10,000,000 steps logged every 1,000
give several thousand.

## What a failure would point to

- `aeHeight` outside [0.8, 1.2], or a zero initial posterior: the calibration or the starting
  tree is wrong.
- `aeHeight` right but `rootHeight` wrong: the calibration changes more than the one age, for
  example a density that is not a plain Uniform on it.
- Both near the `prior/yule` values: the calibration is ignored.
