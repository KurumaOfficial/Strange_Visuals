package dev.kuruma.features.client.time;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the Time feature.
 *
 * <p>Mirrors Soup's {@code Time} module: one hour slider at {@code 12.0} in {@code [0, 24]}.</p>
 */
final class TimeSettings {
    private final Setting<Float> time;
    private final List<Setting<?>> all;

    TimeSettings() {
        this.time = Settings.floating("time", 12.0f, 0.0f, 24.0f);
        this.all = List.of(time);
    }

    List<Setting<?>> all() {
        return all;
    }

    float time() {
        return time.value();
    }
}
