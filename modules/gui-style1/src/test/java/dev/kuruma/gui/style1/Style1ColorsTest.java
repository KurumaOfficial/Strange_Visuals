package dev.kuruma.gui.style1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** The colour arithmetic against values the reference's helpers produce. */
class Style1ColorsTest {

    @Test
    void alphaRoundsHalfUp() {
        assertEquals(0x801E1E24, Style1Colors.guiRect(0.5f));
        assertEquals(0x8F3A3A42, Style1Colors.outline(0.56f));
    }

    @Test
    void mixTruncatesTowardsTheFirstColour() {
        assertEquals(0xFF3A3A42, Style1Colors.mix(0xFF3A3A42, 0xFFE91E63, 0));
        assertEquals(0xFFE91E63, Style1Colors.mix(0xFF3A3A42, 0xFFE91E63, 1));
        assertEquals(0xFF912C52, Style1Colors.mix(0xFF3A3A42, 0xFFE91E63, 0.5f));
    }

    @Test
    void darkerKeepsAlpha() {
        assertEquals(0x80A31545, Style1Colors.darker(0x80E91E63));
    }
}
