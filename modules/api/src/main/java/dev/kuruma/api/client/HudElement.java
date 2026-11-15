package dev.kuruma.api.client;

import net.minecraft.client.gui.GuiGraphics;

/** One element drawn over the world. Client thread, once per frame, no allocation. */
public interface HudElement {

    String id();

    void render(GuiGraphics graphics);
}
