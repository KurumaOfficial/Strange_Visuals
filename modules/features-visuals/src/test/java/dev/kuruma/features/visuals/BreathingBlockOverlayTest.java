package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import net.minecraft.world.phys.AABB;
import org.junit.jupiter.api.Test;

/** The sixth style's block overlay against the reference's animations and settings. */
final class BreathingBlockOverlayTest {

    @Test
    void theBoxBreathesOnceASecondAndTheWaveEverySecond() {
        assertEquals(0.5f, BreathingBlockOverlay.breath(0), 1e-6f);
        assertEquals(1.0f, BreathingBlockOverlay.breath(250), 1e-6f);
        assertEquals(0.0f, BreathingBlockOverlay.breath(750), 1e-6f);
        assertEquals(0.0f, BreathingBlockOverlay.wave(0), 1e-6f);
        assertEquals(0.5f, BreathingBlockOverlay.wave(250), 1e-6f);
        assertEquals(1.5f, BreathingBlockOverlay.wave(750), 1e-6f);
        assertEquals(0.0f, BreathingBlockOverlay.wave(1000), 1e-6f);
    }

    @Test
    void scalingKeepsTheCentre() {
        AABB box = BreathingBlockOverlay.scaled(new AABB(0, 0, 0, 1, 2, 1), 1.1);
        assertEquals(-0.05, box.minX, 1e-9);
        assertEquals(1.05, box.maxX, 1e-9);
        assertEquals(-0.1, box.minY, 1e-9);
        assertEquals(2.1, box.maxY, 1e-9);
    }

    @Test
    @SuppressWarnings("unchecked")
    void theSixthStyleSettingsFollowTheReference() {
        BlockHighlightFeature feature = new BlockHighlightFeature();
        var variant = (EnumSetting<BlockHighlightFeature.Variant>) feature.setting("variant").orElseThrow();
        var group = feature.setting("style6").orElseThrow();
        assertFalse(group.isVisible());
        variant.set(BlockHighlightFeature.Variant.STYLE6);
        assertTrue(group.isVisible());
        var outline = (BooleanSetting) feature.setting("style6outline").orElseThrow();
        var width = (FloatSetting) feature.setting("style6linewidth").orElseThrow();
        var fill = (BooleanSetting) feature.setting("style6fill").orElseThrow();
        var alpha = (FloatSetting) feature.setting("style6fillalpha").orElseThrow();
        assertTrue(outline.get());
        assertEquals(1.0f, width.get());
        width.set(2.3f);
        assertEquals(2.5f, width.get(), 1e-6f);
        outline.set(false);
        assertFalse(width.isVisible());
        assertTrue(fill.get());
        assertEquals(0.3f, alpha.get());
        fill.set(false);
        assertFalse(alpha.isVisible());
        assertEquals(BreathingBlockOverlay.Animation.NONE, feature.setting("style6animation").orElseThrow().value());
        assertEquals(true, feature.setting("style6clientcolor").orElseThrow().value());
        assertEquals(0xFFFFFFFF, feature.setting("style6color").orElseThrow().value());
    }
}
