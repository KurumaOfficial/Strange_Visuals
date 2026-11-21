package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.StrangeShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldTexture;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

/**
 * Strange Visuals' world particles, shared by its kill effect, player particles and world
 * particles: a textured card facing the camera, added onto the scene, bouncing off full blocks.
 *
 * <p>Each tick a particle moves by its velocity times the frame factor (60 × the tick's seconds,
 * held to 1/240-1/20 s) and its speed multiplier; velocity loses 0.1% a frame and a tiny bit of
 * height. Hitting a full block on an axis reverses that axis (×1.1) and speeds the others (×1.35).
 * Its opacity eases to 1 over 0.4 s (quadratic out) while younger than the fade-in time and back to
 * 0 once older than the fade-out time. Drawn between its last two positions by the partial tick;
 * "bloom" draws a second card at half size.
 */
final class StrangeParticles {

    /** The reference's particle textures. */
    enum Type {
        HEART("heart"), STAR("star"), SNOW("snowflake"), BLOOM("firefly"), DOLLAR("dollar"), TRIANGLE("triangle"),
        SAKURA("sakura"), GEMINI("genshin"), SIMS("rhombus");

        final WorldTexture texture;

        Type(String file) {
            texture = WorldTexture.classpath("/assets/kuruma/textures/strange_particles/" + file + ".png");
        }
    }

    private static final double BASE_VELOCITY = 0.05;

    private StrangeParticles() {
    }

    /** The particle type a shader theme picks, as the reference maps them. */
    static Type typeOf(StrangeShaderTheme theme) {
        return switch (theme) {
            case AURORA, OCEAN -> Type.SNOW;
            case BLOOM -> Type.SAKURA;
            case SOLARIS, PLASMA -> Type.BLOOM;
            case TOXIN -> Type.DOLLAR;
            case FRACTAL, COBWEB -> Type.GEMINI;
            case VOID, MONSOON -> Type.SIMS;
            default -> Type.STAR;
        };
    }

    static final class Particle {
        final Type type;
        final int color;
        final float size;
        final double speed;
        final long born = System.currentTimeMillis();
        double x;
        double y;
        double z;
        double prevX;
        double prevY;
        double prevZ;
        double vx;
        double vy;
        double vz;
        // The reference's opacity animation: from, to, start and length, stepped each tick.
        double value;
        double from;
        double to;
        long animStart;
        double animMillis = 1;

        Particle(Type type, Vec3 at, Vec3 velocity, int color, float size, double speed) {
            this.type = type;
            this.x = at.x;
            this.y = at.y;
            this.z = at.z;
            this.prevX = x;
            this.prevY = y;
            this.prevZ = z;
            this.vx = velocity.x * BASE_VELOCITY;
            this.vy = velocity.y * BASE_VELOCITY;
            this.vz = velocity.z * BASE_VELOCITY;
            this.color = color;
            this.size = size;
            this.speed = speed;
        }

        boolean older(long now, long millis) {
            return now - millis >= born;
        }

        private boolean animating(long now) {
            return (now - animStart) / animMillis < 1.0;
        }

        /** Starts easing to {@code target} unless already easing to it or holding it, as the reference's safe run. */
        private void run(double target, long now) {
            if (animating(now) && (target == from || target == to || target == value)) {
                return;
            }
            from = value;
            to = target;
            animStart = now;
            animMillis = 400.0;
        }

        private void step(long now) {
            double part = (now - animStart) / animMillis;
            if (part < 1.0) {
                double eased = 1.0 - Math.pow(1.0 - part, 2);
                value = from + (to - from) * eased;
            } else {
                animStart = 0;
                value = to;
            }
        }

        void move(ClientLevel level, double frameFactor, double friction) {
            prevX = x;
            prevY = y;
            prevZ = z;
            if (level != null) {
                if (vx * vx + vy * vy + vz * vz > 0.0001) {
                    if (solid(level, x, y, z + vz)) {
                        vx *= 1.35F;
                        vy *= 1.35F;
                        vz *= -1.1;
                    }
                    if (solid(level, x, y + vy, z)) {
                        vx *= 1.35F;
                        vy *= -1.1;
                        vz *= 1.35F;
                    }
                    if (solid(level, x + vx, y, z)) {
                        vx *= -1.1;
                        vy *= 1.35F;
                        vz *= 1.35F;
                    }
                }
                vx *= friction;
                vy = vy * friction - 0.00002;
                vz *= friction;
            }
            double delta = frameFactor * speed;
            x += vx * delta;
            y += vy * delta;
            z += vz * delta;
        }
    }

    private static boolean solid(ClientLevel level, double x, double y, double z) {
        BlockPos pos = BlockPos.containing(x, y, z);
        return level.getBlockState(pos).isCollisionShapeFullBlock(level, pos);
    }

    /** One tick of the particles; {@code seconds} since the last. */
    static void update(List<Particle> particles, long fadeIn, long fadeOut, double seconds) {
        if (particles.isEmpty()) {
            return;
        }
        double clamped = Math.max(1.0 / 240.0, Math.min(1.0 / 20.0, seconds));
        double frameFactor = clamped * 60.0;
        double friction = Math.pow(0.999, frameFactor);
        ClientLevel level = Minecraft.getInstance().level;
        long now = System.currentTimeMillis();
        for (Particle particle : particles) {
            particle.move(level, frameFactor, friction);
            if (!particle.older(now, fadeIn)) {
                particle.run(1, now);
            } else if (particle.older(now, fadeOut)) {
                particle.run(0, now);
            }
            if (particle.animating(now)) {
                particle.step(now);
            }
        }
    }

    static void render(WorldRender.Context context, List<Particle> particles) {
        if (particles.isEmpty()) {
            return;
        }
        Quaternionf rotation = Minecraft.getInstance().gameRenderer.getMainCamera().rotation();
        Vec3 camera = context.camera();
        float t = Mth.clamp(context.partialTick(), 0.0f, 1.0f);
        PoseStack pose = context.pose();
        Type lastType = null;
        VertexConsumer buffer = null;
        for (Particle particle : particles) {
            int alpha = (int) ((float) particle.value * 255);
            if (alpha <= 0) {
                continue;
            }
            if (particle.type != lastType) {
                lastType = particle.type;
                RenderType type = particle.type.texture.glow();
                buffer = type == null ? null : context.buffers().getBuffer(type);
            }
            if (buffer == null) {
                continue;
            }
            pose.pushPose();
            pose.translate((float) (particle.prevX + (particle.x - particle.prevX) * t - camera.x),
                (float) (particle.prevY + (particle.y - particle.prevY) * t - camera.y),
                (float) (particle.prevZ + (particle.z - particle.prevZ) * t - camera.z));
            pose.mulPose(rotation);
            Matrix4f m = pose.last().pose();
            float s = particle.size;
            card(buffer, m, -s, -s, s * 2, particle.color, alpha);
            if (particle.type == Type.BLOOM) {
                card(buffer, m, -s / 2, -s / 2, s, particle.color, alpha);
            }
            pose.popPose();
        }
    }

    private static void card(VertexConsumer buffer, Matrix4f m, float x, float y, float size, int color, int alpha) {
        int r = color >> 16 & 0xFF;
        int g = color >> 8 & 0xFF;
        int b = color & 0xFF;
        float x2 = x + size;
        float y2 = y + size;
        buffer.addVertex(m, x, y, 0.0f).setUv(0, 1).setColor(r, g, b, alpha);
        buffer.addVertex(m, x2, y, 0.0f).setUv(1, 1).setColor(r, g, b, alpha);
        buffer.addVertex(m, x2, y2, 0.0f).setUv(1, 0).setColor(r, g, b, alpha);
        buffer.addVertex(m, x, y2, 0.0f).setUv(0, 0).setColor(r, g, b, alpha);
    }
}
