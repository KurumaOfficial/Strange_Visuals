package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.ConsumableView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/** The reference's Consumable: the counted items in a line, a column or a near-square table. */
final class ConsumableRenderer implements HudRenderer<ConsumableView> {

    private static final float PADDING = 3;

    private final ClientTheme theme;

    ConsumableRenderer(ClientTheme theme) {
        this.theme = theme;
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
        float cell = 16 * view.scale() + 2;
        box.size((int) (columns * cell + PADDING * 2), (int) (rows * cell + PADDING * 2));
    }

    @Override
    public void draw(GuiGraphics graphics, ConsumableView view, HudBox box) {
        SoupPalette.use(theme.palette());
        if (view.showBackground()) {
            HudKit.panel(graphics, box.x(), box.y(), box.width(), box.height(), 4, 4, 4, 4,
                SoupPalette.rect(0.7f), box.opacity());
        }
        int columns = columns(view);
        float cell = 16 * view.scale() + 2;
        for (int i = 0; i < view.size(); i++) {
            float x = box.x() + PADDING + i % columns * cell;
            float y = box.y() + PADDING + i / columns * cell;
            graphics.pose().pushMatrix();
            graphics.pose().translate(x, y);
            graphics.pose().scale(view.scale(), view.scale());
            graphics.renderItem(view.stack(i), 0, 0);
            if (view.showCount()) {
                graphics.renderItemDecorations(Minecraft.getInstance().font, view.stack(i), 0, 0);
            }
            graphics.pose().popMatrix();
        }
    }
}
