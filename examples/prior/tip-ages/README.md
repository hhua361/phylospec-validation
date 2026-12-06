# prior/tip-ages

Template T3, tree prior: five taxa read with their sampling dates from a FASTA file, on a
constant-size coalescent tree sampled without data. Three tip ages are logged with
`age(node, tree)`. The example checks two generators that no other example logs:

- `fromFasta(..., date=parse(regex=...))` reads a sampling date from each sequence name;
- `age(node, tree)` gives a tip's age, its height above the youngest tip.

## Data

`data/dated.fasta` holds five 10-site sequences named `<taxon>_<year>`. The regex
`.*_(\d+(?:\.\d+)?)$` reads the year after the last underscore, decimals included.

| Taxon | Date | Age |
| --- | --- | --- |
| `a_2000` | 2000 | 0 |
| `b_2000` | 2000 | 0 |
| `c_1995.5` | 1995.5 | 4.5 |
| `d_1990.25` | 1990.25 | 9.75 |
| `e_1985.75` | 1985.75 | 14.25 |

The dates are absolute, so a tip's age is the youngest date, 2000, minus its own date. The
sequences are not used: there is no tree likelihood.

## What is compared

A tip's age does not depend on the tree, so each logged age must equal its value in every
sample. Each age's mean is checked against its value and its variance against zero. A constant
column has standard error zero, so both checks are exact: a single differing sample fails.

| Logged value | Definition | Expected |
| --- | --- | --- |
| `ageA` | `age("a_2000", tree)` | 0 |
| `ageD` | `age("d_1990.25", tree)` | 9.75 |
| `ageE` | `age("e_1985.75", tree)` | 14.25 |

`a` is the youngest tip, so its age checks that the youngest date maps to 0. `d` and `e` check
decimal dates. An engine that read the dates as ages, or took the oldest date as the present,
would give different values and fail.

The tree itself is not compared: `prior/coalescent` covers the coalescent on contemporaneous
tips, and `tree/tip-dates` the dated coalescent density.

## Logging

BEAST X logs a computed value only in a `fileLogger`, so each age has its own. BEAST 3 logs
values of different functions only in separate loggers, and names each value after its
function, not its variable: the three columns are `age_3` (in `age-a.log`), `age_2`
(`age-d.log`) and `age` (`age-e.log`), the same in repeated runs. The manifest maps them to the
variable names. BEAST X names them `ageA`, `ageD` and `ageE`, and writes the age of `a` as
`-0.0`, which equals 0.

The ages do not change, so 100,000 steps logged every 100 are enough.
