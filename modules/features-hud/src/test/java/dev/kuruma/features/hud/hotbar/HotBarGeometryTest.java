package dev.kuruma.features.hud.hotbar;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HotBarGeometryTest {
    @Test
    void centersThe182PixelBar() {
        assertEquals(122, HotBarGeometry.panelX(427));
        assertEquals(213, HotBarGeometry.panelY(240));
    }

    @Test
    void slotsUseSoupStepAndInset() {
        assertEquals(124, HotBarGeometry.slotX(122, 0));
        assertEquals(144, HotBarGeometry.slotX(122, 1));
        assertEquals(284, HotBarGeometry.slotX(122, 8));
        assertEquals(125, HotBarGeometry.itemX(122, 0));
        assertEquals(285, HotBarGeometry.itemX(122, 8));
    }

    @Test
    void offhandFollowsMainArm() {
        assertEquals(94, HotBarGeometry.offhandX(122, true));
        assertEquals(320, HotBarGeometry.offhandX(122, false));
    }

    @Test
    void statusBarsMatchSoupGeometry() {
        assertEquals(81, HotBarGeometry.BARS_WIDTH);
        assertEquals(9, HotBarGeometry.BARS_HEIGHT);
        assertEquals(91, HotBarGeometry.BARS_OFFSET);
        assertEquals(43, HotBarGeometry.BARS_TOP_OFFSET - HotBarGeometry.BARS_ROW_OFFSET);
    }
}
