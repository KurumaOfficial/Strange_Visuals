package dev.kuruma.hooks.gui;

import dev.kuruma.api.gui.CosmeticsView.Bounds;

/**
 * Where the wardrobe screen's parts go (ADR-0476): a panel in the middle of the screen, the title and the search
 * field across its top, then the category tabs, the doll and the grid of cards side by side. A narrow screen drops
 * the tabs (the grid then shows every category under its heading). Pure geometry, so tests check it as it is.
 */
public record WardrobeLayout(Bounds panel, Bounds search, Bounds tabs, Bounds doll, Bounds list, int columns) {

    static final int HEADER = 34;
    static final int GAP = 6;
    static final int CARD_HEIGHT = 34;
    static final int CARD_GAP = 5;
    private static final int MAX_WIDTH = 780;
    private static final int MAX_HEIGHT = 440;
    private static final int TABS_FROM = 400;

    public static WardrobeLayout fit(int width, int height) {
        int panelWidth = Math.min(MAX_WIDTH, width - 2 * Math.max(8, width / 24));
        int panelHeight = Math.min(MAX_HEIGHT, height - 2 * Math.max(6, height / 18));
        var panel = new Bounds((width - panelWidth) / 2, (height - panelHeight) / 2, panelWidth, panelHeight);
        int top = panel.y() + HEADER;
        int contentHeight = panelHeight - HEADER - 8;
        int x = panel.x() + 8;
        Bounds tabs = null;
        if (panelWidth >= TABS_FROM) {
            tabs = new Bounds(x, top, Math.clamp(panelWidth * 21 / 100, 90, 140), contentHeight);
            x = tabs.right() + GAP;
        }
        int dollWidth = Math.clamp(panelWidth * 28 / 100, 96, 230);
        var doll = new Bounds(x, top, dollWidth, contentHeight);
        int listX = doll.right() + GAP;
        var list = new Bounds(listX, top, panel.right() - 8 - listX, contentHeight);
        int columns = list.width() >= 300 ? 3 : list.width() >= 160 ? 2 : 1;
        int searchWidth = Math.min(list.width(), 180);
        var search = new Bounds(list.right() - searchWidth, panel.y() + 8, searchWidth, 17);
        return new WardrobeLayout(panel, search, tabs, doll, list, columns);
    }

    /** The width of one card of the grid, the scroll bar's room kept free at the right. */
    int cardWidth() {
        return (list.width() - 4 - CARD_GAP * (columns - 1)) / columns;
    }
}
