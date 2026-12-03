# prior/yule-root-age

Template T3, tree prior: `Yule(birthRate, rootAge, taxa)`, the overload conditioned on the age
of the root, on 8 taxa with birth rate 2 and the root fixed at 1.5. The tree is sampled without
data, and the ages of two nested clades are compared with their exact moments.

| Logged value | Definition | Mean | Variance |
| --- | --- | --- | --- |
| `abHeight` | `mrca(clade=["a", "b"], tree)` | 0.989127 | 0.281508 |
| `abcdHeight` | `mrca(clade=["a", "b", "c", "d"], tree)` | 1.350573 | 0.100936 |

## Where the expected values come from

Both engines use the Yule density conditioned on the root: BEAST 3's `YuleModel` and BEAST X's
`BirthDeathGernhard08Model` with death rate 0, each with `conditionalOnRoot`, and both keep the
root at `rootAge`. With the root at T, every other internal node of age h contributes e^(−λh),
and the root contributes a constant. So:

- the n − 2 = 6 other node ages are 6 independent Exp(λ) draws truncated to (0, T), in
  increasing order;
- the order in which lineages join is uniform, as without the root age: going back in time, each
  step joins a pair chosen uniformly among the C(k, 2) pairs of the k lineages.

A clade's age is the age of the node where its last two lineages join. If that is the step from
k to k − 1 lineages, the node is the (n − k + 1)-th youngest: the root, at T, when k = 2, and
otherwise an order statistic of the truncated draws. Its probability follows by counting the
clade's lineages back in time: with m of them among k, the next step joins two of them with
probability C(m, 2) / C(k, 2). The moments are then Σₖ P(K = k) E[Xₖ] and Σₖ P(K = k) E[Xₖ²],
with the order statistics' moments integrated numerically.

`a` and `b` join at the root with probability 3/7 and `a` to `d` with probability 27/35, so both
values have a point mass at 1.5. The sums match a simulation of 400,000 histories (|z| < 0.8).

Rate and root age are chosen so that a mistake would show:

- the birth rate is 2: with rate 1 the `abHeight` mean would be 1.090, and with rate 4 it would
  be 0.852, both more than 15 standard errors away;
- the root age is 1.5, so λT = 3 and the truncation matters: without it the non-root draws would
  have mean 1/λ = 0.5 instead of 0.42, and could exceed the root.

## Column names

BEAST X names the columns `abHeight` and `abcdHeight`. BEAST 3 names both after their function,
`mrca`, with the suffix `_2` on the second, and here `abHeight` is `mrca_2`. In every sample of a
short run, the value in `ab.log` was at most the one in `abcd.log`, as the age of a clade inside
another must be, which confirms the mapping. See [the findings](../../../reports/findings.md).

## What a failure would point to

- Values above 1.5, or `abcdHeight` rarely at 1.5: the root is not kept at `rootAge`.
- Both means too large or too small, with the root fixed: the birth rate is used as 1/λ, or the
  node ages are not weighted by e^(−λh).
- `abHeight` wrong and `abcdHeight` right, or the reverse: the topology is not sampled uniformly.
