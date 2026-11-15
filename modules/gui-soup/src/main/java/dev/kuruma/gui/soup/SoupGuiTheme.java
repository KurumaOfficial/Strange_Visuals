package dev.kuruma.gui.soup;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import net.minecraft.client.gui.screens.Screen;

/** The Soup-style GUI theme; the default one. */
final class SoupGuiTheme implements GuiTheme {

    static final String ID = "soup";

    @Override
    public String id() {
        return ID;
    }

    @Override
    public String nameKey() {
        return "gui.theme.default.name";
    }

    @Override
    public String descriptionKey() {
        return "gui.theme.default.desc";
    }

    @Override
    public Screen createScreen(GuiThemeContext context) {
        return new SoupMenuScreen(context);
    }
}
