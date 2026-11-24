package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
    void bezierEndsAndMiddleMatchStyle7sEasing() {
        assertEquals(0.0f, Style7Anim.cubicBezier(0.0f, 0.05f, 0.7f, 0.1f, 1.0f));
        assertEquals(1.0f, Style7Anim.cubicBezier(1.0f, 0.05f, 0.7f, 0.1f, 1.0f));
        // (0, 0, 0, 1) at x = 0.5: t^3 = 0.5, so t = 0.7937 and y = 3(1 - t)t^2 + t^3 = 0.8899.
        float y = Style7Anim.cubicBezier(0.5f, 0.0f, 0.0f, 0.0f, 1.0f);
        assertEquals(0.8899f, y, 0.0005f);
    }
}
