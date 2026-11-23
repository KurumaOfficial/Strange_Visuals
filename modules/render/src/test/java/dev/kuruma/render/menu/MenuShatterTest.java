package dev.kuruma.render.menu;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MenuShatterTest {
    @Test
    void cropsInFramebufferPixelsAndClampsTheEdges() {
        assertEquals(new MenuShatter.Crop(30, 50, 230, 150), MenuShatter.crop(15, 25, 100, 50, 400, 225, 800, 450));
        assertEquals(new MenuShatter.Crop(0, 20, 20, 100), MenuShatter.crop(-3, 10, 13, 100, 50, 50, 100, 100));
    }

    @Test
    void shardsRetainOpacityBeforeFadingWithoutAnAlphaJump() {
        assertEquals(255, MenuShatter.fade(0f));
        assertEquals(255, MenuShatter.fade(1f));
        assertTrue(MenuShatter.fade(2.0f) > MenuShatter.fade(2.4f));
        assertEquals(0, MenuShatter.fade(2.6f));
    }
}
