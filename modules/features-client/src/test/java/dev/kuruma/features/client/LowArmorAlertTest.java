package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

final class LowArmorAlertTest {

    @Test
    void warnsAtTheRoundedThreshold() {
        LowArmorAlert watch = new LowArmorAlert();
        assertEquals(-1, watch.observe("helmet", "Helmet", 101, 49, 50, false, 15, 0));
        assertEquals(50, watch.observe("helmet", "Helmet", 101, 50, 50, false, 15, 1));
        assertEquals(0, watch.observe("shield", "Shield", 101, 101, 50, false, 15, 2));
    }

    @Test
    void repeatsAtTheIntervalBoundaryAndKeepsSlotsIndependent() {
        LowArmorAlert helmet = new LowArmorAlert();
        LowArmorAlert boots = new LowArmorAlert();
        assertEquals(50, helmet.observe("helmet", "Helmet", 100, 50, 50, false, 15, 0));
        assertEquals(40, boots.observe("boots", "Boots", 100, 60, 50, false, 15, 10));
        assertEquals(-1, helmet.observe("helmet", "Helmet", 100, 55, 50, false, 15, 14));
        assertEquals(45, helmet.observe("helmet", "Helmet", 100, 55, 50, false, 15, 15));
        assertEquals(-1, boots.observe("boots", "Boots", 100, 62, 50, false, 15, 15));
    }

    @Test
    void theSameNamedItemWarnsOnceUntilItsIdentityChanges() {
        LowArmorAlert watch = new LowArmorAlert();
        assertEquals(50, watch.observe("helmet", "Helmet", 100, 50, 50, true, 15, 0));
        assertEquals(-1, watch.observe("helmet", "Helmet", 100, 70, 50, true, 15, 100));
        assertEquals(30, watch.observe("helmet", "Named Helmet", 100, 70, 50, true, 15, 100));
        assertEquals(40, watch.observe("helmet", "Named Helmet", 200, 120, 50, true, 15, 100));
    }

    @Test
    void ignoresZeroMaximumAndAllowsWarningsForANewLocalPlayer() {
        LowArmorAlert watch = new LowArmorAlert();
        assertEquals(-1, watch.observe("helmet", "Helmet", 0, 0, 50, true, 15, 0));
        assertEquals(50, watch.observe("helmet", "Helmet", 100, 50, 50, true, 15, 0));
        watch.reset();
        assertEquals(50, watch.observe("helmet", "Helmet", 100, 50, 50, true, 15, 1));
    }
}
