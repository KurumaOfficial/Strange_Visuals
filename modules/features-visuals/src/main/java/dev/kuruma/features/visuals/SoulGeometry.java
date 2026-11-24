package dev.kuruma.features.visuals;

import dev.kuruma.api.client.WorldRender;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/**
 * Soul's light: a ring spreading on the ground, then feathered wings opening above the rising
 * body, seven halo bands round it and 22 sparks climbing past it.
 */
final class SoulGeometry {

    private static final int RING_PIECES = 48;
    private static final int HALO_BANDS = 7;
    private static final int HALO_PIECES = 24;
    private static final int SPARKS = 22;
    private static final double TURN = Math.PI * 2.0;
    /** Per effect slot and spark: its speed seed and its phase seed. */
    private static final float[][] SPARK_SPEED = new float[DeathBursts.EFFECT_LIMIT][SPARKS];
    private static final float[][] SPARK_PHASE = new float[DeathBursts.EFFECT_LIMIT][SPARKS];

    static {
        for (int slot = 0; slot < DeathBursts.EFFECT_LIMIT; slot++) {
            for (int spark = 0; spark < SPARKS; spark++) {
                int seed = 11 * spark + 5 * slot;
                SPARK_SPEED[slot][spark] = GlowMesh.noise(seed + 1);
                SPARK_PHASE[slot][spark] = GlowMesh.noise(seed + 2);
            }
        }
    }

    private final GlowMesh mesh = new GlowMesh(DeathBursts.EFFECT_LIMIT * FeatherWings.QUADS,
        DeathBursts.EFFECT_LIMIT * RING_PIECES,
        DeathBursts.EFFECT_LIMIT * (FeatherWings.QUADS + RING_PIECES + HALO_BANDS * HALO_PIECES + SPARKS));
    private final FeatherWings wings = new FeatherWings(mesh);
    private final Matrix4f local = new Matrix4f();
    private final Vector3f[] corners = {new Vector3f(), new Vector3f(), new Vector3f(), new Vector3f()};
    private final Vector3f view = new Vector3f();
    private final Vector3f across = new Vector3f();
    private final Vector3f upward = new Vector3f();

    /** How far the body has risen at {@code age}: from 0.85 of its height up by 2 x height + 4.5. */
    static float climb(float height, float age) {
        float eased = GlowMesh.smoothstep(0.0f, 1.0f, age);
        return 0.85f * height + (4.5f + 2.0f * height) * (0.6f * age + 0.4f * eased);
    }

    /** The risen body's scale at {@code age}: it swells by 14 %, then shrinks away at the end. */
    static float bodyScale(float age) {
        float swell = GlowMesh.smoothstep(0.0f, 0.4f, age);
        float shrink = GlowMesh.smoothstep(0.78f, 1.0f, age);
        return 1.0f + 0.14f * swell - 0.95f * shrink;
    }

    /** How present the light is: in over the first 15 %, out from 72 %. */
    static float presence(float age) {
        if (age >= 0.25f) {
            return 1.0f - GlowMesh.smoothstep(0.72f, 1.0f, age);
        }
        return GlowMesh.smoothstep(0.0f, 0.15f, age);
    }

    void add(Vec3 camera, Vec3 position, float yaw, float height, float girth, float age, float clock, int slot, int rgb,
             float opacity) {
        float shown = opacity * presence(age);
        if (shown < 0.01f) {
            return;
        }
        Vec3 base = position.subtract(camera);
        float spread = GlowMesh.smoothstep(0.0f, 0.35f, age);
        if (spread < 1.0f) {
            local.translation((float) base.x, (float) base.y + 0.02f, (float) base.z);
            groundRing(height * (0.4f + 1.6f * spread), opacity * 0.4f * (1.0f - spread), rgb);
        }
        float rise = climb(height, age);
        float open = GlowMesh.smoothstep(0.05f, 0.42f, age);
        float drift = 0.06f * (float) Math.sin(0.8 * clock + slot);
        local.translation((float) base.x + drift, (float) base.y + rise, (float) base.z)
            .rotateY((float) Math.toRadians(-yaw));
        float flap = 0.13f * open * (float) Math.sin(1.5 * clock + 1.3 * slot);
        float wingSpan = (0.22f + open) * Math.max(1.4f, height);
        wings.draw(local, 0.92f * height, 0.24f * girth, -0.32f * girth, wingSpan, open * shown, flap, 7 * slot,
            GlowMesh.deepen(rgb, 0.42f), GlowMesh.lift(rgb, 0.6f));
        halo(height, girth, open * shown, clock, rgb);
        sparks((float) base.x, (float) base.y + rise, (float) base.z, height, girth, age, slot, shown,
            GlowMesh.lift(rgb, 0.6f));
    }

    void draw(WorldRender.Context context) {
        if (!mesh.isEmpty()) {
            mesh.draw(context);
        }
    }

    /** Sets a corner from a point in the local frame. */
    private void place(int corner, double angle, float radius, float y) {
        local.transformPosition((float) Math.cos(angle) * radius, y, (float) Math.sin(angle) * radius, corners[corner]);
    }

    /** Seven light bands stacked up the body, widest in the middle, turning 0.4 rad a second. */
    private void halo(float height, float girth, float alpha, float clock, int rgb) {
        if (alpha < 0.01f) {
            return;
        }
        int glowColor = GlowMesh.lift(rgb, 0.5f);
        float thickness = 0.02f * height;
        double piece = TURN / HALO_PIECES;
        for (int band = 0; band < HALO_BANDS; band++) {
            float along = (band + 0.5f) / HALO_BANDS;
            float bulge = (float) Math.sin(along * Math.PI);
            float radius = girth * (0.7f + 1.1f * bulge);
            float level = along * height;
            int color = GlowMesh.argb(glowColor, 0.1f * alpha * bulge);
            for (int k = 0; k < HALO_PIECES; k++) {
                double start = 0.4 * clock + k * piece;
                place(0, start, radius, level - thickness);
                place(1, start + piece, radius, level - thickness);
                place(2, start + piece, radius, level + thickness);
                place(3, start, radius, level + thickness);
                mesh.glow(color, color, color, color, corners[0], corners[1], corners[2], corners[3]);
            }
        }
    }

    /** A flat ring from 88 % to all of {@code radius}: glass and light, both clear at the rim. */
    private void groundRing(float radius, float alpha, int rgb) {
        if (radius <= 0.0f || alpha < 0.01f) {
            return;
        }
        int glowColor = GlowMesh.lift(rgb, 0.55f);
        int clear = glowColor & 0xFFFFFF;
        double piece = TURN / RING_PIECES;
        for (int k = 0; k < RING_PIECES; k++) {
            double start = k * piece;
            place(0, start, 0.88f * radius, 0.0f);
            place(1, start + piece, 0.88f * radius, 0.0f);
            place(2, start + piece, radius, 0.0f);
            place(3, start, radius, 0.0f);
            mesh.glassBand(GlowMesh.argb(glowColor, 0.5f * alpha), clear, corners[0], corners[1], corners[2], corners[3]);
            mesh.glowBand(GlowMesh.argb(glowColor, 0.3f * alpha), clear, corners[0], corners[1], corners[2], corners[3]);
        }
    }

    /**
     * Sparks spiralling up past the body, each looping once over a stretch of the life; seen face on.
     * Their glass is clear, so only their light is drawn.
     */
    private void sparks(float x, float top, float z, float height, float girth, float age, int slot, float shown,
                        int glowColor) {
        float[] speeds = SPARK_SPEED[slot];
        float[] phases = SPARK_PHASE[slot];
        for (int spark = 0; spark < SPARKS; spark++) {
            float speed = speeds[spark];
            float phase = phases[spark];
            float loop = (phase + age * (0.7f + 0.9f * speed)) % 1.0f;
            float angle = 2.4f * loop + phase * (float) TURN;
            float distance = (0.4f + loop) * girth * (0.5f + 1.4f * speed);
            float size = 0.05f * height * (1.0f - 0.6f * loop);
            facing(x + distance * (float) Math.cos(angle), top + height * (1.1f * loop - 0.2f),
                z + distance * (float) Math.sin(angle), size, GlowMesh.argb(glowColor, 0.6f * shown * (1.0f - loop)));
        }
    }

    /** A square of half size {@code size} at a camera-relative point, turned to the eye. */
    private void facing(float px, float py, float pz, float size, int color) {
        view.set(px, py, pz);
        if (view.lengthSquared() < 1.0e-8f) {
            return;
        }
        view.normalize();
        // The world's up crossed with the view, or the world's x when looking straight up or down.
        across.set(view.z, 0.0f, -view.x);
        if (across.lengthSquared() < 1.0e-8f) {
            across.set(1.0f, 0.0f, 0.0f);
        }
        across.normalize(size);
        view.cross(across, upward).normalize(size);
        corners[0].set(px, py, pz).sub(across).sub(upward);
        corners[1].set(px, py, pz).add(across).sub(upward);
        corners[2].set(px, py, pz).add(across).add(upward);
        corners[3].set(px, py, pz).sub(across).add(upward);
        mesh.glow(color, color, color, color, corners[0], corners[1], corners[2], corners[3]);
    }
}
