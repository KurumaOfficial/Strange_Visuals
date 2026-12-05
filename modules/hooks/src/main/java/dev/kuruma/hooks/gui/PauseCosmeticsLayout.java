package dev.kuruma.hooks.gui;

import dev.kuruma.api.gui.CosmeticsView.Bounds;

/**
 * Splits the pause screen between the original controls and the cosmetics card that opens the wardrobe (ADR-0476):
 * the card has the doll on top and the wardrobe button and what is worn below it.
 */
public record PauseCosmeticsLayout(Bounds panel, Bounds doll, Bounds list, int buttonsX, int buttonsWidth) {

    private static final int VANILLA_WIDTH = 204;

    public static PauseCosmeticsLayout fit(int width, int height) {
        int margin = Math.max(16, width / 40);
        int preferred = Math.clamp(width * 24 / 100, 170, 250);
        int panelWidth = Math.min(preferred, width - margin - Math.min(220, Math.max(108, width / 2)));
        int top = Math.max(32, height / 12);
        int panelHeight = Math.min(250, height - top - 20);
        if (panelWidth < 94 || panelHeight < 80) {
            return null;
        }
        var panel = new Bounds(width - margin - panelWidth, top, panelWidth, panelHeight);
        int contentY = top + 25;
        int contentHeight = panelHeight - 34;
        var doll = new Bounds(panel.x() + 8, contentY, panelWidth - 16, Math.max(40, contentHeight * 56 / 100));
        var list = new Bounds(panel.x() + 8, doll.bottom() + 6, panelWidth - 16, panel.bottom() - 8 - doll.bottom() - 6);
        int buttonsWidth = Math.min(VANILLA_WIDTH, panel.x() - 20);
        int buttonsX = (panel.x() - 10 - buttonsWidth) / 2;
        return new PauseCosmeticsLayout(panel, doll, list, buttonsX, buttonsWidth);
    }

    public int buttonX(int vanillaX, int screenWidth) {
        return buttonsX + Math.round((vanillaX - (screenWidth - VANILLA_WIDTH) / 2.0f) * buttonsWidth / VANILLA_WIDTH);
    }

    public int buttonWidth(int vanillaWidth) {
        return Math.round(vanillaWidth * buttonsWidth / (float) VANILLA_WIDTH);
    }
}
