# fixed-tree/hky

Template T4 (fixed tree + data). `fixed-tree/jc69` with `jc69()` replaced by
`hky(kappa, baseFrequencies)`; the data, tree and strict clock are unchanged.

Sampled parameters and priors:

| Parameter | Prior |
| --- | --- |
| `clockRate` | LogNormal(logMean=-1, logSd=1) |
| `kappa` | LogNormal(logMean=1, logSd=1.25) |
| `baseFrequencies` | Dirichlet(1, 1, 1, 1) |

There is no formula for this posterior, so BEAST X is compared with BEAST 3:

| Column | Statistic |
| --- | --- |
| `kappa`, `clockRate` | mean, variance |
| `baseFrequencies.1` to `.4` (A, C, G, T) | mean |
| `likelihood` | mean |

`fixed-tree/jc69` already showed that both engines compute the JC69 likelihood and the strict
clock correctly. A disagreement here therefore points at HKY: how kappa or the frequencies enter
the rate matrix, or how the Dirichlet simplex is sampled.

BEAST 3 logs the frequencies as `baseFrequencies.1` to `.4` and BEAST X as `baseFrequencies1` to
`4`; the comparison matches the two.
