package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import org.junit.jupiter.api.Test;

class Style7TonesTest {

    @Test
    void alphaIsReplacedAndTruncatedAsStyle7SetsIt() {
        assertEquals(0x0AFFFFFF, Style7Tones.withAlpha(0x19FFFFFF, 0.04f));
        assertEquals(0xFFECECF0, Style7Tones.withAlpha(0x00ECECF0, 1.0f));
        assertEquals(0x00808080, Style7Tones.withAlpha(0xFF808080, -1.0f));
    }

    @Test
    void lerpTruncatesEveryChannel() {
        // Style 7's interpolateColor((115, 120, 130), (20, 22, 25), 0.5): 67.5 -> 67, 71, 77.5 -> 77.
        assertEquals(0xFF43474D, Style7Tones.lerp(0xFF737882, 0xFF141619, 0.5f));
        // paletteFor(red (255, 64, 72)): accent = lerp(theme, (80, 80, 80), 0.14).
        assertEquals(0xFFE64249, Style7Tones.lerp(0xFFFF4048, 0xFF505050, 0.14f));
    }

    @Test
    void sharedSurfaceUsesTheSameThemeColorAsNativeTones() {
        var theme = new ClientTheme() {
            @Override public int accent(int offset) { return 0xFF11AA11; }
            @Override public int style7Color() { return 0xFFFF4048; }
            @Override public Palette palette() { return Style7Tones.CLASSIC; }
        };
        SurfaceLook look = SurfaceLook.STYLE7;
        var selected = look.paletteFor(theme);
        var tones = new Style7Tones();
        tones.update(look.accent(theme));

        assertEquals(0xFFFF4048, look.accent(theme));
        assertEquals(0xFFE64249, tones.accentBase);
        assertEquals(tones.panel, selected.mainGui());
        assertEquals(tones.title, selected.text());
        assertNotEquals(Style7Tones.CLASSIC.guiRect(), selected.guiRect());
        assertSame(selected, look.paletteFor(theme));
        assertSame(theme.palette(), SurfaceLook.STYLE1.paletteFor(theme));
        assertEquals(0xFF11AA11, SurfaceLook.STYLE1.accent(theme));
    }

    @Test
    void paletteTransitionBlendsEachToneAndSettlesAfter480Milliseconds() {
        var transition = new Style7Tones.Transition();
        var white = transition.sample(0xFFFFFFFF, 100);
        var red = Style7Tones.Frame.of(0xFFFF4048);
        assertSame(white, transition.sample(red.color(), 120));
        var middle = transition.sample(red.color(), 360);
        float weight = Style7Anim.STANDARD.apply(0.5f);
        assertEquals(Style7Tones.lerp(white.header(), red.header(), weight), middle.header());
        assertEquals(Style7Tones.lerp(white.panel(), red.panel(), weight), middle.palette().mainGui());
        assertSame(middle, transition.sample(red.color(), 360));
        assertEquals(red, transition.sample(red.color(), 600));
    }

    @Test
    void retargetingStartsFromTheVisiblePalette() {
        var transition = new Style7Tones.Transition();
        transition.sample(0xFFFFFFFF, 0);
        transition.sample(0xFFFF4048, 10);
        var before = transition.sample(0xFFFF4048, 250);
        assertSame(before, transition.sample(0xFF3C80FF, 250));
        assertSame(before, transition.sample(0xFF35D875, 250));
        assertEquals(0xFF35D875, transition.sample(0xFF35D875, 730).color());
    }

    @Test
    void bezierEndsAndMiddleMatchStyle7sEasing() {
        assertEquals(0.0f, Style7Anim.cubicBezier(0.0f, 0.05f, 0.7f, 0.1f, 1.0f));
        assertEquals(1.0f, Style7Anim.cubicBezier(1.0f, 0.05f, 0.7f, 0.1f, 1.0f));
        // (0, 0, 0, 1) at x = 0.5: t^3 = 0.5, so t = 0.7937 and y = 3(1 - t)t^2 + t^3 = 0.8899.
        float y = Style7Anim.cubicBezier(0.5f, 0.0f, 0.0f, 0.0f, 1.0f);
        assertEquals(0.8899f, y, 0.0005f);
    }
}
