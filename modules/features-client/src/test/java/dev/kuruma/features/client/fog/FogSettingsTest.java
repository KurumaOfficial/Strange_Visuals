package dev.kuruma.features.client.fog;

import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FogSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        FogSettings settings = new FogSettings();

        assertEquals(3, settings.all().size());
        assertEquals(100.0f, settings.distance());
        assertFalse(settings.customColor());
        assertEquals(0xFFD97757, settings.color());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new FogSettings().all().stream().map(Setting::id).toList();

        assertEquals(List.of("fogdistance", "customfogcolor", "fogcolor"), ids);
    }

    @Test
    void distanceMatchesSoupRange() {
        FogSettings settings = new FogSettings();
        Setting<?> distance = settings.all().get(0);

        assertEquals(20.0, distance.minimum());
        assertEquals(200.0, distance.maximum());
    }

    @Test
    void colorIsVisibleOnlyWithCustomColor() {
        FogSettings settings = new FogSettings();
        Setting<?> custom = settings.all().get(1);
        Setting<?> color = settings.all().get(2);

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
