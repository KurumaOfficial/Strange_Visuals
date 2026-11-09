package dev.kuruma.features.client.totemparticles;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;
import dev.kuruma.features.client.particles.ParticleColorAnimation;
import dev.kuruma.features.client.particles.ParticleColorCount;
import dev.kuruma.features.client.particles.ParticleColorMode;
import dev.kuruma.features.client.particles.ParticleMode;
import dev.kuruma.features.client.particles.ParticlePhysics;

import java.util.List;

/**
 * Typed settings owned by the TotemParticles feature.
 *
 * <p>Mirrors Soup's {@code TotemParticles} module: Vanilla color, Bloom mode, Fly physics, 30
 * particles over 30 ticks, 3 s lifetime, 0.5 speed and 1.5 scale.</p>
 */
final class TotemParticlesSettings {
    private final Setting<ParticleColorMode> colorMode;
    private final Setting<ParticleColorCount> colorCount;
    private final Setting<MultiColor> colors;
    private final Setting<ParticleColorAnimation> colorAnimation;
    private final Setting<MultiSelect<ParticleMode>> mode;
    private final Setting<MultiSelect<ParticlePhysics>> physics;
    private final Setting<Float> particleCount;
    private final Setting<Float> emitterDuration;
    private final Setting<Float> lifeTime;
    private final Setting<Float> speed;
    private final Setting<Float> scale;
    private final Setting<Float> linkDistance;
    private final List<Setting<?>> all;

    TotemParticlesSettings() {
        this.colorMode = Settings.enumValue(
            "colormode",
            ParticleColorMode.class,
            ParticleColorMode.VANILLA
        );
        this.colorCount = Settings.enumValue(
            "colorcount",
            ParticleColorCount.class,
            ParticleColorCount.SOLO
        ).visibleWhen(() -> colorMode.value() == ParticleColorMode.CUSTOM);
        this.colors = Settings.multiColor(
            "gradientcolors",
            0xFFE91E63,
            0xFF3574F0,
            0xFF9B59B6,
            0xFFF9C12B
        ).visibleWhen(() -> colorMode.value() == ParticleColorMode.CUSTOM);
        this.colorAnimation = Settings.enumValue(
            "coloranimation",
            ParticleColorAnimation.class,
            ParticleColorAnimation.WAVE
        ).visibleWhen(() -> colorMode.value() == ParticleColorMode.CUSTOM);
        this.mode = Settings.multiSelect(
            "mode",
            ParticleMode.class,
            List.of(ParticleMode.values()),
            List.of(ParticleMode.BLOOM)
        );
        this.physics = Settings.multiSelect(
            "physics",
            ParticlePhysics.class,
            List.of(ParticlePhysics.FALL, ParticlePhysics.FLY),
            List.of(ParticlePhysics.FLY)
        );
        this.particleCount = Settings.floating("particlecount", 30.0f, 10.0f, 70.0f);
        this.emitterDuration = Settings.floating("emitterduration", 30.0f, 10.0f, 60.0f);
        this.lifeTime = Settings.floating("lifetime", 3.0f, 1.0f, 10.0f);
        this.speed = Settings.floating("speed", 0.5f, 0.1f, 3.0f);
        this.scale = Settings.floating("scale", 1.5f, 0.5f, 3.0f);
        this.linkDistance = Settings.floating("linkdistance", 1.0f, 0.5f, 2.0f)
            .visibleWhen(() -> mode.value().contains(ParticleMode.NETWORK));
        this.all = List.of(
            colorMode,
            colorCount,
            colors,
            colorAnimation,
            mode,
            physics,
            particleCount,
            emitterDuration,
            lifeTime,
            speed,
            scale,
            linkDistance
        );
    }

    List<Setting<?>> all() {
        return all;
    }

    ParticleColorMode colorMode() {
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

    float particleCount() {
        return particleCount.value();
    }

    float emitterDuration() {
        return emitterDuration.value();
    }

    float lifeTime() {
        return lifeTime.value();
    }

    float speed() {
        return speed.value();
    }

    float scale() {
        return scale.value();
    }

    float linkDistance() {
        return linkDistance.value();
    }
}
