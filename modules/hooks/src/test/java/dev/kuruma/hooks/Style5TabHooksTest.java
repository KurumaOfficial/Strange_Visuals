package dev.kuruma.hooks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

final class Style5TabHooksTest {

    @Test
    void theOpeningEasesOutAndStaysInRange() {
        assertEquals(0, Style5TabHooks.easeOutCubic(-1));
        assertEquals(0, Style5TabHooks.easeOutCubic(0));
        assertEquals(0.875f, Style5TabHooks.easeOutCubic(0.5f), 1e-6);
        assertEquals(1, Style5TabHooks.easeOutCubic(1));
        assertEquals(1, Style5TabHooks.easeOutCubic(3));
    }

    @Test
    void theListSlidesFromJustAboveTheScreen() {
        assertEquals(108, Style5TabHooks.slide(0, true, 100), 1e-6);
        assertEquals(54, Style5TabHooks.slide(0.5f, true, 100), 1e-6);
        assertEquals(0, Style5TabHooks.slide(1, true, 100), 1e-6);
        assertEquals(Style5TabHooks.FIRST_SLIDE, Style5TabHooks.slide(0, false, 100), 1e-6);
    }

    @Test
    void withoutTheSettingNothingIsSwallowed() {
        assertFalse(Style5TabHooks.fill(0, 0, 10, 10));
    }
}
