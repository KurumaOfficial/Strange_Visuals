package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.StrangeShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldTexture;
import java.awt.Color;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/**
 * Strange Visuals' FireFly: glowing motes drifting round the camera, each with two sparks circling
 * it and a fading trail, living 5.6-11.6 s and fading out over 0.42 s before coming back elsewhere.
 * They wander, are drawn towards a ring round a point ahead of the camera, are kept within a band of
 * height, and fade out when they stray too far. Turning the effect on or off eases over about 0.6 s.
 */
final class StrangeFireflies {

    /** The values the feature's settings give. */
    record Look(int count, float range, float size, float speed, float alpha, int trailLength, float trailLife,
                boolean rainbow, StrangeShaderTheme theme, int color) {
    }

    private static final WorldTexture TEXTURE = WorldTexture.classpath("/assets/kuruma/textures/strange_particles/firefly.png");
    private static final long FADE_OUT = 420L;

    private final List<Mote> motes = new ArrayList<>();
    private float toggle;
    private boolean on;
    private long lastToggle = System.nanoTime();

    /** Starts easing in or out. */
    void switchTo(boolean on) {
        this.on = on;
        lastToggle = System.nanoTime();
    }

    /** Whether anything is still to be drawn: on, or still fading out. */
    boolean showing() {
        return on || toggle > 0.005f;
    }

    void clear() {
        motes.clear();
    }

    /** Tops the motes up to the count each tick, round the camera. */
    void tick(Look look) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.level == null) {
            motes.clear();
            return;
        }
        Vec3 center = minecraft.gameRenderer.getMainCamera().position();
        int target = on ? Math.max(0, look.count()) : 0;
        while (motes.size() < target) {
            motes.add(new Mote(center, look.range()));
        }
    }

    private float updateToggle() {
        long now = System.nanoTime();
        float dt = Math.min(0.25f, (now - lastToggle) / 1_000_000_000f);
        lastToggle = now;
        float target = on ? 1.0f : 0.0f;
        float k = 1.0f - (float) Math.exp(-dt / 0.18f);
        toggle += (target - toggle) * k;
        if (Math.abs(toggle - target) < 0.0015f) {
            toggle = target;
        }
        if (!on && toggle <= 0.005f) {
            motes.clear();
        }
        return toggle;
    }

    void render(WorldRender.Context context, Look look) {
        float fade = updateToggle();
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        RenderType type = TEXTURE.glow();
        if (player == null || minecraft.level == null || motes.isEmpty() || fade <= 0.005f || type == null) {
            return;
        }
        long now = System.currentTimeMillis();
        Vec3 camera = context.camera();
        Vec3 forward = player.getViewVector(context.partialTick());
        Vec3 viewCenter = camera.add(forward.scale(Math.min(11.0, look.range() * 0.32)));
        for (Iterator<Mote> it = motes.iterator(); it.hasNext(); ) {
            Mote mote = it.next();
            mote.update(now, look.speed(), look.range(), viewCenter, look.trailLength());
            if (mote.dead) {
                it.remove();
            }
        }
        VertexConsumer buffer = context.buffers().getBuffer(type);
        Camera view = minecraft.gameRenderer.getMainCamera();
        for (Mote mote : motes) {
            draw(context.pose(), buffer, view, camera, mote, now, look);
        }
    }

    private void draw(PoseStack pose, VertexConsumer buffer, Camera view, Vec3 camera, Mote mote, long now, Look look) {
        float life = mote.life(now);
        if (life <= 0.0f) {
            return;
        }
        float fadeFactor = life > 0.7f ? 1.0f - (life - 0.7f) / 0.3f : 1.0f;
        fadeFactor *= easeInOutCubic(Math.max(0f, Math.min(1f, toggle)));
        int rgb = color(now, mote, look);
        float pulse = 0.82f + 0.28f * (float) Math.sin(now * 0.0056 + mote.seed * 8.0);
        float size = look.size() * pulse;
        int alpha = clamp((int) (look.alpha() * life * fadeFactor * fadeFactor));
        float x = (float) (mote.x - camera.x);
        float y = (float) (mote.y - camera.y);
        float z = (float) (mote.z - camera.z);
        sprite(pose, buffer, view, x, y, z, size, rgb, alpha, 0.0f);
        float orbit = 0.085f + (float) (Math.sin(now * 0.0017 + mote.seed * 12.0) * 0.02f);
        for (int i = 0; i < 2; i++) {
            double phase = now * 0.0028 + mote.seed * 10.0 + i * Math.PI;
            sprite(pose, buffer, view, x + (float) Math.cos(phase) * orbit, y + (float) Math.sin(phase * 1.5) * 0.032f,
                z + (float) Math.sin(phase) * orbit, size * 0.45f * fadeFactor, rgb, clamp((int) (alpha * 0.58f)),
                (float) Math.toDegrees(phase));
        }
        trail(pose, buffer, view, camera, mote, rgb, now, look);
    }

    private static void trail(PoseStack pose, VertexConsumer buffer, Camera view, Vec3 camera, Mote mote, int rgb, long now,
                              Look look) {
        if (mote.trail.isEmpty()) {
            return;
        }
        int total = mote.trail.size();
        int index = 0;
        float lifeMs = Math.max(1.0f, look.trailLife());
        for (Point point : mote.trail) {
            float age = (now - point.time) / lifeMs;
            if (age < 1.0f) {
                float head = total <= 1 ? 1.0f : index / (float) (total - 1);
                float fade = (1.0f - age) * (1.0f - age);
                float factor = fade * (0.35f + 0.65f * head);
                sprite(pose, buffer, view, (float) (point.x - camera.x), (float) (point.y - camera.y), (float) (point.z - camera.z),
                    look.size() * (0.40f + head * 0.56f), rgb, clamp((int) (look.alpha() * (0.20f + 0.80f * factor))), 0.0f);
            }
            index++;
        }
        long trimBefore = now - (long) lifeMs;
        while (!mote.trail.isEmpty() && mote.trail.peekFirst().time < trimBefore) {
            mote.trail.removeFirst();
        }
    }

    private static void sprite(PoseStack pose, VertexConsumer buffer, Camera view, float x, float y, float z, float size, int rgb,
                               int alpha, float spin) {
        if (alpha <= 0 || size <= 0.001f) {
            return;
        }
        int r = rgb >> 16 & 0xFF;
        int g = rgb >> 8 & 0xFF;
        int b = rgb & 0xFF;
        pose.pushPose();
        pose.translate(x, y, z);
        pose.mulPose(Axis.YP.rotationDegrees(-view.yRot()));
        pose.mulPose(Axis.XP.rotationDegrees(view.xRot()));
        if (spin != 0.0f) {
            pose.mulPose(Axis.ZP.rotationDegrees(spin));
        }
        pose.scale(size, size, 1.0f);
        Matrix4f m = pose.last().pose();
        buffer.addVertex(m, -0.5f, -0.5f, 0.0f).setUv(0.0f, 1.0f).setColor(r, g, b, alpha);
        buffer.addVertex(m, 0.5f, -0.5f, 0.0f).setUv(1.0f, 1.0f).setColor(r, g, b, alpha);
        buffer.addVertex(m, 0.5f, 0.5f, 0.0f).setUv(1.0f, 0.0f).setColor(r, g, b, alpha);
        buffer.addVertex(m, -0.5f, 0.5f, 0.0f).setUv(0.0f, 0.0f).setColor(r, g, b, alpha);
        pose.popPose();
    }

    private static int color(long now, Mote mote, Look look) {
        if (look.theme() != null) {
            return look.theme().color(now, now * 0.0014 + mote.seed * 4.0 + mote.x * 0.34 + mote.y * 0.19 + mote.z * 0.21);
        }
        if (look.rainbow()) {
            return Color.HSBtoRGB((float) ((now * 0.0002 + mote.seed * 0.35) % 1.0), 0.88f, 1.0f);
        }
        return look.color();
    }

    private static float easeInOutCubic(float t) {
        if (t < 0.5f) {
            return 4.0f * t * t * t;
        }
        float u = -2.0f * t + 2.0f;
        return 1.0f - u * u * u * 0.5f;
    }

    private static int clamp(int alpha) {
        return Math.max(0, Math.min(255, alpha));
    }

    private record Point(double x, double y, double z, long time) {
    }

    private static final class Mote {
        double x;
        double y;
        double z;
        double vx;
        double vy;
        double vz;
        final double seed = ThreadLocalRandom.current().nextDouble(0.0, 1.0);
        long born;
        long lifeTime;
        long lastUpdate;
        long lastMark;
        boolean dead;
        boolean fadingOut;
        long fadeOutStart;
        final ArrayDeque<Point> trail = new ArrayDeque<>();

        Mote(Vec3 center, float range) {
            respawn(center, range, System.currentTimeMillis());
        }

        void respawn(Vec3 center, float range, long now) {
            ThreadLocalRandom random = ThreadLocalRandom.current();
            double angle = random.nextDouble(0.0, Math.PI * 2.0);
            double radius = random.nextDouble(1.5, Math.max(2.5, range));
            x = center.x + Math.cos(angle) * radius;
            z = center.z + Math.sin(angle) * radius;
            y = center.y + random.nextDouble(-4.0, 6.5);
            vx = random.nextDouble(-0.018, 0.018);
            vy = random.nextDouble(-0.008, 0.012);
            vz = random.nextDouble(-0.018, 0.018);
            born = now;
            lifeTime = random.nextLong(5600L, 11600L);
            lastUpdate = now;
            lastMark = now;
            dead = false;
            fadingOut = false;
            fadeOutStart = 0L;
            trail.clear();
            trail.add(new Point(x, y, z, now));
        }

        private void mark(long now, int limit) {
            trail.addLast(new Point(x, y, z, now));
            while (trail.size() > Math.max(2, limit)) {
                trail.removeFirst();
            }
        }

        void update(long now, float speed, float range, Vec3 center, int trailLimit) {
            if (dead) {
                return;
            }
            if (fadingOut) {
                vx *= 0.94;
                vy *= 0.94;
                vz *= 0.94;
                x += vx * speed;
                y += vy * speed;
                z += vz * speed;
                if (now - lastMark >= 26L) {
                    lastMark = now;
                    mark(now, trailLimit);
                }
                if (now - fadeOutStart >= FADE_OUT) {
                    respawn(center, range, now);
                }
                return;
            }
            long dtMs = Math.max(1L, now - lastUpdate);
            lastUpdate = now;
            double dt = Math.min(0.07, dtMs / 1000.0) * speed;
            double wander = now * 0.0022 + seed * 12.3;
            vx += Math.cos(wander) * 0.0022 * dt;
            vz += Math.sin(wander * 1.2) * 0.0022 * dt;
            vy += Math.sin(wander * 0.8) * 0.0012 * dt;
            double orbitAngle = wander * 0.42 + seed * 9.0;
            double orbitRadius = Math.max(4.0, range * 0.72);
            double targetX = center.x + Math.cos(orbitAngle) * orbitRadius;
            double targetZ = center.z + Math.sin(orbitAngle) * orbitRadius;
            double targetY = center.y + Math.sin(wander * 0.9 + seed * 2.0) * 3.4;
            vx += (targetX - x) * 0.00095 * dt;
            vz += (targetZ - z) * 0.00095 * dt;
            vy += (targetY - y) * 0.00062 * dt;
            vx *= 0.985;
            vy *= 0.984;
            vz *= 0.985;
            x += vx * (dt * 60.0);
            y += vy * (dt * 60.0);
            z += vz * (dt * 60.0);
            double minY = center.y - Math.max(4.0, range * 0.30);
            double maxY = center.y + Math.max(6.0, range * 0.45);
            if (y < minY) {
                y = minY;
                vy = Math.abs(vy) * 0.7;
            }
            if (y > maxY) {
                y = maxY;
                vy = -Math.abs(vy) * 0.7;
            }
            double dx = x - center.x;
            double dy = y - center.y;
            double dz = z - center.z;
            double maxDist = range + 8.0;
            if (dx * dx + dy * dy + dz * dz > maxDist * maxDist || now - born > lifeTime) {
                fadingOut = true;
                fadeOutStart = now;
                return;
            }
            if (now - lastMark >= 20L) {
                lastMark = now;
                mark(now, trailLimit);
            }
        }

        float life(long now) {
            if (fadingOut) {
                float fade = 1.0f - Math.min(1.0f, (now - fadeOutStart) / (float) FADE_OUT);
                return fade * fade;
            }
            long age = Math.max(0L, now - born);
            if (lifeTime <= 0L) {
                return 0.0f;
            }
            float t = Math.min(1.0f, age / (float) lifeTime);
            float fadeIn = Math.min(1.0f, t / 0.18f);
            float fadeOut = Math.max(0.0f, 1.0f - t);
            return fadeIn * fadeOut * fadeOut;
        }
    }
}
