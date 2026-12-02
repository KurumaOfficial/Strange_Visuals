package dev.kuruma.hud.style1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** The scoreboard of the style 1 family shows the scores too (ADR-0336). */
final class ScoreboardScoresTest {

    @Test
    void aLineWithoutAScoreTakesTheWidthOfItsName() {
        assertEquals(60, ScoreboardRenderer.lineWidth(60, 0));
    }

    @Test
    void aLineWithAScoreTakesItsNameAGapAndTheScore() {
        assertEquals(60 + 8 + 12, ScoreboardRenderer.lineWidth(60, 12));
    }
}
