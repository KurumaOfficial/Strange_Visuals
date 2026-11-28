package dev.kuruma.menu.screens.style5;

import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.api.start.StartScreenStyle;
import net.minecraft.client.gui.screens.Screen;

/** Style 5's start screens (ADR-0188): its main menu over the tower art, its framed pause menu and leave question. */
public final class Style5StartScreens implements StartScreenStyle {

    @Override
    public String id() {
        return "style5";
    }

    @Override
    public String nameKey() {
        return "style.start.style5.name";
    }

    @Override
    public Screen titleScreen(StartScreenContext context) {
        return new Style5TitleScreen(context);
    }

    @Override
    public Screen pauseScreen(StartScreenContext context) {
        return new Style5PauseScreen(context);
    }

    @Override
    public Screen leaveScreen(StartScreenContext context, Screen back, Runnable leave) {
        return new Style5LeaveScreen(context, back, leave);
    }
}
