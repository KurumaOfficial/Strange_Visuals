package dev.kuruma.features.hud.inventory;

import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InventorySettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        InventorySettings settings = new InventorySettings();

        assertEquals(2, settings.all().size());
        assertTrue(settings.showHeader());
        assertTrue(settings.darkenHeader());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new InventorySettings().all().stream().map(Setting::id).toList();

        assertEquals(List.of("showheader", "darkenheader"), ids);
    }

    @Test
    void darkenHeaderOnlyVisibleWithHeader() {
        InventorySettings settings = new InventorySettings();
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
