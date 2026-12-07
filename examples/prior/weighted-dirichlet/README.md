# prior/weighted-dirichlet

Template T2, vector prior: `WeightedDirichlet(concentration, weights, mean)` sampled without data,
once for each form of the weights.

`WeightedDirichlet(α, w, m)` draws y ~ Dirichlet(α) and returns x[i] = m W y[i] / w[i], with
W = Σ w, so the weighted mean Σ w x / W is m. Each element is a fixed multiple of a Beta(α[i],
a₀ − α[i]) value, with a₀ = Σ α:

- mean c[i] α[i] / a₀;
- variance c[i]² α[i] (a₀ − α[i]) / (a₀² (a₀ + 1));
- c[i] = m W / w[i].

| Vector | α | Weights | m | Means | Variances |
| --- | --- | --- | --- | --- | --- |
| `rReal` | [1, 2, 3] | `Vector<PositiveReal>` [2, 1, 3] | 1 (default) | 1/2, 2, 1 | 5/28, 8/7, 1/7 |
| `rInt` | [2, 2, 1] | `Vector<PositiveInteger>` [5, 1, 2] | 2 | 32/25, 32/5, 8/5 | 256/625, 256/25, 128/75 |

The weights differ from element to element, and so do the concentrations. If the weights were
ignored or applied the wrong way round, the means would move. If the operator's proposal were not
balanced, the variances would move. The core library has one overload for each weight type, and
the two vectors cover both.

## How BEAST 3 samples it

The vector starts with every element equal to m, and BEAST 3 moves it with a
`DeltaExchangeOperator` that keeps Σ w x fixed. BEASTLabs' `WeightedDirichlet` gives the
Dirichlet density of y = w x / Σ w x plus a Jacobian that is constant on that plane.

Checks made while writing this example, on a 1,000,000-step trial of this script:

- The logged prior equals an independent Dirichlet density of y plus the Jacobian, within 4e-15.
- Σ w x / W stays at m within 4e-14 in every sample.
- Every element is within 1.5 standard errors of its mean.
- ESS is 765 to 901 out of 901, so 10,000,000 steps give several thousand.

## Limits

- **Integer-valued weights only.** BEAST 3's binding passes the weights to
  `DeltaExchangeOperator` as integers. A real weight that is not a whole number, such as 2.5, is
  rejected with "This BEAST binding requires fixed positive integer weights". `rReal` therefore
  uses whole-number real weights.
- **Fixed weights and mean.** Both must be fixed values.
- **Indexed weights.** Weights given as indexed integers, `L[i] = numSites(codon[i])` as in the
  RSV2 tutorial, go through a separate tile variant (`WeightedDirichletTile.IntegerScalars`).
  `prior/weighted-dirichlet-site-counts` covers it.

**BEAST 3 only.** BEAST X has no `WeightedDirichlet` tile, so `phylospec check --engine beastx`
rejects this script with "Unsupported operation". Add `beastx` to `engines` when it has one.

## What a failure would point to

- Means of one vector off by element: the weights are ignored, inverted, or normalised another way.
- Means right but variances off: the exchange operator's proposal is not balanced for the
  weights, or the density's Jacobian is wrong.
- All elements of `rInt` off by the factor 2: `mean` is ignored.
