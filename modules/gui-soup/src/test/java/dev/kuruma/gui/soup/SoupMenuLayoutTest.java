package dev.kuruma.gui.soup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Theme1LayoutTest {

    @Test
    void atTheGoldenViewportTheMenuMatchesTheSpecification() {
        assertEquals(52, SoupMenuLayout.menuX(427));
        assertEquals(4, SoupMenuLayout.menuY(240));
    }

    @Test
    void aViewportSmallerThanTheMenuStartsAtTheOrigin() {
        assertEquals(0, SoupMenuLayout.menuX(320));
        assertEquals(0, SoupMenuLayout.menuY(200));
    }

    @Test
    void cardsFormTwoColumns() {
        int menuX = 52;
        int menuY = 4;

        assertEquals(94, SoupMenuLayout.cardX(menuX, 0));
        assertEquals(234, SoupMenuLayout.cardX(menuX, 1));
        assertEquals(42, SoupMenuLayout.cardY(menuY, 0, 0));
        assertEquals(72, SoupMenuLayout.cardY(menuY, 1, 0));
    }

    @Test
    void rowsAndContentHeightFollowTheCardStep() {
        assertEquals(0, SoupMenuLayout.rows(0));
        assertEquals(1, SoupMenuLayout.rows(1));
        assertEquals(1, SoupMenuLayout.rows(2));
        assertEquals(2, SoupMenuLayout.rows(3));
        assertEquals(0, SoupMenuLayout.contentHeight(0));
        assertEquals(24, SoupMenuLayout.contentHeight(1));
        assertEquals(54, SoupMenuLayout.contentHeight(3));
        assertEquals(84, SoupMenuLayout.contentHeight(5));
    }

    @Test
    void scrollIsClampedToTheContent() {
        assertEquals(0, SoupMenuLayout.maxScroll(0));
        assertEquals(0, SoupMenuLayout.maxScroll(12));
        assertEquals(9, SoupMenuLayout.maxScroll(14));
        assertEquals(99, SoupMenuLayout.maxScroll(20));
        assertEquals(0, SoupMenuLayout.clampScroll(-5, 20));
        assertEquals(99, SoupMenuLayout.clampScroll(500, 20));
    }

    @Test
    void theRailHitTestFindsEachRow() {
        int menuX = 52;
        int menuY = 4;

        assertEquals(0, SoupMenuLayout.railAt(60, 40, menuX, menuY));
        assertEquals(1, SoupMenuLayout.railAt(60, 64, menuX, menuY));
        assertEquals(-1, SoupMenuLayout.railAt(10, 40, menuX, menuY));
    }

    @Test
    void theCardHitTestFollowsColumnsAndScroll() {
        int menuX = 52;
        int menuY = 4;

        assertEquals(0, SoupMenuLayout.cardAt(100, 50, menuX, menuY, 3, 0));
        assertEquals(1, SoupMenuLayout.cardAt(240, 50, menuX, menuY, 3, 0));
        assertEquals(2, SoupMenuLayout.cardAt(100, 80, menuX, menuY, 3, 0));
        assertEquals(-1, SoupMenuLayout.cardAt(100, 200, menuX, menuY, 3, 0));
    }
}
