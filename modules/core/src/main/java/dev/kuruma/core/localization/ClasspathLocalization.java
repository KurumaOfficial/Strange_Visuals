package dev.kuruma.core.localization;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import dev.kuruma.api.localization.LocalizationService;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Translations read from one JSON file in the mod jar, once.
 *
 * <p>The file is loaded from the class path rather than from the resource manager: the same reason
 * as for shaders (see {@code Fix/003}) - in a development client the {@code kuruma:} assets are not
 * part of a resource pack, so the class loader is the only reliable source.
 */
public final class ClasspathLocalization implements LocalizationService {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/lang");

    private final Map<String, String> translations;

    /** @param resource absolute class-path resource, for example {@code /assets/kuruma/lang/en_us.json} */
    public ClasspathLocalization(String resource) {
        this.translations = load(Objects.requireNonNull(resource, "resource"));
    }

    @Override
    public String get(String key) {
        return translations.getOrDefault(key, key);
    }

    @Override
    public boolean has(String key) {
        return translations.containsKey(key);
    }

    private static Map<String, String> load(String resource) {
        try (InputStream stream = ClasspathLocalization.class.getResourceAsStream(resource)) {
            if (stream == null) {
                LOGGER.error("Translation file {} is missing; keys will be shown as is", resource);
                return Map.of();
            }
            JsonElement root = JsonParser.parseReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
            if (!root.isJsonObject()) {
                LOGGER.error("Translation file {} is not a JSON object", resource);
                return Map.of();
            }
            JsonObject object = root.getAsJsonObject();
            Map<String, String> loaded = new HashMap<>(object.size());
            for (Map.Entry<String, JsonElement> entry : object.entrySet()) {
                JsonElement value = entry.getValue();
                if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isString()) {
                    loaded.put(entry.getKey(), value.getAsString());
                } else {
                    LOGGER.warn("Translation '{}' is not a string and was skipped", entry.getKey());
                }
            }
            return Map.copyOf(loaded);
        } catch (IOException | JsonParseException e) {
            LOGGER.error("Could not read translations from {}", resource, e);
            return Map.of();
        }
    }
}
