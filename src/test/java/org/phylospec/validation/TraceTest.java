package org.phylospec.validation;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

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
        Manifest manifest = new Manifest(List.of("Normal"), List.of("beast3"), 0.1, null,
                List.of(new Check("x", Check.Statistic.MEAN, 1.0)));

        assertEquals(Optional.of(output.resolve("normal.log")), Main.findLog(directory.resolve("run"), manifest));
        assertEquals(Optional.empty(), Main.findLog(directory.resolve("not-run"), manifest));
    }

    private Path write(String name, String content) throws IOException {
        Path file = directory.resolve(name);
        Files.writeString(file, content);
        return file;
    }
}
