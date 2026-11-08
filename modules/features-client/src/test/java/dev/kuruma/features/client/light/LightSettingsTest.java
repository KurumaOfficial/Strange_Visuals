package dev.kuruma.features.client.light;

import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LightSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        LightSettings settings = new LightSettings();

        assertEquals(2, settings.all().size());
        assertFalse(settings.customColor());
        assertEquals(0xFFD97757, settings.color());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new LightSettings().all().stream().map(Setting::id).toList();

        assertEquals(List.of("customlightcolor", "lightcolor"), ids);
    }

    @Test
    void colorIsVisibleOnlyWithCustomColor() {
        LightSettings settings = new LightSettings();
        Setting<?> custom = settings.all().get(0);
        Setting<?> color = settings.all().get(1);

        assertFalse(color.isVisible());
        set(custom, true);
        assertTrue(color.isVisible());
        set(custom, false);
        assertFalse(color.isVisible());
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
