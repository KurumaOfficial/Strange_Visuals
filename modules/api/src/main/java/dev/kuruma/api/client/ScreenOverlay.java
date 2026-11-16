package dev.kuruma.api.client;

import net.minecraft.client.gui.GuiGraphics;

/** Something drawn over every open screen, after the screen and its tooltip. Client thread. */
public interface ScreenOverlay {

    void render(GuiGraphics graphics, int mouseX, int mouseY);
}
