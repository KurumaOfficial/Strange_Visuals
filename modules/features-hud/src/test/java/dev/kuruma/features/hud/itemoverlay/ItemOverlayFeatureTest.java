package dev.kuruma.features.hud.itemoverlay;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ItemOverlayFeatureTest {
    @Test
    void featureRegistersDisabledWithAllSoupSettings() {
        ItemOverlayFeature feature = new ItemOverlayFeature(new TestTheme());

        assertEquals("itemoverlay", feature.id());
        assertEquals(FeatureCategory.HUD, feature.category());
        assertEquals(19, feature.settings().size());
        assertFalse(feature.isEnabledByDefault());
        assertTrue(feature.showEnable());
    }

    @Test
    void bridgeFollowsFeatureLifecycle() {
        ItemOverlayFeature feature = new ItemOverlayFeature(new TestTheme());

        assertFalse(feature.bridge().active());

        feature.onEnable();
        assertTrue(feature.bridge().active());

        feature.onDisable();
        assertFalse(feature.bridge().active());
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
