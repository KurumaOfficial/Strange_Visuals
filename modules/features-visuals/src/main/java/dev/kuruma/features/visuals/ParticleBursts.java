package dev.kuruma.features.visuals;

import dev.kuruma.api.client.OverrideSlots.EffectLimits;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.Settings;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

/**
 * The sixth style's Particles (ADR-0100) inside HitParticles: a burst on every attack of another
 * living entity, and for 1.5 s after a totem pop a stream of two particles a frame from the one who
 * popped it, in the totem's yellow and green. Each condition can have its own texture, motion,
 * count, size, lifetime, spread and colour, or share the common ones; the scale curve is common.
 */
final class ParticleBursts {

    /** When particles come. */
    enum Condition { ATTACK, TOTEM }

    /** How long a totem pop keeps streaming, in milliseconds. */
    static final long TOTEM_MILLIS = 1500L;
    /** Speed of the totem stream's particles. */
    static final double TOTEM_SPEED = 0.4;
    /** The totem stream's two colours, picked at random per particle. */
    static final int TOTEM_YELLOW = 0xFFFFFF17;
    static final int TOTEM_GREEN = 0xFF04FF00;
    /** Reach of the attack burst's random direction box before it is scaled. */
    static final double ATTACK_BOX = 0.02;

    private final BooleanSupplier active;
    private final IntSupplier accent;
    private final MultiSelectSetting<Condition> conditions;
    private final BooleanSetting individual;
    private final Look common;
    private final Look attack;
    private final Look totem;
    private final FloatSetting scaleStart;
    private final FloatSetting scalePeak;
    private final FloatSetting scaleEnd;
    private final TexturedParticles particles = new TexturedParticles();
    private final TexturedParticles.Spawn spawn = new TexturedParticles.Spawn();
    private Entity popped;
    private long poppedAt;
    private double streamX;
    private double streamY;
    private double streamZ;
    private boolean streaming;

    /** One set of looks: the common one or a condition's own. */
    private static final class Look {
        final EnumSetting<TexturedParticles.Texture> texture;
        final EnumSetting<TexturedParticles.Motion> motion;
        final FloatSetting count;
        final FloatSetting size;
        final FloatSetting lifetime;
        final FloatSetting spread;
        final BooleanSetting clientColor;
        final ColorSetting color;
        final BooleanSetting gradient;
        final ColorSetting endColor;

        /**
         * @param burst whether the look also sets an attack burst: count, spread and colours. The
         *     totem stream reads only texture, motion, size and lifetime; the reference's totem
         *     count, spread and colour settings are never read there and are left out.
         */
        Look(Settings scope, String prefix, boolean burst) {
            texture = scope.enumValue(prefix + "texture", TexturedParticles.Texture.class, TexturedParticles.Texture.STAR);
            motion = scope.enumValue(prefix + "motion", TexturedParticles.Motion.class, TexturedParticles.Motion.REALISTIC);
            count = burst ? scope.steppedFloat(prefix + "count", 4, 1, 20, 1) : null;
            size = scope.steppedFloat(prefix + "size", 0.3f, 0.1f, 0.75f, 0.05f);
            lifetime = scope.steppedFloat(prefix + "lifetime", 20, 10, 50, 5);
            spread = burst ? scope.steppedFloat(prefix + "spread", 0.3f, 0.15f, 0.35f, 0.01f) : null;
            if (burst) {
                BooleanSetting client = scope.bool(prefix + "clientcolor", true);
                clientColor = client;
                color = scope.when(() -> !client.get()).color(prefix + "color", 0xFFFFFFFF);
                BooleanSetting blend = scope.bool(prefix + "gradient", false);
                gradient = blend;
                endColor = scope.when(blend::get).color(prefix + "endcolor", 0xFFFFFFFF);
            } else {
                clientColor = null;
                color = null;
                gradient = null;
                endColor = null;
            }
        }
    }

    ParticleBursts(Settings settings, BooleanSupplier active, IntSupplier accent) {
        this.active = active;
        this.accent = accent;
        GroupSetting group = settings.when(active).group("style6");
        Settings scope = settings.in(group);
        conditions = scope.multiSelect("style6conditions", Condition.class, List.of(Condition.values()), List.of(Condition.ATTACK));
        individual = scope.bool("style6individual", false);
        common = new Look(scope.when(() -> !individual.get()), "style6", true);
        scaleStart = scope.when(() -> !individual.get()).steppedFloat("style6scalestart", 1, 0, 2, 0.05f);
        scalePeak = scope.when(() -> !individual.get()).steppedFloat("style6scalepeak", 1, 0, 2, 0.05f);
        scaleEnd = scope.when(() -> !individual.get()).steppedFloat("style6scaleend", 1, 0, 2, 0.05f);
        attack = new Look(scope.when(() -> individual.get() && conditions.contains(Condition.ATTACK)), "style6attack", true);
        totem = new Look(scope.when(() -> individual.get() && conditions.contains(Condition.TOTEM)), "style6totem", false);
    }

    /** Particles in an attack burst for the "count" setting: three times its square. */
    static int burstCount(int count) {
        return count * 3 * count;
    }

    private Look attackLook() {
        return individual.get() ? attack : common;
    }

    private Look totemLook() {
        return individual.get() ? totem : common;
    }

    private int color(Look look) {
        int color = look.clientColor.get() ? accent.getAsInt() : look.color.get();
        return color >>> 24 == 0 ? color | 0xFF000000 : color;
    }

    void attacked(Entity target, Overrides overrides) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!active.getAsBoolean() || !conditions.contains(Condition.ATTACK) || target == minecraft.player
            || !(target instanceof LivingEntity living)) {
            return;
        }
        Look look = attackLook();
        int count = EffectLimits.of(overrides).particles(burstCount(Math.round(look.count.get())));
        int lifetime = Math.round(look.lifetime.get());
        float size = look.size.get();
        double spread = look.spread.get();
        int color = color(look);
        // The common gradient is the attack's when the conditions share their looks.
        boolean gradient = look.gradient.get();
        int end = gradient ? look.endColor.get() : color;
        end = end >>> 24 == 0 ? end | 0xFF000000 : end;
        double x = living.getX();
        double y = living.getY() + living.getEyeHeight(living.getPose()) * 0.5f;
        double z = living.getZ();
        ThreadLocalRandom random = ThreadLocalRandom.current();
        for (int i = 0; i < count; i++) {
            double vx = random.nextDouble(-ATTACK_BOX, ATTACK_BOX);
            double vy = random.nextDouble(0.0, ATTACK_BOX);
            double vz = random.nextDouble(-ATTACK_BOX, ATTACK_BOX);
            double length = Math.sqrt(vx * vx + vy * vy + vz * vz);
            if (length > 0.0) {
                double speed = random.nextDouble(0.005, spread) / length;
                vx *= speed;
                vy *= speed;
                vz *= speed;
            }
            prepare(look, random.nextInt(lifetime - 10, lifetime + 10), size - 0.05f + random.nextFloat() * 0.1f);
            spawn.at(x, y, z).velocity(vx, vy, vz);
            if (gradient) {
                spawn.colors(color, end);
            } else {
                spawn.color(color);
            }
            particles.spawn(spawn);
        }
    }

    void popped(Entity entity) {
        if (!active.getAsBoolean() || !conditions.contains(Condition.TOTEM) || entity == null) {
            return;
        }
        popped = entity;
        poppedAt = System.currentTimeMillis();
        streamX = entity.getX();
        streamY = entity.getY() + entity.getEyeHeight(entity.getPose());
        streamZ = entity.getZ();
        streaming = true;
    }

    private void prepare(Look look, int lifetime, float size) {
        spawn.lifetime = lifetime;
        spawn.size = size;
        spawn.texture = look.texture.value();
        spawn.motion = look.motion.value();
        spawn.gravity = TexturedParticles.GRAVITY;
        spawn.scales(scaleStart.get(), scalePeak.get(), scaleEnd.get());
    }

    void tick(Overrides overrides) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!active.getAsBoolean() || EffectLimits.of(overrides).particles(1) == 0) {
            clear();
            return;
        }
        particles.tick(minecraft.level, minecraft.player);
    }

    void render(WorldRender.Context context, Overrides overrides) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!active.getAsBoolean()) {
            return;
        }
        if (streaming && conditions.contains(Condition.TOTEM) && EffectLimits.of(overrides).particles(1) > 0) {
            stream();
        }
        particles.render(context, minecraft.gameRenderer.getMainCamera());
    }

    /** Two totem particles this frame from the one who popped, while the stream lasts. */
    private void stream() {
        if (System.currentTimeMillis() - poppedAt > TOTEM_MILLIS) {
            streaming = false;
            popped = null;
            return;
        }
        Entity entity = popped;
        if (entity != null && entity.isAlive()) {
            streamX = entity.getX();
            streamY = entity.getY() + entity.getBbHeight() / 2.0;
            streamZ = entity.getZ();
        }
        double x = streamX;
        double y = streamY;
        double z = streamZ;
        Look look = totemLook();
        ThreadLocalRandom random = ThreadLocalRandom.current();
        for (int i = 0; i < 2; i++) {
            double vx;
            double vy;
            double vz;
            do {
                vx = random.nextDouble(-1.0, 1.0);
                vy = random.nextDouble(0.1, 1.0);
                vz = random.nextDouble(-1.0, 1.0);
            } while (vx * vx + vy * vy + vz * vz > 1.0);
            double scale = TOTEM_SPEED / Math.sqrt(vx * vx + vy * vy + vz * vz);
            prepare(look, Math.round(look.lifetime.get()), look.size.get());
            spawn.at(x, y, z).velocity(vx * scale, vy * scale, vz * scale)
                .color(random.nextBoolean() ? TOTEM_YELLOW : TOTEM_GREEN);
            particles.spawn(spawn);
        }
    }

    void clear() {
        particles.clear();
        streaming = false;
        popped = null;
    }
}
