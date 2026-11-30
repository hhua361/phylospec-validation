# prior/continuous

Template T1 (scalar prior), fixed arguments.

Seven independent continuous variables are sampled without data, so each one's samples must
follow its own distribution. Each trace column is compared with the distribution's mean and
variance, computed from the formulas in `manifest.properties`.

| Variable | Distribution | Mean | Variance |
| --- | --- | --- | --- |
| `xNormal` | Normal(mean=1, sd=2) | 1 | 4 |
| `xLogNormal` | LogNormal(logMean=0.5, logSd=0.3) | exp(μ + σ²/2) ≈ 1.7246 | (exp(σ²) − 1) exp(2μ + σ²) ≈ 0.2801 |
| `xLogNormalMean` | LogNormal(mean=2, logSd=0.4) | 2 | (exp(σ²) − 1) · 2² ≈ 0.6940 |
| `xGamma` | Gamma(shape=3, rate=2) | 1.5 | 0.75 |
| `xBeta` | Beta(alpha=2, beta=5) | 2/7 | 10/392 |
| `xExponential` | Exponential(rate=2) | 0.5 | 0.25 |
| `xUniform` | Uniform(lower=-1, upper=3) | 1 | 4/3 |

What a failure would point to:

- A wrong mean or variance in one engine: that distribution's density, or how its arguments are
  mapped (for example LogNormal's real-space `mean`).
- A variance that is too small for `xBeta` or `xUniform`: the operator of parameters bounded on
  both sides (fixed in PhyloSpec #159).
- `LOW_ESS`: the chain is too short; increase `chainLength`.

The log-normal spreads are kept small (logSd ≤ 0.4) so that their sample variances are stable.
