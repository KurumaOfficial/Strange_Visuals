package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsumableLayoutModelTest {

    private static final float ITEM = 18.0f;
    private static final int PADDING = 3;

    @Test
    void linePutsEveryItemInOneRow() {
        assertEquals(4, ConsumableLayoutModel.columns(ConsumableLayout.LINE, 4));
        assertEquals(1, ConsumableLayoutModel.rows(ConsumableLayout.LINE, 4, 4));
        assertEquals(78, ConsumableLayoutModel.panelWidth(4, ITEM, PADDING));
        assertEquals(24, ConsumableLayoutModel.panelHeight(1, ITEM, PADDING));
    }

    @Test
    void columnPutsEveryItemInOneColumn() {
        assertEquals(1, ConsumableLayoutModel.columns(ConsumableLayout.COLUMN, 3));
        assertEquals(3, ConsumableLayoutModel.rows(ConsumableLayout.COLUMN, 3, 1));
        assertEquals(24, ConsumableLayoutModel.panelWidth(1, ITEM, PADDING));
        assertEquals(60, ConsumableLayoutModel.panelHeight(3, ITEM, PADDING));
    }

    @Test
    void tableUsesTheSmallestSquareGrid() {
        assertEquals(2, ConsumableLayoutModel.columns(ConsumableLayout.TABLE, 4));
        assertEquals(2, ConsumableLayoutModel.rows(ConsumableLayout.TABLE, 4, 2));

        assertEquals(3, ConsumableLayoutModel.columns(ConsumableLayout.TABLE, 5));
        assertEquals(2, ConsumableLayoutModel.rows(ConsumableLayout.TABLE, 5, 3));

        assertEquals(3, ConsumableLayoutModel.columns(ConsumableLayout.TABLE, 9));
        assertEquals(3, ConsumableLayoutModel.rows(ConsumableLayout.TABLE, 9, 3));
    }
}
