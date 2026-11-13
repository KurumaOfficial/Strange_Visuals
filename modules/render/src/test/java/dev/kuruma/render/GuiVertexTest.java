package dev.kuruma.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Matrix3x2f;
import org.joml.Vector2f;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GuiVertexTest {
    @Test
    void matchesJomlTransformBitForBit() {
        Matrix3x2f[] poses = {
            new Matrix3x2f(),
            new Matrix3x2f().translate(13.5f, -7.25f),
            new Matrix3x2f().scale(0.63f, 1.7f),
            new Matrix3x2f().rotate(0.7f).translate(-4.0f, 9.0f).scale(1.25f, 0.8f)
        };
        float[][] points = {
            {0.0f, 0.0f},
            {10.5f, 20.25f},
            {-3.75f, 41.0f},
            {631.0f, 336.5f}
        };
        Vector2f expected = new Vector2f();

        for (Matrix3x2f pose : poses) {
            for (float[] point : points) {
                pose.transformPosition(point[0], point[1], expected);
                RecordingConsumer consumer = new RecordingConsumer();

                GuiVertex.add(consumer, pose, point[0], point[1]);

                assertEquals(Float.floatToIntBits(expected.x), consumer.xBits);
                assertEquals(Float.floatToIntBits(expected.y), consumer.yBits);
                assertEquals(0.0f, consumer.z);
            }
        }
    }

    private static final class RecordingConsumer implements VertexConsumer {
        private int xBits;
        private int yBits;
        private float z;

        @Override
        public VertexConsumer addVertex(float x, float y, float z) {
            this.xBits = Float.floatToIntBits(x);
            this.yBits = Float.floatToIntBits(y);
            this.z = z;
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
