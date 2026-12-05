# fixed-tree/gtr

Template T4 (fixed tree + data). `fixed-tree/jc69` with `jc69()` replaced by
`gtr(rateAC, rateAG, rateAT, rateCG, rateCT, rateGT, baseFrequencies)`; the data, tree and strict
clock are unchanged.

Sampled parameters and priors:

| Parameter | Prior |
| --- | --- |
| `clockRate` | LogNormal(logMean=-1, logSd=1) |
| `rateAC`, `rateAG`, `rateAT`, `rateCG`, `rateCT` | LogNormal(logMean=1, logSd=1.25) each, as kappa in `fixed-tree/hky` |
| `rateGT` | fixed at 1 |
| `baseFrequencies` | Dirichlet(1, 1, 1, 1) |

There is no formula for this posterior, so BEAST X is compared with BEAST 3:

| Column | Statistic |
| --- | --- |
| `rateAC` to `rateCT` | mean |
| `clockRate` | mean, variance |
| `baseFrequencies.1` to `.4` (A, C, G, T) | mean |
| `likelihood` | mean |

## Why rateGT is fixed

Both engines scale the GTR rate matrix to one expected substitution per unit time, so the
likelihood depends only on the ratios of the six rates. With all six sampled, their common scale
would be set by the prior alone, and single-rate proposals move along it slowly. Fixing `rateGT`
at 1, as BEAUti does, makes the other five rates relative to it. It also checks a constant rate
argument next to sampled ones: an engine that sampled or rescaled `rateGT` would change the
posterior of every other rate.

The scaling was checked rather than assumed: a separate pruning calculation that scales the
matrix this way reproduces the logged likelihood of both engines within 1e-10 at samples of a
short run. If one engine did not scale the matrix, its clock rate would absorb the scale of the
rates, and the clockRate checks would fail.

## Mixing

The five rates are correlated and mix slowly: a short run gives about 400 to 800 effective
samples per million steps, so 10,000,000 steps give several thousand. The frequencies, clock rate
and likelihood mix much faster.
