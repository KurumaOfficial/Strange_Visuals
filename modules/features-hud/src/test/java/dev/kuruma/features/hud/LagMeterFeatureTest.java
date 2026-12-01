package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.setting.BooleanSetting;
import org.junit.jupiter.api.Test;

class LagMeterFeatureTest {

    @Test
    void aSilenceBeyondTheThresholdIsALag() {
        assertFalse(LagMeterFeature.isLag(1999, 2.0f));
        assertFalse(LagMeterFeature.isLag(2000, 2.0f));
        assertTrue(LagMeterFeature.isLag(2001, 2.0f));
    }

    @Test
    void quietByDefaultAndOnSinglePlayerWorlds() {
        var feature = new LagMeterFeature();
        assertFalse(((BooleanSetting) feature.setting("singleplayer").orElseThrow()).get());
        assertFalse(feature.hasContent());
        assertEquals("lagmeter", HudElements.LAG_METER.id());
        assertEquals("welcomer", HudElements.WELCOMER.id());
    }
}
