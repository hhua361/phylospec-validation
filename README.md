# PhyloSpec cross-engine validation

Checks that a PhyloSpec model gives the same, correct answer on every engine. Each example is
run through the PhyloSpec command line with BEAST 3 and BEAST X, and its traces are compared with
a known answer or with each other.

## Layout

```text
phylospec-validation/
├── pom.xml
├── src/main/java/org/phylospec/validation/   # the runner and the comparison
├── src/test/java/org/phylospec/validation/   # unit tests of the framework
├── examples/                                 # one directory per example, see examples/README.md
├── results/                                  # latest run of each example per engine (not committed)
└── reports/report.md                         # coverage and every check (committed)
```

## Requirements

- Java 25 and Maven.
- The PhyloSpec CLI distribution (see `docs/beast3-cli.md` in the PhyloSpec repository). Note the
  PhyloSpec commit it was built from; `run` records the CLI's `--version` in the report.

## Usage

From the repository root:

```sh
mvn -q package
export PHYLOSPEC_CLI=/path/to/phylospec-beast3-0.0.1-SNAPSHOT/bin/phylospec

java -jar target/phylospec-validation.jar run                 # all examples
java -jar target/phylospec-validation.jar run prior/normal    # one example
java -jar target/phylospec-validation.jar compare             # writes reports/report.md
```

`run` replaces `results/<example>/<engine>/` with a fresh `phylospec run --engine <engine>`.
`compare` reads the trace in each `output/` directory and needs no CLI, so a comparison can be
repeated without running MCMC again. `compare` with example names reports only those examples.

## How results are compared

For each check, the first `burnin` fraction of the samples is discarded. The mean or variance is
then estimated with its Monte Carlo standard error, sd / sqrt(ESS), where the effective sample
size (ESS) accounts for autocorrelation.

| Status | Meaning |
| --- | --- |
| `PASS` | Within 4 standard errors of the expected value, or of the first engine |
| `FAIL` | Further apart, or the column is missing from the trace |
| `LOW_ESS` | Fewer than 200 effective samples: increase `chainLength` and run again |
| `NOT_RUN` | No trace for this engine yet |

A correct engine fails a 4-standard-error check by chance about once in 16,000 checks.
