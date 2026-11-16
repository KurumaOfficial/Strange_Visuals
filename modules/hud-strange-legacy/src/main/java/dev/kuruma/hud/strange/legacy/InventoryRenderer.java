package dev.kuruma.hud.strange.legacy;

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
        box.size(WIDTH, HEIGHT);
    }

    @Override
    public void draw(GuiGraphics graphics, InventoryView view, HudBox box) {
        kit.update();
        float opacity = box.opacity();
        float x = box.x();
        float y = box.y();
        // With the HUD backings off the inventory has no box either, as the reference.
        if (!kit.noBacking()) {
            if (kit.neon()) {
                Kit.round(graphics, x, y, WIDTH, HEIGHT, 3, Kit.with(0x1A0033, 255, opacity));
                Kit.border(graphics, x, y, WIDTH, HEIGHT, 3, 1, Kit.with(0x7B2FFF, 100, opacity));
            } else {
                Kit.round(graphics, x, y, WIDTH, HEIGHT, 3, kit.background(opacity));
            }
        }
        Kit.text(graphics, 5, kit.tr("inventory"), x + 7, y + 8.8f, kit.text(255, opacity));
        boolean empty = true;
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                float slotX = x + 5 + column * 17;
                float slotY = y + 16 + row * 17;
                Kit.round(graphics, slotX, slotY, 16, 16, 5, kit.text(8, opacity));
                var stack = view.stack(row * 9 + column);
                if (!stack.isEmpty()) {
                    empty = false;
                    Kit.itemWithOverlay(graphics, stack, (int) slotX, (int) slotY);
                }
            }
        }
        if (empty) {
            String text = kit.tr("empty");
            float gridX = x + 5;
            float gridY = y + 16;
            float gridWidth = 16 + 8 * 17;
            float gridHeight = 16 + 2 * 17;
            Kit.text(graphics, 11, text, gridX + gridWidth / 2 - Kit.width(11, text) / 2, gridY + gridHeight / 2 + 5,
                kit.text(70, opacity));
        }
    }
}
