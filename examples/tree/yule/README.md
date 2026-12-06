# tree/yule

Template T5 (sampled tree + data). `fixed-tree/jc69` with the fixed tree replaced by a tree sampled
under a Yule prior; the data, JC69 and the strict clock are unchanged.

| Parameter | Prior |
| --- | --- |
| `birthRate` | LogNormal(logMean=2, logSd=1) |
| `tree` | Yule(birthRate) on the 12 taxa of the alignment, from `taxa(alignment=data)` |

The clock rate is fixed at 1, so branch lengths are in substitutions per site and `birthRate` is
per substitution. Without dates or calibrations the data inform only rate times time: with both
sampled, the posterior along that ridge would be set by the priors alone and mix slowly. The
prior on `birthRate` has its median, 7.4, near the value suggested by the data (the root height
is about 0.23, and a Yule tree on 12 taxa has expected root height about 2/birthRate).

There is no formula for this posterior, so BEAST X is compared with BEAST 3:

| Column | Statistic | Why |
| --- | --- | --- |
| `birthRate` | mean, variance | The only sampled parameter besides the tree |
| `tree.height` | mean, variance | Root height of the sampled tree |
| `tree.treeLength` | mean | Sum of branch lengths |
| `likelihood` | mean | Tree likelihood, averaged over trees and topologies |
| `prior` | mean | LogNormal plus Yule density; both engines use the same constant |

The topology is not compared directly, as the comparison reads only trace columns. A difference
in it would show up in `likelihood` and the tree statistics. In a 1,000,000-step trial the clade
frequencies from the two `.trees` files also agreed: all clades within 0.015, including the
uncertain position of the root (Strepsirrhini plus Tarsius as sister to the rest in about 75% of
the samples).

In the 10,000,000-step runs of all four tree examples, BEAST X sampled the alternative root
(Lemur, Tarsius and Saimiri as a clade) less often than BEAST 3, by up to 2.8 standard errors
(batch means). A 40,000,000-step run of this example removed the gap: 0.2132 in BEAST 3 and
0.2147 in BEAST X, standard error 0.002 each (z +0.5), and the trace columns all agreed within
1.3 standard errors. The earlier gaps were noise.

## Mixing

The chain mixes quickly: a 1,000,000-step trial gives about 900 effective samples out of 901
logged, for every column. 10,000,000 steps logged every 1,000 give about 9,000.

## Requirements

BEAST X needs BEAGLE for the tree likelihood. The alignment in `data/` is the one of
`fixed-tree/jc69`.
