package dev.kuruma.render;

import java.util.Arrays;

/**
 * The characters every glyph atlas holds: Latin with Latin-1 and both Latin Extended blocks (Czech,
 * Polish, Turkish, Romanian, Vietnamese names), Greek, the whole Cyrillic block with its historic and extra letters
 * and common punctuation - everything the English and Russian localisations and typical player and
 * server names need - and the
 * private-use glyphs of the style 6 icon faces.
 *
 * <p>Each character has a dense slot number, so per-character tables are flat arrays and a lookup is
 * one array read. A character outside the set draws as {@link #FALLBACK}.
 */
final class CharacterSet {

    /** Drawn in place of any character outside the set. */
    static final int FALLBACK = '?';

    /** First and end (exclusive) code point of every range, in ascending order. */
    private static final int[][] RANGES = {
        {0x20, 0x7F},
        {0xA0, 0x250},
        {0x370, 0x400},
        {0x400, 0x500},
        {0x1E00, 0x1F00},
        {0x2010, 0x2028},
        {0x2030, 0x203B},
        {0x20AC, 0x20AD},
        {0x2116, 0x2117},
        {0x2122, 0x2123},
        {0x2190, 0x2195},
        {0xE000, 0xE0B8},
        {0xE900, 0xE941},
    };

    private static final short[] SLOTS;
    private static final int SIZE;

    static {
        int last = RANGES[RANGES.length - 1][1];
        short[] slots = new short[last];
        Arrays.fill(slots, (short) -1);
        int next = 0;
        for (int[] range : RANGES) {
            for (int codePoint = range[0]; codePoint < range[1]; codePoint++) {
                slots[codePoint] = (short) next++;
            }
        }
        SLOTS = slots;
        SIZE = next;
    }

    private CharacterSet() {
    }

    /** How many characters the set holds. */
    static int size() {
        return SIZE;
    }

    /** The slot of {@code codePoint}, or the fallback's slot when it is outside the set. */
    static int slot(int codePoint) {
        if (codePoint >= 0 && codePoint < SLOTS.length) {
            int slot = SLOTS[codePoint];
            if (slot >= 0) {
                return slot;
            }
        }
        return SLOTS[FALLBACK];
    }

    /** The ranges, as {@code {first, end}} pairs. */
    static int[][] ranges() {
        return RANGES;
    }
}
