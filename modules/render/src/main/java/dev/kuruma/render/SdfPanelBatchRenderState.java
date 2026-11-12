package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import net.minecraft.util.Mth;
import org.joml.Matrix3x2fc;

import java.util.Objects;

/**
 * GUI render state that batches many fill and ring quads of the unified SDF panel pipeline.
 *
 * <p>Every quad is appended in submission order, so merging several panel states into one draw
 * preserves the exact vertex sequence (fill, ring, fill, ring, ...). The sign of the packed thickness
 * selects the fill or ring branch in {@code kuruma:core/sdf_panel}. The state computes the union of
 * the per-quad screen bounds once, so late elements still sort above the batch.</p>
 */
public final class SdfPanelBatchRenderState implements GuiElementRenderState {
    private static final float FIXED_POINT = 16.0f;

    private final RenderPipeline pipeline;
    private final TextureSetup textureSetup;
    private final Matrix3x2fc pose;
    private final ScreenRectangle scissorArea;
    private final ScreenRectangle bounds;
    private final float[] geometry;
    private final int[] colors;
    private final int[] radii;
    private final int[] modes;
    private final int count;

    private SdfPanelBatchRenderState(
        RenderPipeline pipeline,
        TextureSetup textureSetup,
        Matrix3x2fc pose,
        ScreenRectangle scissorArea,
        ScreenRectangle bounds,
        float[] geometry,
        int[] colors,
        int[] radii,
        int[] modes,
        int count
    ) {
        this.pipeline = pipeline;
        this.textureSetup = textureSetup;
        this.pose = pose;
        this.scissorArea = scissorArea;
        this.bounds = bounds;
        this.geometry = geometry;
        this.colors = colors;
        this.radii = radii;
        this.modes = modes;
        this.count = count;
    }

    @Override
    public void buildVertices(VertexConsumer consumer) {
        for (int index = 0; index < count; index++) {
            int base = index * 4;
            float x0 = geometry[base];
            float y0 = geometry[base + 1];
            float x1 = geometry[base + 2];
            float y1 = geometry[base + 3];
            int color = colors[index];
            int radiusFixed = radii[index];
            int mode = modes[index];
            int width = Math.round(x1 - x0);
            int height = Math.round(y1 - y0);

            vertex(consumer, x0, y0, 0.0f, 0.0f, width, height, radiusFixed, mode, color);
            vertex(consumer, x0, y1, 0.0f, 1.0f, width, height, radiusFixed, mode, color);
            vertex(consumer, x1, y1, 1.0f, 1.0f, width, height, radiusFixed, mode, color);
            vertex(consumer, x1, y0, 1.0f, 0.0f, width, height, radiusFixed, mode, color);
        }
    }

    @Override
    public ScreenRectangle bounds() {
        return bounds;
    }

    @Override
    public RenderPipeline pipeline() {
        return pipeline;
    }

    @Override
    public TextureSetup textureSetup() {
        return textureSetup;
    }

    @Override
    public ScreenRectangle scissorArea() {
        return scissorArea;
    }

    private void vertex(
        VertexConsumer consumer,
        float x,
        float y,
        float u,
        float v,
        int width,
        int height,
        int radiusFixed,
        int mode,
        int color
    ) {
        consumer.addVertexWith2DPose(pose, x, y)
            .setColor(color)
            .setUv(u, v)
            .setUv1(width, height)
            .setUv2(radiusFixed, mode);
    }

    /**
     * Accumulates fill and ring quads and computes their union bounds.
     */
    public static final class Builder {
        private final RenderPipeline pipeline;
        private final TextureSetup textureSetup;
        private final Matrix3x2fc pose;
        private final ScreenRectangle scissorArea;
        private final int[] quadBounds = new int[4];

        private float[] geometry;
        private int[] colors;
        private int[] radii;
        private int[] modes;
        private int count;
        private int minX = Integer.MAX_VALUE;
        private int minY = Integer.MAX_VALUE;
        private int maxX = Integer.MIN_VALUE;
        private int maxY = Integer.MIN_VALUE;

        /**
         * Creates a batch for one GUI pose and scissor.
         *
         * @param pipeline     unified SDF panel pipeline
         * @param textureSetup texture setup, normally {@link TextureSetup#noTexture()}
         * @param pose         GUI pose shared by every quad
         * @param scissorArea  active scissor rectangle, or {@code null}
         */
        public Builder(
            RenderPipeline pipeline,
            TextureSetup textureSetup,
            Matrix3x2fc pose,
            ScreenRectangle scissorArea
        ) {
            this(pipeline, textureSetup, pose, scissorArea, 4);
        }

        /**
         * Creates a batch with room for an expected number of quads.
         *
         * <p>Callers that already know the upper bound avoid repeated array growth and the
         * associated garbage on every frame.</p>
         *
         * @param pipeline      unified SDF panel pipeline
         * @param textureSetup  texture setup, normally {@link TextureSetup#noTexture()}
         * @param pose          GUI pose shared by every quad
         * @param scissorArea   active scissor rectangle, or {@code null}
         * @param expectedQuads expected upper bound, clamped to at least one
         */
        public Builder(
            RenderPipeline pipeline,
            TextureSetup textureSetup,
            Matrix3x2fc pose,
            ScreenRectangle scissorArea,
            int expectedQuads
        ) {
            this.pipeline = Objects.requireNonNull(pipeline, "pipeline");
            this.textureSetup = Objects.requireNonNull(textureSetup, "textureSetup");
            this.pose = Objects.requireNonNull(pose, "pose");
            this.scissorArea = scissorArea;
            int capacity = Math.max(1, expectedQuads);
            this.geometry = new float[capacity * 4];
            this.colors = new int[capacity];
            this.radii = new int[capacity];
            this.modes = new int[capacity];
        }

        /**
         * Appends a filled rounded rectangle.
         *
         * @param x0       left edge
         * @param y0       top edge
         * @param x1       right edge
         * @param y1       bottom edge
         * @param color    ARGB color
         * @param radius   corner radius in GUI pixels
         * @param cornerMask rounded-corner bit mask
         * @param softness edge softness in GUI pixels
         */
        public void addFill(
            float x0,
            float y0,
            float x1,
            float y1,
            int color,
            int radius,
            int cornerMask,
            float softness
        ) {
            add(x0, y0, x1, y1, color, radius, cornerMask, Math.round(softness * FIXED_POINT));
        }

        /**
         * Appends a rounded border ring.
         *
         * @param x0        left edge
         * @param y0        top edge
         * @param x1        right edge
         * @param y1        bottom edge
         * @param color     ARGB color
         * @param radius    corner radius in GUI pixels
         * @param cornerMask rounded-corner bit mask
         * @param thickness border thickness in GUI pixels
         */
        public void addRing(
            float x0,
            float y0,
            float x1,
            float y1,
            int color,
            int radius,
            int cornerMask,
            float thickness
        ) {
            add(
                x0,
                y0,
                x1,
                y1,
                color,
                radius,
                cornerMask,
                -Math.round(Math.max(thickness, 0.5f) * FIXED_POINT)
            );
        }

        private void add(
            float x0,
            float y0,
            float x1,
            float y1,
            int color,
            int radius,
            int cornerMask,
            int mode
        ) {
            if (x1 <= x0 || y1 <= y0) {
                return;
            }
            int index = count;
            if (index * 4 + 4 > geometry.length) {
                int next = Math.max(8, index * 2);
                geometry = java.util.Arrays.copyOf(geometry, next * 4);
                colors = java.util.Arrays.copyOf(colors, next);
                radii = java.util.Arrays.copyOf(radii, next);
                modes = java.util.Arrays.copyOf(modes, next);
            }
            int base = index * 4;
            geometry[base] = x0;
            geometry[base + 1] = y0;
            geometry[base + 2] = x1;
            geometry[base + 3] = y1;
            colors[index] = color;
            radii[index] = SdfCorners.pack(radius, cornerMask);
            modes[index] = mode;
            count++;

            int left = Mth.floor(x0);
            int top = Mth.floor(y0);
            int right = Mth.ceil(x1);
            int bottom = Mth.ceil(y1);
            float x00 = pose.m00() * left + pose.m10() * top + pose.m20();
            float y00 = pose.m01() * left + pose.m11() * top + pose.m21();
            float x10 = pose.m00() * right + pose.m10() * top + pose.m20();
            float y10 = pose.m01() * right + pose.m11() * top + pose.m21();
            float x01 = pose.m00() * left + pose.m10() * bottom + pose.m20();
            float y01 = pose.m01() * left + pose.m11() * bottom + pose.m21();
            float x11 = pose.m00() * right + pose.m10() * bottom + pose.m20();
            float y11 = pose.m01() * right + pose.m11() * bottom + pose.m21();
            float minXf = Math.min(Math.min(x00, x10), Math.min(x01, x11));
            float maxXf = Math.max(Math.max(x00, x10), Math.max(x01, x11));
            float minYf = Math.min(Math.min(y00, y10), Math.min(y01, y11));
            float maxYf = Math.max(Math.max(y00, y10), Math.max(y01, y11));
            int quadLeft = Mth.floor(minXf);
            int quadTop = Mth.floor(minYf);
            int quadRight = quadLeft + Mth.ceil(maxXf - minXf);
            int quadBottom = quadTop + Mth.ceil(maxYf - minYf);
            minX = Math.min(minX, quadLeft);
            minY = Math.min(minY, quadTop);
            maxX = Math.max(maxX, quadRight);
            maxY = Math.max(maxY, quadBottom);
        }

        /**
         * Returns whether any quad was added.
         *
         * @return {@code true} when the batch is non-empty
         */
        public boolean isEmpty() {
            return count == 0;
        }

        /**
         * Creates the immutable render state.
         *
         * @return batch state, or {@code null} when no quad was added
         */
        public SdfPanelBatchRenderState build() {
            if (count == 0) {
                return null;
            }
            return new SdfPanelBatchRenderState(
                pipeline,
                textureSetup,
                pose,
                scissorArea,
                new ScreenRectangle(minX, minY, maxX - minX, maxY - minY),
                geometry,
                colors,
                radii,
                modes,
                count
            );
        }
    }
}
