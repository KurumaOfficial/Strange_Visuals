package dev.kuruma.features.client.hitbubbles;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;
import dev.kuruma.features.client.animation.AnimationInterpolation;
import dev.kuruma.features.client.animation.ThreeStageAnimation;

import java.util.List;

/**
 * Typed settings owned by the HitBubbles feature.
 *
 * <p>Mirrors Soup's {@code HitBubbles} module: Sync colors, Solo palette with Soup's four presets,
 * Wave animation, Portal texture, Both animation, {@code 0.3/0.5/0.5} stage durations, Bounce/Smooth
 * interpolation, rotation speed {@code 2.0}, scale {@code 0.75} and crit-only disabled.</p>
 */
final class HitBubblesSettings {
    private final Setting<BubbleColorMode> colorMode;
    private final Setting<BubbleColorCount> colorCount;
    private final Setting<MultiColor> colors;
    private final Setting<BubbleColorAnimation> colorAnimation;
    private final Setting<BubbleTexture> bubbleTexture;
    private final Setting<BubbleAnimationType> animationType;
    private final Setting<Float> appearDuration;
    private final Setting<Float> existDuration;
    private final Setting<Float> disappearDuration;
    private final Setting<AnimationInterpolation> appearInterpolation;
    private final Setting<AnimationInterpolation> disappearInterpolation;
    private final Setting<Float> rotateSpeed;
    private final Setting<Float> scale;
    private final Setting<Boolean> onlyCrits;
    private final List<Setting<?>> all;

    HitBubblesSettings() {
        this.colorMode = Settings.enumValue(
            "colormode",
            BubbleColorMode.class,
            BubbleColorMode.SYNC
        );
        this.colorCount = Settings.enumValue(
            "colorcount",
            BubbleColorCount.class,
            BubbleColorCount.SOLO
        ).visibleWhen(() -> colorMode.value() == BubbleColorMode.CUSTOM);
        this.colors = Settings.multiColor(
            "gradientcolors",
            0xFFE91E63,
            0xFF3574F0,
            0xFF9B59B6,
            0xFFF9C12B
        ).visibleWhen(() -> colorMode.value() == BubbleColorMode.CUSTOM);
        this.colorAnimation = Settings.enumValue(
            "coloranimation",
            BubbleColorAnimation.class,
            BubbleColorAnimation.WAVE
        ).visibleWhen(() -> colorMode.value() == BubbleColorMode.CUSTOM);
        this.bubbleTexture = Settings.enumValue(
            "bubblestyle",
            BubbleTexture.class,
            BubbleTexture.PORTAL
        );
        this.animationType = Settings.enumValue(
            "animationtype",
            BubbleAnimationType.class,
            BubbleAnimationType.BOTH
        );
        this.appearDuration = Settings.floating("appearduration", 0.3f, 0.1f, 3.0f);
        this.existDuration = Settings.floating("existduration", 0.5f, 0.1f, 3.0f);
        this.disappearDuration = Settings.floating("disappearduration", 0.5f, 0.1f, 3.0f);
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
        this.scale = Settings.floating("scale", 0.75f, 0.5f, 2.0f);
        this.onlyCrits = Settings.bool("onlycrits", false);
        this.all = List.of(
            colorMode,
            colorCount,
            colors,
            colorAnimation,
            bubbleTexture,
            animationType,
            appearDuration,
            existDuration,
            disappearDuration,
            appearInterpolation,
            disappearInterpolation,
            rotateSpeed,
            scale,
            onlyCrits
        );
    }

    List<Setting<?>> all() {
        return all;
    }

    BubbleColorMode colorMode() {
        return colorMode.value();
    }

    BubbleColorCount colorCount() {
        return colorCount.value();
    }

    MultiColor colors() {
        return colors.value();
    }

    BubbleColorAnimation colorAnimation() {
        return colorAnimation.value();
    }

    BubbleTexture bubbleTexture() {
        return bubbleTexture.value();
    }

    BubbleAnimationType animationType() {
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

    float scale() {
        return scale.value();
    }

    boolean onlyCrits() {
        return onlyCrits.value();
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
