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
}
