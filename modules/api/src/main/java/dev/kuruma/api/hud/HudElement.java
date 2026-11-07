package dev.kuruma.api.hud;

import net.minecraft.client.gui.GuiGraphics;

/**
 * A Kuruma HUD element rendered by the hooks-side Fabric HUD bridge.
 *
 * <p>Elements are registered through {@link HudRenderService} while their owning feature is
 * enabled. Implementations are client-thread confined. {@link #render(GuiGraphics, float)} is a
 * hot path: it must not allocate in the normal case and must not block on IO or the render thread.</p>
 */
public interface HudElement {
    /**
     * Returns the stable machine identifier of this element.
     *
     * <p>The identifier is used for HUD position persistence and diagnostics. It must not change
     * when a display name or localization changes.</p>
     *
     * @return non-blank stable identifier
     */
    String id();

    /**
     * Renders the element into the current HUD frame.
     *
     * @param graphics     GUI graphics for the current frame
     * @param partialTick  game-time partial tick in {@code [0, 1)}
     */
    void render(GuiGraphics graphics, float partialTick);
}
