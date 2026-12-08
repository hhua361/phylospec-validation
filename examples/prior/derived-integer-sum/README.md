# prior/derived-integer-sum

Template T2, computed value: `sum(Vector<Integer>)` of a sampled vector. The sum of 4 IID
Poisson(1.5) draws is Poisson(6), so the logged `sumC` must have mean 6 and variance 6.

| Logged value | Definition | Mean | Variance |
| --- | --- | --- | --- |
| `sumC` | sum of 4 IID Poisson(1.5) | 6 | 6 |

The script's `fileLogger` writes `output/integer-sum.log`, which the manifest names with `log =`.
BEAST 3 logs `sumC` in a column named `sum`, after its function, so the manifest maps it with
`column.beast3.sumC = sum`. BEAST X logs it as `sumC`.

BEAST X has summed a sampled integer vector since PhyloSpec #180; before that it accepted only a
fixed vector. The example is kept apart from [`prior/derived`](../derived), which ran on both
engines before then.

What a failure would point to:

- A mean of 6 with a variance well below 6: the sum follows only some elements, or the elements
  are not independent.
- A constant column: the sum is computed once instead of after every proposal.
