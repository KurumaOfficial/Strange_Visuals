package dev.kuruma.menu.screens.style7;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class Style7ExitSliderTest {

    @Test
    void theHandleFollowsThePointerWithinItsTrack() {
        Style7ExitSlider slider = new Style7ExitSlider();
        slider.grab(110.0f, 100.0f);
        assertTrue(slider.held());
        slider.drag(110.0f + 160.0f, 100.0f, 320.0f);
        assertEquals(0.5f, slider.progress());
        slider.drag(-500.0f, 100.0f, 320.0f);
        assertEquals(0.0f, slider.progress());
        slider.drag(900.0f, 100.0f, 320.0f);
        assertEquals(1.0f, slider.progress());
    }

    @Test
    void letGoBeforeNineTenthsItSlidesBackAndNeverQuits() {
        Style7ExitSlider slider = new Style7ExitSlider();
        slider.grab(0.0f, 0.0f);
        slider.drag(0.89f * 320.0f, 0.0f, 320.0f);
        slider.release(1_000);
        assertFalse(slider.held());
        assertFalse(slider.update(1_160));
        assertTrue(slider.progress() > 0.0f && slider.progress() < 0.89f);
        assertFalse(slider.update(1_320));
        assertEquals(0.0f, slider.progress());
        assertFalse(slider.update(5_000));
    }

    @Test
    void letGoAtNineTenthsItRunsToTheEndAndQuitsOnce() {
        Style7ExitSlider slider = new Style7ExitSlider();
        slider.grab(0.0f, 0.0f);
        slider.drag(0.9f * 320.0f, 0.0f, 320.0f);
        slider.release(2_000);
        assertTrue(slider.held(), "running on to quit counts as held");
        assertFalse(slider.update(2_080));
        assertTrue(slider.update(2_160));
        assertEquals(1.0f, slider.progress());
        assertFalse(slider.update(2_200));
    }

    @Test
    void backgroundsAreStoredByTheirNumber() {
        assertEquals("1", Style7Backgrounds.id(0));
        assertEquals("11", Style7Backgrounds.id(10));
        assertEquals(10, Style7Backgrounds.index("11"));
        assertEquals(0, Style7Backgrounds.index("12"));
        assertEquals(0, Style7Backgrounds.index("summer"));
    }
}
