package dev.kuruma.features.client.hitparticles;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;
import dev.kuruma.features.client.particles.ParticleColorAnimation;
import dev.kuruma.features.client.particles.ParticleColorCount;
import dev.kuruma.features.client.particles.ParticleMode;
import dev.kuruma.features.client.particles.ParticlePhysics;
import dev.kuruma.features.client.particles.SyncCustomColorMode;

import java.util.List;

/**
 * Typed settings owned by the HitParticles feature.
 *
 * <p>Mirrors Soup's {@code HitParticles} module: Sync color, Stars/Hearts/Bloom, Fly physics,
 * scale 3, hit-location spawn, two particles per tick for one tick, 2 s lifetime and speed 2.
 * Soup keeps integer ranges for amount, spawn frequency, lifetime and speed.</p>
 */
final class HitParticlesSettings {
    private final Setting<SyncCustomColorMode> colorMode;
    private final Setting<ParticleColorCount> colorCount;
    private final Setting<MultiColor> colors;
    private final Setting<ParticleColorAnimation> colorAnimation;
    private final Setting<MultiSelect<ParticleMode>> mode;
    private final Setting<MultiSelect<ParticlePhysics>> physics;
    private final Setting<Float> scale;
    private final Setting<Integer> healColor;
    private final Setting<Integer> damageColor;
    private final Setting<Float> linkDistance;
    private final Setting<HitSpawnLocation> spawnLocation;
    private final Setting<Boolean> showSelf;
    private final Setting<Boolean> onlyCrits;
    private final Setting<Integer> amount;
    private final Setting<Integer> spawnFrequency;
    private final Setting<Integer> lifeTime;
    private final Setting<Integer> speed;
    private final List<Setting<?>> all;

    HitParticlesSettings() {
        this.colorMode = Settings.enumValue(
            "colormode",
            SyncCustomColorMode.class,
            SyncCustomColorMode.SYNC
        );
        this.colorCount = Settings.enumValue(
            "colorcount",
            ParticleColorCount.class,
            ParticleColorCount.SOLO
        ).visibleWhen(() -> colorMode.value() == SyncCustomColorMode.CUSTOM);
        this.colors = Settings.multiColor(
            "gradientcolors",
            0xFFE91E63,
            0xFF3574F0,
            0xFF9B59B6,
            0xFFF9C12B
        ).visibleWhen(() -> colorMode.value() == SyncCustomColorMode.CUSTOM);
        this.colorAnimation = Settings.enumValue(
            "coloranimation",
            ParticleColorAnimation.class,
            ParticleColorAnimation.WAVE
        ).visibleWhen(() -> colorMode.value() == SyncCustomColorMode.CUSTOM);
        this.mode = Settings.multiSelect(
            "mode",
            ParticleMode.class,
            List.of(ParticleMode.values()),
            List.of(ParticleMode.STARS, ParticleMode.HEARTS, ParticleMode.BLOOM)
        );
        this.physics = Settings.multiSelect(
            "physics",
            ParticlePhysics.class,
            List.of(ParticlePhysics.FALL, ParticlePhysics.FLY),
            List.of(ParticlePhysics.FLY)
        );
        this.scale = Settings.floating("scale", 3.0f, 1.0f, 10.0f);
        // Soup only shows these under its Text mode, but Text is absent from the mode list.
        this.healColor = Settings.color("healcolor", 0xFF2FD940)
            .visibleWhen(() -> false);
        this.damageColor = Settings.color("damagecolor", 0xFFF12733)
            .visibleWhen(() -> false);
        this.linkDistance = Settings.floating("linkdistance", 3.0f, 1.0f, 10.0f)
            .visibleWhen(() -> mode.value().contains(ParticleMode.NETWORK));
        this.spawnLocation = Settings.enumValue(
            "spawnloc",
            HitSpawnLocation.class,
            HitSpawnLocation.HIT_LOC
        );
        this.showSelf = Settings.bool("showself", true);
        this.onlyCrits = Settings.bool("onlycrits", false);
        this.amount = Settings.integer("amount", 2, 1, 5);
        this.spawnFrequency = Settings.integer("spawnfrequency", 1, 1, 10);
        this.lifeTime = Settings.integer("lifetime", 2, 1, 15);
        this.speed = Settings.integer("speed", 2, 1, 20);
        this.all = List.of(
            colorMode,
            colorCount,
            colors,
            colorAnimation,
            mode,
            physics,
            scale,
            healColor,
            damageColor,
            linkDistance,
            spawnLocation,
            showSelf,
            onlyCrits,
            amount,
            spawnFrequency,
            lifeTime,
            speed
        );
    }

    List<Setting<?>> all() {
        return all;
    }

    SyncCustomColorMode colorMode() {
        return colorMode.value();
    }

    ParticleColorCount colorCount() {
        return colorCount.value();
    }

    MultiColor colors() {
        return colors.value();
    }

    ParticleColorAnimation colorAnimation() {
        return colorAnimation.value();
    }

    MultiSelect<ParticleMode> mode() {
        return mode.value();
    }

    MultiSelect<ParticlePhysics> physics() {
        return physics.value();
    }

    float scale() {
        return scale.value();
    }

    int healColor() {
        return healColor.value();
    }

    int damageColor() {
        return damageColor.value();
    }

    float linkDistance() {
        return linkDistance.value();
    }

    HitSpawnLocation spawnLocation() {
        return spawnLocation.value();
    }

    boolean showSelf() {
        return showSelf.value();
    }

    boolean onlyCrits() {
        return onlyCrits.value();
    }

    int amount() {
        return amount.value();
    }

    int spawnFrequency() {
        return spawnFrequency.value();
    }

    int lifeTime() {
        return lifeTime.value();
    }

    int speed() {
        return speed.value();
    }
}
