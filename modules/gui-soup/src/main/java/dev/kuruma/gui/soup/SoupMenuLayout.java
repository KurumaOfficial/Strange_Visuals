package dev.kuruma.gui.soup;

/** Pure geometry of the Soup-style menu, testable without a client. */
final class SoupMenuLayout {

    static final int MENU_WIDTH = 322;
    static final int MENU_HEIGHT = 233;
    static final int CONTENT_X = 42;
    static final int CONTENT_TOP = 38;
    static final int CARD_WIDTH = 130;
    static final int CARD_HEIGHT = 24;
    static final int COLUMN_GAP = 10;
    static final int CARD_GAP = 6;
    static final int ROW_STEP = CARD_HEIGHT + CARD_GAP;
    static final int RAIL_X = 4;
    static final int RAIL_Y = 32;
    static final int RAIL_STEP = 24;
    static final int RAIL_WIDTH = 24;
    static final int RAIL_HEIGHT = 20;

    private SoupMenuLayout() {
    }

    /** {@code width/2 - 161}, clamped to the screen; a viewport narrower than the menu starts at 0. */
    static int menuX(int screenWidth) {
        return clamp(screenWidth / 2 - MENU_WIDTH / 2, 0, Math.max(0, screenWidth - MENU_WIDTH));
    }

    /** {@code height/2 - 116}, clamped to the screen. */
    static int menuY(int screenHeight) {
        return clamp(screenHeight / 2 - 116, 0, Math.max(0, screenHeight - MENU_HEIGHT));
    }

    static int cardX(int menuX, int column) {
        return menuX + CONTENT_X + column * (CARD_WIDTH + COLUMN_GAP);
    }

    static int cardY(int menuY, int row, int scroll) {
        return menuY + CONTENT_TOP + row * ROW_STEP - scroll;
    }

    static int rows(int count) {
        return (count + 1) / 2;
    }

    static int contentHeight(int count) {
        int rows = rows(count);
        return rows == 0 ? 0 : rows * ROW_STEP - CARD_GAP;
    }

    static int viewportHeight() {
        return MENU_HEIGHT - CONTENT_TOP;
    }

    static int maxScroll(int count) {
        return Math.max(0, contentHeight(count) - viewportHeight());
    }

    static int clampScroll(int scroll, int count) {
        return Math.max(0, Math.min(scroll, maxScroll(count)));
    }

    static int railY(int menuY, int index) {
        return menuY + RAIL_Y + index * RAIL_STEP;
    }

    /** @return the rail index under the point, or -1 */
    static int railAt(int mouseX, int mouseY, int menuX, int menuY) {
        for (int index = 0; index < 7; index++) {
            int y = railY(menuY, index);
            if (mouseX >= menuX + RAIL_X && mouseX < menuX + RAIL_X + RAIL_WIDTH
                && mouseY >= y && mouseY < y + RAIL_HEIGHT) {
                return index;
            }
        }
        return -1;
    }

    /** @return the feature index under the point at this scroll, or -1 */
    static int cardAt(int mouseX, int mouseY, int menuX, int menuY, int count, int scroll) {
        for (int index = 0; index < count; index++) {
            int x = cardX(menuX, index % 2);
            int y = cardY(menuY, index / 2, scroll);
            if (mouseX >= x && mouseX < x + CARD_WIDTH && mouseY >= y && mouseY < y + CARD_HEIGHT) {
                return index;
            }
        }
        return -1;
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(value, max));
    }
}
