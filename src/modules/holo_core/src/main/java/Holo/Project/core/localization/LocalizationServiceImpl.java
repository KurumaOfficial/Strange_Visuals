/**
 * Реализация сервиса локализации через INI-файлы из ресурсов мода.
 *
 * <p>Читает {@code assets/holo_core/lang/<locale>.ini} напрямую с classpath,
 * не завися от Minecraft I18n (который требует .json-формат).
 * Английский всегда загружается как базовый слой; целевая локаль перекрывает его.</p>
 *
 * <p>Формат INI: строки {@code key=value}, комментарии начинаются с {@code #}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.localization;

import Holo.Project.api.system.localization.LocalizationService;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.MinecraftClient;
import org.jetbrains.annotations.NotNull;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class LocalizationServiceImpl implements LocalizationService {

    private static final String LANG_BASE  = "assets/holo_core/lang/";
    private static final String DEFAULT_LOCALE = "en_us";

    /** Загруженные переводы. Перестраивается при смене языка. */
    private final Map<String, String> translations = new ConcurrentHashMap<>();

    /** Ключи, для которых уже было залогировано предупреждение — не спамим. */
    private final Set<String> missingLogged = ConcurrentHashMap.newKeySet();

    public LocalizationServiceImpl() {
        reload(detectLocale());
    }

    // ───────────────────────────────────────────────────────────────
    // Public API
    // ───────────────────────────────────────────────────────────────

    /**
     * {@inheritDoc}
     *
     * <p>Делегирует в {@link #reload(String)} — перезагружает таблицу переводов
     * для указанной локали. Вызывается из {@code LanguageFeature} при смене
     * языка пользователем или при загрузке сохранённого конфига (S004).</p>
     */
    @Override
    public void setLanguage(@NotNull String locale) {
        reload(locale);
    }

    /**
     * Перезагружает переводы для указанной локали Minecraft (например, {@code "en_us"}, {@code "ru_ru"}).
     * Английский загружается первым как fallback; целевая локаль перекрывает его.
     *
     * @param locale код локали Minecraft (нижний регистр)
     */
    public void reload(@NotNull String locale) {
        // 1) Английский как основа (все ключи)
        Map<String, String> merged = new LinkedHashMap<>(parseIni(LANG_BASE + DEFAULT_LOCALE + ".ini"));

        // 2) Целевая локаль перекрывает английский где есть переводы
        if (!locale.equals(DEFAULT_LOCALE)) {
            Map<String, String> localeMap = parseIni(LANG_BASE + locale + ".ini");
            if (!localeMap.isEmpty()) {
                merged.putAll(localeMap);
            } else {
                HoloLogger.warn("Locale '{}' INI not found, falling back to English only", locale);
            }
        }

        translations.clear();
        translations.putAll(merged);
        missingLogged.clear();
        HoloLogger.info("Localization loaded: {} keys (locale: {})", merged.size(), locale);
    }

    // ───────────────────────────────────────────────────────────────
    // LocalizationService implementation
    // ───────────────────────────────────────────────────────────────

    @Override
    @NotNull
    public String get(@NotNull String key) {
        String value = translations.get(key);
        if (value != null) return value;
        logMissing(key);
        return key;
    }

    @Override
    @NotNull
    public String format(@NotNull String key, @NotNull Object... args) {
        String template = get(key);
        try {
            return String.format(template, args);
        } catch (Exception e) {
            HoloLogger.warn("Localization format failed for key '{}': {}", key, e.getMessage());
            return template;
        }
    }

    @Override
    public boolean has(@NotNull String key) {
        return translations.containsKey(key);
    }

    // ───────────────────────────────────────────────────────────────
    // Internal helpers
    // ───────────────────────────────────────────────────────────────

    /**
     * Парсит INI-файл с classpath и возвращает map ключ→значение.
     * Пустые строки и строки с # игнорируются.
     */
    private Map<String, String> parseIni(@NotNull String path) {
        Map<String, String> map = new LinkedHashMap<>();
        try (InputStream is = LocalizationServiceImpl.class
                .getClassLoader().getResourceAsStream(path)) {
            if (is == null) {
                HoloLogger.warn("Localization resource not found on classpath: {}", path);
                return map;
            }
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(is, StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    line = line.strip();
                    if (line.isEmpty() || line.charAt(0) == '#') continue;
                    int eq = line.indexOf('=');
                    if (eq <= 0) continue;
                    String key   = line.substring(0, eq).strip();
                    String value = line.substring(eq + 1); // значение — не стрипаем (возможны пробелы)
                    if (!key.isEmpty()) map.put(key, value);
                }
            }
        } catch (IOException e) {
            HoloLogger.warn("Failed to read localization file '{}': {}", path, e.getMessage());
        }
        return map;
    }

    /**
     * Определяет текущую локаль из настроек Minecraft.
     * При ошибке или недоступности клиента возвращает {@code "en_us"}.
     */
    private static String detectLocale() {
        try {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc != null && mc.options != null) {
                String locale = mc.options.language;
                if (locale != null && !locale.isBlank()) {
                    return locale.toLowerCase();
                }
            }
        } catch (Exception e) {
            HoloLogger.debug("Could not detect MC locale (defaulting to en_us): {}", e.getMessage());
        }
        return DEFAULT_LOCALE;
    }

    private void logMissing(@NotNull String key) {
        if (missingLogged.add(key)) {
            HoloLogger.warn("Missing localization key: {}", key);
        }
    }
}
