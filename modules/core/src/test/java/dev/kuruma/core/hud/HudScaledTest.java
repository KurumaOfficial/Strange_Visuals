package dev.kuruma.core.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** The edge that stays put when an element is scaled (ADR-0433). */
final class HudScaledTest {

    @Test
    void theEdgeNearerTheSideOfTheScreenStays() {
        // a 100 wide box on a 400 wide screen: left half keeps its left edge, right half its right edge
        assertEquals(20.0f, HudHost.pivotX(20, 100, 400));
        assertEquals(300.0f, HudHost.pivotX(200, 100, 400));
        assertEquals(400.0f, HudHost.pivotX(300, 100, 400));
        // the middle counts as the left half
        assertEquals(150.0f, HudHost.pivotX(150, 100, 400));
    }
}
