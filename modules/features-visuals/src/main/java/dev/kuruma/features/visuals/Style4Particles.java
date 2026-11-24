package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldTexture;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/** The style 4 star, drawn additively against the level's depth buffer. */
final class Style4Particles {

    static final WorldTexture STAR = WorldTexture.classpath("/assets/kuruma/textures/particles/style4/glow_star.png");
    private static final int CAPACITY = 500;
    private static final float FADE_IN = 0.15f;
    private static final float DRAG = 0.97f;
    private final int capacity;
    private final List<Star> stars;
    private long lastFrame;

    Style4Particles() {
        this(CAPACITY);
    }

    Style4Particles(int capacity) {
        this.capacity = capacity;
        this.stars = new ArrayList<>(Math.min(CAPACITY, capacity));
    }

    void clear() {
        stars.clear();
        lastFrame = 0L;
    }

    void burst(double x, double y, double z, int count, float spread, float gravity) {
        int amount = reserve(count);
        ThreadLocalRandom random = ThreadLocalRandom.current();
        long born = System.nanoTime();
        for (int i = 0; i < amount; i++) {
            double yaw = random.nextDouble(Math.TAU);
            double pitch = (random.nextDouble() - 0.3) * (Math.PI / 2.0);
            double horizontal = Math.cos(pitch) * spread * random.nextDouble(0.5, 1.0);
            double vertical = Math.sin(pitch) * spread * random.nextDouble(0.3, 1.0) + 0.3 * spread;
            add(x + random.nextDouble(-0.15, 0.15), y + random.nextDouble(-0.15, 0.15),
                z + random.nextDouble(-0.15, 0.15), horizontal * Math.cos(yaw), vertical, horizontal * Math.sin(yaw),
                gravity, DRAG, (float) i / amount, 0.8f + random.nextFloat() * 0.4f, born);
        }
    }

    void launchRing(double x, double y, double z, int count, float speed) {
        int amount = reserve(count);
        ThreadLocalRandom random = ThreadLocalRandom.current();
        long born = System.nanoTime();
        for (int i = 0; i < amount; i++) {
            float phase = (float) i / amount;
            double angle = Math.TAU * i / amount;
            double velocity = speed * random.nextDouble(0.25, 1.75);
            add(x, y + 0.1, z, velocity * Math.cos(angle), 0.0, velocity * Math.sin(angle),
                0f, 0.95f, phase, 0.9f + random.nextFloat() * 0.2f, born);
        }
    }

    void leaveTrail(Vec3 position, int count, float spread, float gravity, float height) {
        int amount = reserve(count);
        ThreadLocalRandom random = ThreadLocalRandom.current();
        long born = System.nanoTime();
        for (int i = 0; i < amount; i++) {
            double angle = random.nextDouble(Math.TAU);
            double velocity = random.nextDouble() * spread * 0.3;
            double dy = (random.nextDouble() - 0.3) * spread * 0.2;
            double y = height > 0 ? height + random.nextDouble(0.3) : random.nextDouble(-0.05, 0.05);
            add(position.x + random.nextDouble(-0.1, 0.1), position.y + y, position.z + random.nextDouble(-0.1, 0.1),
                velocity * Math.cos(angle), dy, velocity * Math.sin(angle), gravity, DRAG, (float) i / amount,
                0.7f + random.nextFloat() * 0.6f, born);
        }
    }

    private int reserve(int count) {
        int amount = Math.min(count, capacity);
        int excess = stars.size() + amount - capacity;
        if (excess > 0) {
            stars.subList(0, excess).clear();
        }
        return amount;
    }

    private void add(double x, double y, double z, double vx, double vy, double vz, float gravity, float drag,
                     float hue, float scale, long born) {
        stars.add(new Star(x, y, z, vx, vy, vz, gravity, drag, hue, scale, born));
    }

    void render(WorldRender.Context context, Camera view, float lifetime, float size, float fadeSpeed, int color,
                boolean rainbow, boolean trails) {
        if (stars.isEmpty()) {
            lastFrame = 0L;
            return;
        }
        long now = System.nanoTime();
        float ticks = lastFrame == 0L ? 0f : Math.min((now - lastFrame) * 1.0e-9f, 0.1f) * 20f;
        lastFrame = now;
        RenderType type = STAR.glow();
        if (type == null) {
            return;
        }
        VertexConsumer buffer = context.buffers().getBuffer(type);
        float hue = rainbow ? (System.currentTimeMillis() % 3000L) / 3000f : 0f;
        Vec3 camera = context.camera();
        for (int i = stars.size() - 1; i >= 0; i--) {
            Star star = stars.get(i);
            float age = (now - star.born) * 1.0e-9f / lifetime;
            if (age > 1f) {
                stars.remove(i);
                continue;
            }
            double oldX = star.x;
            double oldY = star.y;
            double oldZ = star.z;
            star.step(ticks);
            float coverage = opacity(age, fadeSpeed);
            double x = star.x - camera.x;
            double y = star.y - camera.y;
            double z = star.z - camera.z;
            if (coverage <= 0.01f || x * x + y * y + z * z > 400.0) {
                continue;
            }
            int rgb = rainbow ? Color.HSBtoRGB((hue + star.hue) % 1f, 0.8f, 1f) : color | 0xFF000000;
            int argb = ColorCycles.fade(rgb, coverage);
            float diameter = size * coverage * star.scale;
            quad(context.pose(), view, buffer, x, y, z, diameter, argb);
            if (trails && age > FADE_IN && star.gravity != 0f && star.vy < 0) {
                trail(context.pose(), view, buffer, x, y, z, oldX - star.x, oldY - star.y, oldZ - star.z, diameter, argb);
            }
        }
    }

    private static void trail(PoseStack pose, Camera view, VertexConsumer buffer, double x, double y, double z,
                              double dx, double dy, double dz, float diameter, int color) {
        if (dx * dx + dy * dy + dz * dz < 0.0001) {
            return;
        }
        for (int step = 1; step < 3; step++) {
            float along = step / 3f;
            float falloff = 0.5f * (1f - along);
            quad(pose, view, buffer, x + dx * along, y + dy * along, z + dz * along, diameter * falloff,
                ColorCycles.fade(color, falloff));
        }
    }

    static void quad(PoseStack pose, Camera view, VertexConsumer buffer, double x, double y, double z,
                             float diameter, int color) {
        pose.pushPose();
        pose.translate(x, y, z);
        pose.mulPose(view.rotation());
        Matrix4f matrix = pose.last().pose();
        float half = diameter * 0.5f;
        buffer.addVertex(matrix, -half, half, 0f).setUv(0f, 1f).setColor(color);
        buffer.addVertex(matrix, half, half, 0f).setUv(1f, 1f).setColor(color);
        buffer.addVertex(matrix, half, -half, 0f).setUv(1f, 0f).setColor(color);
        buffer.addVertex(matrix, -half, -half, 0f).setUv(0f, 0f).setColor(color);
        pose.popPose();
    }

    static float opacity(float age, float fadeSpeed) {
        if (age < FADE_IN) {
            return age / FADE_IN;
        }
        float fadeSpan = 0.3f / fadeSpeed;
        return Math.min(1f, (1f - age) / fadeSpan);
    }

    private static final class Star {
        double x;
        double y;
        double z;
        double vx;
        double vy;
        double vz;
        final float gravity;
        final float drag;
        final float hue;
        final float scale;
        final long born;

        Star(double x, double y, double z, double vx, double vy, double vz, float gravity, float drag,
             float hue, float scale, long born) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.vx = vx;
            this.vy = vy;
            this.vz = vz;
            this.gravity = gravity;
            this.drag = drag;
            this.hue = hue;
            this.scale = scale;
            this.born = born;
        }

        void step(float ticks) {
            x += vx * ticks;
            y += vy * ticks;
            z += vz * ticks;
            float damping = (float) Math.pow(drag, ticks);
            vx *= damping;
            vy = (vy - gravity * ticks) * damping;
            vz *= damping;
        }
    }
}
