package dev.kuruma.gui.style5;

import dev.kuruma.api.gui.GuiOverlayRenderer;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.GuiThemeProvider;
import dev.kuruma.render.menu.CatalogMenuScreen;
import dev.kuruma.render.menu.MenuOverlays;
import dev.kuruma.render.menu.PanelMenuScreen;
import java.util.List;
import net.minecraft.client.gui.screens.Screen;

/** Registers style 5's two click-menu layouts - the docked one and the category panels - and their overlays. */
public final class Style5GuiProvider implements GuiThemeProvider {

    private static final String PREFIX = "gui.style5.";

    @Override
    public List<GuiTheme> provideThemes() {
        GuiOverlayRenderer overlays = new MenuOverlays(new Style5Paint(), null);
        return List.of(new Theme("style5", overlays), new Theme("style5_panel", overlays));
    }

    private static final class Theme implements GuiTheme {
        private final String id;
        private final GuiOverlayRenderer overlays;

        Theme(String id, GuiOverlayRenderer overlays) {
            this.id = id;
            this.overlays = overlays;
        }

        @Override
        public String id() {
            return id;
        }

        @Override
        public boolean supportsDesign() {
            return true;
        }

        @Override
        public String nameKey() {
            return "style.gui." + id + ".name";
        }

        @Override
        public String descriptionKey() {
            return "style.gui." + id + ".desc";
        }

        @Override
        public Screen createScreen(GuiThemeContext context) {
            return id.equals("style5")
                ? new CatalogMenuScreen(context, new Style5Paint(), CatalogMenuScreen.Layout.STYLE5, PREFIX)
                : new PanelMenuScreen(context, new Style5Paint(), PREFIX);
        }

        @Override
        public GuiOverlayRenderer overlays() {
            return overlays;
        }
    }
}
