package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.InventoryView;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.gui.GuiGraphics;

/** The reference's Inventory: the 27 slots at half size, nine to a row, under an optional header. */
final class InventoryRenderer implements HudRenderer<InventoryView> {

    private static final GuiTexture ICON = GuiTexture.classpath("/assets/kuruma/textures/hud/inv.png");
    private static final float WIDTH = 123;
    private static final int CELL = 13;
    private static final int PADDING = 4;
    private static final float CONTENT = 3 * CELL + PADDING * 2;

    private final ClientTheme theme;

    InventoryRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    @Override
    public void measure(InventoryView view, HudBox box) {
        box.size(WIDTH, (view.showHeader() ? 16 : 0) + CONTENT);
    }

    @Override
    public void draw(GuiGraphics graphics, InventoryView view, HudBox box) {
        Style1Palette.use(theme);
        float x = box.x();
        float y = box.y();
        HudKit.headerPanel(graphics, x, y, WIDTH, box.height(), view.showHeader(), view.darkenHeader(),
            view.title(), ICON, view.icons(), theme, box.opacity(), System.currentTimeMillis());
        float top = y + (view.showHeader() ? 16 + PADDING : PADDING);
        int offsetX = PADDING;
        float offsetY = top;
        var highlights = view.highlights();
        float opacity = box.opacity();
        long millis = System.currentTimeMillis();
        for (int i = 0; i < InventoryView.SLOTS; i++) {
            HudKit.highlightedItem(graphics, highlights, view.stack(i), x + offsetX, offsetY, 0.5f, false, opacity, millis);
            offsetX += CELL;
            if (offsetX > WIDTH - CELL) {
                offsetY += CELL;
                offsetX = PADDING;
            }
        }
    }
}
