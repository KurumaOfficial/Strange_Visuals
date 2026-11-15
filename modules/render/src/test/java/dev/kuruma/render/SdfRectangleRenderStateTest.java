package dev.kuruma.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import org.joml.Matrix3x2f;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class SdfRectangleRenderStateTest {
    @Test
    void buildsFourVerticesWithSdfAttributes() {
        SdfRectangleRenderState state = new SdfRectangleRenderState(
            Pipelines.SDF_PANEL,
            TextureSetup.noTexture(),
            new Matrix3x2f(),
            10,
            20,
            110,
            60,
            0xFF112233,
            8,
            SdfCorners.ALL,
            1.0f,
            null
        );
        RecordingVertexConsumer consumer = new RecordingVertexConsumer();

        state.buildVertices(consumer);

        assertEquals(4, consumer.vertices);
        assertEquals(0xFF112233, consumer.color);
        assertEquals(100, consumer.width);
        assertEquals(40, consumer.height);
        assertEquals(128, consumer.radiusFixed);
        assertEquals(16, consumer.softnessFixed);
        assertSame(Pipelines.SDF_PANEL, state.pipeline());
        assertNull(state.scissorArea());
    }

    @Test
    void boundsFollowIdentityPose() {
        SdfRectangleRenderState state = new SdfRectangleRenderState(
            Pipelines.SDF_PANEL,
            TextureSetup.noTexture(),
            new Matrix3x2f(),
            10,
            20,
            110,
            60,
            0xFFFFFFFF,
            8,
            SdfCorners.ALL,
            1.0f,
            null
        );

        ScreenRectangle bounds = state.bounds();

        assertEquals(10, bounds.left());
        assertEquals(20, bounds.top());
        assertEquals(100, bounds.width());
        assertEquals(40, bounds.height());
        assertSame(bounds, state.bounds());
    }

    private static final class RecordingVertexConsumer implements VertexConsumer {
        int vertices;
        int color;
        int width;
        int height;
        int radiusFixed;
        int softnessFixed;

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
            softnessFixed = v;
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
