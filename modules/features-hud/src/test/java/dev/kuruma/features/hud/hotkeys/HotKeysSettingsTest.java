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

    @Test
    void keyNamesMatchSoupFormatting() {
        assertEquals("A", HotKeysKeyNames.name(org.lwjgl.glfw.GLFW.GLFW_KEY_A));
        assertEquals("P", HotKeysKeyNames.name(org.lwjgl.glfw.GLFW.GLFW_KEY_P));
        assertEquals("0", HotKeysKeyNames.name(org.lwjgl.glfw.GLFW.GLFW_KEY_0));
        assertEquals("9", HotKeysKeyNames.name(org.lwjgl.glfw.GLFW.GLFW_KEY_9));
        assertEquals("...", HotKeysKeyNames.name(-1));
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
