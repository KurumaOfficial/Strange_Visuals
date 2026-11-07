package dev.kuruma.features.hud.crosshair;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the CrossHair feature.
 *
 * <p>Identifiers, defaults, ranges and visibility mirror Soup's {@code CrossHair} module, including
 * the default {@code Cross} style with a 4×1 arm, black outline and client-synchronized color.</p>
 */
final class CrosshairSettings {
    private final Setting<CrosshairStyle> style;
    private final Setting<CrosshairAnimation> animationType;
    private final Setting<Float> width;
    private final Setting<Float> height;
    private final Setting<Float> blobSize;
    private final Setting<Float> blobThickness;
    private final Setting<Float> outlineThickness;
    private final Setting<Float> ringSize;
    private final Setting<Float> ringThickness;
    private final Setting<Float> ringRoundness;
    private final Setting<Float> attackIndent;
    private final Setting<Float> indent;
    private final Setting<Boolean> dynamic;
    private final Setting<Boolean> dynamicInvert;
    private final Setting<Float> dynamicRange;
    private final Setting<Float> dynamicSpeed;
    private final Setting<Float> dynamicBackSpeed;
    private final Setting<Boolean> invertColor;
    private final Setting<CrosshairColorMode> colorMode;
    private final Setting<Integer> targetColor;
    private final Setting<CrosshairColorCount> colorCount;
    private final Setting<MultiColor> gradientColors;
    private final Setting<CrosshairColorAnimation> colorAnimation;
    private final Setting<Float> attackSizeMultiplier;
    private final Setting<Float> entityWidthMultiplier;
    private final Setting<Float> entityHeightMultiplier;
    private final Setting<Float> hitStretchMultiplier;
    private final Setting<Float> colorAnimationSpeed;
    private final Setting<Float> hitAnimationSpeed;
    private final Setting<Boolean> enableFill;
    private final Setting<Float> fillMaxAlpha;
    private final List<Setting<?>> all;

    CrosshairSettings() {
        this.style = Settings.enumValue("style", CrosshairStyle.class, CrosshairStyle.CROSS);
        this.animationType = Settings.enumValue(
            "animationtype",
            CrosshairAnimation.class,
            CrosshairAnimation.EASE_OUT
        ).visibleWhen(() -> style.value() == CrosshairStyle.BLOB);
        this.width = Settings.floating("width", 4.0f, 2.0f, 10.0f)
            .visibleWhen(() -> style.value() == CrosshairStyle.CROSS);
        this.height = Settings.floating("height", 1.0f, 1.0f, 4.0f)
            .visibleWhen(() -> style.value() == CrosshairStyle.CROSS);
        this.blobSize = Settings.floating("blobsize", 6.0f, 4.0f, 16.0f)
            .visibleWhen(() -> style.value() == CrosshairStyle.BLOB);
        this.blobThickness = Settings.floating("blobthickness", 2.0f, 1.0f, 5.0f)
            .visibleWhen(() -> style.value() == CrosshairStyle.BLOB);
        this.outlineThickness = Settings.floating("outlinethickness", 3.5f, 0.0f, 10.0f)
            .visibleWhen(() -> style.value() == CrosshairStyle.BLOB);
        this.ringSize = Settings.floating("ringsize", 18.0f, 15.0f, 30.0f)
            .visibleWhen(() -> style.value() == CrosshairStyle.RING);
        this.ringThickness = Settings.floating("ringthickness", 0.3f, 0.1f, 0.5f)
            .visibleWhen(() -> style.value() == CrosshairStyle.RING);
        this.ringRoundness = Settings.floating("ringroundness", 0.15f, 0.0f, 0.3f)
            .visibleWhen(() -> style.value() == CrosshairStyle.RING);
        this.attackIndent = Settings.floating("attackindent", 10.0f, 0.0f, 20.0f)
            .visibleWhen(() -> style.value() == CrosshairStyle.CROSS);
        this.indent = Settings.floating("indent", 0.0f, 0.0f, 5.0f)
            .visibleWhen(() -> style.value() == CrosshairStyle.CROSS);
        this.dynamic = Settings.bool("dynamic", false);
        this.dynamicInvert = Settings.bool("dynamicinvert", true)
            .visibleWhen(dynamic::value);
        this.dynamicRange = Settings.floating("dynamicrange", 15.0f, 5.0f, 30.0f)
            .visibleWhen(dynamic::value);
        this.dynamicSpeed = Settings.floating("dynamicspeed", 3.0f, 1.0f, 10.0f)
            .visibleWhen(dynamic::value);
        this.dynamicBackSpeed = Settings.floating("dynamicbackspeed", 5.0f, 1.0f, 10.0f)
            .visibleWhen(dynamic::value);
        this.invertColor = Settings.bool("invertcolor", false)
            .visibleWhen(() -> style.value() == CrosshairStyle.CROSS);
        this.colorMode = Settings.enumValue("colormode", CrosshairColorMode.class, CrosshairColorMode.SYNC)
            .visibleWhen(() -> !invertColor.value() || style.value() != CrosshairStyle.CROSS);
        this.targetColor = Settings.color("targetcolor", 0xFFFF0000)
            .visibleWhen(() -> !invertColor.value() || style.value() != CrosshairStyle.CROSS);
        this.colorCount = Settings.enumValue(
            "colorcount",
            CrosshairColorCount.class,
            CrosshairColorCount.SOLO
        ).visibleWhen(this::customColorVisible);
        this.gradientColors = Settings.multiColor(
            "gradientcolors",
            0xFFE91E63,
            0xFF3574F0,
            0xFF9B59B6,
            0xFFF9C12B
        ).visibleWhen(this::customColorVisible);
        this.colorAnimation = Settings.enumValue(
            "coloranimation",
            CrosshairColorAnimation.class,
            CrosshairColorAnimation.WAVE
        ).visibleWhen(this::customColorVisible);
        this.attackSizeMultiplier = Settings.floating("attacksizemultiplier", 0.9f, 0.0f, 2.0f)
            .visibleWhen(() -> style.value() == CrosshairStyle.BLOB);
        this.entityWidthMultiplier = Settings.floating("entitywidthmultiplier", 0.7f, 0.0f, 2.0f)
            .visibleWhen(() -> style.value() == CrosshairStyle.BLOB);
        this.entityHeightMultiplier = Settings.floating("entityheightmultiplier", 0.2f, 0.0f, 1.0f)
            .visibleWhen(() -> style.value() == CrosshairStyle.BLOB);
        this.hitStretchMultiplier = Settings.floating("hitstretchmultiplier", 3.0f, 0.0f, 5.0f)
            .visibleWhen(() -> style.value() == CrosshairStyle.BLOB);
        this.colorAnimationSpeed = Settings.floating("coloranimationspeed", 2.0f, 1.0f, 10.0f)
            .visibleWhen(() -> style.value() == CrosshairStyle.BLOB);
        this.hitAnimationSpeed = Settings.floating("hitanimationspeed", 5.0f, 1.0f, 10.0f)
            .visibleWhen(() -> style.value() == CrosshairStyle.BLOB);
        this.enableFill = Settings.bool("enablefill", true)
            .visibleWhen(() -> style.value() == CrosshairStyle.BLOB);
        this.fillMaxAlpha = Settings.floating("fillmaxalpha", 0.5f, 0.0f, 1.0f)
            .visibleWhen(() -> style.value() == CrosshairStyle.BLOB && enableFill.value());
        this.all = List.of(
            style,
            animationType,
            width,
            height,
            blobSize,
            blobThickness,
            outlineThickness,
            ringSize,
            ringThickness,
            ringRoundness,
            attackIndent,
            indent,
            dynamic,
            dynamicInvert,
            dynamicRange,
            dynamicSpeed,
            dynamicBackSpeed,
            invertColor,
            colorMode,
            targetColor,
            colorCount,
            gradientColors,
            colorAnimation,
            attackSizeMultiplier,
            entityWidthMultiplier,
            entityHeightMultiplier,
            hitStretchMultiplier,
            colorAnimationSpeed,
            hitAnimationSpeed,
            enableFill,
            fillMaxAlpha
        );
    }

    private boolean customColorVisible() {
        return colorMode.value() == CrosshairColorMode.CUSTOM
            && (!invertColor.value() || style.value() != CrosshairStyle.CROSS);
    }

    List<Setting<?>> all() {
        return all;
    }

    CrosshairStyle style() {
        return style.value();
    }

    CrosshairAnimation animationType() {
        return animationType.value();
    }

    float width() {
        return width.value();
    }

    float height() {
        return height.value();
    }

    float blobSize() {
        return blobSize.value();
    }

    float blobThickness() {
        return blobThickness.value();
    }

    float outlineThickness() {
        return outlineThickness.value();
    }

    float ringSize() {
        return ringSize.value();
    }

    float ringThickness() {
        return ringThickness.value();
    }

    float ringRoundness() {
        return ringRoundness.value();
    }

    float attackIndent() {
        return attackIndent.value();
    }

    float indent() {
        return indent.value();
    }

    boolean dynamic() {
        return dynamic.value();
    }

    boolean dynamicInvert() {
        return dynamicInvert.value();
    }

    float dynamicRange() {
        return dynamicRange.value();
    }

    float dynamicSpeed() {
        return dynamicSpeed.value();
    }

    float dynamicBackSpeed() {
        return dynamicBackSpeed.value();
    }

    boolean invertColor() {
        return invertColor.value();
    }

    CrosshairColorMode colorMode() {
        return colorMode.value();
    }

    int targetColor() {
        return targetColor.value();
    }

    CrosshairColorCount colorCount() {
        return colorCount.value();
    }

    MultiColor gradientColors() {
        return gradientColors.value();
    }

    CrosshairColorAnimation colorAnimation() {
        return colorAnimation.value();
    }

    float attackSizeMultiplier() {
        return attackSizeMultiplier.value();
    }

    float entityWidthMultiplier() {
        return entityWidthMultiplier.value();
    }

    float entityHeightMultiplier() {
        return entityHeightMultiplier.value();
    }

    float hitStretchMultiplier() {
        return hitStretchMultiplier.value();
    }

    float colorAnimationSpeed() {
        return colorAnimationSpeed.value();
    }

    float hitAnimationSpeed() {
        return hitAnimationSpeed.value();
    }

    boolean enableFill() {
        return enableFill.value();
    }

    float fillMaxAlpha() {
        return fillMaxAlpha.value();
    }
}
