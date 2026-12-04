package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.InventoryView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/**
 * Style 9's inventory (ADR-0399): the reference's "Inventory", the 27 slots as full-size items, nine to a row and 18
 * apart, on the reference's dark plate (10, 10, 10 at 50 of 255) with its outline (the same colour at 100) round it,
 * the count of a stack of more than one as white bare text in the slot's lower right corner. The title is a line of
 * bare text in the colour of the HUD text over the grid when the header is on; the reference has no header band, so the
 * darkening of it and the header's icon do not apply.
 */
final class Style9InventoryRenderer implements HudRenderer<InventoryView> {

    private static final float CELL = 18;
    private static final int COLUMNS = 9;
    private static final int PLATE = 0x320A0A0A;
    private static final int OUTLINE = 0x640A0A0A;

    private final Style9Text text;

    Style9InventoryRenderer(ClientTheme theme) {
        this.text = new Style9Text(theme);
    }

    private static float headerHeight(InventoryView view) {
        return view.showHeader() ? Style9Text.LINE : 0;
    }

    @Override
    public void measure(InventoryView view, HudBox box) {
        box.size(COLUMNS * CELL, InventoryView.SLOTS / COLUMNS * CELL + headerHeight(view));
    }

    @Override
    public void draw(GuiGraphics graphics, InventoryView view, HudBox box) {
        Style1Palette.use(text.theme());
        long now = System.currentTimeMillis();
        float opacity = box.opacity();
        float top = box.y() + headerHeight(view);
        if (view.showHeader()) {
            Style9Text.draw(graphics, view.title(), box.x(), box.y(), text.line(now, 0), opacity);
        }
        float gridHeight = box.height() - headerHeight(view);
        Draw.rect(graphics, box.x() - 1, top - 1, box.width() + 2, 1, Argb.fade(OUTLINE, opacity));
        Draw.rect(graphics, box.x() - 1, top + gridHeight, box.width() + 2, 1, Argb.fade(OUTLINE, opacity));
        Draw.rect(graphics, box.x() - 1, top, 1, gridHeight, Argb.fade(OUTLINE, opacity));
        Draw.rect(graphics, box.x() + box.width(), top, 1, gridHeight, Argb.fade(OUTLINE, opacity));
        Draw.rect(graphics, box.x(), top, box.width(), gridHeight, Argb.fade(PLATE, opacity));
        var highlights = view.highlights();
        for (int i = 0; i < InventoryView.SLOTS; i++) {
            float x = box.x() + i % COLUMNS * CELL;
            float y = top + i / COLUMNS * CELL;
            ItemStack stack = view.stack(i);
            HudKit.highlightedItem(graphics, highlights, stack, x, y, 1.0f, false, opacity, now);
            if (stack.getCount() > 1) {
                String count = Style6HitCounterRenderer.number(stack.getCount());
                Style9Text.draw(graphics, count, x + 17 - Style9Text.width(count), y + 6, Style9Text.VALUE, opacity);
            }
        }
    }
}
