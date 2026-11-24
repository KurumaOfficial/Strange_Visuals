package dev.kuruma.gui.style1;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CardLayoutTest {

    @Test
    void columnsAreDealtFromTheSmallestCardAlternating() {
        int[] columns = new int[5];
        CardLayout.assignColumns(5, new int[] {-1, -1, -1, -1, -1}, columns);
        // Card 4 (fewest settings) starts the left column.
        assertArrayEquals(new int[] {0, 1, 0, 1, 0}, columns);
    }

    @Test
    void aFixedColumnDoesNotTakeATurn() {
        int[] columns = new int[2];
        CardLayout.assignColumns(2, new int[] {1, -1}, columns);
        assertArrayEquals(new int[] {1, 0}, columns);
    }

    @Test
    void columnsStackTopDownWithGaps() {
        float[] ys = new float[3];
        float tallest = CardLayout.place(3, new float[] {46, 28, 20}, new int[] {0, 1, 0}, 100, ys);
        assertArrayEquals(new float[] {100, 100, 156}, ys);
        assertEquals(46 + 10 + 20 + 10, tallest);
    }
}
