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
        // the cards of the top row are left of it: cooldowns, potions, hot keys and the 162 wide inventory card
        assertTrue(armorLeft >= HudElements.INVENTORY.defaultX() + 162 || armorTop >= 70,
            "armour at " + armorLeft + "," + armorTop + " overlaps the inventory card");
    }
}
