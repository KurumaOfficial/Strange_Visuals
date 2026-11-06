package dev.kuruma.hooks;

import dev.kuruma.api.render.GuiRenderBridge;
import dev.kuruma.hooks.mixin.GuiGraphicsAccessor;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.state.GuiElementRenderState;

/**
 * Hooks-side implementation of the GUI render bridge.
 */
public final class GuiRenderBridgeImpl implements GuiRenderBridge {
    @Override
    public void submit(GuiGraphics graphics, GuiElementRenderState state) {
        ((GuiGraphicsAccessor) graphics).kuruma$getGuiRenderState().submitGuiElement(state);
    }

    @Override
    public ScreenRectangle currentScissor(GuiGraphics graphics) {
        if (graphics.scissorStack == null) {
            return null;
        }
        return graphics.scissorStack.peek();
    }
}
