# prior/derived

Template T1/T2, computed values: `exp`, `log`, `sqrt` and `sum(Vector<Real>)` applied to sampled
variables. The computed values are logged (PhyloSpec #161 made them loggable in BEAST X XML),
and each one is compared with the distribution of the function of the variable.

| Logged value | Definition | Mean | Variance |
| --- | --- | --- | --- |
| `expZ` | exp(z), z ~ Normal(0.5, 0.4) | exp(0.58) ≈ 1.78604 | ≈ 0.55349 |
| `logY` | log(y), y ~ LogNormal(1, 0.5) | 1 | 0.25 |
| `sqrtW` | sqrt(w), w ~ Exponential(2) | √π / (2√2) ≈ 0.62666 | 1/2 − mean² ≈ 0.10730 |
| `sumV` | sum of 3 IID Normal(1, 2) | 3 | 12 |

Computed values are not in the default trace, so the script declares one `fileLogger` per value,
writing `output/expZ.log` to `output/sumV.log`. The manifest names all four with `log =`, and
their columns are read together.

One logger per value is needed for BEAST 3, which logs several values with one logger only when
the same function computes them: `[expZ, expY]` works, `[expZ, logY]` does not. See
[the findings](../../../reports/findings.md). The sum of a sampled integer vector is in
[`prior/derived-integer-sum`](../derived-integer-sum), because BEAST X does not support it.

BEAST 3 names each logged column after the function that computes it (`exp`, `log`, `sqrt`,
`sum`), while BEAST X uses the variable name (`expZ`, ...). The manifest maps them with
`column.beast3.<name> = <BEAST 3 column>`.

What a failure would point to:

- A column missing from one engine's trace: that engine cannot log this computed value.
- A computed value that does not follow its variable, for example a constant column: it is
  computed once instead of after every proposal.
- A wrong `sumV` variance: the IID elements are not independent, for example one element shared.
