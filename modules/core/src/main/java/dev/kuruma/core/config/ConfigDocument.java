package dev.kuruma.core.config;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.kuruma.api.feature.FeatureBindings;
import dev.kuruma.api.hud.HudPosition;
import dev.kuruma.api.setting.Setting;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * In-memory config document.
 *
 * <p>Only known setting paths are updated. Unknown top-level keys, unknown feature sections and
 * unknown setting keys stay in the document and are written back unchanged.</p>
 */
final class ConfigDocument {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/config");
    private static final Map<String, Map<String, String>> LEGACY_SETTING_IDS = Map.of(
        "playerinfo", Map.of("components", "playerinfocomponents")
    );

    private final ConfigIndex index;
    private final Set<String> invalidHudPositions = new HashSet<>();
    private JsonObject root;
    private boolean dirty;
    private boolean readOnly;

    ConfigDocument(ConfigIndex index) {
        this.index = Objects.requireNonNull(index, "index");
        this.root = ConfigFile.fresh();
        this.dirty = true;
    }

    void load(ConfigFile.ReadResult result) {
        root = Objects.requireNonNull(result.document(), "result.document");
        dirty = result.created();
        readOnly = result.readOnly();

        int schemaVersion = readSchemaVersion();
        if (schemaVersion > ConfigService.SCHEMA_VERSION) {
            readOnly = true;
            applyDefaults();
            LOGGER.error(
                "Config uses schemaVersion {}, newer than supported {}; refusing to overwrite",
                schemaVersion,
                ConfigService.SCHEMA_VERSION
            );
            return;
        }
        if (schemaVersion < ConfigService.SCHEMA_VERSION) {
            root.addProperty(ConfigKeys.SCHEMA_VERSION, ConfigService.SCHEMA_VERSION);
            dirty = true;
            LOGGER.info("Migrated config from schema {} to {}", schemaVersion, ConfigService.SCHEMA_VERSION);
        }

        ensureObject(ConfigKeys.FEATURES);
        ensureObject(ConfigKeys.HUD_POSITIONS);
        applySettings();
    }

    void refresh() {
        JsonObject featuresObject = ensureObject(ConfigKeys.FEATURES);
        ensureObject(ConfigKeys.HUD_POSITIONS);
        for (ConfigIndex.FeatureSettings feature : index.features()) {
            if (feature.settings().isEmpty()) {
                continue;
            }
            JsonObject featureObject = ensureFeatureObject(featuresObject, feature.id());
            for (Setting<?> setting : feature.settings()) {
                featureObject.add(setting.id(), ConfigJson.toJson(setting));
            }
        }
    }

    /**
     * Puts the document into a safe read-only state after an unexpected load failure.
     */
    void failSafe() {
        readOnly = true;
        dirty = false;
        applyDefaults();
    }

    JsonObject root() {
        return root;
    }

    /**
     * Returns a deep copy of the current document for a saved profile.
     *
     * @return detached document
     */
    JsonObject snapshot() {
        return root.deepCopy();
    }

    /**
     * Replaces the document with a saved profile and applies every known setting.
     *
     * <p>Unknown keys are preserved. A newer schema or a non-object root is rejected so a profile
     * written by a future client can never silently downgrade the live config.</p>
     *
     * @param snapshot saved profile document
     * @return {@code true} when the snapshot was applied
     */
    boolean applySnapshot(JsonObject snapshot) {
        if (snapshot == null) {
            return false;
        }
        JsonObject copy = snapshot.deepCopy();
        JsonElement versionElement = copy.get(ConfigKeys.SCHEMA_VERSION);
        int version = ConfigService.SCHEMA_VERSION;
        if (versionElement != null && versionElement.isJsonPrimitive()
            && versionElement.getAsJsonPrimitive().isNumber()) {
            version = versionElement.getAsInt();
        }
        if (version > ConfigService.SCHEMA_VERSION) {
            LOGGER.error(
                "Profile uses schemaVersion {}, newer than supported {}; refusing to apply",
                version,
                ConfigService.SCHEMA_VERSION
            );
            return false;
        }
        copy.addProperty(ConfigKeys.SCHEMA_VERSION, ConfigService.SCHEMA_VERSION);
        root = copy;
        readOnly = false;
        dirty = true;
        invalidHudPositions.clear();
        ensureObject(ConfigKeys.FEATURES);
        ensureObject(ConfigKeys.HUD_POSITIONS);
        applySettings();
        return true;
    }

    /**
     * Returns a stored feature enable state, or {@code null} when the user has not chosen one.
     *
     * @param featureId stable feature identifier
     * @return persisted state or {@code null}
     */
    Boolean featureEnabled(String featureId) {
        Objects.requireNonNull(featureId, "featureId");
        JsonObject features = ensureObject(ConfigKeys.FEATURES);
        JsonElement rawFeature = features.get(featureId);
        if (rawFeature == null || !rawFeature.isJsonObject()) {
            return null;
        }
        JsonElement raw = rawFeature.getAsJsonObject().get(ConfigKeys.ENABLED);
        if (raw == null) {
            return null;
        }
        if (!raw.isJsonPrimitive() || !raw.getAsJsonPrimitive().isBoolean()) {
            LOGGER.warn("Feature '{}' has a non-boolean enabled state; using its default", featureId);
            return null;
        }
        return raw.getAsBoolean();
    }

    /**
     * Returns a stored module-level bind, or {@code null} when the user has not chosen one.
     *
     * @param featureId stable feature identifier
     * @return persisted GLFW code or {@code null}
     */
    Integer featureBind(String featureId) {
        Objects.requireNonNull(featureId, "featureId");
        JsonObject features = ensureObject(ConfigKeys.FEATURES);
        JsonElement rawFeature = features.get(featureId);
        if (rawFeature == null || !rawFeature.isJsonObject()) {
            return null;
        }
        JsonElement raw = rawFeature.getAsJsonObject().get(ConfigKeys.BIND);
        if (raw == null) {
            return null;
        }
        if (!raw.isJsonPrimitive() || !raw.getAsJsonPrimitive().isNumber()) {
            LOGGER.warn("Feature '{}' has a non-numeric bind; using no bind", featureId);
            return null;
        }
        int key = raw.getAsInt();
        if (key < FeatureBindings.UNBOUND) {
            LOGGER.warn("Feature '{}' has an invalid bind {}; using no bind", featureId, key);
            return null;
        }
        return key;
    }

    /**
     * Stores a module-level bind.
     *
     * @param featureId stable feature identifier
     * @param key       GLFW key or mouse button code, or {@code -1} to clear
     * @return {@code true} when the document changed
     */
    boolean setFeatureBind(String featureId, int key) {
        Objects.requireNonNull(featureId, "featureId");
        JsonObject features = ensureObject(ConfigKeys.FEATURES);
        JsonObject featureObject = ensureFeatureObject(features, featureId);
        JsonElement raw = featureObject.get(ConfigKeys.BIND);
        if (raw != null && raw.isJsonPrimitive()
            && raw.getAsJsonPrimitive().isNumber()
            && raw.getAsInt() == key) {
            return false;
        }
        featureObject.addProperty(ConfigKeys.BIND, key);
        dirty = true;
        return true;
    }

    /**
     * Stores a feature enable state.
     *
     * @param featureId stable feature identifier
     * @param enabled   new state
     * @return {@code true} when the document changed
     */
    boolean setFeatureEnabled(String featureId, boolean enabled) {
        Objects.requireNonNull(featureId, "featureId");
        JsonObject features = ensureObject(ConfigKeys.FEATURES);
        JsonObject featureObject = ensureFeatureObject(features, featureId);
        JsonElement raw = featureObject.get(ConfigKeys.ENABLED);
        if (raw != null && raw.isJsonPrimitive()
            && raw.getAsJsonPrimitive().isBoolean()
            && raw.getAsBoolean() == enabled) {
            return false;
        }
        featureObject.addProperty(ConfigKeys.ENABLED, enabled);
        dirty = true;
        return true;
    }

    /**
     * Returns a stored HUD position or the supplied defaults.
     *
     * <p>The expected shape is {@code "hudPositions": {"element": {"x": 10, "y": 20}}}. Invalid
     * entries are warned about once and fall back to defaults without breaking the load.</p>
     *
     * @param elementId stable element identifier
     * @param defaultX  default X
     * @param defaultY  default Y
     * @return stored or default position
     */
    HudPosition hudPosition(String elementId, int defaultX, int defaultY) {
        Objects.requireNonNull(elementId, "elementId");
        JsonObject positions = ensureObject(ConfigKeys.HUD_POSITIONS);
        JsonElement raw = positions.get(elementId);
        if (raw == null) {
            return new HudPosition(defaultX, defaultY);
        }
        if (!raw.isJsonObject()) {
            warnInvalidPosition(elementId, "entry is not an object");
            return new HudPosition(defaultX, defaultY);
        }
        JsonObject entry = raw.getAsJsonObject();
        Integer x = readCoordinate(entry.get("x"));
        Integer y = readCoordinate(entry.get("y"));
        if (x == null || y == null) {
            warnInvalidPosition(elementId, "x/y must be integers");
            return new HudPosition(defaultX, defaultY);
        }
        return new HudPosition(x, y);
    }

    /**
     * Stores a HUD position.
     *
     * @param elementId stable element identifier
     * @param x         horizontal coordinate
     * @param y         vertical coordinate
     * @return {@code true} when the document changed
     */
    boolean setHudPosition(String elementId, int x, int y) {
        Objects.requireNonNull(elementId, "elementId");
        JsonObject positions = ensureObject(ConfigKeys.HUD_POSITIONS);
        JsonElement raw = positions.get(elementId);
        JsonObject entry;
        if (raw != null && raw.isJsonObject()) {
            entry = raw.getAsJsonObject();
        } else {
            entry = new JsonObject();
            positions.add(elementId, entry);
        }
        if (entry.has("x") && entry.has("y")) {
            Integer currentX = readCoordinate(entry.get("x"));
            Integer currentY = readCoordinate(entry.get("y"));
            if (currentX != null && currentY != null && currentX == x && currentY == y) {
                return false;
            }
        }
        entry.addProperty("x", x);
        entry.addProperty("y", y);
        dirty = true;
        return true;
    }

    private Integer readCoordinate(JsonElement element) {
        if (element == null || !element.isJsonPrimitive() || !element.getAsJsonPrimitive().isNumber()) {
            return null;
        }
        return element.getAsInt();
    }

    private void warnInvalidPosition(String elementId, String reason) {
        if (invalidHudPositions.add(elementId)) {
            LOGGER.warn("Invalid HUD position for '{}': {}; using defaults", elementId, reason);
        }
    }

    boolean isDirty() {
        return dirty;
    }

    boolean isReadOnly() {
        return readOnly;
    }

    private void applySettings() {
        JsonObject featuresObject = ensureObject(ConfigKeys.FEATURES);
        for (ConfigIndex.FeatureSettings feature : index.features()) {
            if (feature.settings().isEmpty()) {
                continue;
            }
            JsonObject featureObject = ensureFeatureObject(featuresObject, feature.id());
            Set<String> knownSettings = new HashSet<>();
            knownSettings.add(ConfigKeys.ENABLED);
            knownSettings.add(ConfigKeys.BIND);
            for (Setting<?> setting : feature.settings()) {
                knownSettings.add(setting.id());
                String legacyId = LEGACY_SETTING_IDS
                    .getOrDefault(feature.id(), Map.of())
                    .get(setting.id());
                JsonElement raw = featureObject.get(setting.id());
                boolean migrated = false;
                if (raw == null && legacyId != null) {
                    raw = featureObject.get(legacyId);
                    migrated = raw != null;
                }
                if (raw == null) {
                    setting.reset();
                    featureObject.add(setting.id(), ConfigJson.toJson(setting));
                    dirty = true;
                } else if (!ConfigJson.applyValue(setting, raw)) {
                    LOGGER.warn(
                        "Invalid value for setting '{}' in feature '{}'; using default {}",
                        setting.id(),
                        feature.id(),
                        setting.defaultValue()
                    );
                    setting.reset();
                    featureObject.add(setting.id(), ConfigJson.toJson(setting));
                    dirty = true;
                } else if (migrated) {
                    featureObject.add(setting.id(), ConfigJson.toJson(setting));
                    dirty = true;
                }
                if (legacyId != null && featureObject.has(legacyId)) {
                    featureObject.remove(legacyId);
                    dirty = true;
                    LOGGER.info(
                        "Migrated legacy setting '{}' in feature '{}' to '{}'",
                        legacyId,
                        feature.id(),
                        setting.id()
                    );
                }
            }
            for (String key : featureObject.keySet()) {
                if (!knownSettings.contains(key)) {
                    LOGGER.warn("Unknown setting '{}' in feature '{}' preserved", key, feature.id());
                }
            }
        }
    }

    private void applyDefaults() {
        for (ConfigIndex.FeatureSettings feature : index.features()) {
            for (Setting<?> setting : feature.settings()) {
                setting.reset();
            }
        }
    }

    private int readSchemaVersion() {
        JsonElement element = root.get(ConfigKeys.SCHEMA_VERSION);
        if (element == null || !element.isJsonPrimitive() || !element.getAsJsonPrimitive().isNumber()) {
            LOGGER.warn("Config has no numeric schemaVersion; assuming {}", ConfigService.SCHEMA_VERSION);
            root.addProperty(ConfigKeys.SCHEMA_VERSION, ConfigService.SCHEMA_VERSION);
            dirty = true;
            return ConfigService.SCHEMA_VERSION;
        }
        int schemaVersion = element.getAsInt();
        if (schemaVersion <= 0) {
            LOGGER.warn("Config has invalid schemaVersion {}; assuming {}", schemaVersion, ConfigService.SCHEMA_VERSION);
            root.addProperty(ConfigKeys.SCHEMA_VERSION, ConfigService.SCHEMA_VERSION);
            dirty = true;
            return ConfigService.SCHEMA_VERSION;
        }
        return schemaVersion;
    }

    private JsonObject ensureObject(String key) {
        JsonElement element = root.get(key);
        if (element != null && element.isJsonObject()) {
            return element.getAsJsonObject();
        }
        if (element != null) {
            LOGGER.warn("Config key '{}' is not an object; replacing it", key);
        }
        JsonObject object = new JsonObject();
        root.add(key, object);
        dirty = true;
        return object;
    }

    private JsonObject ensureFeatureObject(JsonObject featuresObject, String featureId) {
        JsonElement element = featuresObject.get(featureId);
        if (element != null && element.isJsonObject()) {
            return element.getAsJsonObject();
        }
        if (element != null) {
            LOGGER.warn("Config for feature '{}' is not an object; replacing it", featureId);
        }
        JsonObject object = new JsonObject();
        featuresObject.add(featureId, object);
        dirty = true;
        return object;
    }
}
