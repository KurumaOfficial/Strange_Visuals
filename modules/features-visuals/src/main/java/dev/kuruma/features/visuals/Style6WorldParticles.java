package dev.kuruma.features.visuals;

import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.Settings;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/**
 * The sixth style's World Particles (ADR-0126): classic textured particles spawned round the player
 * a few times a second ({@link TexturedParticles}), optional rotating wireframes, and stars
 * ({@link SparkTrails}) - drifting
 * down from a disc 25 blocks across round the player, now and then a sparkling one, and trailing
 * flying projectiles. Either or both.
 */
final class Style6WorldParticles {

    enum Kind { CLASSIC, STARS }

    enum Source { WORLD, PROJECTILES }

    enum ClassicType {
        STAR(TexturedParticles.Texture.STAR, null), CIRCLE(TexturedParticles.Texture.CIRCLE, null),
        TWIRL(TexturedParticles.Texture.TWIRL, null), FLARE(TexturedParticles.Texture.FLARE, null),
        CUBE(null, ParticleWireframe.Shape.CUBE), DIAMOND(null, ParticleWireframe.Shape.DIAMOND),
        BAT(TexturedParticles.Texture.BAT, null), CANDY(TexturedParticles.Texture.CANDY, null),
        GHOST(TexturedParticles.Texture.GHOST, null), PUMPKIN(TexturedParticles.Texture.PUMPKIN, null),
        SPARKLE(TexturedParticles.Texture.SPARKLE, null), LENS_FLARE(TexturedParticles.Texture.LENS_FLARE, null);

        final TexturedParticles.Texture texture;
        final ParticleWireframe.Shape wireframe;

        ClassicType(TexturedParticles.Texture texture, ParticleWireframe.Shape wireframe) {
            this.texture = texture;
            this.wireframe = wireframe;
        }
    }

    /** The classic motions the reference offers here, in its order. */
    enum Physics {
        REALISTIC(TexturedParticles.Motion.REALISTIC), NO_COLLISION(TexturedParticles.Motion.NO_COLLISION),
        NONE(TexturedParticles.Motion.NONE), TURBULENCE(TexturedParticles.Motion.TURBULENCE);

        final TexturedParticles.Motion motion;

        Physics(TexturedParticles.Motion motion) {
            this.motion = motion;
        }
    }

    private final MultiSelectSetting<Kind> kinds;
    private final EnumSetting<ClassicType> type;
    private final FloatSetting spin;
    private final EnumSetting<Physics> physics;
    private final FloatSetting rate;
    private final FloatSetting count;
    private final FloatSetting radius;
    private final FloatSetting height;
    private final FloatSetting size;
    private final FloatSetting lifetime;
    private final FloatSetting gravity;
    private final BooleanSetting drift;
    private final FloatSetting driftSpeed;
    private final MultiSelectSetting<Source> sources;
    private final FloatSetting density;
    private final BooleanSetting clientColor;
    private final ColorSetting color;
    private final IntSupplier accent;
    private final TexturedParticles classic = new TexturedParticles();
    private final TexturedParticles.Spawn spawn = new TexturedParticles.Spawn();
    private final SparkTrails stars = new SparkTrails();
    private static final double PROJECTILE_RANGE_SQUARED = MarkRange.SQUARED;
    private static final double REBASE_DISTANCE_SQUARED = 128 * 128;

    private long lastSpawn;
    private ClientLevel level;
    private Vec3 starOrigin;

    Style6WorldParticles(Settings settings, BooleanSupplier active, IntSupplier accent) {
        this.accent = accent;
        Settings scope = settings.in(settings.when(active).group("style6"));
        kinds = scope.multiSelect("style6kinds", Kind.class, List.of(Kind.values()), List.of(Kind.CLASSIC, Kind.STARS));
        Settings classicScope = scope.when(() -> kinds.contains(Kind.CLASSIC));
        type = classicScope.enumValue("style6texture", ClassicType.class, ClassicType.CIRCLE);
        spin = classicScope.when(() -> type.value().wireframe != null)
            .steppedFloat("style6rotation", 1.0f, 0.0f, 3.0f, 0.1f);
        physics = classicScope.enumValue("style6physics", Physics.class, Physics.NONE);
        rate = classicScope.steppedFloat("style6rate", 5, 1, 10, 1);
        count = classicScope.steppedFloat("style6count", 5, 1, 15, 1);
        radius = classicScope.steppedFloat("style6radius", 30, 5, 50, 1);
        height = classicScope.steppedFloat("style6height", 10, 5, 30, 1);
        size = classicScope.steppedFloat("style6size", 0.25f, 0.1f, 1.0f, 0.05f);
        lifetime = classicScope.steppedFloat("style6lifetime", 100, 30, 300, 10);
        gravity = classicScope.steppedFloat("style6gravity", 0.02f, 0.0f, 0.1f, 0.01f);
        drift = classicScope.bool("style6drift", true);
        driftSpeed = classicScope.when(drift::get).steppedFloat("style6driftspeed", 0.05f, 0.0f, 0.2f, 0.01f);
        Settings starScope = scope.when(() -> kinds.contains(Kind.STARS));
        sources = starScope.multiSelect("style6sources", Source.class, List.of(Source.values()), List.of(Source.WORLD, Source.PROJECTILES));
        density = starScope.steppedFloat("style6density", 1.0f, 0.3f, 3.0f, 0.1f);
        clientColor = scope.bool("style6clientcolor", true);
        color = scope.when(() -> !clientColor.get()).color("style6color", 0xFFFFAACC);
    }

    private int colour() {
        int argb = clientColor.get() ? accent.getAsInt() : color.get();
        return argb >>> 24 == 0 ? argb | 0xFF000000 : argb;
    }

    /** How many of {@code base} the density makes. */
    private int scaled(int base, float multiplier) {
        return Math.max(0, Math.round(base * density.get() * multiplier));
    }

    void clear() {
        classic.clear();
        stars.clear();
        lastSpawn = 0;
        level = null;
        starOrigin = null;
    }

    /** A game tick: classic particles move; stars move and new ones are made. */
    void tick(Minecraft minecraft, float multiplier) {
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null) {
            clear();
            return;
        }
        if (level != minecraft.level) {
            clear();
            level = minecraft.level;
        }
        if (kinds.contains(Kind.CLASSIC)) {
            classic.tick(level, player);
        } else {
            classic.clear();
            lastSpawn = 0;
        }
        if (kinds.contains(Kind.STARS)) {
            if (starOrigin == null || starOrigin.distanceToSqr(player.position()) > REBASE_DISTANCE_SQUARED) {
                stars.clear();
                starOrigin = player.position();
            }
            makeStars(player, multiplier);
            stars.tick();
        } else {
            stars.clear();
        }
    }

    private void makeStars(LocalPlayer player, float multiplier) {
        float px = (float) (player.getX() - starOrigin.x);
        float py = (float) (player.getY() - starOrigin.y);
        float pz = (float) (player.getZ() - starOrigin.z);
        int argb = colour();
        int trail = scaled(4, multiplier);
        if (trail > 0 && sources.contains(Source.PROJECTILES) && stars.size() < SparkTrails.CAPACITY) {
            for (Entity entity : level.entitiesForRendering()) {
                if (entity instanceof Projectile projectile
                    && projectile.getDeltaMovement().lengthSqr() >= 1.0e-4
                    && projectile.distanceToSqr(player) <= PROJECTILE_RANGE_SQUARED
                    && !projectile.isInvisibleTo(player) && player.hasLineOfSight(projectile)) {
                    for (int i = 0; i < trail && stars.size() < SparkTrails.CAPACITY; i++) {
                        Vec3 at = projectile.getPosition((float) i / trail);
                        Vector3f position = new Vector3f((float) (at.x - starOrigin.x), (float) (at.y - starOrigin.y),
                            (float) (at.z - starOrigin.z));
                        stars.add(position, new Vector3f(SparkTrails.between(-0.06f, 0.06f), SparkTrails.between(-0.06f, 0.06f),
                            SparkTrails.between(-0.06f, 0.06f)), argb, SparkTrails.between(0.24f, 0.4f), false,
                            SparkTrails.between(50, 70), 0, 20);
                    }
                }
            }
        }
        if (!sources.contains(Source.WORLD)) {
            return;
        }
        for (int i = 0; i < scaled(8, multiplier); i++) {
            fall(px, py, pz, argb, 25.0f, 1.0f, -0.04f, 0.26f, false);
        }
        if (density.get() > 0.0f && SparkTrails.between(0.0f, 1.0f) < density.get() * multiplier / 7.0f) {
            fall(px, py, pz, argb, 20.0f, 4.0f, -0.24f, 0.36f, true);
        }
    }

    /**
     * A star at a random point of a disc of {@code reach} round the player, 0 to 20 blocks above
     * its feet; it circles the player's axis at a pace growing outward ({@code swirl} times 0.005
     * a tick per block of distance) and sinks by {@code sink} a tick.
     */
    private void fall(float px, float py, float pz, int argb, float reach, float swirl, float sink, float size, boolean sparkling) {
        float angle = SparkTrails.between(0.0f, 1.0f) * (float) Math.PI * 2.0f;
        float distance = (float) Math.sqrt(SparkTrails.between(0.0f, 1.0f)) * reach;
        float dx = (float) Math.cos(angle) * distance;
        float dz = (float) Math.sin(angle) * distance;
        float up = 10.0f + (SparkTrails.between(0.0f, 1.0f) - 0.5f) * 20.0f;
        float pace = 0.005f * swirl;
        Vector3f velocity = new Vector3f(-dz * pace, sink, dx * pace);
        stars.add(new Vector3f(px + dx, py + up, pz + dz), velocity, argb, size, sparkling);
    }

    /** A frame: classic particles are made at their rate; both kinds are drawn. */
    void render(WorldRender.Context context, Minecraft minecraft, float multiplier) {
        LocalPlayer player = minecraft.player;
        if (player != null && minecraft.level != null && kinds.contains(Kind.CLASSIC)) {
            long now = System.currentTimeMillis();
            if (now - lastSpawn >= 1000.0 / rate.get()) {
                spawnClassic(player, multiplier);
                lastSpawn = now;
            }
        }
        if (level != minecraft.level || level == null) {
            return;
        }
        if (kinds.contains(Kind.CLASSIC)) {
            classic.render(context, minecraft.gameRenderer.getMainCamera());
        }
        if (kinds.contains(Kind.STARS) && starOrigin != null) {
            stars.render(context, starOrigin);
        }
    }

    private void spawnClassic(LocalPlayer player, float multiplier) {
        Vec3 at = player.getPosition(1.0f);
        ThreadLocalRandom random = ThreadLocalRandom.current();
        int made = Math.max(0, Math.round(Math.round(count.get()) * multiplier));
        double reach = radius.get();
        ClassicType appearance = type.value();
        float scale = appearance.wireframe == null ? 1.0f : 0.8f;
        spawn.texture = appearance.texture;
        spawn.wireframe = appearance.wireframe;
        spawn.spin = spin.get();
        for (int i = 0; i < made; i++) {
            double dx = random.nextDouble(-reach, reach);
            double dz = random.nextDouble(-reach, reach);
            double dy = physics.value() == Physics.NONE ? random.nextDouble(0.0, height.get()) : height.get();
            double speed = driftSpeed.get();
            boolean moving = drift.get() && speed > 0.0;
            spawn.velocity(moving ? random.nextDouble(-speed, speed) : 0.0, 0.0, moving ? random.nextDouble(-speed, speed) : 0.0);
            spawn.at(at.x + dx, at.y + dy, at.z + dz);
            spawn.lifetime = Math.round(lifetime.get());
            spawn.size = (size.get() + (random.nextFloat() * 0.1f - 0.05f)) * scale;
            spawn.motion = physics.value().motion;
            spawn.gravity = gravity.get();
            spawn.scales(1.0f, 1.0f, 1.0f);
            spawn.color(colour());
            classic.spawn(spawn);
        }
    }
}
