# fixed-tree/wag-frequencies

Template T4 (fixed tree + data). `fixed-tree/wag` with given amino-acid frequencies: the WAG
exchangeabilities (Whelan and Goldman (2001)) with the frequencies counted in the alignment (WAG+F),
passed as `baseFrequencies`:

```
Simplex aaFrequencies = [0.0524, 0.0105, ..., 0.0406]
Alignment alignment ~ PhyloCTMC(tree=tree, qMatrix=wag(baseFrequencies=aaFrequencies), branchRates=branchRates) observed as data
```

- Data: `protein.nex` from the BEAST examples, as in `fixed-tree/wag`.
- Tree: the same fixed ultrametric tree with root height 1.
- Frequencies: the count of each amino acid in the alignment (2,288 residues; gaps are not
  counted) divided by 2,288 and rounded to 4 decimals, in the order
  A C D E F G H I K L M N P Q R S T V W Y. The rounded values sum to 1.
- `clockRate` ~ LogNormal(logMean=-1, logSd=1) is the only sampled parameter.

Checked on both engines:

| Column | Statistic | Expected |
| --- | --- | --- |
| `clockRate` | mean | 0.23193967 |
| `clockRate` | variance | 2.18945635e-04 |
| `likelihood` | mean | -1992.172853 |

## Expected values

As in `fixed-tree/wag`, the posterior is one-dimensional and its moments are integrated
numerically: the log-posterior, LogNormal prior plus tree log-likelihood, is evaluated at 401
points of log(clockRate) from -2.6 to -0.4, and the moments of `clockRate` and of the
log-likelihood follow by Simpson's rule. Doubling the number of points changes none of the
values in the manifest.

The likelihood comes from the separate pruning calculation of `fixed-tree/wag`, Q_ij = S_ij * pi_j
scaled to one expected substitution per unit time, with the engines' WAG exchangeabilities S
and the frequencies above as pi, taken in the order A C D E F G H I K L M N P Q R S T V W Y. It
reproduces the logged likelihood of BEAST 3 and BEAST X within 5e-12 at samples of a short run.

## What the check catches

- *Frequencies in another order.* PhyloSpec's documentation does not say in which order
  `baseFrequencies` lists the amino acids. Read in the PAML order A R N D C Q E G H I L K M F P
  S T W Y V, which some programs use for empirical models, the same numbers give a `clockRate`
  mean of 0.21924133 and a likelihood mean of -2047.316690.
- *Frequencies ignored.* With the model's own frequencies the values are those of
  `fixed-tree/wag`: 0.22630586 and -2035.401345.

Both are far outside the suite's tolerance of 4 standard errors.

## Requirement

The frequencies are a 20-element vector literal. Before
the change on PhyloSpec branch `haoyuan/beastx-list-vector-tiling`, BEAST X's type check tried every
combination of the element tiles and did not finish (see `reports/findings.md`).

## Mixing

As in `fixed-tree/wag`: a short run has nearly independent samples. The chain keeps the
template's 10,000,000 steps. BEAST X runs this alignment at about 3 minutes per million steps,
BEAST 3 at about 1.2.
