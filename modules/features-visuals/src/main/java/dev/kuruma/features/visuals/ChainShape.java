package dev.kuruma.features.visuals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * The geometry of the totem effect "shackles" (ADR-0265), as rows of vertices in the model-form format (position
 * 3, uv 2, pivot 3, aux 4, edge 3, tint 3; {@link PhoenixWings#FLOATS} floats). The vertex shader lays the links
 * along three spiralling paths and, when the chains break, throws them about. A link is a ring of wire (a stadium
 * swept by a six-sided tube) in its own axes, x along the chain; links alternate by a quarter turn, which the
 * shader does from the pivot's third number. Pivot: the chain, the link's share of the way (0 at the ground, 1 at
 * the neck) and the quarter turn (0 or 1); aux: a random number and the kind (0 link, 1 funnel, 2 shell, 3 flash);
 * tint: the surface normal in the link's axes. The funnel and the flash are squares with corners at plus and
 * minus one; the shell is {@link SoulShape#shell()}.
 */
final class ChainShape {

    static final int CHAINS = 3;
    /** The shader's own count of links on a chain. */
    static final int LINKS = 16;
    /** Straight pieces and arc pieces round one link's wire. */
    static final int SEGMENTS = 18;
    static final int SIDES = 6;
    /** Half the length of a link's wire loop, the radius of its ends and of the wire; a link's pitch is twice the first. */
    static final float HALF = 0.12f;
    static final float END = 0.065f;
    static final float WIRE = 0.03f;
    private static final int ARC = 8;

    private ChainShape() {
    }

    static int linkVertices() {
        return SEGMENTS * SIDES * 6;
    }

    static int linksTotal() {
        return CHAINS * LINKS * linkVertices();
    }

    /** The centre line of one link's wire: a stadium in the x-y plane, as {@link #SEGMENTS} points in a ring. */
    static float[][] loop() {
        float straight = HALF - END;
        float[][] points = new float[SEGMENTS][];
        int n = 0;
        points[n++] = new float[] {-straight, END};
        for (int i = 0; i < ARC; i++) {
            double a = Math.PI / 2 - Math.PI * i / ARC;
            points[n++] = new float[] {straight + END * (float) Math.cos(a), END * (float) Math.sin(a)};
        }
        points[n++] = new float[] {straight, -END};
        for (int i = 0; i < ARC; i++) {
            double a = -Math.PI / 2 - Math.PI * i / ARC;
            points[n++] = new float[] {-straight + END * (float) Math.cos(a), END * (float) Math.sin(a)};
        }
        return points;
    }

    /** All links of all chains. */
    static List<float[]> links(long seed) {
        float[][] loop = loop();
        Random random = new Random(seed);
        List<float[]> out = new ArrayList<>(linksTotal());
        for (int c = 0; c < CHAINS; c++) {
            for (int l = 0; l < LINKS; l++) {
                float r = random.nextFloat();
                addLink(out, loop, c, (float) l / (LINKS - 1), l % 2, r);
            }
        }
        return out;
    }

    private static void addLink(List<float[]> out, float[][] loop, int chain, float share, int turn, float random) {
        for (int i = 0; i < SEGMENTS; i++) {
            for (int j = 0; j < SIDES; j++) {
                float[][] corners = {ring(loop, i, j), ring(loop, i + 1, j), ring(loop, i + 1, j + 1), ring(loop, i, j),
                    ring(loop, i + 1, j + 1), ring(loop, i, j + 1)};
                for (float[] c : corners) {
                    out.add(new float[] {c[0], c[1], c[2], 0, 0, chain, share, turn, random, 0, 0, 0, 0, 0, 0, c[3], c[4],
                        c[5]});
                }
            }
        }
    }

    /** A point of the wire's surface: x, y, z, then the normal. */
    private static float[] ring(float[][] loop, int index, int side) {
        int i = index % SEGMENTS;
        float[] prev = loop[(i + SEGMENTS - 1) % SEGMENTS];
        float[] next = loop[(i + 1) % SEGMENTS];
        float tx = next[0] - prev[0];
        float ty = next[1] - prev[1];
        float length = (float) Math.hypot(tx, ty);
        tx /= length;
        ty /= length;
        double angle = Math.PI * 2.0 * (side % SIDES) / SIDES;
        float in = (float) Math.cos(angle);
        float z = (float) Math.sin(angle);
        float nx = -ty * in;
        float ny = tx * in;
        float[] c = loop[i];
        return new float[] {c[0] + nx * WIRE, c[1] + ny * WIRE, z * WIRE, nx, ny, z};
    }

    /** A square with corners at plus and minus one, of the given kind (1 funnel, 3 flash). */
    static List<float[]> square(float kind) {
        float[][] corners = {{-1, -1}, {1, -1}, {1, 1}, {-1, -1}, {1, 1}, {-1, 1}};
        List<float[]> out = new ArrayList<>(6);
        for (float[] c : corners) {
            out.add(new float[] {c[0], c[1], 0, 0, 0, 0, 0, 0, 0, kind, 0, 0, 0, 0, 0, 1, 1, 1});
        }
        return out;
    }
}
