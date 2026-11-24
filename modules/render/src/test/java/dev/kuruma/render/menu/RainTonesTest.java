package dev.kuruma.render.menu;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RainTonesTest {

    @Test
    void alphaIsReplacedAndTruncatedAsRainSetsIt() {
        assertEquals(0x0AFFFFFF, RainTones.withAlpha(0x19FFFFFF, 0.04f));
        assertEquals(0xFFECECF0, RainTones.withAlpha(0x00ECECF0, 1.0f));
        assertEquals(0x00808080, RainTones.withAlpha(0xFF808080, -1.0f));
    }

    @Test
    void lerpTruncatesEveryChannel() {
        // Rain's interpolateColor((115, 120, 130), (20, 22, 25), 0.5): 67.5 -> 67, 71, 77.5 -> 77.
        assertEquals(0xFF43474D, RainTones.lerp(0xFF737882, 0xFF141619, 0.5f));
        // paletteFor(red (255, 64, 72)): accent = lerp(theme, (80, 80, 80), 0.14).
        assertEquals(0xFFE64249, RainTones.lerp(0xFFFF4048, 0xFF505050, 0.14f));
    }

    @Test
    void bezierEndsAndMiddleMatchRainsEasing() {
        assertEquals(0.0f, RainAnim.cubicBezier(0.0f, 0.05f, 0.7f, 0.1f, 1.0f));
        assertEquals(1.0f, RainAnim.cubicBezier(1.0f, 0.05f, 0.7f, 0.1f, 1.0f));
        // (0, 0, 0, 1) at x = 0.5: t^3 = 0.5, so t = 0.7937 and y = 3(1 - t)t^2 + t^3 = 0.8899.
        float y = RainAnim.cubicBezier(0.5f, 0.0f, 0.0f, 0.0f, 1.0f);
        assertEquals(0.8899f, y, 0.0005f);
    }
}
