# tree/skyline

Template T5 (sampled tree + data). `tree/coalescent` with the constant population replaced by a
skyline: `SkylineCoalescent` with three sampled sizes that change at the fixed ages 0.05 and 0.15.
The data, JC69 and the strict clock with its rate fixed at 1 are unchanged, so ages and sizes are
in substitutions per site.

| Parameter | Prior |
| --- | --- |
| `populationSizes` | IID LogNormal(logMean=-1, logSd=1), 3 elements |
| `tree` | SkylineCoalescent(populationSizes, changeTimes=[0.05, 0.15]) on the 12 taxa |

`populationSizes[1]` holds from the tips to age 0.05, `[2]` to age 0.15 and `[3]` before that, as
checked in `prior/skyline`. The change ages split the 11 coalescences of the tree about 3, 4 and 4
(mean node ages in `tree/coalescent` are 0.018 to 0.227), so the data inform every size. The
sizes fall back in time: about 0.96, 0.48 and 0.15.

There is no formula for this posterior, so BEAST X is compared with BEAST 3:

| Column | Statistic | Why |
| --- | --- | --- |
| `populationSizes.1` to `.3` | mean, variance | The sampled sizes, one per epoch |
| `tree.height` | mean, variance | Root height of the sampled tree |
| `tree.treeLength` | mean | Sum of branch lengths |
| `likelihood` | mean | Tree likelihood, averaged over trees and topologies |
| `prior` | mean | LogNormal densities plus the skyline density |

## The skyline density

`prior/skyline` checks the density with fixed sizes. With sampled sizes, an independent calculation
of the prior (three LogNormal densities plus the piecewise-constant coalescent density, from the
node ages in the `.trees` file and the sizes in the trace) equals the logged prior of both engines
within 1e-13 at samples of a 1,000,000-step trial. With the sizes in reverse order it is about 50
log units away, so each engine applies each sampled size to its own epoch.

## Mixing

BEAST 3 gives about 900 effective samples out of 901 logged per 1,000,000 steps for every
column. BEAST X gives about 900 for the tree columns but only 110 to 290 for the sizes: it moves
the whole vector with one scale operator of weight 1, which picks one element per proposal, while
most of the proposals go to the tree. 10,000,000 steps give BEAST X about 1,000 effective samples
for `populationSizes.3`, the slowest, which is enough for the checks.

The topology is not compared directly. In the trial the clade frequencies of the two `.trees`
files agreed within 0.011.

## Requirements

BEAST X needs BEAGLE for the tree likelihood. The alignment in `data/` is the one of
`fixed-tree/jc69`.
