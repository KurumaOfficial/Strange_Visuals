package dev.kuruma.features.client;

/**
 * Where the cells of the emoji palette lie: a "recent" section above the whole catalogue, each a
 * heading and rows of {@link #COLUMNS} cells. Coordinates are in GUI units from the top left of the
 * scrolled content. Pure arithmetic, so the palette's clicks can be tested without a screen.
 */
public final class EmojiGrid {

    /** Cells in a row. */
    public static final int COLUMNS = 8;
    /** Side of a cell. */
    public static final int CELL = 16;
    /** Height of a section heading. */
    public static final int HEADING = 11;
    /** Most recently used emoji kept. */
    public static final int RECENT_LIMIT = 12;

    /** A cell: in the recent section or in the whole catalogue, and its place in that list. */
    public record Hit(boolean recent, int index) {
    }

    private final int recent;
    private final int total;

    /** A grid with {@code recent} emoji in the recent section (it is left out when 0) and {@code total} in the catalogue. */
    public EmojiGrid(int recent, int total) {
        this.recent = recent;
        this.total = total;
    }

    private static int rows(int count) {
        return (count + COLUMNS - 1) / COLUMNS;
    }

    private int recentHeight() {
        return recent == 0 ? 0 : HEADING + rows(recent) * CELL;
    }

    /** Top of the heading of the whole catalogue. */
    public int allTop() {
        return recentHeight();
    }

    /** Height of everything. */
    public int contentHeight() {
        return recentHeight() + HEADING + rows(total) * CELL;
    }

    /** Top of the cell {@code index} of the recent section, or of the catalogue. */
    public int cellTop(boolean inRecent, int index) {
        return inRecent ? HEADING + index / COLUMNS * CELL : allTop() + HEADING + index / COLUMNS * CELL;
    }

    /** Left of the cell {@code index} in its row. */
    public int cellLeft(int index) {
        return index % COLUMNS * CELL;
    }

    /** The cell at this point, or {@code null} for a heading, a gap past the last cell or outside. */
    public Hit cellAt(double x, double y) {
        if (x < 0 || x >= COLUMNS * CELL || y < 0) {
            return null;
        }
        int column = (int) (x / CELL);
        if (recent != 0 && y < recentHeight()) {
            if (y < HEADING) {
                return null;
            }
            int index = (int) ((y - HEADING) / CELL) * COLUMNS + column;
            return index < recent ? new Hit(true, index) : null;
        }
        double inAll = y - allTop() - HEADING;
        if (inAll < 0) {
            return null;
        }
        int index = (int) (inAll / CELL) * COLUMNS + column;
        return index < total ? new Hit(false, index) : null;
    }

    /** The furthest the content can be scrolled for a window of {@code view} units. */
    public int maxScroll(int view) {
        return Math.max(0, contentHeight() - view);
    }
}
