package dev.kuruma.core.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.Objects;

/**
 * File layer for the config document.
 *
 * <p>Writes go through a temporary file, an explicit fsync and an atomic move. A corrupt file is
 * moved aside before defaults are used, so the old bytes are never silently discarded.</p>
 */
final class ConfigFile {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/config");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private ConfigFile() {
    }

    static ReadResult read(Path file) {
        Objects.requireNonNull(file, "file");
        if (!Files.exists(file)) {
            return new ReadResult(fresh(), true, false);
        }

        try {
            String text = Files.readString(file, StandardCharsets.UTF_8);
            JsonElement parsed = JsonParser.parseString(text);
            if (!parsed.isJsonObject()) {
                throw new JsonParseException("Root must be a JSON object");
            }
            return new ReadResult(parsed.getAsJsonObject(), false, false);
        } catch (IOException | RuntimeException exception) {
            LOGGER.error("Failed to read config {}; backing it up and using defaults", file, exception);
            boolean backedUp = backup(file);
            if (!backedUp) {
                LOGGER.error("Config {} is read-only because the corrupt file could not be backed up", file);
            }
            return new ReadResult(fresh(), true, !backedUp);
        }
    }

    static void write(Path file, JsonObject document) throws IOException {
        Path parent = file.getParent();
        Path temporary = file.resolveSibling(file.getFileName() + ".tmp");
        try {
            if (parent != null) {
                Files.createDirectories(parent);
            }

            byte[] bytes = (GSON.toJson(document) + "\n").getBytes(StandardCharsets.UTF_8);
            try (FileChannel channel = FileChannel.open(
                temporary,
                StandardOpenOption.CREATE,
                StandardOpenOption.WRITE,
                StandardOpenOption.TRUNCATE_EXISTING
            )) {
                ByteBuffer buffer = ByteBuffer.wrap(bytes);
                while (buffer.hasRemaining()) {
                    channel.write(buffer);
                }
                channel.force(true);
            }

            try {
                Files.move(
                    temporary,
                    file,
                    StandardCopyOption.ATOMIC_MOVE,
                    StandardCopyOption.REPLACE_EXISTING
                );
            } catch (AtomicMoveNotSupportedException exception) {
                LOGGER.warn("Atomic move is not supported for {}; using replace", file, exception);
                Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException | RuntimeException exception) {
            try {
                Files.deleteIfExists(temporary);
            } catch (IOException cleanupException) {
                LOGGER.warn("Failed to delete temporary config {}", temporary, cleanupException);
            }
            throw exception;
        }
    }

    static JsonObject fresh() {
        JsonObject fresh = new JsonObject();
        fresh.addProperty(ConfigKeys.SCHEMA_VERSION, ConfigService.SCHEMA_VERSION);
        fresh.add(ConfigKeys.FEATURES, new JsonObject());
        fresh.add(ConfigKeys.HUD_POSITIONS, new JsonObject());
        return fresh;
    }

    private static boolean backup(Path file) {
        Path backup = file.resolveSibling(file.getFileName() + ".corrupt-" + System.currentTimeMillis());
        try {
            Files.move(file, backup, StandardCopyOption.REPLACE_EXISTING);
            LOGGER.warn("Backed up corrupt config {} to {}", file, backup);
            return true;
        } catch (IOException exception) {
            LOGGER.error("Failed to back up corrupt config {} to {}", file, backup, exception);
            return false;
        }
    }

    record ReadResult(JsonObject document, boolean created, boolean readOnly) {
    }
}
