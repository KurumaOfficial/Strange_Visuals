package dev.kuruma.gui.style2;

import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeProvider;
import dev.kuruma.render.menu.MenuOverlays;
import java.util.List;

/** Registers style 2's two click-menu layouts - the compact window and the panels - and their overlays. */
public final class Style2GuiProvider implements GuiThemeProvider {

    @Override
    public List<GuiTheme> provideThemes() {
        MenuOverlays overlays = new MenuOverlays(new Paint(), Paint.texture("shulker_background"));
        return List.of(new Style2GuiTheme(overlays), new Style2NewGuiTheme(overlays));
    }
}
