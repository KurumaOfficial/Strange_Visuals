package dev.kuruma.api.render;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2f;

/**
 * The access to the vanilla GUI render state that the render module cannot reach on its own.
 *
 * <p>Everything a GUI element needs at submission time lives in {@link GuiGraphics}: the current 2D
 * pose, the scissor rectangle and the list the element is handed to. All three are internal to
 * vanilla, so {@code hooks} widens them and implements this contract while {@code render} only draws.
 *
 * <p>The bridge holds no state: the graphics of the frame is passed with every call, so one instance
 * serves every screen and every frame.
 */
public interface GuiRenderBridge {
    /** Fabric entrypoint that supplies the bridge implementation. */
    String ENTRYPOINT = "kuruma:gui_render_bridge";

    /** Hands a finished element to the render state of the frame. */
    void submit(GuiGraphics graphics, GuiElementRenderState element);

    /** The scissor rectangle in effect, or {@code null} when nothing is clipped. */
    ScreenRectangle scissor(GuiGraphics graphics);

    /** Copies the 2D pose of the frame into {@code destination}. */
    void pose(GuiGraphics graphics, Matrix3x2f destination);
}
