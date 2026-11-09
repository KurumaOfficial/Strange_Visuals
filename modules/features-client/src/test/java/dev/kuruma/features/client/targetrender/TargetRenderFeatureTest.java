package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TargetRenderFeatureTest {
    @Test
    void featureMirrorsSoupMetadata() {
        TargetRenderFeature feature = new TargetRenderFeature(new TestTheme());

        assertEquals("targetrender", feature.id());
        assertEquals(FeatureCategory.VISUALS, feature.category());
        assertEquals(20, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertTrue(feature.showEnable());
    }

    @Test
    void colorHelpersMatchSoup() {
        assertEquals(0xFF7F007F, TargetRenderRenderer.mix(0xFFFF0000, 0xFF0000FF, 0.5f));
        assertEquals(0x80FF0000, TargetRenderRenderer.multiplyAlpha(0xFFFF0000, 0.5f));
        assertEquals(0x000000FF, TargetRenderRenderer.multiplyAlpha(0xFF0000FF, 0.0f));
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
