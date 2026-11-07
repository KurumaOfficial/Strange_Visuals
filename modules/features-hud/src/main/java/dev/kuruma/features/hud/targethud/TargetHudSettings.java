package dev.kuruma.features.hud.targethud;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the TargetHud feature.
 *
 * <p>Identifiers, defaults, ranges and visibility mirror Soup's {@code TargetHud} module: 24
 * settings, default `Default`/`2D`, 1 s live time, scale 1, 50% background, Decelerate/Both 200 ms,
 * particles enabled with an empty mode list, 7 star particles, Synced colors and HEAD anchor.</p>
 */
final class TargetHudSettings {
    private final Setting<TargetHudStyle> style;
    private final Setting<TargetHudDisplayMode> displayMode;
    private final Setting<Float> liveTime;
    private final Setting<Float> scale;
    private final Setting<Float> backAlpha;
    private final Setting<TargetHudAnimationType> animationType;
    private final Setting<TargetHudAnimationMode> animationMode;
    private final Setting<Float> animationSpeed;
    private final Setting<TargetHudAnchor> anchor;
    private final Setting<Float> xOffset;
    private final Setting<Boolean> particles;
    private final Setting<TargetHudSpawnLocation> particleSpawnLoc;
    private final Setting<MultiSelect<TargetHudParticleMode>> particleMode;
    private final Setting<Float> particleCount;
    private final Setting<Float> particleSize;
    private final Setting<Float> particleSpeed;
    private final Setting<Float> particleMaxRadius;
    private final Setting<Float> particleLifetime;
    private final Setting<TargetHudColorMode> particleColorMode;
    private final Setting<TargetHudColorCount> particleColorCount;
    private final Setting<MultiColor> particleColors;
    private final Setting<TargetHudParticleColorAnimation> particleColorAnimation;
    private final Setting<Float> linkDistance;
    private final Setting<Float> maxLinks;
    private final List<Setting<?>> all;

    TargetHudSettings() {
        this.style = Settings.enumValue("style", TargetHudStyle.class, TargetHudStyle.DEFAULT);
        this.displayMode = Settings.enumValue(
            "displaymode",
            TargetHudDisplayMode.class,
            TargetHudDisplayMode.TWO_D
        );
        this.liveTime = Settings.floating("livetime", 1.0f, 0.0f, 5.0f);
        this.scale = Settings.floating("scale", 1.0f, 0.5f, 2.0f);
        this.backAlpha = Settings.floating("backalpha", 0.5f, 0.0f, 1.0f);
        this.animationType = Settings.enumValue(
            "animationtype",
            TargetHudAnimationType.class,
            TargetHudAnimationType.DECELERATE
        );
        this.animationMode = Settings.enumValue(
            "animationmode",
            TargetHudAnimationMode.class,
            TargetHudAnimationMode.BOTH
        );
        this.animationSpeed = Settings.floating("animationspeed", 200.0f, 50.0f, 500.0f);
        this.anchor = Settings.enumValue("anchor3d", TargetHudAnchor.class, TargetHudAnchor.HEAD)
            .visibleWhen(() -> displayMode.value() == TargetHudDisplayMode.THREE_D);
        this.xOffset = Settings.floating("xoffset3d", 0.0f, -100.0f, 100.0f)
            .visibleWhen(() -> displayMode.value() == TargetHudDisplayMode.THREE_D);
        this.particles = Settings.bool("particles", true);
        this.particleSpawnLoc = Settings.enumValue(
            "particlespawnloc",
            TargetHudSpawnLocation.class,
            TargetHudSpawnLocation.FACE
        ).visibleWhen(particles::value);
        this.particleMode = Settings.multiSelect(
            "particlemode",
            TargetHudParticleMode.class,
            List.of(TargetHudParticleMode.values()),
            List.of()
        ).visibleWhen(particles::value);
        this.particleCount = Settings.floating("particlecount", 7.0f, 1.0f, 20.0f)
            .visibleWhen(particles::value);
        this.particleSize = Settings.floating("particlesize", 6.0f, 4.0f, 10.0f)
            .visibleWhen(particles::value);
        this.particleSpeed = Settings.floating("particlespeed", 3.0f, 1.0f, 10.0f)
            .visibleWhen(particles::value);
        this.particleMaxRadius = Settings.floating("particlemaxradius", 50.0f, 20.0f, 100.0f)
            .visibleWhen(particles::value);
        this.particleLifetime = Settings.floating("particlelifetime", 2.0f, 0.5f, 5.0f)
            .visibleWhen(particles::value);
        this.particleColorMode = Settings.enumValue(
            "particlecolormode",
            TargetHudColorMode.class,
            TargetHudColorMode.SYNC
        ).visibleWhen(particles::value);
        this.particleColorCount = Settings.enumValue(
            "particlecolorcount",
            TargetHudColorCount.class,
            TargetHudColorCount.SOLO
        ).visibleWhen(this::customParticlesVisible);
        this.particleColors = Settings.multiColor(
            "particlecolors",
            0xFFE91E63,
            0xFF3574F0,
            0xFF9B59B6,
            0xFFF9C12B
        ).visibleWhen(this::customParticlesVisible);
        this.particleColorAnimation = Settings.enumValue(
            "particlecoloranimation",
            TargetHudParticleColorAnimation.class,
            TargetHudParticleColorAnimation.WAVE
        ).visibleWhen(this::customParticlesVisible);
        this.linkDistance = Settings.floating("linkdistance", 50.0f, 10.0f, 150.0f)
            .visibleWhen(this::networkVisible);
        this.maxLinks = Settings.floating("maxlinks", 3.0f, 1.0f, 10.0f)
            .visibleWhen(this::networkVisible);
        this.all = List.of(
            style,
            displayMode,
            liveTime,
            scale,
            backAlpha,
            animationType,
            animationMode,
            animationSpeed,
            anchor,
            xOffset,
            particles,
            particleSpawnLoc,
            particleMode,
            particleCount,
            particleSize,
            particleSpeed,
            particleMaxRadius,
            particleLifetime,
            particleColorMode,
            particleColorCount,
            particleColors,
            particleColorAnimation,
            linkDistance,
            maxLinks
        );
    }

    private boolean customParticlesVisible() {
        return particles.value() && particleColorMode.value() == TargetHudColorMode.CUSTOM;
    }

    private boolean networkVisible() {
        return particles.value()
            && particleMode.value().contains(TargetHudParticleMode.NETWORK_2D);
    }

    List<Setting<?>> all() {
        return all;
    }

    TargetHudStyle style() {
        return style.value();
    }

    TargetHudDisplayMode displayMode() {
        return displayMode.value();
    }

    float liveTime() {
        return liveTime.value();
    }

    float scale() {
        return scale.value();
    }

    float backAlpha() {
        return backAlpha.value();
    }

    TargetHudAnimationType animationType() {
        return animationType.value();
    }

    TargetHudAnimationMode animationMode() {
        return animationMode.value();
    }

    float animationSpeed() {
        return animationSpeed.value();
    }

    TargetHudAnchor anchor() {
        return anchor.value();
    }

    float xOffset() {
        return xOffset.value();
    }

    boolean particles() {
        return particles.value();
    }

    TargetHudSpawnLocation particleSpawnLoc() {
        return particleSpawnLoc.value();
    }

    MultiSelect<TargetHudParticleMode> particleMode() {
        return particleMode.value();
    }

    int particleCount() {
        return Math.round(particleCount.value());
    }

    float particleSize() {
        return particleSize.value();
    }

    float particleSpeed() {
        return particleSpeed.value();
    }

    float particleMaxRadius() {
        return particleMaxRadius.value();
    }

    float particleLifetime() {
        return particleLifetime.value();
    }

    TargetHudColorMode particleColorMode() {
        return particleColorMode.value();
    }

    TargetHudColorCount particleColorCount() {
        return particleColorCount.value();
    }

    MultiColor particleColors() {
        return particleColors.value();
    }

    TargetHudParticleColorAnimation particleColorAnimation() {
        return particleColorAnimation.value();
    }

    float linkDistance() {
        return linkDistance.value();
    }

    int maxLinks() {
        return Math.round(maxLinks.value());
    }
}
