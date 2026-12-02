package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

/** Where the palette's cells are. */
final class EmojiGridTest {

    @Test
    void withoutRecentsTheCatalogueStartsUnderItsHeading() {
        EmojiGrid grid = new EmojiGrid(0, 138);
        assertEquals(0, grid.allTop());
        assertNull(grid.cellAt(2, 5));
        assertEquals(new EmojiGrid.Hit(false, 0), grid.cellAt(2, EmojiGrid.HEADING + 1));
        assertEquals(new EmojiGrid.Hit(false, 7), grid.cellAt(7 * EmojiGrid.CELL + 3, EmojiGrid.HEADING + 1));
        assertEquals(new EmojiGrid.Hit(false, 8), grid.cellAt(1, EmojiGrid.HEADING + EmojiGrid.CELL + 1));
        assertEquals(EmojiGrid.HEADING + 18 * EmojiGrid.CELL, grid.contentHeight());
    }

    @Test
    void recentsSitAboveAndAreTheirOwnList() {
        EmojiGrid grid = new EmojiGrid(10, 138);
        assertEquals(EmojiGrid.HEADING + 2 * EmojiGrid.CELL, grid.allTop());
        assertEquals(new EmojiGrid.Hit(true, 0), grid.cellAt(0, EmojiGrid.HEADING));
        assertEquals(new EmojiGrid.Hit(true, 9), grid.cellAt(EmojiGrid.CELL + 1, EmojiGrid.HEADING + EmojiGrid.CELL + 1));
        assertNull(grid.cellAt(2 * EmojiGrid.CELL + 1, EmojiGrid.HEADING + EmojiGrid.CELL + 1));
        assertNull(grid.cellAt(2, grid.allTop() + 3));
        assertEquals(new EmojiGrid.Hit(false, 0), grid.cellAt(2, grid.allTop() + EmojiGrid.HEADING));
    }

    @Test
    void theLastRowEndsAtTheLastCell() {
        EmojiGrid grid = new EmojiGrid(0, 138);
        // 138 = 17 full rows of 8 and 2 more.
        int top = EmojiGrid.HEADING + 17 * EmojiGrid.CELL + 1;
        assertEquals(new EmojiGrid.Hit(false, 137), grid.cellAt(EmojiGrid.CELL + 1, top));
        assertNull(grid.cellAt(2 * EmojiGrid.CELL + 1, top));
        assertNull(grid.cellAt(2, grid.contentHeight()));
        assertNull(grid.cellAt(-1, 20));
        assertNull(grid.cellAt(EmojiGrid.COLUMNS * EmojiGrid.CELL, 20));
    }

    @Test
    void cellPositionsAgreeWithHitTesting() {
        EmojiGrid grid = new EmojiGrid(5, 138);
        for (boolean recent : new boolean[] {true, false}) {
            for (int index : new int[] {0, 3, 9, 20}) {
                if (recent && index >= 5) {
                    continue;
                }
                EmojiGrid.Hit hit = grid.cellAt(grid.cellLeft(index) + 1, grid.cellTop(recent, index) + 1);
                assertEquals(new EmojiGrid.Hit(recent, index), hit);
            }
        }
    }

    @Test
    void scrollingStopsAtTheEnd() {
        EmojiGrid grid = new EmojiGrid(0, 138);
        assertEquals(grid.contentHeight() - 96, grid.maxScroll(96));
        assertEquals(0, new EmojiGrid(0, 8).maxScroll(200));
    }
}
