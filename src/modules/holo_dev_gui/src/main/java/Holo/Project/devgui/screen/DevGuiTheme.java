/**
 * Dev GUI тема (для переключения через StyleSwitcher).
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.devgui.screen;

import Holo.Project.api.theme.GuiTheme;
import org.jetbrains.annotations.NotNull;

public final class DevGuiTheme implements GuiTheme {

    @Override
    @NotNull
    public String id() {
        return "holo_dev_gui_theme";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Dev GUI";
    }

    @Override
    @NotNull
    public String description() {
        return "Developer GUI theme (dev tools layout)";
    }
}
