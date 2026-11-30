package org.phylospec.validation;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * What one example tests and how its results are checked, read from {@code manifest.properties}.
 *
 * @param generators the PhyloSpec generators this example covers, for the coverage table
 * @param engines    the engines to run; cross-engine checks compare every engine with the first
 * @param burnin     the fraction of samples discarded at the start of each trace
 * @param logFiles   the trace files inside the run's output directory, whose columns are read
 *                   together, or empty when the run writes exactly one {@code .log} file
 * @param columnNames per engine, the column a check reads under another name in that engine's
 *                    trace, as name in the manifest to name in the trace
 */
public record Manifest(
        List<String> generators,
        List<String> engines,
        double burnin,
        List<String> logFiles,
        Map<String, Map<String, String>> columnNames,
        List<Check> checks
) {

    static final String FILE_NAME = "manifest.properties";

    private static final String CHECK_PREFIX = "check.";
    private static final String COLUMN_PREFIX = "column.";

    public static Manifest load(Path file) throws IOException {
        Properties properties = new Properties();
        try (Reader reader = Files.newBufferedReader(file)) {
            properties.load(reader);
        }

        List<Check> checks = new ArrayList<>();
        Map<String, Map<String, String>> columnNames = new TreeMap<>();
        for (String key : new TreeSet<>(properties.stringPropertyNames())) {
            if (key.startsWith(CHECK_PREFIX)) {
                checks.add(Check.parse(key.substring(CHECK_PREFIX.length()), properties.getProperty(key)));
            } else if (key.startsWith(COLUMN_PREFIX)) {
                // column.<engine>.<name>: the engine name has no dot, the column name may (pi.1)
                String engineAndName = key.substring(COLUMN_PREFIX.length());
                int dot = engineAndName.indexOf('.');
                if (dot <= 0 || dot == engineAndName.length() - 1) {
                    throw new IllegalArgumentException(file + ": write " + key + " as column.<engine>.<column>.");
                }
                columnNames.computeIfAbsent(engineAndName.substring(0, dot), engine -> new TreeMap<>())
                        .put(engineAndName.substring(dot + 1), properties.getProperty(key).strip());
            }
        }

        Manifest manifest = new Manifest(
                list(properties.getProperty("generators", "")),
                list(properties.getProperty("engines", "beast3, beastx")),
                Double.parseDouble(properties.getProperty("burnin", "0.1")),
                list(properties.getProperty("log", "")),
                Map.copyOf(columnNames),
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
        if (!engines.containsAll(columnNames.keySet())) {
            throw new IllegalArgumentException(file + ": column names are given for engines " + columnNames.keySet()
                    + ", but the example runs only " + engines + ".");
        }
    }

    private static List<String> list(String value) {
        return Arrays.stream(value.split(","))
                .map(String::strip)
                .filter(item -> !item.isEmpty())
                .toList();
    }
}
