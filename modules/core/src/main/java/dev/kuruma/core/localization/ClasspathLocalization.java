package dev.kuruma.core.localization;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import dev.kuruma.api.localization.LocalizationService;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Translations read from the JSON files of one language on the class path.
 *
 * <p>Every module ships its own file, {@code <directory>/<mod id>/<language>.json}, with the keys of
 * the things it owns, so no two jars carry the same resource; the files of every module are merged.
 * A key two modules both define is a collision: the earlier module wins and it is logged, naming
 * both files. A module without a file for a language simply contributes nothing.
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
    private static final int REPORT_LIMIT = 512;

    private final String directory;
    private final ClassLoader loader;
    private final List<String> modules;
    private final CopyOnWriteArrayList<Runnable> listeners = new CopyOnWriteArrayList<>();
    private final java.util.Set<String> reported = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private volatile Map<String, String> translations;
    private volatile String language;

    /**
     * @param directory    class-path directory of the language files, for example
     *                     {@code /assets/kuruma/lang}
     * @param defaultLanguage language loaded at construction, for example {@code en_us}
     * @param modules mod ids whose files are read, in priority order
     */
    public ClasspathLocalization(String directory, String defaultLanguage, List<String> modules) {
        this(directory, defaultLanguage, modules, ClasspathLocalization.class.getClassLoader());
    }

    /** As above, reading from {@code loader}. */
    public ClasspathLocalization(String directory, String defaultLanguage, List<String> modules, ClassLoader loader) {
        this.loader = Objects.requireNonNull(loader, "loader");
        this.modules = List.copyOf(modules);
        this.directory = Objects.requireNonNull(directory, "directory");
        this.language = Objects.requireNonNull(defaultLanguage, "defaultLanguage");
        Map<String, String> loaded = load(defaultLanguage);
        this.translations = loaded != null ? loaded : Map.of();
    }

    @Override
    public String get(String key) {
        String text = translations.get(key);
        if (text != null) {
            return text;
        }
        reportMissing(key);
        return key;
    }

    /**
     * A key without text is shown raw; the first request for each is logged once (up to
     * {@value #REPORT_LIMIT} keys), so a play-through shows them in the log. Text that is no key,
     * with a space or without a dot, is not reported.
     */
    private void reportMissing(String key) {
        if (key == null || key.indexOf(' ') >= 0 || key.indexOf('.') < 0 || reported.size() >= REPORT_LIMIT) {
            return;
        }
        if (reported.add(key)) {
            LOGGER.warn("Missing translation '{}' for '{}'", key, language);
        }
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
        Map<String, String> loaded = load(language);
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

    /** @return the merged translations, or {@code null} when no module has a usable file */
    private Map<String, String> load(String language) {
        String base = directory.startsWith("/") ? directory.substring(1) : directory;
        if (!base.endsWith("/")) {
            base += "/";
        }
        Map<String, String> merged = new HashMap<>();
        Map<String, URL> origin = new HashMap<>();
        boolean any = false;
        for (String module : modules) {
            URL file = loader.getResource(base + module + "/" + language + ".json");
            if (file == null) {
                continue;
            }
            Map<String, String> part = read(file);
            if (part == null) {
                continue;
            }
            any = true;
            for (Map.Entry<String, String> entry : part.entrySet()) {
                URL first = origin.putIfAbsent(entry.getKey(), file);
                if (first == null) {
                    merged.put(entry.getKey(), entry.getValue());
                } else {
                    LOGGER.warn("Translation '{}' is defined by both {} and {}; the first is used",
                        entry.getKey(), first, file);
                }
            }
        }
        if (!any) {
            LOGGER.error("No module has a translation file for '{}'", language);
            return null;
        }
        return Map.copyOf(merged);
    }

    private static Map<String, String> read(URL file) {
        try (InputStream stream = file.openStream()) {
            JsonElement root = JsonParser.parseReader(new InputStreamReader(stream, StandardCharsets.UTF_8));
            if (!root.isJsonObject()) {
                LOGGER.error("Translation file {} is not a JSON object", file);
                return null;
            }
            JsonObject object = root.getAsJsonObject();
            Map<String, String> loaded = new HashMap<>(object.size());
            for (Map.Entry<String, JsonElement> entry : object.entrySet()) {
                JsonElement value = entry.getValue();
                if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isString()) {
                    loaded.put(entry.getKey(), value.getAsString());
                } else {
                    LOGGER.warn("Translation '{}' in {} is not a string and was skipped", entry.getKey(), file);
                }
            }
            return loaded;
        } catch (IOException | JsonParseException e) {
            LOGGER.error("Could not read translations from {}", file, e);
            return null;
        }
    }
}
