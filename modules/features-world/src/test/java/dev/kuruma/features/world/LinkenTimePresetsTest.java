package dev.kuruma.features.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

final class LinkenTimePresetsTest {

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
        assertTicks(13_000L, TimeFeature.Preset.LINKEN_SUNSET, preset, overrides);
        assertTicks(14_000L, TimeFeature.Preset.LINKEN_NIGHT, preset, overrides);

        feature.onDisable(services);
        assertNull(overrides.get(OverrideSlots.DAY_TIME));
        preset.set(TimeFeature.Preset.LINKEN_SUNSET);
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
        Setting<Integer> exactTicks = setting(feature, "systemticks");
        hours.set(7.5f);
        exactTicks.set(6_007);
        feature.onEnable(services);

        assertTicks(14_000L, TimeFeature.Preset.LINKEN_NIGHT, preset, overrides);
        assertFalse(hours.isVisible());
        assertFalse(exactTicks.isVisible());
        assertTicks(12_000L, TimeFeature.Preset.SUNSET, preset, overrides);
        assertTicks(18_000L, TimeFeature.Preset.NIGHT, preset, overrides);
        assertTicks(13_000L, TimeFeature.Preset.MIDNIGHT, preset, overrides);
        assertTicks(7_000L, TimeFeature.Preset.HOURS, preset, overrides);
        assertTrue(hours.isVisible());
        assertTicks(6_007L, TimeFeature.Preset.SYSTEM, preset, overrides);
        assertTrue(exactTicks.isVisible());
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
