package dev.kuruma.hud.strange.legacy;

import dev.kuruma.api.hud.ConsumableView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The counted consumables in this style's way, which Strange Visuals did not have (ADR-0026): the
 * client rect, when the backing is on, round a grid of the faint rounded slots of the reference's
 * inventory, one per item, in a line, a column or a near-square table, at the element's scale; the
 * counts as the reference draws item counts.
 */
final class ConsumableRenderer implements HudRenderer<ConsumableView> {

    private static final float PADDING = 5;
    private static final float GAP = 1;

    private final Kit kit;

    ConsumableRenderer(Kit kit) {
        this.kit = kit;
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
        float cell = 16 * view.scale();
        box.size(columns * cell + (columns - 1) * GAP + PADDING * 2, rows * cell + (rows - 1) * GAP + PADDING * 2);
    }

    @Override
    public void draw(GuiGraphics graphics, ConsumableView view, HudBox box) {
        kit.update();
        float opacity = box.opacity();
        if (view.showBackground()) {
            kit.clientRect(graphics, box.x(), box.y(), box.width(), box.height(), opacity);
        }
        int columns = columns(view);
        float scale = view.scale();
        float cell = 16 * scale;
        for (int i = 0; i < view.size(); i++) {
            float x = box.x() + PADDING + i % columns * (cell + GAP);
            float y = box.y() + PADDING + i / columns * (cell + GAP);
            Kit.round(graphics, x, y, cell, cell, 5 * scale, kit.text(8, opacity));
            graphics.pose().pushMatrix();
            graphics.pose().translate(x, y);
            graphics.pose().scale(scale, scale);
            graphics.renderItem(view.stack(i), 0, 0);
            if (view.showCount()) {
                graphics.renderItemDecorations(Minecraft.getInstance().font, view.stack(i), 0, 0);
            }
            graphics.pose().popMatrix();
        }
    }
}
