package dev.kuruma.gui.system;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import net.minecraft.client.gui.screens.Screen;

/** The System GUI style: the wide dark click menu of System DLC by DENTO. */
final class SystemGuiTheme implements GuiTheme {

    static final String ID = "system";

    private SystemScreen screen;

    @Override
    public String id() {
        return ID;
    }

    @Override
    public String nameKey() {
        return "style.gui.system.name";
    }

    @Override
    public String descriptionKey() {
        return "style.gui.system.desc";
    }

    /** One screen for the session, so the menu keeps its page, scroll and open groups. */
    @Override
    public Screen createScreen(GuiThemeContext context) {
        if (screen == null) {
            screen = new SystemScreen(context);
        }
        return screen;
    }
}
