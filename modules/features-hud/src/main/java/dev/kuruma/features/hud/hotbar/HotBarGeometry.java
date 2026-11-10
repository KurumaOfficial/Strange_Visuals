package dev.kuruma.features.hud.hotbar;

/**
 * Soup HotBar geometry.
 *
 * <p>The hotbar is screen-centered and non-draggable. All offsets are in GUI pixels and mirror
 * Soup's {@code HotBar} draggable and {@code HotBarStatusRenderer}.</p>
 */
final class HotBarGeometry {
    static final int WIDTH = 182;
    static final int HEIGHT = 22;
    static final int PANEL_HEIGHT = 23;
    static final int SLOT_STEP = 20;
    static final int SLOT_PADDING = 2;
    static final int ITEM_INSET = 1;
    static final int BOTTOM_OFFSET = 27;
    static final int SELECTION_SIZE = 20;
    static final int SELECTION_RADIUS = 2;
    static final float SELECTION_THICKNESS = 1.5f;
    static final int OFFHAND_PANEL_SIZE = 23;
    static final int OFFHAND_RIGHT_OFFSET = -28;
    static final int OFFHAND_LEFT_OFFSET = 198;
    static final int EXP_LEVEL_FONT = 16;
    static final float EXP_LEVEL_Y_OFFSET = 9.5f;

    static final int BARS_WIDTH = 81;
    static final int BARS_HEIGHT = 9;
    static final int BARS_RADIUS = 2;
    static final int BARS_OFFSET = 91;
    static final int BARS_TOP_OFFSET = 55;
    static final int BARS_ROW_OFFSET = 12;
    static final int BARS_ROW_GAP = 15;
    static final int EXP_BAR_WIDTH = 182;
    static final int EXP_BAR_HEIGHT = 4;
    static final int EXP_BAR_BOTTOM_OFFSET = 33;

    private HotBarGeometry() {
    }

    static int panelX(int guiWidth) {
        return (guiWidth - WIDTH) / 2;
    }

    static int panelY(int guiHeight) {
        return guiHeight - BOTTOM_OFFSET;
    }

    static int slotX(int panelX, int slot) {
        return panelX + slot * SLOT_STEP + SLOT_PADDING;
    }

    static int itemX(int panelX, int slot) {
        return slotX(panelX, slot) + ITEM_INSET;
    }

    static int offhandX(int panelX, boolean rightArm) {
        return panelX + (rightArm ? OFFHAND_RIGHT_OFFSET : OFFHAND_LEFT_OFFSET);
    }
}
