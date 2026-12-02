package dev.kuruma.features.visuals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * What the totem effect "glitch" adds to the cut-up body (ADR-0265), as rows of vertices in the model-form format
 * ({@link PhoenixWings#FLOATS} floats): pixel shards that hop about the target (kind 1), the corner marks of a
 * selection frame (kind 2) and the ring of a scan line that rises after the snap (kind 3). The shader places
 * them. A shard's corners are plus and minus one, its pivot three random numbers and its aux.x a fourth; a mark is
 * a strip along one axis from a frame corner, x from 0 to 1 along it and y minus or plus one across, its pivot the
 * corner's signs (x and z minus or plus one, y zero for the foot of the frame and one for the top) and its tint the
 * direction of the strip; the scan ring is a band of {@link #SCAN_SEGMENTS} pieces, x the share of the turn.
 */
final class GlitchShape {

    static final int SHARDS = 40;
    static final int SCAN_SEGMENTS = 48;
    /** Corners of the frame, three strips from each. */
    static final int MARKS = 8 * 3;

    private GlitchShape() {
    }

    static int shardVertices() {
        return SHARDS * 6;
    }

    static int markVertices() {
        return MARKS * 6;
    }

    static int scanVertices() {
        return SCAN_SEGMENTS * 6;
    }

    static int totalVertices() {
        return shardVertices() + markVertices() + scanVertices();
    }

    /** Shards, marks and the scan ring, in that order. */
    static List<float[]> build(long seed) {
        Random random = new Random(seed);
        List<float[]> out = new ArrayList<>(totalVertices());
        float[][] square = {{-1, -1}, {1, -1}, {1, 1}, {-1, -1}, {1, 1}, {-1, 1}};
        for (int i = 0; i < SHARDS; i++) {
            float r1 = random.nextFloat();
            float r2 = random.nextFloat();
            float r3 = random.nextFloat();
            float r4 = random.nextFloat();
            for (float[] c : square) {
                out.add(row(c[0], c[1], 0, r1, r2, r3, r4, 1.0f, 0, 0, 0));
            }
        }
        float[][] strip = {{0, -1}, {1, -1}, {1, 1}, {0, -1}, {1, 1}, {0, 1}};
        for (int cx = -1; cx <= 1; cx += 2) {
            for (int cy = 0; cy <= 1; cy++) {
                for (int cz = -1; cz <= 1; cz += 2) {
                    float[][] directions = {{-cx, 0, 0}, {0, cy == 1 ? -1 : 1, 0}, {0, 0, -cz}};
                    for (float[] d : directions) {
                        for (float[] c : strip) {
                            out.add(row(c[0], c[1], 0, cx, cy, cz, 0, 2.0f, d[0], d[1], d[2]));
                        }
                    }
                }
            }
        }
        for (int i = 0; i < SCAN_SEGMENTS; i++) {
            float[][] ring = {{i, -1}, {i + 1, -1}, {i + 1, 1}, {i, -1}, {i + 1, 1}, {i, 1}};
            for (float[] c : ring) {
                out.add(row(c[0] / SCAN_SEGMENTS, c[1], 0, 0, 0, 0, 0, 3.0f, 1, 1, 1));
            }
        }
        return out;
    }

    private static float[] row(float x, float y, float z, float p0, float p1, float p2, float aux, float kind,
                               float t0, float t1, float t2) {
        return new float[] {x, y, z, 0, 0, p0, p1, p2, aux, kind, 0, 0, 0, 0, 0, t0, t1, t2};
    }
}
