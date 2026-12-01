package dev.kuruma.gui.style3;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** The menu's surfaces follow the eighth style's corner level (ADR-0217). */
final class Style3CornersTest {

    @Test
    void surfacesKeepTheirRadiusAtTheDefaultAndScaleWithTheLevel() {
        assertEquals(1.0f, Style3Paint.surfaceScale(5));
        assertEquals(0.0f, Style3Paint.surfaceScale(0));
        assertEquals(2.0f, Style3Paint.surfaceScale(10));
        assertEquals(10.0f * Style3Paint.surfaceScale(3), 6.0f, 1e-6f);
    }
}
