package dev.kuruma.features.visuals;

/**
 * The halo's shape, in the head's space after it is turned upside down: a flat ring of 72
 * segments, five degrees each, between an inner and an outer radius, with a top face at
 * {@link #TOP} and a bottom face at {@link #BOTTOM}, walls between them, and its four edge circles
 * as lines. The top is more opaque than the bottom; the walls fade from one to the other.
 */
final class HaloRing {

    /** Receives one coloured vertex; the colour is the halo's, the alpha given here. */
    interface Faces {
        void vertex(float x, float y, float z, float alpha);
    }

    /** Receives one line between two points, with its direction in the ring's plane. */
    interface Edges {
        void line(float x0, float y0, float z0, float x1, float y1, float z1, float dx, float dz, float alpha);
    }

    static final int SEGMENTS = 72;
    static final float TOP = 0.4f;
    static final float BOTTOM = 0.43f;
    /** 180 of 255. */
    static final float TOP_ALPHA = 0.7058824f;
    /** 120 of 255. */
    static final float BOTTOM_ALPHA = 0.47058824f;
    static final float LINE_WIDTH = 2.0f;
    /** How much lower the halo sits on a head wearing a helmet. */
    static final float HELMET_DROP = 0.08f;

    private static final float[] SIN = new float[SEGMENTS + 1];
    private static final float[] COS = new float[SEGMENTS + 1];

    static {
        for (int i = 0; i <= SEGMENTS; i++) {
            double angle = Math.toRadians(i * 5.0);
            SIN[i] = (float) Math.sin(angle);
            COS[i] = (float) Math.cos(angle);
        }
    }

    private HaloRing() {
    }

    /** The halo's lift above the head for the {@code height} setting. */
    static float lift(float height, boolean helmet) {
        return helmet ? height - HELMET_DROP : height;
    }

    /** Emits the ring's faces as triangles, three vertices each. */
    static void faces(float inner, float thickness, Faces out) {
        float outer = inner + thickness;
        for (int i = 0; i < SEGMENTS; i++) {
            int j = i + 1;
            float ix0 = SIN[i] * inner;
            float iz0 = COS[i] * inner;
            float ix1 = SIN[j] * inner;
            float iz1 = COS[j] * inner;
            float ox0 = SIN[i] * outer;
            float oz0 = COS[i] * outer;
            float ox1 = SIN[j] * outer;
            float oz1 = COS[j] * outer;
            // Top face.
            triangle(out, ix0, TOP, iz0, TOP_ALPHA, ox0, TOP, oz0, TOP_ALPHA, ox1, TOP, oz1, TOP_ALPHA);
            triangle(out, ix0, TOP, iz0, TOP_ALPHA, ox1, TOP, oz1, TOP_ALPHA, ix1, TOP, iz1, TOP_ALPHA);
            // Bottom face.
            triangle(out, ix0, BOTTOM, iz0, BOTTOM_ALPHA, ix1, BOTTOM, iz1, BOTTOM_ALPHA, ox1, BOTTOM, oz1, BOTTOM_ALPHA);
            triangle(out, ix0, BOTTOM, iz0, BOTTOM_ALPHA, ox1, BOTTOM, oz1, BOTTOM_ALPHA, ox0, BOTTOM, oz0, BOTTOM_ALPHA);
            // Inner wall.
            triangle(out, ix0, TOP, iz0, TOP_ALPHA, ix1, TOP, iz1, TOP_ALPHA, ix1, BOTTOM, iz1, BOTTOM_ALPHA);
            triangle(out, ix0, TOP, iz0, TOP_ALPHA, ix1, BOTTOM, iz1, BOTTOM_ALPHA, ix0, BOTTOM, iz0, BOTTOM_ALPHA);
            // Outer wall.
            triangle(out, ox1, TOP, oz1, TOP_ALPHA, ox0, TOP, oz0, TOP_ALPHA, ox0, BOTTOM, oz0, BOTTOM_ALPHA);
            triangle(out, ox1, TOP, oz1, TOP_ALPHA, ox0, BOTTOM, oz0, BOTTOM_ALPHA, ox1, BOTTOM, oz1, BOTTOM_ALPHA);
        }
    }

    /** Emits the four edge circles: inner and outer, opaque on top, as the bottom face below. */
    static void edges(float inner, float thickness, Edges out) {
        float outer = inner + thickness;
        circle(out, inner, TOP, 1.0f);
        circle(out, outer, TOP, 1.0f);
        circle(out, inner, BOTTOM, BOTTOM_ALPHA);
        circle(out, outer, BOTTOM, BOTTOM_ALPHA);
    }

    private static void circle(Edges out, float radius, float y, float alpha) {
        for (int i = 0; i < SEGMENTS; i++) {
            int j = i + 1;
            float x0 = SIN[i] * radius;
            float z0 = COS[i] * radius;
            float x1 = SIN[j] * radius;
            float z1 = COS[j] * radius;
            float dx = x1 - x0;
            float dz = z1 - z0;
            float length = (float) Math.sqrt(dx * dx + dz * dz);
            if (length < 1.0e-6f) {
                length = 1.0f;
            }
            out.line(x0, y, z0, x1, y, z1, dx / length, dz / length, alpha);
        }
    }

    private static void triangle(Faces out, float x0, float y0, float z0, float a0, float x1, float y1, float z1,
                                 float a1, float x2, float y2, float z2, float a2) {
        out.vertex(x0, y0, z0, a0);
        out.vertex(x1, y1, z1, a1);
        out.vertex(x2, y2, z2, a2);
    }
}
