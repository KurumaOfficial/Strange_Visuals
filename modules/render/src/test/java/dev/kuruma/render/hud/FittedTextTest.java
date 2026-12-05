package dev.kuruma.render.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class FittedTextTest {

    /** One unit a code point, so widths are easy to read. */
    private static double width(String text) {
        return text.codePointCount(0, text.length());
    }

    @Test
    void keepsTextThatFits() {
        String title = "Skyfall";
        assertSame(title, FittedText.cut(title, 7, FittedTextTest::width));
        assertSame("", FittedText.cut("", 0, FittedTextTest::width));
    }

    @Test
    void cutsWithAnEllipsisAndNoTrailingSpace() {
        assertEquals("slava…", FittedText.cut("slava marlow", 6, FittedTextTest::width));
        // "slava " would leave a space before the ellipsis: it is dropped.
        assertEquals("slava…", FittedText.cut("slava marlow", 7, FittedTextTest::width));
        assertEquals("slava m…", FittedText.cut("slava marlow", 8, FittedTextTest::width));
    }

    @Test
    void neverSplitsASurrogatePair() {
        assertEquals("ab…", FittedText.cut("ab🚀cd", 3, FittedTextTest::width));
        assertEquals("ab🚀…", FittedText.cut("ab🚀cd", 4, FittedTextTest::width));
    }

    @Test
    void givesUpWhenNothingFits() {
        assertEquals("", FittedText.cut("long", 0.5f, FittedTextTest::width));
    }
}
