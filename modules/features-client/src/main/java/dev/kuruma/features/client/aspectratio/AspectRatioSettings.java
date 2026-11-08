package dev.kuruma.features.client.aspectratio;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the AspectRatio feature.
 *
 * <p>Mirrors Soup's {@code AspectRatio} module: presets disabled, {@code 16:9} selected and a
 * custom factor of {@code 1.0} in {@code [0.5, 1.5]}.</p>
 */
final class AspectRatioSettings {
    private final Setting<Boolean> usePreset;
    private final Setting<AspectPreset> preset;
    private final Setting<Float> factor;
    private final List<Setting<?>> all;

    AspectRatioSettings() {
        this.usePreset = Settings.bool("usepreset", false);
        this.preset = Settings.enumValue("preset", AspectPreset.class, AspectPreset.RATIO_16_9)
            .visibleWhen(usePreset::value);
        this.factor = Settings.floating("factor", 1.0f, 0.5f, 1.5f)
            .visibleWhen(() -> !usePreset.value());
        this.all = List.of(usePreset, preset, factor);
    }

    List<Setting<?>> all() {
        return all;
    }

    boolean usePreset() {
        return usePreset.value();
    }

    AspectPreset preset() {
        return preset.value();
    }

    float factor() {
        return factor.value();
    }
}
