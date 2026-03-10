/**
 * Провайдер Dev GUI темы.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.devgui.screen;

import Holo.Project.api.theme.GuiTheme;
import Holo.Project.api.theme.GuiThemeProvider;
import Holo.Project.api.theme.gui.GuiThemeRegistration;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class DevGuiThemeProvider implements GuiThemeProvider {

    @Override
    @NotNull
    public List<GuiTheme> provideThemes() {
        return List.of(new DevGuiTheme());
    }

    @Override
    @NotNull
    public List<GuiThemeRegistration> provideThemeRegistrations() {
        DevGuiTheme theme = new DevGuiTheme();
        return List.of(GuiThemeRegistration.withRenderer(theme, DevGuiThemeRenderer::new));
    }

    @Override
    @NotNull
    public String providerId() {
        return "holo_dev_gui";
    }
}
