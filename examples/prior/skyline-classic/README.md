# prior/skyline-classic

Template T3, tree prior: `SkylineCoalescent(populationSizes, groupSizes, taxa)`, the classic
Bayesian skyline, on 8 contemporaneous taxa sampled without data. The population size is constant
within each coalescent interval and changes at coalescent events, not at fixed ages. The root
age and the age of the common ancestor of `a` and `b` are compared with their exact moments.

| Group | Coalescent intervals, counted from the tips | Population size |
| --- | --- | --- |
| 1 | the first 3 (8, 7 and 6 lineages) | 1 |
| 2 | the next 2 (5 and 4 lineages) | 4 |
| 3 | the last 2 (3 and 2 lineages) | 0.5 |

| Logged value | Definition | Mean | Variance |
| --- | --- | --- | --- |
| `rootHeight` | `rootAge(tree)` | 113/60 = 1.883333 | 157033/176400 = 0.890210 |
| `abHeight` | `mrca(clade=["a", "b"], tree)` | 37/28 = 1.321429 | 3977/3920 = 1.014541 |

The sizes are those of [`prior/skyline`](../skyline), but there they change at the ages 0.5 and
1.5; here they change after the 3rd and 5th coalescent events, wherever those fall.

## Where the expected values come from

BEAST 3 maps this form to `BayesianSkyline` and BEAST X to `BayesianSkylineLikelihood` with the
stepwise type. In both, group i covers groupSizes[i] consecutive coalescent intervals counted
from the tips, and the population size is constant within each group.

The interval with k lineages therefore has a population size N_k that does not depend on time,
so its length is Exp(C(k, 2) / N_k), independent of the other intervals:

- the root age is the sum of all 7 intervals, a sum of independent exponentials;
- `a` and `b` join at the event with k lineages with probability
  (1 / C(k, 2)) Π_{j > k} (1 − 1 / C(j, 2)), as in [`prior/coalescent`](../coalescent). The
  order of the joins does not depend on the interval lengths, so given that k, the `a`,`b` age is
  the sum of the intervals with n, ..., k lineages.

These give the moments exactly, as fractions. Two checks of the calculation:

- with the same size 1.5 in all groups, the same code gives the values of
  [`prior/coalescent`](../coalescent);
- a simulation of 400,000 genealogies that joins random pairs of lineages matches all four
  moments (|z| < 0.3).

## What a failure would point to

Each mistake moves the `rootHeight` mean by many standard errors (about 0.01 with 9,000 effective
samples):

| Mistake | `rootHeight` mean | `abHeight` mean |
| --- | --- | --- |
| none | 1.883 | 1.321 |
| groups counted from the root | 2.208 | 1.400 |
| sizes in reverse order | 2.475 | 1.571 |
| group sizes read as [2, 3, 2] | 2.083 | 1.505 |
| group sizes read as [4, 2, 1] | 2.750 | 1.814 |
| one size for all groups (1) | 1.75 | 1.0 |

The `changeTimes` form, `prior/skyline`, is a different model: a failure here alone points to the
`groupSizes` tiles, BEAST 3's `BayesianSkylineTile` or BEAST X's.
