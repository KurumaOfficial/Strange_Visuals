package dev.kuruma.features.visuals.lightwear;

import org.joml.Vector3f;

/**
 * The three crowns, written in the crown's frame: origin at the feet, y up (ADR-0191).
 *
 * <ul>
 *   <li><b>Halo</b> — a wide drooping brim of 64 × 7 quads with 22 glowing ribs, a smaller brim
 *       of 13 ribs under it turning the other way 1.45 times as fast, and a pulsing inner ring; two
 *       lights run round the brims.</li>
 *   <li><b>Orbit</b> — three tilted hoops at different paces with a bead of light on each.</li>
 *   <li><b>Spires</b> — two rings of nine horns that lean out and breathe.</li>
 * </ul>
 */
public final class CrownShapes {

    private static final float TAU = (float) (Math.PI * 2.0);

    private static final int BRIM_AROUND = 64;
    private static final int BRIM_PROFILE = 7;
    private static final float BRIM_INNER = 0.16f;
    private static final float BRIM_OUTER = 0.47f;
    private static final float BRIM_DROP = 0.19f;
    private static final float BRIM_VEIL = 0.12f;
    private static final float BRIM_SPIN = 0.4f;
    private static final int BRIM_RIBS = 22;
    private static final int UNDER_RIBS = 13;

    private static final int HOOP_STEPS = 54;
    private static final float HOOP_RADIUS = 0.42f;
    private static final float[][] HOOPS = {
        // tilt°, lean°, pace
        {18.0f, 0.0f, 0.55f},
        {74.0f, 40.0f, -0.38f},
        {118.0f, 95.0f, 0.27f},
    };

    private static final int HORNS = 9;
    private static final int HORN_STEPS = 6;

    private final WearMesh mesh;
    private final WearTube tube;
    private final Vector3f a = new Vector3f();
    private final Vector3f b = new Vector3f();
    private final Vector3f c = new Vector3f();
    private final Vector3f d = new Vector3f();
    private final Vector3f n0 = new Vector3f();
    private final Vector3f n1 = new Vector3f();
    private final Vector3f axisU = new Vector3f();
    private final Vector3f axisV = new Vector3f();
    private final Vector3f step = new Vector3f();
    private float innerR;
    private float outerR;
    private float fall;
    private float veil;
    private float profileR;
    private float profileY;

    public CrownShapes(WearMesh mesh, WearTube tube) {
        this.mesh = mesh;
        this.tube = tube;
    }

    // ---- Halo ----

    public void halo(Wearer w) {
        float top = w.height + (w.sneaking ? 0.17f : 0.25f) + (float) Math.sin(w.time * 1.35f) * 0.02f;
        float spin = w.time * BRIM_SPIN;
        brim(w, top, spin, BRIM_RIBS, BRIM_INNER, BRIM_OUTER, BRIM_DROP, 1.0f);
        brim(w, top - 0.035f, -spin * 1.45f, UNDER_RIBS, BRIM_INNER * 0.55f, BRIM_OUTER * 0.58f, BRIM_DROP * 0.5f, 0.55f);
        haloCore(w, top, spin);
    }

    private void brim(Wearer w, float top, float spin, int ribs, float inner, float outer, float drop, float weight) {
        int shadow = WearTone.darker(WearTone.turnHue(w.rgb, -12.0f), 0.35f);
        int edge = WearTone.turnHue(w.rgb, 18.0f);
        int shine = WearTone.paler(w.rgb, 0.45f);
        innerR = inner * w.size;
        outerR = outer * w.size;
        fall = drop * w.size;
        veil = BRIM_VEIL * w.size;
        for (int ring = 0; ring < BRIM_PROFILE; ring++) {
            float t0 = ring / (float) BRIM_PROFILE;
            float t1 = (ring + 1) / (float) BRIM_PROFILE;
            profile(t0);
            float r0 = profileR;
            float y0 = profileY;
            profile(t1);
            float r1 = profileR;
            float y1 = profileY;
            float slope = (float) Math.sqrt((r1 - r0) * (r1 - r0) + (y1 - y0) * (y1 - y0));
            if (slope < 1.0e-6f) {
                continue;
            }
            float outward = (y1 - y0) / slope;
            float upward = -(r1 - r0) / slope;
            for (int i = 0; i < BRIM_AROUND; i++) {
                float from = spin + TAU * i / BRIM_AROUND;
                float to = spin + TAU * (i + 1) / BRIM_AROUND;
                float lit = Math.max(runners(from - spin, w.time), runners(to - spin, w.time));
                around(a, from, r0, top + y0);
                around(b, to, r0, top + y0);
                around(c, to, r1, top + y1);
                around(d, from, r1, top + y1);
                n0.set((float) Math.cos(from) * outward, upward, (float) Math.sin(from) * outward).normalize();
                n1.set((float) Math.cos(to) * outward, upward, (float) Math.sin(to) * outward).normalize();
                int near = WearTone.withAlpha(WearTone.toward(shadow, edge, t0), (0.3f - t0 * 0.2f + lit * 0.16f) * weight);
                int far = WearTone.withAlpha(WearTone.toward(shadow, edge, t1), (0.3f - t1 * 0.2f + lit * 0.16f) * weight);
                mesh.solid(a, b, c, d, n0, n1, n1, n0, near, near, far, far);
                mesh.rim(a, b, c, d, n0, n1, n1, n0, shine, (0.2f + lit * 0.5f) * weight);
            }
        }
        for (int rib = 0; rib < ribs; rib++) {
            float angle = spin + TAU * rib / ribs;
            float lit = runners(angle - spin, w.time);
            float thin = 0.005f * w.size * (1.0f + lit);
            int bright = WearTone.withAlpha(shine, (0.1f + lit * 0.3f) * weight);
            int dim = WearTone.withAlpha(shine, (0.06f + lit * 0.22f) * weight);
            for (int ring = 0; ring < BRIM_PROFILE; ring++) {
                profile(ring / (float) BRIM_PROFILE);
                float r0 = profileR;
                float y0 = profileY;
                profile((ring + 1) / (float) BRIM_PROFILE);
                float half0 = thin / Math.max(r0, 0.02f);
                float half1 = thin / Math.max(profileR, 0.02f);
                float raise = thin * 0.4f;
                around(a, angle - half0, r0, top + y0 + raise);
                around(b, angle + half0, r0, top + y0 + raise);
                around(c, angle + half1, profileR, top + profileY + raise);
                around(d, angle - half1, profileR, top + profileY + raise);
                mesh.glow(a, b, c, d, bright, dim);
            }
        }
    }

    /** The brim's cross-section at {@code t}: a curve out to the edge over 70 %, then a short falling veil. */
    private void profile(float t) {
        if (t > 0.7f) {
            float u = (t - 0.7f) / 0.3f;
            profileR = outerR * (1.0f + 0.03f * u);
            profileY = -fall - veil * u * (1.3f - u * 0.3f);
        } else {
            float u = t / 0.7f;
            profileR = innerR + (outerR - innerR) * u;
            profileY = -fall * (float) Math.pow(u, 1.7);
        }
    }

    private void haloCore(Wearer w, float top, float spin) {
        float outer = BRIM_INNER * w.size;
        float inner = outer * 0.7f;
        float pulse = 0.24f + (float) Math.sin(w.time * 2.1f) * 0.04f;
        int shine = WearTone.paler(w.rgb, 0.5f);
        int faint = WearTone.withAlpha(shine, pulse * 0.35f);
        int full = WearTone.withAlpha(shine, pulse);
        int segments = BRIM_RIBS * 2;
        float arc = (float) (Math.PI * 2.0 / segments);
        for (int i = 0; i < segments; i++) {
            float from = spin + i * arc;
            float to = from + arc;
            around(a, from, inner, top);
            around(b, to, inner, top);
            around(c, to, outer, top);
            around(d, from, outer, top);
            mesh.glow(a, b, c, d, faint, full);
        }
    }

    /** The brighter of two lights running round at 1.15 rad/s, each trailing a 1.05 rad tail that fades squared. */
    private static float runners(float angle, float time) {
        float best = 0.0f;
        for (int k = 0; k < 2; k++) {
            float behind = wrap(time * 1.15f + TAU * k / 2 - angle);
            if (behind <= 1.05f) {
                float left = 1.0f - behind / 1.05f;
                best = Math.max(best, left * left);
            }
        }
        return best;
    }

    // ---- Orbit ----

    public void orbit(Wearer w) {
        float centre = w.height + 0.3f + (float) Math.sin(w.time * 1.2f) * 0.02f;
        int shadow = WearTone.darker(WearTone.turnHue(w.rgb, -10.0f), 0.3f);
        int shine = WearTone.paler(w.rgb, 0.5f);
        for (int k = 0; k < HOOPS.length; k++) {
            float tilt = (float) Math.toRadians(HOOPS[k][0]);
            float lean = (float) Math.toRadians(HOOPS[k][1]);
            float radius = HOOP_RADIUS * w.size * (1.0f - k * 0.11f);
            float band = 0.022f * w.size;
            float depth = 0.01f * w.size * 1.6f;
            float turn = w.time * HOOPS[k][2];
            float bead = wrap(w.time * (1.4f + k * 0.35f));
            axisU.set((float) Math.cos(lean), 0.0f, (float) Math.sin(lean));
            axisV.set((float) (-Math.sin(lean) * Math.sin(tilt)), (float) Math.cos(tilt), (float) (Math.cos(lean) * Math.sin(tilt)));
            float arc = (float) (Math.PI * 2.0 / HOOP_STEPS);
            tube.start(8);
            for (int i = 0; i <= HOOP_STEPS; i++) {
                float here = turn + i * arc;
                float behind = wrap(bead - (here - turn));
                float lit = behind > 0.8f ? 0.0f : (1.0f - behind / 0.8f) * (1.0f - behind / 0.8f);
                onHoop(a, here, radius, centre);
                onHoop(b, here + arc, radius, centre);
                step.set(b).sub(a);
                tube.follow(a, step, band, depth,
                    WearTone.withAlpha(WearTone.toward(shadow, shine, lit * 0.6f), 0.24f + lit * 0.34f),
                    0.22f + lit * 0.4f, shine);
            }
        }
    }

    private void onHoop(Vector3f out, float angle, float radius, float centre) {
        out.set(0.0f, centre, 0.0f)
            .fma((float) Math.cos(angle) * radius, axisU)
            .fma((float) Math.sin(angle) * radius, axisV);
    }

    // ---- Spires ----

    public void spires(Wearer w) {
        float base = w.height + 0.06f;
        horns(w, base, 0.3f, 0.3f * 0.72f, 0.0f, 16.0f, 0.72f);
        horns(w, base + 0.015f, 0.3f * 0.68f, 0.3f, 0.5f, 7.0f, 1.0f);
    }

    private void horns(Wearer w, float base, float radius, float height, float offset, float leanDegrees, float weight) {
        int shadow = WearTone.darker(WearTone.turnHue(w.rgb, -14.0f), 0.36f);
        int point = WearTone.turnHue(w.rgb, 20.0f);
        int shine = WearTone.paler(w.rgb, 0.48f);
        float foot = radius * w.size;
        float wide = 0.05f * w.size * 1.35f;
        for (int i = 0; i < HORNS; i++) {
            float angle = (i + offset) * (float) (Math.PI * 2.0 / HORNS);
            float breathe = (float) Math.sin(w.time * 1.1f + i * 1.37f) * 0.1f;
            float lean = (float) Math.toRadians(leanDegrees) * (1.0f + breathe);
            float tall = height * w.size * (1.0f + breathe * 0.22f);
            float cos = (float) Math.cos(angle);
            float sin = (float) Math.sin(angle);
            float reach = foot + (float) Math.sin(lean) * tall;
            a.set(cos * foot, base, sin * foot);
            step.set(cos * reach, base + (float) Math.cos(lean) * tall, sin * reach).sub(a);
            tube.start(11);
            for (int k = 0; k <= HORN_STEPS; k++) {
                float t = k / (float) HORN_STEPS;
                float across = wide * (float) Math.pow(1.0f - t, 0.72) * (1.0f - t * 0.05f);
                b.set(a).fma(t, step);
                tube.follow(b, step, across, across,
                    WearTone.withAlpha(WearTone.toward(shadow, point, t * t), (0.34f - t * 0.26f) * weight),
                    (0.18f + t * 0.16f) * weight, shine);
            }
        }
    }

    private static void around(Vector3f out, float angle, float radius, float y) {
        out.set((float) Math.cos(angle) * radius, y, (float) Math.sin(angle) * radius);
    }

    private static float wrap(float radians) {
        float r = radians % TAU;
        return r < 0.0f ? r + TAU : r;
    }
}
