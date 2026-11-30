# prior/discrete

Template T1 (scalar prior), fixed arguments.

Six independent discrete variables are sampled without data, so each one's samples must follow
its own distribution. Each trace column is compared with the distribution's mean and variance.

| Variable | Distribution | Mean | Variance |
| --- | --- | --- | --- |
| `xDiscreteUniform` | DiscreteUniform(lower=2, upper=8) | 5 | ((8−2+1)² − 1)/12 = 4 |
| `xPoisson` | Poisson(rate=3.5) | 3.5 | 3.5 |
| `xBernoulli` | Bernoulli(p=0.3) | 0.3 | 0.21 |
| `xCategorical` | Categorical([0.2, 0.5, 0.3]) on 1, 2, 3 | 2.1 | 0.49 |
| `xBinomial` | Binomial(numTrials=10, p=0.4) | 4 | 2.4 |
| `xGeometric` | Geometric(p=0.25) | 3 | 12 |

Conventions from the core library:

- Categorical returns a PositiveInteger, so its categories are 1 to K.
- Geometric counts the failures before the first success, so its mean is (1−p)/p, not 1/p.

What a failure would point to:

- A mean off by exactly 1 for Categorical or Geometric: the engine counts from 0, or counts
  trials instead of failures.
- A wrong Categorical mean in BEAST X only: its XML writes the prior as a mixture of unit-width
  uniforms around each category (PhyloSpec #164).
- A wrong variance: the integer operators (random walk, uniform, bit flip) or their proposal ratio.

BEAST 3 logs `xBernoulli` as `true`/`false` and BEAST X as 1/0; the comparison reads both as 1/0.
