package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.AvatarScale.Factors;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import org.junit.jupiter.api.Test;

final class PlayerScalerFeatureTest {

    @Test
    void switchingModesPreservesBothSetsOfScales() {
        var feature = new PlayerScalerFeature();
        var proportional = (BooleanSetting) feature.setting("proportional").orElseThrow();
        var size = number(feature, "size");
        var x = number(feature, "sizex");
        var y = number(feature, "sizey");
        var z = number(feature, "sizez");
        assertEquals(new Factors(0.5f, 0.5f, 0.5f), feature.selectedFactors());

        size.set(0.75f);
        x.set(0.0f);
        y.set(1.35f);
        z.set(4.0f);
        assertEquals(new Factors(0.75f, 0.75f, 0.75f), feature.selectedFactors());
        assertTrue(size.isVisible());
        assertFalse(x.isVisible());

        proportional.set(false);
        assertEquals(new Factors(0.1f, 1.35f, 3.0f), feature.selectedFactors());
        assertFalse(size.isVisible());
        assertTrue(x.isVisible());

        proportional.set(true);
        assertEquals(new Factors(0.75f, 0.75f, 0.75f), feature.selectedFactors());
    }

    private static FloatSetting number(PlayerScalerFeature feature, String id) {
        return (FloatSetting) feature.setting(id).orElseThrow();
    }
}
