package dev.kuruma.features.client.hitbubbles;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HitBubblesFeatureTest {
    @Test
    void featureMirrorsSoupMetadata() {
        HitBubblesFeature feature = new HitBubblesFeature(new TestTheme());

        assertEquals("hitbubbles", feature.id());
        assertEquals(FeatureCategory.PARTICLES, feature.category());
        assertEquals("module.hitbubbles.name", feature.nameKey());
        assertEquals("module.hitbubbles.desc", feature.descriptionKey());
        assertEquals(14, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertTrue(feature.showEnable());
    }

    private static final class TestTheme implements ThemeService {
        @Override
        public ThemePalette palette() {
            return ThemePalettes.DARK;
        }

        @Override
        public int[] clientColors() {
            return new int[]{0xFFE91E63};
        }

        @Override
        public int primaryClientColor() {
            return 0xFFE91E63;
        }

        @Override
        public float fadeSpeed() {
            return 1.0f;
        }

        @Override
        public void apply(ThemePalette palette, int[] clientColors, float fadeSpeed) {
        }
    }
}
