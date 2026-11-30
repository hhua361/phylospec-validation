package org.phylospec.validation;

import org.phylospec.validation.Result.Status;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

/**
 * Command line of the validation suite, run from the repository root:
 *
 * <pre>
 * run     [example...]   run each example with each of its engines through the PhyloSpec CLI
 * compare [example...]   compare the latest traces and write reports/report.md
 * </pre>
 *
 * <p>Each engine's latest run of an example is kept in {@code results/<example>/<engine>/}.</p>
 */
public final class Main {

    private static final Path EXAMPLES = Path.of("examples");
    private static final Path RESULTS = Path.of("results");
    private static final Path CLI_VERSION = RESULTS.resolve("cli-version.txt");
    private static final Path REPORT = Path.of("reports", "report.md");

    private static final String USAGE = """
            Usage: java -jar target/phylospec-validation.jar <run|compare> [example...]

              run      Run the examples (all, or the named ones such as prior/normal) with each
                       engine in their manifest. Set PHYLOSPEC_CLI to the CLI's bin/phylospec.
              compare  Compare the latest results and write reports/report.md.
            """;

    private Main() {
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        if (args.length == 0 || !(args[0].equals("run") || args[0].equals("compare"))) {
            System.err.print(USAGE);
            System.exit(2);
        }

        List<Example> examples = Example.discover(EXAMPLES, List.of(args).subList(1, args.length));
        if (examples.isEmpty()) {
            System.err.println("No examples found under " + EXAMPLES.toAbsolutePath());
            System.exit(1);
        }

        boolean success = args[0].equals("run") ? run(examples) : compare(examples);
        System.exit(success ? 0 : 1);
    }

    private static boolean run(List<Example> examples) throws IOException, InterruptedException {
        String cliPath = System.getenv("PHYLOSPEC_CLI");
        if (cliPath == null || cliPath.isBlank()) {
            System.err.println("Set PHYLOSPEC_CLI to the PhyloSpec CLI, for example <install>/bin/phylospec.");
            return false;
        }
        CliRunner cli = new CliRunner(Path.of(cliPath));

        Files.createDirectories(RESULTS);
        Files.writeString(CLI_VERSION, cli.version() + "\n");

        List<String> failed = new ArrayList<>();
        for (Example example : examples) {
            for (String engine : example.manifest().engines()) {
                Path runDirectory = runDirectory(example, engine);
                deleteRecursively(runDirectory);
                Files.createDirectories(runDirectory.getParent());

                System.out.println("== " + example.name() + " with " + engine);
                if (!cli.run(example.script(), engine, runDirectory)) {
                    failed.add(example.name() + " (" + engine + ")");
                }
            }
        }

        if (failed.isEmpty()) {
            System.out.println("All runs succeeded. Next: compare.");
        } else {
            System.out.println("Failed runs, see console.log in their results directory: " + failed);
        }
        return failed.isEmpty();
    }

    private static boolean compare(List<Example> examples) throws IOException {
        List<Result> results = new ArrayList<>();
        for (Example example : examples) {
            Map<String, Trace> tracesByEngine = new HashMap<>();
            for (String engine : example.manifest().engines()) {
                List<Path> logs = findLogs(runDirectory(example, engine), example.manifest());
                if (!logs.isEmpty()) {
                    Map<String, String> names = example.manifest().columnNames().getOrDefault(engine, Map.of());
                    tracesByEngine.put(engine, Trace.read(logs).withNames(names));
                }
            }
            results.addAll(Comparison.compare(example, tracesByEngine));
        }

        String cliVersion = Files.exists(CLI_VERSION) ? Files.readString(CLI_VERSION).strip() : "unknown CLI version";
        Report.write(REPORT, cliVersion, examples, results);

        for (Status status : Status.values()) {
            long count = results.stream().filter(result -> result.status() == status).count();
            System.out.println(status + ": " + count);
        }
        System.out.println("Report: " + REPORT.toAbsolutePath());
        return results.stream().noneMatch(result -> result.status() == Status.FAIL);
    }

    private static Path runDirectory(Example example, String engine) {
        return RESULTS.resolve(example.name()).resolve(engine);
    }

    /**
     * The trace files a run wrote to {@code output/}: those the manifest names, or the only
     * {@code .log} file. Empty when the example has not run with this engine or a named log is missing.
     */
    static List<Path> findLogs(Path runDirectory, Manifest manifest) throws IOException {
        Path output = runDirectory.resolve("output");
        if (!Files.isDirectory(output)) {
            return List.of();
        }
        if (!manifest.logFiles().isEmpty()) {
            List<Path> logs = manifest.logFiles().stream().map(output::resolve).toList();
            return logs.stream().allMatch(Files::exists) ? logs : List.of();
        }

        try (Stream<Path> files = Files.list(output)) {
            List<Path> logs = files.filter(path -> path.toString().endsWith(".log")).toList();
            if (logs.size() > 1) {
                throw new IllegalStateException(output + " has several .log files " + logs
                        + "; name the traces with 'log = <file>, ...' in the manifest.");
            }
            return logs;
        }
    }

    private static void deleteRecursively(Path directory) throws IOException {
        if (!Files.exists(directory)) {
            return;
        }
        try (Stream<Path> paths = Files.walk(directory)) {
            for (Path path : paths.sorted(Comparator.reverseOrder()).toList()) {
                Files.delete(path);
            }
        }
    }
}
