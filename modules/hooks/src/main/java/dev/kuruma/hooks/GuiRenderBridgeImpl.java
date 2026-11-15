package dev.kuruma.hooks;

import dev.kuruma.api.render.GuiRenderBridge;
import dev.kuruma.hooks.mixin.GuiGraphicsAccessor;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

/**
 * Hooks-side implementation of {@link GuiRenderBridge}.
 *
 * <p>The implementation is deliberately stateless: the current frame's {@link GuiGraphics} is passed
 * with every call, so a single instance serves every screen and every frame. All access to vanilla
 * internals goes through the narrow access widener and the {@link GuiGraphicsAccessor} mixin.</p>
 */
public final class GuiRenderBridgeImpl implements GuiRenderBridge {

    @Override
    public void submit(GuiGraphics graphics, GuiElementRenderState element) {
        ((GuiGraphicsAccessor) graphics).kuruma$getGuiRenderState().submitGuiElement(element);
    }

    @Override
    public ScreenRectangle scissor(GuiGraphics graphics) {
        if (graphics.scissorStack == null) {
            return null;
        }
        return graphics.scissorStack.peek();
    }

    @Override
    public void pose(GuiGraphics graphics, Matrix3x2f destination) {
        Matrix3x2fc pose = graphics.pose();
        destination.set(pose.m00(), pose.m01(), pose.m10(), pose.m11(), pose.m20(), pose.m21());
    }
}
