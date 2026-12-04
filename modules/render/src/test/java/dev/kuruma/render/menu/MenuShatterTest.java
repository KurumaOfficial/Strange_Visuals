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

    /** ADR-0404: the snapshot is copied from (0, 0), and the crop is found again by texture coordinates. */
    @Test
    void snapshotWindowAddressesExactlyTheCropPixels() {
        var crop = MenuShatter.crop(65, 30, 510, 300, 640, 360, 1280, 720);
        assertEquals(new MenuShatter.Crop(130, 60, 1150, 660), crop);
        var window = MenuShatter.Window.of(crop, 720);
        assertEquals(1150, window.width());
        assertEquals(660, window.height());
        // texture row 0 is the bottom of the screen; the sheet's top edge (v = vTop) is the crop's top row
        assertEquals(130.0f, window.uLeft() * window.width(), 1.0e-3f);
        assertEquals(1150.0f, window.uRight() * window.width(), 1.0e-3f);
        assertEquals(660.0f, window.vTop() * window.height(), 1.0e-3f);
        assertEquals(720 - 660.0f, window.vBottom() * window.height(), 1.0e-3f);
        assertEquals(crop.width(), (window.uRight() - window.uLeft()) * window.width(), 1.0e-3f);
        assertEquals(crop.height(), (window.vTop() - window.vBottom()) * window.height(), 1.0e-3f);
    }

    @Test
    void snapshotOfACropAtTheCornerIsTheWholeTexture() {
        var window = MenuShatter.Window.of(new MenuShatter.Crop(0, 0, 100, 100), 100);
        assertEquals(new MenuShatter.Window(100, 100, 0, 1, 1, 0), window);
    }
}
