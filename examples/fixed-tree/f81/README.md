# fixed-tree/f81

Template T4 (fixed tree + data). `fixed-tree/jc69` with two changes: `jc69()` is replaced by
`f81(baseFrequencies)`, and the fixed tree is read with `fromTree` from a file instead of
`fromNewick`. The alignment and the strict clock are unchanged.

Sampled parameters and priors:

| Parameter | Prior |
| --- | --- |
| `clockRate` | LogNormal(logMean=-1, logSd=1) |
| `baseFrequencies` | Dirichlet(1, 1, 1, 1), as in `fixed-tree/hky` |

There is no formula for this posterior, so BEAST X is compared with BEAST 3:

| Column | Statistic |
| --- | --- |
| `clockRate` | mean, variance |
| `baseFrequencies.1` to `.4` (A, C, G, T) | mean |
| `likelihood` | mean |

F81 is HKY with kappa fixed at 1. `fixed-tree/hky` samples kappa, so it cannot show that an
engine keeps it at 1; here a kappa that is not 1, or that is moved by an operator, changes the
likelihood and the posterior of the frequencies. Together with `fixed-tree/k80` (kappa sampled,
frequencies fixed) this covers both halves of HKY on their own.

BEAST 3 logs the frequencies as `baseFrequencies.1` to `.4` and BEAST X as `baseFrequencies1` to
`4`; the comparison matches the two.

## Data

`data/primate-mtDNA.nex` is the alignment of `fixed-tree/jc69`. `data/primate.newick` holds the
Newick string that `fixed-tree/jc69` passes to `fromNewick`, unchanged.

Both ways of loading the tree give the same tree: `fixed-tree/jc69` with a fixed `randomSeed`
gives identical traces with `fromNewick` and with `fromTree("data/primate.newick")`, on BEAST 3
and on BEAST X. The same holds for the tree written as a NEXUS file
(`begin trees; tree primates = ...; end;`), whose taxon names keep their underscores in both
engines. A disagreement in this example therefore points at F81, not at how the tree was read.
