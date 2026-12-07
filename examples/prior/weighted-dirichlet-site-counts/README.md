# prior/weighted-dirichlet-site-counts

Template T2, vector prior: `WeightedDirichlet` with its weights given as indexed integers read
from an alignment, as in the RSV2 tutorial:

```
Alignment part[i] = subset(alignment=data, start=starts[i], end=ends[i]) for i in 1:3
PositiveInteger L[i] = numSites(part[i]) for i in 1:3
Vector<PositiveReal> r ~ WeightedDirichlet(concentration=[2.0, 3.0, 1.0], weights=L)
```

`prior/weighted-dirichlet` gives the weights as a vector literal. Here `L` is a list of three
integer scalars. BEAST 3 binds that list through a separate tile variant,
`WeightedDirichletTile.IntegerScalars`, which this example covers.

There is no likelihood: the alignment only supplies the weights. The three partitions are blocks
of sites 1–100, 101–300 and 301–898 of `primate-mtDNA.nex`, so the weights are 100, 200 and 598.
The RSV2 tutorial splits by codon position instead, which gives three nearly equal weights. Unequal
weights make a swapped or miscounted weight show in the means.

## Expected values

`WeightedDirichlet(α, w, m)` draws y ~ Dirichlet(α) and returns x[i] = m W y[i] / w[i], with
W = Σ w. Each element is a fixed multiple of a Beta(α[i], a₀ − α[i]) value, with a₀ = Σ α:

- mean c[i] α[i] / a₀;
- variance c[i]² α[i] (a₀ − α[i]) / (a₀² (a₀ + 1));
- c[i] = m W / w[i].

With α = [2, 3, 1], w = [100, 200, 598], m = 1 (the default), a₀ = 6 and W = 898:

| Column | Mean | Variance |
| --- | --- | --- |
| `r.1` | 449/150 = 2.99333 | 201601/78750 = 2.56001 |
| `r.2` | 449/200 = 2.245 | 201601/280000 = 0.720004 |
| `r.3` | 449/1794 = 0.250279 | 1008005/22529052 = 0.0447425 |

## How BEAST 3 samples it

The exported XML has the weights 100, 200 and 598, in that order, both in BEASTLabs'
`WeightedDirichlet` and in the `DeltaExchangeOperator` that moves `r` while keeping Σ w r fixed.

Checks made while writing this example, on a 2,000,000-step trial of this script:

- The logged prior equals an independent Dirichlet density of y = w r / W plus the constant
  Jacobian Σ log(w[i] / W), within 1.3e-13.
- Σ w r / W stays at 1 within 3e-14 in every sample.
- Every checked moment is within 1.6 standard errors.
- Samples 100 steps apart are close to independent.

## What the check catches

Each row is a plausible error, with the means it would give:

| Error | `r.1` | `r.2` | `r.3` |
| --- | --- | --- | --- |
| None (manifest) | 2.993 | 2.245 | 0.250 |
| Weights ignored (all equal) | 1.000 | 1.500 | 0.500 |
| Weights in reverse order | 0.501 | 2.245 | 1.497 |
| `numSites` counts site patterns (52, 113, 292) | 2.929 | 2.022 | 0.261 |
| Weighted mean taken as 3 instead of 1 | 8.980 | 6.735 | 0.751 |

The smallest of these moves, `r.2` under the pattern count, is about 80 standard errors at
100,001 samples.

**BEAST 3 only.** BEAST X has no `WeightedDirichlet` tile, so `phylospec check --engine beastx`
rejects this script with "Unsupported operation". Add `beastx` to `engines` when it has one.
