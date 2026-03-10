/**
 * Персистентность состояния фич в JSON-файлах.
 *
 * <p>Сохраняет полное состояние всех фич (enabled + все настройки) в файлы:<br>
 * {@code .minecraft/config/holo/configs/<name>.json}</p>
 *
 * <h2>Формат JSON:</h2>
 * <pre>{@code
 * {
 *   "version": 1,
 *   "savedAt": 1741612800000,
 *   "features": {
 *     "no_fire": {
 *       "enabled": false,
 *       "hideFire": false,
 *       "yOffset": -0.2,
 *       "fireAlpha": 0.5
 *     },
 *     "armor": {
 *       "enabled": true
 *     }
 *   }
 * }
 * }</pre>
 *
 * <p><b>Flat-структура:</b> каждая фича — один объект, поле "enabled" + все настройки
 * на одном уровне (GROUP-дети раскрываются плоско).</p>
 *
 * <p><b>Lifecycle при load:</b></p>
 * <ol>
 *   <li>Применяем настройки (кроме "enabled") напрямую через {@code setting.setValue()}</li>
 *   <li>Применяем "enabled" через {@code FeatureManagerService.enable()} / {@code .disable()}
 *       — чтобы сохранялись lifecycle-контракты {@code onEnable} / {@code onDisable}</li>
 * </ol>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.config;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureManagerService;
import Holo.Project.api.feature.setting.Setting;
import Holo.Project.api.util.HoloLogger;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import net.fabricmc.loader.api.FabricLoader;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

final class FeatureStatePersistence {

    /** Текущая версия формата — для будущих миграций. */
    private static final int CONFIG_VERSION = 1;

    private static final Gson GSON = new GsonBuilder()
        .setPrettyPrinting()
        .create();

    private final Path configsDir;

    FeatureStatePersistence() {
        this.configsDir = FabricLoader.getInstance()
            .getConfigDir()
            .resolve("holo")
            .resolve("configs");
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // SAVE
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Сохраняет состояние всех фич в файл {@code <name>.json}.
     *
     * @param name     имя конфига (без расширения .json)
     * @param features коллекция фич для сохранения
     * @throws IOException если не удалось записать файл
     */
    void save(@NotNull String name, @NotNull Collection<Feature> features) throws IOException {
        JsonObject root = buildRootJson(features);

        Path path = getConfigPath(name);
        Files.createDirectories(path.getParent());

        try (Writer writer = new OutputStreamWriter(
                Files.newOutputStream(path), StandardCharsets.UTF_8)) {
            GSON.toJson(root, writer);
        }

        HoloLogger.debug("Config '{}' saved ({} features) → {}", name, features.size(), path);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // LOAD
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Загружает состояние из файла и применяет к фичам через {@link FeatureManagerService}.
     *
     * <p>Фичи, отсутствующие в файле, сохраняют дефолтное состояние.</p>
     * <p>Фичи из файла, не найденные в FeatureManager, логируются и пропускаются.</p>
     *
     * @param name           имя конфига (без расширения .json)
     * @param featureManager менеджер фич для применения состояния
     * @return {@code true} если загрузка прошла успешно
     */
    boolean load(@NotNull String name, @NotNull FeatureManagerService featureManager) {
        Path path = getConfigPath(name);

        if (!Files.exists(path)) {
            HoloLogger.debug("Config '{}' not found at {}, using built-in defaults", name, path);
            return false;
        }

        try (Reader reader = new InputStreamReader(
                Files.newInputStream(path), StandardCharsets.UTF_8)) {

            JsonElement parsed = JsonParser.parseReader(reader);
            if (!parsed.isJsonObject()) {
                HoloLogger.warn("Config '{}': root is not a JSON object — skipping", name);
                return false;
            }

            JsonObject root = parsed.getAsJsonObject();

            // Версия — для будущей миграции (сейчас логируем предупреждение)
            int version = getIntOrDefault(root, "version", 1);
            if (version > CONFIG_VERSION) {
                HoloLogger.warn(
                    "Config '{}': format version {} is newer than supported {} — will try to load anyway",
                    name, version, CONFIG_VERSION);
            }

            JsonObject featuresJson = root.getAsJsonObject("features");
            if (featuresJson == null) {
                HoloLogger.warn("Config '{}': missing 'features' section", name);
                return false;
            }

            int applied = 0;
            int skipped = 0;

            for (Map.Entry<String, JsonElement> entry : featuresJson.entrySet()) {
                String featureId = entry.getKey();
                JsonElement featureEl = entry.getValue();

                Optional<Feature> featureOpt = featureManager.getFeature(featureId);
                if (featureOpt.isEmpty()) {
                    HoloLogger.debug("Config '{}': feature '{}' not registered — skipping", name, featureId);
                    skipped++;
                    continue;
                }

                if (!featureEl.isJsonObject()) {
                    HoloLogger.warn("Config '{}': feature '{}' has invalid format — skipping",
                        name, featureId);
                    skipped++;
                    continue;
                }

                applyFeatureState(name, featureId, featureOpt.get(),
                    featureEl.getAsJsonObject(), featureManager);
                applied++;
            }

            HoloLogger.info("Config '{}' loaded: {}/{} features applied ({} unknown skipped)",
                name, applied, featureManager.getFeatureCount(), skipped);
            return true;

        } catch (Exception e) {
            HoloLogger.error("Failed to load config '{}': {}", name, e.getMessage());
            return false;
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // DELETE / RENAME / EXISTS / LIST
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Удаляет файл конфига.
     *
     * @param name имя конфига
     * @return {@code true} если файл существовал и удалён
     */
    boolean delete(@NotNull String name) {
        try {
            boolean deleted = Files.deleteIfExists(getConfigPath(name));
            if (deleted) {
                HoloLogger.debug("Config '{}' deleted", name);
            }
            return deleted;
        } catch (IOException e) {
            HoloLogger.error("Failed to delete config '{}': {}", name, e.getMessage());
            return false;
        }
    }

    /**
     * Переименовывает файл конфига.
     *
     * @param oldName текущее имя
     * @param newName новое имя
     * @return {@code true} если переименован успешно
     */
    boolean rename(@NotNull String oldName, @NotNull String newName) {
        Path oldPath = getConfigPath(oldName);
        Path newPath = getConfigPath(newName);

        try {
            Files.createDirectories(newPath.getParent());
            Files.move(oldPath, newPath, StandardCopyOption.REPLACE_EXISTING);
            HoloLogger.debug("Config '{}' renamed to '{}'", oldName, newName);
            return true;
        } catch (IOException e) {
            HoloLogger.error("Failed to rename config '{}' → '{}': {}", oldName, newName, e.getMessage());
            return false;
        }
    }

    /**
     * Проверяет, существует ли файл конфига.
     *
     * @param name имя конфига
     * @return {@code true} если файл существует
     */
    boolean exists(@NotNull String name) {
        return Files.exists(getConfigPath(name));
    }

    /**
     * Возвращает список всех конфигов (отсортированных по дате изменения, новые первые).
     *
     * @return список записей конфигов
     */
    @NotNull
    List<ConfigEntry> listAll() {
        List<ConfigEntry> result = new ArrayList<>();

        if (!Files.exists(configsDir)) {
            return result;
        }

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(configsDir, "*.json")) {
            for (Path file : stream) {
                String filename = file.getFileName().toString();
                // убираем .json
                String configName = filename.substring(0, filename.length() - 5);
                long lastModified = Files.getLastModifiedTime(file).toMillis();
                result.add(new ConfigEntry(configName, lastModified));
            }
        } catch (IOException e) {
            HoloLogger.error("Failed to list configs in '{}': {}", configsDir, e.getMessage());
        }

        // Сортировка: "default" первый, остальные по убыванию времени изменения
        result.sort((a, b) -> {
            if ("default".equals(a.name())) return -1;
            if ("default".equals(b.name())) return 1;
            return Long.compare(b.lastModifiedMs(), a.lastModifiedMs());
        });

        return result;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // PRIVATE — BUILD JSON
    // ═══════════════════════════════════════════════════════════════════════════════

    @NotNull
    private static JsonObject buildRootJson(@NotNull Collection<Feature> features) {
        JsonObject root = new JsonObject();
        root.addProperty("version", CONFIG_VERSION);
        root.addProperty("savedAt", System.currentTimeMillis());

        JsonObject featuresJson = new JsonObject();
        for (Feature feature : features) {
            featuresJson.add(feature.id(), serializeFeature(feature));
        }
        root.add("features", featuresJson);

        return root;
    }

    @NotNull
    private static JsonObject serializeFeature(@NotNull Feature feature) {
        JsonObject obj = new JsonObject();

        // 1. enabled всегда первым полем
        obj.addProperty("enabled", feature.settings().enabled().isEnabled());

        // 2. Все остальные настройки (flat, без поля "enabled")
        List<Setting<?>> nonEnabled = feature.settings().all().stream()
            .filter(s -> !"enabled".equals(s.id()))
            .toList();

        JsonObject settingsFlat = SettingSerializer.serialize(nonEnabled);
        for (Map.Entry<String, JsonElement> e : settingsFlat.entrySet()) {
            obj.add(e.getKey(), e.getValue());
        }

        return obj;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // PRIVATE — APPLY STATE
    // ═══════════════════════════════════════════════════════════════════════════════

    private static void applyFeatureState(
        @NotNull String configName,
        @NotNull String featureId,
        @NotNull Feature feature,
        @NotNull JsonObject featureJson,
        @NotNull FeatureManagerService featureManager
    ) {
        // Шаг 1: применяем все настройки кроме 'enabled'
        List<Setting<?>> nonEnabled = feature.settings().all().stream()
            .filter(s -> !"enabled".equals(s.id()))
            .toList();
        SettingSerializer.deserialize(featureJson, nonEnabled);

        // Шаг 2: применяем enabled через lifecycle FeatureManager
        JsonElement enabledEl = featureJson.get("enabled");
        if (enabledEl instanceof JsonPrimitive p && p.isBoolean()) {
            boolean storedEnabled = p.getAsBoolean();
            boolean currentEnabled = feature.settings().enabled().isEnabled();

            if (storedEnabled && !currentEnabled) {
                boolean ok = featureManager.enable(featureId);
                if (!ok) {
                    HoloLogger.warn("Config '{}': failed to enable feature '{}'", configName, featureId);
                }
            } else if (!storedEnabled && currentEnabled) {
                featureManager.disable(featureId);
            }
            // storedEnabled == currentEnabled → без изменений
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // PRIVATE — UTILS
    // ═══════════════════════════════════════════════════════════════════════════════

    @NotNull
    private Path getConfigPath(@NotNull String name) {
        return configsDir.resolve(name + ".json");
    }

    private static int getIntOrDefault(@NotNull JsonObject obj, @NotNull String key, int defaultValue) {
        JsonElement el = obj.get(key);
        if (el instanceof JsonPrimitive p) {
            try {
                return p.getAsInt();
            } catch (Exception ignored) {}
        }
        return defaultValue;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // DTO
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Метаданные конфига (имя + время изменения на диске).
     *
     * @param name           имя конфига (без .json)
     * @param lastModifiedMs Unix timestamp последнего изменения файла
     */
    record ConfigEntry(@NotNull String name, long lastModifiedMs) {}
}
