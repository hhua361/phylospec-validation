# Validation report

Generated on 2026-12-10 with:

```text
PhyloSpec BEAST 3 integration 0.0.1-SNAPSHOT
BEAST runtime v2.8.0 beta7
```

## Coverage

| Generator | Examples | Status |
| --- | --- | --- |
| Bernoulli | prior/discrete, prior/hierarchical | PASS |
| Beta | fixed-tree/gamma-invariant, prior/birth-death-sampling, prior/continuous, prior/hierarchical, prior/vector | PASS |
| Binomial | prior/discrete, prior/hierarchical | PASS |
| BirthDeath | prior/birth-death, prior/birth-death-root-age, prior/birth-death-sampling, tree/birth-death | PASS |
| Categorical | prior/discrete | PASS |
| Cauchy | prior/transformed | PASS |
| Coalescent | prior/coalescent, prior/coalescent-function, prior/tip-ages, tree/coalescent, tree/exponential-growth, tree/tip-dates | PASS |
| Dirichlet | fixed-tree/f81, fixed-tree/gtr, fixed-tree/gtr-relative-rates, fixed-tree/hky, prior/vector | PASS |
| DiscreteGammaInv | fixed-tree/gamma, fixed-tree/gamma-invariant | PASS |
| DiscreteUniform | prior/discrete | PASS |
| Exponential | prior/continuous, prior/hierarchical | PASS |
| ExponentialMarkovChain | prior/exponential-markov-chain | PASS |
| Gamma | prior/continuous, prior/hierarchical, prior/transformed, prior/vector | PASS |
| Geometric | prior/discrete | PASS |
| IID | prior/derived, prior/derived-integer-sum, prior/vector, tree/skyline | PASS |
| LogNormal | prior/birth-death-root-age, prior/birth-death-sampling, prior/log-base, prior/yule-sampled-root-age | PASS |
| LogNormal(logMean) | prior/continuous, prior/hierarchical | PASS |
| LogNormal(mean) | fixed-tree/relaxed-clock, prior/continuous | PASS |
| Normal | prior/continuous, prior/hierarchical, prior/transformed, prior/vector | PASS |
| Offset | prior/hierarchical, prior/transformed | PASS |
| PhyloCTMC | fixed-tree/f81, fixed-tree/gamma, fixed-tree/gamma-invariant, fixed-tree/gtr, fixed-tree/gtr-relative-rates, fixed-tree/hky, fixed-tree/jc69, fixed-tree/jtt, fixed-tree/jtt-frequencies, fixed-tree/k80, fixed-tree/lg, fixed-tree/lg-frequencies, fixed-tree/partitions, fixed-tree/relaxed-clock, fixed-tree/wag, fixed-tree/wag-frequencies, tree/birth-death, tree/calibration, tree/coalescent, tree/exponential-growth, tree/skyline, tree/tip-dates, tree/yule | PASS |
| Poisson | prior/discrete, prior/hierarchical, prior/vector | PASS |
| RelaxedClock | fixed-tree/relaxed-clock | PASS |
| SkylineCoalescent | prior/skyline, prior/skyline-classic, tree/skyline | PASS |
| StrictClock | fixed-tree/f81, fixed-tree/gamma, fixed-tree/gamma-invariant, fixed-tree/gtr, fixed-tree/gtr-relative-rates, fixed-tree/hky, fixed-tree/jc69, fixed-tree/jtt, fixed-tree/jtt-frequencies, fixed-tree/k80, fixed-tree/lg, fixed-tree/lg-frequencies, fixed-tree/partitions, fixed-tree/wag, fixed-tree/wag-frequencies, tree/birth-death, tree/calibration, tree/coalescent, tree/exponential-growth, tree/skyline, tree/tip-dates, tree/yule | PASS |
| Truncated | prior/transformed | PASS |
| Uniform | prior/continuous, prior/hierarchical | PASS |
| WeightedDirichlet | prior/weighted-dirichlet, prior/weighted-dirichlet-site-counts | PASS |
| Yule | prior/clade-calibration, prior/yule, prior/yule-root-age, prior/yule-sampled-root-age, tree/calibration, tree/yule | PASS |
| age | prior/tip-ages | PASS |
| constantPopulationFunction | prior/coalescent-function | PASS |
| exp | prior/derived | PASS |
| exponentialPopulationFunction | prior/coalescent-function, tree/exponential-growth | PASS |
| f81 | fixed-tree/f81 | PASS |
| fromFasta | fixed-tree/k80, prior/tip-ages | PASS |
| fromNewick | fixed-tree/gamma, fixed-tree/gamma-invariant, fixed-tree/gtr, fixed-tree/gtr-relative-rates, fixed-tree/hky, fixed-tree/jc69, fixed-tree/jtt, fixed-tree/jtt-frequencies, fixed-tree/k80, fixed-tree/lg, fixed-tree/lg-frequencies, fixed-tree/partitions, fixed-tree/relaxed-clock, fixed-tree/wag, fixed-tree/wag-frequencies | PASS |
| fromNexus | fixed-tree/f81, fixed-tree/gamma, fixed-tree/gamma-invariant, fixed-tree/gtr, fixed-tree/gtr-relative-rates, fixed-tree/hky, fixed-tree/jc69, fixed-tree/jtt, fixed-tree/jtt-frequencies, fixed-tree/lg, fixed-tree/lg-frequencies, fixed-tree/partitions, fixed-tree/relaxed-clock, fixed-tree/wag, fixed-tree/wag-frequencies, prior/weighted-dirichlet-site-counts, tree/birth-death, tree/calibration, tree/coalescent, tree/exponential-growth, tree/skyline, tree/tip-dates, tree/yule | PASS |
| fromTree | fixed-tree/f81 | PASS |
| gtr | fixed-tree/gtr, fixed-tree/gtr-relative-rates | PASS |
| hky | fixed-tree/hky | PASS |
| jc69 | fixed-tree/gamma, fixed-tree/gamma-invariant, fixed-tree/jc69, fixed-tree/partitions, fixed-tree/relaxed-clock, tree/birth-death, tree/calibration, tree/coalescent, tree/exponential-growth, tree/skyline, tree/tip-dates, tree/yule | PASS |
| jtt | fixed-tree/jtt, fixed-tree/jtt-frequencies | PASS |
| k80 | fixed-tree/k80 | PASS |
| lg | fixed-tree/lg, fixed-tree/lg-frequencies | PASS |
| log | prior/derived, prior/exponential-markov-chain, prior/log-base | PASS |
| mrca | prior/birth-death, prior/birth-death-root-age, prior/birth-death-sampling, prior/clade-calibration, prior/coalescent, prior/coalescent-function, prior/skyline, prior/skyline-classic, prior/yule, prior/yule-root-age, prior/yule-sampled-root-age | PASS |
| numSites | fixed-tree/gamma, fixed-tree/gamma-invariant, prior/weighted-dirichlet-site-counts | PASS |
| repeat | fixed-tree/f81, fixed-tree/gtr, fixed-tree/gtr-relative-rates, fixed-tree/hky | PASS |
| rootAge | prior/birth-death, prior/birth-death-root-age, prior/birth-death-sampling, prior/clade-calibration, prior/coalescent, prior/coalescent-function, prior/skyline, prior/skyline-classic, prior/yule, prior/yule-sampled-root-age, tree/calibration | PASS |
| sqrt | prior/derived | PASS |
| subset | fixed-tree/partitions, prior/weighted-dirichlet-site-counts | PASS |
| sum(Vector<Integer>) | prior/derived-integer-sum | PASS |
| sum(Vector<Real>) | prior/derived | PASS |
| taxa | prior/tip-ages, tree/birth-death, tree/calibration, tree/coalescent, tree/exponential-growth, tree/skyline, tree/tip-dates, tree/yule | PASS |
| taxon | prior/birth-death, prior/birth-death-root-age, prior/birth-death-sampling, prior/clade-calibration, prior/coalescent, prior/coalescent-function, prior/skyline, prior/skyline-classic, prior/yule, prior/yule-root-age, prior/yule-sampled-root-age | PASS |
| wag | fixed-tree/wag, fixed-tree/wag-frequencies | PASS |

## Checks

| Example | Column | Statistic | Engine | Compared with | Status | Detail |
| --- | --- | --- | --- | --- | --- | --- |
| fixed-tree/f81 | baseFrequencies.1 | mean | beastx | beast3 | PASS | 0.271590 ± 3.3e-05 (ESS 89685) vs 0.271652 ± 3.3e-05 (ESS 89273) |
| fixed-tree/f81 | baseFrequencies.2 | mean | beastx | beast3 | PASS | 0.299923 ± 3.5e-05 (ESS 86562) vs 0.299877 ± 3.5e-05 (ESS 89087) |
| fixed-tree/f81 | baseFrequencies.3 | mean | beastx | beast3 | PASS | 0.111682 ± 2.2e-05 (ESS 89138) vs 0.111631 ± 2.2e-05 (ESS 90803) |
| fixed-tree/f81 | baseFrequencies.4 | mean | beastx | beast3 | PASS | 0.316805 ± 3.5e-05 (ESS 87018) vs 0.316840 ± 3.4e-05 (ESS 90289) |
| fixed-tree/f81 | clockRate | mean | beastx | beast3 | PASS | 0.329379 ± 3.3e-05 (ESS 90399) vs 0.329407 ± 3.3e-05 (ESS 90079) |
| fixed-tree/f81 | clockRate | variance | beastx | beast3 | PASS | 9.91653e-05 ± 4.7e-07 (ESS 89593) vs 9.92041e-05 ± 4.7e-07 (ESS 88343) |
| fixed-tree/f81 | likelihood | mean | beastx | beast3 | PASS | -6509.71 ± 0.0048 (ESS 85506) vs -6509.71 ± 0.0047 (ESS 88353) |
| fixed-tree/gamma-invariant | clockRate | mean | beast3 | expected 0.3886203645 | PASS | 0.388657 ± 6.4e-05 (ESS 87315) |
| fixed-tree/gamma-invariant | clockRate | variance | beast3 | expected 3.594835507E-4 | PASS | 0.000358469 ± 1.7e-06 (ESS 90009) |
| fixed-tree/gamma-invariant | likelihood | mean | beast3 | expected -6455.532794 | PASS | -6455.53 ± 0.0033 (ESS 90449) |
| fixed-tree/gamma-invariant | pInv | mean | beast3 | expected 0.1743666913 | PASS | 0.174190 ± 9.1e-05 (ESS 88952) |
| fixed-tree/gamma-invariant | pInv | variance | beast3 | expected 7.489031912E-4 | PASS | 0.000743496 ± 3.6e-06 (ESS 88404) |
| fixed-tree/gamma | clockRate | mean | beastx | beast3 | PASS | 0.386417 ± 6.4e-05 (ESS 89700) vs 0.386380 ± 6.4e-05 (ESS 88561) |
| fixed-tree/gamma | clockRate | variance | beastx | beast3 | PASS | 0.000362527 ± 1.7e-06 (ESS 90317) vs 0.000364839 ± 1.7e-06 (ESS 90666) |
| fixed-tree/gamma | likelihood | mean | beastx | beast3 | PASS | -6456.11 ± 0.0033 (ESS 90488) vs -6456.11 ± 0.0033 (ESS 91010) |
| fixed-tree/gamma | shape | mean | beastx | beast3 | PASS | 0.583278 ± 0.00017 (ESS 89800) vs 0.583302 ± 0.00017 (ESS 89779) |
| fixed-tree/gamma | shape | variance | beastx | beast3 | PASS | 0.00248638 ± 1.2e-05 (ESS 89999) vs 0.00248205 ± 1.2e-05 (ESS 89898) |
| fixed-tree/gtr-relative-rates | baseFrequencies.1 | mean | beastx | beast3 | PASS | 0.312875 ± 4.7e-05 (ESS 66117) vs 0.312808 ± 4.4e-05 (ESS 73445) |
| fixed-tree/gtr-relative-rates | baseFrequencies.2 | mean | beastx | beast3 | PASS | 0.268841 ± 4.0e-05 (ESS 63952) vs 0.268852 ± 3.7e-05 (ESS 72907) |
| fixed-tree/gtr-relative-rates | baseFrequencies.3 | mean | beastx | beast3 | PASS | 0.130221 ± 4.1e-05 (ESS 48120) vs 0.130164 ± 3.9e-05 (ESS 55074) |
| fixed-tree/gtr-relative-rates | baseFrequencies.4 | mean | beastx | beast3 | PASS | 0.288063 ± 4.8e-05 (ESS 54833) vs 0.288176 ± 4.5e-05 (ESS 62696) |
| fixed-tree/gtr-relative-rates | clockRate | mean | beastx | beast3 | PASS | 0.349840 ± 4.0e-05 (ESS 82790) vs 0.349806 ± 3.8e-05 (ESS 88064) |
| fixed-tree/gtr-relative-rates | clockRate | variance | beastx | beast3 | PASS | 0.000129723 ± 6.2e-07 (ESS 89110) vs 0.000129897 ± 6.2e-07 (ESS 88596) |
| fixed-tree/gtr-relative-rates | likelihood | mean | beastx | beast3 | PASS | -6146.06 ± 0.0082 (ESS 65126) vs -6146.05 ± 0.0076 (ESS 76296) |
| fixed-tree/gtr-relative-rates | relativeRates.1 | mean | beastx | beast3 | PASS | 0.127126 ± 4.1e-05 (ESS 62317) vs 0.127170 ± 3.7e-05 (ESS 77254) |
| fixed-tree/gtr-relative-rates | relativeRates.2 | mean | beastx | beast3 | PASS | 0.303635 ± 0.00012 (ESS 31583) vs 0.303969 ± 0.00011 (ESS 33967) |
| fixed-tree/gtr-relative-rates | relativeRates.3 | mean | beastx | beast3 | PASS | 0.0673034 ± 3.0e-05 (ESS 67453) vs 0.0672624 ± 2.7e-05 (ESS 83842) |
| fixed-tree/gtr-relative-rates | relativeRates.4 | mean | beastx | beast3 | PASS | 0.0447373 ± 3.9e-05 (ESS 67926) vs 0.0447637 ± 3.5e-05 (ESS 81625) |
| fixed-tree/gtr-relative-rates | relativeRates.5 | mean | beastx | beast3 | PASS | 0.446841 ± 0.00011 (ESS 31086) vs 0.446475 ± 0.00011 (ESS 34211) |
| fixed-tree/gtr-relative-rates | relativeRates.6 | mean | beastx | beast3 | PASS | 0.0103567 ± 2.3e-05 (ESS 62728) vs 0.0103601 ± 2.0e-05 (ESS 85034) |
| fixed-tree/gtr | baseFrequencies.1 | mean | beastx | beast3 | PASS | 0.313521 ± 5.7e-05 (ESS 43916) vs 0.313514 ± 4.9e-05 (ESS 60002) |
| fixed-tree/gtr | baseFrequencies.2 | mean | beastx | beast3 | PASS | 0.269106 ± 4.7e-05 (ESS 45983) vs 0.268989 ± 3.9e-05 (ESS 67799) |
| fixed-tree/gtr | baseFrequencies.3 | mean | beastx | beast3 | PASS | 0.129657 ± 4.6e-05 (ESS 38284) vs 0.129773 ± 3.5e-05 (ESS 64377) |
| fixed-tree/gtr | baseFrequencies.4 | mean | beastx | beast3 | PASS | 0.287716 ± 5.4e-05 (ESS 41566) vs 0.287724 ± 4.5e-05 (ESS 61709) |
| fixed-tree/gtr | clockRate | mean | beastx | beast3 | PASS | 0.349976 ± 4.1e-05 (ESS 76733) vs 0.349966 ± 3.9e-05 (ESS 85450) |
| fixed-tree/gtr | clockRate | variance | beastx | beast3 | PASS | 0.000130182 ± 6.4e-07 (ESS 83749) vs 0.000129108 ± 6.2e-07 (ESS 88159) |
| fixed-tree/gtr | likelihood | mean | beastx | beast3 | PASS | -6146.86 ± 0.019 (ESS 13995) vs -6146.82 ± 0.015 (ESS 22046) |
| fixed-tree/gtr | rateAC | mean | beastx | beast3 | PASS | 7.68148 ± 0.048 (ESS 3128) vs 7.75441 ± 0.037 (ESS 5445) |
| fixed-tree/gtr | rateAG | mean | beastx | beast3 | PASS | 18.3756 ± 0.11 (ESS 3139) vs 18.5373 ± 0.087 (ESS 5442) |
| fixed-tree/gtr | rateAT | mean | beastx | beast3 | PASS | 3.99639 ± 0.026 (ESS 3276) vs 4.03469 ± 0.019 (ESS 5779) |
| fixed-tree/gtr | rateCG | mean | beastx | beast3 | PASS | 2.52571 ± 0.017 (ESS 4364) vs 2.55227 ± 0.013 (ESS 7608) |
| fixed-tree/gtr | rateCT | mean | beastx | beast3 | PASS | 27.0845 ± 0.17 (ESS 3042) vs 27.3460 ± 0.13 (ESS 5347) |
| fixed-tree/hky | baseFrequencies.1 | mean | beastx | beast3 | PASS | 0.316703 ± 3.9e-05 (ESS 82096) vs 0.316788 ± 3.9e-05 (ESS 85080) |
| fixed-tree/hky | baseFrequencies.2 | mean | beastx | beast3 | PASS | 0.290252 ± 3.5e-05 (ESS 83543) vs 0.290257 ± 3.4e-05 (ESS 88666) |
| fixed-tree/hky | baseFrequencies.3 | mean | beastx | beast3 | PASS | 0.102635 ± 2.1e-05 (ESS 85671) vs 0.102621 ± 2.1e-05 (ESS 88485) |
| fixed-tree/hky | baseFrequencies.4 | mean | beastx | beast3 | PASS | 0.290410 ± 3.4e-05 (ESS 84904) vs 0.290335 ± 3.3e-05 (ESS 88909) |
| fixed-tree/hky | clockRate | mean | beastx | beast3 | PASS | 0.355540 ± 3.8e-05 (ESS 89748) vs 0.355521 ± 3.8e-05 (ESS 90055) |
| fixed-tree/hky | clockRate | variance | beastx | beast3 | PASS | 0.000127494 ± 6.0e-07 (ESS 90987) vs 0.000127977 ± 6.1e-07 (ESS 89385) |
| fixed-tree/hky | kappa | mean | beastx | beast3 | PASS | 5.15818 ± 0.0012 (ESS 87777) vs 5.15865 ± 0.0011 (ESS 89837) |
| fixed-tree/hky | kappa | variance | beastx | beast3 | PASS | 0.116178 ± 0.00056 (ESS 89839) vs 0.116532 ± 0.00057 (ESS 88441) |
| fixed-tree/hky | likelihood | mean | beastx | beast3 | PASS | -6188.04 ± 0.0054 (ESS 84124) vs -6188.04 ± 0.0053 (ESS 89734) |
| fixed-tree/jc69 | clockRate | mean | beastx | beast3 | PASS | 0.325819 ± 3.3e-05 (ESS 89343) vs 0.325785 ± 3.3e-05 (ESS 89810) |
| fixed-tree/jc69 | clockRate | variance | beastx | beast3 | PASS | 9.55127e-05 ± 4.5e-07 (ESS 90910) vs 9.56563e-05 ± 4.5e-07 (ESS 91412) |
| fixed-tree/jc69 | likelihood | mean | beastx | beast3 | PASS | -6653.29 ± 0.0024 (ESS 90877) vs -6653.30 ± 0.0023 (ESS 91393) |
| fixed-tree/jtt-frequencies | clockRate | mean | beast3 | expected 0.23289758 | PASS | 0.233012 ± 5.0e-05 (ESS 87776) |
| fixed-tree/jtt-frequencies | clockRate | mean | beastx | expected 0.23289758 | PASS | 0.232853 ± 5.0e-05 (ESS 87826) |
| fixed-tree/jtt-frequencies | clockRate | variance | beast3 | expected 2.21160323E-4 | PASS | 0.000222580 ± 1.1e-06 (ESS 90221) |
| fixed-tree/jtt-frequencies | clockRate | variance | beastx | expected 2.21160323E-4 | PASS | 0.000222072 ± 1.1e-06 (ESS 89055) |
| fixed-tree/jtt-frequencies | likelihood | mean | beast3 | expected -1975.736333 | PASS | -1975.74 ± 0.0024 (ESS 90052) |
| fixed-tree/jtt-frequencies | likelihood | mean | beastx | expected -1975.736333 | PASS | -1975.74 ± 0.0024 (ESS 89085) |
| fixed-tree/jtt | clockRate | mean | beast3 | expected 0.22879032 | PASS | 0.228783 ± 4.9e-05 (ESS 90132) |
| fixed-tree/jtt | clockRate | mean | beastx | expected 0.22879032 | PASS | 0.228903 ± 4.8e-05 (ESS 90182) |
| fixed-tree/jtt | clockRate | variance | beast3 | expected 2.12509246E-4 | PASS | 0.000212949 ± 1.0e-06 (ESS 89375) |
| fixed-tree/jtt | clockRate | variance | beastx | expected 2.12509246E-4 | PASS | 0.000211635 ± 1.0e-06 (ESS 89900) |
| fixed-tree/jtt | likelihood | mean | beast3 | expected -2015.123864 | PASS | -2015.12 ± 0.0024 (ESS 89284) |
| fixed-tree/jtt | likelihood | mean | beastx | expected -2015.123864 | PASS | -2015.12 ± 0.0023 (ESS 89823) |
| fixed-tree/k80 | clockRate | mean | beastx | beast3 | PASS | 0.342302 ± 3.6e-05 (ESS 88196) vs 0.342283 ± 3.5e-05 (ESS 89105) |
| fixed-tree/k80 | clockRate | variance | beastx | beast3 | PASS | 0.000111937 ± 5.3e-07 (ESS 89930) vs 0.000111381 ± 5.3e-07 (ESS 89921) |
| fixed-tree/k80 | kappa | mean | beastx | beast3 | PASS | 4.69132 ± 0.0010 (ESS 89669) vs 4.69322 ± 0.0010 (ESS 89850) |
| fixed-tree/k80 | kappa | variance | beastx | beast3 | PASS | 0.0918948 ± 0.00045 (ESS 88899) vs 0.0920279 ± 0.00045 (ESS 89865) |
| fixed-tree/k80 | likelihood | mean | beastx | beast3 | PASS | -6357.00 ± 0.0033 (ESS 89845) vs -6357.00 ± 0.0033 (ESS 89221) |
| fixed-tree/lg-frequencies | clockRate | mean | beastx | expected 0.23795538 | PASS | 0.237976 ± 5.1e-05 (ESS 89464) |
| fixed-tree/lg-frequencies | clockRate | variance | beastx | expected 2.31612891E-4 | PASS | 0.000230673 ± 1.1e-06 (ESS 86215) |
| fixed-tree/lg-frequencies | likelihood | mean | beastx | expected -1985.886218 | PASS | -1985.88 ± 0.0024 (ESS 83750) |
| fixed-tree/lg | clockRate | mean | beastx | expected 0.22909054 | PASS | 0.229064 ± 4.8e-05 (ESS 90598) |
| fixed-tree/lg | clockRate | variance | beastx | expected 2.13043261E-4 | PASS | 0.000210924 ± 1.0e-06 (ESS 90667) |
| fixed-tree/lg | likelihood | mean | beastx | expected -2019.925909 | PASS | -2019.92 ± 0.0023 (ESS 90658) |
| fixed-tree/partitions | clockRate | mean | beastx | beast3 | PASS | 0.113634 ± 6.9e-05 (ESS 34063) vs 0.113655 ± 5.4e-05 (ESS 56598) |
| fixed-tree/partitions | clockRate | variance | beastx | beast3 | PASS | 0.000164502 ± 9.8e-07 (ESS 59101) vs 0.000165811 ± 8.5e-07 (ESS 80145) |
| fixed-tree/partitions | likelihood | mean | beastx | beast3 | PASS | -3304.85 ± 0.0050 (ESS 66447) vs -3304.84 ± 0.0045 (ESS 81515) |
| fixed-tree/partitions | rate1 | mean | beastx | beast3 | PASS | 7.17066 ± 0.0049 (ESS 34580) vs 7.16648 ± 0.0038 (ESS 56323) |
| fixed-tree/partitions | rate1 | variance | beastx | beast3 | PASS | 0.835543 ± 0.0056 (ESS 55086) vs 0.833202 ± 0.0047 (ESS 77711) |
| fixed-tree/partitions | rate2 | mean | beastx | beast3 | PASS | 2.05468 ± 0.0015 (ESS 39709) vs 2.05328 ± 0.0012 (ESS 60975) |
| fixed-tree/partitions | rate2 | variance | beastx | beast3 | PASS | 0.0847730 ± 0.00051 (ESS 65769) vs 0.0843680 ± 0.00047 (ESS 78774) |
| fixed-tree/relaxed-clock | clockRate | mean | beastx | beast3 | PASS | 0.373379 ± 0.0022 (ESS 1205) vs 0.371239 ± 0.0021 (ESS 1361) |
| fixed-tree/relaxed-clock | clockRate | variance | beastx | beast3 | PASS | 0.00608522 ± 0.00044 (ESS 1292) vs 0.00594043 ± 0.00025 (ESS 3132) |
| fixed-tree/relaxed-clock | likelihood | mean | beastx | beast3 | PASS | -6484.57 ± 0.014 (ESS 57805) vs -6484.61 ± 0.016 (ESS 42871) |
| fixed-tree/relaxed-clock | rateSd | mean | beastx | beast3 | PASS | 0.740449 ± 0.0029 (ESS 2319) vs 0.737749 ± 0.0024 (ESS 3215) |
| fixed-tree/relaxed-clock | rateSd | variance | beastx | beast3 | PASS | 0.0200061 ± 0.00087 (ESS 1720) vs 0.0188701 ± 0.00039 (ESS 6352) |
| fixed-tree/wag-frequencies | clockRate | mean | beast3 | expected 0.23193967 | PASS | 0.231900 ± 4.9e-05 (ESS 89573) |
| fixed-tree/wag-frequencies | clockRate | mean | beastx | expected 0.23193967 | PASS | 0.231906 ± 4.9e-05 (ESS 90328) |
| fixed-tree/wag-frequencies | clockRate | variance | beast3 | expected 2.18945635E-4 | PASS | 0.000218844 ± 1.0e-06 (ESS 90838) |
| fixed-tree/wag-frequencies | clockRate | variance | beastx | expected 2.18945635E-4 | PASS | 0.000219593 ± 1.0e-06 (ESS 89348) |
| fixed-tree/wag-frequencies | likelihood | mean | beast3 | expected -1992.172853 | PASS | -1992.17 ± 0.0023 (ESS 90821) |
| fixed-tree/wag-frequencies | likelihood | mean | beastx | expected -1992.172853 | PASS | -1992.17 ± 0.0024 (ESS 89348) |
| fixed-tree/wag | clockRate | mean | beast3 | expected 0.22630586 | PASS | 0.226288 ± 4.8e-05 (ESS 89922) |
| fixed-tree/wag | clockRate | mean | beastx | expected 0.22630586 | PASS | 0.226213 ± 4.8e-05 (ESS 89543) |
| fixed-tree/wag | clockRate | variance | beast3 | expected 2.07244543E-4 | PASS | 0.000208491 ± 1.0e-06 (ESS 87679) |
| fixed-tree/wag | clockRate | variance | beastx | expected 2.07244543E-4 | PASS | 0.000205915 ± 9.8e-07 (ESS 89287) |
| fixed-tree/wag | likelihood | mean | beast3 | expected -2035.401345 | PASS | -2035.40 ± 0.0024 (ESS 87568) |
| fixed-tree/wag | likelihood | mean | beastx | expected -2035.401345 | PASS | -2035.40 ± 0.0023 (ESS 89388) |
| prior/birth-death-root-age | crownAge | mean | beast3 | expected 2.8433985236517687 | PASS | 2.83427 ± 0.0090 (ESS 9168) |
| prior/birth-death-root-age | crownAge | mean | beastx | expected 2.8433985236517687 | PASS | 2.84276 ± 0.0093 (ESS 8974) |
| prior/birth-death-root-age | crownAge | variance | beast3 | expected 0.7613910944158225 | PASS | 0.735973 ± 0.014 (ESS 8966) |
| prior/birth-death-root-age | crownAge | variance | beastx | expected 0.7613910944158225 | PASS | 0.770962 ± 0.016 (ESS 9002) |
| prior/birth-death-root-age | diversificationAb | mean | beast3 | expected 1.7530474597508114 | PASS | 1.73922 ± 0.013 (ESS 8992) |
| prior/birth-death-root-age | diversificationAb | mean | beastx | expected 1.7530474597508114 | PASS | 1.72830 ± 0.013 (ESS 8405) |
| prior/birth-death-root-age | diversificationAb | variance | beast3 | expected 1.5543485481119244 | PASS | 1.52625 ± 0.021 (ESS 8880) |
| prior/birth-death-root-age | diversificationAb | variance | beastx | expected 1.5543485481119244 | PASS | 1.50710 ± 0.021 (ESS 8908) |
| prior/birth-death-root-age | diversificationAbcd | mean | beast3 | expected 2.5074644732890814 | PASS | 2.48971 ± 0.011 (ESS 8940) |
| prior/birth-death-root-age | diversificationAbcd | mean | beastx | expected 2.5074644732890814 | PASS | 2.49101 ± 0.011 (ESS 9251) |
| prior/birth-death-root-age | diversificationAbcd | variance | beast3 | expected 1.101551298739813 | PASS | 1.08850 ± 0.018 (ESS 9201) |
| prior/birth-death-root-age | diversificationAbcd | variance | beastx | expected 1.101551298739813 | PASS | 1.12567 ± 0.020 (ESS 8881) |
| prior/birth-death-root-age | diversificationRoot | mean | beast3 | expected 2.8433985236517687 | PASS | 2.83427 ± 0.0090 (ESS 9168) |
| prior/birth-death-root-age | diversificationRoot | mean | beastx | expected 2.8433985236517687 | PASS | 2.84276 ± 0.0093 (ESS 8974) |
| prior/birth-death-root-age | diversificationRoot | variance | beast3 | expected 0.7613910944158225 | PASS | 0.735973 ± 0.014 (ESS 8966) |
| prior/birth-death-root-age | diversificationRoot | variance | beastx | expected 0.7613910944158225 | PASS | 0.770962 ± 0.016 (ESS 9002) |
| prior/birth-death-root-age | ratesAb | mean | beast3 | expected 1.8489817888765332 | PASS | 1.83898 ± 0.012 (ESS 9070) |
| prior/birth-death-root-age | ratesAb | mean | beastx | expected 1.8489817888765332 | PASS | 1.84226 ± 0.012 (ESS 8705) |
| prior/birth-death-root-age | ratesAb | variance | beast3 | expected 1.3379193578508173 | PASS | 1.33914 ± 0.0091 (ESS 7618) |
| prior/birth-death-root-age | ratesAb | variance | beastx | expected 1.3379193578508173 | PASS | 1.34601 ± 0.0085 (ESS 8906) |
| prior/birth-death-root-age | ratesAbcd | mean | beast3 | expected 2.646302508598815 | PASS | 2.64368 ± 0.0077 (ESS 9284) |
| prior/birth-death-root-age | ratesAbcd | mean | beastx | expected 2.646302508598815 | PASS | 2.63948 ± 0.0080 (ESS 8713) |
| prior/birth-death-root-age | ratesAbcd | variance | beast3 | expected 0.546693390027384 | PASS | 0.543823 ± 0.011 (ESS 9329) |
| prior/birth-death-root-age | ratesAbcd | variance | beastx | expected 0.546693390027384 | PASS | 0.555842 ± 0.012 (ESS 8523) |
| prior/birth-death-sampling | diversificationAb | mean | beast3 | expected 1.6193790239687407 | PASS | 1.60572 ± 0.011 (ESS 9244) |
| prior/birth-death-sampling | diversificationAb | mean | beastx | expected 1.6193790239687407 | PASS | 1.62675 ± 0.014 (ESS 6284) |
| prior/birth-death-sampling | diversificationAb | variance | beast3 | expected 1.1659952160481173 | PASS | 1.16759 ± 0.029 (ESS 9212) |
| prior/birth-death-sampling | diversificationAb | variance | beastx | expected 1.1659952160481173 | PASS | 1.15345 ± 0.027 (ESS 8432) |
| prior/birth-death-sampling | diversificationRoot | mean | beast3 | expected 2.232084565079227 | PASS | 2.23422 ± 0.011 (ESS 9194) |
| prior/birth-death-sampling | diversificationRoot | mean | beastx | expected 2.232084565079227 | PASS | 2.24849 ± 0.015 (ESS 5311) |
| prior/birth-death-sampling | diversificationRoot | variance | beast3 | expected 1.1966919100373534 | PASS | 1.20073 ± 0.031 (ESS 9138) |
| prior/birth-death-sampling | diversificationRoot | variance | beastx | expected 1.1966919100373534 | PASS | 1.20101 ± 0.030 (ESS 7501) |
| prior/birth-death-sampling | netRate | mean | beast3 | expected 1.046027859908717 | PASS | 1.05077 ± 0.0034 (ESS 8969) |
| prior/birth-death-sampling | netRate | mean | beastx | expected 1.046027859908717 | PASS | 1.03859 ± 0.0052 (ESS 3749) |
| prior/birth-death-sampling | netRate | variance | beast3 | expected 0.10304307941659988 | PASS | 0.105425 ± 0.0023 (ESS 8979) |
| prior/birth-death-sampling | netRate | variance | beastx | expected 0.10304307941659988 | PASS | 0.100664 ± 0.0027 (ESS 4451) |
| prior/birth-death-sampling | ratesAb | mean | beast3 | expected 1.0654540825667522 | PASS | 1.05788 ± 0.0070 (ESS 8915) |
| prior/birth-death-sampling | ratesAb | mean | beastx | expected 1.0654540825667522 | PASS | 1.06256 ± 0.0086 (ESS 5845) |
| prior/birth-death-sampling | ratesAb | variance | beast3 | expected 0.43896517349388997 | PASS | 0.434324 ± 0.0077 (ESS 8985) |
| prior/birth-death-sampling | ratesAb | variance | beastx | expected 0.43896517349388997 | PASS | 0.435287 ± 0.0093 (ESS 6452) |
| prior/birth-death-sampling | ratesRoot | mean | beast3 | expected 1.45428922288522 | PASS | 1.45962 ± 0.0066 (ESS 9061) |
| prior/birth-death-sampling | ratesRoot | mean | beastx | expected 1.45428922288522 | PASS | 1.46431 ± 0.0088 (ESS 5207) |
| prior/birth-death-sampling | ratesRoot | variance | beast3 | expected 0.39218676235906313 | PASS | 0.389026 ± 0.0073 (ESS 8744) |
| prior/birth-death-sampling | ratesRoot | variance | beastx | expected 0.39218676235906313 | PASS | 0.400985 ± 0.0093 (ESS 5978) |
| prior/birth-death-sampling | rho | mean | beast3 | expected 0.5 | PASS | 0.499855 ± 0.0024 (ESS 8485) |
| prior/birth-death-sampling | rho | mean | beastx | expected 0.5 | PASS | 0.499370 ± 0.0037 (ESS 3753) |
| prior/birth-death-sampling | rho | variance | beast3 | expected 0.05 | PASS | 0.0503555 ± 0.00058 (ESS 8720) |
| prior/birth-death-sampling | rho | variance | beastx | expected 0.05 | PASS | 0.0501746 ± 0.00084 (ESS 4079) |
| prior/birth-death | diversificationAb | mean | beast3 | expected 0.8233795091110382 | PASS | 0.822455 ± 0.0067 (ESS 8652) |
| prior/birth-death | diversificationAb | mean | beastx | expected 0.8233795091110382 | PASS | 0.829070 ± 0.0066 (ESS 9027) |
| prior/birth-death | diversificationAb | variance | beast3 | expected 0.3822640626979159 | PASS | 0.387637 ± 0.0095 (ESS 8603) |
| prior/birth-death | diversificationAb | variance | beastx | expected 0.3822640626979159 | PASS | 0.395455 ± 0.0091 (ESS 9136) |
| prior/birth-death | diversificationRoot | mean | beast3 | expected 1.219818149402058 | PASS | 1.22261 ± 0.0067 (ESS 8801) |
| prior/birth-death | diversificationRoot | mean | beastx | expected 1.219818149402058 | PASS | 1.23109 ± 0.0068 (ESS 8788) |
| prior/birth-death | diversificationRoot | variance | beast3 | expected 0.3976188280445876 | PASS | 0.397186 ± 0.0097 (ESS 8219) |
| prior/birth-death | diversificationRoot | variance | beastx | expected 0.3976188280445876 | PASS | 0.410275 ± 0.0092 (ESS 9133) |
| prior/birth-death | ratesAb | mean | beast3 | expected 0.9830217220182812 | PASS | 0.979943 ± 0.0061 (ESS 8836) |
| prior/birth-death | ratesAb | mean | beastx | expected 0.9830217220182812 | PASS | 0.985481 ± 0.0060 (ESS 9065) |
| prior/birth-death | ratesAb | variance | beast3 | expected 0.32503667450651874 | PASS | 0.328438 ± 0.0060 (ESS 8897) |
| prior/birth-death | ratesAb | variance | beastx | expected 0.32503667450651874 | PASS | 0.326952 ± 0.0058 (ESS 9103) |
| prior/birth-death | ratesRoot | mean | beast3 | expected 1.363473027132711 | PASS | 1.35824 ± 0.0053 (ESS 9152) |
| prior/birth-death | ratesRoot | mean | beastx | expected 1.363473027132711 | PASS | 1.36797 ± 0.0055 (ESS 8797) |
| prior/birth-death | ratesRoot | variance | beast3 | expected 0.2633394514808389 | PASS | 0.255836 ± 0.0053 (ESS 8303) |
| prior/birth-death | ratesRoot | variance | beastx | expected 0.2633394514808389 | PASS | 0.269640 ± 0.0053 (ESS 8995) |
| prior/clade-calibration | aeHeight | mean | beastx | expected 0.9654402265545567 | PASS | 0.966015 ± 0.0012 (ESS 8601) |
| prior/clade-calibration | aeHeight | variance | beastx | expected 0.012430875036597011 | PASS | 0.0126087 ± 0.00013 (ESS 9079) |
| prior/clade-calibration | rootHeight | mean | beastx | expected 1.032783262755338 | PASS | 1.03531 ± 0.0022 (ESS 8618) |
| prior/clade-calibration | rootHeight | variance | beastx | expected 0.04055285529610564 | PASS | 0.0404571 ± 0.0013 (ESS 8862) |
| prior/coalescent-function | constantAb | mean | beast3 | expected 1.5 | PASS | 1.50583 ± 0.017 (ESS 7668) |
| prior/coalescent-function | constantAb | mean | beastx | expected 1.5 | PASS | 1.48664 ± 0.015 (ESS 9013) |
| prior/coalescent-function | constantAb | variance | beast3 | expected 2.25 | PASS | 2.17619 ± 0.058 (ESS 8881) |
| prior/coalescent-function | constantAb | variance | beastx | expected 2.25 | PASS | 2.16161 ± 0.066 (ESS 9044) |
| prior/coalescent-function | constantRoot | mean | beast3 | expected 2.625 | PASS | 2.63488 ± 0.018 (ESS 8039) |
| prior/coalescent-function | constantRoot | mean | beastx | expected 2.625 | PASS | 2.61784 ± 0.017 (ESS 9231) |
| prior/coalescent-function | constantRoot | variance | beast3 | expected 2.6029719387755104 | PASS | 2.50793 ± 0.073 (ESS 7518) |
| prior/coalescent-function | constantRoot | variance | beastx | expected 2.6029719387755104 | PASS | 2.61514 ± 0.074 (ESS 8997) |
| prior/coalescent-function | exponentialAb | mean | beast3 | expected 0.9229106324837245 | PASS | 0.919340 ± 0.0062 (ESS 8551) |
| prior/coalescent-function | exponentialAb | mean | beastx | expected 0.9229106324837245 | PASS | 0.919707 ± 0.0060 (ESS 8995) |
| prior/coalescent-function | exponentialAb | variance | beast3 | expected 0.3296278278773406 | PASS | 0.326445 ± 0.0041 (ESS 9252) |
| prior/coalescent-function | exponentialAb | variance | beastx | expected 0.3296278278773406 | PASS | 0.325681 ± 0.0042 (ESS 9200) |
| prior/coalescent-function | exponentialRoot | mean | beast3 | expected 1.4070970962192566 | PASS | 1.40361 ± 0.0046 (ESS 8994) |
| prior/coalescent-function | exponentialRoot | mean | beastx | expected 1.4070970962192566 | PASS | 1.40303 ± 0.0046 (ESS 8917) |
| prior/coalescent-function | exponentialRoot | variance | beast3 | expected 0.186323040412949 | PASS | 0.187178 ± 0.0027 (ESS 8884) |
| prior/coalescent-function | exponentialRoot | variance | beastx | expected 0.186323040412949 | PASS | 0.186224 ± 0.0026 (ESS 9120) |
| prior/coalescent | abHeight | mean | beast3 | expected 1.5 | PASS | 1.50662 ± 0.016 (ESS 8762) |
| prior/coalescent | abHeight | mean | beastx | expected 1.5 | PASS | 1.49581 ± 0.016 (ESS 9080) |
| prior/coalescent | abHeight | variance | beast3 | expected 2.25 | PASS | 2.31355 ± 0.071 (ESS 8506) |
| prior/coalescent | abHeight | variance | beastx | expected 2.25 | PASS | 2.26116 ± 0.068 (ESS 8693) |
| prior/coalescent | rootHeight | mean | beast3 | expected 2.625 | PASS | 2.62862 ± 0.017 (ESS 8838) |
| prior/coalescent | rootHeight | mean | beastx | expected 2.625 | PASS | 2.59548 ± 0.017 (ESS 8945) |
| prior/coalescent | rootHeight | variance | beast3 | expected 2.6029719387755104 | PASS | 2.57437 ± 0.070 (ESS 8779) |
| prior/coalescent | rootHeight | variance | beastx | expected 2.6029719387755104 | PASS | 2.50091 ± 0.064 (ESS 8574) |
| prior/continuous | xBeta | mean | beast3 | expected 0.2857142857142857 | PASS | 0.286997 ± 0.0017 (ESS 8877) |
| prior/continuous | xBeta | mean | beastx | expected 0.2857142857142857 | PASS | 0.286020 ± 0.0017 (ESS 8722) |
| prior/continuous | xBeta | variance | beast3 | expected 0.025510204081632654 | PASS | 0.0258775 ± 0.00038 (ESS 8338) |
| prior/continuous | xBeta | variance | beastx | expected 0.025510204081632654 | PASS | 0.0252303 ± 0.00036 (ESS 9306) |
| prior/continuous | xExponential | mean | beast3 | expected 0.5 | PASS | 0.506533 ± 0.0054 (ESS 8718) |
| prior/continuous | xExponential | mean | beastx | expected 0.5 | PASS | 0.503390 ± 0.0052 (ESS 9185) |
| prior/continuous | xExponential | variance | beast3 | expected 0.25 | PASS | 0.257412 ± 0.0073 (ESS 8998) |
| prior/continuous | xExponential | variance | beastx | expected 0.25 | PASS | 0.250644 ± 0.0077 (ESS 9116) |
| prior/continuous | xGamma | mean | beast3 | expected 1.5 | PASS | 1.49454 ± 0.0091 (ESS 9126) |
| prior/continuous | xGamma | mean | beastx | expected 1.5 | PASS | 1.50502 ± 0.0092 (ESS 8958) |
| prior/continuous | xGamma | variance | beast3 | expected 0.75 | PASS | 0.759002 ± 0.016 (ESS 9422) |
| prior/continuous | xGamma | variance | beastx | expected 0.75 | PASS | 0.760081 ± 0.016 (ESS 8927) |
| prior/continuous | xLogNormal | mean | beast3 | expected 1.7246083823764355 | PASS | 1.72287 ± 0.0056 (ESS 8681) |
| prior/continuous | xLogNormal | mean | beastx | expected 1.7246083823764355 | PASS | 1.71998 ± 0.0057 (ESS 8430) |
| prior/continuous | xLogNormal | variance | beast3 | expected 0.28010013032660575 | PASS | 0.270655 ± 0.0050 (ESS 8884) |
| prior/continuous | xLogNormal | variance | beastx | expected 0.28010013032660575 | PASS | 0.278527 ± 0.0054 (ESS 8828) |
| prior/continuous | xLogNormalMean | mean | beast3 | expected 2.0 | PASS | 1.99642 ± 0.0088 (ESS 8840) |
| prior/continuous | xLogNormalMean | mean | beastx | expected 2.0 | PASS | 2.00290 ± 0.0092 (ESS 8713) |
| prior/continuous | xLogNormalMean | variance | beast3 | expected 0.6940434839672411 | PASS | 0.686703 ± 0.016 (ESS 8881) |
| prior/continuous | xLogNormalMean | variance | beastx | expected 0.6940434839672411 | PASS | 0.729896 ± 0.019 (ESS 8558) |
| prior/continuous | xNormal | mean | beast3 | expected 1.0 | PASS | 0.982782 ± 0.021 (ESS 8741) |
| prior/continuous | xNormal | mean | beastx | expected 1.0 | PASS | 1.04359 ± 0.021 (ESS 8925) |
| prior/continuous | xNormal | variance | beast3 | expected 4.0 | PASS | 3.90165 ± 0.060 (ESS 8427) |
| prior/continuous | xNormal | variance | beastx | expected 4.0 | PASS | 3.91543 ± 0.058 (ESS 8691) |
| prior/continuous | xUniform | mean | beast3 | expected 1.0 | PASS | 1.00572 ± 0.012 (ESS 8823) |
| prior/continuous | xUniform | mean | beastx | expected 1.0 | PASS | 1.00540 ± 0.012 (ESS 8643) |
| prior/continuous | xUniform | variance | beast3 | expected 1.3333333333333333 | PASS | 1.34094 ± 0.013 (ESS 8824) |
| prior/continuous | xUniform | variance | beastx | expected 1.3333333333333333 | PASS | 1.34172 ± 0.012 (ESS 9151) |
| prior/derived-integer-sum | sumC | mean | beast3 | expected 6.0 | PASS | 6.02777 ± 0.027 (ESS 8384) |
| prior/derived-integer-sum | sumC | mean | beastx | expected 6.0 | PASS | 6.01033 ± 0.026 (ESS 8675) |
| prior/derived-integer-sum | sumC | variance | beast3 | expected 6.0 | PASS | 6.16410 ± 0.10 (ESS 7974) |
| prior/derived-integer-sum | sumC | variance | beastx | expected 6.0 | PASS | 6.02667 ± 0.095 (ESS 8294) |
| prior/derived | expZ | mean | beast3 | expected 1.7860384307500734 | PASS | 1.77521 ± 0.0083 (ESS 7972) |
| prior/derived | expZ | mean | beastx | expected 1.7860384307500734 | PASS | 1.79556 ± 0.0082 (ESS 8609) |
| prior/derived | expZ | variance | beast3 | expected 0.5534881011446781 | PASS | 0.543919 ± 0.014 (ESS 8375) |
| prior/derived | expZ | variance | beastx | expected 0.5534881011446781 | PASS | 0.572123 ± 0.015 (ESS 8865) |
| prior/derived | logY | mean | beast3 | expected 1.0 | PASS | 1.00179 ± 0.0052 (ESS 9477) |
| prior/derived | logY | mean | beastx | expected 1.0 | PASS | 0.996624 ± 0.0053 (ESS 9050) |
| prior/derived | logY | variance | beast3 | expected 0.25 | PASS | 0.253007 ± 0.0038 (ESS 9294) |
| prior/derived | logY | variance | beastx | expected 0.25 | PASS | 0.254638 ± 0.0038 (ESS 8798) |
| prior/derived | sqrtW | mean | beast3 | expected 0.6266570686577501 | PASS | 0.632793 ± 0.0035 (ESS 8844) |
| prior/derived | sqrtW | mean | beastx | expected 0.6266570686577501 | PASS | 0.626893 ± 0.0035 (ESS 8990) |
| prior/derived | sqrtW | variance | beast3 | expected 0.10730091830127592 | PASS | 0.108398 ± 0.0017 (ESS 9085) |
| prior/derived | sqrtW | variance | beastx | expected 0.10730091830127592 | PASS | 0.109151 ± 0.0017 (ESS 8769) |
| prior/derived | sumV | mean | beast3 | expected 3.0 | PASS | 3.03977 ± 0.036 (ESS 9263) |
| prior/derived | sumV | mean | beastx | expected 3.0 | PASS | 3.06866 ± 0.037 (ESS 9122) |
| prior/derived | sumV | variance | beast3 | expected 12.0 | PASS | 11.7375 ± 0.18 (ESS 8158) |
| prior/derived | sumV | variance | beastx | expected 12.0 | PASS | 12.3790 ± 0.18 (ESS 9134) |
| prior/discrete | xBernoulli | mean | beast3 | expected 0.3 | PASS | 0.295301 ± 0.0048 (ESS 9059) |
| prior/discrete | xBernoulli | mean | beastx | expected 0.3 | PASS | 0.297745 ± 0.0048 (ESS 8907) |
| prior/discrete | xBernoulli | variance | beast3 | expected 0.21 | PASS | 0.208098 ± 0.0020 (ESS 9059) |
| prior/discrete | xBernoulli | variance | beastx | expected 0.21 | PASS | 0.209093 ± 0.0020 (ESS 8907) |
| prior/discrete | xBinomial | mean | beast3 | expected 4.0 | PASS | 3.99533 ± 0.017 (ESS 8638) |
| prior/discrete | xBinomial | mean | beastx | expected 4.0 | PASS | 3.98789 ± 0.016 (ESS 9026) |
| prior/discrete | xBinomial | variance | beast3 | expected 2.4 | PASS | 2.46548 ± 0.034 (ESS 8878) |
| prior/discrete | xBinomial | variance | beastx | expected 2.4 | PASS | 2.39192 ± 0.034 (ESS 9005) |
| prior/discrete | xCategorical | mean | beast3 | expected 2.1 | PASS | 2.09577 ± 0.0075 (ESS 8914) |
| prior/discrete | xCategorical | mean | beastx | expected 2.1 | PASS | 2.10388 ± 0.0073 (ESS 9175) |
| prior/discrete | xCategorical | variance | beast3 | expected 0.49 | PASS | 0.501883 ± 0.0054 (ESS 8697) |
| prior/discrete | xCategorical | variance | beastx | expected 0.49 | PASS | 0.494820 ± 0.0053 (ESS 8795) |
| prior/discrete | xDiscreteUniform | mean | beast3 | expected 5.0 | PASS | 5.01589 ± 0.022 (ESS 8782) |
| prior/discrete | xDiscreteUniform | mean | beastx | expected 5.0 | PASS | 4.98078 ± 0.021 (ESS 8825) |
| prior/discrete | xDiscreteUniform | variance | beast3 | expected 4.0 | PASS | 4.10251 ± 0.036 (ESS 9085) |
| prior/discrete | xDiscreteUniform | variance | beastx | expected 4.0 | PASS | 4.03574 ± 0.036 (ESS 9447) |
| prior/discrete | xGeometric | mean | beast3 | expected 3.0 | PASS | 3.02355 ± 0.041 (ESS 6899) |
| prior/discrete | xGeometric | mean | beastx | expected 3.0 | PASS | 3.00522 ± 0.042 (ESS 6846) |
| prior/discrete | xGeometric | variance | beast3 | expected 12.0 | PASS | 11.7572 ± 0.39 (ESS 6207) |
| prior/discrete | xGeometric | variance | beastx | expected 12.0 | PASS | 11.8070 ± 0.47 (ESS 5266) |
| prior/discrete | xPoisson | mean | beast3 | expected 3.5 | PASS | 3.48717 ± 0.020 (ESS 8216) |
| prior/discrete | xPoisson | mean | beastx | expected 3.5 | PASS | 3.50550 ± 0.020 (ESS 8867) |
| prior/discrete | xPoisson | variance | beast3 | expected 3.5 | PASS | 3.42193 ± 0.055 (ESS 8572) |
| prior/discrete | xPoisson | variance | beastx | expected 3.5 | PASS | 3.55960 ± 0.058 (ESS 8973) |
| prior/exponential-markov-chain | logX1 | mean | beast3 | expected 0.11593151565841242 | PASS | 0.139213 ± 0.013 (ESS 9007) |
| prior/exponential-markov-chain | logX1 | mean | beastx | expected 0.11593151565841242 | PASS | 0.108955 ± 0.014 (ESS 8354) |
| prior/exponential-markov-chain | logX1 | variance | beast3 | expected 1.6449340668482264 | PASS | 1.61561 ± 0.036 (ESS 8894) |
| prior/exponential-markov-chain | logX1 | variance | beastx | expected 1.6449340668482264 | PASS | 1.60819 ± 0.036 (ESS 8354) |
| prior/exponential-markov-chain | logX2 | mean | beast3 | expected -0.46128414924312044 | PASS | -0.422708 ± 0.019 (ESS 8822) |
| prior/exponential-markov-chain | logX2 | mean | beastx | expected -0.46128414924312044 | PASS | -0.460452 ± 0.020 (ESS 7727) |
| prior/exponential-markov-chain | logX2 | variance | beast3 | expected 3.289868133696453 | PASS | 3.19623 ± 0.058 (ESS 9009) |
| prior/exponential-markov-chain | logX2 | variance | beastx | expected 3.289868133696453 | PASS | 3.16197 ± 0.059 (ESS 8468) |
| prior/exponential-markov-chain | logX3 | mean | beast3 | expected -1.0384998141446533 | PASS | -0.989090 ± 0.023 (ESS 8951) |
| prior/exponential-markov-chain | logX3 | mean | beastx | expected -1.0384998141446533 | PASS | -1.03035 ± 0.025 (ESS 7477) |
| prior/exponential-markov-chain | logX3 | variance | beast3 | expected 4.934802200544679 | PASS | 4.88750 ± 0.083 (ESS 9071) |
| prior/exponential-markov-chain | logX3 | variance | beastx | expected 4.934802200544679 | PASS | 4.78404 ± 0.083 (ESS 8643) |
| prior/exponential-markov-chain | x.1 | mean | beast3 | expected 2.0 | PASS | 2.03122 ± 0.021 (ESS 9172) |
| prior/exponential-markov-chain | x.1 | mean | beastx | expected 2.0 | PASS | 1.98043 ± 0.021 (ESS 8638) |
| prior/exponential-markov-chain | x.2 | mean | beast3 | expected 2.0 | PASS | 2.03621 ± 0.035 (ESS 9129) |
| prior/exponential-markov-chain | x.2 | mean | beastx | expected 2.0 | PASS | 1.93655 ± 0.034 (ESS 8491) |
| prior/exponential-markov-chain | x.3 | mean | beast3 | expected 2.0 | PASS | 2.04788 ± 0.051 (ESS 9130) |
| prior/exponential-markov-chain | x.3 | mean | beastx | expected 2.0 | PASS | 1.92457 ± 0.048 (ESS 8652) |
| prior/hierarchical | xBernoulli | mean | beast3 | expected 0.4 | PASS | 0.400067 ± 0.0051 (ESS 9143) |
| prior/hierarchical | xBernoulli | mean | beastx | expected 0.4 | PASS | 0.402178 ± 0.0052 (ESS 8947) |
| prior/hierarchical | xBernoulli | variance | beast3 | expected 0.24 | PASS | 0.240013 ± 0.0010 (ESS 9143) |
| prior/hierarchical | xBernoulli | variance | beastx | expected 0.24 | PASS | 0.240431 ± 0.0010 (ESS 8947) |
| prior/hierarchical | xBinomial | mean | beast3 | expected 4.0 | PASS | 4.03700 ± 0.026 (ESS 9010) |
| prior/hierarchical | xBinomial | mean | beastx | expected 4.0 | PASS | 3.97778 ± 0.026 (ESS 8599) |
| prior/hierarchical | xBinomial | variance | beast3 | expected 6.0 | PASS | 6.06162 ± 0.075 (ESS 8735) |
| prior/hierarchical | xBinomial | variance | beastx | expected 6.0 | PASS | 5.90907 ± 0.072 (ESS 8794) |
| prior/hierarchical | xExponential | mean | beast3 | expected 2.0 | PASS | 2.02198 ± 0.026 (ESS 8642) |
| prior/hierarchical | xExponential | mean | beastx | expected 2.0 | PASS | 2.02143 ± 0.028 (ESS 7585) |
| prior/hierarchical | xExponential | variance | beast3 | expected 6.0 | PASS | 5.75920 ± 0.34 (ESS 8847) |
| prior/hierarchical | xExponential | variance | beastx | expected 6.0 | PASS | 5.99765 ± 0.32 (ESS 7250) |
| prior/hierarchical | xGamma | mean | beast3 | expected 1.0 | PASS | 0.995145 ± 0.0083 (ESS 8828) |
| prior/hierarchical | xGamma | mean | beastx | expected 1.0 | PASS | 1.00634 ± 0.0084 (ESS 8556) |
| prior/hierarchical | xGamma | variance | beast3 | expected 0.6 | PASS | 0.608098 ± 0.015 (ESS 8673) |
| prior/hierarchical | xGamma | variance | beastx | expected 0.6 | PASS | 0.598775 ± 0.014 (ESS 8832) |
| prior/hierarchical | xLogNormal | mean | beast3 | expected 1.8682459574322223 | PASS | 1.87179 ± 0.011 (ESS 8517) |
| prior/hierarchical | xLogNormal | mean | beastx | expected 1.8682459574322223 | PASS | 1.87020 ± 0.012 (ESS 7348) |
| prior/hierarchical | xLogNormal | variance | beast3 | expected 0.9913461128762231 | PASS | 1.00030 ± 0.032 (ESS 8162) |
| prior/hierarchical | xLogNormal | variance | beastx | expected 0.9913461128762231 | PASS | 1.00268 ± 0.032 (ESS 7976) |
| prior/hierarchical | xNormal | mean | beast3 | expected 0.0 | PASS | -0.0274300 ± 0.024 (ESS 8711) |
| prior/hierarchical | xNormal | mean | beastx | expected 0.0 | PASS | -0.0107976 ± 0.024 (ESS 8619) |
| prior/hierarchical | xNormal | variance | beast3 | expected 5.0 | PASS | 5.06519 ± 0.075 (ESS 9032) |
| prior/hierarchical | xNormal | variance | beastx | expected 5.0 | PASS | 5.06175 ± 0.074 (ESS 9799) |
| prior/hierarchical | xOffset | mean | beast3 | expected 1.0 | PASS | 1.00068 ± 0.012 (ESS 9009) |
| prior/hierarchical | xOffset | mean | beastx | expected 1.0 | PASS | 1.00465 ± 0.012 (ESS 8427) |
| prior/hierarchical | xOffset | variance | beast3 | expected 1.25 | PASS | 1.25282 ± 0.020 (ESS 8383) |
| prior/hierarchical | xOffset | variance | beastx | expected 1.25 | PASS | 1.22583 ± 0.019 (ESS 8664) |
| prior/hierarchical | xPoisson | mean | beast3 | expected 3.0 | PASS | 2.97900 ± 0.022 (ESS 8866) |
| prior/hierarchical | xPoisson | mean | beastx | expected 3.0 | PASS | 2.96934 ± 0.024 (ESS 7869) |
| prior/hierarchical | xPoisson | variance | beast3 | expected 4.5 | PASS | 4.46073 ± 0.090 (ESS 8410) |
| prior/hierarchical | xPoisson | variance | beastx | expected 4.5 | PASS | 4.41479 ± 0.088 (ESS 7886) |
| prior/hierarchical | xUniform | mean | beast3 | expected 1.5 | PASS | 1.48737 ± 0.010 (ESS 8657) |
| prior/hierarchical | xUniform | mean | beastx | expected 1.5 | PASS | 1.49553 ± 0.0099 (ESS 8798) |
| prior/hierarchical | xUniform | variance | beast3 | expected 0.8611111111111112 | PASS | 0.865926 ± 0.0099 (ESS 9229) |
| prior/hierarchical | xUniform | variance | beastx | expected 0.8611111111111112 | PASS | 0.866585 ± 0.010 (ESS 8443) |
| prior/log-base | lnY | mean | beast3 | expected 1.0 | PASS | 1.00557 ± 0.0053 (ESS 8794) |
| prior/log-base | lnY | mean | beastx | expected 1.0 | PASS | 1.00250 ± 0.0052 (ESS 9347) |
| prior/log-base | lnY | variance | beast3 | expected 0.25 | PASS | 0.249283 ± 0.0038 (ESS 8808) |
| prior/log-base | lnY | variance | beastx | expected 0.25 | PASS | 0.252442 ± 0.0038 (ESS 8914) |
| prior/log-base | log10Y | mean | beast3 | expected 0.43429448190325176 | PASS | 0.436715 ± 0.0023 (ESS 8794) |
| prior/log-base | log10Y | mean | beastx | expected 0.43429448190325176 | PASS | 0.435380 ± 0.0023 (ESS 9347) |
| prior/log-base | log10Y | variance | beast3 | expected 0.04715292425290347 | PASS | 0.0470176 ± 0.00072 (ESS 8808) |
| prior/log-base | log10Y | variance | beastx | expected 0.04715292425290347 | PASS | 0.0476136 ± 0.00071 (ESS 8914) |
| prior/log-base | log2Y | mean | beast3 | expected 1.4426950408889634 | PASS | 1.45074 ± 0.0077 (ESS 8794) |
| prior/log-base | log2Y | mean | beastx | expected 1.4426950408889634 | PASS | 1.44630 ± 0.0075 (ESS 9347) |
| prior/log-base | log2Y | variance | beast3 | expected 0.5203422452514019 | PASS | 0.518849 ± 0.0079 (ESS 8808) |
| prior/log-base | log2Y | variance | beastx | expected 0.5203422452514019 | PASS | 0.525426 ± 0.0078 (ESS 8914) |
| prior/log-base | y | mean | beast3 | expected 3.080216848918031 | PASS | 3.09790 ± 0.017 (ESS 9090) |
| prior/log-base | y | mean | beastx | expected 3.080216848918031 | PASS | 3.09034 ± 0.017 (ESS 9163) |
| prior/log-base | y | variance | beast3 | expected 2.694758124344947 | PASS | 2.74889 ± 0.076 (ESS 9058) |
| prior/log-base | y | variance | beastx | expected 2.694758124344947 | PASS | 2.69122 ± 0.069 (ESS 9245) |
| prior/skyline-classic | abHeight | mean | beast3 | expected 1.3214285714285714 | PASS | 1.33961 ± 0.011 (ESS 8561) |
| prior/skyline-classic | abHeight | mean | beastx | expected 1.3214285714285714 | PASS | 1.34612 ± 0.011 (ESS 7961) |
| prior/skyline-classic | abHeight | variance | beast3 | expected 1.014540816326531 | PASS | 1.03233 ± 0.020 (ESS 9217) |
| prior/skyline-classic | abHeight | variance | beastx | expected 1.014540816326531 | PASS | 1.02513 ± 0.020 (ESS 8500) |
| prior/skyline-classic | rootHeight | mean | beast3 | expected 1.8833333333333333 | PASS | 1.89190 ± 0.010 (ESS 8788) |
| prior/skyline-classic | rootHeight | mean | beastx | expected 1.8833333333333333 | PASS | 1.89069 ± 0.010 (ESS 8603) |
| prior/skyline-classic | rootHeight | variance | beast3 | expected 0.8902097505668934 | PASS | 0.903649 ± 0.019 (ESS 8936) |
| prior/skyline-classic | rootHeight | variance | beastx | expected 0.8902097505668934 | PASS | 0.881961 ± 0.019 (ESS 8873) |
| prior/skyline | abHeight | mean | beast3 | expected 1.1663090445443451 | PASS | 1.15758 ± 0.0098 (ESS 8403) |
| prior/skyline | abHeight | mean | beastx | expected 1.1663090445443451 | PASS | 1.15472 ± 0.0096 (ESS 8935) |
| prior/skyline | abHeight | variance | beast3 | expected 0.815839768008338 | PASS | 0.798921 ± 0.012 (ESS 7918) |
| prior/skyline | abHeight | variance | beastx | expected 0.815839768008338 | PASS | 0.827788 ± 0.011 (ESS 9068) |
| prior/skyline | rootHeight | mean | beast3 | expected 1.9305344912807856 | PASS | 1.92171 ± 0.0069 (ESS 8917) |
| prior/skyline | rootHeight | mean | beastx | expected 1.9305344912807856 | PASS | 1.93394 ± 0.0070 (ESS 8739) |
| prior/skyline | rootHeight | variance | beast3 | expected 0.42198566415478833 | PASS | 0.424855 ± 0.0099 (ESS 9006) |
| prior/skyline | rootHeight | variance | beastx | expected 0.42198566415478833 | PASS | 0.429992 ± 0.010 (ESS 8519) |
| prior/tip-ages | ageA | mean | beast3 | expected 0.0 | PASS | 0.00000 ± 0.0 (ESS 901) |
| prior/tip-ages | ageA | mean | beastx | expected 0.0 | PASS | 0.00000 ± 0.0 (ESS 901) |
| prior/tip-ages | ageA | variance | beast3 | expected 0.0 | PASS | 0.00000 ± 0.0 (ESS 901) |
| prior/tip-ages | ageA | variance | beastx | expected 0.0 | PASS | 0.00000 ± 0.0 (ESS 901) |
| prior/tip-ages | ageD | mean | beast3 | expected 9.75 | PASS | 9.75000 ± 0.0 (ESS 901) |
| prior/tip-ages | ageD | mean | beastx | expected 9.75 | PASS | 9.75000 ± 0.0 (ESS 901) |
| prior/tip-ages | ageD | variance | beast3 | expected 0.0 | PASS | 0.00000 ± 0.0 (ESS 901) |
| prior/tip-ages | ageD | variance | beastx | expected 0.0 | PASS | 0.00000 ± 0.0 (ESS 901) |
| prior/tip-ages | ageE | mean | beast3 | expected 14.25 | PASS | 14.2500 ± 0.0 (ESS 901) |
| prior/tip-ages | ageE | mean | beastx | expected 14.25 | PASS | 14.2500 ± 0.0 (ESS 901) |
| prior/tip-ages | ageE | variance | beast3 | expected 0.0 | PASS | 0.00000 ± 0.0 (ESS 901) |
| prior/tip-ages | ageE | variance | beastx | expected 0.0 | PASS | 0.00000 ± 0.0 (ESS 901) |
| prior/transformed | xOffset | mean | beast3 | expected 1.0 | PASS | 1.00959 ± 0.015 (ESS 9105) |
| prior/transformed | xOffset | mean | beastx | expected 1.0 | PASS | 1.01985 ± 0.015 (ESS 8716) |
| prior/transformed | xOffset | variance | beast3 | expected 2.0 | PASS | 1.95045 ± 0.045 (ESS 9291) |
| prior/transformed | xOffset | variance | beastx | expected 2.0 | PASS | 1.97880 ± 0.049 (ESS 9138) |
| prior/transformed | xTruncatedCauchy | mean | beast3 | expected 0.251498631659405 | PASS | 0.247252 ± 0.012 (ESS 9476) |
| prior/transformed | xTruncatedCauchy | mean | beastx | expected 0.251498631659405 | PASS | 0.249357 ± 0.012 (ESS 8980) |
| prior/transformed | xTruncatedCauchy | variance | beast3 | expected 1.402873759904164 | PASS | 1.37822 ± 0.022 (ESS 9527) |
| prior/transformed | xTruncatedCauchy | variance | beastx | expected 1.402873759904164 | PASS | 1.39638 ± 0.023 (ESS 8744) |
| prior/transformed | xTruncatedLower | mean | beast3 | expected 2.018320867674067 | PASS | 1.99886 ± 0.015 (ESS 8560) |
| prior/transformed | xTruncatedLower | mean | beastx | expected 2.018320867674067 | PASS | 2.00723 ± 0.015 (ESS 8530) |
| prior/transformed | xTruncatedLower | variance | beast3 | expected 1.944701742785468 | PASS | 1.93721 ± 0.034 (ESS 8035) |
| prior/transformed | xTruncatedLower | variance | beastx | expected 1.944701742785468 | PASS | 1.95736 ± 0.032 (ESS 8784) |
| prior/transformed | xTruncatedTwoSided | mean | beast3 | expected 0.22963717909132897 | PASS | 0.235447 ± 0.0079 (ESS 8270) |
| prior/transformed | xTruncatedTwoSided | mean | beastx | expected 0.22963717909132897 | PASS | 0.239527 ± 0.0074 (ESS 9444) |
| prior/transformed | xTruncatedTwoSided | variance | beast3 | expected 0.5197625392115338 | PASS | 0.514404 ± 0.0061 (ESS 8984) |
| prior/transformed | xTruncatedTwoSided | variance | beastx | expected 0.5197625392115338 | PASS | 0.511915 ± 0.0061 (ESS 9025) |
| prior/vector | xBeta.1 | mean | beast3 | expected 0.2857142857142857 | PASS | 0.283387 ± 0.0017 (ESS 8503) |
| prior/vector | xBeta.1 | mean | beastx | expected 0.2857142857142857 | PASS | 0.285428 ± 0.0017 (ESS 8658) |
| prior/vector | xBeta.1 | variance | beast3 | expected 0.025510204081632654 | PASS | 0.0256036 ± 0.00036 (ESS 9192) |
| prior/vector | xBeta.1 | variance | beastx | expected 0.025510204081632654 | PASS | 0.0255996 ± 0.00038 (ESS 9017) |
| prior/vector | xBeta.2 | mean | beast3 | expected 0.2857142857142857 | PASS | 0.286216 ± 0.0017 (ESS 8833) |
| prior/vector | xBeta.2 | mean | beastx | expected 0.2857142857142857 | PASS | 0.286095 ± 0.0017 (ESS 8842) |
| prior/vector | xBeta.2 | variance | beast3 | expected 0.025510204081632654 | PASS | 0.0263872 ± 0.00038 (ESS 8948) |
| prior/vector | xBeta.2 | variance | beastx | expected 0.025510204081632654 | PASS | 0.0250959 ± 0.00036 (ESS 8790) |
| prior/vector | xBeta.3 | mean | beast3 | expected 0.2857142857142857 | PASS | 0.282361 ± 0.0016 (ESS 9130) |
| prior/vector | xBeta.3 | mean | beastx | expected 0.2857142857142857 | PASS | 0.288340 ± 0.0018 (ESS 8068) |
| prior/vector | xBeta.3 | variance | beast3 | expected 0.025510204081632654 | PASS | 0.0247913 ± 0.00036 (ESS 8929) |
| prior/vector | xBeta.3 | variance | beastx | expected 0.025510204081632654 | PASS | 0.0258413 ± 0.00038 (ESS 8736) |
| prior/vector | xDirichlet.1 | mean | beast3 | expected 0.1 | PASS | 0.0990296 ± 0.00099 (ESS 8438) |
| prior/vector | xDirichlet.1 | mean | beastx | expected 0.1 | PASS | 0.100642 ± 0.00095 (ESS 9174) |
| prior/vector | xDirichlet.1 | variance | beast3 | expected 0.008181818181818182 | PASS | 0.00835100 ± 0.00020 (ESS 8804) |
| prior/vector | xDirichlet.1 | variance | beastx | expected 0.008181818181818182 | PASS | 0.00823980 ± 0.00018 (ESS 9088) |
| prior/vector | xDirichlet.2 | mean | beast3 | expected 0.2 | PASS | 0.201310 ± 0.0013 (ESS 9222) |
| prior/vector | xDirichlet.2 | mean | beastx | expected 0.2 | PASS | 0.199951 ± 0.0013 (ESS 8895) |
| prior/vector | xDirichlet.2 | variance | beast3 | expected 0.014545454545454545 | PASS | 0.0148216 ± 0.00025 (ESS 8992) |
| prior/vector | xDirichlet.2 | variance | beastx | expected 0.014545454545454545 | PASS | 0.0143447 ± 0.00025 (ESS 8695) |
| prior/vector | xDirichlet.3 | mean | beast3 | expected 0.3 | PASS | 0.298508 ± 0.0015 (ESS 8770) |
| prior/vector | xDirichlet.3 | mean | beastx | expected 0.3 | PASS | 0.299225 ± 0.0015 (ESS 8980) |
| prior/vector | xDirichlet.3 | variance | beast3 | expected 0.019090909090909092 | PASS | 0.0189211 ± 0.00028 (ESS 8523) |
| prior/vector | xDirichlet.3 | variance | beastx | expected 0.019090909090909092 | PASS | 0.0191851 ± 0.00027 (ESS 9144) |
| prior/vector | xDirichlet.4 | mean | beast3 | expected 0.4 | PASS | 0.401152 ± 0.0016 (ESS 8870) |
| prior/vector | xDirichlet.4 | mean | beastx | expected 0.4 | PASS | 0.400182 ± 0.0016 (ESS 9059) |
| prior/vector | xDirichlet.4 | variance | beast3 | expected 0.021818181818181816 | PASS | 0.0220740 ± 0.00030 (ESS 8556) |
| prior/vector | xDirichlet.4 | variance | beastx | expected 0.021818181818181816 | PASS | 0.0218069 ± 0.00030 (ESS 8721) |
| prior/vector | xGamma.1 | mean | beast3 | expected 0.6666666666666666 | PASS | 0.667673 ± 0.0050 (ESS 9272) |
| prior/vector | xGamma.1 | mean | beastx | expected 0.6666666666666666 | PASS | 0.665408 ± 0.0050 (ESS 8419) |
| prior/vector | xGamma.1 | variance | beast3 | expected 0.2222222222222222 | PASS | 0.230754 ± 0.0055 (ESS 9145) |
| prior/vector | xGamma.1 | variance | beastx | expected 0.2222222222222222 | PASS | 0.214409 ± 0.0048 (ESS 8254) |
| prior/vector | xGamma.2 | mean | beast3 | expected 0.6666666666666666 | PASS | 0.660461 ± 0.0049 (ESS 8962) |
| prior/vector | xGamma.2 | mean | beastx | expected 0.6666666666666666 | PASS | 0.666762 ± 0.0051 (ESS 8385) |
| prior/vector | xGamma.2 | variance | beast3 | expected 0.2222222222222222 | PASS | 0.212603 ± 0.0049 (ESS 9078) |
| prior/vector | xGamma.2 | variance | beastx | expected 0.2222222222222222 | PASS | 0.216106 ± 0.0055 (ESS 8542) |
| prior/vector | xGamma.3 | mean | beast3 | expected 0.6666666666666666 | PASS | 0.666926 ± 0.0051 (ESS 8328) |
| prior/vector | xGamma.3 | mean | beastx | expected 0.6666666666666666 | PASS | 0.671620 ± 0.0052 (ESS 8665) |
| prior/vector | xGamma.3 | variance | beast3 | expected 0.2222222222222222 | PASS | 0.216350 ± 0.0049 (ESS 8794) |
| prior/vector | xGamma.3 | variance | beastx | expected 0.2222222222222222 | PASS | 0.233984 ± 0.0060 (ESS 8136) |
| prior/vector | xNormal.1 | mean | beast3 | expected 1.0 | PASS | 0.961999 ± 0.021 (ESS 9272) |
| prior/vector | xNormal.1 | mean | beastx | expected 1.0 | PASS | 0.994836 ± 0.021 (ESS 9222) |
| prior/vector | xNormal.1 | variance | beast3 | expected 4.0 | PASS | 4.01657 ± 0.061 (ESS 9047) |
| prior/vector | xNormal.1 | variance | beastx | expected 4.0 | PASS | 3.97017 ± 0.059 (ESS 8764) |
| prior/vector | xNormal.2 | mean | beast3 | expected 1.0 | PASS | 0.992070 ± 0.021 (ESS 8948) |
| prior/vector | xNormal.2 | mean | beastx | expected 1.0 | PASS | 0.992497 ± 0.021 (ESS 9125) |
| prior/vector | xNormal.2 | variance | beast3 | expected 4.0 | PASS | 3.97419 ± 0.060 (ESS 8388) |
| prior/vector | xNormal.2 | variance | beastx | expected 4.0 | PASS | 3.93849 ± 0.060 (ESS 8864) |
| prior/vector | xNormal.3 | mean | beast3 | expected 1.0 | PASS | 0.977419 ± 0.021 (ESS 8844) |
| prior/vector | xNormal.3 | mean | beastx | expected 1.0 | PASS | 1.01447 ± 0.022 (ESS 8695) |
| prior/vector | xNormal.3 | variance | beast3 | expected 4.0 | PASS | 3.92809 ± 0.062 (ESS 8144) |
| prior/vector | xNormal.3 | variance | beastx | expected 4.0 | PASS | 4.04505 ± 0.061 (ESS 8629) |
| prior/vector | xPoisson.1 | mean | beast3 | expected 2.5 | PASS | 2.50250 ± 0.017 (ESS 8665) |
| prior/vector | xPoisson.1 | mean | beastx | expected 2.5 | PASS | 2.51272 ± 0.017 (ESS 8789) |
| prior/vector | xPoisson.1 | variance | beast3 | expected 2.5 | PASS | 2.45330 ± 0.043 (ESS 8117) |
| prior/vector | xPoisson.1 | variance | beastx | expected 2.5 | PASS | 2.49403 ± 0.042 (ESS 8816) |
| prior/vector | xPoisson.2 | mean | beast3 | expected 2.5 | PASS | 2.50650 ± 0.016 (ESS 9477) |
| prior/vector | xPoisson.2 | mean | beastx | expected 2.5 | PASS | 2.49483 ± 0.017 (ESS 8933) |
| prior/vector | xPoisson.2 | variance | beast3 | expected 2.5 | PASS | 2.48060 ± 0.041 (ESS 8857) |
| prior/vector | xPoisson.2 | variance | beastx | expected 2.5 | PASS | 2.54350 ± 0.041 (ESS 8834) |
| prior/vector | xPoisson.3 | mean | beast3 | expected 2.5 | PASS | 2.49972 ± 0.017 (ESS 9051) |
| prior/vector | xPoisson.3 | mean | beastx | expected 2.5 | PASS | 2.47717 ± 0.017 (ESS 8971) |
| prior/vector | xPoisson.3 | variance | beast3 | expected 2.5 | PASS | 2.47153 ± 0.041 (ESS 9186) |
| prior/vector | xPoisson.3 | variance | beastx | expected 2.5 | PASS | 2.48056 ± 0.044 (ESS 8134) |
| prior/weighted-dirichlet-site-counts | r.1 | mean | beast3 | expected 2.993333333333333 | PASS | 2.99937 ± 0.0054 (ESS 88551) |
| prior/weighted-dirichlet-site-counts | r.1 | variance | beast3 | expected 2.5600126984126983 | PASS | 2.57014 ± 0.011 (ESS 90054) |
| prior/weighted-dirichlet-site-counts | r.2 | mean | beast3 | expected 2.245 | PASS | 2.24336 ± 0.0028 (ESS 88902) |
| prior/weighted-dirichlet-site-counts | r.2 | variance | beast3 | expected 0.7200035714285714 | PASS | 0.718527 ± 0.0028 (ESS 89002) |
| prior/weighted-dirichlet-site-counts | r.3 | mean | beast3 | expected 0.25027870680044595 | PASS | 0.249818 ± 0.00070 (ESS 90592) |
| prior/weighted-dirichlet-site-counts | r.3 | variance | beast3 | expected 0.04474245076978827 | PASS | 0.0447419 ± 0.00026 (ESS 90833) |
| prior/weighted-dirichlet | rInt.1 | mean | beast3 | expected 1.28 | PASS | 1.28370 ± 0.0067 (ESS 9097) |
| prior/weighted-dirichlet | rInt.1 | variance | beast3 | expected 0.4096 | PASS | 0.402851 ± 0.0048 (ESS 9393) |
| prior/weighted-dirichlet | rInt.2 | mean | beast3 | expected 6.4 | PASS | 6.37530 ± 0.033 (ESS 9111) |
| prior/weighted-dirichlet | rInt.2 | variance | beast3 | expected 10.24 | PASS | 10.1483 ± 0.12 (ESS 9125) |
| prior/weighted-dirichlet | rInt.3 | mean | beast3 | expected 1.6 | PASS | 1.60311 ± 0.014 (ESS 9023) |
| prior/weighted-dirichlet | rInt.3 | variance | beast3 | expected 1.7066666666666668 | PASS | 1.68412 ± 0.028 (ESS 9205) |
| prior/weighted-dirichlet | rReal.1 | mean | beast3 | expected 0.5 | PASS | 0.495980 ± 0.0044 (ESS 8802) |
| prior/weighted-dirichlet | rReal.1 | variance | beast3 | expected 0.17857142857142858 | PASS | 0.172510 ± 0.0032 (ESS 9012) |
| prior/weighted-dirichlet | rReal.2 | mean | beast3 | expected 2.0 | PASS | 2.01268 ± 0.011 (ESS 8930) |
| prior/weighted-dirichlet | rReal.2 | variance | beast3 | expected 1.1428571428571428 | PASS | 1.14682 ± 0.016 (ESS 8978) |
| prior/weighted-dirichlet | rReal.3 | mean | beast3 | expected 1.0 | PASS | 0.998452 ± 0.0041 (ESS 8475) |
| prior/weighted-dirichlet | rReal.3 | variance | beast3 | expected 0.14285714285714285 | PASS | 0.141393 ± 0.0018 (ESS 8621) |
| prior/yule-root-age | abHeight | mean | beast3 | expected 0.9891271398138853 | PASS | 0.988712 ± 0.0057 (ESS 8677) |
| prior/yule-root-age | abHeight | mean | beastx | expected 0.9891271398138853 | PASS | 0.994259 ± 0.0057 (ESS 8570) |
| prior/yule-root-age | abHeight | variance | beast3 | expected 0.2815080198004577 | PASS | 0.280198 ± 0.0024 (ESS 8006) |
| prior/yule-root-age | abHeight | variance | beastx | expected 0.2815080198004577 | PASS | 0.282923 ± 0.0023 (ESS 9070) |
| prior/yule-root-age | abcdHeight | mean | beast3 | expected 1.3505726611769817 | PASS | 1.35110 ± 0.0033 (ESS 9032) |
| prior/yule-root-age | abcdHeight | mean | beastx | expected 1.3505726611769817 | PASS | 1.34582 ± 0.0037 (ESS 7658) |
| prior/yule-root-age | abcdHeight | variance | beast3 | expected 0.1009363150658209 | PASS | 0.100351 ± 0.0023 (ESS 9024) |
| prior/yule-root-age | abcdHeight | variance | beastx | expected 0.1009363150658209 | PASS | 0.104996 ± 0.0026 (ESS 7841) |
| prior/yule-sampled-root-age | abHeight | mean | beast3 | expected 1.009271683991357 | PASS | 1.01759 ± 0.0067 (ESS 9485) |
| prior/yule-sampled-root-age | abHeight | mean | beastx | expected 1.009271683991357 | PASS | 1.01571 ± 0.0069 (ESS 8981) |
| prior/yule-sampled-root-age | abHeight | variance | beast3 | expected 0.41861077407182345 | PASS | 0.420321 ± 0.0064 (ESS 9166) |
| prior/yule-sampled-root-age | abHeight | variance | beastx | expected 0.41861077407182345 | PASS | 0.424558 ± 0.0064 (ESS 8977) |
| prior/yule-sampled-root-age | abcdHeight | mean | beast3 | expected 1.3942661644455565 | PASS | 1.39536 ± 0.0059 (ESS 8947) |
| prior/yule-sampled-root-age | abcdHeight | mean | beastx | expected 1.3942661644455565 | PASS | 1.39615 ± 0.0058 (ESS 8951) |
| prior/yule-sampled-root-age | abcdHeight | variance | beast3 | expected 0.30179914864772406 | PASS | 0.306312 ± 0.0056 (ESS 9062) |
| prior/yule-sampled-root-age | abcdHeight | variance | beastx | expected 0.30179914864772406 | PASS | 0.305621 ± 0.0056 (ESS 8929) |
| prior/yule-sampled-root-age | crownAge | mean | beast3 | expected 1.5604901958326667 | PASS | 1.56281 ± 0.0051 (ESS 8931) |
| prior/yule-sampled-root-age | crownAge | mean | beastx | expected 1.5604901958326667 | PASS | 1.57004 ± 0.0052 (ESS 8647) |
| prior/yule-sampled-root-age | crownAge | variance | beast3 | expected 0.22932659063954275 | PASS | 0.231220 ± 0.0047 (ESS 9205) |
| prior/yule-sampled-root-age | crownAge | variance | beastx | expected 0.22932659063954275 | PASS | 0.230550 ± 0.0047 (ESS 9096) |
| prior/yule-sampled-root-age | rootHeight | mean | beast3 | expected 1.5604901958326667 | PASS | 1.56281 ± 0.0051 (ESS 8931) |
| prior/yule-sampled-root-age | rootHeight | mean | beastx | expected 1.5604901958326667 | PASS | 1.57004 ± 0.0052 (ESS 8647) |
| prior/yule-sampled-root-age | rootHeight | variance | beast3 | expected 0.22932659063954275 | PASS | 0.231220 ± 0.0047 (ESS 9205) |
| prior/yule-sampled-root-age | rootHeight | variance | beastx | expected 0.22932659063954275 | PASS | 0.230550 ± 0.0047 (ESS 9096) |
| prior/yule | abHeight | mean | beast3 | expected 0.6043367346938775 | PASS | 0.603404 ± 0.0042 (ESS 8376) |
| prior/yule | abHeight | mean | beastx | expected 0.6043367346938775 | PASS | 0.606061 ± 0.0043 (ESS 8013) |
| prior/yule | abHeight | variance | beast3 | expected 0.14851526707621843 | PASS | 0.150101 ± 0.0029 (ESS 9162) |
| prior/yule | abHeight | variance | beastx | expected 0.14851526707621843 | PASS | 0.147447 ± 0.0028 (ESS 8947) |
| prior/yule | rootHeight | mean | beast3 | expected 0.8589285714285714 | PASS | 0.853990 ± 0.0038 (ESS 9141) |
| prior/yule | rootHeight | mean | beastx | expected 0.8589285714285714 | PASS | 0.857790 ± 0.0039 (ESS 8588) |
| prior/yule | rootHeight | variance | beast3 | expected 0.13185551303854876 | PASS | 0.131185 ± 0.0028 (ESS 8591) |
| prior/yule | rootHeight | variance | beastx | expected 0.13185551303854876 | PASS | 0.129772 ± 0.0026 (ESS 8353) |
| tree/birth-death | diversificationRate | mean | beastx | beast3 | PASS | 6.56275 ± 0.024 (ESS 7160) vs 6.58446 ± 0.022 (ESS 8917) |
| tree/birth-death | diversificationRate | variance | beastx | beast3 | PASS | 4.29332 ± 0.088 (ESS 6455) vs 4.36064 ± 0.074 (ESS 9213) |
| tree/birth-death | likelihood | mean | beastx | beast3 | PASS | -6437.36 ± 0.025 (ESS 8975) vs -6437.41 ± 0.025 (ESS 8904) |
| tree/birth-death | tree.height | mean | beastx | beast3 | PASS | 0.225841 ± 0.00011 (ESS 7018) vs 0.225962 ± 9.7e-05 (ESS 8534) |
| tree/birth-death | tree.height | variance | beastx | beast3 | PASS | 8.12654e-05 ± 1.2e-06 (ESS 9026) vs 8.08083e-05 ± 1.2e-06 (ESS 8794) |
| tree/birth-death | tree.treeLength | mean | beastx | beast3 | PASS | 1.44038 ± 0.00047 (ESS 8397) vs 1.44167 ± 0.00045 (ESS 9092) |
| tree/birth-death | turnover | mean | beastx | beast3 | PASS | 0.228100 ± 0.00099 (ESS 7934) vs 0.229163 ± 0.00096 (ESS 8710) |
| tree/birth-death | turnover | variance | beastx | beast3 | PASS | 0.00779765 ± 0.00017 (ESS 8470) vs 0.00803508 ± 0.00017 (ESS 8003) |
| tree/calibration | birthRate | mean | beastx | beast3 | PASS | 0.0295867 ± 0.00010 (ESS 7360) vs 0.0294096 ± 0.00010 (ESS 7817) |
| tree/calibration | birthRate | variance | beastx | beast3 | PASS | 8.06435e-05 ± 1.7e-06 (ESS 7073) vs 7.86115e-05 ± 1.5e-06 (ESS 8923) |
| tree/calibration | clockRate | mean | beastx | beast3 | PASS | 0.00383823 ± 4.3e-06 (ESS 8742) vs 0.00383987 ± 5.7e-06 (ESS 4907) |
| tree/calibration | clockRate | variance | beastx | beast3 | PASS | 1.64174e-07 ± 1.9e-09 (ESS 9012) vs 1.58140e-07 ± 1.9e-09 (ESS 8921) |
| tree/calibration | posterior | mean | beastx | beast3 | PASS | -6483.54 ± 0.029 (ESS 8474) vs -6483.54 ± 0.030 (ESS 7823) |
| tree/calibration | tree.height | mean | beastx | beast3 | PASS | 59.4201 ± 0.061 (ESS 8985) vs 59.4164 ± 0.082 (ESS 4830) |
| tree/calibration | tree.height | variance | beastx | beast3 | PASS | 33.0812 ± 0.32 (ESS 8591) vs 32.1501 ± 0.33 (ESS 8438) |
| tree/calibration | tree.treeLength | mean | beastx | beast3 | PASS | 379.453 ± 0.40 (ESS 8846) vs 379.357 ± 0.55 (ESS 4721) |
| tree/coalescent | likelihood | mean | beastx | beast3 | PASS | -6437.42 ± 0.026 (ESS 8763) vs -6437.45 ± 0.026 (ESS 8969) |
| tree/coalescent | populationSize | mean | beastx | beast3 | PASS | 0.477353 ± 0.0017 (ESS 7489) vs 0.476497 ± 0.0016 (ESS 9131) |
| tree/coalescent | populationSize | variance | beastx | beast3 | PASS | 0.0217593 ± 0.00057 (ESS 6598) vs 0.0225550 ± 0.00055 (ESS 8669) |
| tree/coalescent | prior | mean | beastx | beast3 | PASS | -2.82321 ± 0.011 (ESS 7302) vs -2.82590 ± 0.010 (ESS 8100) |
| tree/coalescent | tree.height | mean | beastx | beast3 | PASS | 0.226952 ± 9.9e-05 (ESS 8594) vs 0.226938 ± 9.6e-05 (ESS 9126) |
| tree/coalescent | tree.height | variance | beastx | beast3 | PASS | 8.50868e-05 ± 1.3e-06 (ESS 9199) vs 8.41842e-05 ± 1.3e-06 (ESS 8628) |
| tree/coalescent | tree.treeLength | mean | beastx | beast3 | PASS | 1.44223 ± 0.00047 (ESS 8788) vs 1.44256 ± 0.00046 (ESS 8945) |
| tree/exponential-growth | growthRate | mean | beastx | beast3 | PASS | 11.4398 ± 0.067 (ESS 3845) vs 11.4781 ± 0.046 (ESS 8311) |
| tree/exponential-growth | growthRate | variance | beastx | beast3 | PASS | 17.3482 ± 0.32 (ESS 6074) vs 17.3457 ± 0.27 (ESS 8746) |
| tree/exponential-growth | likelihood | mean | beastx | beast3 | PASS | -6437.41 ± 0.027 (ESS 7990) vs -6437.36 ± 0.026 (ESS 8639) |
| tree/exponential-growth | populationSize | mean | beastx | beast3 | PASS | 1.11496 ± 0.0098 (ESS 3280) vs 1.11990 ± 0.0061 (ESS 8546) |
| tree/exponential-growth | populationSize | variance | beastx | beast3 | PASS | 0.314657 ± 0.014 (ESS 3928) vs 0.317157 ± 0.012 (ESS 9058) |
| tree/exponential-growth | prior | mean | beastx | beast3 | PASS | -3.66417 ± 0.018 (ESS 4672) vs -3.65488 ± 0.013 (ESS 9038) |
| tree/exponential-growth | tree.height | mean | beastx | beast3 | PASS | 0.226014 ± 9.7e-05 (ESS 8698) vs 0.226147 ± 9.6e-05 (ESS 8944) |
| tree/exponential-growth | tree.height | variance | beastx | beast3 | PASS | 8.22161e-05 ± 1.3e-06 (ESS 8017) vs 8.22709e-05 ± 1.2e-06 (ESS 8718) |
| tree/exponential-growth | tree.treeLength | mean | beastx | beast3 | PASS | 1.44036 ± 0.00046 (ESS 8956) vs 1.44097 ± 0.00045 (ESS 9105) |
| tree/skyline | likelihood | mean | beastx | beast3 | PASS | -6437.41 ± 0.026 (ESS 8408) vs -6437.42 ± 0.028 (ESS 7509) |
| tree/skyline | populationSizes.1 | mean | beastx | beast3 | PASS | 0.999424 ± 0.013 (ESS 1949) vs 1.00592 ± 0.0065 (ESS 9115) |
| tree/skyline | populationSizes.1 | variance | beastx | beast3 | PASS | 0.337605 ± 0.029 (ESS 1590) vs 0.383976 ± 0.019 (ESS 9112) |
| tree/skyline | populationSizes.2 | mean | beastx | beast3 | PASS | 0.490141 ± 0.0078 (ESS 1299) vs 0.488608 ± 0.0028 (ESS 8615) |
| tree/skyline | populationSizes.2 | variance | beastx | beast3 | PASS | 0.0780562 ± 0.019 (ESS 1173) vs 0.0687231 ± 0.0037 (ESS 8805) |
| tree/skyline | populationSizes.3 | mean | beastx | beast3 | PASS | 0.146393 ± 0.0029 (ESS 1448) vs 0.145266 ± 0.0011 (ESS 7688) |
| tree/skyline | populationSizes.3 | variance | beastx | beast3 | PASS | 0.0120465 ± 0.0024 (ESS 1174) vs 0.00965482 ± 0.00047 (ESS 8734) |
| tree/skyline | prior | mean | beastx | beast3 | PASS | 0.219652 ± 0.041 (ESS 2079) vs 0.206780 ± 0.020 (ESS 8582) |
| tree/skyline | tree.height | mean | beastx | beast3 | PASS | 0.226277 ± 9.7e-05 (ESS 8388) vs 0.226341 ± 9.4e-05 (ESS 8677) |
| tree/skyline | tree.height | variance | beastx | beast3 | PASS | 7.87762e-05 ± 1.2e-06 (ESS 9124) vs 7.62689e-05 ± 1.2e-06 (ESS 8796) |
| tree/skyline | tree.treeLength | mean | beastx | beast3 | PASS | 1.43993 ± 0.00047 (ESS 8389) vs 1.43967 ± 0.00045 (ESS 9075) |
| tree/tip-dates | clockRate | mean | beastx | beast3 | PASS | 0.00183380 ± 3.9e-06 (ESS 2555) vs 0.00184388 ± 2.4e-06 (ESS 6688) |
| tree/tip-dates | clockRate | variance | beastx | beast3 | PASS | 3.89786e-08 ± 7.9e-10 (ESS 5094) vs 3.89260e-08 ± 6.2e-10 (ESS 8115) |
| tree/tip-dates | likelihood | mean | beastx | beast3 | PASS | -2603.01 ± 0.043 (ESS 7379) vs -2603.03 ± 0.039 (ESS 8393) |
| tree/tip-dates | populationSize | mean | beastx | beast3 | PASS | 26.5938 ± 0.12 (ESS 3764) vs 26.3731 ± 0.079 (ESS 8365) |
| tree/tip-dates | populationSize | variance | beastx | beast3 | PASS | 52.2592 ± 1.6 (ESS 4834) vs 52.3356 ± 1.2 (ESS 8791) |
| tree/tip-dates | prior | mean | beastx | beast3 | PASS | -88.4412 ± 0.069 (ESS 2325) vs -88.2873 ± 0.039 (ESS 7096) |
| tree/tip-dates | tree.height | mean | beastx | beast3 | PASS | 58.0989 ± 0.059 (ESS 3148) vs 57.9783 ± 0.049 (ESS 4596) |
| tree/tip-dates | tree.height | variance | beastx | beast3 | PASS | 10.9222 ± 0.26 (ESS 5132) vs 10.8287 ± 0.26 (ESS 5851) |
| tree/tip-dates | tree.treeLength | mean | beastx | beast3 | PASS | 248.244 ± 0.49 (ESS 2188) vs 247.154 ± 0.29 (ESS 5855) |
| tree/yule | birthRate | mean | beastx | beast3 | PASS | 7.61409 ± 0.027 (ESS 6738) vs 7.67037 ± 0.024 (ESS 9079) |
| tree/yule | birthRate | variance | beastx | beast3 | PASS | 4.94137 ± 0.092 (ESS 7645) vs 5.14078 ± 0.098 (ESS 8189) |
| tree/yule | likelihood | mean | beastx | beast3 | PASS | -6437.41 ± 0.025 (ESS 9003) vs -6437.41 ± 0.025 (ESS 9235) |
| tree/yule | prior | mean | beastx | beast3 | PASS | 7.93649 ± 0.0087 (ESS 8116) vs 7.93330 ± 0.0087 (ESS 8875) |
| tree/yule | tree.height | mean | beastx | beast3 | PASS | 0.225993 ± 9.7e-05 (ESS 8751) vs 0.225699 ± 9.6e-05 (ESS 8868) |
| tree/yule | tree.height | variance | beastx | beast3 | PASS | 8.25923e-05 ± 1.3e-06 (ESS 9028) vs 8.25620e-05 ± 1.3e-06 (ESS 8887) |
| tree/yule | tree.treeLength | mean | beastx | beast3 | PASS | 1.44217 ± 0.00047 (ESS 8888) vs 1.44119 ± 0.00046 (ESS 9008) |
