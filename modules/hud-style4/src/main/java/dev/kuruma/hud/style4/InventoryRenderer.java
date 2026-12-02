package dev.kuruma.hud.style4;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.InventoryView;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/**
 * The inventory in style 4's way; the reference has none (ADR-0026). A list panel 260 wide: the
 * title in the header, then the 27 storage slots, 24 big and 3 apart, as the faint panels the
 * reference draws its armour's empty places with, each item 20 in its slot with its count, and
 * "Empty" over them when there is nothing. The header can be left out or given its own panel;
 * with icons a backpack stands before the title.
 */
final class InventoryRenderer implements HudRenderer<InventoryView> {

    static final float WIDTH = 260;
    private static final float CELL = 24;
    private static final float CELL_GAP = 3;
    private static final float GRID = 3 * CELL + 2 * CELL_GAP;
    private static final float ICON = 13;

    private final Look look;

    InventoryRenderer(Look look) {
        this.look = look;
    }

    @Override
    public void measure(InventoryView view, HudBox box) {
        Look.size(box, WIDTH, Look.listHeight(GRID, view.showHeader()));
        TopRowStart.place(box, TopRowStart.Card.INVENTORY);
    }

    @Override
    public void draw(GuiGraphics graphics, InventoryView view, HudBox box) {
        look.begin(graphics, box);
        float height = box.height() / Look.scale();
        String title = view.title();
        boolean icon = view.showHeader() && view.icons().visible();
        float top = look.listPanel(WIDTH, height, icon ? "" : title, view.showHeader(), view.darkenHeader());
        if (icon) {
            float titleWidth = look.width(16, title);
            float x = (WIDTH - (ICON + 5 + titleWidth)) / 2;
            look.icon(Look.icon("inventory"), x, 6.5f, ICON, look.iconColor(view.icons(), Look.WHITE,
                System.currentTimeMillis()), 1);
            look.text(16, title, x + ICON + 5, 5, Look.WHITE, 1);
        }
        float gridX = (WIDTH - (9 * CELL + 8 * CELL_GAP)) / 2;
        boolean empty = true;
        var highlights = view.highlights();
        long millis = System.currentTimeMillis();
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                float x = gridX + column * (CELL + CELL_GAP);
                float y = top + row * (CELL + CELL_GAP);
                look.panel(x, y, CELL, CELL, 4, 0.3f);
                ItemStack stack = view.stack(row * 9 + column);
                if (!stack.isEmpty()) {
                    empty = false;
                    look.highlight(highlights, stack, x + 2, y + 2, 20, millis);
                    look.item(stack, x + 2, y + 2, 20);
                    look.count(stack, x + CELL - 2, y + CELL - 2);
                }
            }
        }
        if (empty) {
            String text = look.tr("empty");
            look.text(13, text, (WIDTH - look.width(13, text)) / 2, Look.centered(13, top + GRID / 2), Look.NAME, 1);
        }
        look.end();
    }
}
