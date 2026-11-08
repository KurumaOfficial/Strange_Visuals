package dev.kuruma.features.client.hitboxes;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the Hitboxes feature.
 *
 * <p>Mirrors Soup's {@code Hitboxes} module: {@code Both} render mode, eyes line disabled,
 * {@code Sync} colors, white custom color and Soup's green friend color.</p>
 */
final class HitboxesSettings {
    private final Setting<HitboxRenderMode> renderMode;
    private final Setting<Boolean> eyesLine;
    private final Setting<HitboxColorMode> colorMode;
    private final Setting<Integer> color;
    private final Setting<Integer> friendColor;
    private final List<Setting<?>> all;

    HitboxesSettings() {
        this.renderMode = Settings.enumValue(
            "rendermode",
            HitboxRenderMode.class,
            HitboxRenderMode.BOTH
        );
        this.eyesLine = Settings.bool("eyesline", false);
        this.colorMode = Settings.enumValue(
            "colormode",
            HitboxColorMode.class,
            HitboxColorMode.SYNC
        );
        this.color = Settings.color("color", 0xFFFFFFFF)
            .visibleWhen(() -> colorMode.value() == HitboxColorMode.CUSTOM);
        this.friendColor = Settings.color("friendcolor", 0xFF00FF00)
            .visibleWhen(() -> colorMode.value() == HitboxColorMode.CUSTOM);
        this.all = List.of(renderMode, eyesLine, colorMode, color, friendColor);
    }

    List<Setting<?>> all() {
        return all;
    }

    HitboxRenderMode renderMode() {
        return renderMode.value();
    }

    boolean eyesLine() {
        return eyesLine.value();
    }

    HitboxColorMode colorMode() {
        return colorMode.value();
    }

    int color() {
        return color.value();
    }

    int friendColor() {
        return friendColor.value();
    }
}
