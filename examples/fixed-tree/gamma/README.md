# fixed-tree/gamma

Template T4 (fixed tree + data). `fixed-tree/jc69` with gamma rate variation across sites added:

```
Vector<Rate> siteRates ~ DiscreteGammaInv(shape=shape, numCategories=4, numSites=numSites(data))
```

passed to `PhyloCTMC` as `siteRates`. The data, tree, JC69 and strict clock are unchanged.

Sampled parameters and priors:

| Parameter | Prior |
| --- | --- |
| `clockRate` | LogNormal(logMean=-1, logSd=1) |
| `shape` | LogNormal(logMean=0, logSd=1) |

There is no formula for this posterior, so BEAST X is compared with BEAST 3:

| Column | Statistic |
| --- | --- |
| `shape` | mean, variance |
| `clockRate` | mean, variance |
| `likelihood` | mean |

`numSites(data)` gives the length of the alignment (898); `DiscreteGammaInv` requires it, so a
wrong count would fail the type check or the run.

## No invariant sites

`invariantProportion` is left at its default of 0. BEAST X 10.5 gives +I+G the wrong category
weights and mean rate (CODEPhylo/phylospec#152), so PhyloSpec rejects a sampled or non-zero
proportion on BEAST X. With 0 both engines run the plain discrete gamma model.

## Discretisation

Both engines take the four category rates as the gamma quantiles at 1/8, 3/8, 5/8 and 7/8,
scaled to mean 1, each with weight 1/4. This was checked rather than assumed: a separate pruning
calculation that discretises this way reproduces the logged likelihood of both engines within
4e-7 at samples of a short run (the remainder is the precision of the gamma quantile). The
mean-of-category discretisation of Yang (1994) gives likelihoods 3 to 5 log units away at the same
samples, so an engine that used it would fail the likelihood check.

## Shape prior

The shape has a LogNormal prior rather than BEAUti's default Exponential(mean 1): on BEAST 3,
PhyloSpec cannot yet pass a value drawn from `Exponential` to a `PositiveReal` argument such as
`shape` (see reports/findings.md). The LogNormal keeps this example about the site model.

## Mixing

The shape, clock rate and likelihood mix well: a short run gives about 9,000 effective samples per
million steps.
