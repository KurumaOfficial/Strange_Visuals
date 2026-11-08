package dev.kuruma.features.client.time;

import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TimeSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        TimeSettings settings = new TimeSettings();

        assertEquals(1, settings.all().size());
        assertEquals(12.0f, settings.time());
    }

    @Test
    void settingIdAndRangeMatchSoup() {
        TimeSettings settings = new TimeSettings();
        Setting<?> time = settings.all().get(0);

        assertEquals("time", time.id());
        assertEquals(0.0, time.minimum());
        assertEquals(24.0, time.maximum());
    }

    @Test
    void settingListIsStable() {
        TimeSettings settings = new TimeSettings();

        assertEquals(List.of("time"), settings.all().stream().map(Setting::id).toList());
    }
}
