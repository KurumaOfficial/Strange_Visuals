package dev.kuruma.features.visuals;

import static dev.kuruma.api.anim.Smoothstep.smooth;

import dev.kuruma.render.ModelForms;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/**
 * The prison scene's geometry and timing (ADR-0270): a flesh gate with a great eye stands behind the dead target,
 * steel spikes are driven into it, its seams tear and the wedges pull into ribbons that wrap the place where the
 * target stood; a cube with eyes forms there, falls, cracks the ground, turns to stone and crumbles. The shader's
 * vertex fields are the reference's; the shapes, their numbers and the scenario are this client's own.
 *
 * <p>Coordinates are in metres from the point on the ground under the target, +y up. The mesh is rebuilt each frame
 * from the scene time. Render thread only.
 */
final class PrisonRig {

    /** Seconds the whole scene takes. */
    static final float DURATION = 8.6f;
    /** Seconds from the start when the cube lands. */
    static final float LAND = 5.55f;
    static final float GATE_OPEN = 0.9f;
    static final float SEAMS_START = 1.8f;
    static final float SEAMS_END = 3.1f;
    static final float TEAR_FIRST = 3.1f;
    static final float TEAR_STEP = 0.1f;
    static final float MORPH = 1.0f;
    static final float FLY_DELAY = 0.15f;
    static final float FLY = 1.3f;
    static final float DIE_APPEAR = 4.2f;
    static final float RETRACT = 4.9f;
    static final float FALL = 5.0f;
    static final float EYES_CLOSE = 6.0f;
    static final float STONE_START = 6.3f;
    static final float STONE_END = 7.4f;
    static final float DISSOLVE_START = 7.5f;
    static final float DISSOLVE_END = 8.4f;
    static final int WEDGES = 12;
    static final int CHUNKS = 10;

    /** Half axes of the great eye, and of the gate's outline. */
    static final float EYE_X = 0.62f;
    static final float EYE_Y = 0.46f;
    static final float GATE_X = 1.9f;
    static final float GATE_Y = 2.5f;
    private static final float HALF_THICK = 0.07f;
    private static final float DIE_HALF = 0.42f;
    private static final float DIE_ROUND = 0.17f;
    private static final float GATE_DISTANCE = 4.2f;
    private static final int F = ModelForms.PRISON_FLOATS;
    private static final float TAU = (float) (Math.PI * 2.0);

    // ---- the scene's fixed numbers (from the seed) -----------------------------------------------------

    final float seed;
    final Vector3f centre = new Vector3f();
    final Vector3f right = new Vector3f();
    final Vector3f up = new Vector3f(0.0f, 1.0f, 0.0f);
    final Vector3f normal = new Vector3f();
    final Vector3f wrap = new Vector3f(0.0f, 0.95f, 0.0f);
    /** The twelve seams' angles in the gate's axes, ascending; the wedges lie between them. */
    final float[] seams = new float[WEDGES];
    private final int[] order = new int[WEDGES];
    private final float[] wiggle = new float[WEDGES];
    private final float[] outerJitter = new float[8];
    private final float[] chunkAngle = new float[CHUNKS];
    private final float[] chunkSize = new float[CHUNKS * 3];

    // ---- what the shader's block gets for this frame ----------------------------------------------------

    float tearing;
    float dissolve;
    float crater;
    float crackReach;
    float crackAlpha;
    float time;
    private float fieldMorph;
    private final SceneMesh mesh = new SceneMesh(F, 9000);
    private final float[] v = new float[F];
    private final Vector3f eye = new Vector3f();

    /**
     * @param towards the horizontal unit direction from the viewer to the target; the gate stands that far beyond it
     */
    PrisonRig(float seed, float towardsX, float towardsZ) {
        this.seed = seed;
        Vector3f d = new Vector3f(towardsX, 0.0f, towardsZ);
        if (d.lengthSquared() < 1.0e-6f) {
            d.set(0.0f, 0.0f, 1.0f);
        }
        d.normalize();
        right.set(d).cross(up).normalize();
        normal.set(d).negate();
        centre.set(d).mul(GATE_DISTANCE).add(0.0f, GATE_Y, 0.0f);
        java.util.Random random = new java.util.Random(Float.floatToIntBits(seed) * 2654435761L);
        float angle = random.nextFloat() * TAU / WEDGES;
        for (int i = 0; i < WEDGES; i++) {
            seams[i] = angle;
            angle += TAU / WEDGES * (0.7f + 0.6f * random.nextFloat());
        }
        float scale = TAU / (angle - seams[0]);
        for (int i = 0; i < WEDGES; i++) {
            seams[i] = seams[0] + (seams[i] - seams[0]) * scale;
            order[i] = (i * 5) % WEDGES;
            wiggle[i] = random.nextFloat() * 2.0f - 1.0f;
        }
        for (int i = 0; i < outerJitter.length; i++) {
            outerJitter[i] = random.nextFloat() * TAU;
        }
        for (int i = 0; i < CHUNKS; i++) {
            chunkAngle[i] = (i + 0.2f + 0.6f * random.nextFloat()) * TAU / CHUNKS;
            chunkSize[i * 3] = 0.3f + 0.2f * random.nextFloat();
            chunkSize[i * 3 + 1] = 0.2f + 0.15f * random.nextFloat();
            chunkSize[i * 3 + 2] = 0.22f + 0.1f * random.nextFloat();
        }
    }

    // ---- small helpers -----------------------------------------------------------------------------

    private static float easeOutBack(float x) {
        float k = x - 1.0f;
        return 1.0f + 2.70158f * k * k * k + 1.70158f * k * k;
    }

    /** The gate's outline radius multiplier at angle {@code a}: an uneven edge. */
    float outline(float a) {
        return 0.93f + 0.045f * (float) Math.cos(3.0f * a + outerJitter[0]) - 0.04f * Math.abs((float) Math.sin(5.0f * a + outerJitter[1]));
    }

    /** A point of the gate's plane between the eye's edge (u = 0) and the outline (u = 1) at angle {@code a}. */
    private void plane(float u, float a, float[] out) {
        float c = (float) Math.cos(a);
        float s = (float) Math.sin(a);
        float k = outline(a);
        float ix = EYE_X * c;
        float iy = EYE_Y * s;
        out[0] = ix + (GATE_X * k * c - ix) * u;
        out[1] = iy + (GATE_Y * k * s - iy) * u;
    }

    /** A point in the gate's axes ({@code gx} right, {@code gy} up, {@code gz} out of the face) in the scene. */
    private Vector3f world(float gx, float gy, float gz, Vector3f out) {
        return out.set(centre).fma(gx, right).fma(gy, up).fma(gz, normal);
    }

    // ---- the frame ------------------------------------------------------------------------------------

    /** Scene time of a wedge's tearing off; wedges tear one after another in a scrambled order. */
    float tearTime(int wedge) {
        return TEAR_FIRST + order[wedge] * TEAR_STEP;
    }

    /**
     * Builds the mesh for scene time {@code t}; {@code viewer} is where the camera is, in scene coordinates, so
     * the eyes can look at it. Fills the numbers the ground and the block need.
     */
    void build(float t, Vector3f viewer) {
        time = t;
        eye.set(viewer);
        mesh.clear();
        tearing = smooth(SEAMS_START, SEAMS_END, t);
        float stone = smooth(STONE_START, STONE_END, t);
        dissolve = smooth(DISSOLVE_START, DISSOLVE_END, t);
        float since = t - LAND;
        crater = since < 0.0f ? 0.0f : 0.95f * (1.0f - (float) Math.exp(-since * 9.0f));
        crackReach = since < 0.0f ? 0.0f : 6.8f * (1.0f - (float) Math.exp(-since * 1.5f));
        crackAlpha = since < 0.0f ? 0.0f : Math.min(1.0f, since * 6.0f) * (1.0f - smooth(7.7f, DURATION, t));
        float gateScale = 0.12f + 0.88f * easeOutBack(smooth(0.0f, GATE_OPEN, t));
        gateScale = Math.max(gateScale, 0.05f);
        if (t < 4.5f) {
            gate(t, gateScale);
        }
        if (t >= DIE_APPEAR && t < DURATION) {
            die(t, stone);
        }
    }

    float[] vertices() {
        return mesh.toArray();
    }

    /** The vertices of the last {@link #build} in the rig's own array ({@link #count()} of them, no copy): for drawing at once. */
    float[] data() {
        return mesh.data();
    }

    int count() {
        return mesh.count();
    }

    // ---- vertices ------------------------------------------------------------------------------------

    private void put(Vector3f p, Vector3f n, float fx, float fy, float fz, float fw, float mx, float my, float mz,
                     float mw, float lx, float ly, float lz, float lw, Vector3f hull, float ox, float oy, float oz) {
        v[0] = p.x;
        v[1] = p.y;
        v[2] = p.z;
        v[3] = n.x;
        v[4] = n.y;
        v[5] = n.z;
        v[6] = fx;
        v[7] = fy;
        v[8] = fz;
        v[9] = fw;
        v[10] = mx;
        v[11] = my;
        v[12] = mz;
        v[13] = mw;
        v[14] = lx;
        v[15] = ly;
        v[16] = lz;
        v[17] = lw;
        v[18] = hull.x;
        v[19] = hull.y;
        v[20] = hull.z;
        v[21] = ox;
        v[22] = oy;
        v[23] = oz;
        mesh.add(v);
    }

    /** One vertex of a quad's four corners; the quad's flat normal is shared. */
    private record Corner(float x, float y, float z, float fx, float fy, float lx, float ly, float lz) {
    }

    // ---- the gate -------------------------------------------------------------------------------------

    private void gate(float t, float gateScale) {
        float eyeOpen = smooth(1.2f, 1.9f, t) * (1.0f - smooth(3.5f, 3.95f, t));
        float run = smooth(1.5f, 3.1f, t);
        float eyeScale = gateScale * (1.0f - smooth(3.8f, 4.3f, t));
        if (eyeScale > 0.01f) {
            eyeball(eyeScale, eyeOpen, run);
        }
        spikes(t, gateScale);
        for (int i = 0; i < WEDGES; i++) {
            wedge(i, t, gateScale, run);
        }
        chunks(t, gateScale);
    }

    private void eyeball(float scale, float open, float run) {
        int rings = 5;
        int sectors = 24;
        Vector3f p = new Vector3f();
        Vector3f n = new Vector3f();
        Vector3f toEye = new Vector3f(eye).sub(centre);
        float dx = toEye.dot(right);
        float dy = toEye.dot(up);
        float len = (float) Math.sqrt(dx * dx + dy * dy) + 1.0e-4f;
        float reach = Math.min(1.0f, len / 3.0f);
        float gazeX = dx / len * reach;
        float gazeY = dy / len * reach;
        for (int i = 0; i < rings; i++) {
            float r0 = 0.985f * i / rings;
            float r1 = 0.985f * (i + 1) / rings;
            for (int j = 0; j < sectors; j++) {
                float a0 = j * TAU / sectors;
                float a1 = (j + 1) * TAU / sectors;
                eyeVertex(r0, a0, scale, open, gazeX, gazeY, run, p, n);
                eyeVertex(r1, a0, scale, open, gazeX, gazeY, run, p, n);
                eyeVertex(r1, a1, scale, open, gazeX, gazeY, run, p, n);
                eyeVertex(r0, a0, scale, open, gazeX, gazeY, run, p, n);
                eyeVertex(r1, a1, scale, open, gazeX, gazeY, run, p, n);
                eyeVertex(r0, a1, scale, open, gazeX, gazeY, run, p, n);
            }
        }
    }

    private void eyeVertex(float rho, float a, float scale, float open, float gazeX, float gazeY, float run,
                           Vector3f p, Vector3f n) {
        float x = EYE_X * rho * (float) Math.cos(a);
        float y = EYE_Y * rho * (float) Math.sin(a);
        float bulge = 0.24f;
        float zz = bulge * (float) Math.sqrt(Math.max(0.0f, 1.0f - rho * rho)) + HALF_THICK;
        float denom = (float) Math.sqrt(Math.max(1.0e-3f, 1.0f - rho * rho));
        float nx = bulge * x / (EYE_X * EYE_X) / denom;
        float ny = bulge * y / (EYE_Y * EYE_Y) / denom;
        n.set(right).mul(nx).fma(ny, up).fma(1.0f, normal).normalize();
        world(x * scale, y * scale, zz * scale, p);
        put(p, n, x, y, EYE_X, EYE_Y, 4.0f, 0.0f, 0.3f, open, gazeX, gazeY, 0.25f * EYE_Y * run, 0.0f, n, 0.0f, 0.0f, 0.0f);
    }

    /** The ribbon's four control points and the scratch vectors the wedge methods work in. */
    private final Vector3f[] ctl = {new Vector3f(), new Vector3f(), new Vector3f(), new Vector3f()};
    private final Vector3f scratchA = new Vector3f();
    private final Vector3f scratchB = new Vector3f();
    private final Vector3f scratchC = new Vector3f();
    private final Vector3f scratchD = new Vector3f();
    private final float[] xy = new float[2];

    /** The middle angle and half span of wedge {@code i}. */
    private float mid(int i) {
        float a = seams[i];
        float b = i + 1 < WEDGES ? seams[i + 1] : seams[0] + TAU;
        return (a + b) * 0.5f;
    }

    private float half(int i) {
        float a = seams[i];
        float b = i + 1 < WEDGES ? seams[i + 1] : seams[0] + TAU;
        return (b - a) * 0.5f;
    }

    /** Where the wedge's ribbon wraps the target: a spiral round {@link #wrap}. */
    private Vector3f wrapPoint(int i, Vector3f out) {
        float k = order[i] / (float) (WEDGES - 1);
        float a = i * 2.4f + 0.7f * wiggle[i];
        float radius = 0.5f + 0.12f * wiggle[i];
        return out.set(wrap.x + radius * (float) Math.cos(a), 0.15f + 1.65f * k, wrap.z + radius * (float) Math.sin(a));
    }

    /** Sets the ribbon's four control points for wedge {@code i}; returns the retract share. */
    private float controls(int i, float t, float[] flyOut) {
        float fly = smooth(0.0f, 1.0f, (t - tearTime(i) - FLY_DELAY) / FLY);
        float retract = smooth(0.0f, 1.0f, (t - RETRACT - 0.04f * order[i]) / 0.8f);
        flyOut[0] = fly;
        // root at the eye's rim, end where the wedge's outline was, then at its place round the target
        plane(0.0f, mid(i), xy);
        world(xy[0] * 1.06f, xy[1] * 1.06f, HALF_THICK + 0.08f, ctl[0]);
        plane(1.0f, mid(i), xy);
        Vector3f start = world(xy[0], xy[1], 0.0f, scratchA);
        Vector3f end = wrapPoint(i, scratchB);
        ctl[3].set(start).lerp(end, fly);
        Vector3f dc = scratchC.set(0.0f, DIE_HALF + 0.55f, 0.0f);
        ctl[3].lerp(dc, retract);
        ctl[0].lerp(dc, retract);
        float swirl = (float) Math.sin(t * 2.6f + i) * 0.35f * fly * (1.0f - retract);
        ctl[1].set(ctl[0]).fma(1.7f * (1.0f - 0.4f * retract), normal).fma(wiggle[i] * 0.9f, right)
            .fma(0.4f * wiggle[i], up);
        ctl[2].set(ctl[3]).fma(0.9f, scratchD.set(centre).sub(ctl[3]).normalize())
            .fma(swirl, right).fma(0.35f * wiggle[i] * fly, up);
        ctl[2].lerp(ctl[3], retract * 0.8f);
        return retract;
    }

    private void bezier(float u, Vector3f out, Vector3f tangent) {
        float w = 1.0f - u;
        out.set(ctl[0]).mul(w * w * w).fma(3.0f * w * w * u, ctl[1]).fma(3.0f * w * u * u, ctl[2]).fma(u * u * u, ctl[3]);
        tangent.set(ctl[1]).sub(ctl[0]).mul(3.0f * w * w).fma(6.0f * w * u, scratchD.set(ctl[2]).sub(ctl[1]))
            .fma(3.0f * u * u, scratchD.set(ctl[3]).sub(ctl[2]));
        if (tangent.lengthSquared() < 1.0e-8f) {
            tangent.set(0.0f, 1.0f, 0.0f);
        }
        tangent.normalize();
    }

    private float ribbonHalfWidth(float u, float retract) {
        return (0.17f - 0.12f * (float) Math.pow(u, 0.7f)) * (1.0f - retract);
    }

    private float ribbonLength() {
        float length = 0.0f;
        Vector3f a = new Vector3f();
        Vector3f b = new Vector3f();
        Vector3f tangent = new Vector3f();
        bezier(0.0f, a, tangent);
        for (int k = 1; k <= 6; k++) {
            bezier(k / 6.0f, b, tangent);
            length += a.distance(b);
            a.set(b);
        }
        return Math.max(length, 0.05f);
    }

    private void wedge(int i, float t, float gateScale, float run) {
        float tear = tearTime(i);
        float morph = smooth(0.0f, 1.0f, (t - tear) / MORPH);
        float[] fly = new float[1];
        float retract = controls(i, t, fly);
        if (retract >= 0.999f) {
            return;
        }
        float length = ribbonLength();
        // a wedge is a slab: its two faces, its outer edge and its two sides
        slab(i, morph, retract, length, gateScale, run, 1.0f, 0);   // front, s = +1
        slab(i, morph, retract, length, gateScale, run, -1.0f, 0);  // back, s = -1
        slab(i, morph, retract, length, gateScale, run, 0.0f, 1);   // outer edge, u = 1
        slab(i, morph, retract, length, gateScale, run, 0.0f, 2);   // side v = -1
        slab(i, morph, retract, length, gateScale, run, 0.0f, 3);   // side v = +1
        if (morph > 0.55f) {
            ribbonCube(i, t, morph, retract);
        }
    }

    private final Vector3f pa = new Vector3f();
    private final Vector3f pb = new Vector3f();
    private final Vector3f pc = new Vector3f();
    private final Vector3f pd = new Vector3f();
    private final Vector3f tangent = new Vector3f();
    private final Vector3f side = new Vector3f();
    private final Vector3f flat = new Vector3f();
    private final Vector3f out = new Vector3f();

    /** The wedge's point at slab parameters (u radial 0..1, v across -1..1, s thickness -1..1). */
    private void slabPoint(int i, float u, float v, float s, float morph, float retract, float gateScale, Vector3f result) {
        float a = mid(i) + v * half(i);
        plane(u, a, xy);
        world(xy[0] * gateScale, xy[1] * gateScale, s * HALF_THICK * gateScale, result);
        if (morph <= 0.0f) {
            return;
        }
        bezier(u, pd, tangent);
        side.set(0.0f, 1.0f, 0.0f);
        if (Math.abs(tangent.y) > 0.92f) {
            side.set(1.0f, 0.0f, 0.0f);
        }
        side.cross(tangent).normalize();
        flat.set(tangent).cross(side).normalize();
        pd.fma(v * ribbonHalfWidth(u, retract), side).fma(s * 0.03f * (1.0f - retract), flat);
        result.lerp(pd, morph);
    }

    /** The slab's points and their parameters, the largest a slab needs (8 by 3 quads), written afresh by every slab. */
    private static final int GRID_A = 9;
    private static final int GRID_B = 4;
    private final Vector3f[][] grid = newGrid();
    private final float[][][] uvs = new float[GRID_A][GRID_B][3];
    /** The four corners of the quad being written, in the order its winding needs, and the vectors of its normal. */
    private final Vector3f[] quadPoints = new Vector3f[4];
    private final float[][] quadUvs = new float[4][];
    private final Vector3f normalOf = new Vector3f();
    private final Vector3f edgeA = new Vector3f();
    private final Vector3f edgeB = new Vector3f();
    private static final int[] QUAD_ORDER = {0, 1, 2, 3};
    private static final int[] QUAD_ORDER_FLIPPED = {0, 3, 2, 1};
    /** A quad's two triangles over its four corners. */
    private static final int[] TRIANGLES = {0, 1, 2, 0, 2, 3};

    private static Vector3f[][] newGrid() {
        Vector3f[][] cells = new Vector3f[GRID_A][GRID_B];
        for (Vector3f[] row : cells) {
            for (int b = 0; b < row.length; b++) {
                row[b] = new Vector3f();
            }
        }
        return cells;
    }

    private void slab(int i, float morph, float retract, float length, float gateScale, float run, float s, int kind) {
        int na = kind == 1 ? 3 : 8;
        int nb = kind == 0 ? 3 : 1;
        for (int a = 0; a <= na; a++) {
            for (int b = 0; b <= nb; b++) {
                float fa = a / (float) na;
                float fb = b / (float) nb;
                float u;
                float vv;
                float ss;
                switch (kind) {
                    case 0 -> { u = fa; vv = fb * 2.0f - 1.0f; ss = s; }
                    case 1 -> { u = 1.0f; vv = fa * 2.0f - 1.0f; ss = fb * 2.0f - 1.0f; }
                    case 2 -> { u = fa; vv = -1.0f; ss = fb * 2.0f - 1.0f; }
                    default -> { u = fa; vv = 1.0f; ss = fb * 2.0f - 1.0f; }
                }
                uvs[a][b][0] = u;
                uvs[a][b][1] = vv;
                uvs[a][b][2] = ss;
                slabPoint(i, u, vv, ss, morph, retract, gateScale, grid[a][b]);
            }
        }
        // which way the quads' winding must go to face outward
        float[] mid = uvs[na / 2][nb / 2];
        // the probes: a step along the slab's first and second parameter and one out of its face
        float daX = kind == 1 ? 0.0f : 0.05f;
        float daY = kind == 1 ? 0.05f : 0.0f;
        float dbY = kind == 0 ? 0.05f : 0.0f;
        float dbZ = kind == 0 ? 0.0f : 0.05f;
        float awayX = kind == 1 ? 0.1f : 0.0f;
        float awayY = kind == 2 ? -0.1f : kind == 3 ? 0.1f : 0.0f;
        float awayZ = kind == 0 ? s * 0.1f : 0.0f;
        slabPoint(i, mid[0], mid[1], mid[2], morph, retract, gateScale, pa);
        slabPoint(i, mid[0] + awayX, mid[1] + awayY, mid[2] + awayZ, morph, retract, gateScale, pb);
        slabPoint(i, mid[0] + daX, mid[1] + daY, mid[2] + 0.0f, morph, retract, gateScale, pc);
        slabPoint(i, mid[0] + 0.0f, mid[1] + dbY, mid[2] + dbZ, morph, retract, gateScale, pd);
        pb.sub(pa);
        pc.sub(pa);
        pd.sub(pa);
        boolean flip = normalOf.set(pc).cross(pd).dot(pb) < 0.0f;
        boolean ribbon = morph > 0.0f;
        int[] order = flip ? QUAD_ORDER_FLIPPED : QUAD_ORDER;
        for (int a = 0; a < na; a++) {
            for (int b = 0; b < nb; b++) {
                Vector3f p00 = grid[a][b];
                Vector3f p10 = grid[a + 1][b];
                Vector3f p11 = grid[a + 1][b + 1];
                Vector3f p01 = grid[a][b + 1];
                float[] q00 = uvs[a][b];
                float[] q10 = uvs[a + 1][b];
                float[] q11 = uvs[a + 1][b + 1];
                float[] q01 = uvs[a][b + 1];
                Vector3f n = normalOf.set(p10).sub(p00).cross(edgeB.set(p01).sub(p00));
                if (n.lengthSquared() < 1.0e-12f) {
                    n.set(edgeA.set(p11).sub(p10).cross(edgeB.set(p01).sub(p11)));
                }
                if (n.lengthSquared() < 1.0e-12f) {
                    continue;
                }
                n.normalize();
                if (flip) {
                    n.negate();
                }
                float flag = kind == 0 ? (s > 0 ? 1.0f : 0.0f) : -1.0f;
                // the corners p00, p10, p11, p01 (p00, p01, p11, p10 when the winding is flipped), with their parameters
                quadPoints[0] = p00;
                quadPoints[1] = p10;
                quadPoints[2] = p11;
                quadPoints[3] = p01;
                quadUvs[0] = q00;
                quadUvs[1] = q10;
                quadUvs[2] = q11;
                quadUvs[3] = q01;
                for (int k : TRIANGLES) {
                    float[] q = quadUvs[order[k]];
                    Vector3f point = quadPoints[order[k]];
                    plane(q[0], mid(i) + q[1] * half(i), xy);
                    if (ribbon) {
                        float hw = Math.max(ribbonHalfWidth(q[0], retract), 1.0e-3f);
                        put(point, n, q[1] * hw, (q[0] - 0.5f) * length, hw, length * 0.5f, 1.0f, seed + i * 0.071f, 0.0f,
                            0.0f, 0.0f, 0.0f, 0.0f, 1.0f - smooth(0.1f, 0.9f, morph), n, q[1], q[0] * 2.0f - 1.0f, 0.0f);
                    } else {
                        put(point, n, xy[0], xy[1], GATE_X, GATE_Y, 3.0f, 0.0f, flag, 0.0f, EYE_X, EYE_Y, 1.1f * run, 0.0f,
                            n, q[1], q[0] * 2.0f - 1.0f, 0.0f);
                    }
                }
            }
        }
    }

    private void ribbonCube(int i, float t, float morph, float retract) {
        bezier(1.0f, pa, tangent);
        side.set(0.0f, 1.0f, 0.0f);
        if (Math.abs(tangent.y) > 0.92f) {
            side.set(1.0f, 0.0f, 0.0f);
        }
        side.cross(tangent).normalize();
        flat.set(tangent).cross(side).normalize();
        float grow = smooth(0.55f, 1.0f, morph) * (1.0f - retract);
        float open = smooth(0.0f, 1.0f, (t - tearTime(i) - 1.2f) / 0.5f);
        int eyes = 1 + i % 3;
        box(pa, side, flat, tangent, 0.075f * grow, 0.075f * grow, 0.11f * grow, 0.0f, seed + i * 0.13f, 10.0f + eyes, open,
            0.0f, 0.0f);
    }

    // ---- boxes (chunks of the gate, small cubes at ribbons' ends) -------------------------------------

    /** The corners of a face's two triangles, in units of its half sizes. */
    private static final int[][] BOX_CORNERS = {{-1, -1}, {1, -1}, {1, 1}, {-1, -1}, {1, 1}, {-1, 1}};

    /**
     * A box with its axes {@code ax, ay, az} (a right-handed set) and half sizes; each face carries its own
     * position and half sizes in the face plane so that the shader can draw its edge line and its eyes.
     */
    private void box(Vector3f centreAt, Vector3f ax, Vector3f ay, Vector3f az, float hx, float hy, float hz, float material,
                     float faceSeed, float eyeCode, float open, float gazeX, float gazeY) {
        if (hx < 1.0e-3f || hy < 1.0e-3f || hz < 1.0e-3f) {
            return;
        }
        Vector3f[] axes = {ax, ay, az};
        float[] half = {hx, hy, hz};
        Vector3f p = new Vector3f();
        Vector3f n = new Vector3f();
        Vector3f hull = new Vector3f();
        for (int k = 0; k < 3; k++) {
            for (int sign = -1; sign <= 1; sign += 2) {
                int ia = (k + 1) % 3;
                int ib = (k + 2) % 3;
                if (sign < 0) {
                    int tmp = ia;
                    ia = ib;
                    ib = tmp;
                }
                n.set(axes[k]).mul(sign);
                float ha = half[ia];
                float hb = half[ib];
                float seedHere = faceSeed + (k * 2 + (sign + 1) / 2) * 0.0137f;
                for (int[] c : BOX_CORNERS) {
                    p.set(centreAt).fma(sign * half[k], axes[k]).fma(c[0] * ha, axes[ia]).fma(c[1] * hb, axes[ib]);
                    hull.set(axes[k]).mul(sign * half[k]).fma(c[0] * ha, axes[ia]).fma(c[1] * hb, axes[ib]).normalize();
                    put(p, n, c[0] * ha, c[1] * hb, ha, hb, material, seedHere, eyeCode, open, gazeX, gazeY, 0.0f, 0.0f,
                        hull, c[0], c[1], 0.0f);
                }
            }
        }
    }

    private void chunks(float t, float gateScale) {
        Vector3f c = new Vector3f();
        Vector3f ax = new Vector3f();
        Vector3f ay = new Vector3f();
        Vector3f az = new Vector3f();
        for (int i = 0; i < CHUNKS; i++) {
            float a = chunkAngle[i];
            int wedge = 0;
            for (int w = 0; w < WEDGES; w++) {
                float lo = seams[w];
                float hi = w + 1 < WEDGES ? seams[w + 1] : seams[0] + TAU;
                float aa = a;
                while (aa < seams[0]) {
                    aa += TAU;
                }
                while (aa >= seams[0] + TAU) {
                    aa -= TAU;
                }
                if (aa >= lo && aa < hi) {
                    wedge = w;
                }
            }
            float fall = t - tearTime(wedge);
            plane(1.0f, a, xy);
            float px = xy[0] * 1.04f * gateScale;
            float py = xy[1] * 1.04f * gateScale;
            float yaw = (float) Math.atan2(xy[1] / GATE_Y, xy[0] / GATE_X);
            float size = 1.0f;
            float dropY = 0.0f;
            float tumble = 0.0f;
            if (fall > 0.0f) {
                dropY = -4.9f * fall * fall;
                tumble = fall * (1.5f + i * 0.2f);
                float groundY = -(centre.y + py) + chunkSize[i * 3 + 1];
                if (dropY < groundY) {
                    dropY = groundY;
                    size = 1.0f - smooth(0.0f, 0.8f, fall - (float) Math.sqrt(-2.0f * groundY / 9.8f));
                }
            }
            if (size < 0.01f || t > 4.6f) {
                continue;
            }
            world(px, py, 0.0f, c);
            c.y += dropY;
            Quaternionf q = new Quaternionf().rotateAxis(yaw + tumble, normal.x, normal.y, normal.z)
                .rotateAxis(tumble * 0.7f, right.x, right.y, right.z);
            ax.set(right).rotate(q);
            ay.set(up).rotate(q);
            az.set(normal).rotate(q);
            box(c, ax, ay, az, chunkSize[i * 3] * size * gateScale, chunkSize[i * 3 + 1] * size * gateScale,
                chunkSize[i * 3 + 2] * size * gateScale, 0.0f, seed * 3.0f + i * 0.31f, 0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    // ---- spikes --------------------------------------------------------------------------------------

    private void spikes(float t, float gateScale) {
        int sides = 8;
        float length = 1.05f;
        float radius = 0.065f;
        Vector3f base = new Vector3f();
        Vector3f dir = new Vector3f();
        Vector3f ringA = new Vector3f();
        Vector3f ringB = new Vector3f();
        Vector3f n = new Vector3f();
        Vector3f tip = new Vector3f();
        Vector3f p0 = new Vector3f();
        Vector3f p1 = new Vector3f();
        for (int i = 0; i < 4; i++) {
            float sx = i % 2 == 0 ? -1.0f : 1.0f;
            float sy = i < 2 ? 1.0f : -1.0f;
            float driven = smooth(0.0f, 1.0f, (t - 1.0f - 0.12f * i) / 0.7f);
            world(sx * 1.12f * EYE_X * gateScale, sy * 1.22f * EYE_Y * gateScale, HALF_THICK * gateScale, base);
            dir.set(normal).fma(0.5f * sx, right).fma(0.35f * sy, up).normalize();
            base.fma((1.0f - driven) * 1.6f, dir);
            ringA.set(right).fma(-right.dot(dir), dir).normalize();
            ringB.set(dir).cross(ringA).normalize();
            tip.set(base).fma(length, dir);
            for (int s = 0; s < sides; s++) {
                float a0 = s * TAU / sides;
                float a1 = (s + 1) * TAU / sides;
                float am = (a0 + a1) * 0.5f;
                p0.set(base).fma((float) Math.cos(a0) * radius, ringA).fma((float) Math.sin(a0) * radius, ringB);
                p1.set(base).fma((float) Math.cos(a1) * radius, ringA).fma((float) Math.sin(a1) * radius, ringB);
                n.set(ringA).mul((float) Math.cos(am)).fma((float) Math.sin(am), ringB).fma(radius / length, dir).normalize();
                put(p0, n, radius * (float) Math.cos(a0), 0.0f, radius, length * 0.5f, 5.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f,
                    0.0f, 0.0f, n, 0.0f, 0.0f, 0.0f);
                put(p1, n, radius * (float) Math.cos(a1), 0.0f, radius, length * 0.5f, 5.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f,
                    0.0f, 0.0f, n, 0.0f, 0.0f, 0.0f);
                put(tip, n, 0.0f, length, radius, length * 0.5f, 5.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, n, 0.0f,
                    0.0f, 0.0f);
            }
        }
    }

    // ---- the cube ------------------------------------------------------------------------------------

    /** Dots on the six faces in the order +x, -x, +y, -y, +z, -z; opposite faces make seven. */
    private static final int[] DOTS = {2, 5, 1, 6, 3, 4};
    private static final float[][][] FACE_AXES = {
        {{0, 0, -1}, {0, 1, 0}, {1, 0, 0}}, {{0, 0, 1}, {0, 1, 0}, {-1, 0, 0}},
        {{1, 0, 0}, {0, 0, -1}, {0, 1, 0}}, {{1, 0, 0}, {0, 0, 1}, {0, -1, 0}},
        {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}, {{-1, 0, 0}, {0, 1, 0}, {0, 0, -1}}};
    /** The two triangles of a sample cell by the offsets of their corners from its first sample, along a and along b. */
    private static final int[] DIE_CORNER_A = {0, 1, 1, 0, 1, 0};
    private static final int[] DIE_CORNER_B = {0, 0, 1, 0, 1, 1};
    private static final float[] SAMPLES = {-1.0f, -0.97f, -0.9f, -0.82f, -0.5f, 0.0f, 0.5f, 0.82f, 0.9f, 0.97f, 1.0f};

    /** Where the cube stands and how it is turned at scene time {@code t}. */
    float dieHeight(float t) {
        if (t < FALL) {
            return DIE_HALF + 0.55f + 0.05f * (float) Math.sin(t * 5.0f);
        }
        float fall = (t - FALL) / (LAND - FALL);
        if (fall < 1.0f) {
            float top = DIE_HALF + 0.55f;
            return DIE_HALF + (top - DIE_HALF) * (1.0f - fall * fall);
        }
        float since = t - LAND;
        return DIE_HALF + 0.07f * (float) Math.exp(-since * 6.0f) * Math.abs((float) Math.sin(since * 14.0f));
    }

    float dieScale(float t) {
        return easeOutBack(smooth(DIE_APPEAR, DIE_APPEAR + 0.45f, t));
    }

    private Quaternionf dieTurn(float t) {
        float rest = Math.max(0.0f, LAND - t);
        float since = Math.max(0.0f, t - LAND);
        float wobble = 0.06f * (float) Math.exp(-since * 5.0f) * (float) Math.sin(since * 18.0f);
        return new Quaternionf().rotateY(0.55f + rest * 1.6f).rotateX(rest * 0.9f + wobble).rotateZ(rest * 0.6f - wobble);
    }

    private void die(float t, float stone) {
        float scale = dieScale(t);
        if (scale < 0.01f) {
            return;
        }
        float open = smooth(DIE_APPEAR + 0.4f, DIE_APPEAR + 1.0f, t) * (1.0f - smooth(EYES_CLOSE, EYES_CLOSE + 0.5f, t));
        float stoneLevel = stone <= 0.0f ? -9.0f : stone >= 1.0f ? 9.0f : -1.6f + 3.2f * stone;
        Quaternionf q = dieTurn(t);
        Vector3f centreAt = new Vector3f(0.0f, dieHeight(t), 0.0f);
        Vector3f toEye = new Vector3f(eye).sub(centreAt);
        Quaternionf inverse = new Quaternionf(q).invert();
        toEye.rotate(inverse).normalize();
        Vector3f an = new Vector3f();
        Vector3f bn = new Vector3f();
        Vector3f nn = new Vector3f();
        Vector3f p = new Vector3f();
        Vector3f local = new Vector3f();
        Vector3f nl = new Vector3f();
        Vector3f turned = new Vector3f();
        float inner = 1.0f - DIE_ROUND;
        float[] e = new float[3];
        for (int f = 0; f < 6; f++) {
            float[][] axes = FACE_AXES[f];
            an.set(axes[0][0], axes[0][1], axes[0][2]);
            bn.set(axes[1][0], axes[1][1], axes[1][2]);
            nn.set(axes[2][0], axes[2][1], axes[2][2]);
            float gazeX = Math.clamp(toEye.dot(an) * 1.3f, -1.0f, 1.0f);
            float gazeY = Math.clamp(toEye.dot(bn) * 1.3f, -1.0f, 1.0f);
            float faceSeed = seed * 5.0f + f * 0.173f;
            int n = SAMPLES.length - 1;
            for (int a = 0; a < n; a++) {
                for (int b = 0; b < n; b++) {
                    for (int k = 0; k < DIE_CORNER_A.length; k++) {
                        float sa = SAMPLES[a + DIE_CORNER_A[k]];
                        float sb = SAMPLES[b + DIE_CORNER_B[k]];
                        // the cube's surface point, then rounded: the inner box's nearest point plus a radius outwards
                        local.set(an).mul(sa).fma(sb, bn).add(nn);
                        float ix = Math.clamp(local.x, -inner, inner);
                        float iy = Math.clamp(local.y, -inner, inner);
                        float iz = Math.clamp(local.z, -inner, inner);
                        e[0] = local.x - ix;
                        e[1] = local.y - iy;
                        e[2] = local.z - iz;
                        float len = (float) Math.sqrt(e[0] * e[0] + e[1] * e[1] + e[2] * e[2]);
                        nl.set(len > 1.0e-6f ? e[0] / len : nn.x, len > 1.0e-6f ? e[1] / len : nn.y,
                            len > 1.0e-6f ? e[2] / len : nn.z);
                        p.set(ix + nl.x * DIE_ROUND, iy + nl.y * DIE_ROUND, iz + nl.z * DIE_ROUND).mul(DIE_HALF * scale);
                        p.rotate(q).add(centreAt);
                        Vector3f world = turned.set(nl).rotate(q);
                        put(p, world, sa * DIE_HALF, sb * DIE_HALF, DIE_HALF, DIE_HALF, 2.0f, faceSeed, DOTS[f], open, gazeX * 0.8f,
                            gazeY * 0.8f, stoneLevel, 0.0f, world, local.x, local.y, local.z);
                    }
                }
            }
        }
    }
}
