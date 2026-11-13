package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2fc;

import java.util.Arrays;
import java.util.Objects;

/**
 * GUI render state for several axis-aligned solid quads submitted as one render state.
 *
 * <p>Each quad keeps the vertex order and color of {@link GuiSolidRenderState}; the quads are
 * expected to share the pipeline, texture, pose and scissor. The state bounds are the union of the
 * raw quad rectangles, so conservative culling can never drop a visible quad. Used by the
 * crosshair outline/inner passes, which previously inserted eight render-tree elements per frame.
 * Vanilla already merges consecutive same-pipeline states into one draw, so the saving is the
 * per-state allocation, bounds and render-tree bookkeeping rather than a native draw call.</p>
 *
 * @param pipeline     solid pipeline
 * @param textureSetup texture setup, normally {@link TextureSetup#noTexture()}
 * @param pose         GUI pose shared by every quad
 * @param geometry     packed {@code x0, y0, x1, y1} per quad
 * @param colors       ARGB color per quad
 * @param count        valid quad count
 * @param x0           union left edge
 * @param y0           union top edge
 * @param x1           union right edge
 * @param y1           union bottom edge
 * @param scissorArea  active scissor rectangle, or {@code null}
 * @param bounds       precomputed transformed union bounds
 */
public record GuiSolidBatchRenderState(
    RenderPipeline pipeline,
    TextureSetup textureSetup,
    Matrix3x2fc pose,
    float[] geometry,
    int[] colors,
    int count,
    float x0,
    float y0,
    float x1,
    float y1,
    ScreenRectangle scissorArea,
    ScreenRectangle bounds
) implements GuiElementRenderState {
    /**
     * Validates required fields.
     */
    public GuiSolidBatchRenderState {
        Objects.requireNonNull(pipeline, "pipeline");
        Objects.requireNonNull(textureSetup, "textureSetup");
        Objects.requireNonNull(pose, "pose");
        Objects.requireNonNull(geometry, "geometry");
        Objects.requireNonNull(colors, "colors");
        Objects.requireNonNull(bounds, "bounds");
    }

    @Override
    public void buildVertices(VertexConsumer consumer) {
        for (int index = 0; index < count; index++) {
            int offset = index * 4;
            int color = colors[index];
            consumer.addVertexWith2DPose(pose, geometry[offset], geometry[offset + 1]).setColor(color);
            consumer.addVertexWith2DPose(pose, geometry[offset], geometry[offset + 3]).setColor(color);
            consumer.addVertexWith2DPose(pose, geometry[offset + 2], geometry[offset + 3]).setColor(color);
            consumer.addVertexWith2DPose(pose, geometry[offset + 2], geometry[offset + 1]).setColor(color);
        }
    }

    @Override
    public ScreenRectangle bounds() {
        return GuiBounds.resolve(bounds, pose, x0, y0, x1, y1);
    }

    /**
     * Builder for a shared-pose solid batch.
     */
    public static final class Builder {
        private final RenderPipeline pipeline;
        private final TextureSetup textureSetup;
        private final Matrix3x2fc pose;
        private final ScreenRectangle scissorArea;

        private float[] geometry;
        private int[] colors;
        private int count;
        private float minX = Float.POSITIVE_INFINITY;
        private float minY = Float.POSITIVE_INFINITY;
        private float maxX = Float.NEGATIVE_INFINITY;
        private float maxY = Float.NEGATIVE_INFINITY;

        /**
         * Creates a builder with room for the expected quad count.
         *
         * @param pipeline      solid pipeline
         * @param textureSetup  texture setup
         * @param pose          shared GUI pose
         * @param scissorArea   active scissor rectangle
         * @param expectedQuads expected upper bound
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
        }

        /**
         * Appends a solid quad by edge coordinates. Degenerate rectangles are ignored.
         *
         * @param x0    left edge
         * @param y0    top edge
         * @param x1    right edge
         * @param y1    bottom edge
         * @param color ARGB color
         */
        public void add(float x0, float y0, float x1, float y1, int color) {
            if (x1 <= x0 || y1 <= y0) {
                return;
            }
            ensureCapacity(count + 1);
            int offset = count * 4;
            geometry[offset] = x0;
            geometry[offset + 1] = y0;
            geometry[offset + 2] = x1;
            geometry[offset + 3] = y1;
            colors[count] = color;
            count++;
            minX = Math.min(minX, x0);
            minY = Math.min(minY, y0);
            maxX = Math.max(maxX, x1);
            maxY = Math.max(maxY, y1);
        }

        /**
         * Appends a solid quad by position and size.
         *
         * @param x      left edge
         * @param y      top edge
         * @param width  width in GUI pixels
         * @param height height in GUI pixels
         * @param color  ARGB color
         */
        public void addRect(float x, float y, float width, float height, int color) {
            if (width <= 0.0f || height <= 0.0f) {
                return;
            }
            add(x, y, x + width, y + height, color);
        }

        /**
         * Returns whether no quad has been appended.
         *
         * @return {@code true} when the batch is empty
         */
        public boolean isEmpty() {
            return count == 0;
        }

        /**
         * Builds the state.
         *
         * @return state, or {@code null} when no quad was added
         */
        public GuiSolidBatchRenderState build() {
            if (count == 0) {
                return null;
            }
            ScreenRectangle bounds = GuiBounds.compute(pose, minX, minY, maxX, maxY);
            return new GuiSolidBatchRenderState(
                pipeline,
                textureSetup,
                pose,
                geometry,
                colors,
                count,
                minX,
                minY,
                maxX,
                maxY,
                scissorArea,
                bounds
            );
        }

        private void ensureCapacity(int needed) {
            if (needed * 4 <= geometry.length) {
                return;
            }
            int capacity = Math.max(needed, colors.length * 2);
            geometry = Arrays.copyOf(geometry, capacity * 4);
            colors = Arrays.copyOf(colors, capacity);
        }
    }
}
