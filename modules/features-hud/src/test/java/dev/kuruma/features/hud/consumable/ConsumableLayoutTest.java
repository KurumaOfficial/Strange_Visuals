package dev.kuruma.features.hud.consumable;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConsumableLayoutTest {
    @Test
    void itemSizeMatchesSoupScale() {
        assertEquals(18.0f, ConsumableRenderer.itemSize(1.0f), 0.0001f);
        assertEquals(10.0f, ConsumableRenderer.itemSize(0.5f), 0.0001f);
        assertEquals(34.0f, ConsumableRenderer.itemSize(2.0f), 0.0001f);
    }

    @Test
    void lineAndColumnUseItemCount() {
        assertEquals(4, ConsumableRenderer.columns(ConsumableLayout.LINE, 4));
        assertEquals(1, ConsumableRenderer.rows(ConsumableLayout.LINE, 4));
        assertEquals(1, ConsumableRenderer.columns(ConsumableLayout.COLUMN, 4));
        assertEquals(4, ConsumableRenderer.rows(ConsumableLayout.COLUMN, 4));
    }

    @Test
    void tableUsesSquareGrid() {
        assertEquals(1, ConsumableRenderer.columns(ConsumableLayout.TABLE, 1));
        assertEquals(1, ConsumableRenderer.rows(ConsumableLayout.TABLE, 1));
        assertEquals(2, ConsumableRenderer.columns(ConsumableLayout.TABLE, 4));
        assertEquals(2, ConsumableRenderer.rows(ConsumableLayout.TABLE, 4));
        assertEquals(3, ConsumableRenderer.columns(ConsumableLayout.TABLE, 5));
        assertEquals(2, ConsumableRenderer.rows(ConsumableLayout.TABLE, 5));
        assertEquals(3, ConsumableRenderer.columns(ConsumableLayout.TABLE, 9));
        assertEquals(3, ConsumableRenderer.rows(ConsumableLayout.TABLE, 9));
    }

    @Test
    void panelAddsPadding() {
        float size = ConsumableRenderer.itemSize(1.0f);
        assertEquals(4 * size + 6.0f, ConsumableRenderer.panelWidth(ConsumableLayout.LINE, 4, size), 0.0001f);
        assertEquals(size + 6.0f, ConsumableRenderer.panelHeight(ConsumableLayout.LINE, 4, size), 0.0001f);
        assertEquals(2 * size + 6.0f, ConsumableRenderer.panelWidth(ConsumableLayout.TABLE, 4, size), 0.0001f);
        assertEquals(2 * size + 6.0f, ConsumableRenderer.panelHeight(ConsumableLayout.TABLE, 4, size), 0.0001f);
    }
}
