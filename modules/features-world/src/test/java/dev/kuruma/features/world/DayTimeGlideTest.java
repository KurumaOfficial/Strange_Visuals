package dev.kuruma.features.world;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.api.client.OverrideSlots.VisualWeather;
import org.junit.jupiter.api.Test;

/** The sixth style's time change and weather against the reference. */
final class DayTimeGlideTest {

    @Test
    void eachTickClosesAShareOfTheGapAndSnapsWithinATick() {
        DayTimeGlide glide = new DayTimeGlide();
        assertEquals(0L, glide.step(1000, 0, 0));
        double share = DayTimeGlide.easeOutExpo(50 / 2000.0);
        double first = 1000 * share;
        assertEquals((long) first, glide.step(1000, 0, 50));
        double second = first + (1000 - first) * share;
        assertEquals((long) second, glide.step(1000, 0, 100));
        DayTimeGlide close = new DayTimeGlide();
        assertEquals(1000L, close.step(1000, 999, 0));
    }

    @Test
    void thePresetsAndWeathersFollowTheReference() {
        assertEquals(12_500L, presetTicks(TimeFeature.Preset.STYLE6_SUNSET));
        assertEquals(22_000L, presetTicks(TimeFeature.Preset.STYLE6_MIDNIGHT));
        assertEquals(1.0f, VisualWeather.THUNDER.thunder());
        assertEquals(0.0f, VisualWeather.SNOW.rain());
        assertEquals(1.0f, VisualWeather.SNOW.precipitation());
        assertEquals(true, VisualWeather.SNOW.snow());
        assertEquals(1.0f, VisualWeather.RAIN.precipitation());
    }

    private static long presetTicks(TimeFeature.Preset preset) {
        var feature = new TimeFeature();
        @SuppressWarnings("unchecked")
        var setting = (dev.kuruma.api.setting.EnumSetting<TimeFeature.Preset>) feature.setting("preset").orElseThrow();
        setting.set(preset);
        var overrides = new FakeOverrides();
        var services = new TestServices();
        services.put(dev.kuruma.api.client.Overrides.class, overrides);
        feature.onEnable(services);
        return overrides.get(dev.kuruma.api.client.OverrideSlots.DAY_TIME);
    }
}
