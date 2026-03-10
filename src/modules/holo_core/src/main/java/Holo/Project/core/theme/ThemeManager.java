/**
 * Менеджер тем GUI и HUD.
 *
 * <p>Отвечает за:</p>
 * <ul>
 *   <li>Обнаружение тем через entrypoints</li>
 *   <li>Выбор активной темы GUI</li>
 *   <li>Выбор активной темы HUD</li>
 * </ul>
 *
 * <p>Реализует {@link Holo.Project.api.theme.ThemeManagerService} для
 * доступа из других модулей через ServiceRegistry.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.theme;

import Holo.Project.api.theme.GuiTheme;
import Holo.Project.api.theme.GuiThemeProvider;
import Holo.Project.api.theme.ThemeManagerService;
import Holo.Project.api.theme.gui.GuiThemeRegistration;
import Holo.Project.api.theme.gui.GuiThemeRenderer;
import Holo.Project.api.theme.HudTheme;
import Holo.Project.api.theme.HudThemeProvider;
import Holo.Project.api.util.HoloLogger;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;

public final class ThemeManager implements ThemeManagerService {

    private static final String DEV_GUI_THEME_ID = "holo_dev_gui_theme";
    private static final String FALLBACK_GUI_THEME_ID = "holo_gui_theme_1";
    private static final String FALLBACK_HUD_THEME_ID = "holo_hud_theme_1";

    /** Ключ entrypoint для GUI тем */
    public static final String GUI_THEME_ENTRYPOINT = "holo:theme_gui";

    /** Ключ entrypoint для HUD тем */
    public static final String HUD_THEME_ENTRYPOINT = "holo:theme_hud";

    private final Map<String, GuiThemeEntry> guiThemes = new LinkedHashMap<>();
    private final Map<String, HudThemeEntry> hudThemes = new LinkedHashMap<>();

    private String activeGuiThemeId = null;
    private String activeHudThemeId = null;

    private String defaultGuiThemeId = null;
    private String defaultHudThemeId = null;

    public ThemeManager() {
    }

    /**
     * Обнаруживает и регистрирует темы через entrypoints.
     */
    public void discoverAndRegisterThemes() {
        discoverGuiThemes();
        discoverHudThemes();

        // Выбираем дефолтные темы
        defaultGuiThemeId = selectDefaultGuiThemeId();
        defaultHudThemeId = selectDefaultHudThemeId();

        if (activeGuiThemeId == null || !guiThemes.containsKey(activeGuiThemeId)) {
            activeGuiThemeId = defaultGuiThemeId;
        }

        if (activeHudThemeId == null || !hudThemes.containsKey(activeHudThemeId)) {
            activeHudThemeId = defaultHudThemeId;
        }

        if (defaultGuiThemeId != null) {
            HoloLogger.info("Default GUI theme: {}", defaultGuiThemeId);
        } else {
            HoloLogger.warn("ThemeManager: no GUI themes discovered — GUI rendering will be unavailable");
        }

        if (defaultHudThemeId != null) {
            HoloLogger.info("Default HUD theme: {}", defaultHudThemeId);
        } else {
            HoloLogger.warn("ThemeManager: no HUD themes discovered — HUD rendering will be unavailable");
        }
    }

    @Nullable
    private String selectDefaultGuiThemeId() {
        if (guiThemes.isEmpty()) {
            return null;
        }
        // Приоритет: Theme 1 (основная пользовательская тема)
        // Dev GUI — опциональный модуль, НЕ должен быть дефолтом
        if (guiThemes.containsKey(FALLBACK_GUI_THEME_ID)) {
            return FALLBACK_GUI_THEME_ID;
        }
        // Если Theme 1 нет, но есть Dev GUI — используем его
        if (guiThemes.containsKey(DEV_GUI_THEME_ID)) {
            return DEV_GUI_THEME_ID;
        }
        return guiThemes.keySet().iterator().next();
    }

    @Nullable
    private String selectDefaultHudThemeId() {
        if (hudThemes.isEmpty()) {
            return null;
        }
        if (hudThemes.containsKey(FALLBACK_HUD_THEME_ID)) {
            return FALLBACK_HUD_THEME_ID;
        }
        return hudThemes.keySet().iterator().next();
    }

    private void discoverGuiThemes() {
        HoloLogger.debug("Discovering GUI themes via entrypoints...");

        List<EntrypointContainer<GuiThemeProvider>> containers =
            FabricLoader.getInstance().getEntrypointContainers(
                GuiThemeProvider.ENTRYPOINT_KEY,
                GuiThemeProvider.class
            );

        for (EntrypointContainer<GuiThemeProvider> container : containers) {
            String modId = container.getProvider().getMetadata().getId();

            try {
                GuiThemeProvider provider = container.getEntrypoint();
                List<GuiThemeRegistration> registrations = provider.provideThemeRegistrations();

                HoloLogger.debug("GUI theme provider '{}' from mod '{}' provides {} themes",
                    provider.providerId(), modId, registrations.size());

                for (GuiThemeRegistration registration : registrations) {
                    registerGuiTheme(registration, modId);
                }
            } catch (Exception e) {
                HoloLogger.error("Failed to load GUI themes from mod '{}': {}", modId, e.getMessage());
            }
        }

        HoloLogger.info("GUI theme discovery complete: {} themes registered", guiThemes.size());
    }

    private void discoverHudThemes() {
        HoloLogger.debug("Discovering HUD themes via entrypoints...");

        List<EntrypointContainer<HudThemeProvider>> containers =
            FabricLoader.getInstance().getEntrypointContainers(
                HudThemeProvider.ENTRYPOINT_KEY,
                HudThemeProvider.class
            );

        for (EntrypointContainer<HudThemeProvider> container : containers) {
            String modId = container.getProvider().getMetadata().getId();

            try {
                HudThemeProvider provider = container.getEntrypoint();
                List<HudTheme> provided = provider.provideThemes();

                HoloLogger.debug("HUD theme provider '{}' from mod '{}' provides {} themes",
                    provider.providerId(), modId, provided.size());

                for (HudTheme theme : provided) {
                    registerHudTheme(theme, modId);
                }
            } catch (Exception e) {
                HoloLogger.error("Failed to load HUD themes from mod '{}': {}", modId, e.getMessage());
            }
        }

        HoloLogger.info("HUD theme discovery complete: {} themes registered", hudThemes.size());
    }

    /**
     * Регистрирует GUI тему.
     */
    private void registerGuiTheme(@NotNull GuiThemeRegistration registration, @NotNull String sourceModId) {
        GuiTheme theme = registration.theme();
        String id = theme.id();

        if (guiThemes.containsKey(id)) {
            HoloLogger.warn("GUI theme '{}' already registered, skipping duplicate from '{}'",
                id, sourceModId);
            return;
        }

        guiThemes.put(id, new GuiThemeEntry(theme, registration));
        HoloLogger.debug("GUI theme registered: {} ({})", id, theme.displayName());
    }

    /**
     * Регистрирует HUD тему.
     */
    private void registerHudTheme(@NotNull HudTheme theme, @NotNull String sourceModId) {
        String id = theme.id();

        if (hudThemes.containsKey(id)) {
            HoloLogger.warn("HUD theme '{}' already registered, skipping duplicate from '{}'",
                id, sourceModId);
            return;
        }

        hudThemes.put(id, new HudThemeEntry(theme));
        HoloLogger.debug("HUD theme registered: {} ({})", id, theme.displayName());
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // GUI THEMES
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Получает ID активной GUI темы.
     *
     * @return ID темы или null если нет тем
     */
    @Override
    @Nullable
    public String getActiveGuiThemeId() {
        return activeGuiThemeId;
    }

    /**
     * Возвращает ID дефолтной GUI темы.
     */
    @Override
    @Nullable
    public String getDefaultGuiThemeId() {
        return defaultGuiThemeId;
    }

    /**
     * Возвращает ID дефолтной HUD темы.
     */
    @Override
    @Nullable
    public String getDefaultHudThemeId() {
        return defaultHudThemeId;
    }

    /**
     * Устанавливает активную GUI тему.
     *
     * @param themeId ID темы
     * @return true если тема найдена и установлена
     */
    @Override
    public boolean setActiveGuiTheme(@NotNull String themeId) {
        if (guiThemes.containsKey(themeId)) {
            activeGuiThemeId = themeId;
            HoloLogger.info("GUI theme changed to: {}", themeId);
            return true;
        }

        if (defaultGuiThemeId != null) {
            activeGuiThemeId = defaultGuiThemeId;
            HoloLogger.warn("GUI theme not found: {}, falling back to {}", themeId, defaultGuiThemeId);
        } else {
            HoloLogger.warn("GUI theme not found: {}", themeId);
        }
        return false;
    }

    /**
     * Получает список доступных GUI тем.
     *
     * @return список ID тем
     */
    @Override
    @NotNull
    public List<String> getAvailableGuiThemes() {
        return List.copyOf(guiThemes.keySet());
    }

    /**
     * Возвращает количество GUI тем.
     *
     * @return количество тем
     */
    @Override
    public int getGuiThemeCount() {
        return guiThemes.size();
    }

    /**
     * Получает GUI тему по ID.
     *
     * @param themeId ID темы
     * @return тема или empty если не найдена
     */
    @NotNull
    public Optional<GuiTheme> getGuiTheme(@NotNull String themeId) {
        GuiThemeEntry entry = guiThemes.get(themeId);
        if (entry != null) {
            return Optional.of(entry.theme);
        }

        if (defaultGuiThemeId != null) {
            GuiThemeEntry fallback = guiThemes.get(defaultGuiThemeId);
            if (fallback != null) {
                HoloLogger.warn("GUI theme not found: {}, falling back to {}", themeId, defaultGuiThemeId);
                return Optional.of(fallback.theme);
            }
        }

        return Optional.empty();
    }

    /**
     * Создаёт renderer для GUI темы, если он зарегистрирован.
     *
     * @param themeId ID темы
     * @return renderer или empty если не найден
     */
    @NotNull
    public java.util.Optional<GuiThemeRenderer> createGuiThemeRenderer(@NotNull String themeId) {
        GuiThemeEntry entry = guiThemes.get(themeId);
        if (entry != null) {
            return entry.registration.createRenderer();
        }

        if (defaultGuiThemeId != null) {
            GuiThemeEntry fallback = guiThemes.get(defaultGuiThemeId);
            if (fallback != null) {
                HoloLogger.warn("GUI theme not found: {}, falling back to {}", themeId, defaultGuiThemeId);
                return fallback.registration.createRenderer();
            }
        }

        return java.util.Optional.empty();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // HUD THEMES
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Получает ID активной HUD темы.
     *
     * @return ID темы или null если нет тем
     */
    @Override
    @Nullable
    public String getActiveHudThemeId() {
        return activeHudThemeId;
    }

    /**
     * Устанавливает активную HUD тему.
     *
     * @param themeId ID темы
     * @return true если тема найдена и установлена
     */
    @Override
    public boolean setActiveHudTheme(@NotNull String themeId) {
        if (hudThemes.containsKey(themeId)) {
            activeHudThemeId = themeId;
            HoloLogger.info("HUD theme changed to: {}", themeId);
            return true;
        }

        if (defaultHudThemeId != null) {
            activeHudThemeId = defaultHudThemeId;
            HoloLogger.warn("HUD theme not found: {}, falling back to {}", themeId, defaultHudThemeId);
        } else {
            HoloLogger.warn("HUD theme not found: {}", themeId);
        }
        return false;
    }

    /**
     * Получает список доступных HUD тем.
     *
     * @return список ID тем
     */
    @Override
    @NotNull
    public List<String> getAvailableHudThemes() {
        return List.copyOf(hudThemes.keySet());
    }

    /**
     * Возвращает количество HUD тем.
     *
     * @return количество тем
     */
    @Override
    public int getHudThemeCount() {
        return hudThemes.size();
    }

    /**
     * Получает HUD тему по ID.
     *
     * @param themeId ID темы
     * @return тема или empty если не найдена
     */
    @NotNull
    public Optional<HudTheme> getHudTheme(@NotNull String themeId) {
        HudThemeEntry entry = hudThemes.get(themeId);
        if (entry != null) {
            return Optional.of(entry.theme);
        }

        if (defaultHudThemeId != null) {
            HudThemeEntry fallback = hudThemes.get(defaultHudThemeId);
            if (fallback != null) {
                HoloLogger.warn("HUD theme not found: {}, falling back to {}", themeId, defaultHudThemeId);
                return Optional.of(fallback.theme);
            }
        }

        return Optional.empty();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // INNER CLASSES
    // ═══════════════════════════════════════════════════════════════════════════════

    private static final class GuiThemeEntry {
        final GuiTheme theme;
        final GuiThemeRegistration registration;
        GuiThemeEntry(GuiTheme theme, GuiThemeRegistration registration) {
            this.theme = theme;
            this.registration = registration;
        }
    }

    private static final class HudThemeEntry {
        final HudTheme theme;

        HudThemeEntry(HudTheme theme) {
            this.theme = theme;
        }
    }
}
