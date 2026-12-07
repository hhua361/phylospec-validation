# prior/log-base

Template T1 (scalar prior). The `base` argument of `log`, which `prior/derived` does not use:

```
PositiveReal y ~ LogNormal(logMean=1.0, logSd=0.5)
Real lnY = log(x=y)
Real log2Y = log(x=y, base=2)
Real log10Y = log(x=y, base=10)
```

`y` is sampled without data, and the three logarithms of it are logged.

Checked on both engines:

| Column | Statistic | Expected |
| --- | --- | --- |
| `y` | mean | 3.080216848918031 |
| `y` | variance | 2.694758124344947 |
| `lnY` | mean | 1 |
| `lnY` | variance | 0.25 |
| `log2Y` | mean | 1.4426950408889634 |
| `log2Y` | variance | 0.5203422452514019 |
| `log10Y` | mean | 0.43429448190325176 |
| `log10Y` | variance | 0.04715292425290347 |

## Expected values

For y ~ LogNormal(1, 0.5), log(y) ~ Normal(1, 0.5), and the logarithm in base b is
log(y) / ln b ~ Normal(1 / ln b, 0.5 / ln b). The moments of `y` are those of the LogNormal,
exp(1 + 0.5^2/2) and (exp(0.5^2) - 1) exp(2 + 0.5^2).

`lnY` is checked with the bases, so a base that is ignored shows as a `log2Y` or `log10Y` equal to
`lnY`: a mean of 1 instead of 1.443 or 0.434, far outside the tolerance.

## How the engines compute it

- BEAST 3 keeps the logarithm of a sampled value live with `tiling.LogValue`, which takes the
  base as an input and divides the natural logarithm by ln b.
- BEAST X writes it as an RPN calculation, `log(x) / ln b`.

In a 1,000,000-step run of each engine, every logged `log2Y` and `log10Y` equals log(y) / ln 2
and log(y) / ln 10 of the `y` logged at the same state within 1e-15.

## Logging

BEAST 3 never logs computed values together with sampled variables, so `y` and the logarithms go
to separate loggers. The three logarithms share one logger because they are computed by the same
function. BEAST 3 names them `log`, `log_2` and `log_3`, in the order of the script; BEAST X names
them after their variables. The manifest maps the BEAST 3 names.

## Mixing

`y` is the only sampled variable, moved by one operator in each engine, and mixes fast. The chain runs 10,000,000 steps, logged every
1,000, which gives about 9,000 samples after burn-in.
