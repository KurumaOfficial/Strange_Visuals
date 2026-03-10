/**
 * Реализация сервиса GUI экранов.
 *
 * <p>Отвечает за создание главного GUI экрана на основе активной темы.</p>
 *
 * <h2>Логика выбора темы:</h2>
 * <ol>
 *   <li>Запрашивает активную тему у ThemeManagerService</li>
 *   <li>Если активная тема не найдена — fallback на дефолтную</li>
 *   <li>Создаёт HoloGuiHostScreen, который рендерит выбранную тему</li>
 * </ol>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.gui;

import Holo.Project.api.service.GuiScreenService;
import Holo.Project.api.service.ServiceRegistry;
import Holo.Project.api.theme.GuiTheme;
import Holo.Project.api.theme.ThemeManagerService;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.gui.screen.Screen;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public final class GuiScreenServiceImpl implements GuiScreenService {

    private final ServiceRegistry services;

    public GuiScreenServiceImpl(@NotNull ServiceRegistry services) {
        this.services = Objects.requireNonNull(services, "services cannot be null");
    }

    @Override
    @Nullable
    public Screen createMainGuiScreen() {
        if (!isGuiAvailable()) {
            HoloLogger.warn("GUI is not available: no themes registered");
            return null;
        }

        // Создаём универсальный хост-экран
        // Он сам разберётся, какую тему рендерить
        return new HoloGuiHostScreen();
    }

    @Override
    public boolean isHoloGuiScreen(@Nullable Screen currentScreen) {
        if (currentScreen == null) {
            return false;
        }

        if (currentScreen instanceof HoloGuiHostScreen holoScreen) {
            return HoloGuiHostScreen.HOLO_GUI_MARKER.equals(holoScreen.getMarker());
        }

        return false;
    }

    @Override
    public boolean isGuiAvailable() {
        ThemeManagerService themeManager = services.get(ThemeManagerService.class).orElse(null);
        if (themeManager == null) {
            return false;
        }

        // GUI доступен если есть хотя бы одна тема
        return themeManager.getGuiThemeCount() > 0;
    }

    @Override
    @Nullable
    public String getActiveThemeId() {
        ThemeManagerService themeManager = services.get(ThemeManagerService.class).orElse(null);
        if (themeManager == null) {
            return null;
        }

        String activeId = themeManager.getActiveGuiThemeId();
        if (activeId != null) {
            return activeId;
        }

        // Fallback на дефолтную тему
        return themeManager.getDefaultGuiThemeId();
    }

    @Override
    @NotNull
    public String getActiveThemeDisplayName() {
        ThemeManagerService themeManager = services.get(ThemeManagerService.class).orElse(null);
        if (themeManager == null) {
            return "Unknown";
        }

        String activeId = getActiveThemeId();
        if (activeId == null) {
            return "None";
        }

        return themeManager.getGuiTheme(activeId)
            .map(GuiTheme::displayName)
            .orElse(activeId);
    }
}
