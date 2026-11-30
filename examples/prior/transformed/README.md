# prior/transformed

Template T1 (scalar prior), fixed arguments: distributions built from other distributions.

| Variable | Distribution | Mean | Variance |
| --- | --- | --- | --- |
| `xOffset` | Offset(base=Gamma(2, 1), offset=−1) | 1 | 2 |
| `xTruncatedTwoSided` | Truncated(Normal(0, 1), lower=−1, upper=2) | 0.22964 | 0.51976 |
| `xTruncatedLower` | Truncated(Normal(1, 2), lower=0) | 2.01832 | 1.94470 |
| `xTruncatedCauchy` | Truncated(Cauchy(0, 1), lower=−2, upper=4) | 0.25150 | 1.40287 |

The formulas are written next to each check in `manifest.properties`.

What a failure would point to:

- `xOffset`: the base density is evaluated at x instead of x − offset, or the support is still
  (0, ∞). Both change the mean.
- `xTruncatedTwoSided`, `xTruncatedLower`: the truncation is dropped, or the density is not
  renormalised over the interval. A dropped truncation gives mean 0 and variance 1 for the first,
  mean 1 and variance 4 for the second.
- `xTruncatedCauchy`: Cauchy has no mean, so it is only testable truncated. This is the only
  example of Cauchy and of Truncated with a non-Normal base. BEAST X writes it to XML as a
  `truncatedDistributionLikelihood` around a `cauchyPrior`.
- A variance too small for the two-sided truncations: the operator of parameters bounded on both
  sides (PhyloSpec #159).
