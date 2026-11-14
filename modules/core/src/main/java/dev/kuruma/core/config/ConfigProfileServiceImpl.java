package dev.kuruma.core.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import dev.kuruma.api.config.ConfigProfile;
import dev.kuruma.api.config.ConfigProfileService;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureBindings;
import dev.kuruma.core.FeatureBindingsImpl;
import dev.kuruma.core.FeatureManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * File-backed configuration profiles.
 *
 * <p>Each profile is a complete {@code client.json} snapshot written atomically under
 * {@code config/kuruma/profiles}. The live config remains the single source of truth between
 * explicit saves; the active profile is refreshed after every successful client.json write so an
 * active name never points at a stale file.</p>
 */
public final class ConfigProfileServiceImpl implements ConfigProfileService {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/profiles");
    private static final Gson GSON = new GsonBuilder()
        .setPrettyPrinting()
        .disableHtmlEscaping()
        .create();
    private static final String META_FILE = "active.json";
    private static final Pattern VALID_NAME = Pattern.compile("[A-Za-z0-9 _-]+");

    private final Path directory;
    private final Path metaFile;
    private final ConfigService config;
    private final FeatureManager features;
    private final FeatureBindingsImpl bindings;
    private volatile String active = "";

    /**
     * Creates the profile service.
     *
     * @param directory profile directory
     * @param config    live config service
     * @param features  frozen feature manager
     * @param bindings  module bind registry
     */
    public ConfigProfileServiceImpl(
        Path directory,
        ConfigService config,
        FeatureManager features,
        FeatureBindingsImpl bindings
    ) {
        this.directory = Objects.requireNonNull(directory, "directory").toAbsolutePath();
        this.metaFile = this.directory.resolve(META_FILE);
        this.config = Objects.requireNonNull(config, "config");
        this.features = Objects.requireNonNull(features, "features");
        this.bindings = Objects.requireNonNull(bindings, "bindings");
    }

    /**
     * Loads the active profile name and creates a default profile when the directory is empty.
     */
    public void initialize() {
        try {
            Files.createDirectories(directory);
        } catch (IOException exception) {
            LOGGER.error("Cannot create profile directory {}", directory, exception);
            return;
        }
        String stored = readActiveName();
        List<ConfigProfile> existing = profiles();
        if (existing.isEmpty()) {
            active = isValidName(stored) ? stored : "default";
            if (!save(active)) {
                LOGGER.error("Cannot create initial profile '{}'", active);
            }
            return;
        }
        if (isValidName(stored) && findFile(stored) != null) {
            active = stored;
            return;
        }
        active = existing.get(0).name();
        writeActiveName(active);
    }

    @Override
    public List<ConfigProfile> profiles() {
        if (!Files.isDirectory(directory)) {
            return List.of();
        }
        List<ConfigProfile> profiles = new ArrayList<>();
        try (Stream<Path> stream = Files.list(directory)) {
            stream.filter(Files::isRegularFile)
                .filter(path -> path.getFileName().toString().toLowerCase().endsWith(".json"))
                .filter(path -> !META_FILE.equalsIgnoreCase(path.getFileName().toString()))
                .forEach(path -> {
                    String name = nameOf(path);
                    if (!isValidName(name)) {
                        return;
                    }
                    long modified;
                    try {
                        modified = Files.getLastModifiedTime(path).toMillis();
                    } catch (IOException exception) {
                        modified = 0L;
                    }
                    profiles.add(new ConfigProfile(name, modified, name.equals(active)));
                });
        } catch (IOException exception) {
            LOGGER.error("Cannot list profiles in {}", directory, exception);
            return List.of();
        }
        profiles.sort(
            Comparator.comparing(ConfigProfile::active).reversed()
                .thenComparing(profile -> profile.name().toLowerCase())
        );
        return List.copyOf(profiles);
    }

    @Override
    public String activeProfile() {
        String current = active;
        return current == null ? "" : current;
    }

    @Override
    public boolean save(String name) {
        String normalized = normalizeName(name);
        if (normalized == null) {
            return false;
        }
        String existing = findNameIgnoreCase(normalized);
        if (existing != null && !existing.equals(normalized)) {
            LOGGER.warn("Profile name '{}' collides with '{}' on this filesystem", normalized, existing);
            return false;
        }
        JsonObject snapshot = config.snapshot();
        overlayRuntimeState(snapshot);
        if (!writeProfile(normalized, snapshot)) {
            return false;
        }
        active = normalized;
        writeActiveName(normalized);
        return true;
    }

    @Override
    public boolean load(String name) {
        Path file = findFile(name);
        if (file == null) {
            return false;
        }
        JsonObject profile;
        try {
            profile = JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8))
                .getAsJsonObject();
        } catch (IOException | JsonParseException | IllegalStateException exception) {
            LOGGER.error("Cannot read profile {}", file, exception);
            return false;
        }
        if (!config.applySnapshot(profile)) {
            return false;
        }
        applyRuntimeState(profile);
        active = nameOf(file);
        writeActiveName(active);
        return true;
    }

    @Override
    public boolean delete(String name) {
        Path file = findFile(name);
        if (file == null) {
            return false;
        }
        String normalized = nameOf(file);
        if (normalized.equals(active)) {
            String next = nextProfile(normalized);
            if (next == null) {
                LOGGER.warn("Cannot delete the only profile '{}'", normalized);
                return false;
            }
            if (!load(next)) {
                LOGGER.error("Cannot switch away from profile '{}' before deleting it", normalized);
                return false;
            }
        }
        try {
            Files.deleteIfExists(file);
            return true;
        } catch (IOException exception) {
            LOGGER.error("Cannot delete profile {}", file, exception);
            return false;
        }
    }

    @Override
    public boolean rename(String oldName, String newName) {
        Path oldFile = findFile(oldName);
        String normalized = normalizeName(newName);
        if (oldFile == null || normalized == null) {
            return false;
        }
        String old = nameOf(oldFile);
        String collision = findNameIgnoreCase(normalized);
        if (collision != null && !collision.equals(old)) {
            return false;
        }
        Path newFile = directory.resolve(normalized + ".json");
        try {
            moveAtomically(oldFile, newFile);
        } catch (IOException exception) {
            LOGGER.error("Cannot rename profile {} to {}", oldFile, newFile, exception);
            return false;
        }
        if (old.equals(active)) {
            active = normalized;
            writeActiveName(normalized);
        }
        return true;
    }

    /**
     * Refreshes the active profile from the last successful client.json write.
     *
     * <p>Runs on the config IO thread. It copies only the serialized config document; feature
     * enable states and binds for untouched defaults are reconstructed from defaults on load.</p>
     */
    public void saveActiveSnapshot() {
        String current = active;
        if (current == null || current.isBlank() || config.isReadOnly()) {
            return;
        }
        writeProfile(current, config.snapshot());
    }

    private void overlayRuntimeState(JsonObject snapshot) {
        JsonObject featuresObject = ensureObject(snapshot, "features");
        for (Feature feature : features.features()) {
            JsonObject featureObject = ensureObject(featuresObject, feature.id());
            featureObject.addProperty("enabled", features.isEnabled(feature.id()));
            if (feature.showEnable() && feature.bindable()) {
                featureObject.addProperty("bind", bindings.bind(feature.id()));
            }
        }
    }

    private void applyRuntimeState(JsonObject profile) {
        JsonObject featuresObject = profile.has("features") && profile.get("features").isJsonObject()
            ? profile.getAsJsonObject("features")
            : new JsonObject();
        Map<String, Boolean> states = new HashMap<>();
        Map<String, Integer> binds = new HashMap<>();
        for (Feature feature : features.features()) {
            JsonObject featureObject = featuresObject.has(feature.id())
                && featuresObject.get(feature.id()).isJsonObject()
                ? featuresObject.getAsJsonObject(feature.id())
                : new JsonObject();
            states.put(feature.id(), readEnabled(featureObject, feature));
            if (feature.showEnable() && feature.bindable()) {
                Integer bind = readBind(featureObject);
                binds.put(feature.id(), bind == null ? FeatureBindings.UNBOUND : bind);
            }
        }
        features.applyStatesSilently(states);
        bindings.applyBindsSilently(binds);
    }

    private static boolean readEnabled(JsonObject featureObject, Feature feature) {
        JsonElement element = featureObject.get("enabled");
        if (element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isBoolean()) {
            return element.getAsBoolean();
        }
        return feature.isEnabledByDefault();
    }

    private static Integer readBind(JsonObject featureObject) {
        JsonElement element = featureObject.get("bind");
        if (element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
            return element.getAsInt();
        }
        return null;
    }

    private boolean writeProfile(String name, JsonObject snapshot) {
        try {
            Files.createDirectories(directory);
            Path target = directory.resolve(name + ".json");
            Path temporary = Files.createTempFile(directory, ".kuruma-profile-", ".tmp");
            try {
                Files.writeString(temporary, GSON.toJson(snapshot), StandardCharsets.UTF_8);
                moveAtomically(temporary, target);
            } finally {
                Files.deleteIfExists(temporary);
            }
            return true;
        } catch (IOException exception) {
            LOGGER.error("Cannot write profile '{}' in {}", name, directory, exception);
            return false;
        }
    }

    private static void moveAtomically(Path source, Path target) throws IOException {
        try {
            Files.move(
                source,
                target,
                StandardCopyOption.ATOMIC_MOVE,
                StandardCopyOption.REPLACE_EXISTING
            );
        } catch (AtomicMoveNotSupportedException exception) {
            Files.move(source, target, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private String readActiveName() {
        if (!Files.isRegularFile(metaFile)) {
            return "";
        }
        try {
            JsonElement parsed = JsonParser.parseString(Files.readString(metaFile, StandardCharsets.UTF_8));
            if (!parsed.isJsonObject()) {
                return "";
            }
            JsonElement activeElement = parsed.getAsJsonObject().get("active");
            if (activeElement == null || !activeElement.isJsonPrimitive()
                || !activeElement.getAsJsonPrimitive().isString()) {
                return "";
            }
            return activeElement.getAsString();
        } catch (IOException | JsonParseException | IllegalStateException exception) {
            LOGGER.warn("Cannot read profile metadata {}", metaFile, exception);
            return "";
        }
    }

    private void writeActiveName(String name) {
        JsonObject root = new JsonObject();
        root.addProperty("schemaVersion", 1);
        root.addProperty("active", name);
        try {
            Files.createDirectories(directory);
            Path temporary = Files.createTempFile(directory, ".kuruma-active-", ".tmp");
            try {
                Files.writeString(temporary, GSON.toJson(root), StandardCharsets.UTF_8);
                moveAtomically(temporary, metaFile);
            } finally {
                Files.deleteIfExists(temporary);
            }
        } catch (IOException exception) {
            LOGGER.error("Cannot write profile metadata {}", metaFile, exception);
        }
    }

    private String nextProfile(String name) {
        for (ConfigProfile profile : profiles()) {
            if (!profile.name().equals(name)) {
                return profile.name();
            }
        }
        return null;
    }

    private String findNameIgnoreCase(String name) {
        for (ConfigProfile profile : profiles()) {
            if (profile.name().equalsIgnoreCase(name)) {
                return profile.name();
            }
        }
        return null;
    }

    private Path findFile(String name) {
        if (name == null) {
            return null;
        }
        String trimmed = name.trim();
        if (!isValidName(trimmed)) {
            return null;
        }
        Path exact = directory.resolve(trimmed + ".json");
        if (Files.isRegularFile(exact)) {
            return exact;
        }
        try (Stream<Path> stream = Files.list(directory)) {
            return stream.filter(Files::isRegularFile)
                .filter(path -> path.getFileName().toString().equalsIgnoreCase(trimmed + ".json"))
                .findFirst()
                .orElse(null);
        } catch (IOException exception) {
            return null;
        }
    }

    private static String nameOf(Path file) {
        String name = file.getFileName().toString();
        int dot = name.lastIndexOf('.');
        return dot > 0 ? name.substring(0, dot) : name;
    }

    private static String normalizeName(String name) {
        if (name == null) {
            return null;
        }
        String trimmed = name.trim();
        if (trimmed.isEmpty() || trimmed.length() > MAX_NAME_LENGTH) {
            return null;
        }
        if (!VALID_NAME.matcher(trimmed).matches()) {
            return null;
        }
        if (trimmed.equalsIgnoreCase("active")) {
            return null;
        }
        return trimmed;
    }

    private static boolean isValidName(String name) {
        return normalizeName(name) != null;
    }

    private static JsonObject ensureObject(JsonObject root, String key) {
        JsonElement element = root.get(key);
        if (element != null && element.isJsonObject()) {
            return element.getAsJsonObject();
        }
        JsonObject object = new JsonObject();
        root.add(key, object);
        return object;
    }
}
