# fixed-tree/gamma-invariant

Template T4 (fixed tree + data). `fixed-tree/gamma` with a proportion of invariant sites (+I+G):

```
Probability pInv ~ Beta(alpha=1.0, beta=4.0)
Vector<Rate> siteRates ~ DiscreteGammaInv(shape=1.0, numCategories=4, invariantProportion=pInv, numSites=numSites(data))
```

The data, tree, JC69 and strict clock are the same as in `fixed-tree/gamma`. The shape is fixed at 1
so that the posterior has only two dimensions.

Sampled parameters and priors:

| Parameter | Prior |
| --- | --- |
| `clockRate` | LogNormal(logMean=-1, logSd=1) |
| `pInv` | Beta(alpha=1, beta=4) |

Checked on BEAST 3:

| Column | Statistic | Expected |
| --- | --- | --- |
| `clockRate` | mean | 0.3886203645 |
| `clockRate` | variance | 3.594835507e-04 |
| `pInv` | mean | 0.1743666913 |
| `pInv` | variance | 7.489031912e-04 |
| `likelihood` | mean | -6455.532794 |

## Model

A proportion p of the sites is invariant. The other 1 - p follow the discrete gamma model of
`fixed-tree/gamma`, with the rates scaled so that the mean rate over all sites is 1:

- invariant category: rate 0, weight p;
- gamma category i of k = 4: rate q_i / ((1 - p) mean(q)), weight (1 - p) / k, where q_i is the
  gamma(1, 1) quantile at (2i + 1) / 8.

The invariant category adds p times the base frequency (1/4) to the likelihood of a constant site.
Gaps and ambiguity codes are ignored when deciding whether a site is constant. 377 of the 898 sites
are constant.

## Expected values

The posterior is integrated numerically by Simpson's rule over v = log(clockRate / (1 - p)) and p,
on a grid of 201 by 201 points for v from log 0.25 to log 0.9 and p from 0 to 0.5.

- The gamma part of the likelihood depends on clockRate and p only through clockRate / (1 - p), so
  in these coordinates it is computed once for each value of v.
- At the edges of the grid in v and at p = 0.5 the posterior is more than e^56 below its maximum.
- Grids of 101, 401 and 801 points give the same values to all digits in the manifest.
- Integrating directly over log(clockRate) and p, on a narrower grid of 121 points, agrees within
  1e-5 relative.

The likelihood comes from a separate pruning calculation of the model above with the closed-form
JC69 transition probabilities. It reproduces the logged likelihood of BEAST 3 within 2e-9 at
samples of a short run, and the logged prior within 4e-16. With p = 0 it also reproduces the logged
likelihood of `fixed-tree/gamma` within 3e-7.

## Only BEAST 3

BEAST X 10.5 gives +I+G the wrong category weights and mean rate (CODEPhylo/phylospec#152).
PhyloSpec's BEAST X integration therefore rejects a sampled or non-zero `invariantProportion`:

- `phylospec check --engine beastx` passes, because it checks types only.
- `phylospec export --engine beastx` and `run` stop with "BEAST X computes DiscreteGammaInv with a
  non-zero invariantProportion incorrectly".

So this example checks BEAST 3 against the integration alone.

## What the check catches

Each row is a plausible error, with the moments the same integration gives for it:

| Error | `clockRate` mean | `pInv` mean | `likelihood` mean |
| --- | --- | --- | --- |
| None (manifest) | 0.38862 | 0.17437 | -6455.533 |
| Constant sites never get the invariant term | 0.37940 | 0.00111 | -6474.919 |
| Gamma rates not divided by 1 - p | 0.47084 | 0.17416 | -6455.533 |
| BEAST X 10.5 weights and rates (#152) | 0.36205 | 0.64567 | -6456.285 |

Each error moves at least one checked moment far outside the suite's tolerance of 4 standard
errors. The missing invariant term and the BEAST X weights move all three; the unscaled rates move
`clockRate` only.

The first error is a real risk on BEAST 3: its tree likelihood looks for constant patterns only
when it is initialised, and only if the proportion is above 0 at that point. PhyloSpec starts `pInv`
at 0.2, its prior mean.

## Mixing

`clockRate`, `pInv` and the likelihood are close to independent at a log interval of 100 steps. The
chain keeps the template's 10,000,000 steps. BEAST 3 runs about 300,000 steps in 10 seconds.
