package dev.kuruma.features.client.targetrender;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import dev.kuruma.features.client.perf.AllocationProbe;
import dev.kuruma.features.client.render.WorldBillboard;
import dev.kuruma.render.Pipelines;
import org.joml.Quaternionf;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GhostBillboardTest {
    private static final int COLOR = 0xC08040FF;
    private static final float SCALE = 0.63f;
    private static final float POSITION_X = 1.25f;
    private static final float POSITION_Y = -0.5f;
    private static final float POSITION_Z = 3.75f;

    @Test
    void rawQuadMatchesPoseBillboard() {
        Quaternionf rotation = new Quaternionf().rotationYXZ(0.7f, -1.1f, 0.35f);
        PoseStack pose = new PoseStack();
        pose.pushPose();
        pose.translate(POSITION_X, POSITION_Y, POSITION_Z);
        pose.mulPose(rotation);
        pose.scale(SCALE, SCALE, SCALE);
        RecordingConsumer reference = new RecordingConsumer();
        WorldBillboard.cameraFacing(pose, reference, 1.0f, COLOR, COLOR, COLOR, COLOR);
        pose.popPose();

        GhostBillboard billboard = new GhostBillboard();
        billboard.prepare(rotation);
        RecordingConsumer raw = new RecordingConsumer();
        billboard.emit(raw, POSITION_X, POSITION_Y, POSITION_Z, SCALE, COLOR);

        assertEquals(4, reference.count);
        assertEquals(4, raw.count);
        for (int vertex = 0; vertex < 4; vertex++) {
            for (int axis = 0; axis < 3; axis++) {
                assertEquals(
                    reference.positions[vertex * 3 + axis],
                    raw.positions[vertex * 3 + axis],
                    1.0e-5f,
                    "position vertex=" + vertex + " axis=" + axis
                );
            }
            for (int axis = 0; axis < 2; axis++) {
                assertEquals(
                    reference.uvs[vertex * 2 + axis],
                    raw.uvs[vertex * 2 + axis],
                    "uv vertex=" + vertex + " axis=" + axis
                );
            }
            assertEquals(reference.colors[vertex], raw.colors[vertex], "color vertex=" + vertex);
        }
        assertEquals(0, raw.auxiliaryWrites, "raw emitter must not write absent attributes");
        assertTrue(reference.auxiliaryWrites > 0, "reference writes the full WorldBillboard contract");
    }

    @Test
    void particleFormatStoresOnlyPositionColorAndUv0() {
        assertSame(
            DefaultVertexFormat.POSITION_TEX_COLOR,
            Pipelines.PARTICLE_ADDITIVE.getVertexFormat()
        );
        assertSame(
            DefaultVertexFormat.POSITION_TEX_COLOR,
            Pipelines.PARTICLE_SMOKE.getVertexFormat()
        );
        assertTrue(DefaultVertexFormat.POSITION_TEX_COLOR.contains(VertexFormatElement.POSITION));
        assertTrue(DefaultVertexFormat.POSITION_TEX_COLOR.contains(VertexFormatElement.COLOR));
        assertTrue(DefaultVertexFormat.POSITION_TEX_COLOR.contains(VertexFormatElement.UV0));
        assertFalse(DefaultVertexFormat.POSITION_TEX_COLOR.contains(VertexFormatElement.NORMAL));
        assertFalse(DefaultVertexFormat.POSITION_TEX_COLOR.contains(VertexFormatElement.UV1));
        assertFalse(DefaultVertexFormat.POSITION_TEX_COLOR.contains(VertexFormatElement.UV2));
    }

    @Test
    void prepareAndEmitReuseScratch() {
        Quaternionf rotation = new Quaternionf().rotationYXZ(0.7f, -1.1f, 0.35f);
        GhostBillboard billboard = new GhostBillboard();
        CountingConsumer consumer = new CountingConsumer();
        billboard.prepare(rotation);
        billboard.emit(consumer, POSITION_X, POSITION_Y, POSITION_Z, SCALE, COLOR);
        assertEquals(4, consumer.vertices);

        AllocationProbe.assertNoAllocation("GhostBillboard.emit", () -> {
            billboard.prepare(rotation);
            billboard.emit(consumer, POSITION_X, POSITION_Y, POSITION_Z, SCALE, COLOR);
        });
    }

    private static final class RecordingConsumer implements VertexConsumer {
        private final float[] positions = new float[12];
        private final float[] uvs = new float[8];
        private final int[] colors = new int[4];
        private int auxiliaryWrites;
        private int count;
        private int current;

        @Override
        public VertexConsumer addVertex(float x, float y, float z) {
            current = count++;
            positions[current * 3] = x;
            positions[current * 3 + 1] = y;
            positions[current * 3 + 2] = z;
            return this;
        }

        @Override
        public VertexConsumer setColor(int red, int green, int blue, int alpha) {
            return setColor(
                (alpha & 0xFF) << 24
                    | (red & 0xFF) << 16
                    | (green & 0xFF) << 8
                    | (blue & 0xFF)
            );
        }

        @Override
        public VertexConsumer setColor(int argb) {
            colors[current] = argb;
            return this;
        }

        @Override
        public VertexConsumer setUv(float u, float v) {
            uvs[current * 2] = u;
            uvs[current * 2 + 1] = v;
            return this;
        }

        @Override
        public VertexConsumer setUv1(int u, int v) {
            auxiliaryWrites++;
            return this;
        }

        @Override
        public VertexConsumer setUv2(int u, int v) {
            auxiliaryWrites++;
            return this;
        }

        @Override
        public VertexConsumer setNormal(float x, float y, float z) {
            auxiliaryWrites++;
            return this;
        }

        @Override
        public VertexConsumer setLineWidth(float width) {
            return this;
        }
    }

    private static final class CountingConsumer implements VertexConsumer {
        private int vertices;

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
