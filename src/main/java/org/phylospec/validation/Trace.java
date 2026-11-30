package org.phylospec.validation;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * The columns of a tab-separated trace log, as written by BEAST 3 and BEAST X: optional
 * {@code #} comment lines, one header line with the column names, then one row per sample.
 * Columns are looked up by name, because their order differs between engines.
 */
public record Trace(Map<String, double[]> columns) {

    private static final Pattern VECTOR_ELEMENT = Pattern.compile("(.+)\\.(\\d+)");

    public static Trace read(Path file) throws IOException {
        String[] header = null;
        List<double[]> rows = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank() || line.startsWith("#")) {
                    continue;
                }
                String[] fields = line.split("\t");
                if (header == null) {
                    header = fields;
                    continue;
                }
                if (fields.length != header.length) {
                    throw new IllegalStateException(file + " line " + lineNumber + ": " + fields.length
                            + " values, but the header has " + header.length + " columns.");
                }
                double[] row = new double[fields.length];
                for (int i = 0; i < fields.length; i++) {
                    row[i] = parseValue(fields[i].strip());
                }
                rows.add(row);
            }
        }

        if (header == null) {
            throw new IllegalStateException(file + " has no header line.");
        }

        Map<String, double[]> columns = new LinkedHashMap<>();
        for (int column = 0; column < header.length; column++) {
            double[] values = new double[rows.size()];
            for (int row = 0; row < rows.size(); row++) {
                values[row] = rows.get(row)[column];
            }
            columns.put(header[column].strip(), values);
        }
        return new Trace(columns);
    }

    /**
     * The columns of several logs of one run, for values that one logger cannot hold together.
     * A column in more than one log, such as the step column, is taken from the first.
     */
    public static Trace read(List<Path> files) throws IOException {
        Map<String, double[]> columns = new LinkedHashMap<>();
        for (Path file : files) {
            read(file).columns().forEach(columns::putIfAbsent);
        }
        return new Trace(columns);
    }

    /** A number, or a Boolean as BEAST 3 logs it (true or false), read as 1 or 0 like BEAST X. */
    private static double parseValue(String field) {
        return switch (field) {
            case "true" -> 1.0;
            case "false" -> 0.0;
            default -> Double.parseDouble(field);
        };
    }

    /**
     * This trace with each engine column also found under the manifest's name for it, for an
     * engine that names a column differently, such as BEAST 3 naming a computed value after its
     * function ({@code exp}) instead of its variable ({@code expZ}).
     */
    Trace withNames(Map<String, String> names) {
        Map<String, double[]> named = new LinkedHashMap<>(columns);
        names.forEach((name, engineColumn) -> {
            double[] values = columns.get(engineColumn);
            if (values != null) {
                named.put(name, values);
            }
        });
        return new Trace(named);
    }

    /**
     * The column with this name. BEAST 3 names the elements of a vector {@code id.1, id.2, ...}
     * and BEAST X names them {@code id1, id2, ...}, so a missing {@code id.1} is also looked up as
     * {@code id1}. Manifests use the BEAST 3 form.
     */
    Optional<double[]> column(String name) {
        double[] values = columns.get(name);
        if (values == null) {
            Matcher element = VECTOR_ELEMENT.matcher(name);
            if (element.matches()) {
                values = columns.get(element.group(1) + element.group(2));
            }
        }
        return Optional.ofNullable(values);
    }
}
