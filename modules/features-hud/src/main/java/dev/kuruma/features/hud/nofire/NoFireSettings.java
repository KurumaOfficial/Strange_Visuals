package dev.kuruma.features.hud.nofire;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the NoFire feature.
 *
 * <p>Identifiers and defaults mirror Soup's {@code NoFire} module: fire visible with a {@code -0.2}
 * vertical offset and {@code 0.5} alpha; the offset and alpha sliders hide when fire is fully
 * hidden.</p>
 */
final class NoFireSettings {
    private final Setting<Boolean> hideFire;
    private final Setting<Float> yOffset;
    private final Setting<Float> fireAlpha;
    private final List<Setting<?>> all;

    NoFireSettings() {
        this.hideFire = Settings.bool("hidefire", false);
        this.yOffset = Settings.floating("yoffset", -0.2f, -0.5f, 0.0f)
            .visibleWhen(() -> !hideFire.value());
        this.fireAlpha = Settings.floating("firealpha", 0.5f, 0.0f, 1.0f)
            .visibleWhen(() -> !hideFire.value());
        this.all = List.of(hideFire, yOffset, fireAlpha);
    }

    List<Setting<?>> all() {
        return all;
    }

    boolean hideFire() {
        return hideFire.value();
    }

    float yOffset() {
        return yOffset.value();
    }

    float fireAlpha() {
        return fireAlpha.value();
    }
}
