/**
 * Провайдер GUI темы 1.
 *
 * <p>Публикует metadata и renderer для основной GUI темы модуля.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.themes.gui1;

import Holo.Project.api.theme.GuiTheme;
import Holo.Project.api.theme.GuiThemeProvider;
import Holo.Project.api.theme.gui.GuiThemeRegistration;
import Holo.Project.theme.gui.t1.DefaultGuiTheme;
import Holo.Project.theme.gui.t1.DefaultGuiThemeRenderer;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class GuiTheme1Provider implements GuiThemeProvider {

    private static final GuiTheme THEME = new DefaultGuiTheme();

    @Override
    @NotNull
    public List<GuiTheme> provideThemes() {
        return List.of(THEME);
    }

    @Override
    @NotNull
    public List<GuiThemeRegistration> provideThemeRegistrations() {
        return List.of(GuiThemeRegistration.withRenderer(THEME, () -> new DefaultGuiThemeRenderer(THEME.id())));
    }

    @Override
    @NotNull
    public String providerId() {
        return "holo_gui_theme_1";
    }
}
