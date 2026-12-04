package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/** The triangles of the flat ring: where they lie, how many there are and that each vertex carries the colour. */
final class WorldVolumeBandTest {

    private static final int SEGMENTS = 64;

    private static final class Capture implements VertexConsumer {
        final List<float[]> positions = new ArrayList<>();
        final List<Integer> colors = new ArrayList<>();

        @Override
        public VertexConsumer addVertex(float x, float y, float z) {
            positions.add(new float[] {x, y, z});
            return this;
        }

        @Override
        public VertexConsumer setColor(int r, int g, int b, int a) {
            colors.add(a << 24 | r << 16 | g << 8 | b);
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

    @Test
    void theBandIsFlatAndLiesBetweenItsTwoRadiiRoundTheCentre() {
        var capture = new Capture();
        WorldVolume.bandTriangles(capture, new PoseStack().last(), 3.0f, -5.5f, 4.0f, 3.0, 3.4, 0xC850B4FF);
        assertEquals(SEGMENTS * 6, capture.positions.size());
        double smallest = Double.MAX_VALUE;
        double largest = 0.0;
        for (float[] at : capture.positions) {
            assertEquals(-5.5f, at[1]);
            double radius = Math.hypot(at[0] - 3.0, at[2] - 4.0);
            smallest = Math.min(smallest, radius);
            largest = Math.max(largest, radius);
        }
        assertEquals(3.0, smallest, 1.0e-4);
        assertEquals(3.4, largest, 1.0e-4);
    }

    @Test
    void everyVertexCarriesTheColour() {
        var capture = new Capture();
        WorldVolume.bandTriangles(capture, new PoseStack().last(), 0.0f, 0.0f, 0.0f, 1.0, 2.0, 0x80FF2D2D);
        assertEquals(SEGMENTS * 6, capture.colors.size());
        assertTrue(capture.colors.stream().allMatch(color -> color == 0x80FF2D2D));
    }

    @Test
    void theTrianglesCoverTheWholeRingWithoutAGap() {
        var capture = new Capture();
        WorldVolume.bandTriangles(capture, new PoseStack().last(), 0.0f, 0.0f, 0.0f, 3.0, 3.4, 0xFFFFFFFF);
        // Each triangle's area summed is the ring's: pi * (R^2 - r^2) for a polygon of 64 sides within 0.2 %.
        double area = 0.0;
        for (int index = 0; index < capture.positions.size(); index += 3) {
            float[] a = capture.positions.get(index);
            float[] b = capture.positions.get(index + 1);
            float[] c = capture.positions.get(index + 2);
            area += Math.abs((b[0] - a[0]) * (c[2] - a[2]) - (c[0] - a[0]) * (b[2] - a[2])) / 2.0;
        }
        double ring = Math.PI * (3.4 * 3.4 - 3.0 * 3.0);
        assertEquals(ring, area, ring * 0.002);
    }
}
