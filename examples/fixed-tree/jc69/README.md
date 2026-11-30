# fixed-tree/jc69

Template T4 (fixed tree + data). The baseline of all fixed-tree examples.

The primate mtDNA alignment (12 taxa, 898 sites) is analysed on a fixed ultrametric tree with
root height 1.0, under JC69 and a strict clock. The only sampled parameter is the clock rate,
with prior LogNormal(logMean=-1, logSd=1).

There is no formula for this posterior, so BEAST X is compared with BEAST 3:

| Column | Statistic | Why |
| --- | --- | --- |
| `clockRate` | mean, variance | The posterior of the only sampled parameter |
| `likelihood` | mean | The tree likelihood is the same function of `clockRate` in both engines |

`posterior` and `prior` are not compared: they can differ by a constant between engines.

Fixing the tree removes the hardest part of MCMC, moving the topology. The chain mixes quickly,
and a disagreement points at JC69, the strict clock or the tree likelihood itself.

The other fixed-tree examples change one part of this script: `fixed-tree/hky` replaces `jc69()`,
`fixed-tree/gamma` adds site rates, `fixed-tree/relaxed-clock` replaces the strict clock.

## Requirements

BEAST X needs BEAGLE for the tree likelihood. Use the CLI built with the `cli-dist-macos-arm64`
profile, which bundles it. The alignment is in `data/`, copied from the PhyloSpec CLI examples.
