package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.api.client.ClientTheme.LinkenHudShape;
import org.junit.jupiter.api.Test;

class LinkenHudPanelTest {

    @Test
    void everyElementTakesTheShapesRadiusUpToHalfItsSmallerSide() {
        assertEquals(5, LinkenHudPanel.radius(LinkenHudShape.ROUNDED, 120, 40));
        assertEquals(10, LinkenHudPanel.radius(LinkenHudShape.PILL, 120, 40));
        assertEquals(3, LinkenHudPanel.radius(LinkenHudShape.SHARP, 120, 40));
        assertEquals(6, LinkenHudPanel.radius(LinkenHudShape.PILL, 80, 12));
        assertEquals(0, LinkenHudPanel.radius(LinkenHudShape.ROUNDED, 0, 12));
    }

    @Test
    void theSecondAccentIsTheAccentTowardWhite() {
        assertEquals(0xA7EBBF, LinkenHudPanel.secondary(0x5FDA8B));
    }
}
