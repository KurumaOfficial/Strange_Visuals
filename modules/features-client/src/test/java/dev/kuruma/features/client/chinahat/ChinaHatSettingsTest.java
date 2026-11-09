package dev.kuruma.features.client.chinahat;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ChinaHatSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        ChinaHatSettings settings = new ChinaHatSettings();

        assertEquals(7, settings.all().size());
        assertEquals(HatColorMode.SYNC, settings.colorMode());
        assertEquals(HatColorCount.QUARTET, settings.colorCount());
        assertEquals(
            new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B),
            settings.colors()
        );
        assertEquals(1.0f, settings.centerAlpha());
        assertEquals(0.4f, settings.edgeAlpha());
        assertTrue(settings.renderOnFriends());
        assertEquals(-0.2f, settings.rotationSpeed());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new ChinaHatSettings().all().stream().map(Setting::id).toList();

        assertEquals(
            List.of(
                "colormode",
                "colorcount",
                "gradientcolors",
                "centeralpha",
                "edgealpha",
                "renderonfriends",
                "rotationspeed"
            ),
            ids
        );
    }

    @Test
    void customColorSettingsFollowColorMode() {
        ChinaHatSettings settings = new ChinaHatSettings();
        Setting<?> mode = setting(settings, "colormode");
        Setting<?> count = setting(settings, "colorcount");
        Setting<?> colors = setting(settings, "gradientcolors");

        assertFalse(count.isVisible());
        assertFalse(colors.isVisible());

        set(mode, HatColorMode.CUSTOM);
        assertTrue(count.isVisible());
        assertTrue(colors.isVisible());

        set(mode, HatColorMode.SYNC);
        assertFalse(count.isVisible());
        assertFalse(colors.isVisible());
    }

    @Test
    void numericRangesMatchSoup() {
        ChinaHatSettings settings = new ChinaHatSettings();

        assertEquals(0.0, setting(settings, "centeralpha").minimum());
        assertEquals(1.0, setting(settings, "centeralpha").maximum());
        assertEquals(0.0, setting(settings, "edgealpha").minimum());
        assertEquals(1.0, setting(settings, "edgealpha").maximum());
        assertEquals(-3.0, setting(settings, "rotationspeed").minimum());
        assertEquals(3.0, setting(settings, "rotationspeed").maximum());
    }

    private static Setting<?> setting(ChinaHatSettings settings, String id) {
        return settings.all().stream()
            .filter(candidate -> candidate.id().equals(id))
            .findFirst()
            .orElseThrow();
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
