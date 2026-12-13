# Findings

Engine problems found by this suite, with how they were confirmed and where they are fixed.

## BEAST X: operator tuning that never settles biases sampled arguments

Found by `prior/hierarchical` on 2026-11-30 (PhyloSpec `main` @ `5ec84ab8`, BEAST X 10.5.0).

**Symptom.** With BEAST X, `xGamma` (Gamma with a sampled shape) and `xExponential`
(Exponential with a sampled rate) came out 3–5 standard errors too low; BEAST 3 was correct.
The hyperparameters were also biased, although their own priors are fixed, and the pivots
x·rate ~ Exp(1) and 2x − shape (mean 0) failed, so x did not follow its sampled argument.

**Minimal reproduction.** [`findings/beastx-operator-tuning.xml`](findings/beastx-operator-tuning.xml)
is the XML PhyloSpec writes for

```
PositiveReal k ~ Gamma(shape=10.0, rate=5.0)
PositiveReal x ~ Gamma(shape=k, rate=2.0)
```

It is standard BEAST X: two `gammaDistributionModel`s, one `scaleOperator` per parameter.
The exact answer is E[x] = 1 and E[k] = 2. Run directly with BEAST X, 20M steps per run:

| Setting | Runs | Mean of x | Combined z (x) |
| --- | --- | --- | --- |
| As written (tuning on, default `log` schedule) | 3 | 0.9645 (−3.6%) | −11.0 |
| `autoOptimize="false"` on each operator (scale factor 0.75) | 7 | 1.0001 | +0.18 |
| Scale factors fixed at the tuned values (0.15, 0.25) | 8 | 0.9971 | −1.55 |
| Tuning on, `optimizationSchedule="linear"` | 7 | 0.9949 (−0.5%) | −2.51 |
| Tuning on, `optimizationSchedule="sqrt"` | 3 | 0.9920 | −2.54 |
| Random-walk operators instead of scale operators | 3 | 1.0048 | +1.47 |

`autoOptimize="false"` on the `mcmc` element has no effect; the same seed gives the same trace.

**Cause.** BEAST X tunes every adaptable operator after each step by
1/transform(count) × (acceptance − 0.234) (`MarkovChain.adaptAcceptanceProbability`). The
default transform is `log` (`OperatorSchedule.DEFAULT_TRANSFORM`), so after ten million steps
the tuning still moves by about 1/log(10⁷) ≈ 0.06 per step. Adaptive MCMC keeps the target
distribution only if the adaptation dies out; here it keeps following the recent state, which
the acceptance of a dependent parameter depends on. The model and the operators are correct:
with the tuning fixed, the same XML gives the exact answer.

**Fix.** PhyloSpec's BEAST X integration uses the `linear` schedule (1/count) in memory and in
the exported XML (`<operators id="operators" optimizationSchedule="linear">`), merged in
[CODEPhylo/phylospec#169](https://github.com/CODEPhylo/phylospec/pull/169) (`main` @ `f05ea96b`).
It removes most of the bias while keeping the tuning, which
random-walk operators need on real data. A residual of about −0.5% (z −2.5 over 7 runs) is not
explained yet; it is below what `prior/hierarchical` can detect at 10M steps. With the CLI
built from `main` @ `f05ea96b`, all 118 checks of the six passing examples pass, and the
`prior/hierarchical` pivots are within 1.5 standard errors on both engines.

**Open.** Whether the residual is real (more runs of `linear` and of fixed small scale
factors), and whether to report the `log` default to BEAST X: models built in BEAUti may use
the same schedule.

## BEAST 3: one logger holds only values computed by the same function

Found by `prior/derived` on 2026-11-30 (PhyloSpec `main` @ `f05ea96b`).

**Symptom.** `phylospec check --engine beast3` rejects a `fileLogger` whose `parameters` list
holds computed values of different functions, with "Your engine cannot deal with the value you
provided for parameters (expected type List<BEASTObject>)". BEAST X accepts the same script.
With `z, y, w` sampled, `v` a sampled vector and `expY = exp(x=y)`:

| `parameters=` | BEAST 3 | BEAST X |
| --- | --- | --- |
| `[expZ]`, `[logY]`, `[sqrtW]` or `[sumV]` | accepted | accepted |
| `[expZ, expY]` (both `exp`) | accepted | accepted |
| `[expZ, logY]`, `[sqrtW, sumV]`, `[expZ, sumV]` | rejected | accepted |
| `[z, y, w, expZ, logY, sqrtW, sumV]` (sampled and computed) | rejected | accepted |
| One logger per value | accepted | accepted |

Declaring all the values `Real` does not help: what matters is the Java class behind each value.

**Cause.** A list literal is tiled by `ListVectorTile`, which first looks for one Java type
shared by every element (`commonElementTypes`). `exp`, `log`, `sqrt` and `sum` give
`ExpValue`, `LogValue`, `SqrtValue` and `RealVectorSum`, so there is none. Its fallback
(`addScalarFamily`) groups the elements as `RealScalar`, an interface that is not a
`BEASTObject`, while `FileLoggerTile` needs `List<? extends BEASTObject>`, so no tiling
matches.

**Workaround.** `prior/derived` declares one `fileLogger` per value and names all four logs in
its manifest (`log = expZ.log, logY.log, sqrtW.log, sumV.log`); the framework reads their
columns together.

**Open.** Whether to fix it in PhyloSpec's BEAST 3 integration, for example by letting
`FileLoggerTile` accept the scalar family, so that `parameters=[exp(z), log(y)]` works as in
BEAST X.

## BEAST 3: a logged computed value is named after its function, not its variable

Found by `prior/derived` on 2026-11-30 (PhyloSpec `main` @ `f05ea96b`).

**Symptom.** With `Real expZ = exp(x=z)` and `fileLogger(..., parameters=[expZ])`, BEAST 3
writes the column as `exp`; BEAST X writes `expZ`. The same holds for `log`, `sqrt` and both
`sum` overloads (`logY` → `log`, `sqrtW` → `sqrt`, `sumV` and `sumC` → `sum`). The values are
right: read from those columns, all ten checks of `prior/derived` and
`prior/derived-integer-sum` are within 1.8 standard errors. A second value computed by the same
function in one script would be logged as `sum_2` (`BEASTState.getAvailableID`), which the
user cannot tell from the script.

**Cause.** The function's tile names the value it creates after the function
(`ExpTile`: `addCalculationNode(..., getId("exp", ...))`). `AssignmentTile` returns that value
as it is, so the variable name never becomes its ID, and BEAST 3's logger names columns by ID.
Sampled variables are named after their variable, so traces of sampled values are not affected.

**Workaround.** The manifest maps the column per engine:
`column.beast3.expZ = exp`. Tree examples that log a named value such as
`Age rootHeight = rootAge(tree=tree)` will need the same mapping.

**Open.** Whether `AssignmentTile` in PhyloSpec's BEAST 3 integration should give a computed
value the variable's name, as BEAST X does. To discuss together with the logger list finding
above.

## BEAST X: a script with two sampled trees writes a tree logger BEAST X rejects

Found while writing `prior/birth-death` on 2026-12-04 (PhyloSpec `main` @ `f05ea96b`).

**Symptom.** A script with two sampled trees and no tree logger of its own, such as
`Tree t1 ~ BirthDeath(...)` and `Tree t2 ~ BirthDeath(...)` on the same taxa, passes
`phylospec check --engine beastx`, but `phylospec run --engine beastx` stops with "The
'<logTree>' element, with id, 'treeLogger1', is incorrectly constructed. ... Exactly one
ELEMENT of type Tree REQUIRED". BEAST 3 runs the same script.

**Cause.** With no tree logger in the script, `BeastXState` adds one default tree logger spec
for all trees, and `LoggerXmlBuilder.treeLogger` writes every tree of a spec into one
`<logTree>`, which in BEAST X takes exactly one tree. The in-memory `LoggerBuilder` makes one
logger per tree instead, but gives them all the same file name.

**Fix.** Each tree now gets its own tree logger spec, written to the file name with the
tree's name before its extension (`birth-death.trees` becomes `birth-death.ratesTree.trees`),
in the exported XML and in memory alike:
[CODEPhylo/phylospec#170](https://github.com/CODEPhylo/phylospec/pull/170) (`main` @ `76b7a294`).
`prior/birth-death` logs two sampled trees with the default tree logger, so it fails without
the fix.

**Still open.** `treeLogger` is not in the core library and the engines spell its argument
differently: BEAST 3 takes `treeLogger(logEvery, file, tree=t1)` and BEAST X
`treeLogger(logEvery, file, trees=[t1])`, so no script can declare a tree logger for both
engines. The default tree files are also named differently: `birth-death-ratesTree.trees` in
BEAST 3, `birth-death.ratesTree.trees` in BEAST X.

## BEAST 3: `phylospec export` cannot load the XML it writes

Found while writing `prior/skyline-classic` on 2026-12-04 (PhyloSpec `main` @ `76b7a294`).

**Symptom.** `phylospec export --engine beast3 <script> --xml <file>` stops with "BEAST could not
load the exported analysis: ... This BEASTInterface (RealScalarParam) has no input with name
domain" and writes no XML. It fails this way for every script tried (`prior/continuous`,
`prior/yule`, `prior/coalescent`, `prior/skyline`, `prior/skyline-classic`). `phylospec run` and
`phylospec check` on the same scripts work, and so does `export --engine beastx`. The
validation runs use `run`, so they are not affected. The bundled `hky-yule` example does export.

**Cause.** Export writes the XML and loads it again with BEAST's `XMLParser` as a check. Four
separate faults stop that check, the first for every script without data:

1. *A second copy of BEAST.* The parser looks up BEAST classes with
   `PackageManager.listServices`. If no service is registered yet, that loads every installed
   BEAST package first, and BEAST takes the directory above the JAR holding `PackageManager` for
   a BEAST installation. In the packaged CLI that is the PhyloSpec installation, so it loads all
   of its `lib/` JARs again in a new module layer ("Loading package
   .../phylospec-beast3-0.0.1-SNAPSHOT"), and the parser then mixes classes from both copies.
   `hky-yule` escapes this because reading its alignment registers the services earlier; Maven
   tests escape it because their JARs are not in a `lib/` directory.
2. *`mrca` clades.* `MrcaAgeValue` held its clade as a `List<String>`, which BEAST writes as
   element text (`<log spec="tiling.MrcaAgeValue" ...>a b</log>`) and reads back as an input
   named `value`, which does not exist.
3. *Two trees on the same taxa.* Each tree had its own `Taxon` objects. BEAST writes the second
   tree's taxa with new IDs (`a1`, `b1`, ...) but refers to them by their old names, so the
   reloaded second tree has renamed tips; with `mrca` the reload fails.
4. *Root-conditioned trees.* `LiveYuleModel` and `LiveBirthDeathGernhard08Model` with `rootAge`
   compared the tree with the age in `validateInputs`, which the parser calls before any tree is
   built; and `tiling.RootAgeOperator` cannot be created from XML at all (no no-arg constructor,
   its age, trees and driver are not BEAST inputs), which `BeastServiceRegistrationTest` already
   records as a known gap.

**Fix.** For 1–3 and the first half of 4, merged in
[CODEPhylo/phylospec#171](https://github.com/CODEPhylo/phylospec/pull/171) (`main` @ `f4784022`):
export registers the classpath services before parsing
(`BEASTClassLoader.loadService(BEASTInterface.class)`); `MrcaAgeValue` takes its clade as a
`TaxonSet` of the tree's own taxa; taxa of the same name share one `Taxon` object
(`BEASTState.taxon`); the tree is compared with `rootAge` in `initAndValidate`. With the CLI built
from that commit, 15 of the 16 examples export and reload, including both multi-tree examples
and taxon names with spaces; only `prior/yule-root-age` still fails, on `RootAgeOperator`.

**Root-conditioned trees.** Fixed in
[CODEPhylo/phylospec#172](https://github.com/CODEPhylo/phylospec/pull/172) (`main` @ `79c9411c`):
`RootAgeOperator` takes its root age, trees and driver as BEAST inputs, has a no-arg
constructor and is registered in `version.xml`. Exported XML cannot repeat an ID, so the native
operator nested in it comes back renamed (`tree_operator_21`); the operator gives it its own ID
again when loaded, so checkpoints keep the operator IDs of an in-memory run. With the CLI built from
that commit, all 16 examples export. The exported `prior/yule-root-age` XML, run directly in
BEAST 3 for 10M steps, gives abHeight 0.9762 (expected 0.9891, about −2.3 of the suite's
standard error) and abcdHeight 1.3471 (expected 1.3506). For a root age with a LogNormal prior
shared by a Yule and a birth-death tree, a short run from XML and one in memory agree within
sampling error (root mean 1.054 and 1.037, expected 1.046).

## BEAST 3: a value drawn from Exponential could not be passed to a PositiveReal argument

Found while writing `fixed-tree/gamma` on 2026-12-05 (PhyloSpec `main` @ `79c9411c`).

**Symptom.** `phylospec check --engine beast3` rejects any script that passes a variable drawn
from `Exponential` to an argument of type `PositiveReal`, with "Your engine cannot deal with the
value you provided for the '<argument>' argument ... (expected type RealScalar<PositiveReal>)".
BEAST X accepts the same scripts. Each of these fails on BEAST 3 only:

| Script | Rejected argument |
| --- | --- |
| `shape ~ Exponential(rate=1.0)`, then `DiscreteGammaInv(shape=shape, ...)` | `shape` |
| `clockRate ~ Exponential(rate=3.0)`, then `StrictClock(clockRate=clockRate, ...)` | `clockRate` |
| `kappa ~ Exponential(rate=0.5)`, then `hky(kappa=kappa, ...)` | `kappa` |
| `r ~ Exponential(rate=1.0)`, then `LogNormal(logMean=0.0, logSd=r)` | `logSd` |

The first is BEAUti's default prior for the gamma shape. Drawing the same variables from
`LogNormal` or `Gamma` works.

**Cause.** The core library declares `Exponential` as `Distribution<PositiveReal>`, but
`ExponentialTile` in PhyloSpec's BEAST 3 integration creates its state node as
`RealScalarParam<NonNegativeReal>`, so it does not match inputs typed `RealScalar<PositiveReal>`.
It is the only BEAST 3 distribution tile whose domain differs from the core type. BEAST 3 itself
does not need it: its `Exponential` takes a `RealScalar<NonNegativeReal>`, and `PositiveReal`
extends `NonNegativeReal`.

**Fix.** [PhyloSpec #173](https://github.com/CODEPhylo/phylospec/pull/173): `ExponentialTile` creates a `PositiveReal` state node, as the
core type says. On 2026-12-10 (PhyloSpec `main` @ `98f70f01`), `phylospec export --engine beast3`
writes `fixed-tree/gamma` with `shape ~ Exponential(rate=1.0)` and the `logSd` script of the
table; BEAST X still accepts both. `fixed-tree/gamma` keeps its LogNormal prior, so its results
are unchanged.

## BEAST X: an element of a sampled vector cannot be used, nor a rate computed from one

Found while writing `fixed-tree/partitions` on 2026-12-05 (PhyloSpec `main` @ `79c9411c`).

**Symptom.** `phylospec check --engine beastx` rejects the partition rates that the `rate`
argument of `PhyloCTMC` suggests, `rate=3.0 * w[1]` for `Simplex w ~ Dirichlet(...)`, with
"Unsupported operation ... (expected type List<?>)" at `w[1]`. BEAST 3 accepts the script. Any
use of an element of a sampled vector fails the same way, for example
`Real x ~ Normal(mean=w[1], sd=1.0)`.

**Cause.** Two gaps in PhyloSpec's BEAST X integration, not in BEAST X itself:

1. `IndexedTile` indexes only fixed lists. A sampled vector is a BEAST X `Parameter`, which it
   does not take.
2. `PhyloCTMC`'s `rate` takes a single parameter. A value computed from sampled values, such as
   `2.0 * r`, is an RPN calculator, which the site model cannot use, so it is rejected
   (`BeastXLikelihoodCoverageTest.rateComputedFromSampledValuesIsRejected`).

BEAST X can express both: `vectorSlice` takes one element of a parameter, as
`GTRRelativeRatesTile` already does for GTR rates, and `productParameter` multiplies parameters.
The difficulty is XML export: most XML builders write a parameter that is not a state node as
its current value. A slice or product passed to them would be written as its starting value and
stay fixed during MCMC, without an error. Today `BeastXParameters.toParameter` prevents this by
rejecting values computed from sampled ones.

**Partly fixed.** [PhyloSpec #183](https://github.com/CODEPhylo/phylospec/pull/183), 2026-12-10: an element of a sampled vector can be
logged and used in computed values, such as `log(x=x[1])`. It is written as a `maskedParameter`
that reads the vector, inside an `RPNcalculator`, and `prior/exponential-markov-chain` runs on
BEAST X with it. An element still cannot be passed to a distribution or a model, so
`rate=3.0 * w[1]` and `Normal(mean=w[1], sd=1.0)` are still rejected, with the same message.

**Workaround.** `fixed-tree/partitions` samples two rates relative to a third fixed at 1.

**Still open.** How BEAST X XML export should write values derived from sampled parameters (slices,
products) in general, so that indexing and computed rates can be supported without the silent
freezing above. To discuss before fixing; then add a simplex version of `fixed-tree/partitions`.

## BEAST X: a run with more than one tree likelihood did not exit

Found while writing `fixed-tree/partitions` on 2026-12-05 (PhyloSpec `main` @ `79c9411c`).

**Symptom.** `phylospec run --engine beastx` on a model with several `PhyloCTMC` likelihoods
finishes the chain, writes the full log and records the run as succeeded in `run.json`, but the
process never exits, so the command does not return.

**Cause.** With more than one likelihood, BEAST X's `CompoundLikelihood` evaluates them on a
fixed thread pool whose threads are not daemon threads and are never shut down. BEAST X's own
command line ends with `System.exit`, but `BeastXRunTool.main` in PhyloSpec returns normally on
success, so the JVM waits for the idle pool threads forever (seen with `jstack`: three
`pool-1-thread` workers waiting for tasks, `DestroyJavaVM` waiting).

**Fix.** [PhyloSpec #178](https://github.com/CODEPhylo/phylospec/pull/178): the CLI and `BeastXRunTool` exit explicitly when a run
ends, as BEAST X does. On 2026-12-10 (PhyloSpec `main` @ `98f70f01`), a 20,000-step run of
`fixed-tree/partitions` on BEAST X without `-Dthread.count=0`, with BEAST X computing the
likelihoods on its thread pool, exited when it finished. The earlier workaround, adding
`-Dthread.count=0` to `JAVA_TOOL_OPTIONS` so that BEAST X uses one thread and creates no pool, is
no longer needed.

## Core: BirthDeath takes the turnover as a PositiveReal

Found while writing `tree/birth-death` on 2026-12-05 (PhyloSpec `main` @ `79c9411c`).

**Symptom.** `Probability turnover ~ Beta(alpha=2.0, beta=2.0)` passed to
`BirthDeath(diversificationRate=..., turnover=turnover, taxa=...)` is rejected by the type checker
on both engines ("Wrong argument type for function `BirthDeath` and argument `turnover`").
Declaring it `PositiveReal turnover ~ Beta(...)` is rejected too. A turnover of 1 or more is
accepted, but neither engine can then compute the density: with turnover 1.5 fixed, BEAST 3
cannot find a starting state and BEAST X reports a tree prior of −Infinity.

**Cause.** The core library declares `turnover` (death rate divided by birth rate) as
`PositiveReal`, while the model needs it below 1. The BEAST 3 tile takes
`RealScalar<? extends PositiveReal>`; the BEAST X tile `RealScalar<? extends NonNegativeReal>`.

**Workaround.** `tree/birth-death` gives the turnover a LogNormal prior with about 1e-4 of its
mass above 1, as PhyloSpec's own tests do (`SpeciationLiveParametersTest`).

**Open.** Whether the core type should be `Probability` (or a type for [0, 1)). That would reject
scripts that now draw the turnover from a `PositiveReal` distribution, so it needs a decision.

## BEAST X: the birth-death density differs from BEAST 3's by a constant

Found while writing `tree/birth-death` on 2026-12-05 (PhyloSpec `main` @ `79c9411c`).

**Symptom.** With the same model, the logged `prior` of BEAST X is lower than BEAST 3's by about
9.88 on 12 taxa, while every sampled parameter and tree statistic agrees.

**Cause.** BEAST's `BirthDeathGernhard08Model` has a tree type that only changes a constant.
PhyloSpec's BEAST 3 integration leaves BEAST 3's default, `unscaled`; its BEAST X integration
sets `LABELED`. An independent calculation reproduces both logged priors within 1e-13 and gives
the difference as log((n − 1)! / 2^(n − 1)), 9.8777 for n = 12.

**Effect.** None on the posterior. Prior, posterior and marginal likelihood values differ between
the engines by this constant, so they cannot be compared across engines for birth-death models.
The Yule prior does not differ (`tree/yule` compares the prior mean and passes).

**Open.** Whether the two integrations should use the same tree type.

## BEAST X: a root-calibrated tree did not start inside its calibration

Found while writing `tree/calibration` on 2026-12-06 (PhyloSpec `main` @ `79c9411c`).

**Symptom.** With `rootAge(tree=tree) observed between [50.0, 70.0]`, BEAST X stopped before
the first step: "The initial posterior is zero", with `UniformDistributionModel(rootAge)=-Inf`.
BEAST 3 ran the same script.

**Cause.** PhyloSpec's BEAST X integration wrote the calibration into the prior but left the
starting tree as it was: a fixed Newick tree with internal nodes at heights 1 to 4 for every
tree prior except the coalescent, which simulates one from the population size. A root age of 4
lies outside most calibrations. BEAST X starts from the tree in its XML as it is; BEAUti writes
a starting tree compatible with the calibrations instead. BEAST 3's random starting tree already
respects the calibration. The existing PhyloSpec tests used calibrations such as [3, 8] and
[1, 10], which contain 4, so they did not show it.

**Fix.** [PhyloSpec #174](https://github.com/CODEPhylo/phylospec/pull/174): the starting tree of a
root-calibrated tree is wrapped in BEAST X's `rescaledTree`, which puts the root at the middle of
the part of the calibration above the oldest tip and spaces the other nodes below it. A
calibration not above the oldest tip is reported when the XML is written. The same change makes
the value of `Age root = rootAge(tree) observed between [...]` follow the tree, as it does in
BEAST 3; before, it was a copy of the starting root age.

**Clade calibrations.** BEAST X's clade calibrations, `mrca(...) observed between [...]`, had the
same problem, and two more: a second calibrated clade stopped the XML from loading ("Object with
Id=mrcaAge_taxa already exists"), and a calibrated age could not be logged by its name. All three
are fixed in [PhyloSpec #175](https://github.com/CODEPhylo/phylospec/pull/175): the starting tree
makes every calibrated clade monophyletic and places its ancestor in the middle of what its own
calibration, its calibrated ancestors and its calibrated subclades allow, as BEAST 3's random
starting tree does for its calibrations. Clades that share some tips but not all, or calibrations
that cannot all hold, are reported when the XML is written. `prior/clade-calibration` checks it
on 2026-12-07 (PhyloSpec `main` @ `6d8316eb`), with a calibrated clade whose tips are on either
side of the root of the default starting tree.

**Still open.** PhyloSpec's BEAST 3 integration has no clade calibration, so this example runs on
BEAST X only.

## BEAST 3 counts a calibration in the likelihood, BEAST X in the prior

Found while writing `tree/calibration` on 2026-12-06.

**Symptom.** In `tree/calibration`, BEAST 3's logged `likelihood` is about 3.0 lower than BEAST
X's and its `prior` about 3.0 higher, while the posterior and every parameter agree.

**Cause.** BEAST 3's `RootObservedBetweenTile` adds the calibration's `MRCAPrior` with
`addLikelihoodDistribution`; BEAST X's adds the `DistributionLikelihood` to the prior. The
difference is the Uniform density, −log(70 − 50) = −2.9957: a separate calculation reproduces
BEAST 3's prior without it and BEAST X's prior with it, within 1e-12.

**Effect.** None on the posterior. The likelihood and prior columns cannot be compared across
engines for calibrated trees, and a marginal likelihood estimate that treats the likelihood
column as the data likelihood would differ.

**Open.** Which column a calibration belongs in. In PhyloSpec it is written `observed`, as data
are, which suggests the likelihood; BEAUti puts calibrations in the prior.

## BEAST X: the type check of a long vector literal does not finish

Found while writing `fixed-tree/wag-frequencies` on 2026-12-07 (PhyloSpec `main` @ `6d8316eb`).

**Symptom.** `phylospec check --engine beastx` of the one-line script
`Simplex f = [0.0625, ..., 0.0625]` takes 2 seconds with 10 elements, 9 with 11, 48 with 12, and
does not finish within a minute with 13 or more; `Vector<Real>` behaves the same. The 20
amino-acid frequencies of `fixed-tree/wag-frequencies` cannot be written as a literal. BEAST 3
checks the same scripts in under a second.

**Cause.** BEAST X's `ListVectorTile` visited every combination of the possible tiles of the
elements and kept only those whose elements all have the same type. A number literal has
several tiles of different types (`Double`, and real scalar parameters of several domains), so
the number of combinations grows exponentially with the length. BEAST 3's `ListVectorTile`
had the same problem and was fixed in `c5f7ca40` by grouping the element tiles by type before
combining them; the BEAST X integration was not changed.

**Fix.** [PhyloSpec #176](https://github.com/CODEPhylo/phylospec/pull/176) (`main` @ `4c7b3b45`): BEAST X's
`ListVectorTile` groups the tiles of each element by type, keeps the types every element has,
and combines the tiles within each type only. It builds the same vector tiles as before. With
the CLI built from it, both engines check the 20-element literal in about 12 seconds, spent in
the core type resolution (`TypeUtils.getLowestCoverTypeSet`) that both share. That part still grows
quickly with the number of distinct values (0.5, 1.0, 2.8 and 11.7 seconds for 14, 16, 18 and 20
distinct values) and is left open; with all elements equal it takes under a second. `fixed-tree/wag-frequencies` and `fixed-tree/jtt-frequencies` run with it.

## BEAST X: a script without MCMC settings ran one state and logged every state

Found while checking the CLI on 2026-12-10 (PhyloSpec `main` @ `98f70f01`).

**Symptom.** Without `chainLength`, BEAST X ran a single state and recorded the run as
succeeded; BEAST 3 runs 1,000,000 states. Without `defaultLogEvery`, BEAST X's default screen,
trace and tree loggers wrote every state; BEAST 3 writes every 1000. A 20,000-state run of the
same script wrote 20,001 trace rows and a 1.5 MB console log on BEAST X, against 21 rows and
7.6 KB on BEAST 3.

**Cause.** `BeastXState` in PhyloSpec's BEAST X integration started `chainLength` and
`defaultLogEvery` at 1; BEAST 3's `BEASTState` starts them at 1,000,000 and 1000.

**Fix.** [PhyloSpec #184](https://github.com/CODEPhylo/phylospec/pull/184) (`main` @ `e88ca0c5`): BEAST X uses BEAST 3's defaults. With
the CLI built from it, a script without either setting runs 1,000,000 states and writes 1001
samples on both engines. Every example in this suite sets both values, so no result changes.

## BEAST X: a sampled number of Binomial trials stayed at its starting value

Found while checking the coverage of the core library on 2026-12-11 (PhyloSpec `main` @ `e88ca0c5`).

**Symptom.** With

```
NonNegativeInteger n ~ Binomial(numTrials=20, p=0.5)
NonNegativeInteger y ~ Binomial(numTrials=n, p=0.9)
```

`phylospec run --engine beastx` finished and recorded the run as succeeded, but the analysis XML
fixed the trials of `y` at 10, the starting value of `n`. Over 500,000 states `n` ranged from 2
to 18, while `y` had the variance of Binomial(10, 0.9), 0.89, instead of 4.95, and was larger than
`n` in 27.6% of the samples. When `n` started at 0, as with `n ~ Poisson(rate=10.0)`, the run
stopped instead with an unrelated `uniformIntegerOperator` error. BEAST 3 rejects both scripts
in `check`.

**Cause.** `BinomialTile` in PhyloSpec's BEAST X integration read `numTrials` once while
building the model and accepted a sampled value. BEAST X's `binomialLikelihood` holds a fixed
number of trials, so the value cannot follow the chain.

**Fix.** [PhyloSpec #185](https://github.com/CODEPhylo/phylospec/pull/185) (`main` @ `1018e351`): BEAST X accepts only fixed or computed
values for `numTrials`, as BEAST 3 does, and `check` rejects a sampled one with "Your engine does
not support a random variable for 'numTrials'". `prior/discrete` and `prior/hierarchical` use a
fixed `numTrials`, so their results are unchanged.

**Zero trials.** A fixed `numTrials = 0` stopped BEAST X with the same `uniformIntegerOperator`
error, because the count's bounds collapse to [0, 0]; BEAST 3 runs it. Fixed in
[PhyloSpec #186](https://github.com/CODEPhylo/phylospec/pull/186) (`main` @ `a7921082`): a count
with a single allowed value gets no operators, and the run keeps it at 0 on both engines.

## CLI: stopped runs, invalid settings and argument errors

Found while checking the robustness of the CLI on 2026-12-10 (PhyloSpec `main` @ `e88ca0c5`).
None of these changed the result of a run that completed.

**Symptoms.**
- A BEAST X run stopped with Ctrl-C or `kill` left `run.json` at `"status": "running"`; BEAST 3
  records `cancelled`. A harness reading the record could not tell a stopped run from a live one.
- `phylospec export` wrote XML without `randomSeed` on both engines and said nothing, so running
  the XML with `beast` did not reproduce a seeded script.
- A run refused because its `--out` directory was not empty still printed the earlier run's
  `run.json` as its record.
- `randomSeed = 0` passed and then failed inside BEAST; a negative `chainLength` failed on BEAST 3
  with a `NullPointerException`.
- A repeated `--out`, `--xml` or `--run-name` silently kept the last value, and a mistyped or
  misplaced subcommand gave an unrelated error.

**Fix.** [PhyloSpec #186](https://github.com/CODEPhylo/phylospec/pull/186) (`main` @ `a7921082`):
- A stopped BEAST X run is recorded as `cancelled`, and a finished run keeps its status.
- Fatal JVM errors such as `OutOfMemoryError` now end the BEAST X worker instead of leaving it
  running.
- Export prints `beast -seed <n>` when the script sets a seed.
- A refused run no longer shows an earlier record.
- `export` and `run` reject a seed of 0 and a negative chain length before MCMC starts.
- The argument errors above now give clear usage messages.

**Still open.** The BEAST X output check accepts any non-empty log, so a log cut short, for
example by a full disk, would still count as complete.
