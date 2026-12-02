package dev.kuruma.hooks;

import dev.kuruma.api.start.StartScreens;
import dev.kuruma.api.start.StartStatus;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;

/** What the three status screen mixins share: the chosen style's status picture, then the screen's own widgets (ADR-0289). */
public final class StatusScreens {

    private StatusScreens() {
    }

    /**
     * Draws the chosen style's status screen over the backdrop and then the widgets of {@code screen}.
     *
     * @return whether the style drew it; when not, the screen draws itself as vanilla does
     */
    public static boolean paint(Screen screen, GuiGraphics graphics, int mouseX, int mouseY, float partialTick, Component title,
                         Component detail, float progress) {
        StartScreens start = RuntimeBridge.startScreens();
        if (start == null || !start.paintsStatus(screen)) {
            return false;
        }
        start.renderStatus(graphics, screen.width, screen.height, new StartStatus(title, detail, progress, Util.getMillis()),
            partialTick);
        for (Renderable widget : ((dev.kuruma.hooks.mixin.ScreenAccessor) screen).kuruma$renderables()) {
            widget.render(graphics, mouseX, mouseY, partialTick);
        }
        return true;
    }
}
