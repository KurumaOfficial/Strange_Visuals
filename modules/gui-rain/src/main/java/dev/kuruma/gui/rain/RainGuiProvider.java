package dev.kuruma.gui.rain;

import dev.kuruma.api.gui.GuiOverlayRenderer;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.GuiThemeProvider;
import dev.kuruma.render.menu.MenuOverlays;
import dev.kuruma.render.menu.RainMenuScreen;
import java.util.List;
import net.minecraft.client.gui.screens.Screen;

/** Registers Rain Visuals' click menu, the Rain layout, and its overlays. */
public final class RainGuiProvider implements GuiThemeProvider {

    private static final String PREFIX = "gui.rain.";

    @Override
    public List<GuiTheme> provideThemes() {
        GuiOverlayRenderer overlays = new MenuOverlays(new RainPaint(), null);
        return List.of(new GuiTheme() {
            @Override
            public String id() {
                return "rain";
            }

            @Override
            public boolean supportsDesign() {
                return true;
            }

            @Override
            public String nameKey() {
                return "style.gui.rain.name";
            }

            @Override
            public String descriptionKey() {
                return "style.gui.rain.desc";
            }

            @Override
            public Screen createScreen(GuiThemeContext context) {
                return new RainMenuScreen(context, new RainPaint(), PREFIX);
            }

            @Override
            public GuiOverlayRenderer overlays() {
                return overlays;
            }
        });
    }
}
