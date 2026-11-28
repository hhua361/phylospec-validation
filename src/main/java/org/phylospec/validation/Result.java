package org.phylospec.validation;

/**
 * The outcome of one check for one engine.
 *
 * @param comparedWith the known answer ("expected 1.0") or the reference engine
 * @param detail       the numbers behind the status, for the report
 */
public record Result(
        String example,
        Check check,
        String engine,
        String comparedWith,
        Status status,
        String detail
) {

    /** Ordered from best to worst, so the worst of several results is the largest. */
    public enum Status {
        PASS,
        /** Too few effective samples to decide: run longer. */
        LOW_ESS,
        /** The engine has no trace for this example yet. */
        NOT_RUN,
        FAIL
    }
}
