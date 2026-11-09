package dev.kuruma.features.client.killeffect;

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
 * Typed settings owned by the KillEffect feature.
 *
 * <p>Mirrors Soup's {@code KillEffect} module: Particles for the local player and Thunder for
 * friends, a Both target filter, Sync colors, Stars/Hearts/Bloom, Emerge physics, scale 1.5,
 * 3 s lifetime, speed 1, 30 particles, a one-block link distance and sound disabled by default.</p>
 */
final class KillEffectSettings {
    private final Setting<KillEffectType> effectType;
    private final Setting<KillEffectType> friendEffectType;
    private final Setting<Boolean> showForFriends;
    private final Setting<KillTargetType> targetType;
    private final Setting<SyncCustomColorMode> colorMode;
    private final Setting<ParticleColorCount> colorCount;
    private final Setting<MultiColor> colors;
    private final Setting<ParticleColorAnimation> colorAnimation;
    private final Setting<MultiSelect<ParticleMode>> mode;
    private final Setting<MultiSelect<ParticlePhysics>> physics;
    private final Setting<Float> scale;
    private final Setting<Integer> lifeTime;
    private final Setting<Float> speed;
    private final Setting<Integer> amount;
    private final Setting<Float> linkDistance;
    private final Setting<Boolean> enableSound;
    private final Setting<KillSoundType> soundType;
    private final Setting<Float> soundVolume;
    private final Setting<Float> soundPitch;
    private final List<Setting<?>> all;

    KillEffectSettings() {
        this.effectType = Settings.enumValue(
            "effecttype",
            KillEffectType.class,
            KillEffectType.PARTICLES
        );
        this.friendEffectType = Settings.enumValue(
            "friendeffecttype",
            KillEffectType.class,
            KillEffectType.THUNDER
        );
        this.showForFriends = Settings.bool("showforfriends", true);
        this.targetType = Settings.enumValue(
            "targettype",
            KillTargetType.class,
            KillTargetType.BOTH
        );
        this.colorMode = Settings.enumValue(
            "colormode",
            SyncCustomColorMode.class,
            SyncCustomColorMode.SYNC
        ).visibleWhen(this::particleMode);
        this.colorCount = Settings.enumValue(
            "colorcount",
            ParticleColorCount.class,
            ParticleColorCount.SOLO
        ).visibleWhen(this::customMode);
        this.colors = Settings.multiColor(
            "gradientcolors",
            0xFFE91E63,
            0xFF3574F0,
            0xFF9B59B6,
            0xFFF9C12B
        ).visibleWhen(this::customMode);
        this.colorAnimation = Settings.enumValue(
            "coloranimation",
            ParticleColorAnimation.class,
            ParticleColorAnimation.WAVE
        ).visibleWhen(this::customMode);
        this.mode = Settings.multiSelect(
            "mode",
            ParticleMode.class,
            List.of(ParticleMode.values()),
            List.of(ParticleMode.STARS, ParticleMode.HEARTS, ParticleMode.BLOOM)
        ).visibleWhen(this::particleMode);
        this.physics = Settings.multiSelect(
            "physics",
            ParticlePhysics.class,
            List.of(ParticlePhysics.FALL, ParticlePhysics.FLY, ParticlePhysics.EMERGE),
            List.of(ParticlePhysics.EMERGE)
        ).visibleWhen(this::particleMode);
        this.scale = Settings.floating("scale", 1.5f, 0.5f, 5.0f)
            .visibleWhen(this::particleMode);
        this.lifeTime = Settings.integer("lifetime", 3, 1, 10)
            .visibleWhen(this::particleMode);
        this.speed = Settings.floating("speed", 1.0f, 0.1f, 3.0f)
            .visibleWhen(this::particleMode);
        this.amount = Settings.integer("amount", 30, 10, 70)
            .visibleWhen(this::particleMode);
        this.linkDistance = Settings.floating("linkdistance", 1.0f, 0.5f, 2.0f)
            .visibleWhen(this::networkMode);
        this.enableSound = Settings.bool("enablesound", false);
        this.soundType = Settings.enumValue(
            "soundtype",
            KillSoundType.class,
            KillSoundType.NEPTUNE
        ).visibleWhen(this::enableSound);
        this.soundVolume = Settings.floating("soundvolume", 1.0f, 0.1f, 2.0f)
            .visibleWhen(this::enableSound);
        this.soundPitch = Settings.floating("soundpitch", 1.0f, 0.5f, 2.0f)
            .visibleWhen(this::enableSound);
        this.all = List.of(
            effectType,
            friendEffectType,
            showForFriends,
            targetType,
            colorMode,
            colorCount,
            colors,
            colorAnimation,
            mode,
            physics,
            scale,
            lifeTime,
            speed,
            amount,
            linkDistance,
            enableSound,
            soundType,
            soundVolume,
            soundPitch
        );
    }

    private boolean particleMode() {
        return effectType.value() == KillEffectType.PARTICLES
            || (showForFriends.value()
                && friendEffectType.value() == KillEffectType.PARTICLES);
    }

    private boolean customMode() {
        return particleMode()
            && colorMode.value() == SyncCustomColorMode.CUSTOM;
    }

    private boolean networkMode() {
        return particleMode() && mode.value().selected().contains(ParticleMode.NETWORK);
    }

    private boolean enableSound() {
        return enableSound.value();
    }

    List<Setting<?>> all() {
        return all;
    }

    KillEffectType effectType() {
        return effectType.value();
    }

    KillEffectType friendEffectType() {
        return friendEffectType.value();
    }

    boolean showForFriends() {
        return showForFriends.value();
    }

    KillTargetType targetType() {
        return targetType.value();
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

    int lifeTime() {
        return lifeTime.value();
    }

    float speed() {
        return speed.value();
    }

    int amount() {
        return amount.value();
    }

    float linkDistance() {
        return linkDistance.value();
    }

    boolean soundEnabled() {
        return enableSound.value();
    }

    KillSoundType soundType() {
        return soundType.value();
    }

    float soundVolume() {
        return soundVolume.value();
    }

    float soundPitch() {
        return soundPitch.value();
    }
}
