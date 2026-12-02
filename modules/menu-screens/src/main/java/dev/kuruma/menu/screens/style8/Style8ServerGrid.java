package dev.kuruma.menu.screens.style8;

/**
 * The numbers behind style 8's server list (ADR-0292): how the cards stand on a page, how many pages
 * there are, which page holds a card and where the selection goes when an arrow key is pressed. No game
 * classes, so a test can drive it. Sizes are GUI pixels.
 */
final class Style8ServerGrid {

    static final float MARGIN = 24.0F;
    static final float GRID_TOP = 46.0F;
    /** What is left under the grid for the row of buttons. */
    static final float GRID_FOOT = 48.0F;
    static final float GAP_X = 10.0F;
    static final float GAP_Y = 8.0F;
    /** The shortest card; its texts (name, two lines of description, address) need this much. */
    static final float CARD_MIN_HEIGHT = 56.0F;
    /** From this much room for the grid the cards stand four across, below it three. */
    static final float WIDE_GRID = 760.0F;

    private Style8ServerGrid() {
    }

    /** The page's frame: {@code cols} by {@code rows} cards of {@code cardWidth} by {@code cardHeight}. */
    record Layout(int cols, int rows, float cardWidth, float cardHeight, float left, float top, float width, float height) {

        int perPage() {
            return cols * rows;
        }

        /** The left edge of the card in column {@code col}. */
        float cardX(int col) {
            return left + col * (cardWidth + GAP_X);
        }

        /** The top edge of the card in row {@code row}. */
        float cardY(int row) {
            return top + row * (cardHeight + GAP_Y);
        }
    }

    static Layout layout(int width, int height) {
        float gridWidth = Math.max(60.0F, width - MARGIN * 2);
        float gridHeight = Math.max(CARD_MIN_HEIGHT, height - GRID_TOP - GRID_FOOT);
        int cols = gridWidth >= WIDE_GRID ? 4 : 3;
        int rows = Math.max(1, (int) Math.floor((gridHeight + GAP_Y) / (CARD_MIN_HEIGHT + GAP_Y)));
        float cardWidth = (gridWidth - GAP_X * (cols - 1)) / cols;
        float cardHeight = (gridHeight - GAP_Y * (rows - 1)) / rows;
        return new Layout(cols, rows, cardWidth, cardHeight, MARGIN, GRID_TOP, gridWidth, gridHeight);
    }

    /** How many pages {@code items} cards take, at least one. */
    static int pages(int items, int perPage) {
        return Math.max(1, (items + perPage - 1) / Math.max(1, perPage));
    }

    /** The page that holds card {@code index}. */
    static int pageOf(int index, int perPage) {
        return index < 0 ? 0 : index / Math.max(1, perPage);
    }

    /** {@code page} kept between the first page and the last. */
    static int clampPage(int page, int items, int perPage) {
        return Math.max(0, Math.min(page, pages(items, perPage) - 1));
    }

    /**
     * Where an arrow key takes the selection: {@code step} cards forward or back (one for left and right, a
     * row for up and down). With nothing chosen yet any arrow chooses the first card; a step that would
     * leave the list stays where it is.
     */
    static int move(int selected, int step, int items) {
        if (items <= 0) {
            return -1;
        }
        if (selected < 0) {
            return 0;
        }
        int next = selected + step;
        return next < 0 || next >= items ? selected : next;
    }

    /** The colour of the ping reading: grey while asking, green below 120 ms, amber below 260, then red. */
    static int pingColor(long ping) {
        if (ping < 0L) {
            return 0x64748B;
        }
        if (ping < 120L) {
            return 0x34D399;
        }
        if (ping < 260L) {
            return 0xFBBF24;
        }
        return 0xF87171;
    }

    /**
     * {@code text} cut so that it is no wider than {@code room} (as {@code measure} measures a string), with an
     * ellipsis in place of what was cut; the text itself when it fits. The cut falls between characters, never
     * inside an emoji or another character of two chars, which server names are full of.
     */
    static String fit(String text, float room, java.util.function.ToDoubleFunction<String> measure) {
        if (measure.applyAsDouble(text) <= room) {
            return text;
        }
        String ellipsis = "...";
        int end = text.length();
        while (end > 0 && measure.applyAsDouble(text.substring(0, end).stripTrailing() + ellipsis) > room) {
            end = text.offsetByCodePoints(end, -1);
        }
        return end <= 0 ? ellipsis : text.substring(0, end).stripTrailing() + ellipsis;
    }
}
