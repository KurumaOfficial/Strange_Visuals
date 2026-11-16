package dev.kuruma.api.hud;

import net.minecraft.client.gui.GuiGraphics;

/**
 * The HUD as vanilla drives it: drawing each frame and editing the layout in the chat screen.
 * Implemented by the core and called only by the hooks module, on the client thread.
 */
public interface HudSurface {

    /** Draws every shown element; called after vanilla's own HUD unless the HUD is hidden. */
    /** @param editing whether the layout editor (the chat screen) is open */
    void render(GuiGraphics graphics, boolean editing);

    /** Moves the dragged element and draws its guides; called while the chat screen is open. */
    void renderLayoutEditor(GuiGraphics graphics, int mouseX, int mouseY);

    /**
     * Starts dragging the element under the mouse.
     *
     * @return whether an element was grabbed and the chat screen must ignore the click
     */
    boolean grab(double mouseX, double mouseY, int button);

    /** Ends any drag, for example when the chat screen closes. */
    void release();
}
