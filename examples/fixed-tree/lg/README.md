# fixed-tree/lg

Template T4 (fixed tree + data). The protein version of `fixed-tree/jc69`: the LG empirical
amino-acid model (Le and Gascuel (2008)) with its own amino-acid frequencies, on a fixed tree, with a
sampled strict clock:

```
Alignment alignment ~ PhyloCTMC(tree=tree, qMatrix=lg(), branchRates=branchRates) observed as data
```

- Data: `protein.nex` from the BEAST examples, 10 vertebrate mitochondrial protein sequences of
  234 amino acids. Gaps are missing data.
- Tree: a fixed ultrametric tree of the ten taxa with root height 1.
- `clockRate` ~ LogNormal(logMean=-1, logSd=1) is the only sampled parameter.

Checked on BEAST X:

| Column | Statistic | Expected |
| --- | --- | --- |
| `clockRate` | mean | 0.22909054 |
| `clockRate` | variance | 2.13043261e-04 |
| `likelihood` | mean | -2019.925909 |

## Expected values

With one sampled parameter the posterior is one-dimensional, so its moments are integrated
numerically rather than compared between engines. The log-posterior, LogNormal prior plus tree
log-likelihood, is evaluated at 801 points of log(clockRate) from -2.6 to -0.4 (the posterior
mode is near -1.49, and the end points carry weights below 1e-48), and the moments of
`clockRate` and of the log-likelihood follow by the trapezoid rule. Doubling the number of
points changes none of the values in the manifest.

The likelihood comes from a separate pruning calculation: Q_ij = S_ij * pi_j for the model's
exchangeabilities S and frequencies pi, scaled to one expected substitution per unit time.
It reproduces the logged likelihood of BEAST X within 3e-12 at samples of a short run, and the logged
prior is the LogNormal density.

Only BEAST X has `lg()`: PhyloSpec's BEAST 3 integration has no tile for it, and `phylospec check --engine beast3` stops with "Unsupported operation". So BEAST X is checked against the integration alone. The exchangeabilities and frequencies in the calculation are BEAST X's, so the check covers everything except the published numbers themselves.

## Mixing

A single scaled parameter mixes fast: a short run has nearly independent samples. The chain
keeps the template's 10,000,000 steps. BEAST X runs this alignment at about 3 minutes per
million steps, BEAST 3 at about 1.2.
