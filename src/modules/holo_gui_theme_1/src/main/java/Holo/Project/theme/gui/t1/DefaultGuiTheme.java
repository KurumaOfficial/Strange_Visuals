/**
 * GUI тема 1 (Default).
 *
 * <p>Метаданные темы. Рендеринг реализован в {@link DefaultGuiThemeRenderer}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1;

import Holo.Project.api.theme.GuiTheme;
import org.jetbrains.annotations.NotNull;

public final class DefaultGuiTheme implements GuiTheme {

    @Override
    @NotNull
    public String id() {
        return "holo_gui_theme_1";
    }

    @Override
    @NotNull
    public String displayName() {
        return "Theme 1";
    }

    @Override
    @NotNull
    public String description() {
        return "Default GUI theme (legacy Holo layout)";
    }
}
