# prior/yule-sampled-root-age

Template T3, tree prior: `prior/yule-root-age` with the root age sampled instead of fixed.

```
PositiveReal crownAge ~ LogNormal(logMean=0.4, logSd=0.3)
Tree tree ~ Yule(birthRate=2.0, rootAge=crownAge, taxa=taxa)
```

The tree has 8 taxa and is sampled without data. The sampled root age, the root height of the
tree and the ages of two nested clades are compared with their exact moments.

| Logged value | Definition | Mean | Variance |
| --- | --- | --- | --- |
| `crownAge` | the sampled root age | 1.560490 | 0.229327 |
| `rootHeight` | `rootAge(tree)` | 1.560490 | 0.229327 |
| `abHeight` | `mrca(clade=["a", "b"], tree)` | 1.009272 | 0.418611 |
| `abcdHeight` | `mrca(clade=["a", "b", "c", "d"], tree)` | 1.394266 | 0.301799 |

## Where the expected values come from

Given the root age T, both engines use the Yule density conditioned on the root, as in
`prior/yule-root-age`. In BEAST 3's `YuleModel` with `conditionalOnRoot`:

- each non-root node of age h contributes e^(−λh);
- the root contributes (n − 2) log(λ / (1 − e^(−λT))).

Together this is the density of n − 2 = 6 independent Exp(λ) ages truncated to (0, T),
normalised for every T. So:

- **Root age.** The conditioned Yule density adds nothing that depends on T, so `crownAge` keeps
  its LogNormal(0.4, 0.3) distribution, and the root height equals it.
- **Clade ages.** Given T, each clade age has the mixture of order statistics derived in
  `prior/yule-root-age`. Its first two moments, as functions of T, are integrated against the
  LogNormal density of T with Simpson's rule in log T, converged to 1e-11.

Two cross-checks:

- At T = 1.5 the same code gives the `prior/yule-root-age` values to 1e-11.
- 200,000 simulated histories (T, then 6 truncated exponential ages, then a uniform join order)
  agree with every moment within 1.5 standard errors.

If the conditioned density were not normalised in T (only the e^(−λh) terms, say), the root age
would be weighted by ((1 − e^(−λT)) / λ)⁶, which tilts it towards older roots, and `crownAge`
would fail first.

## How the engines keep the root at `crownAge`

Since PhyloSpec #163, a sampled `rootAge` is the root height of the tree in both engines, and
proposals that move one move the other. In 1,000,000-step trials on both engines:

- `crownAge` and `rootAge(tree)` are equal in every sample;
- `abHeight` ≤ `abcdHeight` ≤ the root in every sample;
- BEAST 3's logged prior equals the LogNormal density plus the conditioned Yule density
  recomputed from the sampled trees, within 1e-14;
- every value is within 1.1 standard errors of its expected mean;
- ESS is 840 to 901 out of 901, so 10,000,000 steps give several thousand.

## Column names

BEAST X names the columns after the variables. BEAST 3 names computed values after their
function: `rootAge` for `rootHeight`, and `mrca_2` and `mrca` for `abHeight` and `abcdHeight`,
as in `prior/yule-root-age`. In every sample the value in `ab.log` is at most the one in
`abcd.log`, which confirms this mapping.

## What a failure would point to

- `crownAge` off its LogNormal moments: the conditioned Yule density is not normalised in the
  root age, or the operators that move the root age and the tree together are not balanced.
- `crownAge` right but `rootHeight` different: the tree root is not bound to `crownAge`.
- Root right but clade ages wrong: the same causes as in `prior/yule-root-age`.
