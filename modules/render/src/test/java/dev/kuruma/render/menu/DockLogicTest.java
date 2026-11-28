package dev.kuruma.render.menu;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class DockLogicTest {
    private static final List<String> SHOWN = List.of("Sprint", "Zoom", "Zone Marker", "Fullbright");

    @Test
    void prefixWinsOverOrder() {
        assertEquals(1, DockLogic.bestMatch(SHOWN, "zo"));
        assertEquals(1, DockLogic.bestMatch(SHOWN, "  ZOOM "));
        assertEquals(3, DockLogic.bestMatch(SHOWN, "full"));
    }

    @Test
    void firstShownWhenNoPrefix() {
        assertEquals(0, DockLogic.bestMatch(SHOWN, "bright"));
    }

    @Test
    void nothingWithoutQueryOrCards() {
        assertEquals(-1, DockLogic.bestMatch(SHOWN, "   "));
        assertEquals(-1, DockLogic.bestMatch(SHOWN, ""));
        assertEquals(-1, DockLogic.bestMatch(List.of(), "z"));
    }
}
