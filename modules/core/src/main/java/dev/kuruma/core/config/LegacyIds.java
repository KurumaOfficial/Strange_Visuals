package dev.kuruma.core.config;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Machine ids written by builds before the styles were numbered (ADR-0085), with their current ids:
 * style ids, the built-in client name, and, per feature, setting ids and the stored names of enum
 * values. The table is the resource {@code legacy-ids.json} next to this class - the only place in
 * the code that still spells the old ids. Old ids never equal a current id of the same place, so
 * renaming is idempotent: a document that is already current comes out unchanged.
 */
final class LegacyIds {

    private static final String RESOURCE = "legacy-ids.json";
    private static final LegacyIds INSTANCE = load();

    private final Map<String, Map<String, String>> styles;
    private final Map<String, String> clientNames;
    private final Map<String, Map<String, String>> settingKeys;
    private final Map<String, Map<String, Map<String, String>>> settingValues;

    private LegacyIds(Map<String, Map<String, String>> styles, Map<String, String> clientNames,
                      Map<String, Map<String, String>> settingKeys,
                      Map<String, Map<String, Map<String, String>>> settingValues) {
        this.styles = styles;
        this.clientNames = clientNames;
        this.settingKeys = settingKeys;
        this.settingValues = settingValues;
    }

    static LegacyIds get() {
        return INSTANCE;
    }

    /** The current id of a style stored for {@code surface} ({@code gui} or {@code hud}). */
    String style(String surface, String id) {
        return styles.getOrDefault(surface, Map.of()).getOrDefault(id, id);
    }

    /** The current id of a stored client-name choice. */
    String clientName(String id) {
        return clientNames.getOrDefault(id, id);
    }

    /**
     * Renames the old ids of a whole config or profile document in place: the {@code styles} block,
     * the selected client name and every feature's settings.
     */
    void upgrade(JsonObject root) {
        if (root.get(ConfigService.KEY_STYLES) instanceof JsonObject stored) {
            for (String surface : List.copyOf(stored.keySet())) {
                if (stored.get(surface) instanceof JsonPrimitive id && id.isString()) {
                    stored.addProperty(surface, style(surface, id.getAsString()));
                }
            }
        }
        if (root.get(ClientBrandingConfig.SECTION_KEY) instanceof JsonObject branding
            && branding.get(ClientBrandingConfig.SELECTED_KEY) instanceof JsonPrimitive id && id.isString()) {
            branding.addProperty(ClientBrandingConfig.SELECTED_KEY, clientName(id.getAsString()));
        }
        if (root.get(ConfigService.KEY_FEATURES) instanceof JsonObject features) {
            for (String featureId : features.keySet()) {
                if (features.get(featureId) instanceof JsonObject section
                    && section.get(ConfigService.KEY_SETTINGS) instanceof JsonObject settings) {
                    renameSettings(featureId, settings);
                }
            }
        }
    }

    /**
     * Renames the old setting ids and enum value names of one feature's {@code settings} block in
     * place. A current id already present wins over the old one, which is then dropped.
     */
    void renameSettings(String featureId, JsonObject settings) {
        Map<String, String> keys = settingKeys.getOrDefault(featureId, Map.of());
        for (Map.Entry<String, String> key : keys.entrySet()) {
            JsonElement value = settings.remove(key.getKey());
            if (value != null && !settings.has(key.getValue())) {
                settings.add(key.getValue(), value);
            }
        }
        Map<String, Map<String, String>> values = settingValues.getOrDefault(featureId, Map.of());
        for (Map.Entry<String, Map<String, String>> setting : values.entrySet()) {
            JsonElement stored = settings.get(setting.getKey());
            if (stored instanceof JsonPrimitive name && name.isString()) {
                settings.addProperty(setting.getKey(), setting.getValue().getOrDefault(name.getAsString(), name.getAsString()));
            } else if (stored instanceof JsonArray names) {
                for (int i = 0; i < names.size(); i++) {
                    if (names.get(i) instanceof JsonPrimitive name && name.isString()) {
                        names.set(i, new JsonPrimitive(setting.getValue().getOrDefault(name.getAsString(), name.getAsString())));
                    }
                }
            }
        }
    }

    private static LegacyIds load() {
        try (InputStream in = LegacyIds.class.getResourceAsStream(RESOURCE)) {
            if (in == null) {
                throw new IllegalStateException("Missing resource " + RESOURCE + " next to " + LegacyIds.class.getName());
            }
            try (Reader reader = new InputStreamReader(in, StandardCharsets.UTF_8)) {
                JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();
                Map<String, Map<String, String>> styles = new HashMap<>();
                for (Map.Entry<String, JsonElement> surface : root.getAsJsonObject("styles").entrySet()) {
                    styles.put(surface.getKey(), strings(surface.getValue().getAsJsonObject()));
                }
                Map<String, Map<String, String>> keys = new HashMap<>();
                for (Map.Entry<String, JsonElement> feature : root.getAsJsonObject("settingKeys").entrySet()) {
                    keys.put(feature.getKey(), strings(feature.getValue().getAsJsonObject()));
                }
                Map<String, Map<String, Map<String, String>>> values = new HashMap<>();
                for (Map.Entry<String, JsonElement> feature : root.getAsJsonObject("settingValues").entrySet()) {
                    Map<String, Map<String, String>> settings = new HashMap<>();
                    for (Map.Entry<String, JsonElement> setting : feature.getValue().getAsJsonObject().entrySet()) {
                        settings.put(setting.getKey(), strings(setting.getValue().getAsJsonObject()));
                    }
                    values.put(feature.getKey(), Map.copyOf(settings));
                }
                return new LegacyIds(Map.copyOf(styles), strings(root.getAsJsonObject("clientNames")),
                    Map.copyOf(keys), Map.copyOf(values));
            }
        } catch (IOException | RuntimeException e) {
            throw new IllegalStateException("Could not read " + RESOURCE, e);
        }
    }

    private static Map<String, String> strings(JsonObject object) {
        Map<String, String> map = new HashMap<>();
        for (Map.Entry<String, JsonElement> entry : object.entrySet()) {
            map.put(entry.getKey(), entry.getValue().getAsString());
        }
        return Map.copyOf(map);
    }
}
