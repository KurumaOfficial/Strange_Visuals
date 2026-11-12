package dev.kuruma.features.client.targetrender;

import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.render.PaletteColor;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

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
        assertEquals(0xFF7F007F, PaletteColor.mix(0xFFFF0000, 0xFF0000FF, 0.5f));
        assertEquals(0x80FF0000, PaletteColor.multiplyAlpha(0xFFFF0000, 0.5f));
        assertEquals(0x000000FF, PaletteColor.multiplyAlpha(0xFF0000FF, 0.0f));
    }

    @Test
    void legacyGradientMatchesSoupFade() {
        int accent = 0xFFE91E63;

        assertEquals(0xFFFF2A8D, TargetRenderRenderer.legacyGradient(accent, 0, 0L));
        assertEquals(0xFFA31545, TargetRenderRenderer.legacyGradient(accent, 45, 0L));
        assertEquals(0xFFD11F69, TargetRenderRenderer.legacyGradient(accent, 0, 720L));
    }

    @Test
    void absSinAnimationMatchesSoup() {
        assertEquals(0.5f, TargetRenderRenderer.absSinAnimation(0.0), 1.0e-6);
        assertEquals(1.0f, TargetRenderRenderer.absSinAnimation(Math.PI / 2.0), 1.0e-6);
        assertEquals(0.0f, TargetRenderRenderer.absSinAnimation(-Math.PI / 2.0), 1.0e-6);
    }

    @Test
    void circleTableCoversClosingVertex() throws ReflectiveOperationException {
        Field cosField = TargetRenderRenderer.class.getDeclaredField("CIRCLE_COS");
        Field sinField = TargetRenderRenderer.class.getDeclaredField("CIRCLE_SIN");
        cosField.setAccessible(true);
        sinField.setAccessible(true);
        double[] cos = (double[]) cosField.get(null);
        double[] sin = (double[]) sinField.get(null);

        int segments = 90;
        assertEquals(segments + 1, cos.length);
        assertEquals(segments + 1, sin.length);
        for (int index = 0; index <= segments; index++) {
            double angle = Math.PI * 2.0 * index / segments;
            assertEquals(Math.cos(angle), cos[index], 1.0e-12);
            assertEquals(Math.sin(angle), sin[index], 1.0e-12);
            assertTrue(TargetRenderRenderer.nextCircleIndex(index) <= segments);
            if (index < segments) {
                assertEquals(index + 1, TargetRenderRenderer.nextCircleIndex(index));
            }
        }
        assertEquals(segments, TargetRenderRenderer.nextCircleIndex(segments));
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
