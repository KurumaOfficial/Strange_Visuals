package dev.kuruma.features.client.fog;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the Fog feature.
 *
 * <p>Mirrors Soup's {@code Fog} module: distance {@code 100} in {@code [20, 200]}, custom color
 * disabled and Soup's warm default {@code 0xFFD97757}.</p>
 */
final class FogSettings {
    private final Setting<Float> distance;
    private final Setting<Boolean> customColor;
    private final Setting<Integer> color;
    private final List<Setting<?>> all;

    FogSettings() {
        this.distance = Settings.floating("fogdistance", 100.0f, 20.0f, 200.0f);
        this.customColor = Settings.bool("customfogcolor", false);
        this.color = Settings.color("fogcolor", 0xFFD97757)
            .visibleWhen(customColor::value);
        this.all = List.of(distance, customColor, color);
    }

    List<Setting<?>> all() {
        return all;
    }

    float distance() {
        return distance.value();
    }

    boolean customColor() {
        return customColor.value();
    }

    int color() {
        return color.value();
    }
}
