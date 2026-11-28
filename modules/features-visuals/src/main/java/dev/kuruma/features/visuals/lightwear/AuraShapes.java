package dev.kuruma.features.visuals.lightwear;

import org.joml.Vector3f;

/**
 * The three auras, written in the body frame: origin at the feet, y up (ADR-0191). Every piece
 * takes its own place and pace from {@link WearTone#scatter}; those are worked out once, so the
 * pattern is the same every time.
 *
 * <ul>
 *   <li><b>Shards</b> — twenty spindles circling at their own heights and tilts; a hit pushes them out.</li>
 *   <li><b>Embers</b> — thirty sparks rising from the feet and fading, swept back by walking.</li>
 *   <li><b>Runes</b> — seven thin plates turning round the wearer, each with lit bars of its own.</li>
 * </ul>
 */
public final class AuraShapes {

    private static final float TAU = (float) (Math.PI * 2.0);
    private static final int SHARDS = 20;
    private static final int EMBERS = 30;
    private static final float EMBER_LIFE = 2.6f;
    private static final int RUNES = 7;
    private static final int RUNE_BARS = 4;
    /** Plate corners in order round the edge, x then y. */
    private static final float[] PLATE = {-1.0f, 1.0f, 1.0f, 1.0f, 1.0f, -1.0f, -1.0f, -1.0f};

    /** Per shard: phase, pace, tilt, base radius, height, size factor, base alpha. */
    private static final float[][] SHARD = new float[SHARDS][];
    /** Per ember: start offset, pace, cos and sin of its bearing, base spread, size factor. */
    private static final float[][] EMBER = new float[EMBERS][];
    /** Per rune: base radius, base height, size factor, alpha, bar pattern. */
    private static final float[][] RUNE = new float[RUNES][];

    static {
        for (int i = 0; i < SHARDS; i++) {
            int seed = i * 7;
            SHARD[i] = new float[] {
                WearTone.scatter(seed + 1) * TAU,
                0.3f + WearTone.scatter(seed + 2) * 0.52f,
                (WearTone.scatter(seed + 3) - 0.5f) * 0.95f,
                0.5f + WearTone.scatter(seed + 4) * 0.32f,
                0.5f + WearTone.scatter(seed + 5) * 1.05f,
                0.5f + WearTone.scatter(seed + 6) * 1.0f,
                0.16f + WearTone.scatter(seed + 7) * 0.16f,
            };
        }
        for (int i = 0; i < EMBERS; i++) {
            int seed = i * 11;
            float bearing = WearTone.scatter(seed + 3) * TAU;
            EMBER[i] = new float[] {
                WearTone.scatter(seed + 1),
                0.75f + WearTone.scatter(seed + 2) * 0.6f,
                (float) Math.cos(bearing),
                (float) Math.sin(bearing),
                0.18f + WearTone.scatter(seed + 4) * 0.42f,
                1.0f + WearTone.scatter(seed + 5) * 1.4f,
            };
        }
        for (int i = 0; i < RUNES; i++) {
            int seed = i * 5;
            RUNE[i] = new float[] {
                0.78f + WearTone.scatter(seed + 1) * 0.16f,
                0.55f + WearTone.scatter(seed + 2) * 0.95f,
                0.7f + WearTone.scatter(seed + 3) * 0.6f,
                0.28f + WearTone.scatter(seed + 4) * 0.12f,
                (int) (WearTone.scatter(seed + 7) * 4096.0f),
            };
        }
    }

    private final WearMesh mesh;
    private final WearTube tube;
    private final Vector3f middle = new Vector3f();
    private final Vector3f length = new Vector3f();
    private final Vector3f flatSide = new Vector3f();
    private final Vector3f start = new Vector3f();
    private final Vector3f at = new Vector3f();
    private final Vector3f a = new Vector3f();
    private final Vector3f b = new Vector3f();
    private final Vector3f c = new Vector3f();
    private final Vector3f d = new Vector3f();
    private final Vector3f along = new Vector3f();
    private final Vector3f out = new Vector3f();

    public AuraShapes(WearMesh mesh, WearTube tube) {
        this.mesh = mesh;
        this.tube = tube;
    }

    // ---- Shards ----

    public void shards(Wearer w) {
        int shadow = WearTone.darker(w.rgb, 0.25f);
        int shine = WearTone.paler(w.rgb, 0.5f);
        for (float[] shard : SHARD) {
            float phase = shard[0];
            float pace = shard[1];
            float tilt = shard[2];
            float radius = shard[3] + w.hurt * 0.75f;
            float angle = w.time * pace + phase;
            float cos = (float) Math.cos(angle);
            float sin = (float) Math.sin(angle);
            float bob = (float) Math.sin(w.time * 0.8f + phase) * 0.07f;
            middle.set(cos * radius, shard[4] + bob + sin * tilt * radius, sin * radius);
            along.set(-sin, tilt * 0.8f, cos).normalize();
            flatSide.set(0.0f, 1.0f, 0.0f).cross(along).normalize();
            float piece = 0.05f * w.size * shard[5];
            float half = piece * (1.7f + (float) Math.sin(w.time * (0.8f + pace) + phase) * 0.55f);
            spindle(piece * 0.3f, half, shard[6] + w.hurt * 0.3f, shadow, shine);
        }
    }

    /** A six-sided spindle along {@link #along} through {@link #middle}, fattest in the middle. */
    private void spindle(float girthMax, float half, float alpha, int shadow, int shine) {
        start.set(middle).fma(-half, along);
        length.set(middle).fma(half, along).sub(start);
        tube.start(6);
        for (int k = 0; k <= 5; k++) {
            float t = k / 5.0f;
            float girth = girthMax * (float) Math.sin(Math.pow(t, 0.8) * Math.PI) * 1.15f;
            at.set(start).fma(t, length);
            int body = WearTone.withAlpha(WearTone.toward(shadow, shine, t * t), alpha * (0.4f + t * 0.5f));
            tube.flat(at, length, flatSide, girth, girth * 0.55f, body, alpha * (1.0f + t), shine);
        }
    }

    // ---- Embers ----

    public void embers(Wearer w) {
        int warm = WearTone.turnHue(w.rgb, -20.0f);
        int shine = WearTone.paler(w.rgb, 0.55f);
        int warmGone = WearTone.withAlpha(warm, 0.0f);
        int shineGone = WearTone.withAlpha(shine, 0.0f);
        float drift = w.drive();
        for (float[] ember : EMBER) {
            float life = (w.time * ember[1] / EMBER_LIFE + ember[0]) % 1.0f;
            float fade = WearTone.ease(0.0f, 0.12f, life) * (1.0f - WearTone.ease(0.45f, 1.0f, life));
            if (fade >= 0.02f) {
                emberQuad(w, ember, life, drift);
                mesh.sheet(a, b, c, d, WearTone.withAlpha(warm, fade * 0.3f), warmGone);
                mesh.glow(a, b, c, d, WearTone.withAlpha(shine, fade * 0.4f), shineGone);
            }
        }
    }

    /** The ember's tapering quad, wider on top and stretched with walking pace, at its place in its rise. */
    private void emberQuad(Wearer w, float[] ember, float life, float drift) {
        float sway = (float) Math.sin(w.time * 1.6f + ember[0] * 9.0f) * 0.09f * life;
        float spread = ember[4] * (0.6f + life * 0.7f);
        float x = ember[2] * spread + sway;
        float z = ember[3] * spread - drift * life * 0.55f;
        float y = life * 2.1f * w.size + 0.08f;
        float wide = 0.022f * w.size * ember[5] * (1.0f - life * 0.45f);
        float tall = wide * (2.2f + drift * 2.0f);
        float bottom = y - tall * 0.6f;
        a.set(x - wide, y + tall, z);
        b.set(x + wide, y + tall, z);
        c.set(x + wide * 0.35f, bottom, z);
        d.set(x - wide * 0.35f, bottom, z);
    }

    // ---- Runes ----

    public void runes(Wearer w) {
        float turn = w.time * 0.32f;
        int shadow = WearTone.darker(WearTone.turnHue(w.rgb, -8.0f), 0.4f);
        int shine = WearTone.paler(w.rgb, 0.5f);
        float thick = 0.012f * w.size;
        for (int i = 0; i < RUNES; i++) {
            float[] rune = RUNE[i];
            float angle = turn + (float) (Math.PI * 2.0 * i / RUNES);
            float radius = rune[0] * w.size * (1.0f + w.hurt * 0.5f);
            float cos = (float) Math.cos(angle);
            float sin = (float) Math.sin(angle);
            middle.set(cos * radius, rune[1] + (float) Math.sin(w.time * 0.9f + i * 1.7f) * 0.06f, sin * radius);
            along.set(-sin, 0.0f, cos);
            out.set(cos, 0.0f, sin);
            float half = 0.13f * w.size * rune[2];
            int face = WearTone.withAlpha(shadow, rune[3]);
            plateFace(half * 0.88f, thick, face);
            plateFace(half * 0.88f, -thick, face);
            plateBorder(half, thick, WearTone.withAlpha(shadow, rune[3] * 1.4f));
            plateBars(i, (int) rune[4], half, thick, shine, w.time);
        }
    }

    private void plateFace(float half, float depth, int argb) {
        onPlate(a, -half, half, depth);
        onPlate(b, half, half, depth);
        onPlate(c, half, -half, depth);
        onPlate(d, -half, -half, depth);
        mesh.sheet(a, b, c, d, argb, argb);
    }

    /** A bevel from the face's inset edge to the plate's outer edge on both sides, and the thin outer wall. */
    private void plateBorder(float half, float thick, int argb) {
        float inset = half * 0.88f;
        int lighter = WearTone.withAlpha(WearTone.paler(argb & 0xFFFFFF, 0.2f), (argb >>> 24) / 255.0f);
        float wall = thick * 0.35f;
        for (int edge = 0; edge < 4; edge++) {
            float x0 = PLATE[edge * 2];
            float y0 = PLATE[edge * 2 + 1];
            float x1 = PLATE[(edge * 2 + 2) % PLATE.length];
            float y1 = PLATE[(edge * 2 + 3) % PLATE.length];
            for (int facing = -1; facing <= 1; facing += 2) {
                onPlate(a, x0 * inset, y0 * inset, thick * facing);
                onPlate(b, x1 * inset, y1 * inset, thick * facing);
                onPlate(c, x1 * half, y1 * half, wall * facing);
                onPlate(d, x0 * half, y0 * half, wall * facing);
                mesh.sheet(a, b, c, d, argb, lighter);
            }
            onPlate(a, x0 * half, y0 * half, wall);
            onPlate(b, x1 * half, y1 * half, wall);
            onPlate(c, x1 * half, y1 * half, -wall);
            onPlate(d, x0 * half, y0 * half, -wall);
            mesh.sheet(a, b, c, d, lighter, lighter);
        }
    }

    /** Up to four lit bars across the plate, which ones and how long fixed by the rune's own pattern. */
    private void plateBars(int index, int pattern, float half, float thick, int shine, float time) {
        int lit = WearTone.withAlpha(shine, 0.24f + (float) Math.sin(time * 2.2f + index) * 0.06f);
        float pitch = half * 2.0f / (RUNE_BARS + 1);
        float bar = half * 0.07f;
        float raised = thick * 1.3f;
        for (int k = 0; k < RUNE_BARS; k++) {
            if ((pattern & 1 << k) == 0) {
                continue;
            }
            float y = -half + pitch * (k + 1);
            float reach = half * (0.34f + (pattern >> k + 6 & 3) * 0.2f);
            onPlate(a, -reach, y + bar, raised);
            onPlate(b, reach, y + bar, raised);
            onPlate(c, reach, y - bar, raised);
            onPlate(d, -reach, y - bar, raised);
            mesh.glow(a, b, c, d, lit, lit);
        }
    }

    private void onPlate(Vector3f target, float x, float y, float depth) {
        target.set(middle).fma(x, along).add(0.0f, y, 0.0f).fma(depth, out);
    }
}
