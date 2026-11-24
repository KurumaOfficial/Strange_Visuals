package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.features.visuals.HitParticlesFeature.Variant;
import org.junit.jupiter.api.Test;

final class Style2SlashEffectTest {

    @Test
    void slashIsAnOptInVariantAlongsideTheExistingChoices() {
        var feature = new HitParticlesFeature();
        @SuppressWarnings("unchecked")
        var variant = (Setting<Variant>) feature.setting("variant").orElseThrow();
        assertEquals(Variant.STYLE1, variant.value());
        var legacy = feature.setting("style2").orElseThrow();
        variant.set(Variant.STYLE2);
        assertTrue(legacy.isVisible());
        variant.set(Variant.STYLE2_SLASH);
        assertEquals(Variant.STYLE2_SLASH, variant.value());
        assertFalse(legacy.isVisible());
        variant.reset();
        assertEquals(Variant.STYLE1, variant.value());
    }

    @Test
    void ribbonOpensThenThinsAndFadesToZero() {
        float early = 0.1f;
        float late = 0.7f;
        var left = Style2SlashEffect.section(-1, early, 1);
        var right = Style2SlashEffect.section(1, early, 1);
        var middle = Style2SlashEffect.section(0, early, 1);
        var lateRight = Style2SlashEffect.section(1, late, 1);
        var lateMiddle = Style2SlashEffect.section(0, late, 1);
        assertEquals(0, left.halfWidth());
        assertEquals(0, right.halfWidth());
        assertTrue(middle.halfWidth() > 0 && middle.bend() > 0);
        assertTrue(lateRight.along() > right.along());
        assertTrue(lateMiddle.halfWidth() < middle.halfWidth());
        assertEquals(0, Style2SlashEffect.opacity(0));
        assertTrue(Style2SlashEffect.opacity(early) > Style2SlashEffect.opacity(late));
        assertEquals(0, Style2SlashEffect.opacity(1));
    }
}
