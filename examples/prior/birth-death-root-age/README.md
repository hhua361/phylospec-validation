# prior/birth-death-root-age

Template T3, tree prior: `BirthDeath(..., rootAge, taxa)`, both forms, conditioned on the age of
the root. It is the birth-death counterpart of `prior/yule-root-age` and
`prior/yule-sampled-root-age`. Two trees on 8 taxa are sampled without data, with the same rates
written two ways:

| Tree | Form | Root age |
| --- | --- | --- |
| `ratesTree` | `birthRate=2.0, deathRate=1.5` | fixed at 3 |
| `diversificationTree` | `diversificationRate=0.5, turnover=0.75` | `crownAge ~ LogNormal(1.0, 0.3)` |

| Logged value | Mean | Variance |
| --- | --- | --- |
| `ratesAb` | 1.848982 | 1.337919 |
| `ratesAbcd` | 2.646303 | 0.546693 |
| `crownAge`, `diversificationRoot` | 2.843399 | 0.761391 |
| `diversificationAb` | 1.753047 | 1.554349 |
| `diversificationAbcd` | 2.507464 | 1.101551 |

## Where the expected values come from

Both trees have r = birth − death = 0.5 and a = death / birth = 0.75. Every extant taxon is
sampled. Given the root at T, BEAST 3's `BirthDeathGernhard08Model` with `conditionalOnRoot`
gives each other node of age h the density q(h) ∝ e^(−rh) / (1 − a e^(−rh))². It gives the root
(n − 2) times the log of the normaliser of q on (0, T); numerically, the normaliser times that
term is 1 for any r, a, ρ and T. So, given T:

- the n − 2 = 6 other node ages are independent draws from q on (0, T);
- the order in which lineages join is uniform.

Each clade age is then an order statistic of those draws, or the root, with the probabilities of
`prior/yule-root-age`. Its moments are integrated numerically (Simpson's rule). Because the
conditioned density is normalised for every T, the sampled `crownAge` keeps its LogNormal
distribution. The clade moments given T are integrated over that LogNormal, in log T.

Cross-checks:

- With a = 0 the same code gives the `prior/yule-root-age` values to 1e-11.
- Doubling the integration grid changes no value by more than 1e-9.
- 200,000 simulated histories (T, then 6 ages by inverting the distribution of q, then a
  uniform join order) agree with every moment within 1 standard error.

The rates make the death rate matter. Reading the trees as Yule trees with birth rate 2 would
move the `ratesAb` mean from 1.849 to 1.704. Reading them as Yule trees with rate 0.5 would move
it to 2.181. Both are more than 10 standard errors away.

## Trials

1,000,000-step trials on both engines:

- `crownAge` equals the root height of `diversificationTree` in every sample;
- the `ratesTree` root stays at 3;
- in each tree, ab ≤ abcd ≤ root in every sample;
- BEAST 3's logged prior equals the LogNormal density plus the conditioned density of both trees,
  recomputed from the sampled trees, within 2e-14;
- ESS is 780 to 901 out of 901.

One BEAST 3 trial had `diversificationAb` at z = +2.65, together with a high `crownAge`; a second
trial gave −1.51, so it was noise.

## Limits

**Sampling probability 1 only.** BEAST X refuses to combine a root age with a
`samplingProbability` other than 1 ("BEAST X cannot combine rootAge with a samplingProbability
other than 1"), so both trees sample every extant taxon. BEAST 3 accepts it, and its conditioned
density stays normalised with ρ < 1, but this example keeps to what both engines run.

## Column names

BEAST X names the columns after the variables. BEAST 3 names the root age `rootAge` and the four
clade ages `mrca`, `mrca_2`, `mrca_3` and `mrca_4`. Each file holds one value, so the manifest maps
each name to the variable its file's logger logs.

## What a failure would point to

- `crownAge` off its LogNormal moments: the conditioned density is not normalised in the root
  age, or the operators that move the root age and the tree together are not balanced.
- Clade ages off in both trees by the same amount: the death rate or turnover is not used, or the
  two forms are converted wrongly.
- Clade ages right in one tree only: that form's parameters, or its binding of `rootAge`, are
  wrong.
