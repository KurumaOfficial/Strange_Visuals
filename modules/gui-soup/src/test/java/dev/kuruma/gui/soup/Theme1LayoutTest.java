package dev.kuruma.gui.soup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Theme1LayoutTest {

    @Test
    void atTheGoldenViewportTheMenuMatchesTheSpecification() {
        assertEquals(52, Theme1Layout.menuX(427));
        assertEquals(4, Theme1Layout.menuY(240));
    }

    @Test
    void aViewportSmallerThanTheMenuStartsAtTheOrigin() {
        assertEquals(0, Theme1Layout.menuX(320));
        assertEquals(0, Theme1Layout.menuY(200));
    }

    @Test
    void cardsFormTwoColumns() {
        int menuX = 52;
        int menuY = 4;

        assertEquals(94, Theme1Layout.cardX(menuX, 0));
        assertEquals(234, Theme1Layout.cardX(menuX, 1));
        assertEquals(42, Theme1Layout.cardY(menuY, 0, 0));
        assertEquals(72, Theme1Layout.cardY(menuY, 1, 0));
    }

    @Test
    void rowsAndContentHeightFollowTheCardStep() {
        assertEquals(0, Theme1Layout.rows(0));
        assertEquals(1, Theme1Layout.rows(1));
        assertEquals(1, Theme1Layout.rows(2));
        assertEquals(2, Theme1Layout.rows(3));
        assertEquals(0, Theme1Layout.contentHeight(0));
        assertEquals(24, Theme1Layout.contentHeight(1));
        assertEquals(54, Theme1Layout.contentHeight(3));
        assertEquals(84, Theme1Layout.contentHeight(5));
    }

    @Test
    void scrollIsClampedToTheContent() {
        assertEquals(0, Theme1Layout.maxScroll(0));
        assertEquals(0, Theme1Layout.maxScroll(12));
        assertEquals(9, Theme1Layout.maxScroll(14));
        assertEquals(99, Theme1Layout.maxScroll(20));
        assertEquals(0, Theme1Layout.clampScroll(-5, 20));
        assertEquals(99, Theme1Layout.clampScroll(500, 20));
    }

    @Test
    void theRailHitTestFindsEachRow() {
        int menuX = 52;
        int menuY = 4;

        assertEquals(0, Theme1Layout.railAt(60, 40, menuX, menuY));
        assertEquals(1, Theme1Layout.railAt(60, 64, menuX, menuY));
        assertEquals(-1, Theme1Layout.railAt(10, 40, menuX, menuY));
    }

    @Test
    void theCardHitTestFollowsColumnsAndScroll() {
        int menuX = 52;
        int menuY = 4;

        assertEquals(0, Theme1Layout.cardAt(100, 50, menuX, menuY, 3, 0));
        assertEquals(1, Theme1Layout.cardAt(240, 50, menuX, menuY, 3, 0));
        assertEquals(2, Theme1Layout.cardAt(100, 80, menuX, menuY, 3, 0));
        assertEquals(-1, Theme1Layout.cardAt(100, 200, menuX, menuY, 3, 0));
    }
}
