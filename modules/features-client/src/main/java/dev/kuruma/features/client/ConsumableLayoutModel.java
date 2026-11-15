package dev.kuruma.features.client;

/** Pure layout arithmetic of the Consumable HUD, so the grid is testable without a client. */
final class ConsumableLayoutModel {

    private ConsumableLayoutModel() {
    }

    /** Number of icon columns for {@code items} entries; at least one for a non-empty list. */
    static int columns(ConsumableLayout layout, int items) {
        return switch (layout) {
            case LINE -> items;
            case COLUMN -> 1;
            case TABLE -> (int) Math.ceil(Math.sqrt(items));
        };
    }

    static int rows(ConsumableLayout layout, int items, int columns) {
        return switch (layout) {
            case LINE -> 1;
            case COLUMN -> items;
            case TABLE -> (int) Math.ceil((double) items / columns);
        };
    }

    static int panelWidth(int columns, float itemSize, int padding) {
        return Math.round(columns * itemSize + padding * 2);
    }

    static int panelHeight(int rows, float itemSize, int padding) {
        return Math.round(rows * itemSize + padding * 2);
    }
}
