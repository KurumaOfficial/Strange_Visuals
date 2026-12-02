package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

/** Slots are dense, distinct and fall back to the question mark. */
class CharacterSetTest {

    @Test
    void latinCyrillicAndPunctuationHaveTheirOwnSlots() {
        assertEquals(0, CharacterSet.slot(' '));
        assertNotEquals(CharacterSet.slot('?'), CharacterSet.slot('Ж'));
        assertNotEquals(CharacterSet.slot('?'), CharacterSet.slot('—'));
        assertNotEquals(CharacterSet.slot('?'), CharacterSet.slot('№'));
    }

    @Test
    void latinDiacriticsOfOtherLanguagesAreNotTheFallback() {
        int fallback = CharacterSet.slot(CharacterSet.FALLBACK);
        for (char c : "čžšřěůłńśżźąęőűğıİșțăâîđơưạếỳÿŒœǎÑñ".toCharArray()) {
            assertNotEquals(fallback, CharacterSet.slot(c), "U+" + Integer.toHexString(c));
        }
        assertNotEquals(fallback, CharacterSet.slot('ґ'));
        assertNotEquals(fallback, CharacterSet.slot('Ω'));
    }

    @Test
    void anythingElseDrawsAsTheFallback() {
        int fallback = CharacterSet.slot(CharacterSet.FALLBACK);
        assertEquals(fallback, CharacterSet.slot(0x4E2D));
        assertEquals(fallback, CharacterSet.slot(0x1F600));
        assertEquals(fallback, CharacterSet.slot(-1));
    }

    @Test
    void everySlotIsUsedOnce() {
        boolean[] seen = new boolean[CharacterSet.size()];
        for (int[] range : CharacterSet.ranges()) {
            for (int codePoint = range[0]; codePoint < range[1]; codePoint++) {
                int slot = CharacterSet.slot(codePoint);
                assertEquals(false, seen[slot], "slot " + slot);
                seen[slot] = true;
            }
        }
    }
}
