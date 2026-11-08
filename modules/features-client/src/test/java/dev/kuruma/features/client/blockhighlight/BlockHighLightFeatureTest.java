package dev.kuruma.features.client.blockhighlight;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BlockHighLightFeatureTest {
    @Test
    void featureMirrorsSoupMetadata() {
        BlockHighLightFeature feature = new BlockHighLightFeature(new TestTheme());

        assertEquals("blockhighlight", feature.id());
        assertEquals(FeatureCategory.VISUALS, feature.category());
        assertEquals("module.blockhighlight.name", feature.nameKey());
        assertEquals("module.blockhighlight.desc", feature.descriptionKey());
        assertTrue(feature.settings().isEmpty());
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
