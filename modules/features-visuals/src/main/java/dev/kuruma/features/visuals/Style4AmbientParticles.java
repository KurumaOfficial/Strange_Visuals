package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.features.visuals.AmbientParticlesFeature.Style4Mode;
import dev.kuruma.features.visuals.particles.ParticleSystem;
import dev.kuruma.render.WorldPipelines;
import dev.kuruma.render.WorldTexture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/** Local decorative particles. Their glow and geometry both test against the world's depth. */
final class Style4AmbientParticles {

    static final WorldTexture HALO = WorldTexture.classpath("/assets/kuruma/textures/particles/firefly.png");
    private static final int MAX_COUNT = 200;
    private static final int TRAIL_POINTS = 55;
    private static final double TRAIL_INTERVAL = 1.0 / 60.0;
    private final List<Drift> particles = new ArrayList<>(MAX_COUNT);
    private final BlockPos.MutableBlockPos probe = new BlockPos.MutableBlockPos();
    private final Matrix4f model = new Matrix4f();
    private final Vector3f right = new Vector3f();
    private final Vector3f up = new Vector3f();
    private ClientLevel level;
    private Style4Mode mode;
    private long lastFrame;

    void clear() {
        particles.clear();
        level = null;
        mode = null;
        lastFrame = 0;
    }

    void tick(ClientLevel current, LocalPlayer player, Style4Mode selected, int count, float radius, float size, float lifetime) {
        if (current != level || selected != mode) {
            clear();
            level = current;
            mode = selected;
        }
        if (count <= 0) {
            particles.clear();
            lastFrame = 0;
            return;
        }
        boolean comet = mode == Style4Mode.COMETS;
        long now = System.nanoTime();
        for (int i = particles.size() - 1; i >= 0; i--) {
            Drift particle = particles.get(i);
            if (particle.age(now) >= 1f || comet && particle.y < player.getY() + 5) {
                particles.remove(i);
            }
        }
        int cap = Math.min(MAX_COUNT, count);
        if (particles.size() > cap) {
            particles.subList(0, particles.size() - cap).clear();
        }
        if (particles.size() == cap) {
            return;
        }

        ThreadLocalRandom random = ThreadLocalRandom.current();
        double x = player.getX() + random.nextDouble(-radius, radius);
        double y = player.getY() + (comet ? random.nextDouble(8, 14) : random.nextDouble(0, 5));
        double z = player.getZ() + random.nextDouble(-radius, radius);
        probe.set(x, y, z);
        if (current.getChunkSource().hasChunk(SectionPos.blockToSectionCoord(probe.getX()),
            SectionPos.blockToSectionCoord(probe.getZ())) && current.getBlockState(probe).isAir()) {
            particles.add(new Drift(x, y, z, (float) (size * random.nextDouble(0.9, 1.1)), now, lifetime, comet, random));
        }
    }

    void render(WorldRender.Context context, Camera camera, int color, float configuredSize, float glowSize, float glowAlpha,
                float range, boolean limited) {
        if (particles.isEmpty() || mode == null) {
            lastFrame = 0;
            return;
        }
        long now = System.nanoTime();
        double dt = lastFrame == 0 ? 0 : Math.min((now - lastFrame) * 1e-9, 0.1);
        lastFrame = now;
        double damp = Math.pow(0.98, dt * 60.0);
        boolean comet = mode == Style4Mode.COMETS;
        double reachSquared = limited ? 400.0 : 2.0 * range * range + 400.0;
        Vec3 eye = context.camera();
        Matrix4f pose = context.pose().last().pose();
        camera.rotation().transform(right.set(1f, 0f, 0f));
        camera.rotation().transform(up.set(0f, 1f, 0f));
        RenderType type = HALO.glow();
        VertexConsumer glow = type == null ? null : context.buffers().getBuffer(type);
        for (int i = 0; i < particles.size(); i++) {
            Drift particle = particles.get(i);
            particle.step(dt, damp);
            float alpha = particle.alpha(now, comet);
            if (glow == null || alpha <= 0.01f || !particle.near(eye, reachSquared)) {
                continue;
            }
            float diameter = configuredSize * glowSize;
            if (comet) {
                if (glowAlpha > 0f) {
                    Trail trail = particle.trail;
                    for (int j = 1; j < TRAIL_POINTS; j++) {
                        int point = ((trail.next + j) % TRAIL_POINTS) * 3;
                        float tail = (float) j / (TRAIL_POINTS - 1);
                        quad(glow, pose, eye, trail.points[point], trail.points[point + 1], trail.points[point + 2],
                            diameter * (0.15f + 0.85f * tail), ColorCycles.fade(color, alpha * tail * glowAlpha));
                    }
                }
                quad(glow, pose, eye, particle.x, particle.y, particle.z, diameter, ColorCycles.fade(color, alpha));
            } else if (glowAlpha > 0f) {
                quad(glow, pose, eye, particle.x, particle.y, particle.z, diameter * particle.size,
                    ColorCycles.fade(color, alpha * glowAlpha));
            }
        }
        if (mode == Style4Mode.CUBES || mode == Style4Mode.TRIANGLES) {
            VertexConsumer lines = context.buffers().getBuffer(WorldPipelines.GLOW_LINES);
            for (int i = 0; i < particles.size(); i++) {
                Drift particle = particles.get(i);
                float alpha = particle.alpha(now, false);
                if (alpha <= 0.01f || !particle.near(eye, reachSquared)) {
                    continue;
                }
                // Turned in the world's axes, not the camera's: a shape locked to the camera looked the same from every
                // side, flat, as if painted (ADR-0497).
                model.set(pose).translate((float) (particle.x - eye.x), (float) (particle.y - eye.y), (float) (particle.z - eye.z))
                    .rotateXYZ(particle.rx, particle.ry, particle.rz).scale(particle.size);
                ParticleSystem.style4Wireframe(lines, model, mode == Style4Mode.CUBES, ColorCycles.fade(color, alpha));
            }
        }
    }

    private void quad(VertexConsumer out, Matrix4f pose, Vec3 eye, double worldX, double worldY, double worldZ,
                      float diameter, int color) {
        float x = (float) (worldX - eye.x);
        float y = (float) (worldY - eye.y);
        float z = (float) (worldZ - eye.z);
        float half = diameter * 0.5f;
        vertex(out, pose, x, y, z, -half, half, 0f, 1f, color);
        vertex(out, pose, x, y, z, half, half, 1f, 1f, color);
        vertex(out, pose, x, y, z, half, -half, 1f, 0f, color);
        vertex(out, pose, x, y, z, -half, -half, 0f, 0f, color);
    }

    private void vertex(VertexConsumer out, Matrix4f pose, float x, float y, float z, float u, float v,
                        float texU, float texV, int color) {
        out.addVertex(pose, x + right.x * u + up.x * v, y + right.y * u + up.y * v, z + right.z * u + up.z * v)
            .setUv(texU, texV).setColor(color);
    }

    static float opacity(float age, boolean comet) {
        if (age >= 1f) {
            return 0f;
        }
        float rampIn = comet ? 0.25f : 0.1f;
        float rampOut = comet ? 0.6f : 0.8f;
        return Math.min(1f, Math.min(age / rampIn, (1f - age) / (1f - rampOut)));
    }

    private static final class Drift {
        double x;
        double y;
        double z;
        double vx;
        double vy;
        double vz;
        float rx;
        float ry;
        float rz;
        double spinX;
        double spinY;
        double spinZ;
        final float size;
        final long born;
        final float lifetime;
        final Trail trail;

        Drift(double x, double y, double z, float size, long born, float lifetime, boolean comet, ThreadLocalRandom random) {
            this.x = x;
            this.y = y;
            this.z = z;
            this.size = size;
            this.born = born;
            this.lifetime = lifetime;
            double horizontal = comet ? 0.08 : 1.0;
            vx = random.nextDouble(-horizontal, horizontal);
            vz = random.nextDouble(-horizontal, horizontal);
            vy = comet ? random.nextDouble(-0.25, -0.15) : random.nextDouble(0, 2);
            if (comet) {
                trail = new Trail();
                double velocity = Math.sqrt(vx * vx + vy * vy + vz * vz);
                for (int i = TRAIL_POINTS - 1; i >= 0; i--) {
                    double distance = i * 0.15 / velocity;
                    trail.add(x - vx * distance, y - vy * distance, z - vz * distance);
                }
            } else {
                trail = null;
                spinX = random.nextDouble(-1, 1);
                spinY = random.nextDouble(-1, 1);
                spinZ = random.nextDouble(-1, 1);
            }
        }

        void step(double dt, double damp) {
            if (trail != null) {
                trail.sample(x, y, z, vx, vy, vz, dt);
                vy -= 0.4 * dt;
            } else {
                vx *= damp;
                vy *= damp;
                vz *= damp;
                spinX *= damp;
                spinY *= damp;
                spinZ *= damp;
                rx += (float) (spinX * dt);
                ry += (float) (spinY * dt);
                rz += (float) (spinZ * dt);
            }
            x += vx * dt;
            y += vy * dt;
            z += vz * dt;
        }

        float age(long now) {
            return (now - born) * 1e-6f / lifetime;
        }

        float alpha(long now, boolean comet) {
            return opacity(age(now), comet);
        }

        boolean near(Vec3 eye, double rangeSquared) {
            double dx = x - eye.x;
            double dy = y - eye.y;
            double dz = z - eye.z;
            return dx * dx + dy * dy + dz * dz <= rangeSquared;
        }
    }

    private static final class Trail {
        final double[] points = new double[TRAIL_POINTS * 3];
        int next;
        double elapsed;

        void add(double x, double y, double z) {
            int offset = next * 3;
            points[offset] = x;
            points[offset + 1] = y;
            points[offset + 2] = z;
            next = (next + 1) % TRAIL_POINTS;
        }

        void sample(double x, double y, double z, double vx, double vy, double vz, double dt) {
            elapsed += dt;
            while (elapsed >= TRAIL_INTERVAL) {
                elapsed -= TRAIL_INTERVAL;
                double offset = dt - elapsed;
                add(x + vx * offset, y + vy * offset, z + vz * offset);
            }
        }
    }
}
