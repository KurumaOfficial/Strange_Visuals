package dev.kuruma.render.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Style 5's custom scoreboard against the reference's numbers (ADR-0445). */
class Style5ScoreboardCardTest {

    @Test
    void scoresThatOnlyOrderTheLinesAreLeftOut() {
        assertFalse(Style5ScoreboardCard.scoresMean(new int[] {15, 14, 13, 12}, 4), "counting down by one");
        assertFalse(Style5ScoreboardCard.scoresMean(new int[] {7, 7, 7}, 3), "all alike");
        assertTrue(Style5ScoreboardCard.scoresMean(new int[] {40, 12, 12, 3}, 4));
        assertTrue(Style5ScoreboardCard.scoresMean(new int[] {5, 3}, 2), "a step of two is a real number");
        assertTrue(Style5ScoreboardCard.scoresMean(new int[] {5, 5, 4}, 3));
        assertTrue(Style5ScoreboardCard.scoresMean(new int[] {9}, 1));
        assertFalse(Style5ScoreboardCard.scoresMean(new int[] {0}, 1), "a single zero");
        assertFalse(Style5ScoreboardCard.scoresMean(new int[0], 0));
    }

    @Test
    void widthAndHeightFollowTheReferencesPaddings() {
        // bar 2.5 + padding 7 + content + padding 7 + safety 10, never under 132.
        assertEquals(132, Style5ScoreboardCard.cardWidth(0, 1000));
        assertEquals(132, Style5ScoreboardCard.cardWidth(105, 1000));
        assertEquals(133, Style5ScoreboardCard.cardWidth(106, 1000), "132.5 rounds up");
        assertEquals(226, Style5ScoreboardCard.cardWidth(199.5f, 1000));
        assertEquals(200, Style5ScoreboardCard.cardWidth(500, 200), "at most the share of the screen");
        // 2 * 7 padding + 11 a line for the title and the lines + 5.
        assertEquals(30, Style5ScoreboardCard.cardHeight(0));
        assertEquals(30 + 11 * 15, Style5ScoreboardCard.cardHeight(15));
        assertEquals(30 + 11 * 5, Style5ScoreboardCard.cardHeight(5));
    }

    @Test
    void theBarClearsTheArcOfTheCorner() {
        assertEquals(4, Style5ScoreboardCard.barInset(0), 0);
        assertEquals(4, Style5ScoreboardCard.barInset(9), 0);
        assertEquals(18 - (float) Math.sqrt(99) + 1.5f, Style5ScoreboardCard.barInset(18), 1e-5f);
    }

    @Test
    void theRadiusIsAtMostHalfTheSmallerSide() {
        assertEquals(9, Style5ScoreboardCard.radius(9, 132, 30), 0);
        assertEquals(15, Style5ScoreboardCard.radius(18, 132, 30), 0);
        assertEquals(0, Style5ScoreboardCard.radius(0, 132, 30), 0);
        assertEquals(0, Style5ScoreboardCard.radius(9, 0, 30), 0);
    }
}
