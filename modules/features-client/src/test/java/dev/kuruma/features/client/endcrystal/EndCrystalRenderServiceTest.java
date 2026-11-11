package dev.kuruma.features.client.endcrystal;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.render.PaletteColor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EndCrystalRenderServiceTest {
    @Test
    void startsInactiveAndCanBeCleared() {
        EndCrystalRenderService service = service();

        assertFalse(service.active());
        service.setActive(true);
        assertTrue(service.active());
        service.clearTracking();
        service.setActive(false);
        assertFalse(service.active());
    }

    @Test
    void singleWaveColorIsStatic() {
        assertEquals(0xFFFF0000, PaletteColor.wave(
            new int[]{0xFFFF0000},
            1,
            12_345L,
            1.0f,
            0
        ));
    }

    @Test
    void twoColorWaveFoldsAtHalfCycle() {
        int[] colors = new int[]{0xFFFF0000, 0xFF0000FF};

        assertEquals(0xFFFF0000, PaletteColor.wave(colors, 2, 0L, 1.0f, 0));
        assertEquals(0xFF7F007F, PaletteColor.wave(colors, 2, 8L * 90L, 1.0f, 0));
        assertEquals(0xFF0000FF, PaletteColor.wave(colors, 2, 8L * 180L, 1.0f, 0));
    }

    @Test
    void vertexGradientUsesAngleOffset() {
        int[] colors = new int[]{0xFFFF0000, 0xFF00FF00, 0xFF0000FF};

        assertEquals(0xFFFF0000, PaletteColor.vertex(colors, 3, 0, 0L, 1.0f));
        assertEquals(0xFF00FF00, PaletteColor.vertex(colors, 3, 0, 8L * 120L, 1.0f));
        assertEquals(0xFF007F7F, PaletteColor.vertex(colors, 3, 0, 8L * 180L, 1.0f));
    }

    @Test
    void alphaFadeScalesExistingAlpha() {
        assertEquals(0x7FFF0000, EndCrystalRenderService.applyAlpha(0xFFFF0000, 0.5f));
        assertEquals(0x00FF0000, EndCrystalRenderService.applyAlpha(0xFFFF0000, 0.0f));
        assertEquals(0xFFFF0000, EndCrystalRenderService.applyAlpha(0xFFFF0000, 2.0f));
        assertEquals(0x40FF0000, EndCrystalRenderService.applyAlpha(0x80FF0000, 0.5f));
        assertEquals(0x00FF0000, EndCrystalRenderService.applyAlpha(0x01FF0000, 0.5f));
    }

    private static EndCrystalRenderService service() {
        return new EndCrystalRenderService(new EndCrystalSettings(), new TestTheme());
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
