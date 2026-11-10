package dev.kuruma.features.hud.trinket;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the Trinket feature.
 *
 * <p>Mirrors Soup's {@code Trinket} module: gravity 0.5, weight 1, friction 0.98, bounce 0.7,
 * ground friction 0.9; trail enabled at 0.5 minimum speed, 15-frame length and 1× size; Atom icon
 * at 16 px; Default sound at volume 1; particles enabled with Bloom+Stars, 7 particles of size 6 at
 * speed 3, 50 px radius and 2 s lifetime; 50 px Network2D links with 3 links per particle.</p>
 */
final class TrinketSettings {
    private final Setting<Float> gravity;
    private final Setting<Float> weight;
    private final Setting<Float> friction;
    private final Setting<Float> bounce;
    private final Setting<Float> groundFriction;
    private final Setting<Boolean> enableTrail;
    private final Setting<TrinketColorMode> trailColorMode;
    private final Setting<Integer> trailColor;
    private final Setting<Float> minSpeed;
    private final Setting<Float> trailLength;
    private final Setting<Float> trailSizeModifier;
    private final Setting<TrinketIconType> iconType;
    private final Setting<TrinketColorMode> iconColorMode;
    private final Setting<Integer> iconColor;
    private final Setting<Float> iconSize;
    private final Setting<TrinketSoundType> soundType;
    private final Setting<Float> soundVolume;
    private final Setting<Boolean> enableParticles;
    private final Setting<MultiSelect<TrinketParticleMode>> particleMode;
    private final Setting<Float> particleCount;
    private final Setting<Float> particleSize;
    private final Setting<Float> particleSpeed;
    private final Setting<Float> particleMaxRadius;
    private final Setting<Float> particleLifetime;
    private final Setting<TrinketColorMode> particleColorMode;
    private final Setting<TrinketColorCount> particleColorCount;
    private final Setting<MultiColor> particleColors;
    private final Setting<TrinketColorAnimation> particleColorAnimation;
    private final Setting<Float> linkDistance;
    private final Setting<Float> maxLinks;
    private final List<Setting<?>> all;

    TrinketSettings() {
        this.gravity = Settings.floating("gravity", 0.5f, 0.0f, 2.0f);
        this.weight = Settings.floating("weight", 1.0f, 0.0f, 1.5f);
        this.friction = Settings.floating("friction", 0.98f, 0.8f, 1.0f);
        this.bounce = Settings.floating("bounce", 0.7f, 0.0f, 1.0f);
        this.groundFriction = Settings.floating("groundfriction", 0.9f, 0.7f, 1.0f);
        this.enableTrail = Settings.bool("enabletrail", true);
        this.trailColorMode = Settings.enumValue(
            "trailcolormode",
            TrinketColorMode.class,
            TrinketColorMode.SYNC
        ).visibleWhen(enableTrail::value);
        this.trailColor = Settings.color("trailcolor", 0xFFFFFFFF)
            .visibleWhen(() -> enableTrail.value()
                && trailColorMode.value() == TrinketColorMode.CUSTOM);
        this.minSpeed = Settings.floating("minspeed", 0.5f, 0.1f, 5.0f)
            .visibleWhen(enableTrail::value);
        this.trailLength = Settings.floating("traillength", 15.0f, 5.0f, 30.0f)
            .visibleWhen(enableTrail::value);
        this.trailSizeModifier = Settings.floating("trailsizemodifier", 1.0f, 0.5f, 2.0f)
            .visibleWhen(enableTrail::value);
        this.iconType = Settings.enumValue(
            "icontype",
            TrinketIconType.class,
            TrinketIconType.ATOM
        );
        this.iconColorMode = Settings.enumValue(
            "iconcolormode",
            TrinketColorMode.class,
            TrinketColorMode.SYNC
        );
        this.iconColor = Settings.color("iconcolor", 0xFFFFFFFF)
            .visibleWhen(() -> iconColorMode.value() == TrinketColorMode.CUSTOM);
        this.iconSize = Settings.floating("iconsize", 16.0f, 8.0f, 32.0f);
        this.soundType = Settings.enumValue(
            "soundtype",
            TrinketSoundType.class,
            TrinketSoundType.DEFAULT
        );
        this.soundVolume = Settings.floating("soundvolume", 1.0f, 0.0f, 2.0f);
        this.enableParticles = Settings.bool("enableparticles", true);
        this.particleMode = Settings.multiSelect(
            "particlemode",
            TrinketParticleMode.class,
            List.of(TrinketParticleMode.values()),
            List.of(TrinketParticleMode.BLOOM, TrinketParticleMode.STARS)
        );
        this.particleCount = Settings.floating("particlecount", 7.0f, 1.0f, 20.0f);
        this.particleSize = Settings.floating("particlesize", 6.0f, 4.0f, 10.0f);
        this.particleSpeed = Settings.floating("particlespeed", 3.0f, 1.0f, 10.0f);
        this.particleMaxRadius = Settings.floating(
            "particlemaxradius",
            50.0f,
            20.0f,
            100.0f
        );
        this.particleLifetime = Settings.floating(
            "particlelifetime",
            2.0f,
            0.5f,
            5.0f
        );
        this.particleColorMode = Settings.enumValue(
            "particlecolormode",
            TrinketColorMode.class,
            TrinketColorMode.SYNC
        );
        this.particleColorCount = Settings.enumValue(
            "particlecolorcount",
            TrinketColorCount.class,
            TrinketColorCount.SOLO
        ).visibleWhen(this::customParticleColor);
        this.particleColors = Settings.multiColor(
            "particlecolors",
            0xFFE91E63,
            0xFF3574F0,
            0xFF9B59B6,
            0xFFF9C12B
        ).visibleWhen(this::customParticleColor);
        this.particleColorAnimation = Settings.enumValue(
            "particlecoloranimation",
            TrinketColorAnimation.class,
            TrinketColorAnimation.WAVE
        ).visibleWhen(this::customParticleColor);
        this.linkDistance = Settings.floating("linkdistance", 50.0f, 10.0f, 150.0f);
        this.maxLinks = Settings.floating("maxlinks", 3.0f, 1.0f, 10.0f);
        this.all = List.of(
            gravity,
            weight,
            friction,
            bounce,
            groundFriction,
            enableTrail,
            trailColorMode,
            trailColor,
            minSpeed,
            trailLength,
            trailSizeModifier,
            iconType,
            iconColorMode,
            iconColor,
            iconSize,
            soundType,
            soundVolume,
            enableParticles,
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

    private boolean customParticleColor() {
        return particleColorMode.value() == TrinketColorMode.CUSTOM;
    }

    List<Setting<?>> all() {
        return all;
    }

    float gravity() {
        return gravity.value();
    }

    float weight() {
        return weight.value();
    }

    float friction() {
        return friction.value();
    }

    float bounce() {
        return bounce.value();
    }

    float groundFriction() {
        return groundFriction.value();
    }

    boolean trailEnabled() {
        return enableTrail.value();
    }

    TrinketColorMode trailColorMode() {
        return trailColorMode.value();
    }

    int trailColor() {
        return trailColor.value();
    }

    float minSpeed() {
        return minSpeed.value();
    }

    int trailLength() {
        return (int) trailLength.value().floatValue();
    }

    float trailSizeModifier() {
        return trailSizeModifier.value();
    }

    TrinketIconType iconType() {
        return iconType.value();
    }

    TrinketColorMode iconColorMode() {
        return iconColorMode.value();
    }

    int iconColor() {
        return iconColor.value();
    }

    float iconSize() {
        return iconSize.value();
    }

    TrinketSoundType soundType() {
        return soundType.value();
    }

    float soundVolume() {
        return soundVolume.value();
    }

    boolean particlesEnabled() {
        return enableParticles.value();
    }

    MultiSelect<TrinketParticleMode> particleMode() {
        return particleMode.value();
    }

    int particleCount() {
        return (int) particleCount.value().floatValue();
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

    TrinketColorMode particleColorMode() {
        return particleColorMode.value();
    }

    TrinketColorCount particleColorCount() {
        return particleColorCount.value();
    }

    MultiColor particleColors() {
        return particleColors.value();
    }

    TrinketColorAnimation particleColorAnimation() {
        return particleColorAnimation.value();
    }

    float linkDistance() {
        return linkDistance.value();
    }

    int maxLinks() {
        return (int) maxLinks.value().floatValue();
    }
}
