package dev.kuruma.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import org.joml.Matrix3x2f;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class SdfOutlineRectangleRenderStateTest {
    @Test
    void buildsBorderRingVertices() {
        SdfOutlineRectangleRenderState state = new SdfOutlineRectangleRenderState(
            Pipelines.SDF_PANEL,
            TextureSetup.noTexture(),
            new Matrix3x2f(),
            10.0f,
            20.0f,
            110.0f,
            36.0f,
            0xFF3A3A42,
            3,
            SdfCorners.ALL,
            2.0f,
            null
        );
        RecordingVertexConsumer consumer = new RecordingVertexConsumer();

        state.buildVertices(consumer);

        assertEquals(4, consumer.vertices);
        assertEquals(0xFF3A3A42, consumer.color);
        assertEquals(100, consumer.width);
        assertEquals(16, consumer.height);
        assertEquals(48, consumer.radiusFixed);
        assertEquals(-32, consumer.thicknessFixed);
        assertSame(Pipelines.SDF_PANEL, state.pipeline());
    }

    @Test
    void legacyOutlineKeepsPositivePacking() {
        SdfOutlineRectangleRenderState state = new SdfOutlineRectangleRenderState(
            Pipelines.SDF_OUTLINE,
            TextureSetup.noTexture(),
            new Matrix3x2f(),
            10.0f,
            20.0f,
            110.0f,
            36.0f,
            0xFF3A3A42,
            3,
            SdfCorners.ALL,
            2.0f,
            null
        );
        RecordingVertexConsumer consumer = new RecordingVertexConsumer();

        state.buildVertices(consumer);

        assertEquals(32, consumer.thicknessFixed);
    }

    @Test
    void boundsRoundOutwardToWholePixels() {
        SdfOutlineRectangleRenderState state = new SdfOutlineRectangleRenderState(
            Pipelines.SDF_PANEL,
            TextureSetup.noTexture(),
            new Matrix3x2f(),
            10.5f,
            20.25f,
            110.5f,
            60.75f,
            0xFFFFFFFF,
            3,
            SdfCorners.ALL,
            2.0f,
            null
        );

        ScreenRectangle bounds = state.bounds();

        assertEquals(10, bounds.left());
        assertEquals(20, bounds.top());
        assertEquals(101, bounds.width());
        assertEquals(41, bounds.height());
    }

    private static final class RecordingVertexConsumer implements VertexConsumer {
        int vertices;
        int color;
        int width;
        int height;
        int radiusFixed;
        int thicknessFixed;

        @Override
        public VertexConsumer addVertex(float x, float y, float z) {
            vertices++;
            return this;
        }

        @Override
        public VertexConsumer setColor(int red, int green, int blue, int alpha) {
            return this;
        }

        @Override
        public VertexConsumer setColor(int argb) {
            color = argb;
            return this;
        }

        @Override
        public VertexConsumer setUv(float u, float v) {
            return this;
        }

        @Override
        public VertexConsumer setUv1(int u, int v) {
            width = u;
            height = v;
            return this;
        }

        @Override
        public VertexConsumer setUv2(int u, int v) {
            radiusFixed = u;
            thicknessFixed = v;
            return this;
        }

        @Override
        public VertexConsumer setNormal(float x, float y, float z) {
            return this;
        }

        @Override
        public VertexConsumer setLineWidth(float width) {
            return this;
        }
    }
}
