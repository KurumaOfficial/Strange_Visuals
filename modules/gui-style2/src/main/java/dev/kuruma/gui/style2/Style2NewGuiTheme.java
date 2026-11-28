package dev.kuruma.gui.style2;

import dev.kuruma.api.gui.GuiOverlayRenderer;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.render.menu.Style2NewMenuScreen;
import net.minecraft.client.gui.screens.Screen;

/** The panels layout of style 2's menu: a panel per category, settings inside the panel. */
final class Style2NewGuiTheme implements GuiTheme {

    static final String ID = "style2_new";

    private final GuiOverlayRenderer overlays;

    Style2NewGuiTheme(GuiOverlayRenderer overlays) {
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
        return "style.gui.style2_new.name";
    }

    @Override
    public String descriptionKey() {
        return "style.gui.style2_new.desc";
    }

    @Override
    public Screen createScreen(GuiThemeContext context) {
        return new Style2NewMenuScreen(context, new Paint(), "gui.style2.", Style2GuiTheme.ID, ID);
    }

    @Override
    public GuiOverlayRenderer overlays() {
        return overlays;
    }
}
