package org.phylospec.validation;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import java.util.TreeSet;

/**
 * What one example tests and how its results are checked, read from {@code manifest.properties}.
 *
 * @param generators the PhyloSpec generators this example covers, for the coverage table
 * @param engines    the engines to run; cross-engine checks compare every engine with the first
 * @param burnin     the fraction of samples discarded at the start of each trace
 * @param logFile    the trace file name inside the run's output directory, or {@code null} when
 *                   the run writes exactly one {@code .log} file
 */
public record Manifest(
        List<String> generators,
        List<String> engines,
        double burnin,
        String logFile,
        List<Check> checks
) {

    static final String FILE_NAME = "manifest.properties";

    private static final String CHECK_PREFIX = "check.";

    public static Manifest load(Path file) throws IOException {
        Properties properties = new Properties();
        try (Reader reader = Files.newBufferedReader(file)) {
            properties.load(reader);
        }

        List<Check> checks = new ArrayList<>();
        for (String key : new TreeSet<>(properties.stringPropertyNames())) {
            if (key.startsWith(CHECK_PREFIX)) {
                checks.add(Check.parse(key.substring(CHECK_PREFIX.length()), properties.getProperty(key)));
            }
        }

        Manifest manifest = new Manifest(
                list(properties.getProperty("generators", "")),
                list(properties.getProperty("engines", "beast3, beastx")),
                Double.parseDouble(properties.getProperty("burnin", "0.1")),
                properties.getProperty("log"),
                List.copyOf(checks)
        );
        manifest.validate(file);
        return manifest;
    }

    private void validate(Path file) {
        if (generators.isEmpty()) {
            throw new IllegalArgumentException(file + ": list the generators this example covers.");
        }
        if (engines.isEmpty()) {
            throw new IllegalArgumentException(file + ": list at least one engine.");
        }
        if (burnin < 0.0 || burnin >= 1.0) {
            throw new IllegalArgumentException(file + ": burnin must be in [0, 1), got " + burnin);
        }
        if (checks.isEmpty()) {
            throw new IllegalArgumentException(file + ": add at least one check.<column>.<statistic> entry.");
        }
        if (engines.size() < 2 && checks.stream().anyMatch(Check::isCrossEngine)) {
            throw new IllegalArgumentException(file + ": cross-engine checks need at least two engines.");
        }
    }

    private static List<String> list(String value) {
        return Arrays.stream(value.split(","))
                .map(String::strip)
                .filter(item -> !item.isEmpty())
                .toList();
    }
}
