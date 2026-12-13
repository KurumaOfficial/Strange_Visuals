package dev.kuruma.core.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.kuruma.api.client.ConfigSection;
import dev.kuruma.api.client.ConfigProfiles;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.core.feature.QuietToggles;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Config profiles as files {@code profiles/<name in lower case>.json} next to the config, each
 * {@code {"name": ..., "schemaVersion": ..., "features": {...}}}: the {@code features} block of the
 * config. The active profile's name is the config's {@code profiles} block; the active profile is
 * written from every snapshot the config writes, on the same IO thread, and every file change of
 * the profiles goes through that thread too, so they happen in order. The list is kept in memory.
 */
public final class ConfigProfilesImpl implements ConfigProfiles, ConfigSection {

    static final String KEY = "profiles";
    static final String ACTIVE = "active";
    static final String FIRST = "default";
    private static final String NAME = "name";
    private static final Pattern VALID = Pattern.compile("[\\p{L}\\p{N}_-]{1," + MAX_NAME + "}");
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/config");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

    private final ConfigService config;
    private final FeatureCatalog features;
    private final Executor io;
    private final Path directory;
    private final List<String> names = new ArrayList<>();
    private final List<Runnable> listeners = new CopyOnWriteArrayList<>();
    // A switch can read the latest snapshot without waiting for the serial file executor.
    private final ConcurrentMap<Path, JsonObject> pendingWrites = new ConcurrentHashMap<>();
    private String active = FIRST;
    private Runnable changed = () -> { };

    public ConfigProfilesImpl(ConfigService config, FeatureCatalog features, Executor io) {
        this.config = Objects.requireNonNull(config, "config");
        this.features = Objects.requireNonNull(features, "features");
        this.io = Objects.requireNonNull(io, "io");
        this.directory = config.directory().resolve("profiles");
        config.addWriteListener(this::written);
    }

    /**
     * Finds the stored profiles and makes sure the active one exists: on a first start, or when its
     * file is gone, the current settings become it. Call it once the config is loaded.
     */
    public void start() {
        names.clear();
        if (Files.isDirectory(directory)) {
            try (DirectoryStream<Path> files = Files.newDirectoryStream(directory, "*.json")) {
                for (Path file : files) {
                    String name = storedName(file);
                    if (name != null && !exists(name)) {
                        names.add(name);
                    }
                }
            } catch (IOException e) {
                LOGGER.error("Could not list the config profiles in {}", directory, e);
            }
        }
        String stored = find(active);
        if (stored == null) {
            // An unreadable or newer file must never become the destination of autosave.
            if (Files.exists(file(active))) {
                active = unusedName("recovered");
                config.requestSave();
            }
            names.add(active);
            if (!config.isReadOnly()) {
                saveAsync(active, config.featuresSnapshot());
            }
        } else {
            active = stored;
            if (!config.isReadOnly()) {
                JsonObject sections = profileFeatures(active);
                if (sections != null && config.preferProfile(file(active), sections)) {
                    apply(sections);
                    config.requestSave();
                }
            }
        }
        if (!config.isReadOnly()) {
            LegacyProfiles.scan(config.directory(), features, this::importProfile);
        }
        sort();
    }

    private void importProfile(LegacyProfiles.Imported profile) {
        String safe = profile.name().replaceAll("[^\\p{L}\\p{N}_-]+", "_");
        String base = "P-" + safe;
        String name = unusedName(base.substring(0, Math.min(base.length(), MAX_NAME)));
        names.add(name);
        saveAsync(name, profile.sections(), null, profile.receipt());
        LOGGER.info("Imported profile '{}' with {} matching features", name, profile.sections().size());
    }

    @Override
    public List<String> names() {
        return List.copyOf(names);
    }

    @Override
    public String active() {
        return active;
    }

    @Override
    public boolean exists(String name) {
        return find(name) != null;
    }

    @Override
    public boolean valid(String name) {
        return name != null && VALID.matcher(name).matches();
    }

    @Override
    public boolean create(String name) {
        if (config.isReadOnly() || !valid(name) || exists(name) || Files.exists(file(name))) {
            return false;
        }
        // The active profile is the live settings: it keeps them, and the new one starts from them.
        JsonObject current = config.featuresSnapshot();
        saveAsync(active, current);
        names.add(name);
        sort();
        saveAsync(name, current);
        setActive(name);
        return true;
    }

    @Override
    public boolean load(String name) {
        if (config.isReadOnly()) {
            return false;
        }
        String target = find(name);
        if (target == null) {
            return false;
        }
        if (target.equals(active)) {
            return true;
        }
        JsonObject sections = profileFeatures(target);
        if (sections == null) {
            return false;
        }
        saveAsync(active, config.featuresSnapshot());
        apply(sections);
        setActive(target);
        return true;
    }

    private void apply(JsonObject sections) {
        // One quiet change for the whole profile, not a notice for every feature it turns on or off.
        QuietToggles.run(() -> {
            for (Feature feature : features.all()) {
                if (sections.get(feature.id()) instanceof JsonObject section) {
                    config.applySection(feature, section);
                }
            }
        });
    }

    @Override
    public boolean delete(String name) {
        if (config.isReadOnly()) {
            return false;
        }
        String target = find(name);
        if (target == null || names.size() <= 1) {
            return false;
        }
        if (target.equals(active)) {
            String next = names.stream().filter(other -> !other.equals(target)).findFirst().orElseThrow();
            if (!load(next)) {
                return false;
            }
        }
        names.remove(target);
        Path file = file(target);
        pendingWrites.remove(file);
        io.execute(() -> deleteFile(file));
        fire();
        return true;
    }

    @Override
    public boolean rename(String from, String to) {
        if (config.isReadOnly() || (valid(to) && !to.equalsIgnoreCase(from) && Files.isRegularFile(file(to)))) {
            return false;
        }
        String source = find(from);
        if (source == null || !valid(to)) {
            return false;
        }
        String clash = find(to);
        if (clash != null && !clash.equals(source)) {
            return false;
        }
        Path oldFile = file(source);
        // The renamed profile takes the latest live, queued or stored snapshot.
        boolean wasActive = source.equals(active);
        JsonObject sections = wasActive ? config.featuresSnapshot() : profileFeatures(source);
        if (sections == null) {
            return false;
        }
        saveAsync(to, sections, oldFile);
        names.set(names.indexOf(source), to);
        sort();
        if (!oldFile.equals(file(to))) {
            pendingWrites.remove(oldFile);
        }
        if (wasActive) {
            active = to;
            changed.run();
        }
        fire();
        return true;
    }

    @Override
    public void addListener(Runnable listener) {
        listeners.add(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public void removeListener(Runnable listener) {
        listeners.remove(listener);
    }

    // --- config block ----------------------------------------------------------------------------

    @Override
    public String key() {
        return KEY;
    }

    @Override
    public void read(JsonObject stored) {
        if (stored.get(ACTIVE) instanceof JsonPrimitive primitive && primitive.isString() && valid(primitive.getAsString())) {
            active = primitive.getAsString();
        }
    }

    @Override
    public void write(JsonObject block) {
        block.addProperty(ACTIVE, active);
    }

    @Override
    public void listen(Runnable changed) {
        this.changed = Objects.requireNonNull(changed, "changed");
    }

    // --- files -----------------------------------------------------------------------------------

    /** The config was written: the active profile follows, from the same snapshot. IO thread. */
    private void written(JsonObject snapshot) {
        if (snapshot.get(KEY) instanceof JsonObject block && block.get(ACTIVE) instanceof JsonPrimitive name
            && snapshot.get(ConfigService.KEY_FEATURES) instanceof JsonObject sections && valid(name.getAsString())) {
            save(name.getAsString(), sections);
        }
    }

    private void setActive(String name) {
        active = name;
        changed.run();
        config.requestSave();
        fire();
    }

    private void saveAsync(String name, JsonObject sections) {
        saveAsync(name, sections, null);
    }

    private void saveAsync(String name, JsonObject sections, Path oldFile) {
        saveAsync(name, sections, oldFile, null);
    }

    private void saveAsync(String name, JsonObject sections, Path oldFile, Path receipt) {
        Path target = file(name);
        pendingWrites.put(target, sections);
        io.execute(() -> {
            if (save(name, sections)) {
                pendingWrites.computeIfPresent(target, (path, latest) -> latest == sections ? null : latest);
                if (receipt != null) {
                    try {
                        AtomicFiles.write(receipt, name);
                    } catch (IOException e) {
                        LOGGER.warn("Could not record import of {}", name, e);
                    }
                }
                if (oldFile != null && !oldFile.equals(target)) {
                    deleteFile(oldFile);
                }
            }
        });
    }

    /** IO thread. */
    private boolean save(String name, JsonObject sections) {
        JsonObject root = new JsonObject();
        root.addProperty(NAME, name);
        root.addProperty(ConfigService.KEY_SCHEMA_VERSION, ConfigService.SCHEMA_VERSION);
        root.add(ConfigService.KEY_FEATURES, sections.deepCopy());
        try {
            Files.createDirectories(directory);
            AtomicFiles.write(file(name), GSON.toJson(root) + "\n");
            return true;
        } catch (IOException | RuntimeException e) {
            LOGGER.error("Could not save the config profile '{}'", name, e);
            return false;
        }
    }

    private static void deleteFile(Path file) {
        try {
            Files.deleteIfExists(file);
        } catch (IOException e) {
            LOGGER.error("Could not delete the config profile {}", file, e);
        }
    }

    private JsonObject profileFeatures(String name) {
        Path path = file(name);
        JsonObject pending = pendingWrites.get(path);
        if (pending != null) {
            return pending;
        }
        JsonObject stored = read(path);
        return stored != null && stored.get(ConfigService.KEY_FEATURES) instanceof JsonObject sections ? sections : null;
    }

    private static JsonObject read(Path file) {
        try {
            JsonElement parsed = JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8));
            if (!(parsed instanceof JsonObject root)) {
                return null;
            }
            // Older profiles also receive defaults for keys that did not exist when they were saved.
            if (!(root.get(ConfigService.KEY_FEATURES) instanceof JsonObject)) {
                return null;
            }
            if (root.has(ConfigService.KEY_SCHEMA_VERSION)) {
                if (!(root.get(ConfigService.KEY_SCHEMA_VERSION) instanceof JsonPrimitive version) || !version.isNumber()) {
                    return null;
                }
                int schema = version.getAsBigDecimal().intValueExact();
                if (schema < 0 || schema > ConfigService.SCHEMA_VERSION) {
                    return null;
                }
                if (schema < ConfigService.SCHEMA_VERSION) {
                    ConfigMigration.upgradeProfile(root, schema);
                }
            }
            return root;
        } catch (IOException | RuntimeException e) {
            LOGGER.warn("Could not read the config profile {}", file, e);
            return null;
        }
    }

    private String storedName(Path file) {
        JsonObject root = read(file);
        if (root != null && root.get(NAME) instanceof JsonPrimitive name && name.isString() && valid(name.getAsString())
            && file.getFileName().toString().equals(fileName(name.getAsString()))) {
            return name.getAsString();
        }
        return null;
    }

    private Path file(String name) {
        return directory.resolve(fileName(name));
    }

    private static String fileName(String name) {
        return name.toLowerCase(Locale.ROOT) + ".json";
    }

    /** The stored spelling of {@code name}, whatever its case, or {@code null}. */
    private String find(String name) {
        if (name == null) {
            return null;
        }
        for (String existing : names) {
            if (existing.equalsIgnoreCase(name)) {
                return existing;
            }
        }
        return null;
    }

    private String unusedName(String base) {
        String candidate = base;
        for (int n = 2; exists(candidate) || Files.exists(file(candidate)); n++) {
            String suffix = "-" + n;
            candidate = base.substring(0, Math.min(base.length(), MAX_NAME - suffix.length())) + suffix;
        }
        return candidate;
    }

    private void sort() {
        names.sort(Comparator.comparing((String name) -> name.toLowerCase(Locale.ROOT)));
    }

    private void fire() {
        for (Runnable listener : listeners) {
            listener.run();
        }
    }
}
