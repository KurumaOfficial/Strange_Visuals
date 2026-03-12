/**
 * Persistence-backed реализация {@link Holo.Project.api.config.ClientConfigService}.
 *
 * <p>Хранит полное состояние всех фич (enabled + все настройки) в JSON-файлах:<br>
 * {@code .minecraft/config/holo/configs/<name>.json}</p>
 *
 * <h2>Жизненный цикл:</h2>
 * <ol>
 *   <li>{@link #loadDefaultOnStartup()} — из HoloCoreEntrypoint ПОСЛЕ discoverFeatures()</li>
 *   <li>{@link #autoSave()} — из GUI Theme 1 каждые 4 секунды пока меню открыто</li>
 *   <li>{@link #saveOnShutdown()} — из HoloCoreEntrypoint ПЕРЕД featureManager.disableAll()</li>
 * </ol>
 *
 * <p><b>Lazy FeatureManagerService</b>: регистрируется ПОЗЖЕ этого сервиса,
 * поэтому получается из ServiceRegistry при первом обращении.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.config;

import Holo.Project.api.config.ClientConfig;
import Holo.Project.api.config.ClientConfigService;
import Holo.Project.api.feature.FeatureManagerService;
import Holo.Project.api.hud.HudManagerService;
import Holo.Project.api.hud.HudPosition;
import Holo.Project.api.service.ServiceRegistry;
import Holo.Project.api.util.HoloLogger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

public final class ClientConfigServiceImpl implements ClientConfigService {

    private static final String DEFAULT_CONFIG = "default";

    private final ServiceRegistry services;
    private final FeatureStatePersistence persistence;

    /** Кэш конфигов (синхронизирован с диском через refreshConfigList). */
    private final List<ClientConfig> configs = new CopyOnWriteArrayList<>();

    /** Имя активного конфига (без расширения .json). */
    @Nullable
    private volatile String activeConfigName;

    /** Время последнего успешного авто-сохранения (Unix ms). */
    private final AtomicLong lastAutoSaveTime = new AtomicLong(0L);

    /**
     * Лениво инициализируемый FeatureManagerService.
     * Недоступен в момент создания этого сервиса (регистрируется позже в initManagers).
     */
    @Nullable
    private volatile FeatureManagerService featureManager;

    /**
     * Лениво инициализируемый HudManagerService — для сериализации позиций HUD-элементов.
     */
    @Nullable
    private volatile HudManagerService hudManager;

    public ClientConfigServiceImpl(@NotNull ServiceRegistry services) {
        this.services = Objects.requireNonNull(services, "services cannot be null");
        this.persistence = new FeatureStatePersistence();
        refreshConfigList();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // ClientConfigService API
    // ═══════════════════════════════════════════════════════════════════════════════

    @Override
    @NotNull
    public List<ClientConfig> getConfigs() {
        return Collections.unmodifiableList(configs);
    }

    @Override
    public void saveConfig(@NotNull String name) {
        Objects.requireNonNull(name, "name cannot be null");
        validateConfigName(name);

        FeatureManagerService fm = resolveFeatureManager();
        if (fm == null) {
            HoloLogger.warn("ClientConfigService: saveConfig('{}') — FeatureManager not ready yet", name);
            return;
        }

        try {
            HudManagerService hm = resolveHudManager();
            persistence.saveWithPositions(name, fm.getAllFeatures(),
                hm != null ? hm.getAllPositions() : null);
            activeConfigName = name;
            refreshConfigList();
            HoloLogger.info("Config '{}' saved ({} features)", name, fm.getFeatureCount());
        } catch (IOException e) {
            HoloLogger.error("ClientConfigService: failed to save config '{}': {}", name, e.getMessage());
        }
    }

    @Override
    public void loadConfig(@NotNull String name) {
        Objects.requireNonNull(name, "name cannot be null");

        FeatureManagerService fm = resolveFeatureManager();
        if (fm == null) {
            HoloLogger.warn("ClientConfigService: loadConfig('{}') — FeatureManager not ready yet", name);
            return;
        }

        boolean ok = persistence.load(name, fm);
        if (ok) {
            // Восстанавливаем позиции HUD-элементов
            HudManagerService hm = resolveHudManager();
            if (hm != null) {
                persistence.loadHudPositions(name).forEach((id, xy) ->
                    hm.setPosition(id, new HudPosition(xy[0], xy[1])));
            }
            activeConfigName = name;
            refreshConfigList();
        }
    }

    @Override
    public void deleteConfig(@NotNull String name) {
        Objects.requireNonNull(name, "name cannot be null");

        persistence.delete(name);
        if (name.equals(activeConfigName)) {
            activeConfigName = null;
        }
        refreshConfigList();
        HoloLogger.debug("Config '{}' deleted", name);
    }

    @Override
    public void autoSave() {
        String name = activeConfigName;
        if (name == null || name.isBlank()) {
            name = DEFAULT_CONFIG;
        }

        FeatureManagerService fm = resolveFeatureManager();
        if (fm == null) {
            return;
        }

        try {
            HudManagerService hm = resolveHudManager();
            persistence.saveWithPositions(name, fm.getAllFeatures(),
                hm != null ? hm.getAllPositions() : null);
            activeConfigName = name;
            lastAutoSaveTime.set(System.currentTimeMillis());
            refreshConfigList();
            HoloLogger.debug("Config '{}' auto-saved", name);
        } catch (IOException e) {
            HoloLogger.error("ClientConfigService: auto-save failed for '{}': {}", name, e.getMessage());
        }
    }

    @Override
    public long getLastAutoSaveTime() {
        return lastAutoSaveTime.get();
    }

    @Override
    public void renameConfig(@NotNull String oldName, @NotNull String newName) {
        Objects.requireNonNull(oldName, "oldName cannot be null");
        Objects.requireNonNull(newName, "newName cannot be null");
        validateConfigName(newName);

        boolean renamed = persistence.rename(oldName, newName);
        if (renamed) {
            if (oldName.equals(activeConfigName)) {
                activeConfigName = newName;
            }
            refreshConfigList();
            HoloLogger.debug("Config '{}' renamed to '{}'", oldName, newName);
        }
    }

    @Override
    @Nullable
    public String getActiveConfigName() {
        return activeConfigName;
    }

    @Override
    public boolean isActiveConfig(@NotNull String name) {
        return name.equals(activeConfigName);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // STARTUP / SHUTDOWN — вызываются из HoloCoreEntrypoint
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Auto-load при старте: загружает конфиг "default" если файл существует.
     *
     * <p>Вызывается из {@code HoloCoreEntrypoint.discoverModules()} ПОСЛЕ
     * {@code featureManager.discoverAndRegisterFeatures()}, чтобы фичи уже
     * были зарегистрированы в FeatureManager.</p>
     */
    public void loadDefaultOnStartup() {
        if (persistence.exists(DEFAULT_CONFIG)) {
            HoloLogger.info("Found saved config 'default' — applying feature settings...");
            loadConfig(DEFAULT_CONFIG);
        } else {
            HoloLogger.info("No saved config found — using built-in defaults");
            // Устанавливаем activeConfigName заранее,
            // чтобы autoSave() и saveOnShutdown() знали куда писать
            activeConfigName = DEFAULT_CONFIG;
        }
    }

    /**
     * Auto-save при выключении игры.
     *
     * <p>Вызывается из {@code HoloCoreEntrypoint.shutdown()} <b>ПЕРЕД</b>
     * {@code featureManager.disableAll()}, чтобы сохранить корректные
     * enabled-состояния фич (disableAll() сбрасывает их все в false).</p>
     */
    public void saveOnShutdown() {
        String name = activeConfigName != null ? activeConfigName : DEFAULT_CONFIG;

        FeatureManagerService fm = resolveFeatureManager();
        if (fm == null) {
            HoloLogger.warn("ClientConfigService: shutdown save skipped — FeatureManager not available");
            return;
        }

        try {
            HudManagerService hm = resolveHudManager();
            persistence.saveWithPositions(name, fm.getAllFeatures(),
                hm != null ? hm.getAllPositions() : null);
            HoloLogger.info("Config '{}' saved on shutdown ({} features)", name, fm.getFeatureCount());
        } catch (IOException e) {
            HoloLogger.error("ClientConfigService: shutdown save failed for '{}': {}", name, e.getMessage());
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // PRIVATE
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Лениво получает FeatureManagerService из реестра сервисов.
     *
     * <p>FeatureManager регистрируется в {@code initManagers()} ПОСЛЕ создания
     * этого сервиса в {@code initServices()} — отсюда ленивая инициализация.</p>
     *
     * @return FeatureManagerService или {@code null} если ещё не зарегистрирован
     */
    @Nullable
    private FeatureManagerService resolveFeatureManager() {
        if (featureManager == null) {
            featureManager = services.get(FeatureManagerService.class).orElse(null);
        }
        return featureManager;
    }

    /**
     * Лениво получает HudManagerService из реестра сервисов.
     *
     * @return HudManagerService или {@code null} если ещё не зарегистрирован
     */
    @Nullable
    private HudManagerService resolveHudManager() {
        if (hudManager == null) {
            hudManager = services.get(HudManagerService.class).orElse(null);
        }
        return hudManager;
    }

    /**
     * Синхронизирует in-memory кэш конфигов с директорией на диске.
     */
    private void refreshConfigList() {
        configs.clear();
        for (FeatureStatePersistence.ConfigEntry entry : persistence.listAll()) {
            configs.add(new ClientConfig(entry.name(), entry.lastModifiedMs()));
        }
    }

    /**
     * Базовая валидация имени конфига.
     *
     * @param name имя конфига
     * @throws IllegalArgumentException если имя содержит недопустимые символы
     */
    private static void validateConfigName(@NotNull String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("Config name cannot be blank");
        }
        // Символы, недопустимые в именах файлов (Windows + Unix)
        if (name.matches(".*[/\\\\:*?\"<>|].*")) {
            throw new IllegalArgumentException(
                "Config name contains invalid file system characters: " + name);
        }
    }
}
