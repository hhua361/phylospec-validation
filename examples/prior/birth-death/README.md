# prior/birth-death

Template T3, tree prior: both forms of `BirthDeath`, conditioned on the number of taxa, each on
its own tree of 8 taxa sampled without data. The root age of each tree and the age of the
common ancestor of `a` and `b` are compared with their exact moments.

| Tree | Arguments | r = λ − μ | a = μ / λ | ρ |
| --- | --- | --- | --- | --- |
| `ratesTree` | `birthRate=2, deathRate=0.5, samplingProbability=0.5` | 1.5 | 0.25 | 0.5 |
| `diversificationTree` | `diversificationRate=1, turnover=0.5` | 1 | 0.5 | 1 |

| Logged value | Definition | Mean | Variance |
| --- | --- | --- | --- |
| `ratesRoot` | `rootAge(ratesTree)` | 1.363473 | 0.263339 |
| `ratesAb` | `mrca(["a", "b"], ratesTree)` | 0.983022 | 0.325037 |
| `diversificationRoot` | `rootAge(diversificationTree)` | 1.219818 | 0.397619 |
| `diversificationAb` | `mrca(["a", "b"], diversificationTree)` | 0.823380 | 0.382264 |

The first tree checks the conversion of the two rates and the sampling probability, the second
the other form with its default sampling probability of 1. The two trees in one script also
check that BEAST X runs a script with several sampled trees, which needs PhyloSpec #170.

## Where the expected values come from

Both engines use the Gernhard (2008) density in r, a and ρ, not conditioned on the root: BEAST 3's
and BEAST X's `BirthDeathGernhard08Model`, the rates form converting its two rates to r and a
first. In it, each internal node of age x contributes

q(x) = e^(−rx) / (ρ + (1 − ρ − a) e^(−rx))²,

and the root also contributes the tail ∫ q from its age to infinity, the chance that the process
started above it. So:

- the root age T has density proportional to q(T) (∫ₜ^∞ q) Q(T)⁶, with Q(T) = ∫₀ᵀ q, which has
  a closed form;
- given T, the other 6 node ages are independent draws from q on (0, T), in increasing order;
- the order in which lineages join is uniform, as in [`prior/yule`](../yule).

The age of `a` and `b`'s common ancestor then follows as in
[`prior/yule-root-age`](../yule-root-age): they join at the step from k to k − 1 lineages with
the same probability as under the Yule model, and the node is the root or an order statistic of
the 6 draws. The moments are integrated numerically.

Two checks of the calculation:

- with death rate 0 and ρ = 1, the same code gives the exact Yule values of
  [`prior/yule`](../yule) to 13 digits;
- a simulation of 200,000 trees for each tree matches the four means within 1 standard error and
  the four variances within 2.

## What a failure would point to

The arguments are chosen so that each mistake moves a root mean by many standard errors (about
0.0055 for `ratesRoot` with 9,000 effective samples):

| Mistake in `ratesTree` | `ratesRoot` mean | `ratesAb` mean |
| --- | --- | --- |
| none | 1.363 | 0.983 |
| sampling probability ignored (ρ = 1) | 1.001 | 0.692 |
| death rate ignored (r = 2, a = 0) | 1.145 | 0.840 |
| birth rate used as the diversification rate (r = 2) | 1.023 | 0.737 |
| turnover ignored (a = 0) | 1.527 | 1.120 |

For `diversificationTree`, ignoring the death rate gives the Yule values with rate 1, root mean
1.718, and using birth rate 2 as r gives 0.610.

`ratesRoot` right but `ratesAb` wrong, or the same for the other tree, would point to the
topology not being sampled uniformly.

## Column names

BEAST X names the columns after the variables. BEAST 3 names them after their functions, and
the second value of a function gets the suffix `_2`; here the values of `ratesTree` are
`rootAge_2` and `mrca_2`. A short run confirmed it: their means matched `ratesTree`'s expected
values, not `diversificationTree`'s. See [the findings](../../../reports/findings.md).
