package org.phylospec.validation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.phylospec.validation.Check.Statistic;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ManifestTest {

    @TempDir
    Path directory;

    @Test
    void readsGeneratorsChecksAndDefaults() throws IOException {
        Manifest manifest = load("""
                generators = hky, Dirichlet
                check.kappa.mean = cross-engine
                check.baseFrequencies.1.variance = 0.0125
                """);

        assertEquals(List.of("hky", "Dirichlet"), manifest.generators());
        assertEquals(List.of("beast3", "beastx"), manifest.engines());
        assertEquals(0.1, manifest.burnin());
        assertEquals(List.of(), manifest.logFiles());
        assertEquals(List.of(
                new Check("baseFrequencies.1", Statistic.VARIANCE, 0.0125),
                new Check("kappa", Statistic.MEAN, null)
        ), manifest.checks());
    }

    @Test
    void readsSeveralLogFiles() throws IOException {
        Manifest manifest = load("""
                generators = exp, log
                log = expZ.log, logY.log
                check.expZ.mean = 1.0
                """);

        assertEquals(List.of("expZ.log", "logY.log"), manifest.logFiles());
    }

    @Test
    void readsColumnNamesPerEngine() throws IOException {
        Manifest manifest = load("""
                generators = exp, Dirichlet
                column.beast3.expZ = exp
                column.beast3.pi.1 = frequencies.1
                check.expZ.mean = 1.0
                """);

        assertEquals(Map.of("beast3", Map.of("expZ", "exp", "pi.1", "frequencies.1")), manifest.columnNames());
        assertEquals(Map.of(), manifest.columnNames().getOrDefault("beastx", Map.of()));
    }

    @Test
    void rejectsColumnNamesForAnEngineThatDoesNotRun() {
        assertThrows(IllegalArgumentException.class, () -> load("""
                generators = exp
                engines = beastx
                column.beast3.expZ = exp
                check.expZ.mean = 1.0
                """));
        assertThrows(IllegalArgumentException.class, () -> load("""
                generators = exp
                column.beast3 = exp
                check.expZ.mean = 1.0
                """));
    }

    @Test
    void rejectsUnknownStatistic() {
        assertThrows(IllegalArgumentException.class, () -> load("""
                generators = Normal
                check.x.median = 1.0
                """));
    }

    @Test
    void rejectsCrossEngineCheckWithOneEngine() {
        assertThrows(IllegalArgumentException.class, () -> load("""
                generators = Normal
                engines = beastx
                check.x.mean = cross-engine
                """));
    }

    @Test
    void rejectsManifestWithoutChecks() {
        assertThrows(IllegalArgumentException.class, () -> load("generators = Normal\n"));
    }

    @Test
    void discoversNestedExamples() throws IOException {
        Path normal = Files.createDirectories(directory.resolve("prior/normal"));
        Files.writeString(normal.resolve("normal.phylospec"), "Real x ~ Normal(mean=1.0, sd=2.0)\n");
        Files.writeString(normal.resolve(Manifest.FILE_NAME), "generators = Normal\ncheck.x.mean = 1.0\n");

        List<Example> examples = Example.discover(directory, List.of());

        assertEquals(1, examples.size());
        assertEquals("prior/normal", examples.getFirst().name());
        assertEquals(normal.resolve("normal.phylospec"), examples.getFirst().script());
        assertThrows(IllegalArgumentException.class, () -> Example.discover(directory, List.of("prior/gamma")));
    }

    private Manifest load(String content) throws IOException {
        Path file = directory.resolve(Manifest.FILE_NAME);
        Files.writeString(file, content);
        return Manifest.load(file);
    }
}
