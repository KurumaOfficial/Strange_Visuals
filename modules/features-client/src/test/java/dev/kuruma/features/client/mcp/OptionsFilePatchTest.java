package dev.kuruma.features.client.mcp;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.mojang.serialization.JsonOps;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.InactivityFpsLimit;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

final class OptionsFilePatchTest {

    private static final int VERSION = 4671;
    private static final int VIGNETTE_VERSION = 4651;

    @TempDir
    Path directory;

    @Test
    void updatesOnlyTheLastExactKeyAndPreservesOtherBytes() throws IOException {
        Path file = directory.resolve("options.txt");
        String beginning = "\uFEFFversion:4671\r\nmod:ряд:🌲\nmaxFps:80\rmod.maxFps:1\n";
        Files.write(file, utf8(beginning + "maxFps:120\r\nother:[\"a:b\"]"));

        commit(file, "maxFps", "90", 0);

        assertArrayEquals(utf8(beginning + "maxFps:90\r\nother:[\"a:b\"]"), Files.readAllBytes(file));
        assertOnlyTarget(file);
    }

    @Test
    void appendsUsingTheLastLineEndingAndKeepsTheFinalNewlineConvention() throws IOException {
        Path file = directory.resolve("options.txt");
        Files.writeString(file, "version:4671\r\nmod:value");
        commit(file, "enableVsync", "false", 0);
        assertArrayEquals(utf8("version:4671\r\nmod:value\r\nenableVsync:false"), Files.readAllBytes(file));

        Files.writeString(file, "version:4671\nmod:value\r\n");
        commit(file, "enableVsync", "true", 0);
        assertArrayEquals(utf8("version:4671\nmod:value\r\nenableVsync:true\r\n"), Files.readAllBytes(file));
    }

    @Test
    void inactivityPolicyUsesTheVanillaCodecAndPreservesTheGraphicsPresetAndOtherLines() throws IOException {
        Path file = directory.resolve("options.txt");
        String before = "version:4671\r\ngraphicsPreset:\"fancy\"\r\n";
        String after = "\r\nmaxFps:120\nmod:без изменений";
        Files.write(file, utf8(before + "inactivityFpsLimit:\"afk\"" + after));
        String encoded = InactivityFpsLimit.CODEC.encodeStart(JsonOps.INSTANCE, InactivityFpsLimit.MINIMIZED)
            .getOrThrow().toString();

        commit(file, "inactivityFpsLimit", encoded, 0);

        assertArrayEquals(utf8(before + "inactivityFpsLimit:\"minimized\"" + after), Files.readAllBytes(file));
        assertOnlyTarget(file);
    }

    @Test
    void createsMissingOptionsInTheCurrentVanillaFormat() throws IOException {
        Path file = directory.resolve("options.txt");
        try (OptionsFilePatch patch = OptionsFilePatch.prepare(file, "vignette", "false", VERSION, VIGNETTE_VERSION)) {
            assertFalse(Files.exists(file));
            patch.commit(() -> { }, () -> { });
        }

        assertEquals(List.of("version:" + VERSION, "vignette:false"), Files.readAllLines(file));
        assertOnlyTarget(file);
    }

    @Test
    void refusesVignetteBeforeTheMigrationButPreservesCompatibilityForFps() throws IOException {
        Path file = directory.resolve("options.txt");
        byte[] legacy = utf8("version:4650\nmod:переменные\nvignette:true\n");
        Files.write(file, legacy);
        assertThrows(OptionsFilePatch.OldOptionsFormat.class,
            () -> OptionsFilePatch.prepare(file, "vignette", "false", VERSION, VIGNETTE_VERSION));
        assertArrayEquals(legacy, Files.readAllBytes(file));
        assertOnlyTarget(file);

        commit(file, "maxFps", "90", 0);
        assertArrayEquals(utf8("version:4650\nmod:переменные\nvignette:true\nmaxFps:90\n"), Files.readAllBytes(file));

        Files.writeString(file, "version:4651\nvignette:true\n");
        commit(file, "vignette", "false", VIGNETTE_VERSION);
        assertArrayEquals(utf8("version:4651\nvignette:false\n"), Files.readAllBytes(file));

        Files.writeString(file, "vignette:true\n");
        assertThrows(OptionsFilePatch.OldOptionsFormat.class,
            () -> OptionsFilePatch.prepare(file, "vignette", "false", VERSION, VIGNETTE_VERSION));
    }

    @Test
    void rollsBackWithTheLiveSetterWhenAtomicMoveFails() throws IOException {
        Path file = directory.resolve("options.txt");
        byte[] original = utf8("version:4671\r\nmaxFps:120\r\nmod:stable\r\n");
        Files.write(file, original);
        AtomicInteger live = new AtomicInteger(120);
        AtomicInteger updates = new AtomicInteger();
        try (OptionsFilePatch patch = OptionsFilePatch.prepare(file, "maxFps", "90", VERSION, 0)) {
            Path temporary;
            try (var files = Files.list(directory)) {
                temporary = files.filter(candidate -> !file.equals(candidate)).findFirst().orElseThrow();
            }
            Files.delete(temporary);

            assertThrows(IOException.class, () -> patch.commit(() -> change(live, updates, 90),
                () -> change(live, updates, 120)));
        }

        assertEquals(120, live.get());
        assertEquals(2, updates.get());
        assertArrayEquals(original, Files.readAllBytes(file));
        assertOnlyTarget(file);
    }

    @Test
    void abortsIfAnExternalWriteOrLiveSetterFailsAndCleansUpTheTemporaryFile() throws IOException {
        Path file = directory.resolve("options.txt");
        Files.writeString(file, "maxFps:120\r\n");
        AtomicInteger live = new AtomicInteger(120);
        try (OptionsFilePatch patch = OptionsFilePatch.prepare(file, "maxFps", "90", VERSION, 0)) {
            Files.writeString(file, "maxFps:120\r\nmod:edited\n");
            assertThrows(IOException.class, () -> patch.commit(() -> live.set(90), () -> live.set(120)));
        }
        try (OptionsFilePatch patch = OptionsFilePatch.prepare(file, "maxFps", "90", VERSION, 0)) {
            assertThrows(IllegalStateException.class, () -> patch.commit(() -> {
                live.set(90);
                throw new IllegalStateException("Failed to apply runtime option");
            }, () -> live.set(120)));
        }

        assertEquals(120, live.get());
        assertArrayEquals(utf8("maxFps:120\r\nmod:edited\n"), Files.readAllBytes(file));
        assertOnlyTarget(file);
    }

    private static void commit(Path file, String key, String value, int minimumVersion) throws IOException {
        try (OptionsFilePatch patch = OptionsFilePatch.prepare(file, key, value, VERSION, minimumVersion)) {
            patch.commit(() -> { }, () -> { });
        }
    }

    private static byte[] utf8(String text) {
        return text.getBytes(StandardCharsets.UTF_8);
    }

    private static void change(AtomicInteger live, AtomicInteger updates, int value) {
        live.set(value);
        updates.incrementAndGet();
    }

    private void assertOnlyTarget(Path file) throws IOException {
        try (var files = Files.list(directory)) {
            assertEquals(List.of(file), files.toList());
        }
    }
}
