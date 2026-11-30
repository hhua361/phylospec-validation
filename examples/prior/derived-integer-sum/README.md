# prior/derived-integer-sum

Template T2, computed value: `sum(Vector<Integer>)` of a sampled vector. The sum of 4 IID
Poisson(1.5) draws is Poisson(6), so the logged `sumC` must have mean 6 and variance 6.

| Logged value | Definition | Mean | Variance |
| --- | --- | --- | --- |
| `sumC` | sum of 4 IID Poisson(1.5) | 6 | 6 |

The script's `fileLogger` writes `output/integer-sum.log`, which the manifest names with `log =`.
BEAST 3 logs `sumC` in a column named `sum`, after its function, so the manifest maps it with
`column.beast3.sumC = sum`.

**BEAST 3 only.** BEAST X's `sum` of an integer vector (`SumIntVectorTile`) accepts only a fixed
vector and computes the sum once, so `phylospec check --engine beastx` rejects this script with
"Unsupported operation". It is kept apart from [`prior/derived`](../derived) so that that example
still runs on both engines; add `beastx` to `engines` here when BEAST X supports it.

What a failure would point to:

- A mean of 6 with a variance well below 6: the sum follows only some elements, or the elements
  are not independent.
- A constant column: the sum is computed once instead of after every proposal.
