package dev.kuruma.themes.gui;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import net.minecraft.client.gui.screens.Screen;

/**
 * Default Soup-compatible GUI theme.
 */
public final class Theme1 implements GuiTheme {
    /** Stable theme identifier. */
    public static final String ID = "kuruma_gui_theme_1";

    @Override
    public String id() {
        return ID;
    }

    @Override
    public String nameKey() {
        return "gui.theme.default.name";
    }

    @Override
    public Screen createScreen(GuiThemeContext context) {
        return new Theme1Screen(context);
    }
}
