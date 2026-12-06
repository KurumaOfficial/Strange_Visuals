package dev.kuruma.menu.screens.style8;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Style8VanillaInitialsTest {

    @Test
    void theVersionLineTakesTheFirstLetterOfEachWordOfTheClientsName() {
        assertEquals("NC", Style8VanillaTitleScreen.initials("Night Client"));
        assertEquals("KV", Style8VanillaTitleScreen.initials("  kuruma   visuals "));
        assertEquals("K", Style8VanillaTitleScreen.initials("Kuruma"));
        assertEquals("", Style8VanillaTitleScreen.initials("   "));
    }
}
