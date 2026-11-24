package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.api.client.ClientTheme.Style5HudShape;
import org.junit.jupiter.api.Test;

class Style5HudPanelTest {

    @Test
    void everyElementTakesTheShapesRadiusUpToHalfItsSmallerSide() {
        assertEquals(5, Style5HudPanel.radius(Style5HudShape.ROUNDED, 120, 40));
        assertEquals(10, Style5HudPanel.radius(Style5HudShape.PILL, 120, 40));
        assertEquals(3, Style5HudPanel.radius(Style5HudShape.SHARP, 120, 40));
        assertEquals(6, Style5HudPanel.radius(Style5HudShape.PILL, 80, 12));
        assertEquals(0, Style5HudPanel.radius(Style5HudShape.ROUNDED, 0, 12));
    }

    @Test
    void theSecondAccentIsTheAccentTowardWhite() {
        assertEquals(0xA7EBBF, Style5HudPanel.secondary(0x5FDA8B));
    }
}
