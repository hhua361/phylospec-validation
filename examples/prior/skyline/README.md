# prior/skyline

Template T3, tree prior: `SkylineCoalescent(populationSizes, changeTimes, taxa)`, the coalescent
with a piecewise-constant population size that changes at given ages, on 8 contemporaneous taxa
sampled without data. The root age and the age of the common ancestor of `a` and `b` are
compared with their exact moments.

| Ages | Population size |
| --- | --- |
| 0 to 0.5 | 1 |
| 0.5 to 1.5 | 4 |
| over 1.5 | 0.5 |

| Logged value | Definition | Mean | Variance |
| --- | --- | --- | --- |
| `rootHeight` | `rootAge(tree)` | 1.930534 | 0.421986 |
| `abHeight` | `mrca(clade=["a", "b"], tree)` | 1.166309 | 0.815840 |

## Where the expected values come from

Both engines read `changeTimes` as the ages at which the size changes, with the last size
holding before the last change: BEAST 3 through PhyloSpec's `PiecewiseConstantPopulation`, and
BEAST X through `PiecewisePopulationModel`, to which PhyloSpec passes the widths of the epochs
(0.5 and 1). k lineages join at rate C(k, 2) / N(t).

Measured in the intensity Λ(t) = ∫₀ᵗ 1/N, the process is a coalescent with N = 1, as in
[`prior/coalescent-function`](../coalescent-function). Here Λ is piecewise linear: it reaches
0.5 at age 0.5 and 0.75 at age 1.5, and grows by 2 per unit of age after that. So an age t is
Λ⁻¹(s), where s is the root's age in a coalescent with N = 1 (a sum of Exp(C(k, 2)) for
k = 2, ..., 8) or the `a`,`b` age there (Exp(1)). The moments are integrated numerically, split
at the epoch boundaries.

Two checks of the calculation:

- with the same size in all three epochs, the same code gives the constant-size values of
  [`prior/coalescent`](../coalescent) to 13 digits;
- a simulation of 400,000 trees that draws each waiting time epoch by epoch in real time,
  without the change of time, matches all four moments (|z| < 0.4).

The sizes and ages are chosen so that both values reach into all three epochs: the root's mean
age in a coalescent with N = 1 is 1.75, which is past Λ(1.5) = 0.75, and the `a`,`b` age is
spread over all of them.

## What a failure would point to

Each mistake moves the `rootHeight` mean by many standard errors (about 0.007 with 9,000
effective samples):

| Mistake | `rootHeight` mean | `abHeight` mean |
| --- | --- | --- |
| none | 1.931 | 1.166 |
| `changeTimes` read as epoch widths (changes at 0.5 and 2) | 2.299 | 1.361 |
| sizes in reverse order | 1.795 | 0.928 |
| sizes shifted by one epoch (0.5, 1, 4) | 2.227 | 1.090 |
| one size for all epochs (1) | 1.75 | 1.0 |
