/**
 * Провайдер HUD тем для регистрации через entrypoint.
 *
 * <p>Каждый модуль с HUD темами реализует этот интерфейс и регистрирует
 * его через entrypoint "holo:theme_hud" в fabric.mod.json:</p>
 *
 * <pre>{@code
 * "entrypoints": {
 *   "holo:theme_hud": ["Holo.Project.themes.hud1.HudTheme1Provider"]
 * }
 * }</pre>
 *
 * <p>ThemeManager автоматически обнаруживает все провайдеры через
 * FabricLoader и регистрирует предоставленные темы.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 * @see HudTheme
 */
package Holo.Project.api.theme;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface HudThemeProvider {

    /**
     * Ключ entrypoint для регистрации провайдеров HUD тем.
     */
    String ENTRYPOINT_KEY = "holo:theme_hud";

    /**
     * Возвращает список HUD тем, предоставляемых этим провайдером.
     *
     * <p>Вызывается один раз при загрузке. Возвращённые темы
     * регистрируются в ThemeManager.</p>
     *
     * @return неизменяемый список тем, никогда не null
     */
    @NotNull
    List<HudTheme> provideThemes();

    /**
     * ID провайдера для логирования и диагностики.
     *
     * <p>По умолчанию возвращает имя класса.</p>
     *
     * @return ID провайдера
     */
    @NotNull
    default String providerId() {
        return getClass().getSimpleName();
    }
}
