package dev.kuruma.gui.strange.legacy;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.render.menu.MenuOverlays;
import net.minecraft.client.gui.screens.Screen;

/** The Strange Legacy GUI style: the compact menu of Strange Visuals (legacy). */
final class StrangeLegacyGuiTheme implements GuiTheme {

    static final String ID = "strange_legacy";

    private StrangeLegacyScreen screen;
    private final MenuOverlays overlays = new MenuOverlays(new Paint(), Paint.texture("shulker_background"));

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
        return "style.gui.strange_legacy.name";
    }

    @Override
    public String descriptionKey() {
        return "style.gui.strange_legacy.desc";
    }

    /** One screen for the session, so the menu keeps its tab, scroll and open features. */
    @Override
    public Screen createScreen(GuiThemeContext context) {
        if (screen == null) {
            screen = new StrangeLegacyScreen(context);
        }
        return screen;
    }

    @Override
    public dev.kuruma.api.gui.GuiOverlayRenderer overlays() {
        return overlays;
    }
}
