package dev.kuruma.menu.screens.style8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Where style 8's status screen puts its parts (ADR-0289). */
class Style8StatusTest {

    @Test
    void theBlockIsCentredAndStaysAboveTheCancelButtonOfAConnectionScreen() {
        for (int height : new int[] {200, 270, 360, 540}) {
            Style8Status.Layout at = Style8Status.layout(960, height);
            assertEquals(480.0F, at.centreX());
            assertEquals(480.0F - Style8Status.BAR_WIDTH / 2, at.barX());
            assertTrue(at.markTop() >= 0, "the mark is on the screen at height " + height);
            // Vanilla's cancel button sits at height / 4 + 132.
            float button = height / 4.0F + 132.0F;
            assertTrue(at.percentTop() + 8.0F < button, "the percentage clears the button at height " + height);
            assertTrue(at.markTop() < at.titleTop() && at.titleTop() < at.detailTop() && at.detailTop() < at.barY()
                && at.barY() < at.percentTop(), "the parts run from top to bottom");
        }
    }

    @Test
    void theBeamOfAnUnknownWaitRunsAlongTheBarAndStartsOver() {
        assertEquals(0.0F, Style8Status.beamStart(0L, 143.0F));
        float quarter = Style8Status.beamStart(278L, 143.0F);
        assertTrue(quarter > 30.0F && quarter < 40.0F, "a quarter of the way: " + quarter);
        assertTrue(Style8Status.beamStart(1110L, 143.0F) < 143.0F);
        assertEquals(Style8Status.beamStart(5L, 100.0F), Style8Status.beamStart(5L + 1111L * 9, 100.0F) , 1.0F);
    }
}
