package dev.kuruma.gui.strange.beta;

import dev.kuruma.api.gui.GuiOverlayRenderer;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.GuiThemeProvider;
import dev.kuruma.render.menu.CatalogMenuScreen;
import dev.kuruma.render.menu.MenuOverlays;
import java.util.List;
import net.minecraft.client.gui.screens.Screen;

/** Registers the Strange 2.0 Beta GUI. */
public final class StrangeBetaGuiProvider implements GuiThemeProvider {

    @Override
    public List<GuiTheme> provideThemes() {
        return List.of(new Theme());
    }

    private static final class Theme implements GuiTheme {
        @Override
        public boolean supportsDesign() {
            return true;
        }

        private final GuiOverlayRenderer overlays = new MenuOverlays(new BetaPaint(), null);

        @Override
        public String id() {
            return "strange_beta";
        }

        @Override
        public String nameKey() {
            return "style.gui.strange_beta.name";
        }

        @Override
        public String descriptionKey() {
            return "style.gui.strange_beta.desc";
        }

        @Override
        public Screen createScreen(GuiThemeContext context) {
            return new CatalogMenuScreen(context, new BetaPaint(), CatalogMenuScreen.Layout.BETA, "gui.strange_beta.");
        }

        @Override
        public GuiOverlayRenderer overlays() {
            return overlays;
        }
    }
}
