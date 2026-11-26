package dev.kuruma.features.visuals;

import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 * A pair of feathered wings in a local frame: on each side three rows of feathers - 9 primaries,
 * 8 secondaries, 11 coverts - hung from a curved arm bone, and the bone itself as a tapering tube.
 * Feathers are double vanes with a lit body and rim light; the beat lifts the bone and curls the
 * vanes.
 */
final class FeatherWings {

    /**
     * One row of feathers: how many, the stretch of the bone they hang from (0 shoulder, 1 tip),
     * the shortest and longest feather as shares of the span, and the seed of their length jitter.
     */
    private record Row(int count, float boneFrom, float boneTo, float shortest, float longest, int seed) {
    }

    private static final Row[] ROWS = {
        new Row(9, 0.42f, 1.0f, 0.62f, 1.0f, 3),
        new Row(8, 0.14f, 0.5f, 0.34f, 0.78f, 41),
        new Row(11, 0.0f, 0.34f, 0.15f, 0.55f, 77),
    };
    private static final int VANE_STEPS = 4;
    private static final int BONE_SIDES = 9;
    private static final int BONE_RINGS = 12;
    /** Most quads a pair puts into the depth-writing and into the light layers. */
    static final int QUADS = 2 * ((9 + 8 + 11) * VANE_STEPS * 2 + BONE_RINGS * BONE_SIDES);

    private final GlowMesh mesh;
    private final Tube tube;
    private final Vector3f root = new Vector3f();
    private final Vector3f ahead = new Vector3f();
    private final Vector3f quill = new Vector3f();
    private final Vector3f along = new Vector3f();
    private final Vector3f curlAxis = new Vector3f();
    private final Vector3f inner = new Vector3f();
    private final Vector3f outer = new Vector3f();
    private final Vector3f middleNormal = new Vector3f();
    private final Vector3f edgeNormal = new Vector3f();
    private final Vector3f[] quad = {new Vector3f(), new Vector3f(), new Vector3f(), new Vector3f()};
    private final Vector3f scratch = new Vector3f();
    private Matrix4f frame;
    private int deep;
    private int bright;
    private float beat;
    private float span;

    FeatherWings(GlowMesh mesh) {
        this.mesh = mesh;
        this.tube = new Tube(mesh);
    }

    /**
     * Draws both wings.
     *
     * @param frame local to camera-relative transform
     * @param rootY height of the shoulders, {@code rootOut} their half spacing, {@code rootBack} their depth
     * @param alpha overall opacity
     * @param seed varies the feather lengths
     */
    void draw(Matrix4f frame, float rootY, float rootOut, float rootBack, float span, float alpha, float beat, int seed,
              int bodyColor, int rimColor) {
        if (alpha < 0.01f) {
            return;
        }
        this.frame = frame;
        this.span = span;
        this.beat = beat;
        deep = bodyColor;
        bright = rimColor;
        for (int side = -1; side <= 1; side += 2) {
            for (Row row : ROWS) {
                feathers(row, side, rootOut * side, rootY, rootBack, alpha, seed + row.seed());
            }
            bone(side, rootOut * side, rootY, rootBack, alpha);
        }
    }

    /** Where the bone is at {@code t} (0 shoulder, 1 tip) for a wing on {@code side}. */
    private Vector3f onBone(float shoulderX, float shoulderY, float shoulderZ, int side, float t, Vector3f out) {
        float sideways = 0.06f + 0.94f * (float) Math.sin(1.35f * t);
        float lift = 0.52f * (float) Math.sin(1.95f * t) + beat * (t + 0.4f);
        float backwards = 0.05f + 0.3f * t * t;
        return out.set(shoulderX + side * span * sideways, shoulderY + span * lift, shoulderZ - span * backwards);
    }

    private void bone(int side, float shoulderX, float shoulderY, float shoulderZ, float alpha) {
        tube.begin(BONE_SIDES);
        for (int ring = 0; ring <= BONE_RINGS; ring++) {
            float t = ring / (float) BONE_RINGS;
            onBone(shoulderX, shoulderY, shoulderZ, side, t, root);
            onBone(shoulderX, shoulderY, shoulderZ, side, Math.min(t + 0.08f, 1.0f), ahead);
            frame.transformPosition(root);
            frame.transformPosition(ahead);
            float radius = span * (0.004f + 0.028f * (1.0f - 0.7f * t));
            int color = GlowMesh.argb(GlowMesh.mix(bright, deep, t), alpha * (0.5f - 0.2f * t));
            tube.ring(root, ahead.sub(root), radius, radius, color, alpha * (0.35f - 0.15f * t), bright);
        }
    }

    private void feathers(Row row, int side, float shoulderX, float shoulderY, float shoulderZ, float alpha, int seed) {
        int last = Math.max(1, row.count() - 1);
        for (int k = 0; k < row.count(); k++) {
            float share = k / (float) last;
            float t = row.boneFrom() + share * (row.boneTo() - row.boneFrom());
            onBone(shoulderX, shoulderY, shoulderZ, side, t, root);
            onBone(shoulderX, shoulderY, shoulderZ, side, Math.min(t + 0.06f, 1.0f), along).sub(root);
            if (along.lengthSquared() < 1.0e-8f) {
                along.set(side, 0.0f, 0.0f);
            }
            along.normalize();
            // Longer towards the tip of the row, eased off at its very end.
            float growth = share * (1.0f - 0.35f * share * share) / 0.65f;
            float jitter = 0.88f + 0.24f * GlowMesh.noise(13 * k + seed);
            float length = span * jitter * (row.shortest() + growth * (row.longest() - row.shortest()));
            float lean = k % 2 == 0 ? 0.04f : -0.04f;
            quill.set(lean + side * (0.2f + 0.26f * t), -(0.44f + 0.42f * t), -(0.72f + 0.6f * t)).normalize();
            along.cross(quill, curlAxis);
            if (curlAxis.lengthSquared() < 1.0e-8f) {
                curlAxis.set(0.0f, 0.0f, 1.0f);
            } else {
                curlAxis.normalize();
            }
            float weight = 0.55f + 0.45f * (float) Math.sin(Math.PI * (k + 0.5f) / row.count());
            vanes(length, span * (0.055f + 0.03f * (1.0f - t)), alpha * weight);
        }
    }

    /** Two vanes either side of the quill, four steps from root to tip. */
    private void vanes(float length, float width, float alpha) {
        if (alpha < 0.01f) {
            return;
        }
        float curl = length * (0.1f + 0.35f * beat);
        for (int step = 0; step < VANE_STEPS; step++) {
            float from = step / (float) VANE_STEPS;
            float to = (step + 1) / (float) VANE_STEPS;
            onQuill(from, length, curl, inner);
            onQuill(to, length, curl, outer);
            float widthFrom = width * profile(from);
            float widthTo = width * profile(to);
            int shadeFrom = GlowMesh.argb(bright, alpha * (0.5f - 0.2f * from));
            int shadeTo = GlowMesh.argb(bright, alpha * (0.5f - 0.2f * to));
            int edgeFrom = GlowMesh.argb(deep, alpha * (0.42f - 0.24f * from));
            int edgeTo = GlowMesh.argb(deep, alpha * (0.42f - 0.24f * to));
            tilted(0.0f, middleNormal);
            for (int flip = -1; flip <= 1; flip += 2) {
                frame.transformPosition(inner, quad[0]);
                frame.transformPosition(scratch.set(inner).fma(flip * widthFrom, along), quad[1]);
                frame.transformPosition(scratch.set(outer).fma(flip * widthTo, along), quad[2]);
                frame.transformPosition(outer, quad[3]);
                tilted(0.86f * flip, edgeNormal);
                mesh.solid(shadeFrom, edgeFrom, edgeTo, shadeTo, quad[0], quad[1], quad[2], quad[3],
                    middleNormal, edgeNormal, edgeNormal, middleNormal);
                mesh.rim(bright, 0.45f * alpha, quad[0], quad[1], quad[2], quad[3],
                    middleNormal, edgeNormal, edgeNormal, middleNormal);
            }
        }
    }

    /** A point on the quill, curled sideways most in its middle. */
    private void onQuill(float u, float length, float curl, Vector3f out) {
        out.set(quill).mul(u * length).add(root).fma(curl * (float) Math.sin(Math.PI * u), curlAxis);
    }

    /** The vane's normal tilted {@code amount} along the bone, in camera-relative space. */
    private void tilted(float amount, Vector3f out) {
        frame.transformDirection(out.set(along).mul(amount).add(curlAxis).normalize()).normalize();
    }

    /** Vane width along the feather, 0 at both ends. */
    static float profile(float u) {
        double swell = Math.sin(Math.PI * Math.pow(u, 0.62));
        return (1.0f - 0.12f * u) * (float) Math.pow(swell, 0.75);
    }

    /**
     * An elliptic tube swept ring by ring: each ring's axes are carried over from the last so it does
     * not twist, its direction is the average of the last two, and it widens on sharp turns so the
     * tube keeps its thickness.
     */
    static final class Tube {

        private static final int MAX_SIDES = 24;

        private final GlowMesh mesh;
        private final Vector3f[][] points = {vectors(), vectors()};
        private final Vector3f[][] normals = {vectors(), vectors()};
        private final Vector3f axisRight = new Vector3f();
        private final Vector3f axisUp = new Vector3f();
        private final Vector3f direction = new Vector3f();
        private final Vector3f previous = new Vector3f();
        private final Vector3f blend = new Vector3f();
        private int sides;
        private int rings;
        private int lastColor;
        private float lastRim;

        Tube(GlowMesh mesh) {
            this.mesh = mesh;
        }

        private static Vector3f[] vectors() {
            Vector3f[] result = new Vector3f[MAX_SIDES];
            for (int i = 0; i < MAX_SIDES; i++) {
                result[i] = new Vector3f();
            }
            return result;
        }

        void begin(int wanted) {
            sides = Math.clamp(wanted, 3, MAX_SIDES);
            rings = 0;
        }

        void ring(Vector3f centre, Vector3f forward, float acrossRight, float acrossUp, int color, float rimStrength,
                  int rimColor) {
            if (forward.lengthSquared() < 1.0e-9f) {
                direction.set(0.0f, 0.0f, -1.0f);
            } else {
                direction.set(forward).normalize();
            }
            float widen = 1.0f;
            if (rings == 0) {
                previous.set(direction);
                axisUp.set(0.0f, Math.abs(direction.y) > 0.97f ? 0.0f : 1.0f, Math.abs(direction.y) > 0.97f ? 1.0f : 0.0f);
                direction.cross(axisUp, axisRight).normalize();
            } else {
                float cosine = previous.dot(direction);
                blend.set(previous).add(direction);
                previous.set(direction);
                if (blend.lengthSquared() > 1.0e-8f) {
                    direction.set(blend).normalize();
                    float halfCos = (float) Math.sqrt(Math.max(0.0, 0.5 * (1.0 + cosine)));
                    widen = 1.0f / Math.max(0.55f, halfCos);
                }
                // Keep the last ring's right axis, made square to the new direction.
                blend.set(axisRight).fma(-axisRight.dot(direction), direction);
                if (blend.lengthSquared() < 1.0e-9f) {
                    blend.set(axisUp).fma(-axisUp.dot(direction), direction);
                }
                axisRight.set(blend).normalize();
            }
            axisRight.cross(direction, axisUp).normalize();
            emit(centre, widen * acrossRight, widen * acrossUp, color, rimStrength, rimColor);
        }

        private void emit(Vector3f centre, float right, float up, int color, float rimStrength, int rimColor) {
            Vector3f[] now = points[rings & 1];
            Vector3f[] nowNormal = normals[rings & 1];
            Vector3f[] was = points[(rings + 1) & 1];
            Vector3f[] wasNormal = normals[(rings + 1) & 1];
            float normalRight = Math.max(up, 1.0e-4f);
            float normalUp = Math.max(right, 1.0e-4f);
            for (int i = 0; i < sides; i++) {
                double angle = Math.PI * 2.0 * i / sides;
                float cos = (float) Math.cos(angle);
                float sin = (float) Math.sin(angle);
                now[i].set(axisRight).mul(cos * right).add(centre).fma(sin * up, axisUp);
                nowNormal[i].set(axisRight).mul(cos * normalRight).fma(sin * normalUp, axisUp).normalize();
            }
            if (rings > 0) {
                boolean rimmed = rimStrength > 0.0f || lastRim > 0.0f;
                float rim = 0.5f * (lastRim + rimStrength);
                for (int i = 0; i < sides; i++) {
                    int j = i + 1 == sides ? 0 : i + 1;
                    mesh.solid(lastColor, lastColor, color, color, was[i], was[j], now[j], now[i],
                        wasNormal[i], wasNormal[j], nowNormal[j], nowNormal[i]);
                    if (rimmed) {
                        mesh.rim(rimColor, rim, was[i], was[j], now[j], now[i], wasNormal[i], wasNormal[j], nowNormal[j],
                            nowNormal[i]);
                    }
                }
            }
            lastColor = color;
            lastRim = rimStrength;
            rings++;
        }
    }
}
