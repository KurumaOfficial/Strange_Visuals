package dev.kuruma.api.hud;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HudDefaultPlacementTest {

    /** The layouts that draw the player info where it is placed must not cover the watermark. */
    @Test
    void playerInfoStartsBelowTheWatermark() {
        int watermarkBottom = HudElements.WATERMARK.defaultY() + 30;
        assertTrue(HudElements.PLAYER_INFO.defaultY() >= watermarkBottom,
            "player info at y=" + HudElements.PLAYER_INFO.defaultY() + " overlaps the watermark");
    }

    /** ... and must stay above the player badge. */
    @Test
    void playerInfoLeavesRoomForThePlayerBadge() {
        assertTrue(HudElements.PLAYER_INFO.defaultY() + 20 <= HudElements.PLAYER_BADGE.defaultY());
    }
}
