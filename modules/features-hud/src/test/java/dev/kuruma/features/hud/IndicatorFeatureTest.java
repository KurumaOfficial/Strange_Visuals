package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import dev.kuruma.api.hud.HudElements;
import org.junit.jupiter.api.Test;

class IndicatorFeatureTest {

    @Test
    void timeIsWrittenAsMinutesAndSeconds() {
        assertEquals("0:00", IndicatorFeature.clock(0));
        assertEquals("0:01", IndicatorFeature.clock(1));
        assertEquals("0:30", IndicatorFeature.clock(600));
        assertEquals("1:05", IndicatorFeature.clock(1300));
        assertEquals("∞", IndicatorFeature.clock(-1));
    }

    @Test
    void theBarIsTheShareOfTheLongestLengthSeen() {
        assertEquals(1, IndicatorFeature.share(100, 0), 1e-6);
        assertEquals(0.25f, IndicatorFeature.share(50, 200), 1e-6);
        assertEquals(1, IndicatorFeature.share(300, 200), 1e-6);
        assertEquals(1, IndicatorFeature.share(-1, 200), 1e-6);
    }

    @Test
    void startsEmpty() {
        var feature = new IndicatorFeature();
        assertFalse(feature.hasContent());
        assertEquals("indicator", HudElements.INDICATOR.id());
    }
}
