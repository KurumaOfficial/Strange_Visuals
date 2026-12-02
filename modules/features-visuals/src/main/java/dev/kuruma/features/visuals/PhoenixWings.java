package dev.kuruma.features.visuals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * The geometry of the phoenix wings for the totem effect's shader (ADR-0264): feathers in three rows on each
 * wing, each a strip of quads along its length so the shader can curve it, and a glow quad behind each wing.
 * Rows of vertices are laid out as the model-form format wants them: position (3), uv (2), pivot (3), aux (4),
 * edge (3), tint (3). The shader fixes the meaning of the numbers: the pivot is where the feather sits on the
 * wing's arm (0 shoulder to 1 wrist), its angle in the wing plane and its length; aux is a random number, the
 * kind (0 feather, 1 glow) and the row; tint is the side, the feather's half width and its layer.
 */
final class PhoenixWings {

    /** Floats in one vertex. */
    static final int FLOATS = 18;
    /** Quads along a feather. */
    static final int SEGMENTS = 6;
    /** How long the whole effect lasts, seconds: feathers tear off from about 1.5 s and burn out in a second. */
    static final float SECONDS = 3.8f;

    /** One row of feathers on a wing: how many, where on the arm, at which angles, how long and wide. */
    private record Row(int count, float armFrom, float armTo, float angleFrom, float angleTo, float lengthFrom,
                       float lengthTo, float halfWidth, float layer) {
    }

    private static final Row[] ROWS = {
        // flight feathers: long, towards the wrist, fanned out and down
        new Row(9, 0.42f, 1.0f, -1.40f, -0.40f, 0.95f, 0.70f, 0.095f, 0.0f),
        // secondaries: along the inner arm, hanging down
        new Row(8, 0.04f, 0.44f, -1.85f, -1.45f, 0.80f, 0.90f, 0.105f, 0.03f),
        // coverts: short, in front of the others
        new Row(12, 0.05f, 0.95f, -1.55f, -0.65f, 0.38f, 0.30f, 0.075f, -0.03f)};

    private PhoenixWings() {
    }

    /** Number of vertices {@link #build()} returns rows for. */
    static int vertices() {
        int feathers = 0;
        for (Row row : ROWS) {
            feathers += row.count;
        }
        return 2 * (feathers * SEGMENTS * 6 + 6);
    }

    /** Every vertex of both wings, {@link #FLOATS} floats each. */
    static List<float[]> build() {
        List<float[]> out = new ArrayList<>(vertices());
        Random random = new Random(20);
        for (float side : new float[] {1.0f, -1.0f}) {
            for (int rowIndex = 0; rowIndex < ROWS.length; rowIndex++) {
                Row row = ROWS[rowIndex];
                for (int i = 0; i < row.count; i++) {
                    float f = row.count == 1 ? 0.0f : (float) i / (row.count - 1);
                    float arm = row.armFrom + (row.armTo - row.armFrom) * f;
                    float angle = row.angleFrom + (row.angleTo - row.angleFrom) * f;
                    float length = row.lengthFrom + (row.lengthTo - row.lengthFrom) * f;
                    feather(out, side, rowIndex, arm, angle, length, row.halfWidth, row.layer, random.nextFloat());
                }
            }
            glow(out, side);
        }
        return out;
    }

    private static void feather(List<float[]> out, float side, int row, float arm, float angle, float length,
                                float halfWidth, float layer, float random) {
        for (int s = 0; s < SEGMENTS; s++) {
            float u0 = (float) s / SEGMENTS;
            float u1 = (float) (s + 1) / SEGMENTS;
            float[][] corners = {{u0, -1}, {u1, -1}, {u1, 1}, {u0, -1}, {u1, 1}, {u0, 1}};
            for (float[] c : corners) {
                out.add(vertex(c[0], c[1], c[0], c[1], arm, angle, length, random, 0.0f, row, side, halfWidth, layer));
            }
        }
    }

    private static void glow(List<float[]> out, float side) {
        float[][] corners = {{-1, -1}, {1, -1}, {1, 1}, {-1, -1}, {1, 1}, {-1, 1}};
        for (float[] c : corners) {
            out.add(vertex(c[0], c[1], c[0], c[1], 0, 0, 0, 0, 1.0f, 0, side, 0, 0));
        }
    }

    private static float[] vertex(float x, float y, float u, float v, float pivotX, float pivotY, float pivotZ,
                                  float random, float kind, float row, float side, float halfWidth, float layer) {
        return new float[] {x, y, 0, u, v, pivotX, pivotY, pivotZ, random, kind, row, 0, 0, 0, 0, side, halfWidth, layer};
    }
}
