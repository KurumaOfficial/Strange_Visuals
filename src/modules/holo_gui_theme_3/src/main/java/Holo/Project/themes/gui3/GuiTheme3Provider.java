/**
 * Провайдер GUI темы 3 — в разработке.
 *
 * <p>TODO: реализовать renderer и зарегистрировать тему.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.gui3;

import Holo.Project.api.theme.GuiTheme;
import Holo.Project.api.theme.GuiThemeProvider;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class GuiTheme3Provider implements GuiThemeProvider {

    @Override
    @NotNull
    public List<GuiTheme> provideThemes() {
        // TODO: добавить реальную тему
        return List.of();
    }

    @Override
    @NotNull
    public String providerId() {
        return "holo_gui_theme_3";
    }
}
