package org.phylospec.validation;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/**
 * An example directory under {@code examples/}: one {@code .phylospec} script and its manifest.
 *
 * @param name the directory relative to {@code examples/}, such as {@code prior/normal}
 */
public record Example(String name, Path directory, Path script, Manifest manifest) {

    /**
     * Finds every directory with a manifest under {@code examplesRoot}.
     *
     * @param selected example names to keep; empty keeps all
     */
    static List<Example> discover(Path examplesRoot, List<String> selected) throws IOException {
        if (!Files.isDirectory(examplesRoot)) {
            throw new IllegalArgumentException("No examples directory: " + examplesRoot.toAbsolutePath());
        }

        List<Path> manifests;
        try (Stream<Path> paths = Files.walk(examplesRoot)) {
            manifests = paths
                    .filter(path -> path.getFileName().toString().equals(Manifest.FILE_NAME))
                    .sorted()
                    .toList();
        }

        List<Example> examples = new ArrayList<>();
        for (Path manifestFile : manifests) {
            Path directory = manifestFile.getParent();
            String name = examplesRoot.relativize(directory).toString().replace(File.separatorChar, '/');
            if (selected.isEmpty() || selected.contains(name)) {
                examples.add(new Example(name, directory, findScript(directory), Manifest.load(manifestFile)));
            }
        }

        for (String name : selected) {
            if (examples.stream().noneMatch(example -> example.name().equals(name))) {
                throw new IllegalArgumentException("Unknown example: " + name);
            }
        }
        return examples;
    }

    private static Path findScript(Path directory) throws IOException {
        try (Stream<Path> files = Files.list(directory)) {
            List<Path> scripts = files.filter(path -> path.toString().endsWith(".phylospec")).toList();
            if (scripts.size() != 1) {
                throw new IllegalArgumentException(
                        directory + " must contain exactly one .phylospec script, found " + scripts.size());
            }
            return scripts.getFirst();
        }
    }
}
