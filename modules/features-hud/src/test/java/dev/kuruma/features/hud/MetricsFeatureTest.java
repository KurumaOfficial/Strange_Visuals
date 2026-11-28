package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.setting.BooleanSetting;
import org.junit.jupiter.api.Test;

class MetricsFeatureTest {

    @Test
    void speedIsTheMeanStepTimesTwenty() {
        assertEquals(0, MetricsFeature.meanSpeed(new double[10], 0));
        double[] steps = {0.2, 0.2, 0.4, 0, 0, 0, 0, 0, 0, 0};
        assertEquals(0.8 / 3 * 20, MetricsFeature.meanSpeed(steps, 3), 1e-9);
        assertEquals(0.8 / 10 * 20, MetricsFeature.meanSpeed(steps, 10), 1e-9);
    }

    @Test
    void defaultsAreTheReadingsTheGameShowsAndNothingElse() {
        var feature = new MetricsFeature();
        for (String id : new String[] {"fps", "ping", "tps", "speed", "serverbrand"}) {
            assertTrue(((BooleanSetting) feature.setting(id).orElseThrow()).get(), id);
        }
        assertFalse(((BooleanSetting) feature.setting("durability").orElseThrow()).get());
        assertFalse(((BooleanSetting) feature.setting("bps").orElseThrow()).get());
        assertEquals("metrics", HudElements.METRICS.id());
        assertFalse(feature.hasContent());
        assertEquals(0, feature.size());
    }
}
