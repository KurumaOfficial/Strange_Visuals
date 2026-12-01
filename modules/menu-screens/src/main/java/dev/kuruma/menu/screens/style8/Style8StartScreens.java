package dev.kuruma.menu.screens.style8;

import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.api.start.StartScreenStyle;
import net.minecraft.client.gui.screens.Screen;

/**
 * Style 8's start screens (ADR-0220): its main menu on a shader background. Its pause menu is vanilla's
 * with the feedback and bug report buttons taken out (a hook in the pause screen, which asks which
 * style is chosen), and it has no leave question of its own, so vanilla's is kept.
 */
public final class Style8StartScreens implements StartScreenStyle {

    @Override
    public String id() {
        return Style8TitleScreen.STYLE;
    }

    @Override
    public String nameKey() {
        return "style.start.style8.name";
    }

    @Override
    public Screen titleScreen(StartScreenContext context) {
        return new Style8TitleScreen(context);
    }

    @Override
    public Screen pauseScreen(StartScreenContext context) {
        return null;
    }

    @Override
    public Screen leaveScreen(StartScreenContext context, Screen back, Runnable leave) {
        return null;
    }
}
