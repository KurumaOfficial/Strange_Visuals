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

    private static final int PRIMARIES = 9;
    private static final int SECONDARIES = 8;
    private static final int COVERTS = 11;
    private static final int VANE_STEPS = 4;
    private static final int ARM_SIDES = 9;
    private static final int ARM_STEPS = 12;
    /** Most quads a pair puts into the depth-writing and into the light layers. */
    static final int QUADS = 2 * ((PRIMARIES + SECONDARIES + COVERTS) * VANE_STEPS * 2 + ARM_STEPS * ARM_SIDES);

    private final GlowMesh mesh;
    private final Tube tube;
    private final Vector3f spineA = new Vector3f();
    private final Vector3f spineB = new Vector3f();
    private final Vector3f shaft = new Vector3f();
    private final Vector3f chord = new Vector3f();
    private final Vector3f bow = new Vector3f();
    private final Vector3f near = new Vector3f();
    private final Vector3f far = new Vector3f();
    private final Vector3f spineNormal = new Vector3f();
    private final Vector3f edgeNormal = new Vector3f();
    private final Vector3f qa = new Vector3f();
    private final Vector3f qb = new Vector3f();
    private final Vector3f qc = new Vector3f();
    private final Vector3f qd = new Vector3f();
    private Matrix4f frame;
    private int deep;
    private int bright;
    private float beat;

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
        this.frame = frame;
        this.deep = bodyColor;
        this.bright = rimColor;
        this.beat = beat;
        if (alpha < 0.01f) {
            return;
        }
        for (int side = -1; side <= 1; side += 2) {
            float rootX = side * rootOut;
            row(side, span, rootX, rootY, rootBack, alpha, PRIMARIES, 0.42f, 1.0f, 0.62f, 1.0f, seed + 3);
            row(side, span, rootX, rootY, rootBack, alpha, SECONDARIES, 0.14f, 0.5f, 0.34f, 0.78f, seed + 41);
            row(side, span, rootX, rootY, rootBack, alpha, COVERTS, 0.0f, 0.34f, 0.15f, 0.55f, seed + 77);
            arm(side, span, rootX, rootY, rootBack, alpha);
        }
    }

    private void arm(int side, float span, float rootX, float rootY, float rootBack, float alpha) {
        tube.begin(ARM_SIDES);
        for (int k = 0; k <= ARM_STEPS; k++) {
            float t = k / (float) ARM_STEPS;
            bone(rootX, rootY, rootBack, side, span, t, spineA);
            bone(rootX, rootY, rootBack, side, span, Math.min(1.0f, t + 0.08f), spineB);
            chord.set(spineB).sub(spineA);
            if (chord.lengthSquared() < 1.0e-9f) {
                chord.set(side, 0.0f, 0.0f);
            }
            frame.transformPosition(spineA.x, spineA.y, spineA.z, qa);
            frame.transformPosition(spineB.x, spineB.y, spineB.z, qb);
            float thick = span * 0.028f * (1.0f - t * 0.7f) + span * 0.004f;
            tube.ring(qa, qb.sub(qa), thick, thick,
                GlowMesh.argb(GlowMesh.mix(bright, deep, t), alpha * (0.5f - t * 0.2f)), alpha * (0.35f - t * 0.15f), bright);
        }
    }

    private void row(int side, float span, float rootX, float rootY, float rootBack, float alpha, int count, float from,
                     float to, float shortest, float longest, int seed) {
        for (int k = 0; k < count; k++) {
            float share = k / (float) Math.max(1, count - 1);
            float t = from + (to - from) * share;
            bone(rootX, rootY, rootBack, side, span, t, spineA);
            bone(rootX, rootY, rootBack, side, span, Math.min(1.0f, t + 0.06f), spineB);
            chord.set(spineB).sub(spineA);
            if (chord.lengthSquared() < 1.0e-8f) {
                chord.set(side, 0.0f, 0.0f);
            }
            chord.normalize();
            float reach = share * (1.0f - 0.35f * share * share) / 0.65f;
            float length = span * (shortest + (longest - shortest) * reach) * (0.88f + GlowMesh.noise(k * 13 + seed) * 0.24f);
            float lean = (k % 2 == 0 ? 1.0f : -1.0f) * 0.04f;
            shaft.set(side * (0.2f + t * 0.26f) + lean, -(0.44f + t * 0.42f), -(0.72f + t * 0.6f)).normalize();
            chord.cross(shaft, bow);
            if (bow.lengthSquared() < 1.0e-8f) {
                bow.set(0.0f, 0.0f, 1.0f);
            } else {
                bow.normalize();
            }
            feather(length, span * (0.055f + 0.03f * (1.0f - t)),
                alpha * (0.55f + 0.45f * (float) Math.sin((k + 0.5f) / count * Math.PI)));
        }
    }

    private void feather(float length, float width, float alpha) {
        if (alpha < 0.01f) {
            return;
        }
        for (int i = 0; i < VANE_STEPS; i++) {
            float u0 = i / (float) VANE_STEPS;
            float u1 = (i + 1) / (float) VANE_STEPS;
            vane(u0, length, near);
            vane(u1, length, far);
            float w0 = width * profile(u0);
            float w1 = width * profile(u1);
            int rootShade = GlowMesh.argb(bright, alpha * (0.5f - u0 * 0.2f));
            int tipShade = GlowMesh.argb(bright, alpha * (0.5f - u1 * 0.2f));
            int rootEdge = GlowMesh.argb(deep, alpha * (0.42f - u0 * 0.24f));
            int tipEdge = GlowMesh.argb(deep, alpha * (0.42f - u1 * 0.24f));
            for (int flip = -1; flip <= 1; flip += 2) {
                frame.transformPosition(near.x, near.y, near.z, qa);
                qb.set(near).fma(w0 * flip, chord);
                frame.transformPosition(qb.x, qb.y, qb.z, qb);
                qc.set(far).fma(w1 * flip, chord);
                frame.transformPosition(qc.x, qc.y, qc.z, qc);
                frame.transformPosition(far.x, far.y, far.z, qd);
                normal(0.0f, spineNormal);
                normal(flip * 0.86f, edgeNormal);
                mesh.bodySmooth(qa, qb, qc, qd, spineNormal, edgeNormal, edgeNormal, spineNormal,
                    rootShade, rootEdge, tipEdge, tipShade);
                mesh.rimSmooth(qa, qb, qc, qd, spineNormal, edgeNormal, edgeNormal, spineNormal, bright, alpha * 0.45f);
            }
        }
    }

    private void vane(float u, float length, Vector3f out) {
        float curl = (float) Math.sin(u * Math.PI) * length * (0.1f + beat * 0.35f);
        out.set(spineA).fma(length * u, shaft).fma(curl, bow);
    }

    /** The vane's normal tilted {@code amount} along the chord, in camera-relative space. */
    private void normal(float amount, Vector3f out) {
        out.set(bow).fma(amount, chord).normalize();
        frame.transformDirection(out);
        out.normalize();
    }

    /** Vane width along the feather, 0 at both ends. */
    static float profile(float u) {
        return (float) Math.pow(Math.sin(Math.pow(u, 0.62) * Math.PI), 0.75) * (1.0f - u * 0.12f);
    }

    private void bone(float rootX, float rootY, float rootBack, int side, float span, float t, Vector3f out) {
        float outward = span * (0.06f + 0.94f * (float) Math.sin(t * 1.35));
        float up = span * (0.52f * (float) Math.sin(t * 1.95) + beat * (0.4f + t));
        float back = rootBack - span * (0.05f + 0.3f * t * t);
        out.set(rootX + side * outward, rootY + up, back);
    }

    /**
     * An elliptic tube swept ring by ring: each ring's frame is carried over from the last so it does
     * not twist, and widened on sharp turns so the tube keeps its thickness.
     */
    static final class Tube {

        private static final int MAX_SIDES = 24;

        private final GlowMesh mesh;
        private final Vector3f[] wasAt = vectors();
        private final Vector3f[] wasNormal = vectors();
        private final Vector3f[] nowAt = vectors();
        private final Vector3f[] nowNormal = vectors();
        private final Vector3f right = new Vector3f();
        private final Vector3f up = new Vector3f();
        private final Vector3f heading = new Vector3f();
        private final Vector3f scratch = new Vector3f();
        private final Vector3f last = new Vector3f();
        private int sides;
        private boolean started;
        private int wasColor;
        private float wasRim;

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
            sides = Math.max(3, Math.min(MAX_SIDES, wanted));
            started = false;
        }

        void ring(Vector3f centre, Vector3f forward, float acrossRight, float acrossUp, int color, float rimStrength,
                  int rimColor) {
            heading.set(forward);
            if (heading.lengthSquared() < 1.0e-9f) {
                heading.set(0.0f, 0.0f, -1.0f);
            }
            heading.normalize();
            float widen = 1.0f;
            if (started) {
                float turn = last.dot(heading);
                scratch.set(last).add(heading);
                if (scratch.lengthSquared() > 1.0e-8f) {
                    last.set(heading);
                    heading.set(scratch).normalize();
                    widen = 1.0f / Math.max(0.55f, (float) Math.sqrt(Math.max(0.0, (1.0 + turn) * 0.5)));
                } else {
                    last.set(heading);
                }
            } else {
                last.set(heading);
            }
            float right0 = acrossRight * widen;
            float up0 = acrossUp * widen;
            if (!started) {
                up.set(0.0f, 1.0f, 0.0f);
                if (Math.abs(heading.y) > 0.97f) {
                    up.set(0.0f, 0.0f, 1.0f);
                }
                heading.cross(up, right);
                right.normalize();
                right.cross(heading, up);
                up.normalize();
            } else {
                scratch.set(right).fma(-right.dot(heading), heading);
                if (scratch.lengthSquared() < 1.0e-9f) {
                    scratch.set(up).fma(-up.dot(heading), heading);
                }
                right.set(scratch).normalize();
                right.cross(heading, up);
                up.normalize();
            }
            build(centre, right0, up0, color, rimStrength, rimColor);
        }

        private void build(Vector3f centre, float acrossRight, float acrossUp, int color, float rimStrength, int rimColor) {
            for (int i = 0; i < sides; i++) {
                double angle = Math.PI * 2.0 * i / sides;
                float cos = (float) Math.cos(angle);
                float sin = (float) Math.sin(angle);
                nowAt[i].set(centre).fma(cos * acrossRight, right).fma(sin * acrossUp, up);
                nowNormal[i].set(0.0f, 0.0f, 0.0f)
                    .fma(cos * Math.max(acrossUp, 1.0e-4f), right)
                    .fma(sin * Math.max(acrossRight, 1.0e-4f), up)
                    .normalize();
            }
            if (started) {
                for (int i = 0; i < sides; i++) {
                    int next = (i + 1) % sides;
                    mesh.bodySmooth(wasAt[i], wasAt[next], nowAt[next], nowAt[i],
                        wasNormal[i], wasNormal[next], nowNormal[next], nowNormal[i], wasColor, wasColor, color, color);
                    if (rimStrength > 0.0f || wasRim > 0.0f) {
                        mesh.rimSmooth(wasAt[i], wasAt[next], nowAt[next], nowAt[i],
                            wasNormal[i], wasNormal[next], nowNormal[next], nowNormal[i], rimColor, (wasRim + rimStrength) * 0.5f);
                    }
                }
            }
            for (int i = 0; i < sides; i++) {
                wasAt[i].set(nowAt[i]);
                wasNormal[i].set(nowNormal[i]);
            }
            wasColor = color;
            wasRim = rimStrength;
            started = true;
        }
    }
}
