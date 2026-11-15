package dev.kuruma.api.client;

import net.minecraft.client.gui.GuiGraphics;

/** Where HUD elements are drawn from: hooks calls this once per frame, after the vanilla HUD. */
public interface HudRenderer {

    void add(HudElement element);

    void remove(HudElement element);

    void render(GuiGraphics graphics);
}
