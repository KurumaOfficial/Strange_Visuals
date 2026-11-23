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
            names.add(active);
            saveAsync(active, config.featuresSnapshot());
        } else {
            active = stored;
        }
        sort();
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
        if (!valid(name) || exists(name)) {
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
        String target = find(name);
        if (target == null) {
            return false;
        }
        JsonObject stored = read(file(target));
        if (stored == null) {
            return false;
        }
        saveAsync(active, config.featuresSnapshot());
        if (stored.get(ConfigService.KEY_FEATURES) instanceof JsonObject sections) {
            // One quiet change for the whole profile, not a notice for every feature it turns on or off.
            QuietToggles.run(() -> {
                for (Feature feature : features.all()) {
                    if (sections.get(feature.id()) instanceof JsonObject section) {
                        config.applySection(feature, section);
                    }
                }
            });
        }
        setActive(target);
        return true;
    }

    @Override
    public boolean delete(String name) {
        String target = find(name);
        if (target == null || names.size() <= 1) {
            return false;
        }
        if (target.equals(active)) {
            String next = names.stream().filter(other -> !other.equals(target)).findFirst().orElseThrow();
            load(next);
        }
        names.remove(target);
        Path file = file(target);
        io.execute(() -> {
            try {
                Files.deleteIfExists(file);
            } catch (IOException e) {
                LOGGER.error("Could not delete the config profile {}", file, e);
            }
        });
        fire();
        return true;
    }

    @Override
    public boolean rename(String from, String to) {
        String source = find(from);
        if (source == null || !valid(to)) {
            return false;
        }
        String clash = find(to);
        if (clash != null && !clash.equals(source)) {
            return false;
        }
        names.set(names.indexOf(source), to);
        sort();
        Path oldFile = file(source);
        // The active profile is the live settings; another one is moved as it is stored.
        boolean wasActive = source.equals(active);
        JsonObject current = wasActive ? config.featuresSnapshot() : null;
        if (wasActive) {
            active = to;
            changed.run();
        }
        io.execute(() -> {
            JsonObject sections = current != null ? current : featuresOf(read(oldFile));
            try {
                if (!oldFile.equals(file(to))) {
                    Files.deleteIfExists(oldFile);
                }
            } catch (IOException e) {
                LOGGER.error("Could not remove the old config profile {}", oldFile, e);
            }
            save(to, sections);
        });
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
        io.execute(() -> save(name, sections));
    }

    /** IO thread. */
    private void save(String name, JsonObject sections) {
        JsonObject root = new JsonObject();
        root.addProperty(NAME, name);
        root.addProperty(ConfigService.KEY_SCHEMA_VERSION, ConfigService.SCHEMA_VERSION);
        root.add(ConfigService.KEY_FEATURES, sections == null ? new JsonObject() : sections.deepCopy());
        try {
            Files.createDirectories(directory);
            AtomicFiles.write(file(name), GSON.toJson(root) + "\n");
        } catch (IOException | RuntimeException e) {
            LOGGER.error("Could not save the config profile '{}'", name, e);
        }
    }

    private static JsonObject featuresOf(JsonObject stored) {
        return stored != null && stored.get(ConfigService.KEY_FEATURES) instanceof JsonObject sections ? sections : null;
    }

    private static JsonObject read(Path file) {
        try {
            JsonElement parsed = JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8));
            if (!(parsed instanceof JsonObject root)) {
                return null;
            }
            // Older profiles also receive defaults for keys that did not exist when they were saved.
            if (root.get(ConfigService.KEY_SCHEMA_VERSION) instanceof JsonPrimitive version && version.isNumber()
                && version.getAsInt() < ConfigService.SCHEMA_VERSION) {
                ConfigMigration.upgradeProfile(root, version.getAsInt());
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

    private void sort() {
        names.sort(Comparator.comparing((String name) -> name.toLowerCase(Locale.ROOT)));
    }

    private void fire() {
        for (Runnable listener : listeners) {
            listener.run();
        }
    }
}
