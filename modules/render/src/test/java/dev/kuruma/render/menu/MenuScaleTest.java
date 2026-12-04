package dev.kuruma.render.menu;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Style 5's interface scale on the click menu: the fitted size times the scale, at most the screen's edges (ADR-0445). */
class MenuScaleTest {

    @Test
    void theScaleChangesTheFittedSizeAndNeverPassesTheScreen() {
        // The reference: min(fitPad * scale, fitRaw).
        assertEquals(1.0f, CatalogMenuScreen.menuScale(1.0f, 1.0f, 1.74f), 1e-6f);
        assertEquals(0.75f, CatalogMenuScreen.menuScale(1.0f, 0.75f, 1.74f), 1e-6f);
        assertEquals(1.5f, CatalogMenuScreen.menuScale(1.0f, 1.5f, 1.74f), 1e-6f);
        assertEquals(1.2f, CatalogMenuScreen.menuScale(1.0f, 1.5f, 1.2f), 1e-6f, "capped at the screen's edges");
        assertEquals(0.6f, CatalogMenuScreen.menuScale(0.8f, 0.75f, 0.9f), 1e-6f, "a small window shrinks too");
        assertEquals(0.9f, CatalogMenuScreen.menuScale(0.8f, 1.5f, 0.9f), 1e-6f);
    }
}
