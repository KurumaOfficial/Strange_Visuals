package dev.kuruma.gui.soup;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import net.minecraft.client.gui.screens.Screen;

/** The Soup-style GUI theme; the default one. */
final class SoupGuiTheme implements GuiTheme {

    private final SoupOverlays overlays = new SoupOverlays();

    static final String ID = "soup";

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
        return "style.gui.soup.name";
    }

    @Override
    public String descriptionKey() {
        return "style.gui.soup.desc";
    }

    private SoupMenuScreen screen;

    /** One screen for the session, so the menu keeps its place, scroll and folded cards. */
    @Override
    public Screen createScreen(GuiThemeContext context) {
        if (screen == null) {
            screen = new SoupMenuScreen(context);
        }
        return screen;
    }

    @Override
    public dev.kuruma.api.gui.GuiOverlayRenderer overlays() {
        return overlays;
    }
}
