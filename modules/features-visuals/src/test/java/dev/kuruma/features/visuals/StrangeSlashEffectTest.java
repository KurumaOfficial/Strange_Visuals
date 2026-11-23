package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.Setting;
import dev.kuruma.features.visuals.HitParticlesFeature.Variant;
import org.junit.jupiter.api.Test;

final class StrangeSlashEffectTest {

    @Test
    void slashIsAnOptInVariantAlongsideTheExistingChoices() {
        var feature = new HitParticlesFeature();
        @SuppressWarnings("unchecked")
        var variant = (Setting<Variant>) feature.setting("variant").orElseThrow();
        assertEquals(Variant.SOUP, variant.value());
        var legacy = feature.setting("strange").orElseThrow();
        variant.set(Variant.STRANGE);
        assertTrue(legacy.isVisible());
        variant.set(Variant.STRANGE_SLASH);
        assertEquals(Variant.STRANGE_SLASH, variant.value());
        assertFalse(legacy.isVisible());
        variant.reset();
        assertEquals(Variant.SOUP, variant.value());
    }

    @Test
    void ribbonOpensThenThinsAndFadesToZero() {
        float early = 0.1f;
        float late = 0.7f;
        var left = StrangeSlashEffect.section(-1, early, 1);
        var right = StrangeSlashEffect.section(1, early, 1);
        var middle = StrangeSlashEffect.section(0, early, 1);
        var lateRight = StrangeSlashEffect.section(1, late, 1);
        var lateMiddle = StrangeSlashEffect.section(0, late, 1);
        assertEquals(0, left.halfWidth());
        assertEquals(0, right.halfWidth());
        assertTrue(middle.halfWidth() > 0 && middle.bend() > 0);
        assertTrue(lateRight.along() > right.along());
        assertTrue(lateMiddle.halfWidth() < middle.halfWidth());
        assertEquals(0, StrangeSlashEffect.opacity(0));
        assertTrue(StrangeSlashEffect.opacity(early) > StrangeSlashEffect.opacity(late));
        assertEquals(0, StrangeSlashEffect.opacity(1));
    }
}
