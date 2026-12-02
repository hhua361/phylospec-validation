# prior/yule

Template T3, tree prior: `Yule(birthRate, taxa)`, the overload conditioned on the number of
taxa, on 8 taxa with birth rate 2. The tree is sampled without data; its root age and the age
of the common ancestor of `a` and `b` are logged and compared with their exact moments.

| Logged value | Definition | Mean | Variance |
| --- | --- | --- | --- |
| `rootHeight` | `rootAge(tree)` | 0.858929 | 0.131856 |
| `abHeight` | `mrca(clade=["a", "b"], tree)` | 0.604337 | 0.148515 |

## Where the expected values come from

Both engines use the standard Yule density conditioned on the number of taxa: BEAST 3's
`YuleModel` and BEAST X's `BirthDeathGernhard08Model` with death rate 0 and sampling 1, neither
conditioned on the root. Under it, going back in time from the 8 tips:

- the time spent with k lineages is Exp(kλ), independently for k = 8, 7, ..., 2;
- each step joins a pair of lineages chosen uniformly among the C(k, 2) pairs.

So the root age is Σₖ₌₂⁸ Exp(2k), with mean Σ 1/(2k) and variance Σ 1/(2k)².

`a` and `b` join at the step from k to k − 1 lineages with probability
P(K = k) = (1 / C(k, 2)) Πⱼ₌ₖ₊₁⁸ (1 − 1 / C(j, 2)), and their common ancestor's age is then
Sₖ = Σⱼ₌ₖ⁸ Exp(2j). The mean is Σₖ P(K = k) E[Sₖ] and the second moment Σₖ P(K = k) E[Sₖ²].
Summing instead over intervals, each counted while `a` and `b` are still apart, gives the same
mean, and P(K = k) matches a simulation of 1,000,000 histories.

The birth rate is 2, not 1, so a missing or inverted rate would show.

## Column names

The script logs `rootHeight` and `abHeight` with one `fileLogger` each, because BEAST 3 does not
log values of different functions with one logger. BEAST X names the columns `rootHeight` and
`abHeight`; BEAST 3 names them after their functions, `rootAge` and `mrca`, which the manifest
maps with `column.beast3.<name>`. See [the findings](../../../reports/findings.md).

## What a failure would point to

- A wrong `rootHeight` mean that scales with the birth rate: the rate is used as 1/λ, or the
  density is conditioned differently (on the root or an origin).
- `rootHeight` right but `abHeight` wrong: the topology is not sampled uniformly, for example
  tree moves that change node ages but not which taxa are joined.
- Both too small in variance: the tree barely moves, for example too few tree operators.
