# fixed-tree/k80

Template T4 (fixed tree + data). `fixed-tree/jc69` with two changes: `jc69()` is replaced by
`k80(kappa)`, and the alignment is read with `fromFasta` instead of `fromNexus`. The tree and
the strict clock are unchanged.

Sampled parameters and priors:

| Parameter | Prior |
| --- | --- |
| `clockRate` | LogNormal(logMean=-1, logSd=1) |
| `kappa` | LogNormal(logMean=1, logSd=1.25), as in `fixed-tree/hky` |

There is no formula for this posterior, so BEAST X is compared with BEAST 3:

| Column | Statistic |
| --- | --- |
| `kappa`, `clockRate` | mean, variance |
| `likelihood` | mean |

K80 is HKY with all four base frequencies fixed at 0.25. `fixed-tree/hky` samples the
frequencies, so it cannot show that an engine keeps them equal; here a frequency that is not
0.25, or that is moved by an operator, changes the likelihood and the posterior of kappa.

## Data

`data/primate-mtDNA.fasta` is the matrix of `fixed-tree/jc69/data/primate-mtDNA.nex` written as
FASTA: the same 12 taxa in the same order, 898 sites, each `.` (same as the first taxon) replaced
by the first taxon's base, and gaps (`-`) kept. The NEXUS file treats gaps as missing data, and so
do both engines when they read FASTA.

The two files hold the same data: `fixed-tree/jc69` with a fixed `randomSeed` gives identical
traces with `fromNexus` and with `fromFasta`, on BEAST 3 and on BEAST X. A disagreement in this
example therefore points at K80, not at how the alignment was read.
