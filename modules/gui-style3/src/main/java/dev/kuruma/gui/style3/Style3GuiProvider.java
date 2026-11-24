package dev.kuruma.gui.style3;

import dev.kuruma.api.gui.GuiOverlayRenderer;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.GuiThemeProvider;
import dev.kuruma.render.menu.CatalogMenuScreen;
import dev.kuruma.render.menu.MenuOverlays;
import java.util.List;
import net.minecraft.client.gui.screens.Screen;

/** Registers the style 3 GUI. */
public final class Style3GuiProvider implements GuiThemeProvider {

    @Override
    public List<GuiTheme> provideThemes() {
        return List.of(new Theme());
    }

    private static final class Theme implements GuiTheme {
        @Override
        public boolean supportsDesign() {
            return true;
        }

        private final GuiOverlayRenderer overlays = new MenuOverlays(new Style3Paint(), null);

        @Override
        public String id() {
            return "style3";
        }

        @Override
        public String nameKey() {
            return "style.gui.style3.name";
        }

        @Override
        public String descriptionKey() {
            return "style.gui.style3.desc";
        }

        @Override
        public Screen createScreen(GuiThemeContext context) {
            return new CatalogMenuScreen(context, new Style3Paint(), CatalogMenuScreen.Layout.STYLE3, "gui.style3.");
        }

        @Override
        public GuiOverlayRenderer overlays() {
            return overlays;
        }
    }
}
