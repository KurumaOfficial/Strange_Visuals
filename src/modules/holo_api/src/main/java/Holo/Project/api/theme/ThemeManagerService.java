/**
 * Сервис управления темами GUI и HUD.
 *
 * <p>Предоставляет API для:</p>
 * <ul>
 *   <li>Получения списка доступных тем</li>
 *   <li>Переключения активной темы</li>
 *   <li>Запроса текущей активной темы</li>
 *   <li>Создания рендереров для тем</li>
 * </ul>
 *
 * <h2>Использование:</h2>
 * <pre>{@code
 * ThemeManagerService themes = services.require(ThemeManagerService.class);
 *
 * // Получить доступные темы
 * List<String> guiThemes = themes.getAvailableGuiThemes();
 *
 * // Переключить тему
 * themes.setActiveGuiTheme("holo_gui_theme_1");
 * }</pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.theme;

import Holo.Project.api.theme.gui.GuiThemeRenderer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public interface ThemeManagerService {

    // ═══════════════════════════════════════════════════════════════
    // GUI Themes
    // ═══════════════════════════════════════════════════════════════

    /**
     * Получает список доступных GUI тем.
     *
     * @return неизменяемый список ID тем
     */
    @NotNull
    List<String> getAvailableGuiThemes();

    /**
     * Получает количество зарегистрированных GUI тем.
     *
     * @return количество тем
     */
    int getGuiThemeCount();

    /**
     * Получает ID активной GUI темы.
     *
     * @return ID темы или null если не установлена
     */
    @Nullable
    String getActiveGuiThemeId();

    /**
     * Получает ID дефолтной GUI темы.
     *
     * @return ID темы или null
     */
    @Nullable
    String getDefaultGuiThemeId();

    /**
     * Устанавливает активную GUI тему.
     *
     * @param themeId ID темы
     * @return true если тема найдена и установлена
     */
    boolean setActiveGuiTheme(@NotNull String themeId);

    /**
     * Получает GUI тему по ID.
     *
     * @param themeId ID темы
     * @return тема или empty если не найдена
     */
    @NotNull
    Optional<GuiTheme> getGuiTheme(@NotNull String themeId);

    /**
     * Создаёт renderer для GUI темы.
     *
     * @param themeId ID темы
     * @return renderer или empty если не найден
     */
    @NotNull
    Optional<GuiThemeRenderer> createGuiThemeRenderer(@NotNull String themeId);

    // ═══════════════════════════════════════════════════════════════
    // HUD Themes
    // ═══════════════════════════════════════════════════════════════

    /**
     * Получает список доступных HUD тем.
     *
     * @return неизменяемый список ID тем
     */
    @NotNull
    List<String> getAvailableHudThemes();

    /**
     * Получает количество зарегистрированных HUD тем.
     *
     * @return количество тем
     */
    int getHudThemeCount();

    /**
     * Получает ID активной HUD темы.
     *
     * @return ID темы или null если не установлена
     */
    @Nullable
    String getActiveHudThemeId();

    /**
     * Получает ID дефолтной HUD темы.
     *
     * @return ID темы или null
     */
    @Nullable
    String getDefaultHudThemeId();

    /**
     * Устанавливает активную HUD тему.
     *
     * @param themeId ID темы
     * @return true если тема найдена и установлена
     */
    boolean setActiveHudTheme(@NotNull String themeId);

    /**
     * Получает HUD тему по ID.
     *
     * @param themeId ID темы
     * @return тема или empty если не найдена
     */
    @NotNull
    Optional<HudTheme> getHudTheme(@NotNull String themeId);
}
