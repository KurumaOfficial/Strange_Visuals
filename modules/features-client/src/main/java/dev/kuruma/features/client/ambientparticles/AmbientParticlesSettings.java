package dev.kuruma.features.client.ambientparticles;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;
import dev.kuruma.features.client.particles.ParticleColorAnimation;
import dev.kuruma.features.client.particles.ParticleColorCount;
import dev.kuruma.features.client.particles.ParticlePhysics;
import dev.kuruma.features.client.particles.SyncCustomColorMode;

import java.util.List;

/**
 * Typed settings owned by the AmbientParticles feature.
 *
 * <p>Mirrors Soup's {@code AmbientParticles} module: Sync color, Stars mode, Fly physics,
 * 100 regular particles at scale 2.5, 30 fireflies at scale 1 with a 20-tick trail, 50 geometric
 * particles at scale 2, a five-block link distance with five links per particle, a 25-block spawn
 * radius and a four-block spawn height.</p>
 */
final class AmbientParticlesSettings {
    private final Setting<SyncCustomColorMode> colorMode;
    private final Setting<ParticleColorCount> colorCount;
    private final Setting<MultiColor> colors;
    private final Setting<ParticleColorAnimation> colorAnimation;
    private final Setting<MultiSelect<AmbientParticleMode>> mode;
    private final Setting<MultiSelect<ParticlePhysics>> physics;
    private final Setting<Integer> regularCount;
    private final Setting<Float> regularScale;
    private final Setting<Integer> fireflyCount;
    private final Setting<Float> fireflyScale;
    private final Setting<Integer> fireflyTrailLength;
    private final Setting<Integer> geometricsCount;
    private final Setting<Float> geometricsScale;
    private final Setting<Integer> linkDistance;
    private final Setting<Integer> maxLinks;
    private final Setting<Integer> spawnRadius;
    private final Setting<Integer> spawnHeight;
    private final List<Setting<?>> all;

    AmbientParticlesSettings() {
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
            AmbientParticleMode.class,
            List.of(AmbientParticleMode.values()),
            List.of(AmbientParticleMode.STARS)
        );
        this.physics = Settings.multiSelect(
            "physics",
            ParticlePhysics.class,
            List.of(ParticlePhysics.FALL, ParticlePhysics.FLY, ParticlePhysics.EMERGE),
            List.of(ParticlePhysics.FLY)
        );
        this.regularCount = Settings.integer("regularcount", 100, 20, 500)
            .visibleWhen(this::hasRegularMode);
        this.regularScale = Settings.floating("regularscale", 2.5f, 0.1f, 15.0f)
            .visibleWhen(this::hasRegularMode);
        this.fireflyCount = Settings.integer("fireflycount", 30, 10, 100)
            .visibleWhen(this::hasFirefly);
        this.fireflyScale = Settings.floating("fireflyscale", 1.0f, 0.3f, 3.0f)
            .visibleWhen(this::hasFirefly);
        this.fireflyTrailLength = Settings.integer("firefly.traillength", 20, 5, 60)
            .visibleWhen(this::hasFirefly);
        this.geometricsCount = Settings.integer("geometricscount", 50, 10, 200)
            .visibleWhen(this::hasGeometric);
        this.geometricsScale = Settings.floating("geometricsscale", 2.0f, 0.5f, 15.0f)
            .visibleWhen(this::hasGeometric);
        this.linkDistance = Settings.integer("linkdistance", 5, 2, 8)
            .visibleWhen(this::hasNetwork);
        this.maxLinks = Settings.integer("maxlinks", 5, 1, 10)
            .visibleWhen(this::hasNetwork);
        this.spawnRadius = Settings.integer("spawnradius", 25, 10, 40);
        this.spawnHeight = Settings.integer("spawnheight", 4, 2, 20);
        this.all = List.of(
            colorMode,
            colorCount,
            colors,
            colorAnimation,
            mode,
            physics,
            regularCount,
            regularScale,
            fireflyCount,
            fireflyScale,
            fireflyTrailLength,
            geometricsCount,
            geometricsScale,
            linkDistance,
            maxLinks,
            spawnRadius,
            spawnHeight
        );
    }

    private boolean hasRegularMode() {
        return mode.value()
            .selected()
            .stream()
            .anyMatch(candidate -> candidate.standard() && !candidate.geometric());
    }

    private boolean hasFirefly() {
        return mode.value().selected().contains(AmbientParticleMode.FIREFLY);
    }

    private boolean hasGeometric() {
        return mode.value()
            .selected()
            .stream()
            .anyMatch(AmbientParticleMode::geometric);
    }

    private boolean hasNetwork() {
        return mode.value().selected().contains(AmbientParticleMode.NETWORK);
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

    MultiSelect<AmbientParticleMode> mode() {
        return mode.value();
    }

    MultiSelect<ParticlePhysics> physics() {
        return physics.value();
    }

    int regularCount() {
        return regularCount.value();
    }

    float regularScale() {
        return regularScale.value();
    }

    int fireflyCount() {
        return fireflyCount.value();
    }

    float fireflyScale() {
        return fireflyScale.value();
    }

    int fireflyTrailLength() {
        return fireflyTrailLength.value();
    }

    int geometricsCount() {
        return geometricsCount.value();
    }

    float geometricsScale() {
        return geometricsScale.value();
    }

    int linkDistance() {
        return linkDistance.value();
    }

    int maxLinks() {
        return maxLinks.value();
    }

    int spawnRadius() {
        return spawnRadius.value();
    }

    int spawnHeight() {
        return spawnHeight.value();
    }
}
