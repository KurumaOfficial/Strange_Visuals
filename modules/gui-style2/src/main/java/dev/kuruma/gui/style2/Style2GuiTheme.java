package dev.kuruma.gui.style2;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.render.menu.MenuOverlays;
import net.minecraft.client.gui.screens.Screen;

/** The style 2 GUI style: the compact menu of style 2 (legacy). */
final class Style2GuiTheme implements GuiTheme {

    static final String ID = "style2";

    private Style2Screen screen;
    private final MenuOverlays overlays;

    Style2GuiTheme(MenuOverlays overlays) {
        this.overlays = overlays;
    }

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
        return "style.gui.style2.name";
    }

    @Override
    public String descriptionKey() {
        return "style.gui.style2.desc";
    }

    /** One screen for the session, so the menu keeps its tab, scroll and open features. */
    @Override
    public Screen createScreen(GuiThemeContext context) {
        if (screen == null) {
            screen = new Style2Screen(context);
        }
        return screen;
    }

    @Override
    public dev.kuruma.api.gui.GuiOverlayRenderer overlays() {
        return overlays;
    }
}
