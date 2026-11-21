package dev.kuruma.hooks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

final class SystemTabViewTest {

    @Test
    void fitsTheRequestedColumnsToTheVisibleEntriesAndViewport() {
        assertEquals(4, SystemTabView.columnCount(4, 80, 500, 90));
        assertEquals(3, SystemTabView.columnCount(4, 3, 500, 90));
        assertEquals(2, SystemTabView.columnCount(8, 80, 250, 90));
        assertEquals(1, SystemTabView.columnCount(8, 0, 250, 90));
    }

    @Test
    void slidesInAndOutUsingElapsedTime() {
        var animation = new SystemTabView();
        animation.update(true, 2f, 1L);
        assertEquals(-300f, animation.offset(), 0.001f);
        animation.update(true, 2f, 250_000_001L);
        assertEquals(-150f, animation.offset(), 0.001f);
        animation.update(false, 2f, 500_000_001L);
        assertTrue(animation.closing());
        assertEquals(0f, animation.offset(), 0.001f);
        animation.update(false, 2f, 750_000_001L);
        assertEquals(-150f, animation.offset(), 0.001f);
        animation.update(false, 2f, 1_000_000_001L);
        assertFalse(animation.closing());
    }

    @Test
    void coloursTheNumericPingAtTheReferenceThresholds() {
        assertEquals("?", SystemTabView.ping(0));
        assertEquals("155", SystemTabView.ping(155));
        assertEquals(0xFFAAAAAA, SystemTabView.pingColor(-1));
        assertEquals(0xFF00FF00, SystemTabView.pingColor(74));
        assertEquals(0xFF55FF55, SystemTabView.pingColor(75));
        assertEquals(0xFFFFFF00, SystemTabView.pingColor(150));
        assertEquals(0xFFFF5555, SystemTabView.pingColor(300));
        assertEquals(0xFFFF0000, SystemTabView.pingColor(600));
    }
}
