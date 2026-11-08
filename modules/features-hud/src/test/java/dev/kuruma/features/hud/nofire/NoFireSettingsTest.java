package dev.kuruma.features.hud.nofire;

import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NoFireSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        NoFireSettings settings = new NoFireSettings();

        assertEquals(3, settings.all().size());
        assertFalse(settings.hideFire());
        assertEquals(-0.2f, settings.yOffset(), 0.0001f);
        assertEquals(0.5f, settings.fireAlpha(), 0.0001f);
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new NoFireSettings().all().stream().map(Setting::id).toList();

        assertEquals(List.of("hidefire", "yoffset", "firealpha"), ids);
    }

    @Test
    void slidersHideOnlyWhenFireIsHidden() {
        NoFireSettings settings = new NoFireSettings();
        Setting<?> hideFire = settings.all().get(0);
        Setting<?> yOffset = settings.all().get(1);
        Setting<?> fireAlpha = settings.all().get(2);

        assertTrue(yOffset.isVisible());
        assertTrue(fireAlpha.isVisible());

        set(hideFire, true);
        assertFalse(yOffset.isVisible());
        assertFalse(fireAlpha.isVisible());

        set(hideFire, false);
        assertTrue(yOffset.isVisible());
        assertTrue(fireAlpha.isVisible());
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
