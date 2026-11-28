package dev.kuruma.api.client;

import net.minecraft.client.gui.GuiGraphics;

/**
 * Things drawn over the in-game HUD, after the client's HUD elements, while the HUD is shown:
 * transient pickers a feature opens on a key, not elements with a place of their own. Client thread.
 */
public interface HudOverlays {

    @FunctionalInterface
    interface Overlay {

        void render(GuiGraphics graphics);
    }

    void add(Overlay overlay);

    void remove(Overlay overlay);

    /** Called by the hooks module after the HUD is drawn. */
    void render(GuiGraphics graphics);
}
