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
    static final ElementPool<Style4RectElement> STYLE4_RECTS =
        new ElementPool<>("style4 rect", Style4RectElement::new, Style4RectElement[]::new);
    static final ElementPool<Style4TextElement> STYLE4_TEXTS =
        new ElementPool<>("style4 text", Style4TextElement::new, Style4TextElement[]::new);

    static final ElementPool<Style7RectElement> STYLE7_RECTS =
        new ElementPool<>("style7 rect", Style7RectElement::new, Style7RectElement[]::new);
    static final ElementPool<Style6Ring.Element> STYLE6_RINGS =
        new ElementPool<>("style6 ring", Style6Ring.Element::new, Style6Ring.Element[]::new);
    static final ElementPool<Style6Effects.Element> STYLE6_EFFECTS =
        new ElementPool<>("style6 effect", Style6Effects.Element::new, Style6Effects.Element[]::new);
    static final ElementPool<HudBlur.Element> STYLE6_BLURS =
        new ElementPool<>("style6 blur", HudBlur.Element::new, HudBlur.Element[]::new);
    static final ElementPool<WheelElement> WHEEL =
        new ElementPool<>("wheel", WheelElement::new, WheelElement[]::new);

    private GuiFrame() {
    }

    /**
     * Returns every element to its pool. The hooks module calls this right after vanilla resets the
     * GUI render state, when no element of the finished frame is referenced any more.
     */
    public static void reset() {
        RenderSystem.assertOnRenderThread();
        SHAPES.reset();
        WHEEL.reset();
        TEXTURED.reset();
        STYLE4_RECTS.reset();
        STYLE4_TEXTS.reset();
        STYLE7_RECTS.reset();
        STYLE6_RINGS.reset();
        STYLE6_EFFECTS.reset();
        STYLE6_BLURS.reset();
        HudBlur.release();
        Style7Look.frameFinished();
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
