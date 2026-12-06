package dev.kuruma.api.gui;

import java.util.List;

/**
 * Geometry and localized labels of a cosmetics view (ADR-0476): the wardrobe screen (category tabs, the doll and a
 * grid of item cards) and the small card on the pause menu that opens it. Input stays with the screen.
 */
public interface CosmeticsView {

    Bounds panel();
    Bounds doll();
    /** The scrolled area: cards, headings, an item's settings. */
    Bounds list();
    /** The column of category tabs, or {@code null} when the view has none. */
    Bounds tabs();
    /** The surface under a text field the screen draws on it (the search), or {@code null}. */
    Bounds field();
    String title();
    /** Up to two lines at the top of the doll (the item tried on, or a hint); may be empty. */
    String caption();
    /** One line at the bottom of the doll. */
    String turnLabel();
    List<Row> rows();
    Bounds scrollThumb();
    int mouseX();
    int mouseY();

    /**
     * What a row is: a heading, an item line, an action, a setting, a category tab (drawn in {@link #tabs()}), an
     * item card of the grid, a line of plain text, or a setting that is on or off ({@code selected} when on), which a
     * style may draw as a switch (ADR-0486).
     */
    enum Role { CATEGORY, ITEM, ACTION, SETTING, TAB, CARD, NOTE, TOGGLE }

    record Bounds(int x, int y, int width, int height) {
        public int right() { return x + width; }
        public int bottom() { return y + height; }

        public boolean contains(double px, double py) {
            return px >= x && py >= y && px < right() && py < bottom();
        }
    }

    /** A row; {@code more} marks a card whose item has settings of its own. */
    record Row(Bounds bounds, Role role, String label, String value, boolean selected, int swatch, boolean more) {}

    record Snapshot(Bounds panel, Bounds doll, Bounds list, Bounds tabs, Bounds field, String title, String caption, String turnLabel,
                    List<Row> rows, Bounds scrollThumb, int mouseX, int mouseY) implements CosmeticsView {}
}
