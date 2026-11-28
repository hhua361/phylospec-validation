package org.phylospec.validation;

import org.phylospec.validation.Result.Status;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/** Writes the results as a Markdown report: a coverage table per generator, then every check. */
final class Report {

    private Report() {
    }

    static void write(Path file, String cliVersion, List<Example> examples, List<Result> results) throws IOException {
        StringBuilder report = new StringBuilder();
        report.append("# Validation report\n\n");
        report.append("Generated on ").append(LocalDate.now()).append(" with:\n\n");
        report.append("```text\n").append(cliVersion).append("\n```\n\n");

        report.append("## Coverage\n\n");
        report.append("| Generator | Examples | Status |\n| --- | --- | --- |\n");
        for (Map.Entry<String, TreeSet<String>> entry : examplesByGenerator(examples).entrySet()) {
            Status status = entry.getValue().stream()
                    .map(example -> worstStatus(example, results))
                    .max(Status::compareTo)
                    .orElseThrow();
            report.append("| ").append(entry.getKey())
                    .append(" | ").append(String.join(", ", entry.getValue()))
                    .append(" | ").append(status)
                    .append(" |\n");
        }

        report.append("\n## Checks\n\n");
        report.append("| Example | Column | Statistic | Engine | Compared with | Status | Detail |\n");
        report.append("| --- | --- | --- | --- | --- | --- | --- |\n");
        for (Result result : results) {
            report.append("| ").append(result.example())
                    .append(" | ").append(result.check().column())
                    .append(" | ").append(result.check().statistic().name().toLowerCase(Locale.ROOT))
                    .append(" | ").append(result.engine())
                    .append(" | ").append(result.comparedWith())
                    .append(" | ").append(result.status())
                    .append(" | ").append(result.detail())
                    .append(" |\n");
        }

        Files.createDirectories(file.toAbsolutePath().getParent());
        Files.writeString(file, report);
    }

    private static Map<String, TreeSet<String>> examplesByGenerator(List<Example> examples) {
        Map<String, TreeSet<String>> examplesByGenerator = new TreeMap<>();
        for (Example example : examples) {
            for (String generator : example.manifest().generators()) {
                examplesByGenerator.computeIfAbsent(generator, key -> new TreeSet<>()).add(example.name());
            }
        }
        return examplesByGenerator;
    }

    private static Status worstStatus(String example, List<Result> results) {
        return Collections.max(results.stream()
                .filter(result -> result.example().equals(example))
                .map(Result::status)
                .toList());
    }
}
