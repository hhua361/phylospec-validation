# Examples

Each example is a directory with exactly one `.phylospec` script and a `manifest.properties`.
Its name is the path below `examples/`, such as `prior/normal`.

| Directory | What it tests | Compared with |
| --- | --- | --- |
| `prior/` | One distribution or tree prior, sampled without data | Its known mean and variance |
| `baseline/` | A simple model with data, changing one generator at a time | The other engine |
| `composite/` | Realistic combinations of generators | The other engine |

## When to add an example

The suite follows the plan table, which has one row per generator overload, not a list of
examples. A row is complete when:

1. Every engine that supports the overload on PhyloSpec `main` passes at least one example that
   uses it. An engine without a tile for it gets no example; the row's notes name the missing
   tile.
2. Fixed and sampled arguments have separate examples only when an engine handles them through a
   different tile or operator.
3. The checks tell plausible errors apart: the README lists errors such as swapped weights or a
   missing term, and each one moves a checked moment beyond 4 standard errors.

Add an example only for:

- a generator new on `main`;
- a new code path for a supported overload, such as a new tile variant;
- a fix that changes how an engine samples, when no existing check would catch the old
  behaviour. If an example already covers the generator, add a check to it instead.

Do not add one for a generator that is out of scope, for a tile that is not finished, or for a
refactor.

When an engine gains a tile for a generator that already has an example, add the engine to that
example's `engines`, run it, and update the row. The expected values do not depend on the engine,
so nothing else changes.

Each question is checked in one place:

| What | Where |
| --- | --- |
| A tile's arguments, XML and error messages | Unit tests of the engine's integration |
| Build-time values, such as parsing, accessors and `linspace` | Unit tests |
| Type resolution and its performance | Unit tests of the core |
| The distribution the MCMC samples | This suite |

## An example directory

```text
examples/prior/normal/
├── normal.phylospec
├── manifest.properties
├── README.md            # what it tests and where the expected values come from
└── data/                # input files, if any, read relative to the script
```

Keep the data beside the script, so each example also runs on its own with the CLI.

The script's `mcmc` block sets `chainLength`, `defaultLogEvery` and `outputPrefix`. Leave out
`randomSeed`: the CLI then picks one and records it in `run.json`. To compare a tree, log a
named value such as `Age rootHeight = rootAge(tree=tree)` with a `fileLogger`. BEAST X names
its column `rootHeight`; BEAST 3 names a computed value after its function, so map its column
with `column.beast3.<name>` in the manifest.

Name the elements of a vector as BEAST 3 logs them, `baseFrequencies.1` to `baseFrequencies.4`.
BEAST X logs them as `baseFrequencies1` to `baseFrequencies4`; the comparison finds those too.

## manifest.properties

```properties
# Generators covered by this example, for the coverage table (required)
generators = Normal

# Engines to run (default: beast3, beastx); cross-engine checks compare with the first
engines = beast3, beastx

# Fraction of samples discarded at the start (default: 0.1)
burnin = 0.1

# Trace files in output/, only needed when a run writes several .log files; the columns of all
# the files listed are read together
# log = normal.log

# column.<engine>.<column> = <column in that engine's trace>, when the engine names it otherwise
# column.beast3.expZ = exp

# check.<column>.<mean|variance> = <expected value> or cross-engine
check.x.mean = 1.0
check.x.variance = 4.0
```
