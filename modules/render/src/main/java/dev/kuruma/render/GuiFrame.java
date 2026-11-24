package dev.kuruma.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;

/**
 * The element pools of the GUI frame being built.
 *
 * <p>This is render-thread state that belongs to the frame, not to a module: whoever draws through
 * {@link Draw} borrows elements from here, and the frame reset hands them all back. It is static
 * because the frame itself is - vanilla has exactly one GUI render state.
 */
public final class GuiFrame {

    static final ElementPool<ShapeElement> SHAPES =
        new ElementPool<>("shape", ShapeElement::new, ShapeElement[]::new);
    static final ElementPool<TexturedElement> TEXTURED =
        new ElementPool<>("textured", TexturedElement::new, TexturedElement[]::new);
    static final ElementPool<SystemRectElement> SYSTEM_RECTS =
        new ElementPool<>("system rect", SystemRectElement::new, SystemRectElement[]::new);
    static final ElementPool<SystemTextElement> SYSTEM_TEXTS =
        new ElementPool<>("system text", SystemTextElement::new, SystemTextElement[]::new);

    static final ElementPool<RainRectElement> RAIN_RECTS =
        new ElementPool<>("rain rect", RainRectElement::new, RainRectElement[]::new);

    private GuiFrame() {
    }

    /**
     * Returns every element to its pool. The hooks module calls this right after vanilla resets the
     * GUI render state, when no element of the finished frame is referenced any more.
     */
    public static void reset() {
        RenderSystem.assertOnRenderThread();
        SHAPES.reset();
        TEXTURED.reset();
        SYSTEM_RECTS.reset();
        SYSTEM_TEXTS.reset();
        RAIN_RECTS.reset();
        RainLook.frameFinished();
        GlassBackdrop.frameFinished();
        Fonts.frameFinished();
    }

    /** The scissor rectangle in effect for {@code graphics}, or {@code null} when nothing clips. */
    static ScreenRectangle scissor(GuiGraphics graphics) {
        return graphics.scissorStack.peek();
    }

    /** Hands a finished element to the frame. */
    static void submit(GuiGraphics graphics, ShapeElement element) {
        graphics.guiRenderState.submitGuiElement(element);
    }

    /** Hands a finished element to the frame. */
    static void submit(GuiGraphics graphics, net.minecraft.client.gui.render.state.GuiElementRenderState element) {
        graphics.guiRenderState.submitGuiElement(element);
    }

    /** Hands a finished element to the frame. */
    static void submit(GuiGraphics graphics, TexturedElement element) {
        graphics.guiRenderState.submitGuiElement(element);
    }
}
