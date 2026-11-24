package dev.kuruma.features.world;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import java.util.Random;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/**
 * Style 5's falling line glyphs (its {@code TimeChanger}, a port of LineGlyphs): lines that wander
 * along the world's axes in front of the player, turning every 0.5 to 2 blocks, at most 17 blocks
 * long, brightest at the head. A line that drifts 18 blocks off or out of a 60-degree cone round
 * the view fades out over 400 ms and a new one fades in. The lines are depth-tested, so they sit in
 * the world and never show through it; segments past 60 blocks are skipped.
 *
 * <p>As the reference, the lines move on the client tick, 0.21 blocks per tick at speed 1. The head
 * is drawn where it is between two ticks, so the motion is smooth at any frame rate.
 */
final class LineGlyphs implements WorldRender.Listener {

    private static final float FALL_STEP = 0.07f * 3;
    private static final float LINE_LENGTH = 17;
    private static final double RESPAWN_DISTANCE = 18;
    private static final double DRAW_DISTANCE = 60;
    private static final long FADE_NANOS = 400_000_000L;
    /** Room for a line's points: 17 blocks in steps of at least 0.021 (speed 0.1). */
    private static final int CAPACITY = 1024;
    /** The reference's halo: wider, fainter copies of each line under it. */
    private static final float[][] GLOW = {{8.0f, 0.04f}, {5.0f, 0.08f}, {2.5f, 0.15f}, {1.35f, 0.22f}};

    private final Random random = new Random();
    private final Vector3f normal = new Vector3f();
    private Line[] lines = new Line[0];
    private int count;
    private int color;
    private float thickness;
    private boolean glow;

    void configure(int color, float thickness, boolean glow) {
        this.color = color;
        this.thickness = thickness;
        this.glow = glow;
    }

    void clear() {
        count = 0;
    }

    /** One client tick: the lines move, the ones gone too far fade, and new ones fill up to {@code wanted}. */
    void tick(int wanted, float speed) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) {
            count = 0;
            return;
        }
        long now = System.nanoTime();
        float step = FALL_STEP * Math.max(0.1f, speed);
        Camera camera = mc.gameRenderer.getMainCamera();
        Vec3 view = Vec3.directionFromRotation(camera.xRot(), camera.yRot());
        Vec3 eye = camera.position();
        int alive = 0;
        for (int i = 0; i < count; i++) {
            Line line = lines[i];
            if (line.fading) {
                if (line.alpha(now) <= 0.01f) {
                    lines[i] = lines[count - 1];
                    lines[count - 1] = line;
                    count--;
                    i--;
                }
                continue;
            }
            line.advance(step, random);
            if (line.lost(player.position(), eye, view)) {
                line.fade(now);
            } else {
                alive++;
            }
        }
        for (int i = count - 1; i >= 0 && alive > wanted; i--) {
            if (!lines[i].fading) {
                lines[i].fade(now);
                alive--;
            }
        }
        while (alive < wanted) {
            if (count == lines.length) {
                Line[] grown = new Line[Math.max(16, count * 2)];
                System.arraycopy(lines, 0, grown, 0, count);
                lines = grown;
            }
            if (lines[count] == null) {
                lines[count] = new Line();
            }
            lines[count++].spawn(player, random, now);
            alive++;
        }
    }

    @Override
    public void render(WorldRender.Context context) {
        if (count == 0) {
            return;
        }
        long now = System.nanoTime();
        Vec3 camera = context.camera();
        PoseStack.Pose pose = context.pose().last();
        VertexConsumer buffer = context.buffers().getBuffer(RenderTypes.lines());
        float partial = context.partialTick();
        int userAlpha = color >>> 24;
        if (glow) {
            for (float[] pass : GLOW) {
                draw(buffer, pose, camera, partial, now, thickness * pass[0], pass[1], userAlpha);
            }
        }
        draw(buffer, pose, camera, partial, now, thickness, 1, userAlpha);
    }

    private void draw(VertexConsumer buffer, PoseStack.Pose pose, Vec3 camera, float partial, long now, float width,
                      float alphaScale, int userAlpha) {
        int rgb = color & 0xFFFFFF;
        for (int l = 0; l < count; l++) {
            Line line = lines[l];
            float lineAlpha = line.alpha(now) * alphaScale;
            if (line.size < 2 || lineAlpha <= 0.005f) {
                continue;
            }
            for (int i = 0; i < line.size - 1; i++) {
                int a = line.index(i);
                int b = line.index(i + 1);
                double bx = line.x[b];
                double by = line.y[b];
                double bz = line.z[b];
                if (i == line.size - 2) {
                    // The head between its last two ticks.
                    bx = line.x[a] + (bx - line.x[a]) * partial;
                    by = line.y[a] + (by - line.y[a]) * partial;
                    bz = line.z[a] + (bz - line.z[a]) * partial;
                }
                if (far(line.x[a], line.y[a], line.z[a], camera) || far(bx, by, bz, camera)) {
                    continue;
                }
                float segment = lineAlpha * (i + 1) / line.size;
                int argb = Math.clamp(Math.round(segment * userAlpha), 0, 255) << 24 | rgb;
                float x1 = (float) (line.x[a] - camera.x);
                float y1 = (float) (line.y[a] - camera.y);
                float z1 = (float) (line.z[a] - camera.z);
                float x2 = (float) (bx - camera.x);
                float y2 = (float) (by - camera.y);
                float z2 = (float) (bz - camera.z);
                normal.set(x2 - x1, y2 - y1, z2 - z1);
                if (normal.lengthSquared() > 0) {
                    normal.normalize();
                }
                buffer.addVertex(pose, x1, y1, z1).setColor(argb).setNormal(pose, normal).setLineWidth(width);
                buffer.addVertex(pose, x2, y2, z2).setColor(argb).setNormal(pose, normal).setLineWidth(width);
            }
        }
    }

    private static boolean far(double x, double y, double z, Vec3 camera) {
        double dx = x - camera.x;
        double dy = y - camera.y;
        double dz = z - camera.z;
        return dx * dx + dy * dy + dz * dz > DRAW_DISTANCE * DRAW_DISTANCE;
    }

    /** One line: its points in a ring, oldest first. */
    private static final class Line {
        final double[] x = new double[CAPACITY];
        final double[] y = new double[CAPACITY];
        final double[] z = new double[CAPACITY];
        int start;
        int size;
        double length;
        int dx;
        int dy;
        int dz;
        double travelled;
        double segment;
        boolean fading;
        long fadeFrom;

        int index(int i) {
            return (start + i) % CAPACITY;
        }

        void spawn(LocalPlayer player, Random random, long now) {
            double yaw = Math.toRadians(player.getYRot());
            double pitch = Math.toRadians(player.getXRot());
            double distance = 2 + random.nextDouble() * 6;
            Vec3 look = new Vec3(-Math.sin(yaw) * Math.cos(pitch), -Math.sin(pitch), Math.cos(yaw) * Math.cos(pitch));
            Vec3 right = look.cross(new Vec3(0, 1, 0)).normalize();
            Vec3 up = right.cross(look).normalize();
            double across = (random.nextDouble() - 0.5) * 24;
            double upward = (random.nextDouble() - 0.5) * 18;
            Vec3 at = player.position().add(look.scale(distance)).add(right.scale(across)).add(up.scale(upward));
            start = 0;
            size = 1;
            x[0] = at.x;
            y[0] = at.y;
            z[0] = at.z;
            length = 0;
            travelled = 0;
            turn(random);
            fading = false;
            fadeFrom = now;
        }

        void advance(float step, Random random) {
            int last = index(size - 1);
            int next = index(size);
            x[next] = x[last] + dx * step;
            y[next] = y[last] + dy * step;
            z[next] = z[last] + dz * step;
            if (size < CAPACITY) {
                size++;
            } else {
                start = (start + 1) % CAPACITY;
            }
            length += step;
            travelled += step;
            if (travelled >= segment) {
                travelled = 0;
                turn(random);
            }
            while (length > LINE_LENGTH && size > 2) {
                int first = index(0);
                int second = index(1);
                length -= Math.sqrt(square(x[second] - x[first]) + square(y[second] - y[first]) + square(z[second] - z[first]));
                start = (start + 1) % CAPACITY;
                size--;
            }
        }

        private void turn(Random random) {
            int axis = random.nextInt(6);
            dx = axis == 0 ? 1 : axis == 1 ? -1 : 0;
            dy = axis == 2 ? 1 : axis == 3 ? -1 : 0;
            dz = axis == 4 ? 1 : axis == 5 ? -1 : 0;
            segment = 0.5 + random.nextDouble() * 1.5;
        }

        boolean lost(Vec3 player, Vec3 eye, Vec3 view) {
            int head = index(size - 1);
            double hx = x[head];
            double hy = y[head];
            double hz = z[head];
            if (square(hx - player.x) + square(hy - player.y) + square(hz - player.z) > RESPAWN_DISTANCE * RESPAWN_DISTANCE) {
                return true;
            }
            double tx = hx - eye.x;
            double ty = hy - eye.y;
            double tz = hz - eye.z;
            double reach = Math.sqrt(tx * tx + ty * ty + tz * tz);
            return reach > 0 && (tx * view.x + ty * view.y + tz * view.z) / reach < 0.5;
        }

        void fade(long now) {
            float shown = alpha(now);
            fading = true;
            // Start the fade-out where the fade-in stood, so it never jumps: 1 - eased(t) = shown.
            double t = Math.acos(1 - 2 * (1 - shown)) / Math.PI;
            fadeFrom = now - (long) (t * FADE_NANOS);
        }

        /** The reference's 400 ms sine fade in, then out once the line is fading. */
        float alpha(long now) {
            float t = Math.clamp((now - fadeFrom) / (float) FADE_NANOS, 0, 1);
            float eased = (float) (1 - Math.cos(Math.PI * t)) / 2;
            return fading ? 1 - eased : eased;
        }

        private static double square(double value) {
            return value * value;
        }
    }
}
