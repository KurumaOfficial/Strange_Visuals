package dev.kuruma.gui.style4;

import dev.kuruma.api.anim.Style4Curves;
import dev.kuruma.api.gui.ChatBarView;
import dev.kuruma.api.gui.CosmeticsView;
import dev.kuruma.api.gui.GuiOverlayRenderer;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.ItemPreviewView;
import dev.kuruma.render.ChatBarLayout;
import dev.kuruma.render.CosmeticsPanel;
import dev.kuruma.render.Style4Paint;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

/**
 * Style 4's parts outside its menu, in its language (the reference has neither), in its units (a
 * 1920th of the window's width).
 *
 * <p>The chat translator's bar is a row of panels over the chat line with the text (13) in white,
 * the "on" chips a light control. The language list is a panel above its chip with the chosen
 * language in white and the others in grey. The shulker preview is a panel by the mouse:
 * <ul>
 *   <li>the name (16);</li>
 *   <li>a faint line;</li>
 *   <li>the 27 slots as the faint panels the HUD draws its armour's places with, each item in its
 *       slot.</li>
 * </ul>
 * It appears as the HUD's panels do: linearly at 6 a second, growing from 0.92 with the back-out
 * curve.
 */
final class Style4Overlays implements GuiOverlayRenderer {

    private static final float TEXT = 13;
    private static final float TITLE = 16;
    private static final int COLUMNS = 9;
    /** The slots a preview holds: a shulker box's 27. */
    private static final int SLOTS = 27;
    private static final float CELL = 36;
    private static final float CELL_GAP = 4;

    private final Style4Paint paint = new Style4Paint();
    private final ChatBarLayout bar = new ChatBarLayout();
    private final ItemStack[] items = new ItemStack[SLOTS];
    private Component title = Component.empty();
    private float shown;
    private int columns = COLUMNS;
    private long last;
    private float x;
    private float y;

    Style4Overlays() {
        java.util.Arrays.fill(items, ItemStack.EMPTY);
    }

    /** GUI units per style 4 unit. */
    private static float scale() {
        var window = Minecraft.getInstance().getWindow();
        return (float) (window.getWidth() / 1920.0 / window.getGuiScale());
    }

    @Override
    public void drawCosmetics(GuiGraphics graphics, CosmeticsView view, GuiThemeContext context) {
        paint.prepare(context.theme(), context.theme().guiDesign());
        CosmeticsPanel.draw(graphics, context.client().font, view, (box, kind) -> {
            if (kind == CosmeticsPanel.Surface.HOVER || kind == CosmeticsPanel.Surface.SELECTED) {
                paint.control(graphics, box.x(), box.y(), box.width(), box.height(), 4, 1);
            } else {
                boolean outer = kind == CosmeticsPanel.Surface.PANEL;
                paint.panel(graphics, box.x(), box.y(), box.width(), box.height(), outer ? 9 : 4, outer ? 1 : 0.75f);
            }
        }, paint.ink(Ui.WHITE), paint.ink(0xFFB5B5BB), paint.accent(Ui.WHITE));
    }

    // --- chat bar --------------------------------------------------------------------------------

    @Override
    public void drawChatBar(GuiGraphics graphics, ChatBarView view, int mouseX, int mouseY, int width, int height,
        GuiThemeContext context) {
        paint.prepare(context.theme(), context.theme().guiDesign());
        float s = scale();
        float chip = 26 * s;
        bar.layout(view, text -> paint.width(TEXT, text) * s, paint::covers, 8 * s, 4 * s, chip, 2,
            height - 14 - 2);
        graphics.pose().pushMatrix();
        graphics.pose().scale(s);
        float top = bar.top() / s;
        float textY = top + (26 - TEXT) * 0.5f;
        for (ChatBarView.Chip each : ChatBarView.Chip.values()) {
            float chipX = bar.chipX(each) / s;
            float chipWidth = bar.chipWidth(each) / s;
            boolean on = each == ChatBarView.Chip.STATE && view.enabled()
                || each == ChatBarView.Chip.INCOMING && view.incoming();
            boolean over = each == bar.chipAt(mouseX, mouseY);
            if (on) {
                paint.control(graphics, chipX, top, chipWidth, 26, 6, 1);
            } else {
                paint.panel(graphics, chipX, top, chipWidth, 26, 6, 1);
            }
            boolean dim = !view.enabled() && each != ChatBarView.Chip.STATE;
            int color = on || over ? Ui.WHITE : 0xFFA0A0A0;
            paint.text(graphics, TEXT, view.text(each), chipX + 8, textY, color, dim ? 0.4f : 1);
        }
        String status = view.status();
        if (status != null) {
            paint.text(graphics, TEXT, status, bar.statusX() / s + 4, textY, 0xFFA0A0A0, 1);
        }
        if (bar.listShown()) {
            float listX = bar.listX() / s;
            float listTop = bar.listTop() / s;
            paint.panel(graphics, listX, listTop, bar.listWidth() / s, bar.listHeight() / s, 8, 1);
            int over = bar.rowAt(mouseX, mouseY);
            for (int row = 0; row < bar.rows(); row++) {
                float rowTop = bar.rowTop(row) / s;
                if (row == over) {
                    paint.flat(graphics, listX + 2, rowTop, bar.listWidth() / s - 4, 26, Ui.WHITE, 0.06f);
                }
                int color = row == view.chosen() ? Ui.WHITE : 0xFFA0A0A0;
                paint.text(graphics, TEXT, bar.name(row), listX + 8, rowTop + (26 - TEXT) * 0.5f, color, 1);
            }
        }
        graphics.pose().popMatrix();
    }

    @Override
    public boolean clickChatBar(ChatBarView view, double mouseX, double mouseY, int width, int height,
        GuiThemeContext context) {
        return bar.press(view, mouseX, mouseY);
    }

    // --- shulker preview -------------------------------------------------------------------------

    @Override
    public void drawItemPreview(GuiGraphics graphics, ItemPreviewView view, int mouseX, int mouseY,
        GuiThemeContext context) {
        long now = System.nanoTime();
        float seconds = last == 0 ? 0 : Math.min(0.25f, (now - last) / 1e9f);
        last = now;
        shown = view != null ? Math.min(1, shown + 6 * seconds) : Math.max(0, shown - 6 * seconds);
        if (shown <= 0) {
            return;
        }
        if (view != null) {
            var stacks = view.items();
            for (int i = 0; i < items.length; i++) {
                items[i] = i < stacks.size() ? stacks.get(i) : ItemStack.EMPTY;
            }
            title = view.title();
            columns = Math.max(1, view.columns());
        }
        int rows = (items.length + columns - 1) / columns;
        paint.prepare(context.theme(), context.theme().guiDesign());
        float s = scale();
        String name = title.getString();
        float gridWidth = columns * CELL + (columns - 1) * CELL_GAP;
        float panelWidth = Math.max(gridWidth + 20, paint.width(TITLE, name) + 20);
        float panelHeight = 10 + 20 + 8 + rows * CELL + (rows - 1) * CELL_GAP + 10;
        if (view != null) {
            x = mouseX + 12;
            y = mouseY - panelHeight * s - 4;
            if (x + panelWidth * s > graphics.guiWidth()) {
                x = graphics.guiWidth() - panelWidth * s - 2;
            }
            if (y < 2) {
                y = mouseY + 12;
            }
        }
        float grow = 0.92f + 0.08f * Style4Curves.easeOutBack(shown);
        graphics.pose().pushMatrix();
        graphics.pose().translate(x + panelWidth * s / 2, y + panelHeight * s / 2).scale(grow)
            .translate(-(x + panelWidth * s / 2), -(y + panelHeight * s / 2));
        graphics.pose().translate(x, y).scale(s);
        paint.panel(graphics, 0, 0, panelWidth, panelHeight, 8, shown);
        paint.text(graphics, TITLE, name, 10, 10, Ui.WHITE, shown);
        paint.flat(graphics, 10, 33, panelWidth - 20, 1, Ui.WHITE, 0.2f * shown);
        float gridX = (panelWidth - gridWidth) / 2;
        float gridY = 38;
        for (int i = 0; i < items.length; i++) {
            float cellX = gridX + i % columns * (CELL + CELL_GAP);
            float cellY = gridY + i / columns * (CELL + CELL_GAP);
            paint.panel(graphics, cellX, cellY, CELL, CELL, 4, 0.3f * shown);
            ItemStack stack = items[i];
            if (!stack.isEmpty()) {
                // The game's items cannot be faded; they grow with the panel and come in once it is half in.
                if (shown > 0.5f) {
                    graphics.pose().pushMatrix();
                    graphics.pose().translate(cellX + 2, cellY + 2).scale(32 / 16f);
                    graphics.renderItem(stack, 0, 0);
                    graphics.renderItemDecorations(Minecraft.getInstance().font, stack, 0, 0);
                    graphics.pose().popMatrix();
                }
            }
        }
        graphics.pose().popMatrix();
    }
}
