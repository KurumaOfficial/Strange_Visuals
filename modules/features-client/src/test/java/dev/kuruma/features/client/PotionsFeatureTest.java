package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** The time the potions element shows must be readable and exact. */
class PotionsFeatureTest {

    @Test
    void secondsAndMinutesArePadded() {
        assertEquals("0:00", PotionsFeature.format(0));
        assertEquals("0:01", PotionsFeature.format(20));
        assertEquals("0:09", PotionsFeature.format(199));
        assertEquals("1:00", PotionsFeature.format(1200));
        assertEquals("2:05", PotionsFeature.format(2500));
    }

    @Test
    void anEffectThatOutlivesAnHourShowsHours() {
        assertEquals("1:00:00", PotionsFeature.format(72_000));
        assertEquals("1:05:07", PotionsFeature.format(78_140));
        assertEquals("10:00:00", PotionsFeature.format(720_000));
    }

    @Test
    void aNegativeDurationShowsZero() {
        assertEquals("0:00", PotionsFeature.format(-40));
    }
}
