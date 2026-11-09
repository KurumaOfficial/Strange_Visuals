package dev.kuruma.features.client.chinahat;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the ChinaHat feature.
 *
 * <p>Mirrors Soup's {@code ChinaHat} module: Sync color, Quartet palette, center alpha {@code 1.0},
 * edge alpha {@code 0.4}, hats on friends enabled and rotation speed {@code -0.2} in
 * {@code [-3, 3]}.</p>
 */
final class ChinaHatSettings {
    private final Setting<HatColorMode> colorMode;
    private final Setting<HatColorCount> colorCount;
    private final Setting<MultiColor> colors;
    private final Setting<Float> centerAlpha;
    private final Setting<Float> edgeAlpha;
    private final Setting<Boolean> renderOnFriends;
    private final Setting<Float> rotationSpeed;
    private final List<Setting<?>> all;

    ChinaHatSettings() {
        this.colorMode = Settings.enumValue("colormode", HatColorMode.class, HatColorMode.SYNC);
        this.colorCount = Settings.enumValue(
            "colorcount",
            HatColorCount.class,
            HatColorCount.QUARTET
        ).visibleWhen(() -> colorMode.value() == HatColorMode.CUSTOM);
        this.colors = Settings.multiColor(
            "gradientcolors",
            0xFFE91E63,
            0xFF3574F0,
            0xFF9B59B6,
            0xFFF9C12B
        ).visibleWhen(() -> colorMode.value() == HatColorMode.CUSTOM);
        this.centerAlpha = Settings.floating("centeralpha", 1.0f, 0.0f, 1.0f);
        this.edgeAlpha = Settings.floating("edgealpha", 0.4f, 0.0f, 1.0f);
        this.renderOnFriends = Settings.bool("renderonfriends", true);
        this.rotationSpeed = Settings.floating("rotationspeed", -0.2f, -3.0f, 3.0f);
        this.all = List.of(
            colorMode,
            colorCount,
            colors,
            centerAlpha,
            edgeAlpha,
            renderOnFriends,
            rotationSpeed
        );
    }

    List<Setting<?>> all() {
        return all;
    }

    HatColorMode colorMode() {
        return colorMode.value();
    }

    HatColorCount colorCount() {
        return colorCount.value();
    }

    MultiColor colors() {
        return colors.value();
    }

    float centerAlpha() {
        return centerAlpha.value();
    }

    float edgeAlpha() {
        return edgeAlpha.value();
    }

    boolean renderOnFriends() {
        return renderOnFriends.value();
    }

    float rotationSpeed() {
        return rotationSpeed.value();
    }
}
