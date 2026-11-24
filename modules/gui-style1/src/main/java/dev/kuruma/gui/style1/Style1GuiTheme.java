package dev.kuruma.gui.style1;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import net.minecraft.client.gui.screens.Screen;

/** The style 1-style GUI theme; the default one. */
final class Style1GuiTheme implements GuiTheme {

    private final Style1Overlays overlays = new Style1Overlays();

    static final String ID = "style1";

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
        return "style.gui.style1.name";
    }

    @Override
    public String descriptionKey() {
        return "style.gui.style1.desc";
    }

    private Style1MenuScreen screen;

    /** One screen for the session, so the menu keeps its place, scroll and folded cards. */
    @Override
    public Screen createScreen(GuiThemeContext context) {
        if (screen == null) {
            screen = new Style1MenuScreen(context);
        }
        return screen;
    }

    @Override
    public dev.kuruma.api.gui.GuiOverlayRenderer overlays() {
        return overlays;
    }
}
