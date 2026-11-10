package dev.kuruma.features.hud.scoreboard;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScoreBoardLayoutTest {
    @Test
    void widthUsesSoupFormula() {
        assertEquals(100, ScoreBoardRenderer.panelWidth(0.0f));
        assertEquals(100, ScoreBoardRenderer.panelWidth(90.0f));
        assertEquals(107, ScoreBoardRenderer.panelWidth(100.0f));
        assertEquals(127, ScoreBoardRenderer.panelWidth(120.0f));
    }

    @Test
    void panelHeightMatchesHeaderAndRows() {
        assertEquals(14, ScoreBoardRenderer.HEADER_HEIGHT);
        assertEquals(3, ScoreBoardRenderer.PADDING);
        assertEquals(9, ScoreBoardRenderer.ROW_STEP);
        assertEquals(3, ScoreBoardRenderer.contentHeight(0));
        assertEquals(31, ScoreBoardRenderer.contentHeight(3));
        assertEquals(31, ScoreBoardRenderer.panelHeight(3, false));
        assertEquals(45, ScoreBoardRenderer.panelHeight(3, true));
        assertEquals(128, ScoreBoardRenderer.panelHeight(12, true));
    }

    @Test
    void rowsStartBelowHeaderWithPadding() {
        assertEquals(17, ScoreBoardRenderer.rowOffset(0, true));
        assertEquals(26, ScoreBoardRenderer.rowOffset(1, true));
        assertEquals(3, ScoreBoardRenderer.rowOffset(0, false));
        assertEquals(21, ScoreBoardRenderer.rowOffset(2, false));
    }

    @Test
    void rightHalfPinsRightEdge() {
        assertEquals(10, ScoreBoardRenderer.anchoredX(10, 427, 100, 120));
        assertEquals(280, ScoreBoardRenderer.anchoredX(300, 427, 100, 120));
        assertEquals(213, ScoreBoardRenderer.anchoredX(213, 427, 100, 120));
    }
}
