package dev.kuruma.hud.style1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** The derived colours against the values the reference's helpers produce. */
class Style1PaletteTest {

    @Test
    void panelFillIsRectAtSeventyPercent() {
        // 0.7f * 255 is 178.5 in float arithmetic, exactly as in the reference, which rounds it up.
        assertEquals(0xB31C1C22, Style1Palette.rect(0.7f));
    }

    @Test
    void separatorIsBrightenedOutline() {
        assertEquals(0xBF747484, Style1Palette.outline(0.75f, 0.5f));
    }

    @Test
    void guideIsHalfTransparentText() {
        assertEquals(0x80D4D4D8, Style1Palette.text(0.5f));
    }
}
