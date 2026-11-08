package dev.kuruma.features.hud.itemoverlay;

import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.theme.ThemePalette;
import dev.kuruma.api.theme.ThemePalettes;
import dev.kuruma.api.theme.ThemeService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ItemOverlayRenderServiceTest {
    private static final MultiColor PALETTE = new MultiColor(
        0xFFFF0000,
        0xFF00FF00,
        0xFF0000FF,
        0xFFFFFF00
    );

    @Test
    void serviceStartsInactive() {
        ItemOverlayRenderService service = service();

        assertFalse(service.active());
        assertEquals(1.0f, service.itemScale());
    }

    @Test
    void scaleRequiresFeatureAndSetting() {
        ItemOverlaySettings settings = new ItemOverlaySettings();
        ItemOverlayRenderService service = new ItemOverlayRenderService(settings, new TestTheme());
        service.setActive(true);

        assertTrue(service.active());
        assertEquals(1.0f, service.itemScale());

        set(settings, "enableitemscale", true);
        set(settings, "itemscale", 1.5f);
        assertEquals(1.5f, service.itemScale());

        service.setActive(false);
        assertEquals(1.0f, service.itemScale());
    }

    @Test
    void barColorsFollowSoupCounts() {
        assertArrayEquals(
            new int[]{PALETTE.color1()},
            ItemOverlayRenderService.barColors(BarColorCount.SOLO, PALETTE)
        );
        assertArrayEquals(
            new int[]{PALETTE.color1(), PALETTE.color2()},
            ItemOverlayRenderService.barColors(BarColorCount.DUO, PALETTE)
        );
        assertArrayEquals(
            new int[]{PALETTE.color1(), PALETTE.color2(), PALETTE.color3()},
            ItemOverlayRenderService.barColors(BarColorCount.TRIPLE, PALETTE)
        );
        assertArrayEquals(
            PALETTE.toArray(),
            ItemOverlayRenderService.barColors(BarColorCount.QUARTET, PALETTE)
        );
    }

    @Test
    void singleColorWaveIsStatic() {
        assertEquals(
            0xFFFF0000,
            ItemOverlayRenderService.waveColor(new int[]{0xFFFF0000}, 12_345L)
        );
    }

    @Test
    void twoColorWaveFoldsAtHalfCycle() {
        int[] colors = new int[]{0xFFFF0000, 0xFF0000FF};

        assertEquals(0xFFFF0000, ItemOverlayRenderService.waveColor(colors, 0L));
        assertEquals(0xFF800080, ItemOverlayRenderService.waveColor(colors, 8L * 90L));
        assertEquals(0xFF0000FF, ItemOverlayRenderService.waveColor(colors, 8L * 180L));
        assertEquals(0xFF800080, ItemOverlayRenderService.waveColor(colors, 8L * 270L));
        assertEquals(0xFFFF0000, ItemOverlayRenderService.waveColor(colors, 8L * 360L));
    }

    @Test
    void multiColorWaveCyclesThroughPalette() {
        int[] colors = new int[]{0xFFFF0000, 0xFF00FF00, 0xFF0000FF};

        assertEquals(0xFFFF0000, ItemOverlayRenderService.waveColor(colors, 0L));
        assertEquals(0xFF00FF00, ItemOverlayRenderService.waveColor(colors, 10L * 360L));
        assertEquals(0xFF008080, ItemOverlayRenderService.waveColor(colors, 10L * 540L));
    }

    @Test
    void cooldownAlphaReplacesAlphaChannel() {
        assertEquals(
            0x80FFFFFF,
            ItemOverlayRenderService.withCooldownAlpha(0xFFFFFFFF, 0.5f)
        );
        assertEquals(
            0x00FFFFFF,
            ItemOverlayRenderService.withCooldownAlpha(0xFFFFFFFF, 0.0f)
        );
        assertEquals(
            0xFFFFFFFF,
            ItemOverlayRenderService.withCooldownAlpha(0xFFFFFFFF, 1.0f)
        );
        assertEquals(
            0x40FF0000,
            ItemOverlayRenderService.withCooldownAlpha(0x80FF0000, 0.25f)
        );
    }

    @Test
    void countTextUsesSoupPrefixRule() {
        assertEquals("x16", ItemOverlayRenderService.countText(16, null, true));
        assertEquals("16", ItemOverlayRenderService.countText(16, null, false));
        assertEquals("3", ItemOverlayRenderService.countText(16, "3", true));
        assertEquals("3", ItemOverlayRenderService.countText(16, "3", false));
        assertEquals("x1", ItemOverlayRenderService.countText(1, null, true));
    }

    @Test
    void cooldownNumberUsesOneDecimal() {
        assertEquals("0.0", ItemOverlayRenderService.cooldownNumber(0.0f));
        assertEquals("0.5", ItemOverlayRenderService.cooldownNumber(0.5f));
        assertEquals("0.8", ItemOverlayRenderService.cooldownNumber(0.75f));
        assertEquals("1.0", ItemOverlayRenderService.cooldownNumber(1.0f));
    }

    private static ItemOverlayRenderService service() {
        return new ItemOverlayRenderService(new ItemOverlaySettings(), new TestTheme());
    }

    @SuppressWarnings("unchecked")
    private static void set(ItemOverlaySettings settings, String id, Object value) {
        dev.kuruma.api.setting.Setting<Object> setting = (dev.kuruma.api.setting.Setting<Object>)
            settings.all().stream()
                .filter(candidate -> candidate.id().equals(id))
                .findFirst()
                .orElseThrow();
        setting.set(value);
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
