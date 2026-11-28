package dev.kuruma.features.visuals.lightwear;

import org.joml.Vector3f;

/**
 * The three things worn on the back, written in the body frame: origin at the feet, y up, the
 * wearer facing +z, so the back is −z (ADR-0191). Each is mirrored to both sides; walking pace
 * ({@link Wearer#drive()}) and a fresh hurt open them wider and make them move more.
 *
 * <ul>
 *   <li><b>Kagune</b> — eight curling blades a side, each two thin layers, with lit edges.</li>
 *   <li><b>Seraph</b> — a rising spar a side with eleven feathers hanging from it in a wave.</li>
 *   <li><b>Tendrils</b> — four long lashing limbs with barbs along their upper sides.</li>
 * </ul>
 */
public final class BackShapes {

    private static final int BLADES = 8;
    private static final int BLADE_STEPS = 20;
    private static final float BLADE_FIRST = -20.0f;
    private static final float BLADE_LAST = 102.0f;

    private static final int FEATHERS = 11;
    private static final int SPAR_STEPS = 10;
    private static final int FEATHER_STEPS = 7;

    private static final int LIMBS = 4;
    private static final int LIMB_STEPS = 30;

    private final WearMesh mesh;
    private final WearTube tube;
    private final Vector3f spine = new Vector3f();
    private final Vector3f lastSpine = new Vector3f();
    private final Vector3f across = new Vector3f();
    private final Vector3f centre = new Vector3f();
    private final Vector3f heading = new Vector3f();
    private final Vector3f lead = new Vector3f();
    private final Vector3f lastLead = new Vector3f();
    private final Vector3f lastTrail = new Vector3f();
    private final Vector3f a = new Vector3f();
    private final Vector3f b = new Vector3f();
    private final Vector3f c = new Vector3f();
    private final Vector3f d = new Vector3f();
    private final Vector3f hinge = new Vector3f();
    private final Vector3f tip = new Vector3f();
    private final Vector3f flatSide = new Vector3f();
    private final Vector3f[] limbPath = points(LIMB_STEPS + 1);
    private final Vector3f[] limbAim = points(LIMB_STEPS + 1);
    private final float[] limbRadius = new float[LIMB_STEPS + 1];

    public BackShapes(WearMesh mesh, WearTube tube) {
        this.mesh = mesh;
        this.tube = tube;
    }

    private static Vector3f[] points(int count) {
        Vector3f[] array = new Vector3f[count];
        for (int i = 0; i < count; i++) {
            array[i] = new Vector3f();
        }
        return array;
    }

    // ---- Kagune ----

    public void kagune(Wearer w) {
        float open = 1.0f + w.drive() * 0.16f + w.hurt * 0.22f;
        float flutter = 0.03f + w.drive() * 0.08f + w.hurt * 0.12f;
        int root = WearTone.darker(WearTone.turnHue(w.rgb, -16.0f), 0.42f);
        int point = WearTone.turnHue(w.rgb, 22.0f);
        int shine = WearTone.paler(w.rgb, 0.4f);
        for (int side = -1; side <= 1; side += 2) {
            for (int blade = 0; blade < BLADES; blade++) {
                blade(w, side, blade, 0, open, flutter, root, point, shine);
                blade(w, side, blade, 1, open, flutter, root, point, shine);
            }
        }
    }

    private void blade(Wearer w, int side, int index, int layer, float open, float flutter, int root, int point, int shine) {
        float share = index / (float) (BLADES - 1);
        float shrink = 1.0f - layer * 0.15f;
        float base = (float) Math.toRadians((BLADE_FIRST + (BLADE_LAST - BLADE_FIRST) * share) * open)
            + (float) Math.toRadians((layer - 1) * 4.5f);
        float length = 1.5f * w.size * shrink * (0.56f + 0.44f * (float) Math.sin(Math.PI * (0.24f + share * 0.7f)));
        float width = 0.27f * w.size * shrink * (0.62f + 0.38f * (float) Math.sin(Math.PI * share));
        float depth = -0.11f - (0.03f * index + 0.022f * layer) * w.size;
        float phase = w.time * 2.3f + index * 0.8f + layer * 0.4f + (side > 0 ? 0.0f : 1.9f);
        float wobbleShift = WearTone.scatter(index * 13 + layer * 5 + (side > 0 ? 0 : 101)) * 6.3f;
        float fade = 1.0f - layer * 0.22f;
        float startX = (float) Math.sin(base) * side;
        float startY = (float) Math.cos(base);

        tube.start(12);
        for (int seg = 0; seg <= BLADE_STEPS; seg++) {
            float t = seg / (float) BLADE_STEPS;
            bladeSpine(side, w.size, base, t, length, depth, phase, flutter);
            if (seg == 0) {
                square(startX, startY);
                heading.set(startX, startY, 0.0f);
            } else {
                square(spine.x - lastSpine.x, spine.y - lastSpine.y);
                heading.set(spine).sub(lastSpine);
            }
            float front = edgeWidth(t) * width;
            float back = edgeWidth(t) * (0.68f + 0.32f * (float) Math.sin(t * 11.0f + wobbleShift)) * 1.25f * width;
            float thick = (front + back) * 0.19f + 0.004f * w.size;
            float shade = 1.0f - t;
            centre.set(spine).fma((front - back) * 0.5f, across);
            tube.flat(centre, heading, across, (front + back) * 0.5f, thick,
                WearTone.withAlpha(WearTone.toward(point, root, shade * shade), (0.04f + shade * shade * 0.34f) * fade),
                0.22f * shade * fade + 0.05f, shine);
            lead.set(spine).fma(front, across);
            if (seg > 0) {
                float near = 1.0f - (seg - 1) / (float) BLADE_STEPS;
                float far = shade;
                float lift = thick * 0.6f;
                a.set(lastLead).add(0.0f, 0.0f, lift);
                b.set(lastLead).add(0.0f, 0.0f, -lift);
                c.set(lead).add(0.0f, 0.0f, -lift);
                d.set(lead).add(0.0f, 0.0f, lift);
                mesh.glow(a, b, c, d, WearTone.withAlpha(shine, near * near * 0.24f * fade),
                    WearTone.withAlpha(shine, far * far * 0.24f * fade));
                if (layer == 0) {
                    streak(near, far, shine, 0.3f);
                    streak(near, far, shine, -0.24f);
                }
            }
            lastLead.set(lead);
            lastTrail.set(spine).fma(-back, across);
            lastSpine.set(spine);
        }
    }

    /**
     * A faint additive streak between the last ring's front and back edges and, on the near side,
     * the same mix of this ring's centre point and the segment's own step vector — so it runs from
     * the blade most of the way back toward the wearer's feet. This is the reference's geometry as
     * it draws, kept for the look (ADR-0191).
     */
    private void streak(float near, float far, int shine, float offset) {
        float from = 0.5f + offset;
        float to = 0.5f + offset + 0.05f;
        lastLead.lerp(lastTrail, from, a);
        lastLead.lerp(lastTrail, to, b);
        centre.lerp(heading, to, c);
        centre.lerp(heading, from, d);
        mesh.glow(a, b, c, d, WearTone.withAlpha(shine, near * 0.08f), WearTone.withAlpha(shine, far * far * 0.08f));
    }

    private void bladeSpine(int side, float size, float base, float t, float length, float depth, float phase, float flutter) {
        float angle = base + (float) Math.toRadians(30.0f) * t * t;
        float reach = length * t;
        float wave = (float) Math.sin(phase - t * 3.3f) * flutter * t * t;
        spine.set((0.115f + (float) Math.sin(angle) * reach + wave * 0.45f) * side,
            1.26f + (float) Math.cos(angle) * reach + wave,
            depth - 0.5f * size * t * t);
    }

    /** Leading-edge half-width as a share of the blade width: grows in over 14 %, then thins to the tip. */
    private static float edgeWidth(float t) {
        return WearTone.ease(0.0f, 0.14f, t) * (float) Math.pow(1.0f - t, 0.6) * 0.55f;
    }

    /** {@link #across}: the in-plane perpendicular (−dy, dx) of a step, unit; +x when the step is too short. */
    private void square(float dx, float dy) {
        float len = (float) Math.sqrt(dx * dx + dy * dy);
        if (len < 0.0001f) {
            across.set(1.0f, 0.0f, 0.0f);
        } else {
            across.set(-dy / len, dx / len, 0.0f);
        }
    }

    // ---- Seraph ----

    public void seraph(Wearer w) {
        float beat = 0.055f + w.drive() * 0.12f + w.hurt * 0.14f;
        int shine = WearTone.paler(w.rgb, 0.5f);
        int sparShadow = WearTone.darker(WearTone.turnHue(w.rgb, -10.0f), 0.34f);
        int featherShadow = WearTone.darker(WearTone.turnHue(w.rgb, -10.0f), 0.3f);
        int cool = WearTone.turnHue(w.rgb, 24.0f);
        int featherShine = WearTone.paler(w.rgb, 0.45f);
        for (int side = -1; side <= 1; side += 2) {
            tube.start(9);
            for (int i = 0; i <= SPAR_STEPS; i++) {
                float share = i / (float) SPAR_STEPS;
                onSpar(hinge, w, side, share);
                onSpar(tip, w, side, Math.min(1.0f, share + 0.08f));
                float thin = (0.026f - share * 0.014f) * w.size;
                tube.follow(hinge, tip.sub(hinge), thin, thin,
                    WearTone.withAlpha(WearTone.toward(sparShadow, shine, share * 0.5f), 0.38f - share * 0.16f),
                    0.3f - share * 0.12f, shine);
            }
            for (int i = 0; i < FEATHERS; i++) {
                feather(w, side, i, beat, featherShadow, cool, featherShine);
            }
        }
    }

    private void feather(Wearer w, int side, int index, float beat, int shadow, int cool, int shine) {
        float share = index / (float) (FEATHERS - 1);
        onSpar(hinge, w, side, share);
        float wave = (float) Math.sin(w.time * 2.6f - share * 2.4f + (side > 0 ? 0.0f : 0.9f));
        float droop = (float) Math.toRadians(28.0f + share * 34.0f) + wave * beat;
        float length = 1.05f * w.size * (0.55f + 0.45f * (float) Math.sin(Math.PI * (0.2f + share * 0.75f)));
        float half = (0.055f - share * 0.022f) * w.size;
        tip.set(hinge).add((float) Math.sin(droop) * length * 0.35f * side, -(float) Math.cos(droop) * length, -length * 0.24f);
        heading.set(tip).sub(hinge);
        flatSide.set(side, 0.0f, 0.35f * side).normalize();
        tube.start(9);
        for (int k = 0; k <= FEATHER_STEPS; k++) {
            float t = k / (float) FEATHER_STEPS;
            float wide = half * (float) Math.pow(1.0f - t, 0.55f)
                * (0.75f + 0.25f * (float) Math.sin(Math.PI * Math.min(1.0, t * 1.6)));
            centre.set(hinge).fma(t, heading);
            tube.flat(centre, heading, flatSide, wide, wide * 0.34f,
                WearTone.withAlpha(WearTone.toward(shadow, cool, t * t), 0.34f - t * 0.26f), 0.26f - t * 0.14f, shine);
        }
        a.set(hinge).fma(half * 0.9f, flatSide).add(0.0f, half * 0.22f, 0.0f);
        b.set(hinge).fma(half * 0.9f, flatSide).add(0.0f, -half * 0.22f, 0.0f);
        c.set(tip).fma(half * 0.2f, flatSide);
        int bright = WearTone.withAlpha(shine, 0.24f);
        int dim = WearTone.withAlpha(shine, 0.05f);
        mesh.glow(a, b, c, c, bright, bright, dim, dim);
    }

    /** A point on the spar at {@code share} of its length: out and back from the shoulder, rising in a sine. */
    private static void onSpar(Vector3f out, Wearer w, int side, float share) {
        float open = 1.0f + w.drive() * 0.14f;
        float reach = 0.95f * w.size * share * open;
        float rise = 0.5f * w.size * (float) Math.sin(share * Math.PI * 0.62) * open;
        out.set((0.12f + reach) * side, 1.3f + rise, -0.1f - reach * 0.3f);
    }

    // ---- Tendrils ----

    /** Per limb: side, reach factor, girth factor, sine and cosine of the spread, rise factor. */
    private static final float[][] LIMB = new float[LIMBS][];

    static {
        for (int i = 0; i < LIMBS; i++) {
            boolean inner = i == 1 || i == 2;
            float spread = (float) Math.toRadians(inner ? 22.0f : 46.0f);
            LIMB[i] = new float[] {i < 2 ? -1.0f : 1.0f, inner ? 0.78f : 1.0f, inner ? 0.82f : 1.0f,
                (float) Math.sin(spread), (float) Math.cos(spread), inner ? 0.55f : 0.32f};
        }
    }

    public void tendrils(Wearer w) {
        int root = WearTone.darker(WearTone.turnHue(w.rgb, -18.0f), 0.45f);
        int end = WearTone.turnHue(w.rgb, 26.0f);
        int shine = WearTone.paler(w.rgb, 0.45f);
        float lash = 0.09f + w.drive() * 0.13f + w.hurt * 0.26f;
        for (int limb = 0; limb < LIMBS; limb++) {
            traceLimb(w, limb, lash);
            tube.start(13);
            for (int seg = 0; seg <= LIMB_STEPS; seg++) {
                float shade = 1.0f - seg / (float) LIMB_STEPS;
                float radius = limbRadius[seg];
                tube.follow(limbPath[seg], limbAim[seg], radius, radius * 0.82f,
                    WearTone.withAlpha(WearTone.toward(end, root, shade * shade), 0.1f + shade * 0.4f), 0.3f * shade + 0.1f, shine);
            }
            for (int seg = 3; seg < LIMB_STEPS; seg += 3) {
                float t = seg / (float) LIMB_STEPS;
                if (t > 0.12f && t < 0.94f) {
                    barb(limbPath[seg], limbAim[seg], limbRadius[seg], t,
                        WearTone.scatter(seg * 7 + limb * 31), end, shine);
                }
            }
        }
    }

    /** Fills the limb's points, unit headings and radii, root to tip: a rising sweep with a slow and a fast lash. */
    private void traceLimb(Wearer w, int index, float lash) {
        float[] limb = LIMB[index];
        float side = limb[0];
        float length = 2.3f * w.size * limb[1];
        float girth = 0.085f * w.size * limb[2];
        float phase = w.time * 1.35f + index * 1.9f;
        for (int seg = 0; seg <= LIMB_STEPS; seg++) {
            float t = seg / (float) LIMB_STEPS;
            float reach = length * t;
            float slow = (float) Math.sin(phase - t * 1.6f) * lash * reach;
            float fast = (float) Math.sin(phase * 2.7f - t * 4.4f) * lash * 0.45f * reach * t;
            Vector3f here = limbPath[seg].set((limb[3] * reach + slow) * side,
                1.24f + limb[5] * length * (float) Math.sin(t * Math.PI * 0.72) + fast,
                -0.12f - limb[4] * reach * 0.78f + slow * 0.4f);
            Vector3f aim = limbAim[seg];
            if (seg == 0) {
                aim.set(limb[3] * side, 0.35f, -1.0f);
            } else if (aim.set(here).sub(limbPath[seg - 1]).lengthSquared() < 1.0e-9f) {
                aim.set(0.0f, 0.0f, -1.0f);
            }
            aim.normalize();
            float taper = WearTone.ease(0.0f, 0.1f, t) * (float) Math.pow(1.0f - t, 0.75) * 1.25f;
            limbRadius[seg] = girth * taper * (1.0f + 0.11f * (float) Math.cos(t * LIMB_STEPS * 0.62f));
        }
    }

    /** A barb on the limb's upper side: from just off the surface, up and back, a four-ring cone. */
    private void barb(Vector3f at, Vector3f aim, float radius, float t, float chance, int end, int shine) {
        a.set(0.0f, 1.0f, 0.0f).fma(-aim.y, aim);
        if (a.lengthSquared() < 1.0e-8f) {
            a.set(1.0f, 0.0f, 0.0f);
        }
        a.normalize();
        float length = radius * (2.4f + chance * 1.6f) * (float) Math.sin(Math.pow(t, 0.7) * Math.PI);
        b.set(a).mul(0.78f).fma(-0.62f, aim);
        if (length < 1.0e-4f || b.lengthSquared() < 1.0e-8f) {
            return;
        }
        b.normalize();
        c.set(at.x + a.x * radius * 0.8f, at.y + a.y * radius * 0.8f, at.z + a.z * radius * 0.8f);
        tube.start(7);
        for (int k = 0; k <= 3; k++) {
            float u = k / 3.0f;
            float wide = radius * 0.55f * (float) Math.pow(1.0f - u, 0.7);
            centre.set(c).fma(length * u, b);
            tube.follow(centre, b, wide, wide, WearTone.withAlpha(end, 0.34f - u * 0.26f), 0.3f - u * 0.1f, shine);
        }
    }
}
