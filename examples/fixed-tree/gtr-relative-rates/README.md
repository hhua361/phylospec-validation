# fixed-tree/gtr-relative-rates

Template T4 (fixed tree + data). `fixed-tree/jc69` with `jc69()` replaced by
`gtr(relativeRates, baseFrequencies)`, the overload that takes the six exchange rates as one
simplex; the data, tree and strict clock are unchanged.

Sampled parameters and priors:

| Parameter | Prior |
| --- | --- |
| `clockRate` | LogNormal(logMean=-1, logSd=1) |
| `relativeRates` (AC, AG, AT, CG, CT, GT) | Dirichlet(1, 1, 1, 1, 1, 1) |
| `baseFrequencies` | Dirichlet(1, 1, 1, 1) |

There is no formula for this posterior, so BEAST X is compared with BEAST 3:

| Column | Statistic |
| --- | --- |
| `relativeRates.1` to `.6` (AC, AG, AT, CG, CT, GT) | mean |
| `clockRate` | mean, variance |
| `baseFrequencies.1` to `.4` (A, C, G, T) | mean |
| `likelihood` | mean |

## What this adds to fixed-tree/gtr

`fixed-tree/gtr` passes five scalar rates and a constant. Here the rates are the elements of one
sampled simplex, so each engine has to take element i of the vector as the i-th GTR rate:
BEAST 3 through `VectorElement` inputs, BEAST X through slices of one parameter (in the exported
XML, the `<rates>` parameter of `gtrModel`). All six rates are sampled, including GT; their sum is
1, which fixes the scale that `fixed-tree/gtr` fixes with `rateGT = 1`.

The order matters and is checked: a separate pruning calculation that takes the six elements in
AC, AG, AT, CG, CT, GT order reproduces the logged likelihood of both engines within 1e-10 at
samples of a short run. The same sample with the elements in reverse order gives a likelihood
about 340 log units lower, so an engine that read the vector in another order would fail the
likelihood and rate checks.

## Column names

BEAST 3 logs the simplex as `relativeRates.1` to `.6`. BEAST X logs it under the names its GTR
gives the rates, `relativeRates.rateAC` to `relativeRates.rateGT`; the manifest maps them. Those
names are BEAST X's own and confirm the order from its side.

## Mixing

Both engines move the simplex with a delta-exchange operator. A short run gives about 3,000 to
9,000 effective samples per million steps for every column, so the rates mix much faster than the
five unbounded rates of `fixed-tree/gtr`.
