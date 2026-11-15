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
import java.util.concurrent.CopyOnWriteArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Translations read from one JSON file per language on the class path.
 *
 * <p>The files are loaded from the class path rather than from the resource manager: the same reason
 * as for shaders (see {@code Fix/003}) - in a development client the {@code kuruma:} assets are not
 * part of a resource pack, so the class loader is the only reliable source.
 *
 * <p>Switching a language replaces the whole map at once, so a frame never sees a half-loaded file.
 * A language whose file is missing or malformed is rejected and the previous one stays active: the
 * interface keeps working and the failure is logged.
 */
public final class ClasspathLocalization implements LocalizationService {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/lang");

    private final String directory;
    private final CopyOnWriteArrayList<Runnable> listeners = new CopyOnWriteArrayList<>();
    private volatile Map<String, String> translations;
    private volatile String language;

    /**
     * @param directory    class-path directory of the language files, for example
     *                     {@code /assets/kuruma/lang}
     * @param defaultLanguage language loaded at construction, for example {@code en_us}
     */
    public ClasspathLocalization(String directory, String defaultLanguage) {
        this.directory = Objects.requireNonNull(directory, "directory");
        this.language = Objects.requireNonNull(defaultLanguage, "defaultLanguage");
        Map<String, String> loaded = load(resource(defaultLanguage));
        this.translations = loaded != null ? loaded : Map.of();
    }

    @Override
    public String get(String key) {
        return translations.getOrDefault(key, key);
    }

    @Override
    public boolean has(String key) {
        return translations.containsKey(key);
    }

    @Override
    public String language() {
        return language;
    }

    @Override
    public boolean setLanguage(String language) {
        Objects.requireNonNull(language, "language");
        if (language.equals(this.language)) {
            return true;
        }
        Map<String, String> loaded = load(resource(language));
        if (loaded == null) {
            LOGGER.error("Language '{}' is not available; keeping '{}'", language, this.language);
            return false;
        }
        this.translations = loaded;
        this.language = language;
        for (Runnable listener : listeners) {
            try {
                listener.run();
            } catch (RuntimeException e) {
                LOGGER.error("A localization listener failed", e);
            }
        }
        return true;
    }

    @Override
    public void addListener(Runnable listener) {
        listeners.add(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public void removeListener(Runnable listener) {
        listeners.remove(Objects.requireNonNull(listener, "listener"));
    }

    private String resource(String language) {
        return directory + (directory.endsWith("/") ? "" : "/") + language + ".json";
    }

    /** @return the translations, or {@code null} when the file is missing or unusable */
    private static Map<String, String> load(String resource) {
        try (InputStream stream = ClasspathLocalization.class.getResourceAsStream(resource)) {
            if (stream == null) {
                LOGGER.error("Translation file {} is missing", resource);
                return null;
            }
            JsonElement root = JsonParser.parseReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
            if (!root.isJsonObject()) {
                LOGGER.error("Translation file {} is not a JSON object", resource);
                return null;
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
            return null;
        }
    }
}
