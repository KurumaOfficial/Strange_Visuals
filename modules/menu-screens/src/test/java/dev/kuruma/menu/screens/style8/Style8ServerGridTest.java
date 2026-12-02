package dev.kuruma.menu.screens.style8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The page, the paging and the selection of style 8's server list (ADR-0292). */
class Style8ServerGridTest {

    @Test
    void aWideWindowStandsFourAcrossAndANarrowOneThree() {
        assertEquals(4, Style8ServerGrid.layout(960, 540).cols());
        assertEquals(3, Style8ServerGrid.layout(700, 540).cols());
        assertEquals(3, Style8ServerGrid.layout(480, 270).cols());
    }

    @Test
    void theCardsFillTheGridAndNoneIsShorterThanItsTextsNeed() {
        for (int[] size : new int[][] {{480, 270}, {640, 360}, {960, 540}, {1280, 720}, {960, 200}}) {
            Style8ServerGrid.Layout grid = Style8ServerGrid.layout(size[0], size[1]);
            assertTrue(grid.rows() >= 1);
            assertTrue(grid.cardHeight() >= Style8ServerGrid.CARD_MIN_HEIGHT - 0.01F, "card height at " + size[1]);
            float right = grid.cardX(grid.cols() - 1) + grid.cardWidth();
            assertEquals(size[0] - Style8ServerGrid.MARGIN, right, 0.01F, "the last column ends at the margin");
            float bottom = grid.cardY(grid.rows() - 1) + grid.cardHeight();
            assertTrue(bottom <= size[1] - Style8ServerGrid.GRID_FOOT + 0.01F || size[1] < 150, "above the buttons at " + size[1]);
        }
    }

    @Test
    void pagesAreCountedAndKept() {
        assertEquals(1, Style8ServerGrid.pages(0, 28));
        assertEquals(1, Style8ServerGrid.pages(28, 28));
        assertEquals(2, Style8ServerGrid.pages(29, 28));
        assertEquals(1, Style8ServerGrid.pageOf(28, 28));
        assertEquals(0, Style8ServerGrid.pageOf(-1, 28));
        assertEquals(1, Style8ServerGrid.clampPage(5, 40, 28));
        assertEquals(0, Style8ServerGrid.clampPage(-2, 40, 28));
    }

    @Test
    void anArrowKeyMovesTheSelectionAndStaysInTheList() {
        assertEquals(-1, Style8ServerGrid.move(-1, 1, 0));
        assertEquals(0, Style8ServerGrid.move(-1, 4, 5));
        assertEquals(1, Style8ServerGrid.move(0, 1, 5));
        assertEquals(0, Style8ServerGrid.move(0, -1, 5));
        assertEquals(4, Style8ServerGrid.move(0, 4, 5));
        assertEquals(4, Style8ServerGrid.move(4, 4, 5));
    }

    @Test
    void thePingTakesItsColourFromHowFastTheAnswerCame() {
        assertEquals(0x64748B, Style8ServerGrid.pingColor(-1L));
        assertEquals(0x34D399, Style8ServerGrid.pingColor(30L));
        assertEquals(0xFBBF24, Style8ServerGrid.pingColor(120L));
        assertEquals(0xF87171, Style8ServerGrid.pingColor(260L));
    }

    @Test
    void aLongNameIsCutWithAnEllipsisAndAShortOneIsLeftAlone() {
        java.util.function.ToDoubleFunction<String> width = s -> s.length() * 5.0;
        assertEquals("play.example.net", Style8ServerGrid.fit("play.example.net", 100.0F, width));
        String cut = Style8ServerGrid.fit("a-very-long-server-name.example.net", 60.0F, width);
        assertTrue(cut.endsWith("..."), cut);
        assertTrue(width.applyAsDouble(cut) <= 60.0, cut);
        assertEquals("...", Style8ServerGrid.fit("abcdef", 3.0F, width));
    }

    @Test
    void theCutNeverFallsInsideACharacterOfTwoChars() {
        java.util.function.ToDoubleFunction<String> width = s -> s.length() * 5.0;
        String name = "ab\uD83D\uDE00cdefgh";
        for (float room = 10.0F; room < 60.0F; room += 5.0F) {
            String cut = Style8ServerGrid.fit(name, room, width);
            for (int i = 0; i < cut.length(); i++) {
                char c = cut.charAt(i);
                assertTrue(!Character.isHighSurrogate(c) || i + 1 < cut.length() && Character.isLowSurrogate(cut.charAt(i + 1)),
                    "room " + room + ": " + cut);
                assertTrue(!Character.isLowSurrogate(c) || i > 0 && Character.isHighSurrogate(cut.charAt(i - 1)),
                    "room " + room + ": " + cut);
            }
        }
    }
}
