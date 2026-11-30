# Examples

Each example is a directory with exactly one `.phylospec` script and a `manifest.properties`.
Its name is the path below `examples/`, such as `prior/normal`.

| Directory | What it tests | Compared with |
| --- | --- | --- |
| `prior/` | One distribution or tree prior, sampled without data | Its known mean and variance |
| `baseline/` | A simple model with data, changing one generator at a time | The other engine |
| `composite/` | Realistic combinations of generators | The other engine |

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
