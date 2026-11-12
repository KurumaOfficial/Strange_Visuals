package dev.kuruma.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import org.joml.Matrix3x2f;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class SdfGradientRectangleRenderStateTest {
    @Test
    void buildsFourVerticesInBilinearOrder() {
        SdfGradientRectangleRenderState state = new SdfGradientRectangleRenderState(
            Pipelines.SDF_PANEL,
            TextureSetup.noTexture(),
            new Matrix3x2f(),
            10.5f,
            20.5f,
            110.5f,
            60.5f,
            0xFF111111,
            0xFF222222,
            0xFF333333,
            0xFF444444,
            8,
            SdfCorners.ALL,
            1.0f,
            null
        );
        RecordingVertexConsumer consumer = new RecordingVertexConsumer();

        state.buildVertices(consumer);

        assertEquals(4, consumer.colors.size());
        assertEquals(0xFF111111, consumer.colors.get(0));
        assertEquals(0xFF333333, consumer.colors.get(1));
        assertEquals(0xFF444444, consumer.colors.get(2));
        assertEquals(0xFF222222, consumer.colors.get(3));
        assertEquals(100, consumer.width);
        assertEquals(40, consumer.height);
        assertEquals(128, consumer.radiusFixed);
        assertEquals(16, consumer.softnessFixed);
        assertSame(Pipelines.SDF_PANEL, state.pipeline());
    }

    @Test
    void boundsRoundOutwardToWholePixels() {
        SdfGradientRectangleRenderState state = new SdfGradientRectangleRenderState(
            Pipelines.SDF_PANEL,
            TextureSetup.noTexture(),
            new Matrix3x2f(),
            10.5f,
            20.25f,
            110.5f,
            60.75f,
            0xFFFFFFFF,
            0xFFFFFFFF,
            0xFFFFFFFF,
            0xFFFFFFFF,
            0,
            SdfCorners.ALL,
            1.0f,
            null
        );

        ScreenRectangle bounds = state.bounds();

        assertEquals(10, bounds.left());
        assertEquals(20, bounds.top());
        assertEquals(101, bounds.width());
        assertEquals(41, bounds.height());
    }

    private static final class RecordingVertexConsumer implements VertexConsumer {
        private final List<Integer> colors = new ArrayList<>();
        private int width;
        private int height;
        private int radiusFixed;
        private int softnessFixed;

        @Override
        public VertexConsumer addVertex(float x, float y, float z) {
            return this;
        }

        @Override
        public VertexConsumer setColor(int red, int green, int blue, int alpha) {
            return this;
        }

        @Override
        public VertexConsumer setColor(int argb) {
            colors.add(argb);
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
