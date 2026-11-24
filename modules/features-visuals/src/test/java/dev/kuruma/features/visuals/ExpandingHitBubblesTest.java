package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import org.junit.jupiter.api.Test;

/** The sixth style's hit bubble against the reference's growth, fade, roll and settings. */
final class ExpandingHitBubblesTest {

    @Test
    void aBubbleGrowsToTwoBlocksOverOneAndAHalfSecondsWhileFading() {
        assertEquals(0.0f, ExpandingHitBubbles.size(0));
        assertEquals(1.0f, ExpandingHitBubbles.size(750), 1e-6f);
        assertEquals(2.0f, ExpandingHitBubbles.size(1500), 1e-6f);
        assertEquals(0.8f, ExpandingHitBubbles.alpha(0), 1e-6f);
        assertEquals(0.4f, ExpandingHitBubbles.alpha(750), 1e-6f);
        assertEquals(0.0f, ExpandingHitBubbles.alpha(1500), 1e-6f);
        assertEquals(-250.0f, ExpandingHitBubbles.roll(1000), 1e-6f);
    }

    @Test
    @SuppressWarnings("unchecked")
    void theSixthStyleSettingsFollowTheReference() {
        HitBubblesFeature feature = new HitBubblesFeature();
        var variant = (EnumSetting<HitBubblesFeature.Variant>) feature.setting("variant").orElseThrow();
        var group = feature.setting("style6").orElseThrow();
        assertFalse(group.isVisible());
        variant.set(HitBubblesFeature.Variant.STYLE6);
        assertTrue(group.isVisible());
        var lifetime = (FloatSetting) feature.setting("style6lifetime").orElseThrow();
        assertEquals(40.0f, lifetime.get());
        lifetime.set(47);
        assertEquals(45.0f, lifetime.get());
        lifetime.set(500);
        assertEquals(150.0f, lifetime.get());
        assertEquals(ExpandingHitBubbles.Texture.BUBBLE_1, feature.setting("style6texture").orElseThrow().value());
        assertEquals(true, feature.setting("style6clientcolor").orElseThrow().value());
        assertEquals(0xFFFFFFFF, feature.setting("style6color").orElseThrow().value());
    }
}
