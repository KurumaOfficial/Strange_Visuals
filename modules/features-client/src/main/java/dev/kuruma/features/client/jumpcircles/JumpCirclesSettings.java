package dev.kuruma.features.client.jumpcircles;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;
import dev.kuruma.features.client.animation.AnimationInterpolation;
import dev.kuruma.features.client.animation.ThreeStageAnimation;

import java.util.List;

/**
 * Typed settings owned by the JumpCircles feature.
 *
 * <p>Mirrors Soup's {@code JumpCircles} module: Sync/Solo/Wave colors, Default circle, Both
 * animation, {@code 1.0/1.5/1.0} stage durations, Bounce/Smooth interpolation, rotation speed
 * {@code 2.0} and scale {@code 1.0}.</p>
 */
final class JumpCirclesSettings {
    private final Setting<JumpCircleColorMode> colorMode;
    private final Setting<JumpCircleColorCount> colorCount;
    private final Setting<MultiColor> colors;
    private final Setting<JumpCircleColorAnimation> colorAnimation;
    private final Setting<JumpCircleTexture> circleTexture;
    private final Setting<JumpCircleAnimationType> animationType;
    private final Setting<Float> appearDuration;
    private final Setting<Float> existDuration;
    private final Setting<Float> disappearDuration;
    private final Setting<AnimationInterpolation> appearInterpolation;
    private final Setting<AnimationInterpolation> disappearInterpolation;
    private final Setting<Float> rotateSpeed;
    private final Setting<Float> circleScale;
    private final List<Setting<?>> all;

    JumpCirclesSettings() {
        this.colorMode = Settings.enumValue(
            "colormode",
            JumpCircleColorMode.class,
            JumpCircleColorMode.SYNC
        );
        this.colorCount = Settings.enumValue(
            "colorcount",
            JumpCircleColorCount.class,
            JumpCircleColorCount.SOLO
        ).visibleWhen(() -> colorMode.value() == JumpCircleColorMode.CUSTOM);
        this.colors = Settings.multiColor(
            "gradientcolors",
            0xFFE91E63,
            0xFF3574F0,
            0xFF9B59B6,
            0xFFF9C12B
        ).visibleWhen(() -> colorMode.value() == JumpCircleColorMode.CUSTOM);
        this.colorAnimation = Settings.enumValue(
            "coloranimation",
            JumpCircleColorAnimation.class,
            JumpCircleColorAnimation.WAVE
        ).visibleWhen(() -> colorMode.value() == JumpCircleColorMode.CUSTOM);
        this.circleTexture = Settings.enumValue(
            "circlestyle",
            JumpCircleTexture.class,
            JumpCircleTexture.DEFAULT
        );
        this.animationType = Settings.enumValue(
            "animationtype",
            JumpCircleAnimationType.class,
            JumpCircleAnimationType.BOTH
        );
        this.appearDuration = Settings.floating("appearduration", 1.0f, 0.1f, 3.0f);
        this.existDuration = Settings.floating("existduration", 1.5f, 0.1f, 3.0f);
        this.disappearDuration = Settings.floating("disappearduration", 1.0f, 0.1f, 3.0f);
        this.appearInterpolation = Settings.enumValue(
            "appearinterpolation",
            AnimationInterpolation.class,
            AnimationInterpolation.BOUNCE
        );
        this.disappearInterpolation = Settings.enumValue(
            "disappearinterpolation",
            AnimationInterpolation.class,
            AnimationInterpolation.SMOOTH
        );
        this.rotateSpeed = Settings.floating("rotatespeed", 2.0f, 0.5f, 5.0f);
        this.circleScale = Settings.floating("circlescale", 1.0f, 0.5f, 3.0f);
        this.all = List.of(
            colorMode,
            colorCount,
            colors,
            colorAnimation,
            circleTexture,
            animationType,
            appearDuration,
            existDuration,
            disappearDuration,
            appearInterpolation,
            disappearInterpolation,
            rotateSpeed,
            circleScale
        );
    }

    List<Setting<?>> all() {
        return all;
    }

    JumpCircleColorMode colorMode() {
        return colorMode.value();
    }

    JumpCircleColorCount colorCount() {
        return colorCount.value();
    }

    MultiColor colors() {
        return colors.value();
    }

    JumpCircleColorAnimation colorAnimation() {
        return colorAnimation.value();
    }

    JumpCircleTexture circleTexture() {
        return circleTexture.value();
    }

    JumpCircleAnimationType animationType() {
        return animationType.value();
    }

    float appearDuration() {
        return appearDuration.value();
    }

    float existDuration() {
        return existDuration.value();
    }

    float disappearDuration() {
        return disappearDuration.value();
    }

    AnimationInterpolation appearInterpolation() {
        return appearInterpolation.value();
    }

    AnimationInterpolation disappearInterpolation() {
        return disappearInterpolation.value();
    }

    float rotateSpeed() {
        return rotateSpeed.value();
    }

    float circleScale() {
        return circleScale.value();
    }

    ThreeStageAnimation createAnimation() {
        return new ThreeStageAnimation(
            appearDuration(),
            existDuration(),
            disappearDuration(),
            appearInterpolation(),
            disappearInterpolation()
        );
    }
}
