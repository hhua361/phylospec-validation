# prior/coalescent

Template T3, tree prior: `Coalescent(populationSize, taxa)`, the constant-size coalescent, on 8
contemporaneous taxa with population size 1.5. The tree is sampled without data; its root age
and the age of the common ancestor of `a` and `b` are compared with their exact moments.

| Logged value | Definition | Mean | Variance |
| --- | --- | --- | --- |
| `rootHeight` | `rootAge(tree)` | 2.625 | 2.602972 |
| `abHeight` | `mrca(clade=["a", "b"], tree)` | 1.5 | 2.25 |

## Where the expected values come from

Both engines use the standard coalescent density with a constant population size N, the
`populationSize` itself: BEAST 3's `Coalescent` with `ConstantPopulation` (whose intensity is
t / N) and BEAST X's `CoalescentLikelihood` with `ConstantPopulationModel`. Going back in time,
k lineages join at rate C(k, 2) / N, each pair equally likely.

- The root age is the sum of independent Exp(C(k, 2) / N) for k = 2, ..., 8: mean
  Σ 2N / (k(k − 1)) = 2N(1 − 1/n) = 21/8 and variance Σ (2N / (k(k − 1)))² = 204073/78400.
- `a` and `b` join at rate 1/N whatever the other lineages do, so their common ancestor's age
  is Exp with mean N: mean 1.5 and variance 2.25, for any number of taxa. Summing over the step
  at which they join, as in [`prior/yule`](../yule), gives the same, and a simulation of
  400,000 coalescent trees matches both values (|z| < 1.2).

## The population size

N is the population size in the units of the tree, with pairs coalescing at rate 1/N, in both
engines. N = 1.5 is chosen so that a factor of 2 shows: with N read as a diploid size (pairs
coalescing at rate 1/(2N)) the root mean would be 5.25, and with N halved 1.3125, against a
standard error of about 0.017.

## What a failure would point to

- Both means scaled by the same factor: the population size is used in other units, for
  example as 2N or as a rate 1/N.
- `rootHeight` right but `abHeight` wrong: the topology is not sampled uniformly.
- Both variances too small: the tree barely moves.
