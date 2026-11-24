package dev.kuruma.gui.style7;

import dev.kuruma.api.gui.GuiOverlayRenderer;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.GuiThemeProvider;
import dev.kuruma.render.menu.MenuOverlays;
import dev.kuruma.render.menu.Style7MenuScreen;
import java.util.List;
import net.minecraft.client.gui.screens.Screen;

/** Registers style 7's click menu, the style 7 layout, and its overlays. */
public final class Style7GuiProvider implements GuiThemeProvider {

    private static final String PREFIX = "gui.style7.";

    @Override
    public List<GuiTheme> provideThemes() {
        GuiOverlayRenderer overlays = new MenuOverlays(new Style7Paint(), null);
        return List.of(new GuiTheme() {
            @Override
            public String id() {
                return "style7";
            }

            @Override
            public boolean supportsDesign() {
                return true;
            }

            @Override
            public String nameKey() {
                return "style.gui.style7.name";
            }

            @Override
            public String descriptionKey() {
                return "style.gui.style7.desc";
            }

            @Override
            public Screen createScreen(GuiThemeContext context) {
                return new Style7MenuScreen(context, new Style7Paint(), PREFIX);
            }

            @Override
            public GuiOverlayRenderer overlays() {
                return overlays;
            }
        });
    }
}
