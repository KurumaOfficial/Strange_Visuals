package dev.kuruma.features.visuals;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.Settings;

/** A feature-wide base colour. Turning it off restores each variant's own palette. */
final class VisualTint {
    private final BooleanSetting enabled;
    private final ColorSetting color;

    VisualTint(Settings settings) {
        enabled = settings.bool("overridecolor", false);
        color = settings.when(enabled::get).color("maincolor", 0xFF83A6E8);
    }

    boolean active() {
        return enabled.get();
    }

    int apply(int original) {
        return active() ? color.get() : original;
    }
}
