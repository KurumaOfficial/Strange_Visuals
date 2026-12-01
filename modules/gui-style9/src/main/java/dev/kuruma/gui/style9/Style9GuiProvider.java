package dev.kuruma.gui.style9;

import dev.kuruma.api.gui.GuiOverlayRenderer;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.GuiThemeProvider;
import dev.kuruma.render.menu.MenuOverlays;
import java.util.List;
import net.minecraft.client.gui.screens.Screen;

/** Registers style 9's click menu, a row of category panels, and its overlays. */
public final class Style9GuiProvider implements GuiThemeProvider {

    static final String PREFIX = "gui.style9.";

    @Override
    public List<GuiTheme> provideThemes() {
        GuiOverlayRenderer overlays = new MenuOverlays(new Style9Paint(), null);
        return List.of(new GuiTheme() {
            @Override
            public String id() {
                return "style9";
            }

            @Override
            public boolean supportsDesign() {
                return true;
            }

            @Override
            public String nameKey() {
                return "style.gui.style9.name";
            }

            @Override
            public String descriptionKey() {
                return "style.gui.style9.desc";
            }

            @Override
            public Screen createScreen(GuiThemeContext context) {
                return new Style9MenuScreen(context);
            }

            @Override
            public GuiOverlayRenderer overlays() {
                return overlays;
            }
        });
    }
}
