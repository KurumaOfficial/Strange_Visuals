package dev.kuruma.themes.gui;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ColorPickerGeometryTest {
    @Test
    void defaultPresetGridMatchesSoupWindowHeight() {
        assertEquals(154, ColorPickerGeometry.HEIGHT);
        assertEquals(154, ColorPickerGeometry.heightFor(33));
        assertEquals(142, ColorPickerGeometry.heightFor(11));
        assertEquals(112, ColorPickerGeometry.heightFor(0));
    }

    @Test
    void presetHitTestFollowsThirteenPixelGrid() {
        assertEquals(0, ColorPickerGeometry.presetIndex(6, 117, 0, 0));
        assertEquals(1, ColorPickerGeometry.presetIndex(19, 117, 0, 0));
        assertEquals(11, ColorPickerGeometry.presetIndex(6, 129, 0, 0));
        assertEquals(-1, ColorPickerGeometry.presetIndex(18, 117, 0, 0));
    }

    @Test
    void hoverUsesExclusiveRightAndBottomEdges() {
        assertTrue(ColorPickerGeometry.hovered(0, 0, 0, 0, 10, 10));
        assertFalse(ColorPickerGeometry.hovered(10, 5, 0, 0, 10, 10));
        assertFalse(ColorPickerGeometry.hovered(5, 10, 0, 0, 10, 10));
    }
}
