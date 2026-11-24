package dev.kuruma.features.visuals;

import dev.kuruma.api.client.WorldRender;
import java.util.Arrays;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/**
 * Glass-and-light marks left where a blow lands: an Impact ring facing the attacker with five
 * streaks thrown past it, a Shock ring opening on the ground, or a soap bubble drifting up (drawn
 * by the world lens from {@link #bubbles}). Up to eight at once, the oldest replaced first. Ages run on a clock that steps at most 50 ms per frame, so a stalled frame does
 * not skip an effect.
 */
final class StrikeEffects {

    enum Style { IMPACT, SHOCK }

    static final int POOL = 8;
    private static final int RING_SEGMENTS = 40;
    private static final int STREAKS = 5;
    private static final float STAND_OFF = 0.3f;
    private static final float MAX_STEP = 0.05f;
    private static final float BUBBLE_RADIUS = 0.45f;

    private final double[] atX = new double[POOL];
    private final double[] atY = new double[POOL];
    private final double[] atZ = new double[POOL];
    private final float[] dirX = new float[POOL];
    private final float[] dirZ = new float[POOL];
    private final float[] born = new float[POOL];
    private final float[] force = new float[POOL];
    private final boolean[] used = new boolean[POOL];
    private final GlowMesh mesh = new GlowMesh(0, POOL * RING_SEGMENTS, POOL * (RING_SEGMENTS + STREAKS));
    private final Vector3f a = new Vector3f();
    private final Vector3f b = new Vector3f();
    private final Vector3f c = new Vector3f();
    private final Vector3f d = new Vector3f();
    private int next;
    private float clock;
    private long lastFrame = Long.MIN_VALUE;

    void clear() {
        Arrays.fill(used, false);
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
        Vec3 back = point.subtract(eye);
        float fx = 0.0f;
        float fy = 0.0f;
        float fz = 1.0f;
        if (back.lengthSqr() > 0.0001) {
            Vec3 along = back.normalize();
            fx = (float) along.x;
            fy = (float) along.y;
            fz = (float) along.z;
        }
        atX[next] = point.x - fx * STAND_OFF;
        atY[next] = point.y - fy * STAND_OFF;
        atZ[next] = point.z - fz * STAND_OFF;
        dirX[next] = fx;
        dirZ[next] = fz;
        born[next] = clock;
        force[next] = Math.max(0.35f, charge);
        used[next] = true;
        next = (next + 1) % POOL;
    }

    /** How far through its life the mark in {@code slot} is, or a value outside 0..1 when none. */
    float age(int slot, float life) {
        return used[slot] ? (clock - born[slot]) / life : -1.0f;
    }

    double x(int slot) {
        return atX[slot];
    }

    double y(int slot) {
        return atY[slot];
    }

    double z(int slot) {
        return atZ[slot];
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
        int count = 0;
        for (int i = 0; i < POOL; i++) {
            float age = age(i, life);
            if (age < 0.0f || age >= 1.0f) {
                continue;
            }
            float grown = Math.min(1.0f, age * 6.0f);
            grown = grown * grown * (3.0f - 2.0f * grown);
            int row = count * 4;
            spots[row] = (float) (atX[i] - camera.x);
            spots[row + 1] = (float) (atY[i] - camera.y + age * 0.22f);
            spots[row + 2] = (float) (atZ[i] - camera.z);
            spots[row + 3] = BUBBLE_RADIUS * size * force[i] * (0.5f + grown * 0.5f);
            float fade = 1.0f - GlowMesh.smoothstep(0.72f, 1.0f, age);
            phases[row] = fade;
            phases[row + 1] = 0.05f + fade * 0.03f;
            phases[row + 2] = age;
            phases[row + 3] = 0.0f;
            count++;
        }
        return count;
    }

    void render(WorldRender.Context context, Style style, int rgb, float opacity, float size, float life) {
        Vec3 camera = context.camera();
        for (int i = 0; i < POOL; i++) {
            float age = age(i, life);
            if (age < 0.0f || age >= 1.0f) {
                continue;
            }
            float x = (float) (atX[i] - camera.x);
            float y = (float) (atY[i] - camera.y);
            float z = (float) (atZ[i] - camera.z);
            float scale = size * force[i];
            if (style == Style.SHOCK) {
                shock(x, y, z, age, scale, rgb, opacity);
            } else {
                impact(x, y, z, dirX[i], dirZ[i], age, scale, rgb, opacity);
            }
        }
        if (!mesh.isEmpty()) {
            mesh.draw(context);
        }
    }

    private void impact(float x, float y, float z, float fx, float fz, float age, float size, int rgb, float opacity) {
        float open = size * (0.25f + age * 1.1f);
        float band = size * 0.16f * (1.0f - age);
        float fade = (1.0f - age) * (1.0f - age) * opacity;
        int deep = GlowMesh.deepen(rgb, 0.2f);
        int bright = GlowMesh.lift(rgb, 0.55f);
        float sideX = -fz;
        float sideZ = fx;
        float step = (float) (Math.PI * 2.0 / RING_SEGMENTS);
        for (int i = 0; i < RING_SEGMENTS; i++) {
            float from = i * step;
            float to = from + step;
            upright(a, x, y, z, sideX, sideZ, from, open - band);
            upright(b, x, y, z, sideX, sideZ, to, open - band);
            upright(c, x, y, z, sideX, sideZ, to, open + band);
            upright(d, x, y, z, sideX, sideZ, from, open + band);
            mesh.body(a, b, c, d, GlowMesh.argb(deep, fade * 0.45f), GlowMesh.argb(deep, 0.0f));
            mesh.light(a, b, c, d, GlowMesh.argb(bright, fade * 0.5f), GlowMesh.argb(bright, 0.0f));
        }
        for (int i = 0; i < STREAKS; i++) {
            float seed = GlowMesh.noise(i * 5 + 1);
            float spread = (seed - 0.5f) * 1.2f;
            float reach = size * (0.5f + seed) * age * 1.6f;
            float thin = size * 0.05f * (1.0f - age);
            float ox = fx + sideX * spread;
            float oz = fz + sideZ * spread;
            float length = (float) Math.sqrt(ox * ox + oz * oz);
            ox /= length;
            oz /= length;
            float rise = (seed - 0.35f) * size * 0.6f * age;
            a.set(x + ox * reach, y + rise + thin, z + oz * reach);
            b.set(x + ox * reach, y + rise - thin, z + oz * reach);
            c.set(x + ox * reach * 0.55f, y + rise * 0.55f - thin, z + oz * reach * 0.55f);
            d.set(x + ox * reach * 0.55f, y + rise * 0.55f + thin, z + oz * reach * 0.55f);
            int head = GlowMesh.argb(bright, fade * 0.55f);
            int tail = GlowMesh.argb(bright, 0.0f);
            mesh.lightQuad(a, b, c, d, head, head, tail, tail);
        }
    }

    private void shock(float x, float y, float z, float age, float size, int rgb, float opacity) {
        float open = size * (0.3f + age * 2.2f);
        float band = size * 0.2f * (1.0f - age);
        float fade = (1.0f - age) * (1.0f - age) * opacity;
        float floor = y - 1.1f;
        int deep = GlowMesh.deepen(rgb, 0.2f);
        int bright = GlowMesh.lift(rgb, 0.5f);
        float step = (float) (Math.PI * 2.0 / RING_SEGMENTS);
        for (int i = 0; i < RING_SEGMENTS; i++) {
            float from = i * step;
            float to = from + step;
            flat(a, x, floor, z, from, open - band);
            flat(b, x, floor, z, to, open - band);
            flat(c, x, floor, z, to, open + band);
            flat(d, x, floor, z, from, open + band);
            mesh.body(a, b, c, d, GlowMesh.argb(deep, fade * 0.4f), GlowMesh.argb(deep, 0.0f));
            mesh.light(a, b, c, d, GlowMesh.argb(bright, fade * 0.35f), GlowMesh.argb(bright, 0.0f));
        }
    }

    /** A point of a ring standing upright across the blow, {@code side} being its horizontal axis. */
    private static void upright(Vector3f out, float x, float y, float z, float sideX, float sideZ, float angle,
                                float radius) {
        float across = (float) Math.cos(angle) * radius;
        float up = (float) Math.sin(angle) * radius;
        out.set(x + sideX * across, y + up, z + sideZ * across);
    }

    private static void flat(Vector3f out, float x, float y, float z, float angle, float radius) {
        out.set(x + (float) Math.cos(angle) * radius, y, z + (float) Math.sin(angle) * radius);
    }
}
