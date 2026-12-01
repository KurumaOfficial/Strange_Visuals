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
 * Style 6's progress ring around an item icon, as its 2.0 reference draws it (shader
 * {@code style6_progress_ring}): a level rising inside the circle, the track, a soft glow under the
 * arc, the arc clockwise from the top with rounded ends, darker at its tail and lit at its head, and
 * a flash that spreads and fades when the progress completes. All of it is measured in screen pixels,
 * so its edges stay sharp at any scale. One quad; every parameter rides on its vertices, so rings of
 * any look share one draw call.
 */
public final class Style6Ring {

    /** Both waves of the level repeat after this many seconds: 3.2 and 2.1 times it are whole turns. */
    static final double WAVE_PERIOD = 20 * Math.PI;
    /** Radius and thickness are stored in 1/64 GUI unit. */
    static final float SIZE_STEPS = 64;
    /** Progress and flash are stored in 1/32767. */
    static final float AMOUNT_STEPS = 32767;
    /** Time is stored in 1/1024 s. */
    static final int TIME_STEPS = 1024;

    private Style6Ring() {
    }

    /**
     * Draws the ring centred on ({@code cx}, {@code cy}).
     *
     * @param radius radius of the ring's middle line, GUI units
     * @param thickness width of the ring, GUI units
     * @param progress how far the arc goes round, 0..1
     * @param flash the completion flash: 0 none, otherwise how far it has spread, up to 1
     * @param seconds the time, for the ripple of the level
     * @param color the arc's colour; its alpha is ignored
     * @param track the track's colour, with its alpha
     * @param opacity the opacity of the whole ring
     */
    public static void draw(GuiGraphics graphics, float cx, float cy, float radius, float thickness, float progress,
                            float flash, double seconds, int color, int track, float opacity) {
        if (opacity <= 0 || radius <= 0 || thickness <= 0) {
            return;
        }
        Element element = GuiFrame.STYLE6_RINGS.next();
        if (element.set(graphics.pose(), GuiFrame.scissor(graphics), cx, cy, radius, thickness, progress, flash,
            timeAndOpacity(seconds, opacity), color, track)) {
            GuiFrame.submit(graphics, element);
        }
    }

    /** How far the ring's glow and flash reach beyond its middle line: four thicknesses and a unit. */
    static float reach(float radius, float thickness) {
        return radius + 4 * thickness + 1;
    }

    /**
     * Time in 1/1024 s within the waves' period, times 256, plus the opacity in 255ths: at most
     * 16 470 000, a whole number a float holds exactly.
     */
    static float timeAndOpacity(double seconds, float opacity) {
        double time = seconds % WAVE_PERIOD;
        if (time < 0) {
            time += WAVE_PERIOD;
        }
        long ticks = Math.min(Math.round(time * TIME_STEPS), (long) Math.floor(WAVE_PERIOD * TIME_STEPS));
        int alpha = Math.round(Math.clamp(opacity, 0, 1) * 255);
        return ticks * 256 + alpha;
    }

    /** The ring's quad in the GUI render state; pooled per frame, {@link #set} fills every field. */
    static final class Element implements GuiElementRenderState {

        private final Matrix3x2f pose = new Matrix3x2f();
        private final Vector2f point = new Vector2f();
        private float cx;
        private float cy;
        private float half;
        private int size;
        private int amount;
        private float timeAndOpacity;
        private int color;
        private float trackRgb;
        private ScreenRectangle scissor;
        private ScreenRectangle bounds;

        boolean set(Matrix3x2fc pose, ScreenRectangle scissor, float cx, float cy, float radius, float thickness,
                    float progress, float flash, float timeAndOpacity, int arc, int track) {
            this.pose.set(pose);
            this.scissor = scissor;
            this.cx = cx;
            this.cy = cy;
            this.half = reach(radius, thickness);
            this.size = steps(radius, SIZE_STEPS) | steps(thickness, SIZE_STEPS) << 16;
            this.amount = steps(Math.clamp(progress, 0, 1), AMOUNT_STEPS)
                | steps(Math.clamp(flash, 0, 1), AMOUNT_STEPS) << 16;
            this.timeAndOpacity = timeAndOpacity;
            this.color = arc & 0xFFFFFF | track & 0xFF000000;
            this.trackRgb = track & 0xFFFFFF;
            this.bounds = ElementBounds.of(this.pose, cx - half, cy - half, cx + half, cy + half, scissor, bounds);
            return bounds != null;
        }

        /** A value in steps of {@code 1 / per}, as an unsigned 15-bit short. */
        static int steps(float value, float per) {
            return Math.clamp(Math.round(value * per), 0, Short.MAX_VALUE);
        }

        @Override
        public void buildVertices(VertexConsumer consumer) {
            vertex(consumer, -half, -half);
            vertex(consumer, -half, half);
            vertex(consumer, half, half);
            vertex(consumer, half, -half);
        }

        /** The track's colour rides in the depth, which the ring's vertex shader replaces with 0. */
        private void vertex(VertexConsumer consumer, float dx, float dy) {
            pose.transformPosition(cx + dx, cy + dy, point);
            consumer.addVertex(point.x, point.y, trackRgb)
                .setColor(color)
                .setUv(dx, dy)
                .setUv1(size & 0xFFFF, size >>> 16)
                .setUv2(amount & 0xFFFF, amount >>> 16)
                .setNormal(0, 0, 0)
                .setLineWidth(timeAndOpacity);
        }

        @Override
        public RenderPipeline pipeline() {
            return GuiPipelines.STYLE6_RING;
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
