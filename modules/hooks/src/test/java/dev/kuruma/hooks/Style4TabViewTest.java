package dev.kuruma.hooks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

final class Style4TabViewTest {

    @Test
    void fitsTheRequestedColumnsToTheVisibleEntriesAndViewport() {
        assertEquals(4, Style4TabView.columnCount(4, 80, 500, 90));
        assertEquals(3, Style4TabView.columnCount(4, 3, 500, 90));
        assertEquals(2, Style4TabView.columnCount(8, 80, 250, 90));
        assertEquals(1, Style4TabView.columnCount(8, 0, 250, 90));
    }

    @Test
    void slidesInAndOutUsingElapsedTime() {
        var animation = new Style4TabView();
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
        assertEquals("?", Style4TabView.ping(0));
        assertEquals("155", Style4TabView.ping(155));
        assertEquals(0xFFAAAAAA, Style4TabView.pingColor(-1));
        assertEquals(0xFF00FF00, Style4TabView.pingColor(74));
        assertEquals(0xFF55FF55, Style4TabView.pingColor(75));
        assertEquals(0xFFFFFF00, Style4TabView.pingColor(150));
        assertEquals(0xFFFF5555, Style4TabView.pingColor(300));
        assertEquals(0xFFFF0000, Style4TabView.pingColor(600));
    }
}
