# prior/exponential-markov-chain

Template T2, vector prior: `ExponentialMarkovChain(initialMean=2, numValues=3)` sampled without
data. The first value is exponential with mean 2, and each later value is exponential with the
previous value as its mean, so x[i] = 2 E₁ ⋯ Eᵢ with E₁, E₂, E₃ IID Exp(1).

| Logged value | Definition | Mean | Variance |
| --- | --- | --- | --- |
| `x.1`, `x.2`, `x.3` | the chain | 2 | not checked |
| `logX1` | `log(x[1])` | 0.115932 | 1.644934 |
| `logX2` | `log(x[2])` | −0.461284 | 3.289868 |
| `logX3` | `log(x[3])` | −1.038500 | 4.934802 |

## Where the expected values come from

Each value has mean 2, as E[x[i] | x[i−1]] = x[i−1]. On the log scale each step adds an
independent log Exp(1) term, with mean −γ (Euler's constant) and variance π²/6, so
log x[i] = log 2 + log E₁ + ⋯ + log Eᵢ has mean log 2 − iγ and variance iπ²/6.

The log values are what tie the elements together: if the elements were drawn independently,
each with mean 2, the means of `x` would still pass, but the variance of `logX3` would be π²/6
instead of 3π²/6.

## Why the variances of `x` are not checked

Var(x[i]) = (2^i − 1) · 4, so 4, 12 and 28, but x[3] has a heavy tail: E[x[3]⁴] = 24³ · 16.
Its sample variance at 9,000 samples is dominated by a few large values. In 400 simulated sets
of 9,000 independent draws, a check of the variance of `x.3` at 4 standard errors failed 2% of
the time, and in a 1,000,000-step trial the sample variance was 39. The log values carry the same
information without the tail.

## Logging

BEAST 3 never logs computed values together with sampled variables, so the script writes two
files, `chain.log` and `log-chain.log`, which the manifest names with `log =`. BEAST 3 names the
three log values after their function, `log`, `log_2` and `log_3`, so the manifest maps them with
`column.beast3`. BEAST X logs them as `logX1`, `logX2` and `logX3`. Indexing is 1-based: `x[1]`
is the first value.

## Checks made while writing this example

- The logged prior equals −log m − x[1]/m − Σ (log x[i−1] + x[i]/x[i−1]) for every sample of a
  1,000,000-step trial, within 2e-15. This is BEAST 3's `MarkovChainDistribution` with shape 1,
  that is, exponential steps.
- Each logged `log` column equals the log of the matching `x` element within 1e-15.
- The 1,000,000-step trial has ESS ≈ 900 out of 901 for every value, so 10,000,000 steps give
  about 9,000.

BEAST X has had an `ExponentialMarkovChain` tile since PhyloSpec #182, and has indexed a sampled
vector, as in `log(x=x[1])`, since #183. Before #183, `phylospec check --engine beastx` could not
tile `x[1]`, so the example ran on BEAST 3 only.

## What a failure would point to

- Means of `x` right but `logX2`, `logX3` variances too small: the values are drawn
  independently, or each step does not use the previous value as its mean.
- All means off by the same factor: `initialMean` is read as a rate.
- `logX3` with the variance expected for `logX1`, and the other way round: the chain runs from the
  last value to the first (BEAST 3's `reverse` option).
- Log variances growing by another amount per step: the steps are Gamma with a shape other than 1.
