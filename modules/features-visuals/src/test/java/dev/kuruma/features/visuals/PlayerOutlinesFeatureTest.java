package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.api.client.PlayerOutlines.Look;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import org.junit.jupiter.api.Test;

final class PlayerOutlinesFeatureTest {

    @Test
    void captureUsesTheCurrentBoundedOutlineSettings() {
        var feature = new PlayerOutlinesFeature();
        assertEquals(new Look(0xFFFFFFFF, 1.0f, 2.2f, 1.1f), feature.look());
        ((ColorSetting) feature.setting("color").orElseThrow()).set(0xA0EE7744);
        ((FloatSetting) feature.setting("radius").orElseThrow()).set(30.0f);
        ((FloatSetting) feature.setting("sharpness").orElseThrow()).set(-1.0f);
        assertEquals(new Look(0xA0EE7744, 5.0f, 2.2f, 0.0f), feature.look());
    }
}
