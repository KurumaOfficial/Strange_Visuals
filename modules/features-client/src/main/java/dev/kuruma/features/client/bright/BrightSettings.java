package dev.kuruma.features.client.bright;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the Bright feature.
 *
 * <p>Mirrors Soup's {@code Bright} module: one brightness slider at {@code 1.0} in
 * {@code [0, 1]}.</p>
 */
final class BrightSettings {
    private final Setting<Float> brightness;
    private final List<Setting<?>> all;

    BrightSettings() {
        this.brightness = Settings.floating("bright", 1.0f, 0.0f, 1.0f);
        this.all = List.of(brightness);
    }

    List<Setting<?>> all() {
        return all;
    }

    float brightness() {
        return brightness.value();
    }
}
