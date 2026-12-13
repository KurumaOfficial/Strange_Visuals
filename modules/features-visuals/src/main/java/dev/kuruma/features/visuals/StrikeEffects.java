package dev.kuruma.features.visuals;

import dev.kuruma.api.client.WorldRender;
import java.util.Arrays;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/**
 * Glass-and-light marks left where a blow lands: an Impact ring facing the attacker with five
 * streaks thrown past it, a Slash (a leaning crescent across the blow, its lean turning with every other slot),
 * a Shock ring opening on the ground, or a soap bubble drifting up (drawn
 * by the world lens from {@link #bubbles}). Up to eight at once, the oldest replaced first. Ages run on a clock that steps at most 50 ms per frame, so a stalled frame does
 * not skip an effect.
 */
final class StrikeEffects {

    enum Style { IMPACT, SLASH, SHOCK }

    static final int POOL = 8;
    private static final int RING_SEGMENTS = 40;
    private static final int STREAKS = 5;
    private static final int CRESCENT_PIECES = 22;
    private static final float SLASH_LEAN = 0.85f;
    /** Per crescent edge, 2.1 radians centred on the upright: the sine, the cosine and the thickness profile. */
    private static final float[] CRESCENT_SIDE = new float[CRESCENT_PIECES + 1];
    private static final float[] CRESCENT_UP = new float[CRESCENT_PIECES + 1];
    private static final float[] CRESCENT_BULGE = new float[CRESCENT_PIECES + 1];
    private static final float STAND_OFF = 0.3f;
    private static final float MAX_STEP = 0.05f;
    private static final float BUBBLE_RADIUS = 0.45f;
    private static final float[] COS = new float[RING_SEGMENTS + 1];
    private static final float[] SIN = new float[RING_SEGMENTS + 1];
    private static final float[] STREAK_SEEDS = new float[STREAKS];

    static {
        float step = (float) (Math.PI * 2.0 / RING_SEGMENTS);
        for (int i = 0; i <= RING_SEGMENTS; i++) {
            COS[i] = (float) Math.cos(i * step);
            SIN[i] = (float) Math.sin(i * step);
        }
        for (int i = 0; i < STREAKS; i++) {
            STREAK_SEEDS[i] = GlowMesh.noise(5 * i + 1);
        }
        for (int edge = 0; edge <= CRESCENT_PIECES; edge++) {
            double angle = 2.1 * ((double) edge / CRESCENT_PIECES - 0.5);
            CRESCENT_SIDE[edge] = (float) Math.sin(angle);
            CRESCENT_UP[edge] = (float) Math.cos(angle);
            CRESCENT_BULGE[edge] = (float) Math.cos(1.4 * angle);
        }
    }

    private static final Vec3 STRAIGHT_ON = new Vec3(0.0, 0.0, 1.0);
    private static final float MIN_FORCE = 0.35f;

    /** Where each mark stands, {@code null} for a free slot. */
    private final Vec3[] at = new Vec3[POOL];
    private final float[] headingX = new float[POOL];
    private final float[] headingZ = new float[POOL];
    private final float[] bornAt = new float[POOL];
    private final float[] force = new float[POOL];
    /** The lowest a Shock ring may lie: the target's feet, or no limit. */
    private final double[] floor = new double[POOL];
    private final GlowMesh mesh = new GlowMesh(0, POOL * RING_SEGMENTS, POOL * (RING_SEGMENTS + STREAKS));
    private final Vector3f a = new Vector3f();
    private final Vector3f b = new Vector3f();
    private final Vector3f c = new Vector3f();
    private final Vector3f d = new Vector3f();
    private final Vector3f axisU = new Vector3f();
    private final Vector3f axisV = new Vector3f();
    private final Vector3f away = new Vector3f();
    private final Vector3f tip = new Vector3f();
    private final Vector3f root = new Vector3f();
    private int next;
    private float clock;
    private long lastFrame = Long.MIN_VALUE;

    void clear() {
        Arrays.fill(at, null);
        next = 0;
        mesh.clear();
    }

    /** The frame clock in seconds, advanced by the time since the last call but at most 50 ms. */
    float advance(long nanos) {
        if (lastFrame != Long.MIN_VALUE) {
            clock += Math.min((nanos - lastFrame) / 1.0e9f, MAX_STEP);
        }
        lastFrame = nanos;
        return clock;
    }

    /**
     * Records a blow from {@code eye} at {@code point} with the attack's charge (0..1): the mark
     * stands 0.3 blocks back towards the eye, and a weak blow still counts as 0.35.
     */
    void add(Vec3 eye, Vec3 point, float charge) {
        add(eye, point, charge, Double.NEGATIVE_INFINITY);
    }

    /**
     * As {@link #add(Vec3, Vec3, float)}; a Shock ring of this blow lies no lower than {@code feet} (a hair above), so
     * that under a target shorter than a player it is not buried in the ground (ADR-0502).
     */
    void add(Vec3 eye, Vec3 point, float charge, double feet) {
        Vec3 toward = point.subtract(eye);
        Vec3 unit = toward.lengthSqr() > 1.0e-4 ? toward.normalize() : STRAIGHT_ON;
        Vec3 standing = point.subtract(unit.scale(STAND_OFF));
        int slot = next;
        next = slot + 1 == POOL ? 0 : slot + 1;
        at[slot] = standing;
        headingX[slot] = (float) unit.x;
        headingZ[slot] = (float) unit.z;
        bornAt[slot] = clock;
        force[slot] = charge < MIN_FORCE ? MIN_FORCE : charge;
        floor[slot] = feet + 0.02;
    }

    /** How far through its life the mark in {@code slot} is, or a value outside 0..1 when none. */
    float age(int slot, float life) {
        return at[slot] == null ? -1.0f : (clock - bornAt[slot]) / life;
    }

    double x(int slot) {
        return at[slot].x;
    }

    double y(int slot) {
        return at[slot].y;
    }

    double z(int slot) {
        return at[slot].z;
    }

    float force(int slot) {
        return force[slot];
    }

    /** A bubble lives 1.4 s plus 3.2 times the chosen duration. */
    static float bubbleLife(float duration) {
        return 1.4f + duration * 3.2f;
    }

    /**
     * Writes the living bubbles for the world lens: camera-relative centre rising 0.22 blocks over the
     * life, radius growing from half to full in the first sixth; strength fading out from 72 %.
     *
     * @return how many were written
     */
    int bubbles(Vec3 camera, float size, float duration, float[] spots, float[] phases) {
        float life = bubbleLife(duration);
        int written = 0;
        for (int slot = 0; slot < POOL; slot++) {
            float age = age(slot, life);
            if (!(age >= 0.0f && age < 1.0f)) {
                continue;
            }
            int base = 4 * written++;
            Vec3 mark = at[slot];
            float growth = GlowMesh.smoothstep(0.0f, 1.0f, age * 6.0f);
            float strength = 1.0f - GlowMesh.smoothstep(0.72f, 1.0f, age);
            spots[base] = (float) (mark.x - camera.x);
            spots[base + 1] = (float) (mark.y - camera.y + 0.22f * age);
            spots[base + 2] = (float) (mark.z - camera.z);
            spots[base + 3] = BUBBLE_RADIUS * size * force[slot] * (0.5f + 0.5f * growth);
            phases[base] = strength;
            phases[base + 1] = 0.05f + 0.03f * strength;
            phases[base + 2] = age;
            phases[base + 3] = 0.0f;
        }
        return written;
    }

    void render(WorldRender.Context context, Style style, int rgb, float opacity, float size, float life) {
        Vec3 camera = context.camera();
        for (int slot = 0; slot < POOL; slot++) {
            float age = age(slot, life);
            if (age >= 0.0f && age < 1.0f) {
                Vec3 mark = at[slot].subtract(camera);
                float left = 1.0f - age;
                float fade = opacity * left * left;
                float scale = force[slot] * size;
                float x = (float) mark.x;
                float y = (float) mark.y;
                float z = (float) mark.z;
                if (style == Style.IMPACT) {
                    impact(x, y, z, headingX[slot], headingZ[slot], age, left, fade, scale, rgb);
                } else if (style == Style.SLASH) {
                    slash(x, y, z, headingX[slot], headingZ[slot], age, left * left, fade, scale, rgb,
                        (slot & 1) == 0 ? SLASH_LEAN : -SLASH_LEAN);
                } else {
                    // Shock lies flat 1.1 blocks under the struck point and spreads twice as fast.
                    axisU.set(1.0f, 0.0f, 0.0f);
                    axisV.set(0.0f, 0.0f, 1.0f);
                    float ground = (float) Math.max(y - 1.1, floor[slot] - camera.y);
                    band(x, ground, z, scale * (0.3f + age * 2.2f), scale * 0.2f * left,
                        GlowMesh.argb(GlowMesh.deepen(rgb, 0.2f), fade * 0.4f),
                        GlowMesh.argb(GlowMesh.lift(rgb, 0.5f), fade * 0.35f));
                }
            }
        }
        if (!mesh.isEmpty()) {
            mesh.draw(context);
        }
    }

    /** An upright ring across the blow, then five streaks thrown on past it. */
    private void impact(float x, float y, float z, float headingX, float headingZ, float age, float left, float fade,
                        float scale, int rgb) {
        int glow = GlowMesh.lift(rgb, 0.55f);
        axisU.set(-headingZ, 0.0f, headingX);
        axisV.set(0.0f, 1.0f, 0.0f);
        band(x, y, z, scale * (0.25f + age * 1.1f), scale * 0.16f * left,
            GlowMesh.argb(GlowMesh.deepen(rgb, 0.2f), fade * 0.45f), GlowMesh.argb(glow, fade * 0.5f));
        int head = GlowMesh.argb(glow, fade * 0.55f);
        int tail = glow & 0xFFFFFF;
        float half = scale * 0.05f * left;
        for (float seed : STREAK_SEEDS) {
            // Each streak leans off the blow's line by up to 0.6 of the side axis, then is cut to unit length.
            away.set(headingX, 0.0f, headingZ).fma((seed - 0.5f) * 1.2f, axisU).normalize();
            float reach = 1.6f * age * scale * (0.5f + seed);
            float rise = 0.6f * age * scale * (seed - 0.35f);
            tip.set(away).mul(reach).add(x, y + rise, z);
            root.set(away).mul(reach * 0.55f).add(x, y + rise * 0.55f, z);
            a.set(tip).add(0.0f, half, 0.0f);
            b.set(tip).sub(0.0f, half, 0.0f);
            c.set(root).sub(0.0f, half, 0.0f);
            d.set(root).add(0.0f, half, 0.0f);
            mesh.glow(head, head, tail, tail, a, b, c, d);
        }
    }

    /**
     * A crescent across the blow (ADR-0502): {@link #CRESCENT_PIECES} pieces spread over 2.1 radians about the upright, its
     * middle radius growing from half the scale to one and a quarter, its half-thickness a fifth of the scale shaped by
     * {@link #CRESCENT_BULGE} and shrinking with {@code shrink}; tipped forward or back by {@code lean}. Dark glass from
     * half to an eighth of the fade outwards, light from 0.45 of it to nothing.
     */
    private void slash(float x, float y, float z, float headingX, float headingZ, float age, float shrink, float fade,
                       float scale, int rgb, float lean) {
        float middle = scale * (0.5f + 0.75f * age);
        float bulge = 0.2f * scale * shrink;
        int glass = GlowMesh.deepen(rgb, 0.15f);
        int light = GlowMesh.lift(rgb, 0.55f);
        int glassIn = GlowMesh.argb(glass, 0.5f * fade);
        int glassOut = GlowMesh.argb(glass, 0.12f * fade);
        int lightIn = GlowMesh.argb(light, 0.45f * fade);
        axisU.set(-headingZ, 0.0f, headingX);
        for (int piece = 0; piece < CRESCENT_PIECES; piece++) {
            float near = bulge * CRESCENT_BULGE[piece];
            float far = bulge * CRESCENT_BULGE[piece + 1];
            if (near > 0.0f && far > 0.0f) {
                crescent(a, x, y, z, piece, lean, middle - near);
                crescent(b, x, y, z, piece + 1, lean, middle - far);
                crescent(c, x, y, z, piece + 1, lean, middle + far);
                crescent(d, x, y, z, piece, lean, middle + near);
                mesh.glassBand(glassIn, glassOut, a, b, c, d);
                mesh.glowBand(lightIn, light & 0xFFFFFF, a, b, c, d);
            }
        }
    }

    /** The crescent's edge {@code edge} at {@code radius}: sideways along {@link #axisU}, up by the lean. */
    private void crescent(Vector3f out, float x, float y, float z, int edge, float lean, float radius) {
        float side = CRESCENT_SIDE[edge] * radius;
        out.set(x + axisU.x * side, y + CRESCENT_UP[edge] * radius * lean, z + axisU.z * side);
    }

    /**
     * A ring of 40 segments round {@code (x, y, z)} in the plane of {@link #axisU} and {@link #axisV},
     * {@code width} either side of {@code radius}: glass and light, bright inside, clear outside.
     */
    private void band(float x, float y, float z, float radius, float width, int glass, int light) {
        float inner = radius - width;
        float outer = radius + width;
        int clearGlass = glass & 0xFFFFFF;
        int clearLight = light & 0xFFFFFF;
        for (int i = 0; i < RING_SEGMENTS; i++) {
            onRing(a, x, y, z, i, inner);
            onRing(b, x, y, z, i + 1, inner);
            onRing(c, x, y, z, i + 1, outer);
            onRing(d, x, y, z, i, outer);
            mesh.glassBand(glass, clearGlass, a, b, c, d);
            mesh.glowBand(light, clearLight, a, b, c, d);
        }
    }

    private void onRing(Vector3f out, float x, float y, float z, int corner, float radius) {
        float u = COS[corner] * radius;
        float v = SIN[corner] * radius;
        out.set(x + axisU.x * u + axisV.x * v, y + axisU.y * u + axisV.y * v, z + axisU.z * u + axisV.z * v);
    }
}
