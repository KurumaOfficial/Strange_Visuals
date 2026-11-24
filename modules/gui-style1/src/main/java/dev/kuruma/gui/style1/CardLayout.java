package dev.kuruma.gui.style1;

/**
 * Where the feature cards go: two columns, cards with more settings higher up.
 *
 * <p>The cards come sorted by setting count, most first. Columns are dealt from the end of that
 * list, alternating, so the two columns end with the smallest cards; some cards may ask for a
 * fixed column. Each column is then stacked top-down in list order with a 10-unit gap.
 */
final class CardLayout {

    static final float GAP = 10;
    static final int AUTO = -1;

    private CardLayout() {
    }

    /**
     * @param fixed per card, the column it must take, or {@link #AUTO}
     * @param columns receives each card's column
     */
    static void assignColumns(int count, int[] fixed, int[] columns) {
        int next = 0;
        for (int i = count - 1; i >= 0; i--) {
            columns[i] = fixed[i] != AUTO ? fixed[i] : next++ % 2;
        }
    }

    /**
     * @param top y of the first card of a column
     * @param ys receives each card's y
     * @return the height of the taller column, gaps included
     */
    static float place(int count, float[] heights, int[] columns, float top, float[] ys) {
        float left = 0;
        float right = 0;
        for (int i = 0; i < count; i++) {
            if (columns[i] == 0) {
                ys[i] = top + left;
                left += heights[i] + GAP;
            } else {
                ys[i] = top + right;
                right += heights[i] + GAP;
            }
        }
        return Math.max(left, right);
    }
}
