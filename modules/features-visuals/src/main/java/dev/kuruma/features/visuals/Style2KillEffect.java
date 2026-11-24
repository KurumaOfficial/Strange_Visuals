package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.Style2ShaderTheme;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.LongSupplier;
import net.minecraft.client.renderer.rendertype.RenderType;
import java.util.function.Supplier;
import java.util.random.RandomGenerator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/**
 * Style 2's Kill Effect: on a kill or a totem pop, a lightning bolt of lines, a burst of its
 * particles, a flash, a shockwave of rings, a burst of vanilla particles, or all of them together.
 *
 * <p>Bolt: 0.42 s, seven points rising 2.1-3.4 blocks with side branches, thicker by side lines.
 * Shockwave: 0.54 s, rings of lines spreading to the radius with an ease out and rising a little.
 * Particles: as {@link Style2Particles}, 1.2 s, in over 0.3 s, out after 0.85 s.
 */
final class Style2KillEffect {

    /** What plays. */
    enum Mode { NONE, LIGHTNING, PARTICLES, FLASH, SHOCKWAVE, VANILLA, COMBO }

    /** The bolt drawn from lines, or the game's own lightning. */
    enum Lightning { CUSTOM, VANILLA }

    /** The particles chosen, or the shader theme's. */
    enum ParticleStyle { CUSTOM, THEME }

    /** The game's particles for the vanilla burst. */
    enum VanillaParticle {
        TOTEM(ParticleTypes.TOTEM_OF_UNDYING), END_ROD(ParticleTypes.END_ROD), ELECTRIC_SPARK(ParticleTypes.ELECTRIC_SPARK),
        SOUL_FIRE(ParticleTypes.SOUL_FIRE_FLAME), GLOW(ParticleTypes.GLOW), DAMAGE_INDICATOR(ParticleTypes.DAMAGE_INDICATOR),
        CRIT(ParticleTypes.CRIT);

        final ParticleOptions particle;

        VanillaParticle(ParticleOptions particle) {
            this.particle = particle;
        }
    }

    /**
     * The values the feature's settings give; {@code theme} colours the effects when shader colours
     * are on, {@code selectedTheme} is the chosen theme whatever, for themed particles.
     */
    record Look(Lightning lightning, ParticleStyle particleStyle, Style2Particles.Type particleType, VanillaParticle vanilla,
                Style2ShaderTheme theme, Style2ShaderTheme selectedTheme, int color, int amount, float size, float boltWidth, float shockwaveRadius,
                float shockwaveWidth) {
    }

    private static final long PARTICLE_LIFE = 1200L;

    /** Test seams (ADR-0133): clocks, randomness, the game's lightning and particles, the particle system. */
    interface World {
        void thunder(Vec3 at);

        /** Whether the game's particles can be added now. */
        boolean particlesAvailable();

        void particle(ParticleOptions particle, double x, double y, double z, double vx, double vy, double vz);
    }

    interface ParticleSystem {
        void update(List<Style2Particles.Particle> particles, long fadeIn, long fadeOut, double seconds);

        void render(WorldRender.Context context, List<Style2Particles.Particle> particles);

        /** The glowing lines the bolts and shockwaves are drawn in. */
        default RenderType lines() {
            return WorldPipelines.GLOW_LINES;
        }
    }

    /** What is read of the entity that died. */
    record Victim(int id, Vec3 position, float height, double x, double y, double z) {
        static Victim of(Entity entity) {
            return new Victim(entity.getId(), entity.position(), entity.getBbHeight(), entity.getX(), entity.getY(), entity.getZ());
        }
    }

    private static final World GAME = new World() {
        @Override
        public void thunder(Vec3 at) {
            KillEffectFeature.thunder(at);
        }

        @Override
        public boolean particlesAvailable() {
            return Minecraft.getInstance().level != null;
        }

        @Override
        public void particle(ParticleOptions particle, double x, double y, double z, double vx, double vy, double vz) {
            ClientLevel level = Minecraft.getInstance().level;
            level.addParticle(particle, x, y, z, vx, vy, vz);
        }
    };

    private static final ParticleSystem PARTICLES = new ParticleSystem() {
        @Override
        public void update(List<Style2Particles.Particle> particles, long fadeIn, long fadeOut, double seconds) {
            Style2Particles.update(particles, fadeIn, fadeOut, seconds);
        }

        @Override
        public void render(WorldRender.Context context, List<Style2Particles.Particle> particles) {
            Style2Particles.render(context, particles);
        }
    };

    private final LongSupplier nanos;
    private final LongSupplier millis;
    private final Supplier<RandomGenerator> randomness;
    private final World world;
    private final ParticleSystem system;
    private final List<Style2Particles.Particle> particles = new ArrayList<>();
    private final List<Bolt> bolts = new ArrayList<>();
    private final List<Shockwave> shockwaves = new ArrayList<>();
    private long lastUpdate;

    Style2KillEffect() {
        this(System::nanoTime, System::currentTimeMillis, ThreadLocalRandom::current, GAME, PARTICLES);
    }

    Style2KillEffect(LongSupplier nanos, LongSupplier millis, Supplier<RandomGenerator> randomness, World world,
                     ParticleSystem system) {
        this.nanos = nanos;
        this.millis = millis;
        this.randomness = randomness;
        this.world = world;
        this.system = system;
        lastUpdate = nanos.getAsLong();
    }

    /** The particles now, for tests. */
    List<Style2Particles.Particle> particles() {
        return particles;
    }

    void clear() {
        particles.clear();
        bolts.clear();
        shockwaves.clear();
        lastUpdate = nanos.getAsLong();
    }

    void play(Mode mode, Entity entity, Look look) {
        if (entity == null || mode == Mode.NONE) {
            return;
        }
        play(mode, Victim.of(entity), look);
    }

    void play(Mode mode, Victim entity, Look look) {
        Vec3 at = entity.position().add(0.0, entity.height() * 0.45, 0.0);
        long now = millis.getAsLong();
        int color = base(look, entity, now * 0.0015, now);
        int accent = accent(look, entity, now * 0.0021 + 0.8, now);
        lastUpdate = nanos.getAsLong();
        switch (mode) {
            case LIGHTNING -> lightning(at, color, accent, look);
            case PARTICLES -> particles(at, particleType(look), color, 0.95, look);
            case FLASH -> {
                particles(at, highlight(look), accent, 1.18, look);
                vanilla(world, randomness, at, ParticleTypes.END_ROD, 0.07, 0.85f, look);
            }
            case SHOCKWAVE -> {
                shockwaves.add(new Shockwave(at, color, accent, now));
                particles(at, highlight(look), accent, 1.05, look);
            }
            case VANILLA -> vanilla(world, randomness, at, look.vanilla().particle, 0.08, 1.0f, look);
            case COMBO -> {
                lightning(at, color, accent, look);
                shockwaves.add(new Shockwave(at, color, accent, now));
                particles(at, particleType(look), color, 1.00, look);
                particles(at, highlight(look), accent, 1.24, look);
                vanilla(world, randomness, at, ParticleTypes.END_ROD, 0.10, 1.15f, look);
            }
            default -> {
            }
        }
    }

    private static int base(Look look, Victim entity, double phase, long now) {
        if (look.theme() != null) {
            return look.theme().color(now, phase + entity.id() * 0.37 + entity.x() * 0.09 + entity.z() * 0.13);
        }
        return look.color();
    }

    private static int accent(Look look, Victim entity, double phase, long now) {
        if (look.theme() != null) {
            return look.theme().color(now, phase + entity.id() * 0.21 + entity.x() * 0.07 + entity.y() * 0.17 + Math.PI * 0.5);
        }
        return mix(look.color(), 0xFFFFFFFF, 0.35f);
    }

    private static Style2Particles.Type particleType(Look look) {
        return look.particleStyle() == ParticleStyle.THEME ? Style2Particles.typeOf(look.selectedTheme()) : look.particleType();
    }

    private static Style2Particles.Type highlight(Look look) {
        return look.particleStyle() == ParticleStyle.THEME ? particleType(look) : Style2Particles.Type.BLOOM;
    }

    private void lightning(Vec3 at, int color, int accent, Look look) {
        if (look.lightning() == Lightning.VANILLA) {
            world.thunder(at);
            return;
        }
        bolts.add(new Bolt(at, color, accent, millis.getAsLong(), randomness.get()));
    }

    private void particles(Vec3 at, Style2Particles.Type type, int color, double speed, Look look) {
        RandomGenerator random = randomness.get();
        for (int i = 0; i < look.amount(); i++) {
            Vec3 velocity = new Vec3(random.nextDouble(-1.35, 1.35), random.nextDouble(0.2, 1.8), random.nextDouble(-1.35, 1.35));
            particles.add(new Style2Particles.Particle(type, at, velocity, color, look.size(), speed));
        }
    }

    private static void vanilla(World level, Supplier<RandomGenerator> randomness, Vec3 at, ParticleOptions particle, double speed,
                                float yBoost, Look look) {
        if (!level.particlesAvailable()) {
            return;
        }
        RandomGenerator random = randomness.get();
        for (int i = 0; i < look.amount(); i++) {
            double vx = random.nextDouble(-speed, speed);
            double vy = random.nextDouble(speed * 0.35, speed * yBoost);
            double vz = random.nextDouble(-speed, speed);
            level.particle(particle, at.x + random.nextDouble(-0.35, 0.35), at.y + random.nextDouble(-0.15, 0.55),
                at.z + random.nextDouble(-0.35, 0.35), vx, vy, vz);
        }
    }

    void tick() {
        long now = nanos.getAsLong();
        double seconds = (now - lastUpdate) / 1_000_000_000.0;
        lastUpdate = now;
        if (!particles.isEmpty()) {
            system.update(particles, 300, 850, seconds);
            long time = millis.getAsLong();
            particles.removeIf(particle -> particle.older(time, PARTICLE_LIFE));
        }
    }

    boolean isEmpty() {
        return particles.isEmpty() && bolts.isEmpty() && shockwaves.isEmpty();
    }

    void render(WorldRender.Context context, Look look) {
        system.render(context, particles);
        long now = millis.getAsLong();
        bolts.removeIf(bolt -> now - bolt.born >= Bolt.LIFE);
        shockwaves.removeIf(wave -> now - wave.born >= Shockwave.LIFE);
        if (bolts.isEmpty() && shockwaves.isEmpty()) {
            return;
        }
        VertexConsumer lines = context.buffers().getBuffer(system.lines());
        Matrix4f matrix = context.pose().last().pose();
        Vec3 camera = context.camera();
        for (Bolt bolt : bolts) {
            bolt.render(lines, matrix, camera, look, now);
        }
        for (Shockwave wave : shockwaves) {
            wave.render(lines, matrix, camera, look, now);
        }
    }

    private record Segment(Vec3 start, Vec3 end) {
    }

    private static final class Bolt {
        static final long LIFE = 420L;
        final List<Vec3> points = new ArrayList<>();
        final List<Segment> branches = new ArrayList<>();
        final int color;
        final int accent;
        final long born;

        Bolt(Vec3 origin, int color, int accent, long born, RandomGenerator random) {
            this.color = color;
            this.accent = accent;
            this.born = born;
            double height = random.nextDouble(2.1, 3.4);
            int count = 7;
            Vec3 current = origin;
            points.add(current);
            for (int i = 1; i < count; i++) {
                float progress = i / (float) (count - 1);
                current = origin.add(random.nextDouble(-0.35, 0.35), height * progress, random.nextDouble(-0.35, 0.35));
                points.add(current);
                if (i > 1 && i < count - 1) {
                    branches.add(new Segment(current, current.add(random.nextDouble(-0.35, 0.35), random.nextDouble(0.12, 0.45),
                        random.nextDouble(-0.35, 0.35))));
                }
            }
        }

        void render(VertexConsumer lines, Matrix4f matrix, Vec3 camera, Look look, long now) {
            float life = Mth.clamp(1.0f - (now - born) / (float) LIFE, 0.0f, 1.0f);
            int base = mix(color, accent, 0.24f);
            int alpha = (int) (220.0f * life);
            int rgba = withAlpha(base, alpha);
            float thickness = Math.max(1.0f, look.boltWidth());
            for (int i = 0; i < points.size() - 1; i++) {
                thick(lines, matrix, points.get(i).subtract(camera), points.get(i + 1).subtract(camera), rgba, thickness);
            }
            for (Segment branch : branches) {
                thick(lines, matrix, branch.start().subtract(camera), branch.end().subtract(camera),
                    withAlpha(mix(accent, base, 0.55f), alpha / 3), Math.max(1.0f, thickness * 0.75f));
            }
        }

        /** The reference widens a line by two fainter ones beside it, offset sideways. */
        private static void thick(VertexConsumer lines, Matrix4f matrix, Vec3 start, Vec3 end, int rgba, float thickness) {
            line(lines, matrix, start, end, rgba);
            if (thickness <= 1.05f) {
                return;
            }
            Vec3 direction = end.subtract(start);
            Vec3 offset = new Vec3(-direction.z, 0.0, direction.x);
            offset = offset.lengthSqr() < 1.0E-5 ? new Vec3(0.02, 0.0, 0.0) : offset.normalize().scale((thickness - 1.0f) * 0.015f);
            int side = withAlpha(rgba, Math.max(20, (rgba >>> 24) / 2));
            line(lines, matrix, start.add(offset), end.add(offset), side);
            line(lines, matrix, start.subtract(offset), end.subtract(offset), side);
        }
    }

    private static final class Shockwave {
        static final long LIFE = 540L;
        final Vec3 origin;
        final int color;
        final int accent;
        final long born;

        Shockwave(Vec3 origin, int color, int accent, long born) {
            this.origin = origin;
            this.color = color;
            this.accent = accent;
            this.born = born;
        }

        void render(VertexConsumer lines, Matrix4f matrix, Vec3 camera, Look look, long now) {
            float progress = Mth.clamp((now - born) / (float) LIFE, 0.0f, 1.0f);
            float inverted = 1.0f - progress;
            float radius = look.shockwaveRadius() * (1.0f - inverted * inverted * inverted);
            float width = Math.max(0.04f, look.shockwaveWidth() * (1.0f - progress * 0.45f));
            float alpha = 1.0f - progress;
            int segments = 56;
            int inner = withAlpha(color, (int) (110.0f * alpha));
            int outer = withAlpha(mix(color, accent, 0.36f), (int) (205.0f * alpha));
            int spoke = withAlpha(mix(color, accent, 0.18f), (int) (145.0f * alpha));
            for (int i = 0; i < segments; i++) {
                double angle0 = Math.PI * 2.0 * i / segments;
                double angle1 = Math.PI * 2.0 * (i + 1) / segments;
                Vec3 inner0 = sample(radius - width, angle0, progress, camera);
                Vec3 outer0 = sample(radius + width, angle0, progress, camera);
                Vec3 inner1 = sample(radius - width, angle1, progress, camera);
                Vec3 outer1 = sample(radius + width, angle1, progress, camera);
                line(lines, matrix, inner0, inner1, inner);
                line(lines, matrix, outer0, outer1, outer);
                if ((i & 5) == 0) {
                    line(lines, matrix, inner0, outer0, spoke);
                }
            }
        }

        private Vec3 sample(double radius, double angle, float progress, Vec3 camera) {
            double yOffset = Math.sin(angle * 4.0 + progress * 10.0) * 0.03 + progress * 0.18;
            return new Vec3(origin.x + Math.cos(angle) * Math.max(0.05, radius) - camera.x, origin.y + yOffset - camera.y,
                origin.z + Math.sin(angle) * Math.max(0.05, radius) - camera.z);
        }
    }

    private static void line(VertexConsumer lines, Matrix4f matrix, Vec3 start, Vec3 end, int color) {
        int r = color >> 16 & 0xFF;
        int g = color >> 8 & 0xFF;
        int b = color & 0xFF;
        int a = color >>> 24;
        lines.addVertex(matrix, (float) start.x, (float) start.y, (float) start.z).setColor(r, g, b, a);
        lines.addVertex(matrix, (float) end.x, (float) end.y, (float) end.z).setColor(r, g, b, a);
    }

    private static int withAlpha(int color, int alpha) {
        return Math.max(0, Math.min(255, alpha)) << 24 | color & 0xFFFFFF;
    }

    /** The reference's mix: channels truncated, alpha full. */
    private static int mix(int a, int b, float amount) {
        amount = Math.max(0.0f, Math.min(1.0f, amount));
        int r = (int) ((a >> 16 & 0xFF) + ((b >> 16 & 0xFF) - (a >> 16 & 0xFF)) * amount);
        int g = (int) ((a >> 8 & 0xFF) + ((b >> 8 & 0xFF) - (a >> 8 & 0xFF)) * amount);
        int bl = (int) ((a & 0xFF) + ((b & 0xFF) - (a & 0xFF)) * amount);
        return 0xFF000000 | r << 16 | g << 8 | bl;
    }
}
