package dev.kuruma.gui.style4;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import net.minecraft.client.gui.screens.Screen;

/** The style 4 GUI style: the wide dark click menu of style 4. */
final class Style4GuiTheme implements GuiTheme {

    static final String ID = "style4";

    private Style4Screen screen;
    private final Style4Overlays overlays = new Style4Overlays();

    @Override
    public String id() {
        return ID;
    }

    @Override
    public boolean supportsDesign() {
        return true;
    }

    @Override
    public String nameKey() {
        return "style.gui.style4.name";
    }

    @Override
    public String descriptionKey() {
        return "style.gui.style4.desc";
    }

    /** One screen for the session, so the menu keeps its page, scroll and open groups. */
    @Override
    public Screen createScreen(GuiThemeContext context) {
        if (screen == null) {
            screen = new Style4Screen(context);
        }
        return screen;
    }

    @Override
    public dev.kuruma.api.gui.GuiOverlayRenderer overlays() {
        return overlays;
    }
}
