package dev.kuruma.hooks.gui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

final class PauseCosmeticsLayoutTest {

    @Test
    void docksThePanelOnTheRightAndKeepsFullSizeVanillaButtonsOnTheLeft() {
        var layout = PauseCosmeticsLayout.fit(640, 360);
        assertNotNull(layout);
        assertEquals(170, layout.panel().width());
        assertEquals(624, layout.panel().right());
        assertEquals(204, layout.buttonWidth(204));
        assertTrue(layout.buttonsX() + layout.buttonsWidth() < layout.panel().x());
        assertTrue(layout.doll().bottom() < layout.list().y(), "the doll is above the list");
    }

    @Test
    void compressesBothColumnsWithoutOverlapInANarrowWindow() {
        var layout = PauseCosmeticsLayout.fit(320, 240);
        assertNotNull(layout);
        assertTrue(layout.buttonWidth(204) < 204);
        assertTrue(layout.buttonsX() + layout.buttonsWidth() < layout.panel().x());
        assertTrue(layout.list().bottom() < 240 && layout.panel().right() < 320);
    }
}
