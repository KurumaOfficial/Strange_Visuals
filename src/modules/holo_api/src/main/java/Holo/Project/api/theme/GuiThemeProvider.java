/**
 * Провайдер GUI тем для регистрации через entrypoint.
 *
 * <p>Каждый модуль с GUI темами реализует этот интерфейс и регистрирует
 * его через entrypoint "holo:theme_gui" в fabric.mod.json:</p>
 *
 * <pre>{@code
 * "entrypoints": {
 *   "holo:theme_gui": ["Holo.Project.themes.gui1.GuiTheme1Provider"]
 * }
 * }</pre>
 *
 * <p>ThemeManager автоматически обнаруживает все провайдеры через
 * FabricLoader и регистрирует предоставленные темы.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 * @see GuiTheme
 */
package Holo.Project.api.theme;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;

import Holo.Project.api.theme.gui.GuiThemeRegistration;

public interface GuiThemeProvider {

    /**
     * Ключ entrypoint для регистрации провайдеров GUI тем.
     */
    String ENTRYPOINT_KEY = "holo:theme_gui";

    /**
     * Возвращает список GUI тем, предоставляемых этим провайдером.
     *
     * <p>Вызывается один раз при загрузке. Возвращённые темы
     * регистрируются в ThemeManager.</p>
     *
     * @return неизменяемый список тем, никогда не null
     */
    @NotNull
    List<GuiTheme> provideThemes();

    /**
     * Возвращает регистрации GUI тем с рендерерами.
     *
     * <p>По умолчанию конвертирует {@link #provideThemes()} в metadata-only регистрации.</p>
     *
     * @return список регистраций
     */
    @NotNull
    default List<GuiThemeRegistration> provideThemeRegistrations() {
        List<GuiTheme> themes = Objects.requireNonNull(provideThemes(), "provideThemes() returned null");
        if (themes.isEmpty()) {
            return List.of();
        }

        GuiThemeRegistration[] registrations = new GuiThemeRegistration[themes.size()];
        for (int i = 0; i < themes.size(); i++) {
            registrations[i] = GuiThemeRegistration.metadataOnly(themes.get(i));
        }
        return List.of(registrations);
    }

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
