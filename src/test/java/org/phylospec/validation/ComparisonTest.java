package org.phylospec.validation;

import org.junit.jupiter.api.Test;
import org.phylospec.validation.Check.Statistic;
import org.phylospec.validation.Result.Status;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ComparisonTest {

    private static final List<String> ENGINES = List.of("beast3", "beastx");

    @Test
    void estimateMatchingTheExpectedValuePasses() {
        Example example = example(new Check("x", Statistic.MEAN, 1.0));

        List<Result> results = Comparison.compare(example, Map.of(
                "beast3", trace("x", normal(1.0, 1)),
                "beastx", trace("x", normal(1.0, 2))));

        assertEquals(List.of(Status.PASS, Status.PASS), statuses(results));
    }

    @Test
    void estimateFarFromTheExpectedValueFails() {
        Example example = example(new Check("x", Statistic.MEAN, 1.0));

        List<Result> results = Comparison.compare(example, Map.of(
                "beast3", trace("x", normal(1.0, 1)),
                "beastx", trace("x", normal(1.1, 2))));

        assertEquals(List.of(Status.PASS, Status.FAIL), statuses(results));
    }

    @Test
    void enginesWithTheSameDistributionAgree() {
        Example example = example(new Check("x", Statistic.VARIANCE, null));

        List<Result> results = Comparison.compare(example, Map.of(
                "beast3", trace("x", normal(0.0, 1)),
                "beastx", trace("x", normal(0.0, 2))));

        assertEquals(List.of(Status.PASS), statuses(results));
        assertEquals("beast3", results.getFirst().comparedWith());
    }

    @Test
    void enginesWithDifferentDistributionsDisagree() {
        Example example = example(new Check("x", Statistic.MEAN, null));

        List<Result> results = Comparison.compare(example, Map.of(
                "beast3", trace("x", normal(0.0, 1)),
                "beastx", trace("x", normal(0.1, 2))));

        assertEquals(List.of(Status.FAIL), statuses(results));
    }

    @Test
    void tooFewSamplesAreNotDecided() {
        Example example = example(new Check("x", Statistic.MEAN, 1.0));
        double[] fewSamples = new double[100];

        List<Result> results = Comparison.compare(example, Map.of(
                "beast3", trace("x", fewSamples),
                "beastx", trace("x", fewSamples)));

        assertEquals(List.of(Status.LOW_ESS, Status.LOW_ESS), statuses(results));
    }

    @Test
    void missingTraceIsNotRunAndMissingColumnFails() {
        Example example = example(new Check("x", Statistic.MEAN, 1.0));

        List<Result> results = Comparison.compare(example, Map.of("beastx", trace("y", normal(1.0, 1))));

        assertEquals(List.of(Status.NOT_RUN, Status.FAIL), statuses(results));
    }

    /** The first 10% of samples are discarded, so a start far from the target does not count. */
    @Test
    void burninIsDiscarded() {
        Example example = example(new Check("x", Statistic.MEAN, 1.0));
        double[] samples = normal(1.0, 1);
        for (int i = 0; i < samples.length / 10; i++) {
            samples[i] = 100.0;
        }

        List<Result> results = Comparison.compare(example, Map.of(
                "beast3", trace("x", samples),
                "beastx", trace("x", normal(1.0, 2))));

        assertEquals(List.of(Status.PASS, Status.PASS), statuses(results));
    }

    private static Example example(Check check) {
        Manifest manifest = new Manifest(List.of("Normal"), ENGINES, 0.1, List.of(), Map.of(), List.of(check));
        return new Example("prior/normal", Path.of("examples/prior/normal"), Path.of("normal.phylospec"), manifest);
    }

    private static Trace trace(String column, double[] samples) {
        return new Trace(Map.of(column, samples));
    }

    private static double[] normal(double mean, long seed) {
        Random random = new Random(seed);
        double[] samples = new double[10_000];
        for (int i = 0; i < samples.length; i++) {
            samples[i] = mean + random.nextGaussian();
        }
        return samples;
    }

    private static List<Status> statuses(List<Result> results) {
        return results.stream().map(Result::status).toList();
    }
}
