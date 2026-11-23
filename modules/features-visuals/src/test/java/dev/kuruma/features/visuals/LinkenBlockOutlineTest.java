package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.features.visuals.BlockHighlightFeature.Variant;
import dev.kuruma.features.visuals.LinkenBlockOutline.Palette;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

final class LinkenBlockOutlineTest {
    @Test
    void presentsBothAlphaControlsAndAllPalettesInTheOptionalMode() {
        var feature = new BlockHighlightFeature();
        var variant = variant(feature);
        Setting<?> group = feature.setting("linken").orElseThrow();
        var palette = (EnumSetting<?>) feature.setting("linkenpalette").orElseThrow();
        var fill = (BooleanSetting) feature.setting("linkenfill").orElseThrow();
        var fillAlpha = (IntSetting) feature.setting("linkenfillalpha").orElseThrow();
        var outlineAlpha = (IntSetting) feature.setting("linkenoutlinealpha").orElseThrow();

        assertEquals(Variant.SOUP, variant.value());
        assertFalse(group.isVisible());
        assertFalse(palette.isVisible());
        assertFalse(fill.isVisible());
        assertFalse(fillAlpha.isVisible());
        assertFalse(outlineAlpha.isVisible());

        variant.set(Variant.LINKEN);
        assertTrue(group.isVisible());
        assertTrue(palette.isVisible());
        assertEquals(9, palette.options().size());
        assertEquals(Palette.AURORA, palette.value());
        assertTrue(fill.get());
        assertTrue(fill.isVisible());
        assertTrue(fillAlpha.isVisible());
        assertEquals(70, fillAlpha.get());
        assertTrue(outlineAlpha.isVisible());
        assertEquals(255, outlineAlpha.get());

        outlineAlpha.set(0);
        assertEquals(0, outlineAlpha.get());
        fillAlpha.set(0);
        assertEquals(0, fillAlpha.get());
        fill.set(false);
        assertFalse(fillAlpha.isVisible());
        assertTrue(palette.isVisible());
        assertTrue(outlineAlpha.isVisible());
        variant.set(Variant.SYSTEM);
        assertFalse(group.isVisible());
    }

    @Test
    void onlyExposesShaderSpeedWhenTheLinkenFillUsesIt() {
        var feature = new BlockHighlightFeature();
        var variant = variant(feature);
        var fill = (BooleanSetting) feature.setting("linkenfill").orElseThrow();
        var shader = (BooleanSetting) feature.setting("linkenshader").orElseThrow();
        var speed = (FloatSetting) feature.setting("linkenshaderspeed").orElseThrow();
        assertFalse(shader.isVisible());
        assertFalse(speed.isVisible());

        variant.set(Variant.LINKEN);
        assertTrue(shader.isVisible());
        assertFalse(shader.get());
        assertFalse(speed.isVisible());
        shader.set(true);
        assertTrue(speed.isVisible());
        assertEquals(1f, speed.get());
        fill.set(false);
        assertFalse(shader.isVisible());
        assertFalse(speed.isVisible());
    }

    @Test
    void samplesBothPaletteIntervalsAndWrapsTheReferencePhase() {
        int a = 0xFF103050;
        int b = 0xFF705030;
        int c = 0xFF90B0D0;
        assertEquals(a, LinkenBlockOutline.sample(0f, a, b, c));
        assertEquals(0xFF404040, LinkenBlockOutline.sample(0.25f, a, b, c));
        assertEquals(b, LinkenBlockOutline.sample(0.50f, a, b, c));
        assertEquals(0xFF808080, LinkenBlockOutline.sample(0.75f, a, b, c));
        assertEquals(0xFF808080, LinkenBlockOutline.sample(-0.25f, a, b, c));
        assertEquals(a, LinkenBlockOutline.sample(1f, a, b, c));
    }

    @Test
    void onlyUsesTheHitWithinThePlayersOrdinaryReach() {
        assertTrue(LinkenBlockOutline.withinReach(new Vec3(3, 6, 5), 0, 6, 5, 3));
        assertFalse(LinkenBlockOutline.withinReach(new Vec3(3.01, 6, 5), 0, 6, 5, 3));
    }

    @SuppressWarnings("unchecked")
    private static Setting<Variant> variant(BlockHighlightFeature feature) {
        return (Setting<Variant>) feature.setting("variant").orElseThrow();
    }
}
