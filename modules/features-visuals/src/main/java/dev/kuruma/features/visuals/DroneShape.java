package dev.kuruma.features.visuals;

import dev.kuruma.render.ModelForms;
import java.util.Random;
import org.joml.Vector3f;

/**
 * The drone's own model for the drone scene's shader (ADR-0271), in its own axes: x forward, y up, z to the right
 * wing, metres, about three and a half long with a two and a half span delta wing. Twelve pieces, as the shader's
 * matrices are indexed: 0 the front fuselage with the warhead (gone in the blast), 1 and 2 the right and left wing
 * with their fins (torn at the shader's cut, the outer parts fly off), 3 the tail with motor and propeller hub (torn
 * at its cut), 4 to 11 the fragments of the skin (they exist only after the blast). The numbers are this client's.
 */
final class DroneShape {

    /** The wing's torn edge and the tail's, as the shader cuts them. */
    static final float CUT_Z = 0.8f;
    static final float CUT_X = -1.1f;
    static final float PROP_X = -1.92f;
    static final int PIECES = 12;
    private static final int F = ModelForms.DRONE_FLOATS;
    private static final int SIDES = 16;
    /** The fuselage's profile: position along x and radius. */
    private static final float[][] PROFILE = {
        {-1.92f, 0.0f}, {-1.86f, 0.05f}, {-1.78f, 0.1f}, {-1.62f, 0.12f}, {-1.5f, 0.15f}, {-1.3f, 0.18f}, {-1.1f, 0.2f},
        {-0.35f, 0.225f}, {0.55f, 0.235f}, {1.27f, 0.22f}, {1.45f, 0.19f}, {1.6f, 0.13f}, {1.72f, 0.06f}, {1.78f, 0.0f}};

    /** The wingtip fin's outline (x, y) in the drone's axes: from the root's leading edge, up and back, then down below. */
    static final float[][] FIN = {
        {-0.84f, 0.0f}, {-1.12f, 0.34f}, {-1.3f, 0.34f}, {-1.3f, -0.13f}, {-1.07f, -0.13f}};
    /** The fin as a fan of triangles over {@link #FIN}. */
    private static final int[][] FIN_TRIANGLES = {{0, 1, 2}, {0, 2, 3}, {0, 3, 4}};

    private DroneShape() {
    }

    private static float radius(float x) {
        for (int i = 1; i < PROFILE.length; i++) {
            if (x <= PROFILE[i][0]) {
                float t = (x - PROFILE[i - 1][0]) / (PROFILE[i][0] - PROFILE[i - 1][0]);
                return PROFILE[i - 1][1] + (PROFILE[i][1] - PROFILE[i - 1][1]) * t;
            }
        }
        return 0.0f;
    }

    /** The model in the layout of {@link ModelForms.Shader#SHAHED} and the middle of each skin plate (pieces 4 to 11). */
    record Model(float[] vertices, Vector3f[] plateCentres) {
    }

    static Model body() {
        SceneMesh mesh = new SceneMesh(F, 6000);
        fuselage(mesh);
        wing(mesh, 1, 1.0f);
        wing(mesh, 2, -1.0f);
        Random random = new Random(136L);
        Vector3f[] centres = new Vector3f[8];
        for (int i = 0; i < 8; i++) {
            centres[i] = plate(mesh, 4 + i, random);
        }
        return new Model(mesh.toArray(), centres);
    }

    /** The propeller's disc, two triangles, in the layout of {@link ModelForms.Shader#SHAHED}; it moves with piece 3. */
    static float[] propeller() {
        SceneMesh mesh = new SceneMesh(F, 6);
        float r = 0.4f;
        float[][] corner = {{-r, -r}, {r, -r}, {r, r}, {-r, -r}, {r, r}, {-r, r}};
        for (float[] c : corner) {
            vertex(mesh, PROP_X, c[0], c[1], -1.0f, 0.0f, 0.0f, 4.0f, 3.0f, 1.0f);
        }
        return mesh.toArray();
    }

    private static void vertex(SceneMesh mesh, float x, float y, float z, float nx, float ny, float nz, float material,
                               float piece, float edge) {
        mesh.add(new float[] {x, y, z, nx, ny, nz, material, piece, edge, 0.0f, x, y, z});
    }

    private static void fuselage(SceneMesh mesh) {
        int rings = 40;
        float x0 = PROFILE[0][0];
        float x1 = PROFILE[PROFILE.length - 1][0];
        for (int i = 0; i < rings; i++) {
            float xa = x0 + (x1 - x0) * i / rings;
            float xb = x0 + (x1 - x0) * (i + 1) / rings;
            float mid = (xa + xb) * 0.5f;
            float piece = mid < CUT_X ? 3.0f : 0.0f;
            float material = mid > 1.27f ? 1.0f : mid < -1.5f ? 4.0f : 0.0f;
            float ra = radius(xa);
            float rb = radius(xb);
            float slope = (rb - ra) / (xb - xa);
            for (int s = 0; s < SIDES; s++) {
                float a0 = s * (float) (Math.PI * 2.0) / SIDES;
                float a1 = (s + 1) * (float) (Math.PI * 2.0) / SIDES;
                float[][] c = {{xa, a0, ra}, {xb, a0, rb}, {xb, a1, rb}, {xa, a0, ra}, {xb, a1, rb}, {xa, a1, ra}};
                for (float[] k : c) {
                    float cy = (float) Math.cos(k[1]);
                    float cz = (float) Math.sin(k[1]);
                    Vector3f n = new Vector3f(-slope, cy, cz).normalize();
                    vertex(mesh, k[0], k[2] * cy, k[2] * cz, n.x, n.y, n.z, material, piece, 1.0f);
                }
            }
        }
    }

    /** One wing of a lens section, with its fin at the tip; {@code side} is +1 for the wing on the +z side (the right one). */
    private static void wing(SceneMesh mesh, int piece, float side) {
        int chord = 8;
        int span = 10;
        for (int surface = 0; surface < 2; surface++) {
            float sign = surface == 0 ? 1.0f : -1.0f;
            for (int a = 0; a < chord; a++) {
                for (int b = 0; b < span; b++) {
                    float[][] c = {{a, b}, {a + 1, b}, {a + 1, b + 1}, {a, b}, {a + 1, b + 1}, {a, b + 1}};
                    Vector3f[] p = new Vector3f[6];
                    for (int k = 0; k < 6; k++) {
                        p[k] = wingPoint(c[k][0] / chord, c[k][1] / span, side, sign);
                    }
                    for (int tri = 0; tri < 2; tri++) {
                        Vector3f n = new Vector3f(p[tri * 3 + 1]).sub(p[tri * 3]).cross(new Vector3f(p[tri * 3 + 2]).sub(p[tri * 3]));
                        if (n.lengthSquared() < 1.0e-12f) {
                            n.set(0.0f, sign, 0.0f);
                        }
                        n.normalize();
                        // the top faces up, the bottom down, whichever way the side's winding turns
                        if (n.y * sign < 0.0f) {
                            n.negate();
                        }
                        for (int k = 0; k < 3; k++) {
                            Vector3f q = p[tri * 3 + k];
                            vertex(mesh, q.x, q.y, q.z, n.x, n.y, n.z, 2.0f, piece, 1.0f);
                        }
                    }
                }
            }
        }
        // the fin at the tip: a swept plate standing mostly above the wing, a short part below (ADR-0493: a fin only
        // below read as a drone flying on its back), two faces
        float z = side * 1.22f;
        for (int face = 0; face < 2; face++) {
            float nz = face == 0 ? 1.0f : -1.0f;
            for (int[] triangle : FIN_TRIANGLES) {
                for (int k = 0; k < 3; k++) {
                    float[] corner = FIN[triangle[face == 0 ? k : 2 - k]];
                    vertex(mesh, corner[0], corner[1], z + nz * 0.012f, 0.0f, 0.0f, nz * side, 3.0f, piece, 1.0f);
                }
            }
        }
    }

    /** A point of the wing: {@code a} along the chord (leading edge 0), {@code b} along the span (root 0). */
    private static Vector3f wingPoint(float a, float b, float side, float sign) {
        float leading = 0.95f + (-0.8f - 0.95f) * b;
        float x = leading + (-1.27f - leading) * a;
        float z = side * (0.2f + 1.05f * b);
        float thick = 0.05f * (1.0f - 0.85f * b);
        float y = sign * thick * (float) Math.sin(Math.PI * a) * 0.9f;
        return new Vector3f(x, y, z);
    }

    /** A torn plate of the skin lying on the fuselage; its edge vertices carry 0 as their share of the inside. */
    private static Vector3f plate(SceneMesh mesh, int piece, Random random) {
        float x0 = -0.9f + random.nextFloat() * 1.9f;
        float length = 0.3f + random.nextFloat() * 0.25f;
        float angle = random.nextFloat() * (float) (Math.PI * 2.0);
        float span = 0.55f + random.nextFloat() * 0.35f;
        int na = 4;
        int nb = 3;
        Vector3f[][] grid = new Vector3f[na + 1][nb + 1];
        float[][] edge = new float[na + 1][nb + 1];
        Vector3f[][] normal = new Vector3f[na + 1][nb + 1];
        for (int a = 0; a <= na; a++) {
            for (int b = 0; b <= nb; b++) {
                boolean rim = a == 0 || b == 0 || a == na || b == nb;
                float fx = x0 + length * (a / (float) na - 0.5f) + (rim ? (random.nextFloat() - 0.5f) * 0.07f : 0.0f);
                float fa = angle + span * (b / (float) nb - 0.5f) + (rim ? (random.nextFloat() - 0.5f) * 0.18f : 0.0f);
                float r = radius(fx) + 0.006f + (rim ? 0.0f : 0.012f * (random.nextFloat()));
                grid[a][b] = new Vector3f(fx, r * (float) Math.cos(fa), r * (float) Math.sin(fa));
                normal[a][b] = new Vector3f(0.0f, (float) Math.cos(fa), (float) Math.sin(fa));
                edge[a][b] = rim ? 0.0f : 1.0f;
            }
        }
        for (int a = 0; a < na; a++) {
            for (int b = 0; b < nb; b++) {
                int[][] c = {{a, b}, {a + 1, b}, {a + 1, b + 1}, {a, b}, {a + 1, b + 1}, {a, b + 1}};
                for (int[] k : c) {
                    Vector3f p = grid[k[0]][k[1]];
                    Vector3f n = normal[k[0]][k[1]];
                    vertex(mesh, p.x, p.y, p.z, n.x, n.y, n.z, 0.0f, piece, edge[k[0]][k[1]]);
                }
            }
        }
        return new Vector3f(grid[na / 2][nb / 2]);
    }

    /** Where the middle of a piece that is not a plate is, in the drone's axes, for spinning it about itself. */
    static Vector3f centre(int piece) {
        return switch (piece) {
            case 1 -> new Vector3f(-1.0f, 0.0f, 1.0f);
            case 2 -> new Vector3f(-1.0f, 0.0f, -1.0f);
            default -> new Vector3f(-1.5f, 0.0f, 0.0f);
        };
    }
}
