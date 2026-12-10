# fixed-tree/partitions

Template T4 (fixed tree + data). `fixed-tree/jc69` with the data split into three partitions,
one per codon position of the first coding region of the alignment (sites 2 to 457), each with
its own relative rate:

```
Alignment pos1 = subset(alignment=data, start=2, end=457, codonPosition=1)
...
Alignment alignment1 ~ PhyloCTMC(tree=tree, qMatrix=jc69(), branchRates=branchRates, rate=rate1) observed as pos1
Alignment alignment2 ~ PhyloCTMC(tree=tree, qMatrix=jc69(), branchRates=branchRates, rate=rate2) observed as pos2
Alignment alignment3 ~ PhyloCTMC(tree=tree, qMatrix=jc69(), branchRates=branchRates, rate=1.0) observed as pos3
```

The tree, JC69 and the strict clock are unchanged and shared by the three partitions.

Sampled parameters and priors:

| Parameter | Prior |
| --- | --- |
| `clockRate` | LogNormal(logMean=-1, logSd=1) |
| `rate1`, `rate2` | LogNormal(logMean=0, logSd=1) each |
| rate of `pos3` | fixed at 1 |

There is no formula for this posterior, so BEAST X is compared with BEAST 3:

| Column | Statistic |
| --- | --- |
| `clockRate` | mean, variance |
| `rate1`, `rate2` | mean, variance |
| `likelihood` (sum of the three partitions) | mean |

## Codon positions

`codonPosition` counts from site 1 of the full alignment in both engines, not from `start`. The
region starts at site 2, so `codonPosition=2` holds the first codon positions, `3` the second
and `1` the third (the nexus file's `1stpos`, `2ndpos` and `3rdpos` charsets). Each partition has
152 sites. Starting off phase makes the counting visible: an engine that counted from `start`
would give each rate to different sites, and `rate1` (third positions, about 7 times the rate of
the second positions) would move far from the other engine's value.

A separate pruning calculation of the three partitions reproduces the logged likelihood of
BEAST 3 within 1e-12 and of BEAST X within 1e-7 at samples of a short run. Counting codon
positions from `start` instead gives likelihoods at least 190 log units away. The logged prior
is the three LogNormal densities in both engines (within 1e-15).

## Why the rates are not a simplex

The `rate` argument suggests rates of `(N / n_i) * w_i` for a simplex `w`, here `3.0 * w[i]`,
which keeps the mean rate at 1. PhyloSpec's BEAST X integration cannot run that yet: it cannot
pass an element of a sampled vector (`w[1]`) to a model, nor a rate computed from sampled values
(see reports/findings.md). So the first two rates are sampled on their own, relative to the third,
whose rate is fixed at 1; the fixed `rate=1.0` also checks a constant rate argument.

## Running on BEAST X

Before PhyloSpec #178, PhyloSpec's BEAST X run did not exit when the model had more than one tree
likelihood, and this example was run with `-Dthread.count=0` in `JAVA_TOOL_OPTIONS` (see
reports/findings.md). Since #178 no extra option is needed.

## Mixing

All columns mix well: a short run gives 3,000 to 9,000 effective samples per million steps.
