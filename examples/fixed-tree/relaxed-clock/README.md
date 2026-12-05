# fixed-tree/relaxed-clock

Template T4 (fixed tree + data). `fixed-tree/jc69` with the strict clock replaced by an
uncorrelated relaxed clock:

```
PositiveReal rateSd ~ LogNormal(logMean=-1.0, logSd=1.0)
Vector<Rate> branchRates ~ RelaxedClock(base=LogNormal(mean=1.0, logSd=rateSd), clockRate=clockRate, tree=tree)
```

The data, tree and JC69 are unchanged.

Sampled parameters and priors:

| Parameter | Prior |
| --- | --- |
| `clockRate` | LogNormal(logMean=-1, logSd=1) |
| `rateSd` | LogNormal(logMean=-1, logSd=1) |
| branch rate categories | uniform (implicit; no prior term) |

There is no formula for this posterior, so BEAST X is compared with BEAST 3:

| Column | Statistic |
| --- | --- |
| `clockRate` | mean, variance |
| `rateSd` | mean, variance |
| `likelihood` | mean |

`rateSd` is a sampled argument of the base distribution, which `RelaxedClock` must keep live in
both engines. The base is given by its real-space mean (1) so that `clockRate` is the mean branch
rate before discretisation.

## Discretisation and branch numbering

Both engines give each of the 22 branches an integer category from 0 to 21 and take its relative
rate as the base quantile at (c + 0.5) / 22, without normalising the rates on the tree; the
branch rate is `clockRate` times that. This was checked rather than assumed: a separate pruning
calculation of this model reproduces the logged likelihood of BEAST 3 within 2e-11 and of
BEAST X within 3e-7 at samples of a short run (BEAST X's remainder is the precision of its
log-normal quantile).

The engines number the branches differently, so the logged category columns cannot be compared
one to one. BEAST 3 numbers the tips alphabetically and BEAST X in the order of the Newick string,
both followed by the internal nodes in post-order. The pruning calculation finds each numbering
from the logged likelihood; every other numbering tried is at least 30 log units away. The
categories are exchangeable a priori, so the numbering does not change the posterior of
`clockRate`, `rateSd` or the likelihood.

## Prior

Both engines log as prior only the two LogNormal densities (checked within 5e-16): the
categories add no prior term. The rate spread has a LogNormal prior rather than BEAST 1's
default Exponential: on BEAST 3, PhyloSpec cannot yet pass a value drawn from `Exponential` to a
`PositiveReal` argument (see reports/findings.md).

## Mixing

`clockRate` mixes slowly, because the overall rate is shared between it and the 22 categories:
a short run gives about 45 effective samples per million steps for `clockRate` and about 100 for
`rateSd`. The chain is therefore 30,000,000 steps, logged every 300.
