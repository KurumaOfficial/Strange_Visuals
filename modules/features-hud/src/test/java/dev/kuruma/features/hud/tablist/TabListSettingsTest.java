package dev.kuruma.features.hud.tablist;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.SettingType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TabListSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        TabListSettings settings = new TabListSettings();

        assertEquals(2, settings.all().size());
        assertEquals(TabListColorMode.SYNC, settings.friendColorMode());
        assertEquals(0xAA2ECC71, settings.friendColor());
        assertFalse(friendColor(settings).isVisible());
    }

    @Test
    void settingIdsMatchSoupNames() {
        assertEquals(
            List.of("friendcolormode", "friendcolor"),
            new TabListSettings().all().stream().map(Setting::id).toList()
        );
    }

    @Test
    void customModeRevealsTheColor() {
        TabListSettings settings = new TabListSettings();
        set(settings.all().get(0), TabListColorMode.CUSTOM);

        assertTrue(friendColor(settings).isVisible());
        assertEquals(SettingType.ENUM, settings.all().get(0).type());
        assertEquals(SettingType.COLOR, friendColor(settings).type());
    }

    @Test
    void enumPoolMatchesSoup() {
        assertEquals(2, TabListColorMode.values().length);
    }

    private static Setting<?> friendColor(TabListSettings settings) {
        return settings.all().get(1);
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
