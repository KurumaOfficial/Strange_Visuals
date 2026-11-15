package dev.kuruma.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import org.joml.Matrix3x2f;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class GuiSolidRenderStateTest {
    @Test
    void buildsFourVerticesAtFloatEdges() {
        GuiSolidRenderState state = new GuiSolidRenderState(
            Pipelines.GUI_SOLID,
            TextureSetup.noTexture(),
            new Matrix3x2f(),
            10.5f,
            20.5f,
            11.5f,
            24.5f,
            0xFFE91E63,
            null
        );
        RecordingVertexConsumer consumer = new RecordingVertexConsumer();

        state.buildVertices(consumer);

        assertEquals(4, consumer.vertices);
        assertEquals(0xFFE91E63, consumer.color);
        assertSame(Pipelines.GUI_SOLID, state.pipeline());
    }

    @Test
    void boundsRoundOutwardToWholePixels() {
        GuiSolidRenderState state = new GuiSolidRenderState(
            Pipelines.GUI_SOLID,
            TextureSetup.noTexture(),
            new Matrix3x2f(),
            10.5f,
            20.25f,
            11.5f,
            21.25f,
            0xFFFFFFFF,
            null
        );

        ScreenRectangle bounds = state.bounds();

        assertEquals(10, bounds.left());
        assertEquals(20, bounds.top());
        assertEquals(2, bounds.width());
        assertEquals(2, bounds.height());
        assertSame(bounds, state.bounds());
    }

    private static final class RecordingVertexConsumer implements VertexConsumer {
        int vertices;
        int color;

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
            return this;
        }

        @Override
        public VertexConsumer setUv2(int u, int v) {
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
