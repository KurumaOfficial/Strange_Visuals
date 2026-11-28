package dev.kuruma.menu.screens.style6;

import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.api.start.StartScreenStyle;
import net.minecraft.client.gui.screens.Screen;

/** Style 6's start screens (ADR-0172): its main menu with moving backgrounds, pause menu and leave question. */
public final class Style6StartScreens implements StartScreenStyle {

    @Override
    public String id() {
        return "style6";
    }

    @Override
    public String nameKey() {
        return "style.start.style6.name";
    }

    @Override
    public Screen titleScreen(StartScreenContext context) {
        return new Style6TitleScreen(context);
    }

    @Override
    public Screen pauseScreen(StartScreenContext context) {
        return new Style6PauseScreen(context);
    }

    @Override
    public Screen leaveScreen(StartScreenContext context, Screen back, Runnable leave) {
        return new Style6LeaveScreen(context, back, leave);
    }
}
