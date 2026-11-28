package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.WaypointIcon;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

final class WaypointMarksTest {

    @Test
    void everySymbolHasItsOwnGlyphInTheIconFace() {
        Set<String> glyphs = new HashSet<>();
        for (WaypointIcon icon : WaypointIcon.values()) {
            String glyph = WaypointMarks.glyph(icon);
            assertTrue(glyphs.add(glyph), icon.id());
            assertTrue(Fonts.covers(FontFamily.STYLE6_ICONS, glyph), icon.id());
            assertTrue(Fonts.width(FontFamily.STYLE6_ICONS, 9, glyph) > 0, icon.id());
        }
        assertEquals("", WaypointMarks.glyph(WaypointIcon.HOME));
        assertEquals("", WaypointMarks.glyph(WaypointIcon.DEATH));
    }

    @Test
    void pointerSizeKeepsBothDimensionsInHundredTwentyEighths() {
        int packed = Style7RectElement.pointerSize(16 * 0.84f, 6.5f * 0.84f);
        assertEquals(Math.round(16 * 0.84f * 128), packed & 0xFFFF);
        assertEquals(Math.round(6.5f * 0.84f * 128), packed >>> 16);
        assertEquals(0xFFFF, Style7RectElement.pointerSize(900, 0) & 0xFFFF);
        assertEquals(0, Style7RectElement.pointerSize(-1, 0));
    }
}
