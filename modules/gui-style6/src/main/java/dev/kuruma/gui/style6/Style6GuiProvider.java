package dev.kuruma.gui.style6;

import dev.kuruma.api.gui.GuiOverlayRenderer;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.GuiThemeProvider;
import dev.kuruma.render.menu.DockMenuScreen;
import dev.kuruma.render.menu.KeysScreen;
import dev.kuruma.render.menu.MenuOverlays;
import java.util.List;
import net.minecraft.client.gui.screens.Screen;

/** Registers style 6's click menu, the dock layout, its key manager and its overlays. */
public final class Style6GuiProvider implements GuiThemeProvider {

    private static final String PREFIX = "gui.style6.";

    @Override
    public List<GuiTheme> provideThemes() {
        GuiOverlayRenderer overlays = new MenuOverlays(new Style6Paint(), null);
        return List.of(new GuiTheme() {
            @Override
            public String id() {
                return "style6";
            }

            @Override
            public boolean supportsDesign() {
                return true;
            }

            @Override
            public String nameKey() {
                return "style.gui.style6.name";
            }

            @Override
            public String descriptionKey() {
                return "style.gui.style6.desc";
            }

            @Override
            public Screen createScreen(GuiThemeContext context) {
                return new DockMenuScreen(context, new Style6Paint(), PREFIX);
            }

            @Override
            public boolean supportsKeysScreen() {
                return true;
            }

            @Override
            public Screen createKeysScreen(GuiThemeContext context, Screen parent) {
                return new KeysScreen(context, new Style6Paint(), PREFIX, parent);
            }

            @Override
            public GuiOverlayRenderer overlays() {
                return overlays;
            }
        });
    }
}
