package org.phylospec.validation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TraceTest {

    @TempDir
    Path directory;

    @Test
    void readsColumnsByNameAndSkipsComments() throws IOException {
        Path log = write("test.log", """
                # BEAST X log
                state\tposterior\tx
                0\t-1.5\t0.2
                100\t-1.25\t0.4
                """);

        Trace trace = Trace.read(log);

        assertEquals(List.of("state", "posterior", "x"), List.copyOf(trace.columns().keySet()));
        assertArrayEquals(new double[]{0.2, 0.4}, trace.column("x").orElseThrow());
        assertTrue(trace.column("y").isEmpty());
    }

    /** A manifest names vector elements as BEAST 3 does (pi.1); BEAST X writes pi1. */
    @Test
    void findsBeastXVectorElementsByTheirBeast3Name() {
        Trace beastX = new Trace(Map.of("pi1", new double[]{0.25}, "pi10", new double[]{0.5}));
        Trace beast3 = new Trace(Map.of("pi.1", new double[]{0.3}, "pi1", new double[]{0.9}));

        assertArrayEquals(new double[]{0.25}, beastX.column("pi.1").orElseThrow());
        assertArrayEquals(new double[]{0.5}, beastX.column("pi.10").orElseThrow());
        assertArrayEquals(new double[]{0.3}, beast3.column("pi.1").orElseThrow());
        assertTrue(beastX.column("pi.2").isEmpty());
    }

    /** BEAST 3 logs a Boolean as true or false; it is read as 1 or 0, as BEAST X logs it. */
    @Test
    void readsBooleansAsOneAndZero() throws IOException {
        Path log = write("boolean.log", "Sample\tb\n0\ttrue\n1000\tfalse\n");

        assertArrayEquals(new double[]{1.0, 0.0}, Trace.read(log).column("b").orElseThrow());
    }

    @Test
    void rejectsIncompleteRow() throws IOException {
        Path log = write("truncated.log", "state\tx\n0\t0.2\n100\n");

        assertThrows(IllegalStateException.class, () -> Trace.read(log));
    }

    @Test
    void findsTheOnlyLogOfARun() throws IOException {
        Path output = Files.createDirectories(directory.resolve("run/output"));
        Files.writeString(output.resolve("normal.log"), "state\tx\n");
        Files.writeString(output.resolve("normal.trees"), "");
        Manifest manifest = manifest(List.of());

        assertEquals(List.of(output.resolve("normal.log")), Main.findLogs(directory.resolve("run"), manifest));
        assertEquals(List.of(), Main.findLogs(directory.resolve("not-run"), manifest));
    }

    @Test
    void findsTheNamedLogsOnlyWhenAllExist() throws IOException {
        Path output = Files.createDirectories(directory.resolve("run/output"));
        Files.writeString(output.resolve("a.log"), "state\tx\n");
        Files.writeString(output.resolve("b.log"), "state\ty\n");

        assertEquals(List.of(output.resolve("a.log"), output.resolve("b.log")),
                Main.findLogs(directory.resolve("run"), manifest(List.of("a.log", "b.log"))));
        assertEquals(List.of(), Main.findLogs(directory.resolve("run"), manifest(List.of("a.log", "c.log"))));
    }

    /** Values that BEAST 3 cannot log with one logger are logged to several files and read together. */
    @Test
    void readsTheColumnsOfSeveralLogs() throws IOException {
        Path first = write("expZ.log", "Sample\texpZ\n0\t1.5\n1000\t2.5\n");
        Path second = write("logY.log", "Sample\tlogY\n0\t0.5\n1000\t1.5\n");

        Trace trace = Trace.read(List.of(first, second));

        assertEquals(List.of("Sample", "expZ", "logY"), List.copyOf(trace.columns().keySet()));
        assertArrayEquals(new double[]{1.5, 2.5}, trace.column("expZ").orElseThrow());
        assertArrayEquals(new double[]{0.5, 1.5}, trace.column("logY").orElseThrow());
    }

    /** BEAST 3 names a logged computed value after its function (exp), not its variable (expZ). */
    @Test
    void findsAColumnUnderTheManifestsName() {
        Trace beast3 = new Trace(Map.of("exp", new double[]{1.5}));

        Trace named = beast3.withNames(Map.of("expZ", "exp", "logY", "log"));

        assertArrayEquals(new double[]{1.5}, named.column("expZ").orElseThrow());
        assertArrayEquals(new double[]{1.5}, named.column("exp").orElseThrow());
        assertTrue(named.column("logY").isEmpty());
    }

    private static Manifest manifest(List<String> logFiles) {
        return new Manifest(List.of("Normal"), List.of("beast3"), 0.1, logFiles, Map.of(),
                List.of(new Check("x", Check.Statistic.MEAN, 1.0)));
    }

    private Path write(String name, String content) throws IOException {
        Path file = directory.resolve(name);
        Files.writeString(file, content);
        return file;
    }
}
