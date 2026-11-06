package dev.kuruma.api.render;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.state.GuiElementRenderState;

/**
 * Bridge from the render module into the vanilla GUI render state.
 *
 * <p>Implemented by {@code kuruma-hooks} because accessing the GUI render state requires a narrow
 * Minecraft hook. Installed by {@code kuruma-core} through the {@code kuruma:gui_render_bridge}
 * entrypoint before any feature can render.</p>
 */
public interface GuiRenderBridge {
    /**
     * Submits a custom GUI element to the current GUI render state.
     *
     * @param graphics current GUI graphics
     * @param state    element state
     */
    void submit(GuiGraphics graphics, GuiElementRenderState state);

    /**
     * Returns the current GUI scissor rectangle.
     *
     * @param graphics current GUI graphics
     * @return scissor rectangle, or {@code null} when no scissor is active
     */
    ScreenRectangle currentScissor(GuiGraphics graphics);
}
