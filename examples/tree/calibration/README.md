# tree/calibration

Template T5 (sampled tree + data). `tree/yule` with a sampled clock rate and the root age
calibrated: without tip dates the data inform only rate times time, and the calibration sets the
time scale. Branch lengths are in millions of years.

| Parameter | Prior |
| --- | --- |
| `birthRate` | LogNormal(logMean=-3.5, logSd=1), per million years |
| `clockRate` | LogNormal(logMean=-5.5, logSd=1), substitutions per site per million years |
| `tree` | Yule(birthRate) on the 12 taxa of the alignment |
| root age | `rootAge(tree=tree) observed between [50.0, 70.0]` |

The calibration multiplies the posterior by a Uniform(50, 70) density of the root age. The data
fix the root height in substitutions per site (about 0.23), so the root age posterior is close
to the calibration itself (mean about 59, variance about 34, against 60 and 33.3 for the
Uniform), and the clock rate follows it at about 0.0038.

BEAST 3 supports only root calibrations (`RootObservedBetweenTile`), so this example does not
calibrate a clade with `mrca(...)`, which only BEAST X supports.

## What is compared

There is no formula for this posterior, so BEAST X is compared with BEAST 3:

| Column | Statistic | Why |
| --- | --- | --- |
| `clockRate` | mean, variance | Set by the calibration |
| `birthRate` | mean, variance | Yule rate, in the calibrated time scale |
| `tree.height` | mean, variance | The calibrated root age |
| `tree.treeLength` | mean | Sum of branch lengths, in millions of years |
| `posterior` | mean | Logged as `joint` by BEAST X |

`likelihood` and `prior` are not compared. BEAST 3 adds the calibration's Uniform density,
`-log(70 - 50)`, to the likelihood and BEAST X to the prior, so each column differs between
engines by that constant while their sum, the posterior, agrees. A separate calculation of the
two LogNormal densities and the Yule density reproduces BEAST 3's logged prior within 1e-12, and
BEAST X's prior minus `log 20` within 1e-13, at 100 samples of a short run; every sampled root
age was inside [50, 70]. See [the findings](../../../reports/findings.md).

The topology is not compared directly. The data and the tree prior are those of `tree/yule`;
only the time scale changes.

## Starting tree

BEAST X starts the chain from the tree in its XML as it is. Before
[PhyloSpec #174](https://github.com/CODEPhylo/phylospec/pull/174) that tree had
root height 4 whatever the calibration, so with this calibration the initial posterior was zero
and BEAST X stopped before the first step. The fix rescales the starting tree to put its root
in the middle of the calibration, at 60. BEAST 3 already started inside it.

## Mixing

A 1,000,000-step trial gives 510 to 900 effective samples out of 901 for every compared column
in both engines. 10,000,000 steps logged every 1,000 give several thousand.

## Requirements

BEAST X needs BEAGLE for the tree likelihood, and a PhyloSpec build that includes the starting
tree fix (#174). The alignment in `data/` is the one of `fixed-tree/jc69`.
