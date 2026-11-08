package dev.kuruma.features.hud.icons;

import dev.kuruma.api.feature.FeatureCategory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class IconsFeatureTest {
    @Test
    void exposesSharedIconSettings() {
        IconStyle style = new IconStyle();
        IconsFeature feature = new IconsFeature(style);

        assertFalse(feature.isEnabledByDefault());
        assertEquals("icons", feature.id());
        assertEquals(FeatureCategory.HUD, feature.category());
        assertEquals(3, feature.settings().size());
        assertEquals(style.all(), feature.settings());
    }
}
