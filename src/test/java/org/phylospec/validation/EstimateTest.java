package org.phylospec.validation;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EstimateTest {

    /** Independent samples: the ESS is the number of samples. */
    @Test
    void independentSamplesHaveFullEss() {
        double[] samples = normalSamples(10_000, new Random(1));

        assertEquals(10_000, Estimate.effectiveSampleSize(samples), 1_500);
    }

    /**
     * AR(1) with correlation rho has autocorrelation time (1 + rho) / (1 - rho), here 19, so 100,000
     * samples carry about 5,263 effective ones.
     */
    @Test
    void autocorrelatedSamplesHaveReducedEss() {
        double rho = 0.9;
        Random random = new Random(2);
        double[] samples = new double[100_000];
        for (int i = 1; i < samples.length; i++) {
            samples[i] = rho * samples[i - 1] + Math.sqrt(1 - rho * rho) * random.nextGaussian();
        }

        assertEquals(100_000 * (1 - rho) / (1 + rho), Estimate.effectiveSampleSize(samples), 1_000);
    }

    @Test
    void meanAndVarianceOfNormalSamples() {
        double[] samples = normalSamples(100_000, new Random(3));
        for (int i = 0; i < samples.length; i++) {
            samples[i] = 1.0 + 2.0 * samples[i];
        }

        Estimate mean = Estimate.ofMean(samples);
        Estimate variance = Estimate.ofVariance(samples);

        assertEquals(1.0, mean.value(), 4 * mean.standardError());
        assertEquals(2.0 / Math.sqrt(100_000), mean.standardError(), 0.001);
        assertEquals(4.0, variance.value(), 4 * variance.standardError());
    }

    /** A column that never changes, such as a fixed parameter, has no Monte Carlo error. */
    @Test
    void constantSamplesHaveNoError() {
        Estimate estimate = Estimate.ofMean(new double[]{2.5, 2.5, 2.5});

        assertEquals(2.5, estimate.value());
        assertEquals(0.0, estimate.standardError());
    }

    private static double[] normalSamples(int n, Random random) {
        double[] samples = new double[n];
        for (int i = 0; i < n; i++) {
            samples[i] = random.nextGaussian();
        }
        return samples;
    }
}
