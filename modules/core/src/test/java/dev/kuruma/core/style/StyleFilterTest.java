package dev.kuruma.core.style;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StyleFilterTest {

    @Test
    void anUnrestrictedFilterAllowsEverythingAndRanksItEqually() {
        StyleFilter all = StyleFilter.all();
        assertFalse(all.restricted());
        assertTrue(all.allows("style3"));
        assertTrue(all.allows("anything_else"));
        assertEquals(0, all.rank("style9"));
        assertTrue(all.tokens().isEmpty());
    }

    @Test
    void aTokenCoversItsLayoutsAndNothingElse() {
        StyleFilter family = StyleFilter.only(List.of("style2"));
        assertTrue(family.allows("style2"));
        assertTrue(family.allows("style2_new"));
        assertFalse(family.allows("style20"), "a longer number is another style");
        assertFalse(family.allows("style1"));
        assertFalse(family.allows("style5_panel"));

        StyleFilter exact = StyleFilter.only(List.of("style2_new"));
        assertTrue(exact.allows("style2_new"));
        assertFalse(exact.allows("style2"), "a layout id opens only itself");
    }

    @Test
    void theRankIsThePositionInTheList() {
        StyleFilter filter = StyleFilter.only(List.of("style9", "style2", "style6"));
        assertEquals(0, filter.rank("style9"));
        assertEquals(1, filter.rank("style2_new"));
        assertEquals(2, filter.rank("style6"));
        assertEquals(Integer.MAX_VALUE, filter.rank("style1"));
    }

    @Test
    void noneAllowsNothing() {
        assertTrue(StyleFilter.none().restricted());
        assertFalse(StyleFilter.none().allows("style1"));
        assertFalse(StyleFilter.none().allows(""));
    }

    @Test
    void aListMustNameStylesInTheShapeOfStyleIds() {
        assertThrows(IllegalArgumentException.class, () -> StyleFilter.only(List.of()));
        assertThrows(IllegalArgumentException.class, () -> StyleFilter.only(List.of("Style1")));
        assertThrows(IllegalArgumentException.class, () -> StyleFilter.only(List.of("style1,style2")));
        assertThrows(IllegalArgumentException.class, () -> StyleFilter.only(List.of("")));
        assertThrows(IllegalArgumentException.class, () -> StyleFilter.only(java.util.Arrays.asList("style1", null)));
    }

    @Test
    void aDesignIsOnOfferWhenItsStyleOrALayoutOfItIsAllowed() {
        StyleFilter filter = StyleFilter.only(List.of("style3", "style2_new", "style6"));
        assertTrue(filter.allowsPalette("style3"));
        assertTrue(filter.allowsPalette("style6"));
        assertTrue(filter.allowsPalette("style2"), "a layout of style 2 is on offer, so is its palette");
        assertFalse(filter.allowsPalette("style1"));
        assertFalse(filter.allowsPalette("style20"), "a longer number is another style");
        assertTrue(StyleFilter.all().allowsPalette("style9"));
        assertFalse(StyleFilter.none().allowsPalette("style1"));
    }
}
