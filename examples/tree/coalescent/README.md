# tree/coalescent

Template T5 (sampled tree + data). `tree/yule` with the Yule prior replaced by a constant-size
coalescent; the data, JC69 and the strict clock with its rate fixed at 1 are unchanged.

| Parameter | Prior |
| --- | --- |
| `populationSize` | LogNormal(logMean=-1, logSd=1) |
| `tree` | Coalescent(populationSize) on the 12 taxa of the alignment |

With the clock rate fixed at 1, branch lengths and the population size are in substitutions per
site. The posterior of `populationSize` is about 0.48, larger than the root height (about 0.23)
suggests: a coalescent of constant size puts most coalescences near the tips, and the primate tree
has long internal branches, so the data push the size up. A first trial with the prior median at
0.14 (logMean=-2) gave 0.44; the prior median is now 0.37, closer to the data.

There is no formula for this posterior, so BEAST X is compared with BEAST 3:

| Column | Statistic | Why |
| --- | --- | --- |
| `populationSize` | mean, variance | The only sampled parameter besides the tree |
| `tree.height` | mean, variance | Root height of the sampled tree |
| `tree.treeLength` | mean | Sum of branch lengths |
| `likelihood` | mean | Tree likelihood, averaged over trees and topologies |
| `prior` | mean | LogNormal plus coalescent density; both engines use the same constant |

The topology is not compared directly. In a 1,000,000-step trial the clade frequencies from the
two `.trees` files agreed within 0.03, about the Monte Carlo error at 900 samples, including the
uncertain position of the root.

## Mixing

A 1,000,000-step trial gives 650 to 900 effective samples out of 901 logged. 10,000,000 steps
logged every 1,000 give several thousand.

## Requirements

BEAST X needs BEAGLE for the tree likelihood. The alignment in `data/` is the one of
`fixed-tree/jc69`.
