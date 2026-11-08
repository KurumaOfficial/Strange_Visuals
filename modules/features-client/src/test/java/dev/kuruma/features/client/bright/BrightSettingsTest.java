package dev.kuruma.features.client.bright;

import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BrightSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        BrightSettings settings = new BrightSettings();

        assertEquals(1, settings.all().size());
        assertEquals(1.0f, settings.brightness());
    }

    @Test
    void settingIdAndRangeMatchSoup() {
        BrightSettings settings = new BrightSettings();
        Setting<?> brightness = settings.all().get(0);

        assertEquals("bright", brightness.id());
        assertEquals(0.0, brightness.minimum());
        assertEquals(1.0, brightness.maximum());
    }

    @Test
    void settingListIsStable() {
        BrightSettings settings = new BrightSettings();

        assertEquals(List.of("bright"), settings.all().stream().map(Setting::id).toList());
    }
}
