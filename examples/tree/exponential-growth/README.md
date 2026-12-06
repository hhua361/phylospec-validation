# tree/exponential-growth

Template T5 (sampled tree + data). `tree/coalescent` with the constant population replaced by
`exponentialPopulationFunction`, so the coalescent takes a population function instead of a
size; the data, JC69 and the strict clock with its rate fixed at 1 are unchanged.

| Parameter | Prior |
| --- | --- |
| `populationSize` | LogNormal(logMean=-1, logSd=1) |
| `growthRate` | Normal(mean=0, sd=10) |
| `tree` | Coalescent(exponentialPopulationFunction(populationSize, growthRate)) on the 12 taxa |

The population size at time t before the present is `populationSize * exp(-growthRate * t)`.
With the clock rate fixed at 1, t and `populationSize` are in substitutions per site and
`growthRate` is per substitution per site. The posterior of `growthRate` is about 11 ± 4, well
inside its prior, and below zero in fewer than 1% of the samples. A positive rate shrinks the
population into the past, which makes coalescences near the root faster, as the long internal
branches of the primate tree favour; the present-day size rises to about 1.1 to match.

The optional `ancestralPopulationSize` argument is not used: neither engine's mapping reads it.

There is no formula for this posterior, so BEAST X is compared with BEAST 3:

| Column | Statistic | Why |
| --- | --- | --- |
| `populationSize` | mean, variance | Present-day size |
| `growthRate` | mean, variance | Growth rate; its sign convention is checked here |
| `tree.height` | mean, variance | Root height of the sampled tree |
| `tree.treeLength` | mean | Sum of branch lengths |
| `likelihood` | mean | Tree likelihood, averaged over trees and topologies |
| `prior` | mean | LogNormal, Normal and coalescent densities; both engines use the same constant |

The coalescent density was checked rather than assumed. A separate calculation integrates
1/N(t) over each coalescent interval, `(exp(r b) - exp(r a)) / (N0 r)`, and adds
`-log N(t)` at each coalescence. It reproduces the logged prior of both engines within 1e-14
at 100 samples of a short run. An engine that used the opposite sign of the growth rate would
give a different density at these rates, and its `growthRate` would also fail the comparison.

The topology is not compared directly. In a 1,000,000-step trial the clade frequencies from the
two `.trees` files agreed within 0.04, about the Monte Carlo error at 900 samples.

## Mixing

`populationSize` and `growthRate` are correlated and mix more slowly than the tree: a
1,000,000-step trial gives about 330 to 440 effective samples out of 901 in BEAST X and about
900 in BEAST 3. 10,000,000 steps logged every 1,000 give several thousand.

## Requirements

BEAST X needs BEAGLE for the tree likelihood. The alignment in `data/` is the one of
`fixed-tree/jc69`.
