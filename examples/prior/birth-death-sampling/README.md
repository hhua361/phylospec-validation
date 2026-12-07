# prior/birth-death-sampling

Template T3, tree prior: `BirthDeath` with sampled arguments and a sampling probability below 1,
in both forms, conditioned on the number of taxa, each on its own tree of 8 taxa sampled without
data. [`prior/birth-death`](../birth-death) fixes every argument, and
[`tree/birth-death`](../../tree/birth-death) samples the diversification form with every extant
taxon sampled; here:

| Tree | Arguments | r = λ − μ | a = μ / λ | ρ |
| --- | --- | --- | --- | --- |
| `ratesTree` | `birthRate=2, deathRate=0.5, samplingProbability=rho` | 1.5 | 0.25 | `rho` ~ Beta(2, 2) |
| `diversificationTree` | `diversificationRate=netRate, turnover=0.5, samplingProbability=0.3` | `netRate` ~ LogNormal(0, 0.3) | 0.5 | 0.3 |

| Logged value | Definition | Mean | Variance |
| --- | --- | --- | --- |
| `rho` | sampled | 0.5 | 0.05 |
| `netRate` | sampled | 1.046028 | 0.103043 |
| `ratesRoot` | `rootAge(ratesTree)` | 1.454289 | 0.392187 |
| `ratesAb` | `mrca(["a", "b"], ratesTree)` | 1.065454 | 0.438965 |
| `diversificationRoot` | `rootAge(diversificationTree)` | 2.232085 | 1.196692 |
| `diversificationAb` | `mrca(["a", "b"], diversificationTree)` | 1.619379 | 1.165995 |

## Where the expected values come from

Both engines use the Gernhard (2008) density in r, a and ρ, not conditioned on the root
(BEAST 3's and BEAST X's `BirthDeathGernhard08Model`). In BEAST 3's form, a tree with internal
node ages x₁, …, x₇ and root age T has density

(rρ)⁷ (1 − a)⁸ ∏ q(xᵢ) · e^(−rT) / (ρ + (1 − ρ − a) e^(−rT)),  q(x) = e^(−rx) / (ρ + (1 − ρ − a) e^(−rx))².

The last factor is proportional to ∫ q from T to infinity. So, with q normalised to a density on
(0, ∞) with distribution function F(x) = ρ(1 − e^(−rx)) / (ρ + (1 − ρ − a) e^(−rx)):

- the 7 node ages are the 7 youngest of 8 independent draws from F, and the root is the 7th;
- the density integrates to 1/8! for every r, a and ρ (checked numerically for several values),
  so without data the sampled arguments keep their priors;
- the order in which lineages join is uniform, so `a` and `b` join at the step from k to k − 1
  lineages with the same probability as under the Yule model, and their common ancestor is the
  (9 − k)-th youngest node.

The moments given the arguments are integrals of order statistics of F. They are then
integrated over the prior of `rho` (with ρ = s² to handle the region near 0) or of `netRate`.
Doubling the number of points changes the values by less than 1e-9.

Checks of the calculation:

- with a = 0 and ρ = 1 it gives the exact Yule root mean, and with ρ = 0.5 it gives the values of
  `prior/birth-death`;
- a simulation of 200,000 trees for each tree, drawing the arguments from their priors, matches
  the four means within 1.6 standard errors;
- in a short BEAST 3 run, the logged prior equals Beta(2, 2) + LogNormal(0, 0.3) + both Gernhard
  densities within 1e-14 at sampled states, so the sampled ρ enters the tree density.
- BEAST X logs no prior here, but its XML passes `rho` and `netRate` to the two
  `birthDeathModel`s by reference.

## What a failure would point to

| Mistake | Changed values |
| --- | --- |
| `rho` read once, at its starting value 0.5 (both engines) | `ratesRoot` mean 1.363, `ratesAb` mean 0.983 |
| sampling probability ignored in `ratesTree` (ρ = 1) | `ratesRoot` mean 1.001, `ratesAb` mean 0.692 |
| sampling probability ignored in `diversificationTree` | `diversificationRoot` mean 1.276, `diversificationAb` mean 0.861 |
| `netRate` read once, at its starting value (1 in BEAST 3) | `diversificationRoot` mean 2.134, `diversificationAb` mean 1.548; further off from BEAST X's start of 0.5 |
| a ρ- or r-dependent normalising term missing | `rho` or `netRate` away from its prior |

With about 9,000 effective samples the standard error of the `ratesRoot` mean is about 0.0066,
so each of these is many standard errors away.

## Not covered

The rates form with a sampled birth or death rate. Without data a sampled birth rate can fall
below the death rate, where both engines' densities are undefined; the diversification form
keeps r positive by construction.

## Column names and loggers

BEAST X names the columns after the variables. BEAST 3 names them after their functions,
numbering repeats; as in `prior/birth-death`, the values of `ratesTree` are `rootAge_2` and
`mrca_2`, which a short run confirmed. `rho` and `netRate` have different types, and BEAST 3
cannot log both in one list, so each has its own logger.
