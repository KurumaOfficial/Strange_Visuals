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

    /** The armour panel (80 wide) is drawn where it is placed in layouts 2, 4 and 8: not on the watermark. */
    @Test
    void armorStartsClearOfTheWatermarkAndTheTopRow() {
        int armorLeft = HudElements.ARMOR.defaultX();
        int armorTop = HudElements.ARMOR.defaultY();
        boolean clearOfWatermark = armorLeft >= HudElements.WATERMARK.defaultX() + 200
            || armorTop >= HudElements.WATERMARK.defaultY() + 30;
        assertTrue(clearOfWatermark, "armour at " + armorLeft + "," + armorTop + " overlaps the watermark");
        // it is 80 wide and ends before the inventory card starts
        assertTrue(armorLeft + 80 <= HudElements.INVENTORY.defaultX() || armorTop >= 90,
            "armour at " + armorLeft + "," + armorTop + " overlaps the inventory card");
    }

    /**
     * The greeting (y=30), the lag notice (y=70) and the boss bars are centred on a 960 wide screen and about
     * 120 wide, so the 162 wide inventory card must not reach into 420..540 (ADR-0304).
     */
    @Test
    void inventoryLeavesTheTopCentreToTheBanners() {
        int left = HudElements.INVENTORY.defaultX();
        assertTrue(left >= 540 || left + 162 <= 420 || HudElements.INVENTORY.defaultY() >= 110,
            "inventory at " + left + "," + HudElements.INVENTORY.defaultY() + " overlaps the centred banners");
    }
}
