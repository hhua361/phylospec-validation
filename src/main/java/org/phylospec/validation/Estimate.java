package org.phylospec.validation;

/**
 * A Monte Carlo estimate from correlated MCMC samples.
 *
 * <p>MCMC samples are autocorrelated, so n samples carry the information of fewer independent
 * ones: the effective sample size (ESS). The standard error of a mean is sd / sqrt(ESS).</p>
 *
 * @param value               the estimated mean or variance
 * @param standardError       its Monte Carlo standard error
 * @param effectiveSampleSize the ESS of the samples the estimate is a mean of
 */
public record Estimate(double value, double standardError, double effectiveSampleSize) {

    static Estimate of(Check.Statistic statistic, double[] samples) {
        return switch (statistic) {
            case MEAN -> ofMean(samples);
            case VARIANCE -> ofVariance(samples);
        };
    }

    static Estimate ofMean(double[] samples) {
        if (samples.length == 0) {
            return new Estimate(Double.NaN, Double.NaN, 0.0);
        }
        double ess = effectiveSampleSize(samples);
        double variance = autocovariance(samples, mean(samples), 0);
        return new Estimate(mean(samples), Math.sqrt(variance / ess), ess);
    }

    /** The variance is the mean of the squared deviations, so it is estimated like a mean. */
    static Estimate ofVariance(double[] samples) {
        double mean = mean(samples);
        double[] squaredDeviations = new double[samples.length];
        for (int i = 0; i < samples.length; i++) {
            squaredDeviations[i] = (samples[i] - mean) * (samples[i] - mean);
        }
        return ofMean(squaredDeviations);
    }

    /**
     * ESS = n / tau, with the integrated autocorrelation time tau estimated by Geyer's initial
     * positive sequence: autocovariances are summed in adjacent pairs until a pair is no longer
     * positive, where the remaining lags are dominated by noise.
     */
    static double effectiveSampleSize(double[] samples) {
        int n = samples.length;
        double mean = mean(samples);
        double gamma0 = autocovariance(samples, mean, 0);
        if (gamma0 == 0.0) {
            return n;
        }

        double pairSum = 0.0;
        for (int lag = 0; lag + 1 < n; lag += 2) {
            double pair = autocovariance(samples, mean, lag) + autocovariance(samples, mean, lag + 1);
            if (pair <= 0.0) {
                break;
            }
            pairSum += pair;
        }

        double tau = (2.0 * pairSum - gamma0) / gamma0;
        return n / tau;
    }

    private static double mean(double[] samples) {
        double sum = 0.0;
        for (double sample : samples) {
            sum += sample;
        }
        return sum / samples.length;
    }

    private static double autocovariance(double[] samples, double mean, int lag) {
        double sum = 0.0;
        for (int i = 0; i + lag < samples.length; i++) {
            sum += (samples[i] - mean) * (samples[i + lag] - mean);
        }
        return sum / samples.length;
    }
}
