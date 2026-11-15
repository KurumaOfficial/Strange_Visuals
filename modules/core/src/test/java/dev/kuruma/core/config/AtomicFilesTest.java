package dev.kuruma.core.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class AtomicFilesTest {

    @TempDir
    Path directory;

    @Test
    void writesUtf8CreatesParentsAndLeavesNoTemporaryFile() throws IOException {
        Path target = directory.resolve("kuruma").resolve("client.json");

        AtomicFiles.write(target, "{\"name\":\"Курума\"}");

        assertEquals("{\"name\":\"Курума\"}", Files.readString(target, StandardCharsets.UTF_8));
        assertFalse(Files.exists(target.resolveSibling("client.json.tmp")));
    }

    @Test
    void replacesAnExistingFileCompletely() throws IOException {
        Path target = directory.resolve("client.json");
        Files.writeString(target, "a much longer previous content");

        AtomicFiles.write(target, "new");

        assertEquals("new", Files.readString(target));
    }

    @Test
    void failureIsReportedAndThePreviousFileSurvives() throws IOException {
        Path blocked = directory.resolve("blocked");
        Files.createDirectory(blocked);
        Files.writeString(blocked.resolve("keep.txt"), "previous");

        assertThrows(IOException.class, () -> AtomicFiles.write(blocked, "new"));
        assertEquals("previous", Files.readString(blocked.resolve("keep.txt")));
    }
}
