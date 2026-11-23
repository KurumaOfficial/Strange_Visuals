package dev.kuruma.features.client.mcp;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.serialization.Codec;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

final class MinecraftVideoSettingsTest {

    private static final Codec<Integer> RENDER_DISTANCE = Codec.intRange(2, 32);

    @TempDir
    Path directory;

    @Test
    void confirmsOnlyTheLastExactAssignment() throws IOException {
        Path file = options("version:4671\r\nrenderDistance:8\nrenderDistance:12\r\n"
            + "mod.renderDistance:8\nrenderDistanceExtra:8\nrenderDistance\n renderDistance:8");

        assertFalse(persisted(file, 8));
        assertTrue(persisted(file, 12));
    }

    @Test
    void ignoresMalformedValuesThatTheLastAssignmentReplaces() throws IOException {
        assertTrue(persisted(options("renderDistance:{\nrenderDistance:12\n"), 12));
    }

    @Test
    void rejectsMalformedLastAssignmentEvenIfAnEarlierValueMatches() throws IOException {
        Path file = options("renderDistance:8\nrenderDistance:{\n");

        assertThrows(IOException.class, () -> persisted(file, 8));
    }

    @Test
    void rejectsAbsentEmptyAndOutOfRangeValues() throws IOException {
        assertFalse(persisted(options("mod.renderDistance:8\nrenderDistance\n"), 8));
        assertFalse(persisted(options("renderDistance:8\nrenderDistance:\n"), 8));
        assertFalse(persisted(options("renderDistance:8\nrenderDistance:100\n"), 8));
    }

    private Path options(String text) throws IOException {
        return Files.writeString(directory.resolve("options.txt"), text);
    }

    private static boolean persisted(Path file, int requested) throws IOException {
        return MinecraftVideoSettings.persisted(file, RENDER_DISTANCE, "renderDistance", requested);
    }
}
