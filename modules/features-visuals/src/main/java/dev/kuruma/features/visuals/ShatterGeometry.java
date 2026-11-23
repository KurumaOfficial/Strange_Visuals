package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.Argb;
import dev.kuruma.render.WorldPipelines;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/** Shatter's ribbons, expanding rings and glass. The two material passes share one mesh. */
final class ShatterGeometry {

    private static final int RING_STEPS = 48;
    private static final int SHARD_COUNT = 46;
    private static final int SPARK_COUNT = 26;
    private static final int CRACK_COUNT = 14;
    private static final int MAX_QUADS = ShatterDeathEffect.EFFECT_LIMIT
        * (5 * RING_STEPS + 2 * SHARD_COUNT + SPARK_COUNT + CRACK_COUNT);
    private static final float TAU = (float) (Math.PI * 2.0);
    private static final float[] RING_X = new float[RING_STEPS + 1];
    private static final float[] RING_Z = new float[RING_STEPS + 1];
    private static final Pattern[] PATTERNS = new Pattern[ShatterDeathEffect.EFFECT_LIMIT];
    private static final Vector3f LIGHT = new Vector3f(-0.42f, 0.78f, -0.46f).normalize();

    static {
        double step = Math.PI * 2.0 / RING_STEPS;
        for (int i = 0; i <= RING_STEPS; i++) {
            RING_X[i] = (float) Math.cos(i * step);
            RING_Z[i] = (float) Math.sin(i * step);
        }
        for (int slot = 0; slot < PATTERNS.length; slot++) {
            PATTERNS[slot] = pattern(slot);
        }
    }

    private final float[] positions = new float[MAX_QUADS * 12];
    private final int[] glass = new int[MAX_QUADS * 4];
    private final int[] glow = new int[MAX_QUADS * 4];
    private final Matrix4f rotation = new Matrix4f();
    private final Vector3f a = new Vector3f();
    private final Vector3f b = new Vector3f();
    private final Vector3f c = new Vector3f();
    private final Vector3f d = new Vector3f();
    private final Vector3f axis = new Vector3f();
    private final Vector3f side = new Vector3f();
    private final Vector3f lift = new Vector3f();
    private int quads;
    private float x;
    private float y;
    private float z;
    private float height;
    private float girth;
    private int rimColor;
    private int bright;
    private int deep;

    void add(Vec3 camera, Vec3 position, float height, float girth, float age, float seconds, int slot, int tint) {
        if (tint >>> 24 == 0) {
            return;
        }
        x = (float) (position.x - camera.x);
        y = (float) (position.y - camera.y);
        z = (float) (position.z - camera.z);
        this.height = height;
        this.girth = girth;
        int alpha = tint & 0xFF000000;
        rimColor = Argb.mix(tint, 0xFFFFFFFF, 0.55f) & 0xFFFFFF | alpha;
        bright = Argb.mix(tint, 0xFFFFFFFF, 0.62f) & 0xFFFFFF | alpha;
        deep = Argb.mix(tint, 0xFF000000, 0.32f) & 0xFFFFFF | alpha;

        Pattern pattern = PATTERNS[slot];
        float hold = hold(age);
        if (hold < 1.0f && hold > 0.02f) {
            cracks(pattern.cracks(), 1.0f - hold);
        }
        float progress = burstProgress(age);
        if (progress > 0.0f) {
            burst(pattern, progress, seconds);
        }
    }

    static float hold(float age) {
        return 1.0f - smooth(0.16f, 0.32f, age);
    }

    static float burstProgress(float age) {
        return Math.clamp((age - 0.28f) / 0.72f, 0.0f, 1.0f);
    }

    private static float smooth(float from, float to, float value) {
        float t = Math.clamp((value - from) / (to - from), 0.0f, 1.0f);
        return t * t * (3.0f - 2.0f * t);
    }

    private void cracks(Crack[] cracks, float wind) {
        float radius = girth * 0.42f;
        int color = Argb.fade(bright, wind * 0.7f);
        for (Crack crack : cracks) {
            float base = y + height * crack.up();
            a.set(x + crack.fromX() * radius, base, z + crack.fromZ() * radius);
            d.set(x + crack.toX() * radius, base + height * 0.12f, z + crack.toZ() * radius);
            ribbon(height * 0.012f, color);
        }
        ring(y + 0.02f, girth * (1.0f + wind * 0.8f), wind * 0.5f);
    }

    private void burst(Pattern pattern, float progress, float seconds) {
        float fade = 1.0f - smooth(0.72f, 1.0f, progress);
        float center = y + height * 0.55f;
        if (progress < 0.22f) {
            for (int i = 0; i < 3; i++) {
                float growth = smooth(0.0f, 0.16f + i * 0.14f, progress);
                ring(center, girth * (0.9f + growth * (4.5f + i * 2.6f)), (1.0f - growth) * (0.75f - i * 0.2f));
            }
        }

        float distance = (1.0f - (float) Math.exp(-progress * 1.3f)) / 1.3f;
        distance *= Math.max(1.0f, girth * 1.5f);
        float gravity = 2.2f * progress * progress;
        for (Shard shard : pattern.shards()) {
            drawShard(shard, center, distance * shard.speed(), gravity, progress, fade, seconds);
        }
        for (Spark spark : pattern.sparks()) {
            drawSpark(spark, center, progress, fade);
        }

        float dust = smooth(0.0f, 0.75f, progress);
        ring(y + 0.02f, girth * (1.2f + dust * 7.0f), (1.0f - dust) * fade * 0.35f);
    }

    private void drawShard(Shard shard, float center, float travel, float gravity, float progress, float fade, float seconds) {
        float dx = shard.x() * travel;
        float dy = shard.y() * travel * 0.75f;
        float dz = shard.z() * travel;
        float px = x + dx;
        float py = center + dy - gravity;
        float pz = z + dz;
        a.set(px, py, pz);
        d.set(px - dx * 0.3f, py - dy * 0.3f + gravity * 0.3f, pz - dz * 0.3f);
        ribbon(height * 0.02f * (0.6f + shard.width()), Argb.fade(bright, fade * 0.3f));

        float span = height * 0.08f * (0.45f + shard.width()) * (1.0f - progress * 0.3f);
        float spin = seconds * shard.spin() + shard.phase();
        rotation.translation(px, py, pz).rotateY(spin * 0.55f).rotateX(spin);
        rotation.transformPosition(0.0f, span * 1.7f, 0.0f, a);
        rotation.transformPosition(span, 0.0f, span * 0.3f, b);
        rotation.transformPosition(0.0f, -span * 1.1f, 0.0f, c);
        rotation.transformPosition(-span, 0.0f, -span * 0.3f, d);
        float gain = surfaceGain();
        int base = withGain(Argb.fade(deep, fade * 0.5f), gain);
        int tip = withGain(Argb.fade(bright, fade * 0.75f), gain);
        int rim = Argb.fade(bright, fade * 0.3f);
        int clearRim = bright & 0xFFFFFF;
        append(tip, base, base, base, rim, clearRim, clearRim, clearRim);
    }

    private void drawSpark(Spark spark, float center, float progress, float fade) {
        float phase = Math.min(1.0f, progress * spark.speed());
        float opacity = fade * (1.0f - phase) * 0.7f;
        if (opacity < 0.02f) {
            return;
        }
        float angle = spark.angle() + phase * 1.6f;
        float distance = girth * spark.radius() * (0.3f + phase);
        float px = x + (float) Math.cos(angle) * distance;
        float py = center + height * (phase * spark.rise() - 0.2f);
        float pz = z + (float) Math.sin(angle) * distance;
        float radius = height * 0.035f * (1.0f - phase * 0.5f);
        axis.set(px, py, pz);
        if (axis.lengthSquared() < 1.0e-8f) {
            return;
        }
        side.set(axis.z, 0.0f, -axis.x);
        if (side.lengthSquared() < 1.0e-8f * axis.lengthSquared()) {
            side.set(1.0f, 0.0f, 0.0f);
        }
        side.normalize(radius);
        axis.cross(side, lift).normalize(radius);
        a.set(px, py, pz).sub(side).sub(lift);
        b.set(px, py, pz).add(side).sub(lift);
        c.set(px, py, pz).add(side).add(lift);
        d.set(px, py, pz).sub(side).add(lift);
        int tint = Argb.fade(bright, opacity);
        append(0, 0, 0, 0, tint, tint, tint, tint);
    }

    private void ring(float atY, float radius, float alpha) {
        if (alpha < 0.01f) {
            return;
        }
        float inner = radius * 0.88f;
        int near = Argb.fade(rimColor, alpha * 0.5f);
        int light = Argb.fade(rimColor, alpha * 0.3f);
        int clear = rimColor & 0xFFFFFF;
        for (int i = 0; i < RING_STEPS; i++) {
            a.set(x + RING_X[i] * inner, atY, z + RING_Z[i] * inner);
            b.set(x + RING_X[i + 1] * inner, atY, z + RING_Z[i + 1] * inner);
            c.set(x + RING_X[i + 1] * radius, atY, z + RING_Z[i + 1] * radius);
            d.set(x + RING_X[i] * radius, atY, z + RING_Z[i] * radius);
            int surface = withGain(near, surfaceGain());
            append(surface, surface, clear, clear, light, light, clear, clear);
        }
    }

    /** Makes a strip from the endpoints currently in {@code a} and {@code d}. */
    private void ribbon(float width, int color) {
        if (color >>> 24 == 0) {
            return;
        }
        axis.set(d).sub(a);
        lift.set(a).add(d).mul(0.5f);
        float lengthSquared = axis.lengthSquared();
        float depthSquared = lift.lengthSquared();
        if (lengthSquared < 1.0e-8f || depthSquared < 1.0e-8f) {
            return;
        }
        axis.cross(lift, side);
        if (side.lengthSquared() < lengthSquared * depthSquared * 1.0e-8f) {
            return;
        }
        side.normalize(width);
        b.set(a).add(side);
        c.set(d).add(side);
        a.sub(side);
        d.sub(side);
        int surface = withGain(color, surfaceGain());
        append(surface, surface, surface, surface, color, color, color, color);
    }

    private static int withGain(int argb, float gain) {
        return argb & 0xFFFFFF | Math.min(255, Math.round((argb >>> 24) * gain)) << 24;
    }

    private float surfaceGain() {
        side.set(b).sub(a);
        lift.set(d).sub(a);
        side.cross(lift, axis);
        float normalLength = axis.length();
        lift.set(a).add(b).add(c).add(d).mul(0.25f);
        float distance = lift.length();
        if (normalLength < 1.0e-6f || distance < 1.0e-6f) {
            return 1.0f;
        }
        axis.div(normalLength);
        float incidence = Math.abs(axis.dot(lift) / distance);
        float diffusion = 0.6f + 0.4f * Math.abs(axis.dot(LIGHT));
        return Math.min(2.7f, 1.0f / Math.max(0.17f, incidence)) * diffusion;
    }

    private void append(int ga, int gb, int gc, int gd, int la, int lb, int lc, int ld) {
        if ((ga | gb | gc | gd | la | lb | lc | ld) >>> 24 == 0) {
            return;
        }
        int vertex = quads++ * 4;
        store(vertex, a, ga, la);
        store(vertex + 1, b, gb, lb);
        store(vertex + 2, c, gc, lc);
        store(vertex + 3, d, gd, ld);
    }

    private void store(int vertex, Vector3f position, int surface, int light) {
        int index = vertex * 3;
        positions[index] = position.x;
        positions[index + 1] = position.y;
        positions[index + 2] = position.z;
        glass[vertex] = surface;
        glow[vertex] = light;
    }

    void draw(WorldRender.Context context) {
        if (quads != 0) {
            drawPass(context, WorldPipelines.TRANSLUCENT_QUADS, glass);
            drawPass(context, WorldPipelines.GLOW_QUADS, glow);
            quads = 0;
        }
    }

    private void drawPass(WorldRender.Context context, RenderType type, int[] colors) {
        Matrix4f pose = context.pose().last().pose();
        VertexConsumer vertices = context.buffers().getBuffer(type);
        for (int i = 0; i < quads * 4; i += 4) {
            if ((colors[i] | colors[i + 1] | colors[i + 2] | colors[i + 3]) >>> 24 == 0) {
                continue;
            }
            for (int vertex = i; vertex < i + 4; vertex++) {
                int p = vertex * 3;
                vertices.addVertex(pose, positions[p], positions[p + 1], positions[p + 2]).setColor(colors[vertex]);
            }
        }
    }

    private static Pattern pattern(int slot) {
        Crack[] cracks = new Crack[CRACK_COUNT];
        for (int i = 0; i < cracks.length; i++) {
            int seed = i * 5 + slot * 13;
            float angle = noise(seed + 1) * TAU;
            cracks[i] = new Crack(0.15f + noise(seed) * 0.75f, (float) Math.cos(angle), (float) Math.sin(angle),
                (float) Math.cos(angle + 0.9f), (float) Math.sin(angle + 0.9f));
        }
        Shard[] shards = new Shard[SHARD_COUNT];
        for (int i = 0; i < shards.length; i++) {
            int seed = i * 7 + slot * 23;
            float variation = noise(seed + 1);
            float y = 1.0f - 2.0f * (i + 0.5f) / shards.length;
            float radius = (float) Math.sqrt(1.0f - y * y);
            float angle = i * 2.39996323f + noise(seed + 2) * 0.7f;
            shards[i] = new Shard((float) Math.cos(angle) * radius, y, (float) Math.sin(angle) * radius,
                1.5f + variation * 2.2f, noise(seed + 3), 2.2f + variation * 3.5f, i);
        }
        Spark[] sparks = new Spark[SPARK_COUNT];
        for (int i = 0; i < sparks.length; i++) {
            int seed = i * 9 + slot * 3 + 5;
            float first = noise(seed);
            float second = noise(seed + 1);
            sparks[i] = new Spark(second * TAU, 0.5f + first * 0.7f, 0.4f + first * 1.9f, 0.6f + second * 1.4f);
        }
        return new Pattern(cracks, shards, sparks);
    }

    static float noise(int seed) {
        int mixed = seed * 0x9E3779B1;
        mixed = (mixed ^ mixed >>> 15) * 0x85EBCA6B;
        return ((mixed ^ mixed >>> 13) >>> 8 & 0xFFFF) / 65535.0f;
    }

    private record Pattern(Crack[] cracks, Shard[] shards, Spark[] sparks) {
    }

    private record Crack(float up, float fromX, float fromZ, float toX, float toZ) {
    }

    private record Shard(float x, float y, float z, float speed, float width, float spin, int phase) {
    }

    private record Spark(float angle, float speed, float radius, float rise) {
    }
}
