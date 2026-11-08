package dev.kuruma.features.hud.inventory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InventoryLayoutTest {
    @Test
    void panelMatchesSoupDimensions() {
        assertEquals(123, InventoryRenderer.DEFAULT_WIDTH);
        assertEquals(60, InventoryRenderer.DEFAULT_HEIGHT);
        assertEquals(27, InventoryRenderer.TOTAL_ITEMS);
        assertEquals(9, InventoryRenderer.ITEMS_PER_ROW);
        assertEquals(13, InventoryRenderer.ITEM_STEP);
        assertEquals(4, InventoryRenderer.ITEM_PADDING);
        assertEquals(47, InventoryRenderer.CONTENT_HEIGHT);
        assertEquals(63, InventoryRenderer.panelHeight(true));
        assertEquals(47, InventoryRenderer.panelHeight(false));
        assertEquals(16, InventoryRenderer.contentTop(true));
        assertEquals(0, InventoryRenderer.contentTop(false));
    }

    @Test
    void slotsFillNineColumnsAndThreeRows() {
        assertEquals(4, InventoryRenderer.slotX(0));
        assertEquals(17, InventoryRenderer.slotX(1));
        assertEquals(108, InventoryRenderer.slotX(8));
        assertEquals(4, InventoryRenderer.slotX(9));
        assertEquals(108, InventoryRenderer.slotX(26));

        assertEquals(4, InventoryRenderer.slotY(0));
        assertEquals(4, InventoryRenderer.slotY(8));
        assertEquals(17, InventoryRenderer.slotY(9));
        assertEquals(30, InventoryRenderer.slotY(26));
    }
}
