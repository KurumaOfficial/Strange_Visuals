package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldTexture;
import java.awt.Color;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import java.util.random.RandomGenerator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3d;

/**
 * Style 2's FireFly: glowing motes drifting round the camera, each with two sparks circling
 * it and a fading trail, living 5.6-11.6 s and fading out over 0.42 s before coming back elsewhere.
 * They wander, are drawn towards a ring round a point ahead of the camera, are kept within a band of
 * height, and fade out when they stray too far. Turning the effect on or off eases over about 0.6 s.
 */
final class Style2Fireflies {

    /** The values the feature's settings give. */
    record Look(int count, float range, float size, float speed, float alpha, int trailLength, float trailLife,
                boolean rainbow, Style2ShaderTheme theme, int color) {
    }

    private static final WorldTexture TEXTURE = WorldTexture.classpath("/assets/kuruma/textures/style2_particles/firefly.png");
    private static final long FADE_OUT = 420L;

    /** Test seams (ADR-0133): the clocks, the randomness, the camera and the player's view, the texture. */
    interface View {
        /** Whether there is a player in a world. */
        boolean present();

        Vec3 cameraPosition();

        Vec3 lookAt(float partialTick);

        float cameraYaw();

        float cameraPitch();

        RenderType glow();
    }

    private static final View GAME = new View() {
        @Override
        public boolean present() {
            return Minecraft.getInstance().player != null && Minecraft.getInstance().level != null;
        }

        @Override
        public Vec3 cameraPosition() {
            return Minecraft.getInstance().gameRenderer.getMainCamera().position();
        }

        @Override
        public Vec3 lookAt(float partialTick) {
            return Minecraft.getInstance().player.getViewVector(partialTick);
        }

        @Override
        public float cameraYaw() {
            return Minecraft.getInstance().gameRenderer.getMainCamera().yRot();
        }

        @Override
        public float cameraPitch() {
            return Minecraft.getInstance().gameRenderer.getMainCamera().xRot();
        }

        @Override
        public RenderType glow() {
            return TEXTURE.glow();
        }
    };

    private final LongSupplier nanos;
    private final LongSupplier millis;
    private final Supplier<RandomGenerator> randomness;
    private final View game;
    private final List<Mote> motes = new ArrayList<>();
    private float toggle;
    private boolean on;
    private long lastToggle;

    Style2Fireflies() {
        this(System::nanoTime, System::currentTimeMillis, ThreadLocalRandom::current, GAME);
    }

    Style2Fireflies(LongSupplier nanos, LongSupplier millis, Supplier<RandomGenerator> randomness, View game) {
        this.nanos = nanos;
        this.millis = millis;
        this.randomness = randomness;
        this.game = game;
        lastToggle = nanos.getAsLong();
    }

    /** Starts easing in or out. */
    void switchTo(boolean on) {
        this.on = on;
        lastToggle = nanos.getAsLong();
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
        if (!game.present()) {
            motes.clear();
            return;
        }
        Vec3 center = game.cameraPosition();
        int target = on ? Math.max(0, look.count()) : 0;
        while (motes.size() < target) {
            motes.add(new Mote(center, look.range(), millis.getAsLong(), randomness));
        }
    }

    private float updateToggle() {
        long now = nanos.getAsLong();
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
        RenderType type = game.glow();
        if (!game.present() || motes.isEmpty() || fade <= 0.005f || type == null) {
            return;
        }

        long now = millis.getAsLong();
        Vec3 camera = context.camera();
        Vec3 direction = game.lookAt(context.partialTick());
        Vec3 focus = camera.add(direction.scale(Math.min(11.0, look.range() * 0.32)));
        for (Mote mote : motes) {
            mote.update(now, look.speed(), look.range(), focus, look.trailLength());
        }

        VertexConsumer buffer = context.buffers().getBuffer(type);
        for (Mote mote : motes) {
            draw(context.pose(), buffer, camera, mote, now, look);
        }
    }

    private void draw(PoseStack pose, VertexConsumer buffer, Vec3 camera, Mote mote, long now, Look look) {
        float life = mote.life(now);
        if (life <= 0f) {
            return;
        }

        float outerFade = life > 0.7f ? 1f - (life - 0.7f) / 0.3f : 1f;
        float visible = outerFade * easeInOutCubic(Math.clamp(toggle, 0f, 1f));
        float shimmer = 0.82f + 0.28f * (float) Math.sin(now * 0.0056 + mote.seed * 8.0);
        float size = look.size() * shimmer;
        int alpha = clamp((int) (look.alpha() * life * visible * visible));
        int tint = color(now, mote, look);
        float x = (float) (mote.position.x - camera.x);
        float y = (float) (mote.position.y - camera.y);
        float z = (float) (mote.position.z - camera.z);

        sprite(pose, buffer, game, x, y, z, size, tint, alpha, 0f);
        double orbitTime = now * 0.0028 + mote.seed * 10.0;
        float orbitRadius = 0.085f + (float) (Math.sin(now * 0.0017 + mote.seed * 12.0) * 0.02f);
        for (int i = 0; i < 2; i++) {
            double angle = orbitTime + i * Math.PI;
            float sparkX = x + (float) Math.cos(angle) * orbitRadius;
            float sparkZ = z + (float) Math.sin(angle) * orbitRadius;
            float sparkY = y + (float) Math.sin(angle * 1.5) * 0.032f;
            sprite(pose, buffer, game, sparkX, sparkY, sparkZ, size * 0.45f * visible, tint,
                clamp((int) (alpha * 0.58f)), (float) Math.toDegrees(angle));
        }
        trail(pose, buffer, game, camera, mote, tint, now, look);
    }

    private static void trail(PoseStack pose, VertexConsumer buffer, View view, Vec3 camera, Mote mote, int tint,
                              long now, Look look) {
        int points = mote.trail.size();
        int index = 0;
        float maxAge = Math.max(1f, look.trailLife());
        for (Point point : mote.trail) {
            float age = (now - point.time) / maxAge;
            float nearerEnd = points <= 1 ? 1f : index / (float) (points - 1);
            if (age < 1f) {
                float remaining = 1f - age;
                float shimmer = remaining * remaining * (0.35f + 0.65f * nearerEnd);
                float size = look.size() * (0.40f + nearerEnd * 0.56f);
                int opacity = clamp((int) (look.alpha() * (0.20f + 0.80f * shimmer)));
                sprite(pose, buffer, view, (float) (point.x - camera.x), (float) (point.y - camera.y),
                    (float) (point.z - camera.z), size, tint, opacity, 0f);
            }
            index++;
        }
        long cutoff = now - (long) maxAge;
        Point earliest = mote.trail.peekFirst();
        while (earliest != null && earliest.time < cutoff) {
            mote.trail.removeFirst();
            earliest = mote.trail.peekFirst();
        }
    }

    private static final int[] QUAD_ORDER = {0, 1, 3, 2};

    private static void sprite(PoseStack pose, VertexConsumer buffer, View view, float x, float y, float z, float size,
                               int tint, int alpha, float spin) {
        if (alpha <= 0 || size <= 0.001f) {
            return;
        }
        pose.pushPose();
        pose.translate(x, y, z);
        pose.mulPose(Axis.YP.rotationDegrees(-view.cameraYaw()));
        pose.mulPose(Axis.XP.rotationDegrees(view.cameraPitch()));
        if (spin != 0f) {
            pose.mulPose(Axis.ZP.rotationDegrees(spin));
        }
        pose.scale(size, size, 1f);

        Matrix4f matrix = pose.last().pose();
        int red = tint >>> 16 & 255;
        int green = tint >>> 8 & 255;
        int blue = tint & 255;
        for (int corner : QUAD_ORDER) {
            float u = corner & 1;
            float top = corner >>> 1;
            buffer.addVertex(matrix, u - 0.5f, top - 0.5f, 0f).setUv(u, 1f - top)
                .setColor(red, green, blue, alpha);
        }
        pose.popPose();
    }

    private static int color(long now, Mote mote, Look look) {
        if (look.theme() != null) {
            return look.theme().color(now, now * 0.0014 + mote.seed * 4.0 + mote.position.x * 0.34 + mote.position.y * 0.19 + mote.position.z * 0.21);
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
        final Vector3d position = new Vector3d();
        final Vector3d velocity = new Vector3d();
        final ArrayDeque<Point> trail = new ArrayDeque<>();
        final double seed;
        private final Supplier<RandomGenerator> randomness;
        private long born;
        private long duration;
        private long lastUpdate;
        private long lastMark;
        private boolean retiring;
        private long retiredAt;

        Mote(Vec3 center, float range, long now, Supplier<RandomGenerator> randomness) {
            this.randomness = randomness;
            seed = randomness.get().nextDouble(0.0, 1.0);
            place(center, range, now);
        }

        private void place(Vec3 focus, float range, long now) {
            RandomGenerator random = randomness.get();
            double heading = random.nextDouble(0.0, Math.PI * 2.0);
            double offset = random.nextDouble(1.5, Math.max(2.5, range));
            position.set(focus.x + Math.cos(heading) * offset, focus.y + random.nextDouble(-4.0, 6.5),
                focus.z + Math.sin(heading) * offset);
            velocity.set(random.nextDouble(-0.018, 0.018), random.nextDouble(-0.008, 0.012), random.nextDouble(-0.018, 0.018));
            born = now;
            duration = random.nextLong(5600L, 11600L);
            lastUpdate = now;
            lastMark = now;
            retiring = false;
            trail.clear();
            trail.addLast(new Point(position.x, position.y, position.z, now));
        }

        void update(long now, float speed, float range, Vec3 center, int trailLimit) {
            if (retiring) {
                velocity.mul(0.94);
                advance(speed);
                recordTrail(now, trailLimit, 26);
                if (now - retiredAt >= FADE_OUT) {
                    place(center, range, now);
                }
            } else {
                long elapsed = Math.max(1L, now - lastUpdate);
                lastUpdate = now;
                double dt = Math.min(0.07, elapsed / 1000.0) * speed;
                steer(center, range, now, dt);
                advance(dt * 60.0);
                stayAtHeight(center, range);
                if (outsideRange(center, range) || now - born > duration) {
                    retiring = true;
                    retiredAt = now;
                } else {
                    recordTrail(now, trailLimit, 20);
                }
            }
        }

        private void steer(Vec3 center, float range, long now, double dt) {
            double path = now * 0.0022 + seed * 12.3;
            velocity.add(Math.cos(path) * 0.0022 * dt, Math.sin(path * 0.8) * 0.0012 * dt,
                Math.sin(path * 1.2) * 0.0022 * dt);
            double heading = path * 0.42 + seed * 9.0;
            double radius = Math.max(4.0, range * 0.72);
            double x = center.x + Math.cos(heading) * radius;
            double y = center.y + Math.sin(path * 0.9 + seed * 2.0) * 3.4;
            double z = center.z + Math.sin(heading) * radius;
            velocity.add((x - position.x) * 0.00095 * dt, (y - position.y) * 0.00062 * dt,
                (z - position.z) * 0.00095 * dt);
            velocity.mul(0.985, 0.984, 0.985);
        }

        private void advance(double amount) {
            position.add(velocity.x * amount, velocity.y * amount, velocity.z * amount);
        }

        private void stayAtHeight(Vec3 center, float range) {
            double low = center.y - Math.max(4.0, range * 0.30);
            double high = center.y + Math.max(6.0, range * 0.45);
            if (position.y < low) {
                position.y = low;
                velocity.y = Math.abs(velocity.y) * 0.7;
            }
            if (position.y > high) {
                position.y = high;
                velocity.y = -Math.abs(velocity.y) * 0.7;
            }
        }

        private boolean outsideRange(Vec3 center, float range) {
            double dx = position.x - center.x;
            double dy = position.y - center.y;
            double dz = position.z - center.z;
            double limit = range + 8.0;
            return dx * dx + dy * dy + dz * dz > limit * limit;
        }

        private void recordTrail(long now, int limit, int interval) {
            if (now - lastMark >= interval) {
                lastMark = now;
                trail.addLast(new Point(position.x, position.y, position.z, now));
                int keep = Math.max(2, limit);
                while (trail.size() > keep) {
                    trail.removeFirst();
                }
            }
        }

        float life(long now) {
            if (retiring) {
                float remaining = 1f - Math.min(1f, (now - retiredAt) / (float) FADE_OUT);
                return remaining * remaining;
            }
            if (duration <= 0) {
                return 0f;
            }
            float age = Math.min(1f, Math.max(0L, now - born) / (float) duration);
            float entering = Math.min(1f, age / 0.18f);
            float leaving = Math.max(0f, 1f - age);
            return entering * leaving * leaving;
        }
    }
}
