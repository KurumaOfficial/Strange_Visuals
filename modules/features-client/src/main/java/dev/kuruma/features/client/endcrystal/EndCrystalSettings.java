package dev.kuruma.features.client.endcrystal;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the EndCrystal feature.
 *
 * <p>Mirrors Soup's {@code EndCrystal} module: Sync color, Solo palette with Soup's four presets,
 * Wave animation, all model parts visible, size {@code 2.0}, and the default break animation.</p>
 */
final class EndCrystalSettings {
    private static final List<CrystalPart> PARTS = List.of(CrystalPart.values());

    private final Setting<CrystalColorMode> colorMode;
    private final Setting<CrystalColorCount> customColorsCount;
    private final Setting<MultiColor> customColors;
    private final Setting<CrystalColorAnimation> colorAnimation;
    private final Setting<MultiSelect<CrystalPart>> modelParts;
    private final Setting<Float> yOffset;
    private final Setting<Float> size;
    private final Setting<Float> animationSpeed;
    private final Setting<Float> breakDuration;
    private final Setting<Float> breakScaleMultiplier;
    private final List<Setting<?>> all;

    EndCrystalSettings() {
        this.colorMode = Settings.enumValue(
            "colormode",
            CrystalColorMode.class,
            CrystalColorMode.SYNC
        );
        this.customColorsCount = Settings.enumValue(
            "colorcount",
            CrystalColorCount.class,
            CrystalColorCount.SOLO
        ).visibleWhen(() -> colorMode.value() == CrystalColorMode.CUSTOM);
        this.customColors = Settings.multiColor(
            "gradientcolors",
            0xFFE91E63,
            0xFF3574F0,
            0xFF9B59B6,
            0xFFF9C12B
        ).visibleWhen(() -> colorMode.value() == CrystalColorMode.CUSTOM);
        this.colorAnimation = Settings.enumValue(
            "coloranimation",
            CrystalColorAnimation.class,
            CrystalColorAnimation.WAVE
        ).visibleWhen(() -> colorMode.value() == CrystalColorMode.CUSTOM);
        this.modelParts = Settings.multiSelect(
            "modelparts",
            CrystalPart.class,
            PARTS,
            PARTS
        );
        this.yOffset = Settings.floating("yoffset", 0.0f, -2.0f, 2.0f);
        this.size = Settings.floating("size", 2.0f, 0.5f, 3.0f);
        this.animationSpeed = Settings.floating("animationspeed", 1.0f, 0.1f, 3.0f);
        this.breakDuration = Settings.floating("breakduration", 1.0f, 0.1f, 3.0f);
        this.breakScaleMultiplier = Settings.floating(
            "breakscalemultiplier",
            0.5f,
            0.0f,
            2.0f
        );
        this.all = List.of(
            colorMode,
            customColorsCount,
            customColors,
            colorAnimation,
            modelParts,
            yOffset,
            size,
            animationSpeed,
            breakDuration,
            breakScaleMultiplier
        );
    }

    List<Setting<?>> all() {
        return all;
    }

    CrystalColorMode colorMode() {
        return colorMode.value();
    }

    CrystalColorCount customColorsCount() {
        return customColorsCount.value();
    }

    MultiColor customColors() {
        return customColors.value();
    }

    CrystalColorAnimation colorAnimation() {
        return colorAnimation.value();
    }

    boolean partVisible(CrystalPart part) {
        return modelParts.value().contains(part);
    }

    boolean vertexMode() {
        return colorMode.value() == CrystalColorMode.CUSTOM
            && colorAnimation.value() == CrystalColorAnimation.VERTEX;
    }

    float yOffset() {
        return yOffset.value();
    }

    float size() {
        return size.value();
    }

    float animationSpeed() {
        return animationSpeed.value();
    }

    float breakDuration() {
        return breakDuration.value();
    }

    float breakScaleMultiplier() {
        return breakScaleMultiplier.value();
    }
}
