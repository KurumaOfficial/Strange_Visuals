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
}
