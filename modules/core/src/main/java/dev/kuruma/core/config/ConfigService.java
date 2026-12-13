package dev.kuruma.core.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.kuruma.api.client.ConfigSection;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureListener;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.style.StyleSelection;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Consumer;
import java.util.function.LongSupplier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The client config file: feature state, toggle keys, setting values and the active styles.
 *
 * <pre>{@code
 * {
 *   "schemaVersion": 6,
 *   "features": {
 *     "watermark": { "enabled": true, "bind": -1, "settings": { "style": "MONO" } }
 *   },
 *   "styles": { "gui": "style1", "hud": "style1" }
 * }
 * }</pre>
 *
 * <p>Keys this build does not know (sections of features from modules that are not installed, future
 * top-level blocks) are kept and written back untouched.
 *
 * <p>Threading: every method runs on the client thread. The document is built there, because
 * settings live there; only serialising and writing it happens on the IO executor. Changes are
 * written once they have been quiet for {@value #DEBOUNCE_MILLIS} ms, and never more often than
 * every {@value #MIN_WRITE_INTERVAL_MILLIS} ms.
 */
public final class ConfigService {

    public static final int SCHEMA_VERSION = 10;

    static final long DEBOUNCE_MILLIS = 1_000;
    static final long MIN_WRITE_INTERVAL_MILLIS = 4_000;
    static final String KEY_SCHEMA_VERSION = "schemaVersion";
    static final String KEY_FEATURES = "features";
    static final String KEY_ENABLED = "enabled";
    static final String KEY_BIND = "bind";
    static final String KEY_SETTINGS = "settings";
    static final String KEY_STYLES = "styles";

    private static final long SHUTDOWN_WRITE_TIMEOUT_SECONDS = 10;
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/config");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

    private final Path file;
    private final FeatureCatalog features;
    private final Map<String, StyleSelection<?>> styles;
    private final Executor io;
    private final LongSupplier clock;
    private final Consumer<Object> changeListener = value -> markDirty();
    private final FeatureListener featureListener = new FeatureListener() {
        @Override
        public void onEnabledChanged(Feature feature, boolean enabled) {
            markDirty();
        }

        @Override
        public void onBindChanged(Feature feature, int code) {
            markDirty();
        }
    };

    /** The document as loaded; it carries the keys this build does not know. */
    private final List<ConfigSection> ownedBlocks = new ArrayList<>();
    private final List<java.util.function.Consumer<JsonObject>> writeListeners = new java.util.concurrent.CopyOnWriteArrayList<>();
    private JsonObject document = new JsonObject();
    private boolean loaded;
    private boolean readOnly;
    private boolean dirty;
    private volatile boolean retryWrite;
    private long lastChange;
    private long lastWrite;

    /**
     * @param styles the style selection of each surface, keyed by its name in the {@code styles} block
     * @param io runs the file writes one at a time, in submission order
     * @param clock milliseconds on a monotonic or wall clock
     */
    public ConfigService(
        Path file, FeatureCatalog features, Map<String, StyleSelection<?>> styles, Executor io, LongSupplier clock) {
        this.file = Objects.requireNonNull(file, "file");
        this.features = Objects.requireNonNull(features, "features");
        this.styles = Collections.unmodifiableMap(new LinkedHashMap<>(styles));
        this.io = Objects.requireNonNull(io, "io");
        this.clock = Objects.requireNonNull(clock, "clock");
        this.lastWrite = clock.getAsLong() - MIN_WRITE_INTERVAL_MILLIS;
    }

    /**
     * Reads the file and applies it to the registered features and styles. Call it after they are
     * registered and before they are frozen, so the stored state decides what turns on.
     *
     * <p>A missing file means defaults. A file that is not a config document is moved aside to
     * {@code <name>.corrupt-<time>} and defaults are used. A file written by a newer schema is left
     * alone and the service becomes {@linkplain #isReadOnly() read-only}. Values that had to be
     * repaired or rejected schedule a rewrite.
     */
    public void load() {
        document = read();
        boolean repaired = applyFeatures(document);
        repaired |= applyStyles(document);
        for (ConfigSection section : ownedBlocks) {
            readSection(section);
        }
        loaded = true;
        if (repaired) {
            markDirty();
        }
    }

    /**
     * Adds a block before change tracking starts. Features register during installation, after
     * the built-in sections have loaded. Apply their stored data as soon as they register.
     *
     * @throws IllegalArgumentException if the key is taken
     */
    public void addSection(ConfigSection section) {
        Objects.requireNonNull(section, "section");
        String key = section.key();
        if (KEY_FEATURES.equals(key) || KEY_STYLES.equals(key) || KEY_SCHEMA_VERSION.equals(key)
            || ownedBlocks.stream().anyMatch(existing -> existing.key().equals(key))) {
            throw new IllegalArgumentException("Config block '" + key + "' is already owned");
        }
        ownedBlocks.add(section);
        if (loaded) {
            readSection(section);
        }
    }

    private void readSection(ConfigSection section) {
        section.read(document.get(section.key()) instanceof JsonObject block ? block : new JsonObject());
    }

    /** Starts tracking changes. Call it once the features and styles are frozen. */
    public void start() {
        for (ConfigSection section : ownedBlocks) {
            section.listen(this::markDirty);
        }
        features.addListener(featureListener);
        for (StyleSelection<?> selection : styles.values()) {
            selection.addListener(changeListener);
        }
        for (Feature feature : features.all()) {
            for (Setting<?> setting : feature.settingList()) {
                if (setting.isPersistent()) {
                    setting.addListener(changeListener);
                }
            }
        }
    }

    /** Hands a pending change to the IO executor when it is due. Call it every client tick. */
    public void tick() {
        if ((!dirty && !retryWrite) || readOnly) {
            return;
        }
        long now = clock.getAsLong();
        if (now - lastChange < DEBOUNCE_MILLIS || now - lastWrite < MIN_WRITE_INTERVAL_MILLIS) {
            return;
        }
        JsonObject snapshot = snapshot();
        dirty = false;
        retryWrite = false;
        lastWrite = now;
        try {
            io.execute(() -> write(snapshot));
        } catch (RejectedExecutionException closed) {
            LOGGER.debug("The config IO executor is closed; {} was not written again", file);
        }
    }

    /**
     * Writes the current state and waits for it, for shutdown. Call it before the features are turned
     * off, so the all-off state is never what gets stored.
     */
    public void saveNowBlocking() {
        if (readOnly) {
            return;
        }
        JsonObject snapshot = snapshot();
        dirty = false;
        retryWrite = false;
        lastWrite = clock.getAsLong();
        try {
            CompletableFuture.runAsync(() -> write(snapshot), io).get(SHUTDOWN_WRITE_TIMEOUT_SECONDS, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LOGGER.error("Interrupted while saving {}", file, e);
        } catch (ExecutionException | TimeoutException e) {
            LOGGER.error("Could not finish saving {}", file, e);
        }
    }

    /** Whether the file must not be written: it is from a newer version, or could not be read or set aside. */
    public boolean isReadOnly() {
        return readOnly;
    }

    private void markDirty() {
        dirty = true;
        lastChange = clock.getAsLong();
    }

    private JsonObject read() {
        if (!Files.exists(file)) {
            return new JsonObject();
        }
        String text;
        try {
            text = Files.readString(file, StandardCharsets.UTF_8);
        } catch (IOException e) {
            readOnly = true;
            LOGGER.error("Could not read {}; using defaults and leaving the file alone", file, e);
            return new JsonObject();
        }
        JsonObject root = parse(text);
        if (root == null) {
            setAside();
            return new JsonObject();
        }
        int version = root.get(KEY_SCHEMA_VERSION).getAsInt();
        if (version > SCHEMA_VERSION) {
            readOnly = true;
            LOGGER.warn("{} has schema version {}, newer than {}; using defaults and leaving the file alone",
                file, version, SCHEMA_VERSION);
            return new JsonObject();
        }
        if (version < SCHEMA_VERSION) {
            LOGGER.info("Upgrading {} from schema version {} to {}", file, version, SCHEMA_VERSION);
            ConfigMigration.upgrade(root, version);
            markDirty();
        }
        return root;
    }

    /** @return the document, or null when the text is not a config document */
    private JsonObject parse(String text) {
        JsonElement root;
        try {
            root = JsonParser.parseString(text);
        } catch (JsonParseException e) {
            LOGGER.error("{} is not valid JSON", file, e);
            return null;
        }
        if (!(root instanceof JsonObject object) || !isWhole(object.get(KEY_SCHEMA_VERSION))) {
            LOGGER.error("{} is not a config document", file);
            return null;
        }
        return object;
    }

    private void setAside() {
        Path backup = file.resolveSibling(file.getFileName() + ".corrupt-" + clock.getAsLong());
        try {
            Files.move(file, backup);
            LOGGER.warn("Moved the unreadable config to {}; using defaults", backup);
        } catch (IOException e) {
            readOnly = true;
            LOGGER.error("Could not move the unreadable config to {}; using defaults and leaving the file alone", backup, e);
        }
    }

    /** @return whether any stored value had to be repaired or rejected */
    private boolean applyFeatures(JsonObject root) {
        JsonElement stored = root.get(KEY_FEATURES);
        if (stored == null) {
            return false;
        }
        if (!(stored instanceof JsonObject sections)) {
            LOGGER.warn("Config block '{}' is not an object; using defaults", KEY_FEATURES);
            return true;
        }
        boolean repaired = false;
        for (Feature feature : features.all()) {
            if (sections.get(feature.id()) instanceof JsonObject section) {
                repaired |= applySection(feature, section);
            } else if (sections.has(feature.id())) {
                LOGGER.warn("Config section of '{}' is not an object; using defaults", feature.id());
                repaired = true;
            }
        }
        return repaired;
    }

    /**
     * Applies one feature's block (enabled, bind, settings), as the file is applied: unknown or
     * invalid values are skipped and reported. Used by the config file and by pasting a copied
     * feature.
     *
     * @return whether a value had to be repaired or rejected
     */
    public boolean applySection(Feature feature, JsonObject section) {
        String id = feature.id();
        boolean repaired = false;

        JsonElement bind = section.get(KEY_BIND);
        if (bind != null) {
            if (feature.bindable() && isWhole(bind) && KeyBindSetting.isValidCode(bind.getAsInt())) {
                features.setBind(id, bind.getAsInt());
            } else {
                LOGGER.warn("Config value {} is not a valid key for '{}'", bind, id);
                repaired = true;
            }
        }

        JsonElement stored = section.get(KEY_SETTINGS);
        if (stored instanceof JsonObject values) {
            for (Setting<?> setting : feature.settingList()) {
                JsonElement value = values.get(setting.id());
                if (setting.isPersistent() && value != null) {
                    repaired |= SettingCodec.decode(setting, value) != SettingCodec.Result.APPLIED;
                }
            }
        } else if (stored != null) {
            LOGGER.warn("Config block '{}' of '{}' is not an object; using defaults", KEY_SETTINGS, id);
            repaired = true;
        }

        JsonElement enabled = section.get(KEY_ENABLED);
        if (enabled != null) {
            boolean accepted = enabled instanceof JsonPrimitive primitive && primitive.isBoolean()
                && features.setEnabled(id, primitive.getAsBoolean());
            if (!accepted) {
                LOGGER.warn("Config value {} is not a valid '{}' state for '{}'", enabled, KEY_ENABLED, id);
                repaired = true;
            }
        }
        return repaired;
    }

    /**
     * Selects the stored style of each surface. A stored id whose style is not installed is replaced
     * by the active one; while a surface has no style at all, its stored id is kept for the day the
     * module returns.
     *
     * @return whether a stored id had to be replaced
     */
    private boolean applyStyles(JsonObject root) {
        if (!(root.get(KEY_STYLES) instanceof JsonObject stored)) {
            return false;
        }
        boolean repaired = false;
        for (Map.Entry<String, StyleSelection<?>> entry : styles.entrySet()) {
            JsonElement id = stored.get(entry.getKey());
            StyleSelection<?> selection = entry.getValue();
            if (id == null || selection.active().isEmpty()) {
                continue;
            }
            boolean selected = id instanceof JsonPrimitive primitive && primitive.isString()
                && selection.select(primitive.getAsString());
            repaired |= !selected;
        }
        return repaired;
    }

    /** One feature's current block, as the file stores it. */
    public JsonObject sectionOf(Feature feature) {
        JsonObject section = new JsonObject();
        fillSection(feature, section);
        return section;
    }

    private void fillSection(Feature feature, JsonObject section) {
        String id = feature.id();
        if (feature.alwaysEnabled()) {
            section.remove(KEY_ENABLED);
        } else {
            // A feature the client suspended after a failure is still the user's "on" (ADR-0146).
            section.addProperty(KEY_ENABLED, features.isEnabled(id) || features.isSuspended(id));
        }
        if (feature.bindable()) {
            section.addProperty(KEY_BIND, features.bind(id));
        } else {
            section.remove(KEY_BIND);
        }
        JsonObject values = child(section, KEY_SETTINGS);
        for (Setting<?> setting : feature.settingList()) {
            if (setting.isPersistent()) {
                values.add(setting.id(), SettingCodec.encode(setting));
            } else {
                values.remove(setting.id());
            }
        }
    }

    /** The loaded document with everything this build knows replaced by the current state. */
    private JsonObject snapshot() {
        JsonObject root = document.deepCopy();
        root.addProperty(KEY_SCHEMA_VERSION, SCHEMA_VERSION);
        JsonObject sections = child(root, KEY_FEATURES);
        for (Feature feature : features.all()) {
            fillSection(feature, child(sections, feature.id()));
        }
        for (Map.Entry<String, StyleSelection<?>> entry : styles.entrySet()) {
            entry.getValue().active()
                .ifPresent(style -> child(root, KEY_STYLES).addProperty(entry.getKey(), style.id()));
        }
        for (ConfigSection section : ownedBlocks) {
            section.write(child(root, section.key()));
        }
        return root;
    }

    /**
     * Calls {@code listener} on the IO thread with every document written, after the file: the
     * active config profile saves itself from the same snapshot.
     */
    public void addWriteListener(java.util.function.Consumer<JsonObject> listener) {
        writeListeners.add(Objects.requireNonNull(listener, "listener"));
    }

    /** The {@code features} block as it would be written now. Client thread. */
    public JsonObject featuresSnapshot() {
        return snapshot().getAsJsonObject(KEY_FEATURES);
    }

    /** The live config is authoritative unless an active profile was restored or edited later. */
    boolean preferProfile(Path path, JsonObject sections) {
        if (!document.has(KEY_FEATURES)) {
            return true;
        }
        if (sections.equals(document.get(KEY_FEATURES))) {
            return false;
        }
        try {
            return Files.getLastModifiedTime(path).compareTo(Files.getLastModifiedTime(file)) > 0;
        } catch (IOException e) {
            LOGGER.warn("Could not compare the config with {}", path, e);
            return false;
        }
    }

    /** The directory the config file is in. */
    public java.nio.file.Path directory() {
        return file.toAbsolutePath().getParent();
    }

    /** Asks for a write soon, as if a value had changed. */
    public void requestSave() {
        markDirty();
    }

    /** Runs on the IO executor. A failure leaves the previous file intact. */
    private void write(JsonObject snapshot) {
        try {
            AtomicFiles.write(file, GSON.toJson(snapshot) + "\n");
        } catch (IOException | RuntimeException e) {
            LOGGER.error("Could not save {}", file, e);
            retryWrite = true;
            return;
        }
        for (java.util.function.Consumer<JsonObject> listener : writeListeners) {
            try {
                listener.accept(snapshot);
            } catch (RuntimeException e) {
                LOGGER.error("A config write listener failed", e);
            }
        }
    }

    /** The object stored under {@code key}, replacing anything that is not an object. */
    private static JsonObject child(JsonObject parent, String key) {
        if (parent.get(key) instanceof JsonObject existing) {
            return existing;
        }
        JsonObject created = new JsonObject();
        parent.add(key, created);
        return created;
    }

    private static boolean isWhole(JsonElement json) {
        return SettingCodec.isWhole(json, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
}
