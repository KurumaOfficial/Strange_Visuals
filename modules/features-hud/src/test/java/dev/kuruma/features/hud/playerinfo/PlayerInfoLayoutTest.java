package dev.kuruma.features.hud.playerinfo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PlayerInfoLayoutTest {
    @Test
    void anchorsMatchSoup() {
        assertEquals(216.0f, PlayerInfoRenderer.horizontalY(240), 0.0001f);
        assertEquals(16.0f, PlayerInfoRenderer.LINE_HEIGHT, 0.0001f);
        assertEquals(4.0f, PlayerInfoRenderer.LINE_GAP, 0.0001f);
        assertEquals(3.0f, PlayerInfoRenderer.DEFAULT_X, 0.0001f);
    }

    @Test
    void verticalHeightUsesSignedGap() {
        assertEquals(52.0f, PlayerInfoRenderer.verticalHeight(3, 2.0f), 0.0001f);
        assertEquals(36.0f, PlayerInfoRenderer.verticalHeight(3, -6.0f), 0.0001f);
        assertEquals(16.0f, PlayerInfoRenderer.verticalHeight(1, -6.0f), 0.0001f);
    }

    @Test
    void verticalAnchorRespectsChatOffset() {
        assertEquals(183.0f, PlayerInfoRenderer.verticalY(240, 52.0f, 0.0f), 0.0001f);
        assertEquals(170.0f, PlayerInfoRenderer.verticalY(240, 52.0f, -13.0f), 0.0001f);
    }

    @Test
    void wrappingMatchesGreedySoupBalance() {
        float[] widths = {90.0f, 90.0f, 90.0f};
        int[] lineOf = new int[3];

        int lines = PlayerInfoRenderer.wrapLines(widths, 3, 10.0f, lineOf);

        assertEquals(2, lines);
        assertEquals(0, lineOf[0]);
        assertEquals(0, lineOf[1]);
        assertEquals(1, lineOf[2]);
    }

    @Test
    void wrappingFitsSingleLineBelowLimit() {
        float[] widths = {60.0f, 60.0f, 60.0f};
        int[] lineOf = new int[3];

        int lines = PlayerInfoRenderer.wrapLines(widths, 3, 4.0f, lineOf);

        assertEquals(1, lines);
        assertEquals(0, lineOf[2]);
    }

    @Test
    void emptyWrapReturnsZeroLines() {
        assertEquals(0, PlayerInfoRenderer.wrapLines(new float[3], 0, 4.0f, new int[3]));
    }
}
