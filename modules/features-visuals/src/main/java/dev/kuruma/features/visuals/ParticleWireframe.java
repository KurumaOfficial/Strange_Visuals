package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/** Rotates and shades the two wireframe particle shapes using one reusable vertex workspace. */
final class ParticleWireframe {

    enum Shape {
        CUBE(new float[] {
            -0.75f, -0.75f, -0.75f, 0.75f, -0.75f, -0.75f, 0.75f, -0.75f, 0.75f, -0.75f, -0.75f, 0.75f,
            -0.75f, 0.75f, -0.75f, 0.75f, 0.75f, -0.75f, 0.75f, 0.75f, 0.75f, -0.75f, 0.75f, 0.75f
        }, new int[] {0, 1, 1, 2, 2, 3, 3, 0, 4, 5, 5, 6, 6, 7, 7, 4, 0, 4, 1, 5, 2, 6, 3, 7}),
        DIAMOND(new float[] {
            -0.62f, 0.0f, 0.0f, 0.0f, 0.0f, -0.62f, 0.62f, 0.0f, 0.0f, 0.0f, 0.0f, 0.62f,
            0.0f, -1.25f, 0.0f, 0.0f, 1.25f, 0.0f
        }, new int[] {0, 1, 1, 2, 2, 3, 3, 0, 0, 4, 1, 4, 2, 4, 3, 4, 0, 5, 1, 5, 2, 5, 3, 5});

        final float[] vertices;
        final int[] edges;

        Shape(float[] vertices, int[] edges) {
            this.vertices = vertices;
            this.edges = edges;
        }
    }

    private final Quaternionf rotation = new Quaternionf();
    private final Vector3f point = new Vector3f();
    private final float[] positions = new float[24];
    private final float[] depths = new float[8];
    private final int[] colors = new int[8];

    static float turn(float initial, float spin, int age, float partial) {
        return initial + Math.max(0.0f, age - 1.0f + partial) * spin;
    }

    void draw(VertexConsumer lines, PoseStack.Pose pose, Shape shape, float x, float y, float z, float size,
              int color, float turn, float axisX, float axisY, float axisZ) {
        rotation.rotationAxis(turn, axisX, axisY, axisZ);
        float maxDepth = 1.0e-4f;
        boolean centered = x * x + y * y + z * z <= 1.0e-8f;
        int count = shape.vertices.length / 3;
        for (int i = 0; i < count; i++) {
            int at = i * 3;
            point.set(shape.vertices[at], shape.vertices[at + 1], shape.vertices[at + 2]).mul(size);
            rotation.transform(point);
            float depth = centered ? point.z : point.x * x + point.y * y + point.z * z;
            depths[i] = depth;
            maxDepth = Math.max(maxDepth, Math.abs(depth));
            positions[at] = x + point.x;
            positions[at + 1] = y + point.y;
            positions[at + 2] = z + point.z;
        }
        for (int i = 0; i < count; i++) {
            colors[i] = shaded(color, depths[i] / maxDepth);
        }
        for (int i = 0; i < shape.edges.length; i += 2) {
            int first = shape.edges[i];
            int second = shape.edges[i + 1];
            int a = first * 3;
            int b = second * 3;
            WorldDraw.line(lines, pose, positions[a], positions[a + 1], positions[a + 2],
                positions[b], positions[b + 1], positions[b + 2], colors[first], colors[second], 1.5f);
        }
    }

    static int shaded(int argb, float depth) {
        float intensity = 0.725f - 0.275f * depth;
        return argb & 0xFF000000
            | shadeChannel(argb >>> 16 & 255, intensity) << 16
            | shadeChannel(argb >>> 8 & 255, intensity) << 8
            | shadeChannel(argb & 255, intensity);
    }

    private static int shadeChannel(int color, float intensity) {
        int lifted = color + Math.round((255 - color) * 0.35f);
        return Math.round(lifted * intensity);
    }
}
