# prior/coalescent-function

Template T3, tree prior: `Coalescent(populationSize, taxa)` with the population size given as a
population function, on two trees of 8 contemporaneous taxa sampled without data. The root age
of each tree and the age of the common ancestor of `a` and `b` are compared with their exact
moments.

| Tree | Population size N(t), t back in time |
| --- | --- |
| `constantTree` | `constantPopulationFunction(populationSize=1.5)`: 1.5 |
| `exponentialTree` | `exponentialPopulationFunction(populationSize=2, growthRate=1)`: 2 e^(−t) |

| Logged value | Definition | Mean | Variance |
| --- | --- | --- | --- |
| `constantRoot` | `rootAge(constantTree)` | 2.625 | 2.602972 |
| `constantAb` | `mrca(["a", "b"], constantTree)` | 1.5 | 2.25 |
| `exponentialRoot` | `rootAge(exponentialTree)` | 1.407097 | 0.186323 |
| `exponentialAb` | `mrca(["a", "b"], exponentialTree)` | 0.922911 | 0.329628 |

`constantTree` is the process of [`prior/coalescent`](../coalescent), through the other form of
`Coalescent`: BEAST 3's `CoalescentTile` and BEAST X's `CoalescentPopulationFunctionTile`
instead of the constant-size tiles. `exponentialTree` checks `exponentialPopulationFunction`,
whose growth changes every age.

## Where the expected values come from

Both engines use the coalescent density for a population function N(t): k lineages join at
rate C(k, 2) / N(t). For `exponentialPopulationFunction` both take N(t) = N₀ e^(−gt), with t
back in time and g the growth rate (BEAST 3's `ExponentialGrowth`, BEAST X's
`ExponentialGrowthModel` parameterised by the growth rate).

Measured in the intensity Λ(t) = ∫₀ᵗ 1/N, the process is a coalescent with N = 1. So an age t
is Λ⁻¹(s) for the age s it would have there:

- constant N: t = N s, which gives the moments of [`prior/coalescent`](../coalescent);
- exponential: Λ(t) = (e^(gt) − 1) / (g N₀), so t = log(1 + g N₀ s) / g.

With N = 1, the root's s is the sum of Exp(C(k, 2)) for k = 2, ..., 8, and the `a`,`b` age s is
Exp(1). The moments of log(1 + g N₀ s) / g are integrated numerically over these densities. The
same code gives the constant-size values to 13 digits, and a simulation of 400,000 trees
matches the exponential ones (|z| < 0.8).

## What a failure would point to

The arguments are chosen so that each mistake moves `exponentialRoot` by many standard errors
(about 0.0045 with 9,000 effective samples):

| Mistake | `exponentialRoot` mean | `exponentialAb` mean |
| --- | --- | --- |
| none | 1.407 | 0.923 |
| growth ignored (constant N = 2) | 3.5 | 2.0 |
| growth rate halved (g = 0.5) | 1.895 | 1.193 |
| growth rate doubled (g = 2) | 0.977 | 0.670 |

A growth rate with the wrong sign makes the population grow back in time; its total intensity
is then finite (1 / (g N₀) = 0.5), so lineages may never join and the ages have no proper
distribution.

- `constantTree` right but `exponentialTree` wrong: `exponentialPopulationFunction` is mapped
  wrongly.
- Both trees wrong, while `prior/coalescent` passes: the population-function form of
  `Coalescent` differs from the constant-size one.

## Column names

BEAST X names the columns after the variables. BEAST 3 names them after their functions, and
the second value of a function gets the suffix `_2`; here the values of `constantTree` are
`rootAge_2` and `mrca_2`. A short run confirmed it: their means matched `constantTree`'s
expected values, not `exponentialTree`'s. See [the findings](../../../reports/findings.md).
