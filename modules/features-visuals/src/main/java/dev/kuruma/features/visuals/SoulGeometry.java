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

    private static final int RING_STEPS = 48;
    private static final int HALO_RINGS = 7;
    private static final int HALO_STEPS = 24;
    private static final int SPARKS = 22;
    private static final float TAU = (float) (Math.PI * 2.0);

    private final GlowMesh mesh = new GlowMesh(DeathBursts.EFFECT_LIMIT * FeatherWings.QUADS,
        DeathBursts.EFFECT_LIMIT * (RING_STEPS + SPARKS),
        DeathBursts.EFFECT_LIMIT * (FeatherWings.QUADS + RING_STEPS + HALO_RINGS * HALO_STEPS + SPARKS));
    private final FeatherWings wings = new FeatherWings(mesh);
    private final Matrix4f frame = new Matrix4f();
    private final Vector3f qa = new Vector3f();
    private final Vector3f qb = new Vector3f();
    private final Vector3f qc = new Vector3f();
    private final Vector3f qd = new Vector3f();
    private final Vector3f axis = new Vector3f();
    private final Vector3f side = new Vector3f();
    private final Vector3f lift = new Vector3f();

    /** How far the body has risen at {@code age}: from 0.85 of its height up by 2 x height + 4.5. */
    static float climb(float height, float age) {
        float pull = age * age * (3.0f - 2.0f * age) * 0.4f + age * 0.6f;
        return height * 0.85f + (height * 2.0f + 4.5f) * pull;
    }

    /** The risen body's scale at {@code age}: it swells by 14 %, then shrinks away at the end. */
    static float bodyScale(float age) {
        return 1.0f + 0.14f * GlowMesh.smoothstep(0.0f, 0.4f, age) - 0.95f * GlowMesh.smoothstep(0.78f, 1.0f, age);
    }

    /** How present the light is: in over the first 15 %, out from 72 %. */
    static float presence(float age) {
        return age < 0.25f ? GlowMesh.smoothstep(0.0f, 0.15f, age) : 1.0f - GlowMesh.smoothstep(0.72f, 1.0f, age);
    }

    void add(Vec3 camera, Vec3 position, float yaw, float height, float girth, float age, float clock, int slot, int rgb,
             float opacity) {
        float presence = presence(age) * opacity;
        if (presence < 0.01f) {
            return;
        }
        float x = (float) (position.x - camera.x);
        float y = (float) (position.y - camera.y);
        float z = (float) (position.z - camera.z);
        float rise = climb(height, age);
        float open = GlowMesh.smoothstep(0.05f, 0.42f, age);
        float sway = (float) Math.sin(clock * 0.8 + slot) * 0.06f;
        int bright = GlowMesh.lift(rgb, 0.6f);

        float ground = GlowMesh.smoothstep(0.0f, 0.35f, age);
        if (ground < 1.0f) {
            frame.identity().translate(x, y + 0.02f, z);
            ring(height * (0.4f + ground * 1.6f), (1.0f - ground) * 0.4f * opacity, rgb);
        }
        frame.identity().translate(x + sway, y + rise, z).rotateY((float) Math.toRadians(-yaw));
        float span = Math.max(height, 1.4f) * (0.22f + open * 1.0f);
        float beat = (float) Math.sin(clock * 1.5 + slot * 1.3) * 0.13f * open;
        wings.draw(frame, height * 0.92f, girth * 0.24f, -girth * 0.32f, span, presence * open, beat, slot * 7,
            GlowMesh.deepen(rgb, 0.42f), GlowMesh.lift(rgb, 0.6f));
        halo(height, girth, presence * open, clock, rgb);

        for (int i = 0; i < SPARKS; i++) {
            float a = GlowMesh.noise(i * 11 + slot * 5 + 1);
            float b = GlowMesh.noise(i * 11 + 2 + slot * 5);
            float step = (age * (0.7f + a * 0.9f) + b) % 1.0f;
            float angle = b * TAU + step * 2.4f;
            float out = girth * (0.5f + a * 1.4f) * (0.4f + step);
            spark(x + (float) Math.cos(angle) * out, y + rise + height * (0.1f + step * 1.1f) - height * 0.3f,
                z + (float) Math.sin(angle) * out, height * 0.05f * (1.0f - step * 0.6f),
                GlowMesh.argb(bright, presence * (1.0f - step) * 0.6f), GlowMesh.argb(rgb, 0.0f));
        }
    }

    void draw(WorldRender.Context context) {
        if (!mesh.isEmpty()) {
            mesh.draw(context);
        }
    }

    private void halo(float height, float girth, float alpha, float clock, int rgb) {
        if (alpha < 0.01f) {
            return;
        }
        int bright = GlowMesh.lift(rgb, 0.5f);
        for (int i = 0; i < HALO_RINGS; i++) {
            float t = (i + 0.5f) / HALO_RINGS;
            float radius = girth * (0.7f + 1.1f * (float) Math.sin(t * Math.PI));
            float band = height * 0.02f;
            float atY = height * t;
            int fade = GlowMesh.argb(bright, alpha * 0.1f * (float) Math.sin(t * Math.PI));
            double step = Math.PI * 2.0 / HALO_STEPS;
            for (int k = 0; k < HALO_STEPS; k++) {
                double from = k * step + clock * 0.4;
                double to = from + step;
                frame.transformPosition((float) Math.cos(from) * radius, atY - band, (float) Math.sin(from) * radius, qa);
                frame.transformPosition((float) Math.cos(to) * radius, atY - band, (float) Math.sin(to) * radius, qb);
                frame.transformPosition((float) Math.cos(to) * radius, atY + band, (float) Math.sin(to) * radius, qc);
                frame.transformPosition((float) Math.cos(from) * radius, atY + band, (float) Math.sin(from) * radius, qd);
                mesh.lightQuad(qa, qb, qc, qd, fade, fade, fade, fade);
            }
        }
    }

    private void ring(float radius, float alpha, int rgb) {
        if (alpha < 0.01f || radius <= 0.0f) {
            return;
        }
        int bright = GlowMesh.lift(rgb, 0.55f);
        float inner = radius * 0.88f;
        double step = Math.PI * 2.0 / RING_STEPS;
        for (int i = 0; i < RING_STEPS; i++) {
            double from = i * step;
            double to = from + step;
            frame.transformPosition((float) Math.cos(from) * inner, 0.0f, (float) Math.sin(from) * inner, qa);
            frame.transformPosition((float) Math.cos(to) * inner, 0.0f, (float) Math.sin(to) * inner, qb);
            frame.transformPosition((float) Math.cos(to) * radius, 0.0f, (float) Math.sin(to) * radius, qc);
            frame.transformPosition((float) Math.cos(from) * radius, 0.0f, (float) Math.sin(from) * radius, qd);
            mesh.body(qa, qb, qc, qd, GlowMesh.argb(bright, alpha * 0.5f), GlowMesh.argb(bright, 0.0f));
            mesh.light(qa, qb, qc, qd, GlowMesh.argb(bright, alpha * 0.3f), GlowMesh.argb(bright, 0.0f));
        }
    }

    /** A square facing the eye: {@code rim} on the sheet, {@code centre} as light. */
    private void spark(float x, float y, float z, float radius, int centre, int rim) {
        axis.set(x, y, z);
        if (axis.lengthSquared() < 1.0e-8f) {
            return;
        }
        axis.normalize();
        side.set(0.0f, 1.0f, 0.0f).cross(axis);
        if (side.lengthSquared() < 1.0e-8f) {
            side.set(1.0f, 0.0f, 0.0f);
        }
        side.normalize().mul(radius);
        axis.cross(side, lift);
        lift.normalize().mul(radius);
        qa.set(x - side.x - lift.x, y - side.y - lift.y, z - side.z - lift.z);
        qb.set(x + side.x - lift.x, y + side.y - lift.y, z + side.z - lift.z);
        qc.set(x + side.x + lift.x, y + side.y + lift.y, z + side.z + lift.z);
        qd.set(x - side.x + lift.x, y - side.y + lift.y, z - side.z + lift.z);
        mesh.bodyQuad(qa, qb, qc, qd, rim, rim, rim, rim);
        mesh.lightQuad(qa, qb, qc, qd, centre, centre, centre, centre);
    }
}
