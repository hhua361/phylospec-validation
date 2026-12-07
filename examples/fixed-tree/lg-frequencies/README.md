# fixed-tree/lg-frequencies

Template T4 (fixed tree + data). `fixed-tree/lg` with given amino-acid frequencies: the LG
exchangeabilities (Le and Gascuel (2008)) with the frequencies counted in the alignment (LG+F),
passed as `baseFrequencies`:

```
Simplex aaFrequencies = [0.0524, 0.0105, ..., 0.0406]
Alignment alignment ~ PhyloCTMC(tree=tree, qMatrix=lg(baseFrequencies=aaFrequencies), branchRates=branchRates) observed as data
```

- Data: `protein.nex` from the BEAST examples, as in `fixed-tree/lg`.
- Tree: the same fixed ultrametric tree with root height 1.
- Frequencies: the same as in `fixed-tree/wag-frequencies`, the count of each amino acid in the
  alignment (2,288 residues; gaps are not counted) divided by 2,288 and rounded to 4 decimals, in
  the order A C D E F G H I K L M N P Q R S T V W Y. The rounded values sum to 1.
- `clockRate` ~ LogNormal(logMean=-1, logSd=1) is the only sampled parameter.

Checked on BEAST X:

| Column | Statistic | Expected |
| --- | --- | --- |
| `clockRate` | mean | 0.23795538 |
| `clockRate` | variance | 2.31612891e-04 |
| `likelihood` | mean | -1985.886218 |

## Expected values

As in `fixed-tree/lg`, the posterior is one-dimensional and its moments are integrated
numerically: the log-posterior, LogNormal prior plus tree log-likelihood, is evaluated at 401
points of log(clockRate) from -2.6 to -0.4, and the moments of `clockRate` and of the
log-likelihood follow by Simpson's rule. Doubling the number of points changes none of the
values in the manifest. With LG's own frequencies the same calculation gives the manifest of
`fixed-tree/lg` to every digit.

The likelihood comes from the separate pruning calculation of `fixed-tree/lg`, Q_ij = S_ij * pi_j
scaled to one expected substitution per unit time, with BEAST X's LG exchangeabilities S and the
frequencies above as pi, taken in the order A C D E F G H I K L M N P Q R S T V W Y. It
reproduces the logged likelihood of BEAST X within 4e-12 at samples of a short run.

Only BEAST X has `lg()`: PhyloSpec's BEAST 3 integration has no tile for it, and
`phylospec check --engine beast3` stops with "Unsupported operation". So BEAST X is checked
against the integration alone.

## What the check catches

- *Frequencies in another order.* PhyloSpec's documentation does not say in which order
  `baseFrequencies` lists the amino acids. Read in the PAML order A R N D C Q E G H I L K M F P
  S T W Y V, the same numbers give a `clockRate` mean of 0.22434126 and a likelihood mean of
  -2045.254283.
- *Frequencies ignored.* With LG's own frequencies the values are those of `fixed-tree/lg`:
  0.22909054 and -2019.925909.

Both are far outside the suite's tolerance of 4 standard errors.

## Requirement

The frequencies are a 20-element vector literal. Before
[PhyloSpec #176](https://github.com/CODEPhylo/phylospec/pull/176), BEAST X's type check tried every
combination of the element tiles and did not finish (see `reports/findings.md`).

## Mixing

As in `fixed-tree/lg`: a short run has nearly independent samples. The chain keeps the
template's 10,000,000 steps. BEAST X runs this alignment at about 3 minutes per million steps.
