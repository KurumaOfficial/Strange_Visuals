package dev.kuruma.core.localization;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import dev.kuruma.api.localization.KurumaLocale;
import dev.kuruma.api.localization.LocalizationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * JSON-backed localization service.
 *
 * <p>Language files live under {@code /assets/kuruma/lang/<code>.json}. Missing keys fall back to
 * {@link KurumaLocale#EN_US}, then to the key itself.</p>
 */
public final class JsonLocalizationService implements LocalizationService {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/localization");
    private static final String RESOURCE_ROOT = "/assets/kuruma/lang/";

    private final Map<KurumaLocale, Map<String, String>> languages;
    private final Set<String> missingKeys = new HashSet<>();
    private volatile KurumaLocale locale = KurumaLocale.EN_US;

    /**
     * Loads the bundled language files.
     */
    public JsonLocalizationService() {
        this(loadAll());
    }

    JsonLocalizationService(Map<KurumaLocale, Map<String, String>> languages) {
        this.languages = copy(languages);
    }

    @Override
    public KurumaLocale locale() {
        return locale;
    }

    @Override
    public void setLocale(KurumaLocale locale) {
        KurumaLocale next = Objects.requireNonNull(locale, "locale");
        KurumaLocale previous = this.locale;
        this.locale = next;
        if (previous != next) {
            LOGGER.info("Kuruma language changed to {}", next.code());
        }
    }

    @Override
    public String get(String key, Object... args) {
        return get(locale, key, args);
    }

    @Override
    public String get(KurumaLocale locale, String key, Object... args) {
        Objects.requireNonNull(locale, "locale");
        Objects.requireNonNull(key, "key");

        String template = languages.getOrDefault(locale, Map.of()).get(key);
        if (template == null) {
            template = languages.getOrDefault(KurumaLocale.EN_US, Map.of()).get(key);
        }
        if (template == null) {
            if (missingKeys.add(key)) {
                LOGGER.warn("Missing translation key: {}", key);
            }
            return key;
        }
        return format(template, key, args);
    }

    @Override
    public boolean hasTranslation(String key) {
        return languages.getOrDefault(locale, Map.of()).containsKey(key);
    }

    private static String format(String template, String key, Object... args) {
        if (args == null || args.length == 0) {
            return template;
        }
        try {
            return String.format(Locale.ROOT, template, args);
        } catch (IllegalArgumentException exception) {
            LOGGER.warn("Invalid format for translation key '{}': {}", key, exception.getMessage());
            return template;
        }
    }

    private static Map<KurumaLocale, Map<String, String>> loadAll() {
        Map<KurumaLocale, Map<String, String>> loaded = new EnumMap<>(KurumaLocale.class);
        for (KurumaLocale locale : KurumaLocale.values()) {
            loaded.put(locale, load(locale));
        }
        return loaded;
    }

    private static Map<String, String> load(KurumaLocale locale) {
        String path = RESOURCE_ROOT + locale.code() + ".json";
        try (InputStream stream = JsonLocalizationService.class.getResourceAsStream(path)) {
            if (stream == null) {
                LOGGER.error("Language resource not found: {}", path);
                return Map.of();
            }

            String text = new String(stream.readAllBytes(), StandardCharsets.UTF_8);
            JsonElement root = JsonParser.parseString(text);
            if (!root.isJsonObject()) {
                LOGGER.error("Language resource {} is not a JSON object", path);
                return Map.of();
            }

            Map<String, String> translations = new HashMap<>();
            for (Map.Entry<String, JsonElement> entry : root.getAsJsonObject().entrySet()) {
                JsonElement value = entry.getValue();
                if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString()) {
                    LOGGER.warn("Skipping non-string translation '{}' in {}", entry.getKey(), path);
                    continue;
                }
                translations.put(entry.getKey(), value.getAsString());
            }
            LOGGER.info("Loaded {} translations from {}", translations.size(), path);
            return Map.copyOf(translations);
        } catch (IOException | RuntimeException exception) {
            LOGGER.error("Failed to load language resource {}", path, exception);
            return Map.of();
        }
    }

    private static Map<KurumaLocale, Map<String, String>> copy(Map<KurumaLocale, Map<String, String>> source) {
        Objects.requireNonNull(source, "languages");
        Map<KurumaLocale, Map<String, String>> copy = new EnumMap<>(KurumaLocale.class);
        for (KurumaLocale locale : KurumaLocale.values()) {
            Map<String, String> translations = source.get(locale);
            copy.put(locale, translations == null ? Map.of() : Map.copyOf(translations));
        }
        return copy;
    }
}
