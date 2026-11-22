package dev.kuruma.hooks.gui;

import dev.kuruma.api.gui.CosmeticsView.Bounds;

/** Splits the pause screen between the original controls and the cosmetic panel. */
public record PauseCosmeticsLayout(Bounds panel, Bounds doll, Bounds list, int buttonsX, int buttonsWidth) {

    private static final int VANILLA_WIDTH = 204;

    public static PauseCosmeticsLayout fit(int width, int height) {
        int margin = Math.max(16, width / 40);
        int preferred = Math.clamp(width / 3, 220, 450);
        int panelWidth = Math.min(preferred, width - margin - Math.min(220, Math.max(108, width / 2)));
        int top = Math.max(32, height / 12);
        int panelHeight = Math.min(320, height - top - 20);
        if (panelWidth < 94 || panelHeight < 80) {
            return null;
        }
        var panel = new Bounds(width - margin - panelWidth, top, panelWidth, panelHeight);
        int dollWidth = Math.max(34, (panelWidth - 23) * 43 / 100);
        int contentY = top + 25;
        int contentHeight = panelHeight - 34;
        var doll = new Bounds(panel.x() + 8, contentY, dollWidth, contentHeight);
        var list = new Bounds(doll.right() + 7, contentY, panel.right() - doll.right() - 15, contentHeight);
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
