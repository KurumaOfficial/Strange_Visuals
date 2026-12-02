package dev.kuruma.render.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

final class ArmorStartTest {

    @Test
    void aRightHandedPlayerGetsTheArmourToTheRightOfTheHotbar() {
        // 480 wide: the hotbar spans 149..331; the plate starts 28 past its right edge.
        assertEquals(359, ArmorStart.x(480, true, 80));
    }

    @Test
    void aLeftHandedPlayerGetsItMirroredToTheLeft() {
        assertEquals(41, ArmorStart.x(480, false, 80));
    }

    @Test
    void theTwoSidesAreMirrorImages() {
        assertEquals(480, ArmorStart.x(480, true, 80) + 80 + ArmorStart.x(480, false, 80));
    }

    @Test
    void aPlateTooWideForTheSideStaysOnTheScreen() {
        assertEquals(384 - 137, ArmorStart.x(384, true, 137));
        assertEquals(0, ArmorStart.x(300, false, 137));
    }

    @Test
    void thePlateStandsOnTheBottomOfTheScreen() {
        assertEquals(248, ArmorStart.y(270, 22));
        assertEquals(228, ArmorStart.y(270, 42));
        assertEquals(0, ArmorStart.y(30, 42));
    }
}
