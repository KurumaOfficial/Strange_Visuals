package dev.kuruma.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import org.joml.Matrix3x2f;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class SdfPanelBatchRenderStateTest {
    @Test
    void keepsFillRingOrderAndPackedModes() {
        SdfPanelBatchRenderState.Builder builder = new SdfPanelBatchRenderState.Builder(
            Pipelines.SDF_PANEL,
            TextureSetup.noTexture(),
            new Matrix3x2f(),
            null
        );
        builder.addFill(10.0f, 20.0f, 110.0f, 36.0f, 0xFF112233, 3, SdfCorners.ALL, 0.5f);
        builder.addRing(10.0f, 20.0f, 110.0f, 36.0f, 0xFF445566, 3, SdfCorners.ALL, 2.0f);

        SdfPanelBatchRenderState state = builder.build();

        assertNotNull(state);
        assertSame(Pipelines.SDF_PANEL, state.pipeline());
        ScreenRectangle bounds = state.bounds();
        assertEquals(10, bounds.left());
        assertEquals(20, bounds.top());
        assertEquals(100, bounds.width());
        assertEquals(16, bounds.height());

        RecordingConsumer consumer = new RecordingConsumer();
        state.buildVertices(consumer);

        assertEquals(8, consumer.vertices);
        assertEquals(8, consumer.modes[0]);
        assertEquals(-32, consumer.modes[4]);
        assertEquals(0xFF112233, consumer.colors[0]);
        assertEquals(0xFF445566, consumer.colors[4]);
        assertEquals(48, consumer.radii[0]);
        assertEquals(48, consumer.radii[4]);
    }

    @Test
    void presizedBuilderStillGrowsForExtraQuads() {
        SdfPanelBatchRenderState.Builder builder = new SdfPanelBatchRenderState.Builder(
            Pipelines.SDF_PANEL,
            TextureSetup.noTexture(),
            new Matrix3x2f(),
            null,
            1
        );
        builder.addFill(0.0f, 0.0f, 10.0f, 10.0f, 0xFF112233, 1, SdfCorners.ALL, 0.5f);
        builder.addFill(10.0f, 0.0f, 20.0f, 10.0f, 0xFF445566, 1, SdfCorners.ALL, 0.5f);

        SdfPanelBatchRenderState state = builder.build();

        assertNotNull(state);
        RecordingConsumer consumer = new RecordingConsumer();
        state.buildVertices(consumer);
        assertEquals(8, consumer.vertices);
    }

    @Test
    void emptyBatchBuildsNothing() {
        SdfPanelBatchRenderState.Builder builder = new SdfPanelBatchRenderState.Builder(
            Pipelines.SDF_PANEL,
            TextureSetup.noTexture(),
            new Matrix3x2f(),
            null
        );

        assertNull(builder.build());
    }

    private static final class RecordingConsumer implements VertexConsumer {
        final int[] modes = new int[8];
        final int[] radii = new int[8];
        final int[] colors = new int[8];
        int vertices;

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
            colors[vertices - 1] = argb;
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
            radii[vertices - 1] = u;
            modes[vertices - 1] = v;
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
