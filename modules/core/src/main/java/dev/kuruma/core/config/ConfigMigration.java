package dev.kuruma.core.config;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

/** Upgrades config documents written by older schema versions. */
final class ConfigMigration {

    private ConfigMigration() {
    }

    /** Brings {@code root} from {@code fromVersion} to {@link ConfigService#SCHEMA_VERSION} in place. */
    static void upgrade(JsonObject root, int fromVersion) {
        if (fromVersion < 2) {
            nestSettings(root);
        }
        root.addProperty(ConfigService.KEY_SCHEMA_VERSION, ConfigService.SCHEMA_VERSION);
    }

    /**
     * Version 1 kept setting values next to {@code enabled} and {@code bind} in the feature section.
     * Version 2 moves them under {@code settings}, so a setting id can never collide with a state key.
     */
    private static void nestSettings(JsonObject root) {
        if (!(root.get(ConfigService.KEY_FEATURES) instanceof JsonObject sections)) {
            return;
        }
        for (String featureId : List.copyOf(sections.keySet())) {
            if (!(sections.get(featureId) instanceof JsonObject section)) {
                continue;
            }
            List<String> settingIds = new ArrayList<>();
            for (String key : section.keySet()) {
                if (!key.equals(ConfigService.KEY_ENABLED) && !key.equals(ConfigService.KEY_BIND)) {
                    settingIds.add(key);
                }
            }
            JsonObject settings = new JsonObject();
            for (String settingId : settingIds) {
                JsonElement value = section.remove(settingId);
                settings.add(settingId, value);
            }
            section.add(ConfigService.KEY_SETTINGS, settings);
        }
    }
}
