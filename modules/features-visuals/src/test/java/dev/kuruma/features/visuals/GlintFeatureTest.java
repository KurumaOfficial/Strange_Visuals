package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.IntSetting;
import org.junit.jupiter.api.Test;

final class GlintFeatureTest {

    @Test
    void settingsDefaultToWhiteAndTheNarrowestSpread() {
        var feature = new GlintFeature();
        var color = (ColorSetting) feature.setting("color").orElseThrow();
        var spread = (IntSetting) feature.setting("spread").orElseThrow();
        assertEquals(0xFFFFFFFF, color.get());
        assertEquals(1, spread.get());
        spread.set(9);
        assertEquals(5, spread.get());
        spread.set(0);
        assertEquals(1, spread.get());
    }

    @Test
    void spreadsScaleThePatternAsTheReferenceTable() {
        assertEquals(6.25f * 0.16f, GlintFeature.scale(1));
        assertEquals(1.0f, GlintFeature.scale(1), 1e-6f);
        assertEquals(1.5f, GlintFeature.scale(2), 1e-6f);
        assertEquals(2.0f, GlintFeature.scale(3), 1e-6f);
        assertEquals(2.625f, GlintFeature.scale(4), 1e-6f);
        assertEquals(3.125f, GlintFeature.scale(5));
    }

    @Test
    void theLookTintsByTheColourAndIgnoresItsAlpha() {
        var look = GlintFeature.look(0x40FF8000, 3);
        assertEquals(GlintFeature.TEXTURE, look.texture());
        assertEquals(1.0f, look.red());
        assertEquals(128 / 255.0f, look.green());
        assertEquals(0.0f, look.blue());
        assertEquals(GlintFeature.scale(3), look.scale());
    }

    @Test
    void theShaderLookCarriesTheModeAndPatternByTheirOrderInTheShader() {
        var look = GlintFeature.shaderLook(0xFF112233, 0xFF445566, GlintFeature.ColorMode.PEARL,
            GlintFeature.Pattern.PIXELS, 2.0f, 1.5f, 0.8f, true, false);
        assertEquals(2, look.mode());
        assertEquals(2, look.pattern());
        assertEquals(0xFF112233, look.colorA());
        assertEquals(0xFF445566, look.colorB());
        assertEquals(true, look.overVanilla());
        assertEquals(false, look.allGear());
        assertEquals(0, GlintFeature.ColorMode.STATIC.ordinal());
        assertEquals(1, GlintFeature.ColorMode.GRADIENT.ordinal());
        assertEquals(0, GlintFeature.Pattern.SILK.ordinal());
        assertEquals(1, GlintFeature.Pattern.SNAKE.ordinal());
    }

    @Test
    void theShaderLookIsOffByDefaultAndItsSettingsHaveTheirDefaults() {
        var feature = new GlintFeature();
        assertEquals(GlintFeature.Look.CLASSIC, ((dev.kuruma.api.setting.EnumSetting<?>) feature.setting("look").orElseThrow()).value());
        assertEquals(1.0f, ((dev.kuruma.api.setting.FloatSetting) feature.setting("style6speed").orElseThrow()).get());
        assertEquals(1.0f, ((dev.kuruma.api.setting.FloatSetting) feature.setting("style6scale").orElseThrow()).get());
        assertEquals(false, ((dev.kuruma.api.setting.BooleanSetting) feature.setting("style6over").orElseThrow()).get());
        assertEquals(false, ((dev.kuruma.api.setting.BooleanSetting) feature.setting("style6allgear").orElseThrow()).get());
    }
}
