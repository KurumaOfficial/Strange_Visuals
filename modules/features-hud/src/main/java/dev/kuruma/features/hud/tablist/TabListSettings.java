package dev.kuruma.features.hud.tablist;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.Settings;

import java.util.List;

/**
 * Typed settings owned by the TabList feature.
 *
 * <p>Soup's tab list only changes the background of friend rows: Sync returns the fixed
 * {@code 0xAA2ECC71} green, Custom uses the configured color.</p>
 */
final class TabListSettings {
    private final Setting<TabListColorMode> friendColorMode;
    private final Setting<Integer> friendColor;
    private final List<Setting<?>> all;

    TabListSettings() {
        this.friendColorMode = Settings.enumValue(
            "friendcolormode",
            TabListColorMode.class,
            TabListColorMode.SYNC
        );
        this.friendColor = Settings.color("friendcolor", 0xAA2ECC71)
            .visibleWhen(() -> friendColorMode.value() == TabListColorMode.CUSTOM);
        this.all = List.of(friendColorMode, friendColor);
    }

    List<Setting<?>> all() {
        return all;
    }

    TabListColorMode friendColorMode() {
        return friendColorMode.value();
    }

    int friendColor() {
        return friendColor.value();
    }
}
