package org.phylospec.validation;

import org.phylospec.validation.Result.Status;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

/**
 * Checks each manifest entry against the traces of the engines that ran.
 *
 * <p>An estimate agrees with its target when they differ by at most {@link #Z} standard errors.
 * With 4, a correct engine fails a check by chance about once in 16,000 checks. A check is not
 * decided when an estimate rests on fewer than {@link #MIN_ESS} effective samples.</p>
 */
final class Comparison {

    static final double MIN_ESS = 200.0;
    static final double Z = 4.0;

    private Comparison() {
    }

    /** @param tracesByEngine the trace of each engine that has one; missing engines are NOT_RUN */
    static List<Result> compare(Example example, Map<String, Trace> tracesByEngine) {
        Manifest manifest = example.manifest();
        List<String> engines = manifest.engines();
        List<Result> results = new ArrayList<>();

        for (Check check : manifest.checks()) {
            if (check.isCrossEngine()) {
                String reference = engines.getFirst();
                for (String engine : engines.subList(1, engines.size())) {
                    results.add(compareEngines(example, check, reference, engine, tracesByEngine));
                }
            } else {
                for (String engine : engines) {
                    results.add(compareWithExpected(example, check, engine, tracesByEngine.get(engine)));
                }
            }
        }
        return results;
    }

    private static Result compareWithExpected(Example example, Check check, String engine, Trace trace) {
        String comparedWith = "expected " + check.expected();
        Optional<Result> unavailable = unavailable(example, check, engine, comparedWith, engine, trace);
        if (unavailable.isPresent()) {
            return unavailable.get();
        }

        Estimate estimate = estimate(example, check, trace);
        String detail = describe(estimate);
        if (estimate.effectiveSampleSize() < MIN_ESS) {
            return new Result(example.name(), check, engine, comparedWith, Status.LOW_ESS, detail);
        }

        boolean agrees = Math.abs(estimate.value() - check.expected()) <= Z * estimate.standardError();
        return new Result(example.name(), check, engine, comparedWith, agrees ? Status.PASS : Status.FAIL, detail);
    }

    private static Result compareEngines(
            Example example,
            Check check,
            String reference,
            String engine,
            Map<String, Trace> tracesByEngine
    ) {
        Trace referenceTrace = tracesByEngine.get(reference);
        Trace trace = tracesByEngine.get(engine);
        Optional<Result> unavailable = unavailable(example, check, engine, reference, reference, referenceTrace)
                .or(() -> unavailable(example, check, engine, reference, engine, trace));
        if (unavailable.isPresent()) {
            return unavailable.get();
        }

        Estimate referenceEstimate = estimate(example, check, referenceTrace);
        Estimate estimate = estimate(example, check, trace);
        String detail = describe(estimate) + " vs " + describe(referenceEstimate);
        if (Math.min(estimate.effectiveSampleSize(), referenceEstimate.effectiveSampleSize()) < MIN_ESS) {
            return new Result(example.name(), check, engine, reference, Status.LOW_ESS, detail);
        }

        double combinedError = Math.hypot(estimate.standardError(), referenceEstimate.standardError());
        boolean agrees = Math.abs(estimate.value() - referenceEstimate.value()) <= Z * combinedError;
        return new Result(example.name(), check, engine, reference, agrees ? Status.PASS : Status.FAIL, detail);
    }

    /** A result when {@code traceEngine} has no trace (NOT_RUN) or its trace lacks the column (FAIL). */
    private static Optional<Result> unavailable(
            Example example,
            Check check,
            String engine,
            String comparedWith,
            String traceEngine,
            Trace trace
    ) {
        if (trace == null) {
            return Optional.of(new Result(example.name(), check, engine, comparedWith, Status.NOT_RUN,
                    "no " + traceEngine + " trace"));
        }
        if (trace.column(check.column()).isEmpty()) {
            return Optional.of(new Result(example.name(), check, engine, comparedWith, Status.FAIL,
                    "column '" + check.column() + "' is not in the " + traceEngine + " trace"));
        }
        return Optional.empty();
    }

    private static Estimate estimate(Example example, Check check, Trace trace) {
        double[] samples = trace.column(check.column()).orElseThrow();
        int burnin = (int) (samples.length * example.manifest().burnin());
        return Estimate.of(check.statistic(), Arrays.copyOfRange(samples, burnin, samples.length));
    }

    private static String describe(Estimate estimate) {
        return String.format(Locale.ROOT, "%.6g ± %.2g (ESS %.0f)",
                estimate.value(), estimate.standardError(), estimate.effectiveSampleSize());
    }
}
