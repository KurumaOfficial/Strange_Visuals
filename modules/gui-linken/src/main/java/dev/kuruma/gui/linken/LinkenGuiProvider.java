package dev.kuruma.gui.linken;

import dev.kuruma.api.gui.GuiOverlayRenderer;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.GuiThemeProvider;
import dev.kuruma.render.menu.CatalogMenuScreen;
import dev.kuruma.render.menu.MenuOverlays;
import java.util.List;
import net.minecraft.client.gui.screens.Screen;

/** Registers the docked Linken layout and its overlays. */
public final class LinkenGuiProvider implements GuiThemeProvider {

    @Override
    public List<GuiTheme> provideThemes() {
        return List.of(new Theme());
    }

    private static final class Theme implements GuiTheme {
        private final GuiOverlayRenderer overlays = new MenuOverlays(new LinkenPaint(), null);

        @Override
        public String id() {
            return "linken";
        }

        @Override
        public boolean supportsDesign() {
            return true;
        }

        @Override
        public String nameKey() {
            return "style.gui.linken.name";
        }

        @Override
        public String descriptionKey() {
            return "style.gui.linken.desc";
        }

        @Override
        public Screen createScreen(GuiThemeContext context) {
            return new CatalogMenuScreen(context, new LinkenPaint(), CatalogMenuScreen.Layout.LINKEN, "gui.linken.");
        }

        @Override
        public GuiOverlayRenderer overlays() {
            return overlays;
        }
    }
}
