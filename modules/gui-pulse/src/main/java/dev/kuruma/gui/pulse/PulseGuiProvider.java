package dev.kuruma.gui.pulse;

import dev.kuruma.api.gui.GuiOverlayRenderer;
import dev.kuruma.api.gui.GuiTheme;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.GuiThemeProvider;
import dev.kuruma.render.menu.DockMenuScreen;
import dev.kuruma.render.menu.MenuOverlays;
import java.util.List;
import net.minecraft.client.gui.screens.Screen;

/** Registers Pulse Visuals' click menu, the dock layout, and its overlays. */
public final class PulseGuiProvider implements GuiThemeProvider {

    private static final String PREFIX = "gui.pulse.";

    @Override
    public List<GuiTheme> provideThemes() {
        GuiOverlayRenderer overlays = new MenuOverlays(new PulsePaint(), null);
        return List.of(new GuiTheme() {
            @Override
            public String id() {
                return "pulse";
            }

            @Override
            public boolean supportsDesign() {
                return true;
            }

            @Override
            public String nameKey() {
                return "style.gui.pulse.name";
            }

            @Override
            public String descriptionKey() {
                return "style.gui.pulse.desc";
            }

            @Override
            public Screen createScreen(GuiThemeContext context) {
                return new DockMenuScreen(context, new PulsePaint(), PREFIX);
            }

            @Override
            public GuiOverlayRenderer overlays() {
                return overlays;
            }
        });
    }
}
