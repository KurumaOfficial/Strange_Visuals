package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

final class PotionTrackerFeatureTest {

    private final PotionTrackerFeature.EffectTracker<String> tracker = new PotionTrackerFeature.EffectTracker<>();
    private final Object level = new Object();
    private final Object player = new Object();
    private final List<String> messages = new ArrayList<>();

    @Test
    void reportsOnlyEffectPresenceChanges() {
        sample(Set.of("speed"));
        sample(Set.of("speed", "haste"));
        sample(Set.of("haste", "speed"));
        sample(Set.of("haste"));
        sample(Set.of("haste"));
        assertEquals(List.of("gained haste", "ended speed"), messages);
    }

    @Test
    void doesNotCarryTransitionsAcrossFirstTickDimensionRespawnOrDeath() {
        assertFalse(tracker.hasChanges(level, player, Set.of("speed", "haste", "resistance")));
        Object newLevel = new Object();
        assertFalse(tracker.hasChanges(newLevel, player, Set.of("speed", "haste")));
        assertFalse(tracker.hasChanges(newLevel, new Object(), Set.of()));
        assertFalse(tracker.hasChanges(newLevel, player, Set.of("speed", "haste")));
        tracker.reset();
        assertFalse(tracker.hasChanges(newLevel, player, Set.of()));
        assertTrue(tracker.hasChanges(newLevel, player, Set.of("speed")));
    }

    @Test
    void keepsTrackingWhenAnnouncingIsDisabled() {
        sample(Set.of());
        Set<String> active = Set.of("speed");
        assertTrue(tracker.hasChanges(level, player, active));
        tracker.apply(active, null, null);
        sample(active);
        sample(Set.of());
        assertEquals(List.of("ended speed"), messages);
    }

    @Test
    void startsOffAndOffersIndependentAlerts() {
        var feature = new PotionTrackerFeature();
        assertFalse(feature.enabledByDefault());
        assertEquals(true, feature.setting("gained").orElseThrow().value());
        assertEquals(true, feature.setting("ended").orElseThrow().value());
    }

    private void sample(Set<String> active) {
        if (tracker.hasChanges(level, player, active)) {
            tracker.apply(active, effect -> messages.add("gained " + effect), effect -> messages.add("ended " + effect));
        }
    }
}
