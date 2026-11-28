package org.phylospec.validation;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

/**
 * Runs the PhyloSpec command line ({@code bin/phylospec} of the CLI distribution). Each engine is
 * run through the CLI, the same path a user takes, so the CLI itself is validated too.
 */
final class CliRunner {

    private final Path cli;

    CliRunner(Path cli) {
        this.cli = cli;
    }

    /** The output of {@code phylospec --version}: the PhyloSpec and engine versions. */
    String version() throws IOException, InterruptedException {
        Process process = new ProcessBuilder(cli.toString(), "--version")
                .redirectErrorStream(true)
                .start();
        String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        if (process.waitFor() != 0) {
            throw new IOException("'" + cli + " --version' failed:\n" + output);
        }
        return output.strip();
    }

    /**
     * Runs {@code phylospec run --engine <engine> <script> --out <outDirectory>}, showing its
     * progress in this terminal. The CLI checks the script, builds the model and runs MCMC.
     *
     * @param outDirectory must not exist yet: the CLI never overwrites results
     * @return whether the run succeeded
     */
    boolean run(Path script, String engine, Path outDirectory) throws IOException, InterruptedException {
        Process process = new ProcessBuilder(
                cli.toString(), "run",
                "--engine", engine,
                script.toAbsolutePath().toString(),
                "--out", outDirectory.toAbsolutePath().toString()
        ).inheritIO().start();
        return process.waitFor() == 0;
    }
}
