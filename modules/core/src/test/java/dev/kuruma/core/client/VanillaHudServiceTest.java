package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.VanillaHudElement;
import org.junit.jupiter.api.Test;

class VanillaHudServiceTest {

    private final VanillaHudService hud = new VanillaHudService();

    @Test
    void hidingAnElementDoesNotAffectTheOthers() {
        hud.hide(VanillaHudElement.CROSSHAIR);

        assertTrue(hud.isHidden(VanillaHudElement.CROSSHAIR));
        assertFalse(hud.isHidden(VanillaHudElement.HOTBAR));
        assertFalse(hud.isHidden(VanillaHudElement.BOSS_BARS));
    }

    @Test
    void showingGivesTheElementBack() {
        hud.hide(VanillaHudElement.SCOREBOARD);
        hud.show(VanillaHudElement.SCOREBOARD);

        assertFalse(hud.isHidden(VanillaHudElement.SCOREBOARD));
    }

    @Test
    void everyElementHasItsOwnBit() {
        for (VanillaHudElement element : VanillaHudElement.values()) {
            hud.hide(element);
        }
        for (VanillaHudElement element : VanillaHudElement.values()) {
            assertTrue(hud.isHidden(element), element.name());
        }
    }
}
