package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.features.visuals.HitRangeFeature.Variant;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

final class HitRangeFeatureTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    @SuppressWarnings("unchecked")
    void eachVariantShowsOnlyItsOwnSettings() {
        var feature = new HitRangeFeature();
        var variant = (EnumSetting<Variant>) feature.setting("variant").orElseThrow();
        assertEquals(Variant.STYLE6, variant.value());
        assertTrue(feature.setting("circle").orElseThrow().isVisible());
        assertTrue(feature.setting("others").orElseThrow().isVisible());
        assertTrue(feature.setting("range").orElseThrow().isVisible());
        assertFalse(feature.setting("band").orElseThrow().isVisible());

        variant.set(Variant.STYLE5);
        assertFalse(feature.setting("circle").orElseThrow().isVisible());
        assertFalse(feature.setting("others").orElseThrow().isVisible());
        assertFalse(feature.setting("range").orElseThrow().isVisible());
        assertTrue(feature.setting("band").orElseThrow().isVisible());
    }

    @Test
    void theDistanceToOthersNeverPassesTheBorderOfMarks() {
        var range = (FloatSetting) new HitRangeFeature().setting("range").orElseThrow();
        range.set(1000.0f);
        assertEquals(MarkRange.BLOCKS, range.get());
        range.set(-5.0f);
        assertEquals(4.0f, range.get());
    }

    @Test
    void theOwnAndOtherCirclesAreOnByDefault() {
        var feature = new HitRangeFeature();
        assertTrue(((BooleanSetting) feature.setting("own").orElseThrow()).get());
        assertTrue(((BooleanSetting) feature.setting("others").orElseThrow()).get());
    }

    @Test
    void theBandIsTheFixedRadiusOfTheReference() {
        assertEquals(3.32, HitRangeFeature.BAND_RADIUS);
        assertTrue(HitRangeFeature.CAPACITY >= 2);
    }
}
