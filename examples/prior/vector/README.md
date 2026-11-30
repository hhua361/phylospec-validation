# prior/vector

Template T2, vector priors with fixed arguments: `IID` with a real, a positive, a probability
and an integer base, and `Dirichlet`. Each element is compared with its own distribution.

| Vector | Definition | Element mean | Element variance |
| --- | --- | --- | --- |
| `xNormal` | 3 IID Normal(1, 2) | 1 | 4 |
| `xGamma` | 3 IID Gamma(shape 2, rate 3) | 2/3 | 2/9 |
| `xBeta` | 3 IID Beta(2, 5) | 2/7 | 10/392 ≈ 0.02551 |
| `xPoisson` | 3 IID Poisson(2.5) | 2.5 | 2.5 |
| `xDirichlet` | Dirichlet([1, 2, 3, 4]) | aᵢ / 10 | aᵢ (10 − aᵢ) / 1100 |

Element i of a Dirichlet(a) is Beta(aᵢ, a₀ − aᵢ) with a₀ = Σ aᵢ, which gives its mean and
variance. Unequal concentrations make the four elements differ, so a wrong element order would
show. The bases are those PhyloSpec #149 made work in BEAST X (`Probability` and
`NonNegativeInteger` were added there).

BEAST 3 logs the elements as `xNormal.1` to `xNormal.3` and BEAST X as `xNormal1` to
`xNormal3`; the manifest uses the BEAST 3 form and the comparison finds both.

What a failure would point to:

- One element wrong and the others right: the elements are not all given the base, for example
  only the first one has a prior.
- Every element with the base's mean but a smaller variance: the elements move together, for
  example one parameter shared by all of them.
- `xBeta` too narrow, or `NaN`: the moves of a parameter bounded on both sides (#159).
- `xDirichlet` elements in the wrong order, or all near 0.25: the concentration is ignored or
  applied to the wrong elements.

These checks are of each element alone, so they do not show whether the elements are
independent. The variance of `sumV` in [`prior/derived`](../derived) does, for a real base.
