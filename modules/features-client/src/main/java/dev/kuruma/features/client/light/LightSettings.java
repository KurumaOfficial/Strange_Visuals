package dev.kuruma.features.client.light;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the Light feature.
 *
 * <p>Mirrors Soup's {@code Light} module: custom color disabled and the warm {@code 0xFFD97757}
 * default visible only while the custom color is enabled.</p>
 */
final class LightSettings {
    private final Setting<Boolean> customColor;
    private final Setting<Integer> color;
    private final List<Setting<?>> all;

    LightSettings() {
        this.customColor = Settings.bool("customlightcolor", false);
        this.color = Settings.color("lightcolor", 0xFFD97757)
            .visibleWhen(customColor::value);
        this.all = List.of(customColor, color);
    }

    List<Setting<?>> all() {
        return all;
    }

    boolean customColor() {
        return customColor.value();
    }

    int color() {
        return color.value();
    }
}
