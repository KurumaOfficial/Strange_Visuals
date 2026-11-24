package dev.kuruma.features.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.VisualWeather;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

final class Style5TimePresetsTest {

    @Test
    void glyphsStartOffWithTheReferenceRanges() {
        var feature = new TimeFeature();
        var group = (GroupSetting) feature.setting("glyphs").orElseThrow();
        assertTrue(group.hasToggle());
        assertFalse(group.get());
        var volume = (IntSetting) feature.setting("glyphsvolume").orElseThrow();
        assertEquals(120, volume.get());
        assertEquals(20, volume.min());
        assertEquals(400, volume.max());
        var width = (FloatSetting) feature.setting("glyphsthickness").orElseThrow();
        assertEquals(2.5f, width.get());
        assertEquals(8f, width.max());
        var speed = (FloatSetting) feature.setting("glyphsspeed").orElseThrow();
        assertEquals(1f, speed.get());
        assertEquals(0.1f, speed.min());
        assertEquals(0xFF5FDA8B, ((ColorSetting) feature.setting("glyphscolor").orElseThrow()).get());
    }

    @Test
    void usesTheFourReferenceTimesThroughTheExistingOverride() {
        var feature = new TimeFeature();
        var overrides = new FakeOverrides();
        var services = new TestServices();
        services.put(Overrides.class, overrides);
        Setting<TimeFeature.Preset> preset = setting(feature, "preset");
        assertEquals(TimeFeature.Preset.HOURS, preset.defaultValue());
        assertFalse(feature.enabledByDefault());
        feature.onEnable(services);

        assertTicks(23_000L, TimeFeature.Preset.SUNRISE, preset, overrides);
        assertTicks(1_000L, TimeFeature.Preset.DAY, preset, overrides);
        assertTicks(13_000L, TimeFeature.Preset.STYLE5_SUNSET, preset, overrides);
        assertTicks(14_000L, TimeFeature.Preset.STYLE5_NIGHT, preset, overrides);

        feature.onDisable(services);
        assertNull(overrides.get(OverrideSlots.DAY_TIME));
        preset.set(TimeFeature.Preset.STYLE5_SUNSET);
        assertNull(overrides.get(OverrideSlots.DAY_TIME));
        feature.onEnable(services);
        assertEquals(13_000L, overrides.get(OverrideSlots.DAY_TIME));
    }

    @Test
    void keepsTheOldModesAndTheirSavedValues() {
        var feature = new TimeFeature();
        var overrides = new FakeOverrides();
        var services = new TestServices();
        services.put(Overrides.class, overrides);
        Setting<TimeFeature.Preset> preset = setting(feature, "preset");
        Setting<Float> hours = setting(feature, "time");
        Setting<Integer> exactTicks = setting(feature, "style4ticks");
        hours.set(7.5f);
        exactTicks.set(6_007);
        feature.onEnable(services);

        assertTicks(14_000L, TimeFeature.Preset.STYLE5_NIGHT, preset, overrides);
        assertFalse(hours.isVisible());
        assertFalse(exactTicks.isVisible());
        assertTicks(12_000L, TimeFeature.Preset.SUNSET, preset, overrides);
        assertTicks(18_000L, TimeFeature.Preset.NIGHT, preset, overrides);
        assertTicks(13_000L, TimeFeature.Preset.MIDNIGHT, preset, overrides);
        assertTicks(7_000L, TimeFeature.Preset.HOURS, preset, overrides);
        assertTrue(hours.isVisible());
        assertTicks(6_007L, TimeFeature.Preset.STYLE4, preset, overrides);
        assertTrue(exactTicks.isVisible());
    }

    @Test
    void setsVisualRainAndClearIndependentlyOfTimeAndRestoresServerWeather() {
        var feature = new TimeFeature();
        var overrides = new FakeOverrides();
        var services = new TestServices();
        services.put(Overrides.class, overrides);
        Setting<TimeFeature.WeatherPreset> weather = setting(feature, "weather");
        Setting<TimeFeature.Preset> time = setting(feature, "preset");

        assertEquals(TimeFeature.WeatherPreset.SERVER, weather.value());
        feature.onEnable(services);
        assertNull(overrides.get(OverrideSlots.VISUAL_WEATHER));
        assertTicks(14_000L, TimeFeature.Preset.STYLE5_NIGHT, time, overrides);

        weather.set(TimeFeature.WeatherPreset.CLEAR);
        assertEquals(VisualWeather.CLEAR, overrides.get(OverrideSlots.VISUAL_WEATHER));
        assertEquals(0f, overrides.get(OverrideSlots.VISUAL_WEATHER).rain());
        assertEquals(0f, overrides.get(OverrideSlots.VISUAL_WEATHER).thunder());
        weather.set(TimeFeature.WeatherPreset.RAIN);
        assertEquals(1f, overrides.get(OverrideSlots.VISUAL_WEATHER).rain());
        assertEquals(0f, overrides.get(OverrideSlots.VISUAL_WEATHER).thunder());
        assertEquals(14_000L, overrides.get(OverrideSlots.DAY_TIME));
        assertTicks(1_000L, TimeFeature.Preset.DAY, time, overrides);
        assertEquals(VisualWeather.RAIN, overrides.get(OverrideSlots.VISUAL_WEATHER));

        weather.set(TimeFeature.WeatherPreset.SERVER);
        assertNull(overrides.get(OverrideSlots.VISUAL_WEATHER));
        assertEquals(1_000L, overrides.get(OverrideSlots.DAY_TIME));
        weather.set(TimeFeature.WeatherPreset.RAIN);
        feature.onDisable(services);
        assertNull(overrides.get(OverrideSlots.VISUAL_WEATHER));
        weather.set(TimeFeature.WeatherPreset.CLEAR);
        assertNull(overrides.get(OverrideSlots.VISUAL_WEATHER));
        feature.onEnable(services);
        assertEquals(VisualWeather.CLEAR, overrides.get(OverrideSlots.VISUAL_WEATHER));
    }

    private static void assertTicks(long expected, TimeFeature.Preset selected, Setting<TimeFeature.Preset> setting,
                                    Overrides overrides) {
        setting.set(selected);
        assertEquals(expected, overrides.get(OverrideSlots.DAY_TIME));
    }

    @SuppressWarnings("unchecked")
    private static <T> Setting<T> setting(TimeFeature feature, String id) {
        return (Setting<T>) feature.setting(id).orElseThrow();
    }
}
