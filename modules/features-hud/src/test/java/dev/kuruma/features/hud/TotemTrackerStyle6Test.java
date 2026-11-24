package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The sixth style's totem tracker: pops told only within five seconds of one's own attack. */
final class TotemTrackerStyle6Test {

    @Test
    void onlyARecentAttackMakesAPopWorthTelling() {
        assertFalse(TotemPopFeature.tracked(null, 10_000));
        assertTrue(TotemPopFeature.tracked(5_000L, 10_000));
        assertFalse(TotemPopFeature.tracked(4_999L, 10_000));
        TotemPopFeature feature = new TotemPopFeature();
        assertEquals(TotemPopFeature.MessageStyle.COUNTER, feature.setting("messagestyle").orElseThrow().value());
    }
}
