package dev.kuruma.features.hud.hotbar;

import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HotBarSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        HotBarSettings settings = new HotBarSettings();

        assertEquals(HotBarStatusMode.DEFAULT, settings.statusBarsMode());
        assertFalse(settings.showBinds());
        assertTrue(settings.barsGlow());
        assertTrue(settings.barsText());
        assertFalse(settings.experienceBar());
        assertFalse(settings.barsMode());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new HotBarSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of("statusbarsmode", "showbinds", "barsglow", "barstext", "experiencebar"),
            ids
        );
    }

    @Test
    void barsSettingsAreOnlyVisibleInBarsMode() {
        HotBarSettings settings = new HotBarSettings();
        Setting<?> mode = settings.all().get(0);
        Setting<?> glow = settings.all().get(2);
        Setting<?> text = settings.all().get(3);
        Setting<?> experience = settings.all().get(4);

        assertFalse(glow.isVisible());
        assertFalse(text.isVisible());
        assertFalse(experience.isVisible());

        set(mode, HotBarStatusMode.BARS);
        assertTrue(settings.barsMode());
        assertTrue(glow.isVisible());
        assertTrue(text.isVisible());
        assertTrue(experience.isVisible());
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
