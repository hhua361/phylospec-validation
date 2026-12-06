# tree/tip-dates

Template T5 (sampled tree + data). `tree/coalescent` on serially sampled sequences: the tips
are dated, so the clock rate can be sampled and branch lengths are in years.

| Parameter | Prior |
| --- | --- |
| `clockRate` | LogNormal(logMean=-6, logSd=1), substitutions per site per year |
| `populationSize` | LogNormal(logMean=3, logSd=1.5), in years |
| `tree` | Coalescent(populationSize) on the 22 dated taxa |

## Data

`data/rsv2-dated.nex` holds 22 of the 129 RSV-A G-gene sequences (629 sites) of `RSV2.nex`, the
BEAST tutorial data also used by the BEAST 3 integration tests: the first sequence in file
order for each of 22 sampling years from 1956 to 2002. Each name ends in `s` and the year minus
1900 (`USALongs56`, `BE004s102`), which `fromNexus(..., date=parse(regex=".*s(\d+)$"))` reads as
the sampling date. The dates span 46 years, so tip ages run from 0 (2002) to 46 (1956).

The posterior has the clock rate at about 0.0019 per site per year and the root about 58 years
before 2002, in the mid-1940s.

## What is compared

There is no formula for this posterior, so BEAST X is compared with BEAST 3:

| Column | Statistic | Why |
| --- | --- | --- |
| `clockRate` | mean, variance | Identified only through the tip dates |
| `populationSize` | mean, variance | Coalescent size, in years |
| `tree.height` | mean, variance | Root height above the youngest tip |
| `tree.treeLength` | mean | Sum of branch lengths, in years |
| `likelihood` | mean | Tree likelihood, averaged over trees and topologies |
| `prior` | mean | LogNormal densities plus the dated coalescent density |

Two checks were made outside the comparison, at 100 samples of a short run in each engine:

- **Tip ages.** In every logged tree, each tip's height above the youngest tip equals 102 minus
  its year suffix within 1e-13. Both engines read the dates the same way, as absolute dates with
  the youngest tip at age 0. An engine that read them as ages would put 1956 at age 0 and fail.
- **Prior.** A separate calculation of the two LogNormal densities and the coalescent density
  with dated tips reproduces the logged prior of both engines within 1e-13. In that density,
  lineages enter at their sampling ages and each interval with k lineages contributes
  `-C(k,2) dt / N`.

The topology is not compared directly. In a 1,000,000-step trial the clade frequencies from the
two `.trees` files agreed within 0.03, about the Monte Carlo error at 900 samples.

## Why age() is not logged

The tip ages are read from the `.trees` files rather than logged with `age(node, tree)`. BEAST X's
default log has only sampled parameters, the prior, the likelihood and tree statistics, so a
computed value needs its own `fileLogger`. Any `fileLogger` in the script replaces the default
log in both engines, and BEAST 3's `fileLogger` cannot name `likelihood` or `tree.height`. So the
script could log the tip ages or the columns above, not both.

## Mixing

A 1,000,000-step trial gives 300 to 450 effective samples out of 901 for `clockRate`,
`populationSize` and `tree.treeLength` in BEAST X, and 650 to 900 in BEAST 3. 10,000,000 steps
logged every 1,000 give about 1,900 to 6,800 in BEAST X (fewest for `tree.treeLength`, `prior`
and `clockRate`) and 5,100 to 8,600 in BEAST 3.

## Requirements

BEAST X needs BEAGLE for the tree likelihood.
