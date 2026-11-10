package dev.kuruma.core.social;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import dev.kuruma.api.social.ClientUserManagementService;
import dev.kuruma.api.social.ClientUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Persistent client-user list used by the tab-list badge renderer.
 *
 * <p>The list stores names exactly as entered, compares case-insensitively and writes every
 * mutation to {@code client-users.json}. Malformed files are reported and leave the list empty.</p>
 */
public final class MutableClientUserService
    implements ClientUserService, ClientUserManagementService {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/client-users");
    private static final Gson GSON = new GsonBuilder()
        .setPrettyPrinting()
        .disableHtmlEscaping()
        .create();

    private final Path file;
    private final Set<String> users = new LinkedHashSet<>();

    /**
     * Creates the service.
     *
     * @param file client-users JSON path
     */
    public MutableClientUserService(Path file) {
        this.file = Objects.requireNonNull(file, "file");
        load();
    }

    @Override
    public boolean isClientUser(String name) {
        return name != null && findIgnoreCase(name) != null;
    }

    @Override
    public List<String> clientUsers() {
        return List.copyOf(users);
    }

    @Override
    public boolean addClientUser(String name) {
        String normalized = normalize(name);
        if (normalized == null || findIgnoreCase(normalized) != null) {
            return false;
        }
        users.add(normalized);
        save();
        return true;
    }

    @Override
    public boolean removeClientUser(String name) {
        String normalized = normalize(name);
        if (normalized == null) {
            return false;
        }
        String existing = findIgnoreCase(normalized);
        if (existing == null) {
            return false;
        }
        users.remove(existing);
        save();
        return true;
    }

    @Override
    public void clearClientUsers() {
        if (users.isEmpty()) {
            return;
        }
        users.clear();
        save();
    }

    private String findIgnoreCase(String name) {
        for (String user : users) {
            if (user.equalsIgnoreCase(name)) {
                return user;
            }
        }
        return null;
    }

    private static String normalize(String name) {
        if (name == null) {
            return null;
        }
        String trimmed = name.trim();
        if (trimmed.isEmpty() || trimmed.length() > 32) {
            return null;
        }
        return trimmed;
    }

    private void load() {
        if (!Files.exists(file)) {
            return;
        }
        try {
            JsonElement parsed = JsonParser.parseString(Files.readString(file));
            if (!parsed.isJsonObject()) {
                LOGGER.error("Client-user file {} is not a JSON object", file);
                return;
            }
            JsonElement entries = parsed.getAsJsonObject().get("users");
            if (entries == null || !entries.isJsonArray()) {
                LOGGER.error("Client-user file {} has no 'users' array", file);
                return;
            }
            JsonArray array = entries.getAsJsonArray();
            for (JsonElement entry : array) {
                if (!entry.isJsonPrimitive() || !entry.getAsJsonPrimitive().isString()) {
                    LOGGER.error("Ignoring non-string client-user entry in {}", file);
                    continue;
                }
                String normalized = normalize(entry.getAsString());
                if (normalized != null) {
                    users.add(normalized);
                }
            }
        } catch (IOException exception) {
            LOGGER.error("Cannot read client-user file {}", file, exception);
        } catch (JsonParseException | IllegalStateException exception) {
            LOGGER.error("Cannot parse client-user file {}", file, exception);
        }
    }

    private void save() {
        JsonObject root = new JsonObject();
        JsonArray array = new JsonArray();
        for (String user : users) {
            array.add(user);
        }
        root.add("users", array);
        try {
            Path parent = file.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            Files.writeString(file, GSON.toJson(root));
        } catch (IOException exception) {
            LOGGER.error("Cannot save client-user file {}", file, exception);
        }
    }
}
