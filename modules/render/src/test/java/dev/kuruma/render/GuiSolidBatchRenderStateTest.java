package dev.kuruma.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import org.joml.Matrix3x2f;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class GuiSolidBatchRenderStateTest {
    @Test
    void keepsQuadOrderColorsAndVertexWinding() {
        GuiSolidBatchRenderState.Builder builder = new GuiSolidBatchRenderState.Builder(
            Pipelines.GUI_SOLID,
            TextureSetup.noTexture(),
            new Matrix3x2f(),
            null,
            2
        );
        builder.addRect(10.0f, 20.0f, 4.0f, 6.0f, 0xFF112233);
        builder.addRect(30.0f, 40.0f, 2.0f, 2.0f, 0xFF445566);

        GuiSolidBatchRenderState state = builder.build();

        assertNotNull(state);
        assertSame(Pipelines.GUI_SOLID, state.pipeline());
        RecordingConsumer consumer = new RecordingConsumer();
        state.buildVertices(consumer);

        assertEquals(8, consumer.vertices.size());
        assertVertex(consumer, 0, 10.0f, 20.0f, 0xFF112233);
        assertVertex(consumer, 1, 10.0f, 26.0f, 0xFF112233);
        assertVertex(consumer, 2, 14.0f, 26.0f, 0xFF112233);
        assertVertex(consumer, 3, 14.0f, 20.0f, 0xFF112233);
        assertVertex(consumer, 4, 30.0f, 40.0f, 0xFF445566);
        assertVertex(consumer, 5, 30.0f, 42.0f, 0xFF445566);
        assertVertex(consumer, 6, 32.0f, 42.0f, 0xFF445566);
        assertVertex(consumer, 7, 32.0f, 40.0f, 0xFF445566);
    }

    @Test
    void boundsAreTheRawQuadUnion() {
        GuiSolidBatchRenderState.Builder builder = new GuiSolidBatchRenderState.Builder(
            Pipelines.GUI_SOLID,
            TextureSetup.noTexture(),
            new Matrix3x2f(),
            null,
            2
        );
        builder.addRect(10.5f, 20.25f, 4.0f, 6.0f, 0xFFFFFFFF);
        builder.addRect(30.0f, 40.0f, 2.0f, 2.0f, 0xFFFFFFFF);

        GuiSolidBatchRenderState state = builder.build();

        ScreenRectangle bounds = state.bounds();
        assertEquals(10, bounds.left());
        assertEquals(20, bounds.top());
        assertEquals(22, bounds.width());
        assertEquals(22, bounds.height());
        assertSame(bounds, state.bounds());
    }

    @Test
    void ignoresDegenerateQuadsAndEmptyBatchBuildsNothing() {
        GuiSolidBatchRenderState.Builder builder = new GuiSolidBatchRenderState.Builder(
            Pipelines.GUI_SOLID,
            TextureSetup.noTexture(),
            new Matrix3x2f(),
            null,
            2
        );
        builder.addRect(10.0f, 10.0f, 0.0f, 4.0f, 0xFFFFFFFF);
        builder.addRect(10.0f, 10.0f, 4.0f, -1.0f, 0xFFFFFFFF);
        builder.add(20.0f, 10.0f, 20.0f, 14.0f, 0xFFFFFFFF);

        assertNull(builder.build());
    }

    @Test
    void growsPastPresizedCapacity() {
        GuiSolidBatchRenderState.Builder builder = new GuiSolidBatchRenderState.Builder(
            Pipelines.GUI_SOLID,
            TextureSetup.noTexture(),
            new Matrix3x2f(),
            null,
            1
        );
        builder.addRect(0.0f, 0.0f, 1.0f, 1.0f, 0xFF000001);
        builder.addRect(2.0f, 0.0f, 1.0f, 1.0f, 0xFF000002);
        builder.addRect(4.0f, 0.0f, 1.0f, 1.0f, 0xFF000003);

        GuiSolidBatchRenderState state = builder.build();

        assertNotNull(state);
        RecordingConsumer consumer = new RecordingConsumer();
        state.buildVertices(consumer);
        assertEquals(12, consumer.vertices.size());
        assertVertex(consumer, 8, 4.0f, 0.0f, 0xFF000003);
        assertVertex(consumer, 11, 5.0f, 0.0f, 0xFF000003);
    }

    private static void assertVertex(
        RecordingConsumer consumer,
        int index,
        float x,
        float y,
        int color
    ) {
        assertEquals(x, consumer.vertices.get(index)[0]);
        assertEquals(y, consumer.vertices.get(index)[1]);
        assertEquals(color, consumer.colors.get(index));
    }

    private static final class RecordingConsumer implements VertexConsumer {
        private final List<float[]> vertices = new ArrayList<>();
        private final List<Integer> colors = new ArrayList<>();

        @Override
        public VertexConsumer addVertex(float x, float y, float z) {
            vertices.add(new float[]{x, y});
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
