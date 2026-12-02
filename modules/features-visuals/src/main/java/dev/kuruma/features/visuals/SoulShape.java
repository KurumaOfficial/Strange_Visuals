package dev.kuruma.features.visuals;

import java.util.ArrayList;
import java.util.List;

/**
 * The silver cord and the return shell of the totem effect "soul" (ADR-0264), as rows of vertices in the
 * model-form format (position 3, uv 2, pivot 3, aux 4, edge 3, tint 3; {@link PhoenixWings#FLOATS} floats). The
 * vertex shader bends the cord from its position (x: the share of its length, y and z: cosine and sine of the
 * angle round it) and puts the shell on the chest from its position (a point of the unit sphere); aux.y says which.
 */
final class SoulShape {

    /** Rings along the cord and sides round it. */
    static final int CORD_RINGS = 28;
    static final int CORD_SIDES = 6;
    /** Bands and slices of the shell's sphere. */
    static final int SHELL_BANDS = 10;
    static final int SHELL_SLICES = 20;

    private SoulShape() {
    }

    static int cordVertices() {
        return CORD_RINGS * CORD_SIDES * 6;
    }

    static int shellVertices() {
        return SHELL_BANDS * SHELL_SLICES * 6;
    }

    /** The cord: a tube along u, kind 1. */
    static List<float[]> cord() {
        List<float[]> out = new ArrayList<>(cordVertices());
        for (int i = 0; i < CORD_RINGS; i++) {
            float u0 = (float) i / CORD_RINGS;
            float u1 = (float) (i + 1) / CORD_RINGS;
            for (int j = 0; j < CORD_SIDES; j++) {
                double a0 = Math.PI * 2.0 * j / CORD_SIDES;
                double a1 = Math.PI * 2.0 * (j + 1) / CORD_SIDES;
                float[][] corners = {{u0, (float) Math.cos(a0), (float) Math.sin(a0)},
                    {u1, (float) Math.cos(a0), (float) Math.sin(a0)}, {u1, (float) Math.cos(a1), (float) Math.sin(a1)},
                    {u0, (float) Math.cos(a0), (float) Math.sin(a0)}, {u1, (float) Math.cos(a1), (float) Math.sin(a1)},
                    {u0, (float) Math.cos(a1), (float) Math.sin(a1)}};
                for (float[] c : corners) {
                    out.add(row(c[0], c[1], c[2], 1.0f));
                }
            }
        }
        return out;
    }

    /** The shell: a sphere of radius 1, kind 2. */
    static List<float[]> shell() {
        List<float[]> out = new ArrayList<>(shellVertices());
        for (int b = 0; b < SHELL_BANDS; b++) {
            for (int s = 0; s < SHELL_SLICES; s++) {
                float[][] corners = {point(b, s), point(b + 1, s), point(b + 1, s + 1), point(b, s), point(b + 1, s + 1),
                    point(b, s + 1)};
                for (float[] c : corners) {
                    out.add(row(c[0], c[1], c[2], 2.0f));
                }
            }
        }
        return out;
    }

    private static float[] point(int band, int slice) {
        double polar = Math.PI * band / SHELL_BANDS;
        double turn = Math.PI * 2.0 * slice / SHELL_SLICES;
        return new float[] {(float) (Math.sin(polar) * Math.cos(turn)), (float) Math.cos(polar),
            (float) (Math.sin(polar) * Math.sin(turn))};
    }

    /** A vertex with no skin: position, kind in aux.y, white tint. */
    static float[] row(float x, float y, float z, float kind) {
        return new float[] {x, y, z, 0, 0, 0, 0, 0, 0, kind, 0, 0, 0, 0, 0, 1, 1, 1};
    }
}
