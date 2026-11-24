package dev.kuruma.hud.style4;

import dev.kuruma.api.hud.ConsumableView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/**
 * The counted consumables in style 4's way; the reference has none (ADR-0026). The armour's look:
 * a panel (when the background is on) round the items, each 28 in a faint slot panel 33 apart, in
 * a line, a column or a near-square table, at the element's scale, with the count carried (which
 * may pass a stack) under its right corner when counts are shown.
 */
final class ConsumableRenderer implements HudRenderer<ConsumableView> {

    private static final float CELL = 28;
    private static final float STEP = 33;
    private static final float PADDING = 7;

    private final Look look;

    ConsumableRenderer(Look look) {
        this.look = look;
    }

    private static int columns(ConsumableView view) {
        int count = Math.max(1, view.size());
        return switch (view.layout()) {
            case LINE -> count;
            case COLUMN -> 1;
            case TABLE -> (int) Math.ceil(Math.sqrt(count));
        };
    }

    @Override
    public void measure(ConsumableView view, HudBox box) {
        int count = Math.max(1, view.size());
        int columns = columns(view);
        int rows = (int) Math.ceil((double) count / columns);
        float scale = view.scale();
        Look.size(box, (PADDING * 2 + CELL + (columns - 1) * STEP) * scale, (PADDING * 2 + CELL + (rows - 1) * STEP) * scale);
    }

    @Override
    public void draw(GuiGraphics graphics, ConsumableView view, HudBox box) {
        look.begin(graphics, box);
        float scale = view.scale();
        graphics.pose().scale(scale);
        int columns = columns(view);
        int rows = (int) Math.ceil((double) Math.max(1, view.size()) / columns);
        if (view.showBackground()) {
            look.panel(0, 0, PADDING * 2 + CELL + (columns - 1) * STEP, PADDING * 2 + CELL + (rows - 1) * STEP, 8, 1);
        }
        for (int i = 0; i < view.size(); i++) {
            float x = PADDING + i % columns * STEP;
            float y = PADDING + i / columns * STEP;
            look.panel(x, y, CELL, CELL, 4, 0.3f);
            ItemStack stack = view.stack(i);
            look.item(stack, x + 2, y + 2, CELL - 4);
            if (view.showCount()) {
                look.count(stack, x + CELL - 1, y + CELL - 1);
            }
        }
        look.end();
    }
}
