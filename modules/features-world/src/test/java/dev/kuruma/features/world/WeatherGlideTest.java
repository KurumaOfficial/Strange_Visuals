package dev.kuruma.features.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.OverrideSlots.VisualWeather;
import org.junit.jupiter.api.Test;

/** The sixth style's smooth weather against the reference's per-tick ease (ADR-0168). */
final class WeatherGlideTest {

    /** The reference: each tick its animation is restarted from where it is, 2 s expo-out. */
    private static double referenceStep(double value, double target, double elapsedMillis) {
        return value + (target - value) * (1.0 - Math.pow(2.0, -10.0 * Math.min(1.0, elapsedMillis / 2000.0)));
    }

    @Test
    void closesTheGapEachTickAsTheReferenceAndSnapsWithinTheGap() {
        WeatherGlide glide = new WeatherGlide();
        glide.seed(0f, 0f);
        glide.step(VisualWeather.THUNDER, 0);
        assertEquals(0f, glide.rain());
        double rain = 0;
        int ticks = 0;
        for (long now = 50; ; now += 50) {
            glide.step(VisualWeather.THUNDER, now);
            rain = referenceStep(rain, 1.0, 50);
            ticks++;
            if (Math.abs(rain - 1.0) <= WeatherGlide.SNAP) {
                assertEquals(1f, glide.rain());
                assertEquals(1f, glide.thunder());
                assertEquals(1f, glide.precipitation());
                break;
            }
            assertEquals((float) rain, glide.rain(), "tick " + ticks);
            assertEquals(glide.rain(), glide.thunder());
            assertEquals(glide.rain(), glide.precipitation());
        }
        // About 1.6 s: the share per tick is 1 - 2^-0.25.
        assertEquals(32, ticks);
        assertFalse(glide.snow());
    }

    @Test
    void snowClearsTheSkyAndKeepsFallingAsSnowWhileItFades() {
        WeatherGlide glide = new WeatherGlide();
        glide.seed(1f, 0f);
        glide.step(VisualWeather.SNOW, 0);
        assertTrue(glide.snow());
        assertEquals(1f, glide.precipitation());
        glide.step(VisualWeather.SNOW, 50);
        assertTrue(glide.rain() < 1f && glide.rain() > 0f);
        assertEquals(1f, glide.precipitation());
        for (long now = 100; now < 3000; now += 50) {
            glide.step(VisualWeather.SNOW, now);
        }
        assertEquals(0f, glide.rain());
        glide.step(VisualWeather.CLEAR, 3000);
        glide.step(VisualWeather.CLEAR, 3050);
        assertTrue(glide.precipitation() > 0f && glide.precipitation() < 1f);
        assertTrue(glide.snow());
        for (long now = 3100; now < 6000; now += 50) {
            glide.step(VisualWeather.CLEAR, now);
        }
        assertEquals(0f, glide.precipitation());
        assertFalse(glide.snow());
        glide.step(VisualWeather.SNOW, 6000);
        assertTrue(glide.snow());
        glide.step(VisualWeather.RAIN, 6050);
        assertFalse(glide.snow());
    }

    @Test
    void startsFromTheGivenWeatherAndForgetsOnReset() {
        WeatherGlide glide = new WeatherGlide();
        assertFalse(glide.seeded());
        glide.seed(0.5f, 0.25f);
        assertTrue(glide.seeded());
        assertEquals(0.5f, glide.rain());
        assertEquals(0.25f, glide.thunder());
        assertEquals(0.5f, glide.precipitation());
        glide.step(VisualWeather.CLEAR, 0);
        assertEquals(0.5f, glide.rain());
        glide.reset();
        assertFalse(glide.seeded());
    }

    @Test
    @SuppressWarnings("unchecked")
    void offersSmoothWeatherOnlyForALocalWeather() {
        TimeFeature feature = new TimeFeature();
        var weather = (dev.kuruma.api.setting.EnumSetting<TimeFeature.WeatherPreset>) feature.setting("weather").orElseThrow();
        var smooth = feature.setting("smoothweather").orElseThrow();
        assertEquals(false, smooth.defaultValue());
        assertFalse(smooth.isVisible());
        weather.set(TimeFeature.WeatherPreset.RAIN);
        assertTrue(smooth.isVisible());
    }
}
