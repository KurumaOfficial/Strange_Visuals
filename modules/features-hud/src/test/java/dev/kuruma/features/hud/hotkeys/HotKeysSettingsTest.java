package dev.kuruma.features.hud.hotkeys;

import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HotKeysSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        HotKeysSettings settings = new HotKeysSettings();

        assertEquals(3, settings.all().size());
        assertEquals(HotKeysMode.ALL, settings.mode());
        assertTrue(settings.showHeader());
        assertTrue(settings.darkenHeader());
        assertEquals(
            List.of("mode", "showheader", "darkenheader"),
            settings.all().stream().map(Setting::id).toList()
        );
    }

    @Test
    void darkenHeaderFollowsShowHeader() {
        HotKeysSettings settings = new HotKeysSettings();
        Setting<?> showHeader = setting(settings, "showheader");
        Setting<?> darkenHeader = setting(settings, "darkenheader");

        assertTrue(darkenHeader.isVisible());
        set(showHeader, false);
        assertFalse(darkenHeader.isVisible());
    }

    private static Setting<?> setting(HotKeysSettings settings, String id) {
        return settings.all()
            .stream()
            .filter(candidate -> candidate.id().equals(id))
            .findFirst()
            .orElseThrow();
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
