package dev.kuruma.hud.style2;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.InventoryView;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's inventory panel: the title, then the 27 storage slots in rounded wells, 17 units
 * apart, with "Empty" over them when there is nothing to show. The panel has the theme's
 * background colour without the blur of the client rect; the neon theme draws it dark violet with
 * a violet outline.
 */
final class InventoryRenderer implements HudRenderer<InventoryView> {

    private static final float WIDTH = 164;
    private static final float HEIGHT = 74;

    private final Kit kit;

    InventoryRenderer(Kit kit) {
        this.kit = kit;
    }

    @Override
    public void measure(InventoryView view, HudBox box) {
        box.size(WIDTH, view.showHeader() ? HEIGHT : HEIGHT - TITLE);
    }

    /** The title row's height: left out with the header (ADR-0026). */
    private static final float TITLE = 11;

    @Override
    public void draw(GuiGraphics graphics, InventoryView view, HudBox box) {
        kit.update();
        float opacity = box.opacity();
        float x = box.x();
        float y = box.y();
        float height = box.height();
        // With the HUD backings off the inventory has no box either, as the reference.
        if (!kit.noBacking()) {
            if (kit.neon()) {
                Kit.round(graphics, x, y, WIDTH, height, 3, Kit.with(0x1A0033, 255, opacity));
                Kit.border(graphics, x, y, WIDTH, height, 3, 1, Kit.with(0x7B2FFF, 100, opacity));
            } else {
                Kit.round(graphics, x, y, WIDTH, height, 3, kit.background(opacity));
            }
        }
        if (view.showHeader()) {
            if (view.darkenHeader()) {
                kit.darkBand(graphics, x, y, WIDTH, 15, opacity);
            }
            kit.text(graphics, 5, view.title(), x + 7, y + 8.8f, kit.text(255, opacity));
            var icons = view.icons();
            if (icons == null || icons.visible()) {
                Kit.image(graphics, Kit.INVENTORY, x + WIDTH - 7 - 8, y + 3.5f, 8, 8,
                    kit.iconTint(icons, kit.text(210, opacity), opacity, System.currentTimeMillis()));
            }
        } else {
            y -= TITLE;
        }
        boolean empty = true;
        var highlights = view.highlights();
        long millis = System.currentTimeMillis();
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                float slotX = x + 5 + column * 17;
                float slotY = y + 16 + row * 17;
                Kit.round(graphics, slotX, slotY, 16, 16, 5, kit.text(8, opacity));
                var stack = view.stack(row * 9 + column);
                if (!stack.isEmpty()) {
                    empty = false;
                    Kit.highlightedItem(graphics, highlights, stack, (int) slotX, (int) slotY, false, opacity, millis);
                }
            }
        }
        if (empty) {
            String text = kit.tr("empty");
            float gridX = x + 5;
            float gridY = y + 16;
            float gridWidth = 16 + 8 * 17;
            float gridHeight = 16 + 2 * 17;
            kit.text(graphics, 11, text, gridX + gridWidth / 2 - kit.width(11, text) / 2, gridY + gridHeight / 2 + 5,
                kit.text(70, opacity));
        }
    }
}
