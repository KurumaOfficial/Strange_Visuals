package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.render.WorldPipelines;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/** Depth-tested lightning, wave and spark visuals for the shared kill event. */
final class Style6DeathVisuals {
    enum Mode {
        LIGHTNING, SHOCKWAVE, SPIRIT,
        /** The effects that stand a copy of the dead model in the world ({@link KillFormEffect}). */
        BURN, FREEZE, SINGULARITY,
        /** The scenes with their own models, ground and time of day ({@link KillSceneEffect}). */
        PRISON, SHAHED;

        /** Whether this mode is one of the model-copy effects. */
        boolean form() {
            return this == BURN || this == FREEZE || this == SINGULARITY;
        }

        /** Whether this mode is one of the scenes. */
        boolean scene() {
            return this == PRISON || this == SHAHED;
        }
    }

    /** How the star volley is drawn: crosses of lines, or particles of one of the pictures. */
    enum VolleyLook {
        LINES(null), STAR(TexturedParticles.Texture.STAR), FLARE(TexturedParticles.Texture.FLARE),
        SPARKLE(TexturedParticles.Texture.SPARKLE), LENS_FLARE(TexturedParticles.Texture.LENS_FLARE);

        final TexturedParticles.Texture texture;

        VolleyLook(TexturedParticles.Texture texture) {
            this.texture = texture;
        }
    }

    static final int VOLLEY_SIZE = 24;
    /** The picture of a volley spark is this big, in blocks. */
    static final float PICTURE_SIZE = 0.35f;
    /** A picture spark's speed against a line spark's reach: with the drag of the particles it ends as far. */
    static final double PICTURE_SPEED = 0.34;
    static final int LIMIT = 5;
    static final float STRIKE_SECONDS = 1.5f;
    private static final int BOLT_SEGMENTS = 18;
    private static final int WAVE_SEGMENTS = 48;

    private final Strike[] strikes = new Strike[LIMIT];
    private final Spark[] sparks = new Spark[LIMIT * VOLLEY_SIZE];
    private final GlowMesh mesh = new GlowMesh(0, 0, LIMIT * (BOLT_SEGMENTS * 3 + WAVE_SEGMENTS * 2));
    private final Vector3f a = new Vector3f();
    private final Vector3f b = new Vector3f();
    private final Vector3f c = new Vector3f();
    private final Vector3f d = new Vector3f();
    private final BlockPos.MutableBlockPos block = new BlockPos.MutableBlockPos();
    private final EffectSounds sounds;
    private final TexturedParticles pictures = new TexturedParticles();
    private final TexturedParticles.Spawn picture = new TexturedParticles.Spawn();
    private ClientLevel level;
    private int nextStrike;
    private int nextSpark;

    Style6DeathVisuals(EffectSounds sounds) {
        this.sounds = sounds;
    }

    void start(ClientLevel current, LivingEntity target, Mode mode, int sparkCount, int sparkColor) {
        start(current, target, mode, sparkCount, sparkColor, VolleyLook.LINES);
    }

    void start(ClientLevel current, LivingEntity target, Mode mode, int sparkCount, int sparkColor, VolleyLook look) {
        if (current == null) {
            return;
        }
        if (current != level) {
            clear();
            level = current;
        }
        Vec3 position = target.position();
        long now = System.nanoTime();
        ThreadLocalRandom random = ThreadLocalRandom.current();
        Vec3 sparkCenter = sparkCount > 0 ? position.add(0.0, target.getBbHeight() * 0.5, 0.0) : position;
        for (int i = 0; i < sparkCount; i++) {
            float lifetime = random.nextFloat(2.5f, 3.5f);
            float dx = random.nextFloat(-0.18f, 0.18f);
            float dy = random.nextFloat(0.0f, 0.22f);
            float dz = random.nextFloat(-0.18f, 0.18f);
            if (look.texture != null) {
                picture.at(sparkCenter.x, sparkCenter.y, sparkCenter.z)
                    .velocity(dx * PICTURE_SPEED, dy * PICTURE_SPEED, dz * PICTURE_SPEED).color(sparkColor);
                picture.texture = look.texture;
                picture.size = PICTURE_SIZE;
                picture.lifetime = Math.round(lifetime * 20.0f);
                picture.gravity = 0.0;
                picture.motion = TexturedParticles.Motion.NO_COLLISION;
                pictures.spawn(picture);
                continue;
            }
            sparks[nextSpark] = new Spark(sparkCenter, now, lifetime, dx, dy, dz, sparkColor, random.nextBoolean());
            nextSpark = (nextSpark + 1) % sparks.length;
        }
        if (mode == Mode.SPIRIT || mode.form() || mode.scene()) {
            return;
        }
        double ground = ground(current, position);
        strikes[nextStrike] = new Strike(mode, position.x, ground, position.z, target.getBbHeight() + 28.0f,
            random.nextInt(), now);
        nextStrike = (nextStrike + 1) % strikes.length;
        if (mode == Mode.LIGHTNING) {
            sounds.play(current, position.x, ground, position.z, SoundEvents.LIGHTNING_BOLT_THUNDER,
                SoundSource.WEATHER, 3.0f, 1.2f);
        } else {
            sounds.play(current, position.x, ground, position.z, SoundEvents.GENERIC_EXPLODE.value(),
                SoundSource.MASTER, 3.0f, 1.5f);
        }
    }

    private double ground(ClientLevel current, Vec3 position) {
        int x = (int) Math.floor(position.x);
        int y = (int) Math.floor(position.y);
        int z = (int) Math.floor(position.z);
        for (int down = 0; down <= 4; down++) {
            block.set(x, y - down, z);
            if (!current.getBlockState(block).isAir()) {
                return block.getY() + 1.0;
            }
        }
        return position.y;
    }

    void tick(ClientLevel current) {
        if (level == null) {
            return;
        }
        if (level != current) {
            clear();
            return;
        }
        pictures.tick(current, net.minecraft.client.Minecraft.getInstance().player);
        long now = System.nanoTime();
        boolean stillActive = false;
        for (int i = 0; i < strikes.length; i++) {
            if (strikes[i] != null && elapsed(now, strikes[i].start) >= STRIKE_SECONDS) {
                strikes[i] = null;
            }
            stillActive |= strikes[i] != null;
        }
        for (int i = 0; i < sparks.length; i++) {
            if (sparks[i] != null && elapsed(now, sparks[i].start) >= sparks[i].lifetime) {
                sparks[i] = null;
            }
            stillActive |= sparks[i] != null;
        }
        stillActive |= !pictures.isEmpty();
        if (!stillActive) {
            level = null;
        }
    }

    void clear() {
        pictures.clear();
        Arrays.fill(strikes, null);
        Arrays.fill(sparks, null);
        level = null;
        nextStrike = 0;
        nextSpark = 0;
        mesh.clear();
    }

    void render(WorldRender.Context context, ClientLevel current, int color) {
        if (level == null || level != current) {
            return;
        }
        long now = System.nanoTime();
        Vec3 eye = context.camera();
        for (Strike strike : strikes) {
            if (strike == null) {
                continue;
            }
            float progress = elapsed(now, strike.start) / STRIKE_SECONDS;
            float opacity = strikeOpacity(progress) * ((color >>> 24) / 255.0f);
            if (opacity <= 0) {
                continue;
            }
            float x = (float) (strike.x - eye.x);
            float y = (float) (strike.y - eye.y);
            float z = (float) (strike.z - eye.z);
            if (strike.mode == Mode.LIGHTNING) {
                bolt(strike, x, y, z, color, opacity);
                ring(x, y + 0.05f, z, 0.32f + 1.68f * progress, 0.35f, color, opacity * 0.75f);
            } else {
                float radius = waveRadius(progress);
                ring(x, y + 0.05f, z, radius, 0.42f, color, opacity);
                ring(x, y + 0.06f, z, Math.max(0.05f, radius - 0.38f), 0.18f, color, opacity * 0.48f);
            }
        }
        if (!mesh.isEmpty()) {
            mesh.draw(context);
        }
        drawSparks(context, eye, now);
        pictures.render(context, net.minecraft.client.Minecraft.getInstance().gameRenderer.getMainCamera());
    }

    static float strikeOpacity(float progress) {
        float remain = Math.clamp(1.0f - progress, 0.0f, 1.0f);
        return remain * remain;
    }

    static float waveRadius(float progress) {
        float remain = Math.clamp(1.0f - progress, 0.0f, 1.0f);
        return 0.16f + 4.84f * (1.0f - remain * remain);
    }

    private static float elapsed(long now, long start) {
        return Math.max(0f, (now - start) / 1_000_000_000.0f);
    }

    private void bolt(Strike strike, float x, float y, float z, int color, float alpha) {
        // The bolt's plane faces the camera horizontally. Its fixed seed keeps the branches stable as it fades.
        float length = (float) Math.hypot(x, z);
        float sideX = length > 0.01f ? -z / length : 1.0f;
        float sideZ = length > 0.01f ? x / length : 0.0f;
        float previous = 0.0f;
        int haze = GlowMesh.argb(color, alpha * 0.6f);
        int core = GlowMesh.argb(GlowMesh.lift(color, 0.78f), alpha);
        for (int i = 1; i <= BOLT_SEGMENTS; i++) {
            float step = i / (float) BOLT_SEGMENTS;
            float offset = (GlowMesh.noise(strike.seed + i) - 0.5f) * Math.min(step * 3.0f, 1.42f);
            float from = y + strike.height * (i - 1) / BOLT_SEGMENTS;
            float to = y + strike.height * step;
            column(x, z, sideX, sideZ, from, to, previous, offset, -0.13f, 0.0f, 0, haze);
            column(x, z, sideX, sideZ, from, to, previous, offset, 0.0f, 0.13f, haze, 0);
            column(x, z, sideX, sideZ, from, to, previous, offset, -0.025f, 0.025f, core, core);
            previous = offset;
        }
    }

    private void column(float x, float z, float sideX, float sideZ, float from, float to, float start,
                        float end, float left, float right, int leftColor, int rightColor) {
        a.set(x + (start + left) * sideX, from, z + (start + left) * sideZ);
        b.set(x + (start + right) * sideX, from, z + (start + right) * sideZ);
        c.set(x + (end + right) * sideX, to, z + (end + right) * sideZ);
        d.set(x + (end + left) * sideX, to, z + (end + left) * sideZ);
        mesh.glow(leftColor, rightColor, rightColor, leftColor, a, b, c, d);
    }

    private void ring(float x, float y, float z, float radius, float width, int color, float alpha) {
        float inner = Math.max(0, radius - width);
        int bright = GlowMesh.argb(color, alpha);
        float x0 = 1.0f;
        float z0 = 0.0f;
        for (int i = 1; i <= WAVE_SEGMENTS; i++) {
            double angle = i * (Math.TAU / WAVE_SEGMENTS);
            float x1 = (float) Math.cos(angle);
            float z1 = (float) Math.sin(angle);
            a.set(x + x0 * inner, y, z + z0 * inner);
            b.set(x + x1 * inner, y, z + z1 * inner);
            c.set(x + x1 * radius, y, z + z1 * radius);
            d.set(x + x0 * radius, y, z + z0 * radius);
            mesh.glowBand(0, bright, a, b, c, d);
            x0 = x1;
            z0 = z1;
        }
    }

    private void drawSparks(WorldRender.Context context, Vec3 eye, long now) {
        VertexConsumer lines = null;
        var pose = context.pose().last();
        for (Spark spark : sparks) {
            if (spark == null) {
                continue;
            }
            float age = elapsed(now, spark.start);
            float fade = sparkOpacity(age, spark.lifetime);
            if (fade <= 0.0f) {
                continue;
            }
            if (lines == null) {
                lines = context.buffers().getBuffer(WorldPipelines.TRANSLUCENT_WIDE_LINES);
            }
            int color = GlowMesh.argb(spark.color, fade * ((spark.color >>> 24) / 255.0f));
            double x = spark.center.x - eye.x;
            double y = spark.center.y - eye.y;
            double z = spark.center.z - eye.z;
            float travel = sparkTravel(age);
            double headX = x + spark.dx * travel;
            double headY = y + spark.dy * travel;
            double headZ = z + spark.dz * travel;
            if (spark.longTail) {
                float tail = sparkTravel(Math.max(0.0f, age - 0.2f));
                WorldDraw.line(lines, pose, x + spark.dx * tail, y + spark.dy * tail, z + spark.dz * tail,
                    headX, headY, headZ, WorldDraw.fade(color, 0.65f), 1.5f);
            }
            WorldDraw.line(lines, pose, headX, headY - 0.035, headZ, headX, headY + 0.035, headZ, color, 1.5f);
            WorldDraw.line(lines, pose, headX - 0.034, headY, headZ - 0.034, headX + 0.034, headY,
                headZ + 0.034, color, 1.5f);
        }
    }

    static float sparkOpacity(float age, float lifetime) {
        return Math.clamp(Math.min(age / 0.3f, (lifetime - age)), 0.0f, 1.0f);
    }

    private static float sparkTravel(float age) {
        return 12.0f * (1.0f - (float) Math.exp(-1.5f * age));
    }

    private record Strike(Mode mode, double x, double y, double z, float height, int seed, long start) {
    }

    private record Spark(Vec3 center, long start, float lifetime, float dx, float dy, float dz, int color, boolean longTail) {
    }
}
