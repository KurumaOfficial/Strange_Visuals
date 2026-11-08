package dev.kuruma.features.hud.potions;

import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PotionsSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        PotionsSettings settings = new PotionsSettings();

        assertEquals(4, settings.all().size());
        assertTrue(settings.showHeader());
        assertTrue(settings.darkenHeader());
        assertFalse(settings.romanNumerals());
        assertTrue(settings.coloredEffects());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new PotionsSettings().all().stream().map(Setting::id).toList();

        assertEquals(List.of("showheader", "darkenheader", "romannumerals", "coloredeffects"), ids);
    }

    @Test
    void darkenHeaderOnlyVisibleWithHeader() {
        PotionsSettings settings = new PotionsSettings();
        Setting<?> showHeader = settings.all().get(0);
        Setting<?> darkenHeader = settings.all().get(1);

        assertTrue(darkenHeader.isVisible());

        set(showHeader, false);
        assertFalse(darkenHeader.isVisible());

        set(showHeader, true);
        assertTrue(darkenHeader.isVisible());
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
