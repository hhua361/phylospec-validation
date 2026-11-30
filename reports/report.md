# Validation report

Generated on 2026-11-30 with:

```text
PhyloSpec BEAST 3 integration 0.0.1-SNAPSHOT
BEAST runtime v2.8.0 beta7
```

## Coverage

| Generator | Examples | Status |
| --- | --- | --- |
| Beta | prior/vector | PASS |
| Dirichlet | prior/vector | PASS |
| Gamma | prior/vector | PASS |
| IID | prior/vector | PASS |
| Normal | prior/vector | PASS |
| Poisson | prior/vector | PASS |

## Checks

| Example | Column | Statistic | Engine | Compared with | Status | Detail |
| --- | --- | --- | --- | --- | --- | --- |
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
