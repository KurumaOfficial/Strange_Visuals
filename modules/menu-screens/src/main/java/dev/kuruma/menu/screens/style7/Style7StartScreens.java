package dev.kuruma.menu.screens.style7;

import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.api.start.StartScreenStyle;
import net.minecraft.client.gui.screens.Screen;

/**
 * Style 7's start screens (ADR-0213): its main menu. The reference has no pause menu and no leave
 * question of its own, so vanilla's are kept.
 */
public final class Style7StartScreens implements StartScreenStyle {

    @Override
    public String id() {
        return Style7TitleScreen.STYLE;
    }

    @Override
    public String nameKey() {
        return "style.start.style7.name";
    }

    @Override
    public Screen titleScreen(StartScreenContext context) {
        return new Style7TitleScreen(context);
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
