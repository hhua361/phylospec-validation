# tree/birth-death

Template T5 (sampled tree + data). `tree/yule` with the Yule prior replaced by `BirthDeath` in its
diversification form, with both arguments sampled; every extant taxon is sampled (the default
`samplingProbability` of 1). The data, JC69 and the strict clock with its rate fixed at 1 are
unchanged, so ages and rates are in substitutions per site.

| Parameter | Prior |
| --- | --- |
| `diversificationRate` | LogNormal(logMean=2, logSd=1), as `birthRate` in `tree/yule` |
| `turnover` | LogNormal(logMean=-1.5, logSd=0.4) |
| `tree` | BirthDeath(diversificationRate, turnover) on the 12 taxa |

There is no formula for this posterior, so BEAST X is compared with BEAST 3:

| Column | Statistic | Why |
| --- | --- | --- |
| `diversificationRate`, `turnover` | mean, variance | The sampled arguments |
| `tree.height` | mean, variance | Root height of the sampled tree |
| `tree.treeLength` | mean | Sum of branch lengths |
| `likelihood` | mean | Tree likelihood, averaged over trees and topologies |

## Why the turnover prior is a LogNormal

The turnover is death rate over birth rate, so it must be below 1; at 1 or above neither engine
can compute the density (a short run with turnover 1.5 fixed fails to start on both). The core
library still declares the argument as `PositiveReal`, so a `Probability` drawn from `Beta` is
rejected by the type checker. The prior is a LogNormal with median 0.22 and about 1e-4 of its mass
above 1, the same workaround as PhyloSpec's own tests. A 1,000,000-step trial never went above
0.72 on either engine. See [the findings](../../../reports/findings.md).

With 12 taxa the data say little about the turnover, so its posterior stays close to the prior;
what it checks is that both engines pass it to the density the same way.

## The birth-death density, and why the prior is not compared

Both engines use the Gernhard (2008) density, as checked with fixed arguments in
`prior/birth-death`. With sampled arguments, an independent calculation reproduces the logged
prior of both engines at samples of a 1,000,000-step trial within 1e-13, as

prior = LogNormal densities + Σ log q(x) over the internal nodes + log ∫ q from the root age to
infinity + 12 log r + 12 log(1 − a) + c,

with q(x) = e^(−rx) / (1 − a e^(−rx))², r the diversification rate and a the turnover. The
constant c is 0 for BEAST 3 and −log(11! / 2¹¹) = −9.8777 for BEAST X: BEAST 3's
`BirthDeathGernhard08Model` uses its default tree type `unscaled`, and PhyloSpec gives BEAST X's
the type `LABELED`. The constant does not depend on the parameters or the tree, so the posteriors
are the same, but the prior and posterior columns differ by it.

## Mixing

A 1,000,000-step trial gives about 900 effective samples out of 901 logged for every column on
both engines; 10,000,000 steps give about 9,000. In the trial the clade frequencies of the two
`.trees` files agreed within 0.013.

## Requirements

BEAST X needs BEAGLE for the tree likelihood. The alignment in `data/` is the one of
`fixed-tree/jc69`.
