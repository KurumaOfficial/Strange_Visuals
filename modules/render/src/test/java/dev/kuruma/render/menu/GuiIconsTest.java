package dev.kuruma.render.menu;

import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import org.junit.jupiter.api.Test;

/** The dock's page, search, key and bin glyphs are all in style 6's 2.0 icon face and have width. */
class GuiIconsTest {
    @Test
    void dockGlyphsAreCovered() {
        for (String glyph : new String[] {"", "", "", "", "", "", "", "",
            ""}) {
            assertTrue(Fonts.covers(FontFamily.STYLE6_GUI_ICONS, glyph), Integer.toHexString(glyph.codePointAt(0)));
            assertTrue(Fonts.width(FontFamily.STYLE6_GUI_ICONS, 12, glyph) > 0, Integer.toHexString(glyph.codePointAt(0)));
        }
    }

    /** The key screen's and the start screens' glyphs (ADR-0256) are in the 2.0 face too. */
    @Test
    void keyScreenAndStartScreenGlyphsAreCovered() {
        for (int code : new int[] {0xE0AE, 0xE0B0, 0xE095, 0xE043, 0xE082, 0xE037, 0xE066, 0xE0AA, 0xE054, 0xE053,
            0xE0B7, 0xE04E, 0xE057, 0xE051, 0xE075}) {
            String glyph = new String(Character.toChars(code));
            assertTrue(Fonts.covers(FontFamily.STYLE6_GUI_ICONS, glyph), Integer.toHexString(code));
            assertTrue(Fonts.width(FontFamily.STYLE6_GUI_ICONS, 8, glyph) > 0, Integer.toHexString(code));
        }
    }
}
