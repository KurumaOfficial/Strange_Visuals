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
import dev.kuruma.features.visuals.Style5BlockOutline.Palette;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

final class Style5BlockOutlineTest {
    @Test
    void presentsBothAlphaControlsAndAllPalettesInTheOptionalMode() {
        var feature = new BlockHighlightFeature();
        var variant = variant(feature);
        Setting<?> group = feature.setting("style5").orElseThrow();
        var palette = (EnumSetting<?>) feature.setting("style5palette").orElseThrow();
        var fill = (BooleanSetting) feature.setting("style5fill").orElseThrow();
        var fillAlpha = (IntSetting) feature.setting("style5fillalpha").orElseThrow();
        var outlineAlpha = (IntSetting) feature.setting("style5outlinealpha").orElseThrow();

        assertEquals(Variant.STYLE1, variant.value());
        assertFalse(group.isVisible());
        assertFalse(palette.isVisible());
        assertFalse(fill.isVisible());
        assertFalse(fillAlpha.isVisible());
        assertFalse(outlineAlpha.isVisible());

        variant.set(Variant.STYLE5);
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
        variant.set(Variant.STYLE4);
        assertFalse(group.isVisible());
    }

    @Test
    void onlyExposesShaderSpeedWhenTheStyle5FillUsesIt() {
        var feature = new BlockHighlightFeature();
        var variant = variant(feature);
        var fill = (BooleanSetting) feature.setting("style5fill").orElseThrow();
        var shader = (BooleanSetting) feature.setting("style5shader").orElseThrow();
        var speed = (FloatSetting) feature.setting("style5shaderspeed").orElseThrow();
        assertFalse(shader.isVisible());
        assertFalse(speed.isVisible());

        variant.set(Variant.STYLE5);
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
        assertEquals(a, Style5BlockOutline.sample(0f, a, b, c));
        assertEquals(0xFF404040, Style5BlockOutline.sample(0.25f, a, b, c));
        assertEquals(b, Style5BlockOutline.sample(0.50f, a, b, c));
        assertEquals(0xFF808080, Style5BlockOutline.sample(0.75f, a, b, c));
        assertEquals(0xFF808080, Style5BlockOutline.sample(-0.25f, a, b, c));
        assertEquals(a, Style5BlockOutline.sample(1f, a, b, c));
    }

    @Test
    void onlyUsesTheHitWithinThePlayersOrdinaryReach() {
        assertTrue(Style5BlockOutline.withinReach(new Vec3(3, 6, 5), 0, 6, 5, 3));
        assertFalse(Style5BlockOutline.withinReach(new Vec3(3.01, 6, 5), 0, 6, 5, 3));
    }

    @SuppressWarnings("unchecked")
    private static Setting<Variant> variant(BlockHighlightFeature feature) {
        return (Setting<Variant>) feature.setting("variant").orElseThrow();
    }
}
