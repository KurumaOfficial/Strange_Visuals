package dev.kuruma.features.client.endcrystal;

import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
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
        assertEquals(0xFFFF0000, EndCrystalRenderService.waveColor(
            new int[]{0xFFFF0000},
            12_345L,
            0
        ));
    }

    @Test
    void twoColorWaveFoldsAtHalfCycle() {
        int[] colors = new int[]{0xFFFF0000, 0xFF0000FF};

        assertEquals(0xFFFF0000, EndCrystalRenderService.waveColor(colors, 0L, 0));
        assertEquals(0xFF800080, EndCrystalRenderService.waveColor(colors, 8L * 90L, 0));
        assertEquals(0xFF0000FF, EndCrystalRenderService.waveColor(colors, 8L * 180L, 0));
    }

    @Test
    void vertexGradientUsesAngleOffset() {
        int[] colors = new int[]{0xFFFF0000, 0xFF00FF00, 0xFF0000FF};

        assertEquals(0xFFFF0000, EndCrystalRenderService.vertexColor(colors, 0, 0L));
        assertEquals(0xFF00FF00, EndCrystalRenderService.vertexColor(colors, 0, 8L * 120L));
        assertEquals(0xFF008080, EndCrystalRenderService.vertexColor(colors, 0, 8L * 180L));
    }

    @Test
    void alphaFadeScalesExistingAlpha() {
        assertEquals(0x80FF0000, EndCrystalRenderService.applyAlpha(0xFFFF0000, 0.5f));
        assertEquals(0x00FF0000, EndCrystalRenderService.applyAlpha(0xFFFF0000, 0.0f));
        assertEquals(0xFFFF0000, EndCrystalRenderService.applyAlpha(0xFFFF0000, 2.0f));
        assertEquals(0x40FF0000, EndCrystalRenderService.applyAlpha(0x80FF0000, 0.5f));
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
