# prior/hierarchical

Template T1, sampled arguments: the same distributions as `prior/continuous`, `prior/discrete`
and `prior/transformed`, now with one argument sampled from a hyperprior.

When an argument is sampled, the engine must re-evaluate the distribution after every change of
that argument. This is where earlier BEAST X bugs were: values frozen at their starting value
(PhyloSpec #165) and shared draws built twice (#165). A frozen argument makes x follow the
conditional distribution at the starting value, which changes both its mean and its variance.

The marginal of each target still has a known mean and variance, from the laws of total
expectation and total variance:

E[x] = E[E[x | h]],  Var[x] = E[Var(x | h)] + Var(E[x | h])

| Target | Model | Mean | Variance |
| --- | --- | --- | --- |
| `xNormal` | Normal(mean=m, sd=2), m ~ Normal(0, 1) | 0 | 5 |
| `xLogNormal` | LogNormal(logMean=m, logSd=0.4), m ~ Normal(0.5, 0.3) | 1.86825 | 0.99135 |
| `xGamma` | Gamma(shape=k, rate=2), k ~ Gamma(10, 5) | 1 | 0.6 |
| `xExponential` | Exponential(rate=r), r ~ Gamma(6, 10) | 2 | 6 |
| `xUniform` | Uniform(0, upper=u), u ~ Uniform(2, 4) | 1.5 | 0.86111 |
| `xPoisson` | Poisson(rate=r), r ~ Gamma(6, 2) | 3 | 4.5 |
| `xBernoulli` | Bernoulli(p), p ~ Beta(2, 3) | 0.4 | 0.24 |
| `xBinomial` | Binomial(10, p), p ~ Beta(2, 3) | 4 | 6 |
| `xOffset` | Offset(Normal(0, 1), offset=o), o ~ Normal(1, 0.5) | 1 | 1.25 |

Only the targets are checked; the hyperparameters follow distributions already checked in the
other prior examples. The hyperpriors are chosen so the targets keep finite fourth moments, which
keeps their sample variances stable.

What a failure would point to:

- A variance equal to the conditional variance alone (for example 4 instead of 5 for `xNormal`):
  the argument is frozen, so the Var(E[x | h]) part is missing.
- A failure in one engine only: that engine does not follow the sampled argument for this
  distribution.

If an engine rejects one of these models at `check`, move that pair to its own example so the
rest still runs, and record the rejection.
