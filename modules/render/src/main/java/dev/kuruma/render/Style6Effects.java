package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import org.joml.Vector2f;

/**
 * Two effects of style 6's panels, as its 2.0 reference draws them (shaders {@code style6_checker}
 * and {@code style6_shine}): the checkerboard under the alpha track of the colour picker, and the
 * shine that runs over a card. Both are rounded boxes whose edges and cells are measured in screen
 * pixels, so they stay sharp at any scale. One quad each; every parameter rides on its vertices
 * (ADR-0255).
 */
public final class Style6Effects {

    /** Sizes and radii are stored in 1/64 GUI unit. */
    static final float SIZE_STEPS = 64;
    /** The quad reaches one unit past the box so that the smoothed edge is not cut. */
    private static final float MARGIN = 1;
    /** The shine's band spans this much of its gradient line on either side of its middle. */
    public static final float HALF_BAND = 0.15f;

    private Style6Effects() {
    }

    /**
     * The checkerboard of a rounded box: cells of {@code cell} GUI units counted from the bottom left corner,
     * {@code first} where the sum of the cell's column and row is even and {@code second} where it is odd.
     * The colours carry their own alpha.
     */
    public static void checkerboard(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                                    float cell, int first, int second) {
        if (width <= 0 || height <= 0 || (first >>> 24) == 0 && (second >>> 24) == 0) {
            return;
        }
        Element element = GuiFrame.STYLE6_EFFECTS.next();
        if (element.set(graphics.pose(), GuiFrame.scissor(graphics), GuiPipelines.STYLE6_CHECKER, x, y, width, height,
            radius, cell, first, second & 0xFFFFFF, (second >>> 24) & 0xFF, 0, 0, 0, 0)) {
            GuiFrame.submit(graphics, element);
        }
    }

    /**
     * The running shine over a rounded box: a band at 135 degrees, transparent at its edges and
     * {@code color} at its middle.
     *
     * @param thickness 0 shines over the whole box; above 0 only along its border, that thick
     * @param travel how far the band has run, from 0 (before the box, nothing to see) to 1 (behind it)
     * @param color the band's colour, with the alpha it has at its brightest
     */
    public static void shine(GuiGraphics graphics, float x, float y, float width, float height, float radius,
                             float thickness, float travel, int color) {
        if (width <= 0 || height <= 0 || (color >>> 24) == 0 || travel <= 0 || travel >= 1) {
            return;
        }
        float line = (width + height) * 0.70710678f;
        float reach = 0.5f + HALF_BAND + 0.02f;
        float shift = (2 * travel - 1) * reach * line;
        Element element = GuiFrame.STYLE6_EFFECTS.next();
        if (element.set(graphics.pose(), GuiFrame.scissor(graphics), GuiPipelines.STYLE6_SHINE, x, y, width, height,
            radius, thickness, color, 0, 0, 0.5f - HALF_BAND, 0.5f, 0.5f + HALF_BAND, shift)) {
            GuiFrame.submit(graphics, element);
        }
    }

    /** The effect's quad in the GUI render state; pooled per frame, {@link #set} fills every field. */
    static final class Element implements GuiElementRenderState {

        private final Matrix3x2f pose = new Matrix3x2f();
        private final Vector2f point = new Vector2f();
        private RenderPipeline pipeline;
        private float x;
        private float y;
        private float width;
        private float height;
        private int size;
        private int params;
        private int color;
        private float secondRgb;
        private float stopStart;
        private float stopPeak;
        private float stopEnd;
        private float extra;
        private ScreenRectangle scissor;
        private ScreenRectangle bounds;

        /** The checkerboard gives the second colour and zeros for the shine's stops and shift; the shine the reverse. */
        boolean set(Matrix3x2fc pose, ScreenRectangle scissor, RenderPipeline pipeline, float x, float y, float width,
                    float height, float radius, float second, int color, int secondRgb, int secondAlpha,
                    float stopStart, float stopPeak, float stopEnd, float shift) {
            this.pose.set(pose);
            this.scissor = scissor;
            this.pipeline = pipeline;
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.size = steps(width) | steps(height) << 16;
            this.params = steps(radius) | steps(second) << 16;
            this.color = color;
            this.secondRgb = secondRgb;
            this.stopStart = stopStart;
            this.stopPeak = stopPeak;
            this.stopEnd = stopEnd;
            this.extra = pipeline == GuiPipelines.STYLE6_SHINE ? shift : secondAlpha;
            this.bounds = ElementBounds.of(this.pose, x - MARGIN, y - MARGIN, x + width + MARGIN, y + height + MARGIN,
                scissor, bounds);
            return bounds != null;
        }

        /** A size in steps of 1/64, as an unsigned 15-bit short. */
        static int steps(float value) {
            return Math.clamp(Math.round(value * SIZE_STEPS), 0, Short.MAX_VALUE);
        }

        @Override
        public void buildVertices(VertexConsumer consumer) {
            vertex(consumer, -MARGIN, -MARGIN);
            vertex(consumer, -MARGIN, height + MARGIN);
            vertex(consumer, width + MARGIN, height + MARGIN);
            vertex(consumer, width + MARGIN, -MARGIN);
        }

        /** The second colour's rgb rides in the depth, which the effects' vertex shader replaces with 0. */
        private void vertex(VertexConsumer consumer, float dx, float dy) {
            pose.transformPosition(x + dx, y + dy, point);
            consumer.addVertex(point.x, point.y, secondRgb)
                .setColor(color)
                .setUv(dx, dy)
                .setUv1(size & 0xFFFF, size >>> 16)
                .setUv2(params & 0xFFFF, params >>> 16)
                .setNormal(stopStart, stopPeak, stopEnd)
                .setLineWidth(extra);
        }

        @Override
        public RenderPipeline pipeline() {
            return pipeline;
        }

        @Override
        public TextureSetup textureSetup() {
            return TextureSetup.noTexture();
        }

        @Override
        public ScreenRectangle scissorArea() {
            return scissor;
        }

        @Override
        public ScreenRectangle bounds() {
            return bounds;
        }
    }
}
