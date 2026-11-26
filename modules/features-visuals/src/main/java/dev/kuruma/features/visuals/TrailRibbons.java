package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import net.minecraft.client.Camera;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;
import org.joml.Vector3f;

/** Four narrow trails along the local player's motion, with optional moving glints. */
final class TrailRibbons {
    private static final int HISTORY = 512;
    private static final int SAMPLES = 44;
    private static final int STRIPES = 4;
    private static final int SPARKS = 12;
    private static final long NANOS = 1_000_000_000L;
    private static final long MOTION_WINDOW = 120_000_000L;
    private static final long SAMPLE_OFFSET = 25_000_000L;

    private final long[] time = new long[HISTORY];
    private final double[] coordinates = new double[HISTORY * 3];
    private int head;
    private int count;
    private float visibility;
    private long lastFrame = Long.MIN_VALUE;
    private final Vector3d at = new Vector3d();
    private final Vector3d average = new Vector3d();

    private final float[] path = new float[SAMPLES * 3];
    private final float[] centers = new float[SAMPLES * STRIPES * 3];
    private final float[] widths = new float[SAMPLES * STRIPES * 3];
    private final int[] colors = new int[SAMPLES * STRIPES];
    private final Vector3f tangent = new Vector3f();
    private final Vector3f lateral = new Vector3f();
    private final Vector3f vertical = new Vector3f();

    void clear() {
        head = 0;
        count = 0;
        visibility = 0.0f;
        lastFrame = Long.MIN_VALUE;
    }

    void record(Vec3 feet, long now) {
        if (count > 0) {
            int latest = (head - 1) & (HISTORY - 1);
            int last = latest * 3;
            if (feet.distanceToSqr(coordinates[last], coordinates[last + 1], coordinates[last + 2]) > 64.0) {
                clear();
            } else if (now - time[latest] < 4_000_000L) {
                updatePoint(latest, feet);
                return;
            }
        }
        time[head] = now;
        updatePoint(head, feet);
        head = (head + 1) & (HISTORY - 1);
        count = Math.min(HISTORY, count + 1);
    }

    private void updatePoint(int index, Vec3 feet) {
        int at = index * 3;
        coordinates[at] = feet.x;
        coordinates[at + 1] = feet.y;
        coordinates[at + 2] = feet.z;
    }

    private int index(int logical) {
        return (head - count + logical) & (HISTORY - 1);
    }

    void sample(long wanted, Vector3d out) {
        int lower = 0;
        int upper = count - 1;
        while (upper - lower > 1) {
            int mid = (lower + upper) >>> 1;
            if (time[index(mid)] > wanted) {
                upper = mid;
            } else {
                lower = mid;
            }
        }
        lower = index(lower);
        upper = index(upper);
        long span = time[upper] - time[lower];
        double fraction = span <= 0 ? 0.0 : Math.clamp((wanted - time[lower]) / (double) span, 0.0, 1.0);
        int a = lower * 3;
        int b = upper * 3;
        out.set(interpolate(coordinates[a], coordinates[b], fraction),
            interpolate(coordinates[a + 1], coordinates[b + 1], fraction),
            interpolate(coordinates[a + 2], coordinates[b + 2], fraction));
    }

    private static double interpolate(double from, double to, double fraction) {
        return from + (to - from) * fraction;
    }

    static float nextVisibility(float previous, double speed, float seconds) {
        float step = Math.clamp(seconds, 0.0f, 0.1f);
        float change = speed > 0.7 ? step / 0.18f : -step / 0.45f;
        return Math.clamp(previous + change, 0.0f, 1.0f);
    }

    void render(WorldRender.Context context, Camera camera, Vec3 feet, float height, float lifetime, float size,
                float glow, int color, boolean showSparks) {
        long now = System.nanoTime();
        record(feet, now);
        float step = lastFrame == Long.MIN_VALUE ? 0.0f : (now - lastFrame) / (float) NANOS;
        lastFrame = now;
        sample(now - MOTION_WINDOW, at);
        double speed = (Math.hypot(feet.x - at.x, feet.z - at.z) + 0.35 * Math.abs(feet.y - at.y)) / 0.12;
        visibility = nextVisibility(visibility, speed, step);
        if (visibility <= 0.0f || count < 2) {
            return;
        }
        float intensity = GlowMesh.smoothstep(0.0f, 1.0f, visibility);
        double seconds = now % (NANOS * 86_400L) / (double) NANOS;
        measurePath(now, lifetime, height * 0.42f, context.camera());
        buildStripes(seconds, size, intensity, color);

        var pose = context.pose().last();
        VertexConsumer quads = context.buffers().getBuffer(WorldPipelines.GLOW_QUADS);
        if (glow > 0.0f) {
            draw(quads, pose, 1.0f + 5.0f * glow, 0.09f * glow);
            draw(quads, pose, 1.0f + 2.5f * glow, 0.14f * glow);
        }
        draw(quads, pose, 1.5f, 0.2f);
        draw(quads, pose, 1.0f, 0.75f);
        if (showSparks) {
            glints(quads, pose, camera, seconds, intensity, color);
        }
    }

    private void measurePath(long now, float duration, float lift, Vec3 camera) {
        for (int i = 0; i < SAMPLES; i++) {
            long wanted = now - (long) (NANOS * (double) duration * i / (SAMPLES - 1));
            average.zero();
            for (int tap = -2; tap <= 2; tap++) {
                sample(wanted + tap * SAMPLE_OFFSET, at);
                average.fma(3 - Math.abs(tap), at);
            }
            average.div(9.0);
            int p = i * 3;
            path[p] = (float) (average.x - camera.x);
            path[p + 1] = (float) (average.y + lift - camera.y);
            path[p + 2] = (float) (average.z - camera.z);
        }
    }

    private void buildStripes(double seconds, float size, float intensity, int color) {
        for (int i = 0; i < SAMPLES; i++) {
            int near = Math.max(0, i - 1) * 3;
            int far = Math.min(SAMPLES - 1, i + 1) * 3;
            tangent.set(path[near] - path[far], path[near + 1] - path[far + 1], path[near + 2] - path[far + 2]);
            if (tangent.lengthSquared() < 1.0e-8f) {
                tangent.set(0.0f, 0.0f, 1.0f);
            }
            tangent.normalize();
            lateral.set(-tangent.z, 0.0f, tangent.x);
            if (lateral.lengthSquared() < 0.04f) {
                lateral.set(1.0f, 0.0f, 0.0f);
            }
            lateral.normalize();
            vertical.set(lateral).cross(tangent).normalize();

            float share = i / (SAMPLES - 1.0f);
            float width = size * intensity * (0.24f + 0.25f * GlowMesh.smoothstep(0.0f, 0.25f, share))
                * (1.0f - 0.9f * GlowMesh.smoothstep(0.5f, 1.0f, share));
            float distanceFade = GlowMesh.smoothstep(0.0f, 0.08f, share)
                * (1.0f - GlowMesh.smoothstep(0.45f, 1.0f, share));
            int current = i * 3;
            for (int stripe = 0; stripe < STRIPES; stripe++) {
                int piece = stripe * SAMPLES + i;
                int p = piece * 3;
                double phase = stripe * 0.95 + share * 10.0 - seconds * 6.5;
                float offset = (float) Math.sin(phase) * size * 0.35f * intensity;
                float spread = (stripe - 1.5f) * 0.045f * share + (float) Math.cos(phase * 0.8) * offset * 0.4f;
                centers[p] = path[current] + lateral.x * spread + vertical.x * offset;
                centers[p + 1] = path[current + 1] + vertical.y * offset;
                centers[p + 2] = path[current + 2] + lateral.z * spread + vertical.z * offset;
                float lean = (float) Math.sin(phase * 0.7) * width * 0.65f;
                widths[p] = vertical.x * width + lateral.x * lean;
                widths[p + 1] = vertical.y * width;
                widths[p + 2] = vertical.z * width + lateral.z * lean;
                float shimmer = (float) Math.sin(phase * 2.2) * 0.14f + 0.8f;
                colors[piece] = GlowMesh.argb(GlowMesh.lift(color, share * 0.14f),
                    color >>> 24 == 0 ? 0.0f : (color >>> 24) / 255.0f * intensity * distanceFade * shimmer);
            }
        }
    }

    private void draw(VertexConsumer quads, PoseStack.Pose pose, float scale, float opacity) {
        for (int stripe = 0; stripe < STRIPES; stripe++) {
            int start = stripe * SAMPLES;
            for (int i = start; i + 1 < start + SAMPLES; i++) {
                int from = WorldDraw.fade(colors[i], opacity);
                int to = WorldDraw.fade(colors[i + 1], opacity);
                edge(quads, pose, i, -scale, from);
                edge(quads, pose, i, scale, WorldDraw.fade(from, 0.45f));
                edge(quads, pose, i + 1, scale, WorldDraw.fade(to, 0.45f));
                edge(quads, pose, i + 1, -scale, to);
            }
        }
    }

    private void edge(VertexConsumer quads, PoseStack.Pose pose, int piece, float scale, int color) {
        int p = piece * 3;
        quads.addVertex(pose, centers[p] + widths[p] * scale, centers[p + 1] + widths[p + 1] * scale,
            centers[p + 2] + widths[p + 2] * scale).setColor(color);
    }

    private void glints(VertexConsumer quads, PoseStack.Pose pose, Camera camera, double seconds, float intensity, int color) {
        var right = camera.leftVector();
        var up = camera.upVector();
        for (int i = 0; i < SPARKS; i++) {
            double clock = seconds * (1.0 + GlowMesh.noise(i * 31 + 2) * 0.6) + i * 0.47;
            float age = (float) (clock - Math.floor(clock));
            int point = 3 * Math.min(SAMPLES - 1, (int) ((0.12f + 0.63f * age) * SAMPLES));
            float x = path[point];
            float y = path[point + 1] + age * 0.24f;
            float z = path[point + 2];
            float radius = 0.024f * intensity * (1.0f - age * 0.4f);
            float shine = GlowMesh.smoothstep(0.0f, 0.18f, age) * (1.0f - GlowMesh.smoothstep(0.6f, 1.0f, age));
            int tint = GlowMesh.argb(GlowMesh.lift(color, 0.4f), (color >>> 24) / 255.0f * shine * intensity * 0.6f);
            quads.addVertex(pose, x + up.x() * radius, y + up.y() * radius, z + up.z() * radius).setColor(tint);
            quads.addVertex(pose, x + right.x() * radius, y + right.y() * radius, z + right.z() * radius).setColor(tint);
            quads.addVertex(pose, x - up.x() * radius, y - up.y() * radius, z - up.z() * radius).setColor(tint);
            quads.addVertex(pose, x - right.x() * radius, y - right.y() * radius, z - right.z() * radius).setColor(tint);
        }
    }
}
