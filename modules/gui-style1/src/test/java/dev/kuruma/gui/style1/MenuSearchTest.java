package dev.kuruma.gui.style1;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MenuSearchTest {

    @Test
    void matchingIsCaseInsensitive() {
        String haystack = MenuSearch.normalise("Feature Fog Name");

        assertTrue(MenuSearch.matches(haystack, MenuSearch.normalise("fog")));
        assertTrue(MenuSearch.matches(haystack, MenuSearch.normalise("FEATURE")));
        assertFalse(MenuSearch.matches(haystack, MenuSearch.normalise("time")));
    }

    @Test
    void anEmptyQueryMatchesEverything() {
        assertTrue(MenuSearch.matches(MenuSearch.normalise("anything"), ""));
        assertTrue(MenuSearch.matches("anything", MenuSearch.normalise(null)));
    }

    @Test
    void cyrillicTextIsLowercased() {
        String haystack = MenuSearch.normalise("Туман и время");

        assertTrue(MenuSearch.matches(haystack, MenuSearch.normalise("ТУМ")));
        assertTrue(MenuSearch.matches(haystack, MenuSearch.normalise("врем")));
    }
}
