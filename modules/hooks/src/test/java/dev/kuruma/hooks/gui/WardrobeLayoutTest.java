package dev.kuruma.hooks.gui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.gui.CosmeticsView.Bounds;
import org.junit.jupiter.api.Test;

/** Where the wardrobe's parts go (ADR-0476). */
final class WardrobeLayoutTest {

    @Test
    void aWideScreenHasTabsTheDollAndThreeColumnsOfCardsSideBySideInsideThePanel() {
        var layout = WardrobeLayout.fit(960, 540);
        assertNotNull(layout.tabs());
        assertEquals(780, layout.panel().width(), "the panel stops growing");
        assertEquals((960 - 780) / 2, layout.panel().x(), "centred");
        assertTrue(layout.tabs().right() < layout.doll().x());
        assertTrue(layout.doll().right() < layout.list().x());
        assertEquals(3, layout.columns());
        inside(layout.panel(), layout.tabs());
        inside(layout.panel(), layout.doll());
        inside(layout.panel(), layout.list());
        inside(layout.panel(), layout.search());
        assertEquals(layout.list().right(), layout.search().right(), "the search field sits over the cards");
        assertTrue(layout.search().bottom() <= layout.list().y());
        int cards = layout.columns() * layout.cardWidth() + (layout.columns() - 1) * WardrobeLayout.CARD_GAP;
        assertTrue(cards <= layout.list().width() - 4, "the cards leave room for the scroll bar");
    }

    @Test
    void theSmallestGuiDropsTheTabsAndStillFitsTheDollAndTwoColumns() {
        var layout = WardrobeLayout.fit(320, 240);
        assertNull(layout.tabs());
        assertTrue(layout.doll().width() >= 96);
        assertTrue(layout.columns() >= 1);
        assertTrue(layout.cardWidth() >= 60, "a card still holds a short name");
        assertTrue(layout.panel().x() >= 0 && layout.panel().right() <= 320);
        assertTrue(layout.panel().y() >= 0 && layout.panel().bottom() <= 240);
        assertTrue(layout.list().right() <= layout.panel().right() - 8);
    }

    @Test
    void aCommonGuiKeepsTheTabs() {
        var layout = WardrobeLayout.fit(480, 270);
        assertNotNull(layout.tabs(), "1920x1080 at GUI scale 4");
        assertTrue(layout.columns() >= 1);
        assertTrue(layout.list().width() >= 100);
    }

    private static void inside(Bounds outer, Bounds inner) {
        assertTrue(inner.x() >= outer.x() && inner.y() >= outer.y() && inner.right() <= outer.right()
            && inner.bottom() <= outer.bottom(), inner + " inside " + outer);
    }
}
