# Validation report

Generated on 2026-11-30 with:

```text
PhyloSpec BEAST 3 integration 0.0.1-SNAPSHOT
BEAST runtime v2.8.0 beta7
```

## Coverage

| Generator | Examples | Status |
| --- | --- | --- |
| Bernoulli | prior/discrete, prior/hierarchical | PASS |
| Beta | prior/continuous, prior/hierarchical | PASS |
| Binomial | prior/discrete, prior/hierarchical | PASS |
| Categorical | prior/discrete | PASS |
| Cauchy | prior/transformed | PASS |
| Dirichlet | fixed-tree/hky | PASS |
| DiscreteUniform | prior/discrete | PASS |
| Exponential | prior/continuous, prior/hierarchical | PASS |
| Gamma | prior/continuous, prior/hierarchical, prior/transformed | PASS |
| Geometric | prior/discrete | PASS |
| IID | prior/derived, prior/derived-integer-sum | PASS |
| LogNormal(logMean) | prior/continuous, prior/hierarchical | PASS |
| LogNormal(mean) | prior/continuous | PASS |
| Normal | prior/continuous, prior/hierarchical, prior/transformed | PASS |
| Offset | prior/hierarchical, prior/transformed | PASS |
| PhyloCTMC | fixed-tree/hky, fixed-tree/jc69 | PASS |
| Poisson | prior/discrete, prior/hierarchical | PASS |
| StrictClock | fixed-tree/hky, fixed-tree/jc69 | PASS |
| Truncated | prior/transformed | PASS |
| Uniform | prior/continuous, prior/hierarchical | PASS |
| exp | prior/derived | PASS |
| fromNewick | fixed-tree/hky, fixed-tree/jc69 | PASS |
| fromNexus | fixed-tree/hky, fixed-tree/jc69 | PASS |
| hky | fixed-tree/hky | PASS |
| jc69 | fixed-tree/jc69 | PASS |
| log | prior/derived | PASS |
| repeat | fixed-tree/hky | PASS |
| sqrt | prior/derived | PASS |
| sum(Vector<Integer>) | prior/derived-integer-sum | PASS |
| sum(Vector<Real>) | prior/derived | PASS |

## Checks

| Example | Column | Statistic | Engine | Compared with | Status | Detail |
| --- | --- | --- | --- | --- | --- | --- |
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
| prior/derived-integer-sum | sumC | mean | beast3 | expected 6.0 | PASS | 6.01722 ± 0.026 (ESS 8966) |
| prior/derived-integer-sum | sumC | variance | beast3 | expected 6.0 | PASS | 6.02870 ± 0.098 (ESS 8849) |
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
