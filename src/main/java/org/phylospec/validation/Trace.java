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

/**
 * The columns of a tab-separated trace log, as written by BEAST 3 and BEAST X: optional
 * {@code #} comment lines, one header line with the column names, then one row per sample.
 * Columns are looked up by name, because their order differs between engines.
 */
public record Trace(Map<String, double[]> columns) {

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
                    row[i] = Double.parseDouble(fields[i].strip());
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

    Optional<double[]> column(String name) {
        return Optional.ofNullable(columns.get(name));
    }
}
