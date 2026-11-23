package dev.kuruma.gui.soup;

import dev.kuruma.api.gui.ChatBarView;
import dev.kuruma.api.gui.CosmeticsView;
import dev.kuruma.api.gui.GuiOverlayRenderer;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.ItemPreviewView;
import dev.kuruma.render.ChatBarLayout;
import dev.kuruma.render.CosmeticsPanel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/**
 * SOUP's parts outside its menu, drawn as its menu's controls (SOUP has neither): rounded boxes
 * in the palette's card colour with a one-pixel outline and bold Inter text.
 *
 * <p>The chat translator's bar is a row of such chips over the chat line, the "on" chips in the
 * accent, the language list a box above its chip. The shulker preview is a card by the mouse - the
 * name, a thin line, the 27 slots as small boxes, filled ones outlined in the accent - fading in
 * over 0.15 s while it grows from 0.95, as SOUP's cards do, and out the same way.
 */
final class SoupOverlays implements GuiOverlayRenderer {

    private static final float TEXT = 12;
    private static final float CHIP = 12;
    private static final int COLUMNS = 9;
    /** The slots a preview holds: a shulker box's 27. */
    private static final int SLOTS = 27;
    private static final float SLOT = 18;
    private static final float PADDING = 5;
    private static final float FADE_MILLIS = 150;

    private final Ui ui = new Ui();
    private final ChatBarLayout bar = new ChatBarLayout();
    private final ItemStack[] items = new ItemStack[SLOTS];
    private net.minecraft.network.chat.Component title = net.minecraft.network.chat.Component.empty();
    private float shown;
    private int columns = COLUMNS;
    private float x;
    private float y;
    private long last;

    SoupOverlays() {
        java.util.Arrays.fill(items, ItemStack.EMPTY);
    }

    private void begin(GuiGraphics graphics, GuiThemeContext context) {
        ui.graphics = graphics;
        ui.pixel = (float) (1.0 / Minecraft.getInstance().getWindow().getGuiScale());
        SoupColors.use(context.theme());
        ui.accent = SoupColors.look().accent(context.theme());
    }

    @Override
    public void drawCosmetics(GuiGraphics graphics, CosmeticsView view, GuiThemeContext context) {
        begin(graphics, context);
        CosmeticsPanel.draw(graphics, context.client().font, view, (box, kind) -> {
            int fill = switch (kind) {
                case PANEL -> SoupColors.guiRect(1);
                case DOLL -> SoupColors.rect(0.6f);
                case CATEGORY, ROW -> SoupColors.rect(0.88f);
                case SELECTED, HOVER -> SoupColors.rect(1);
            };
            ui.box(box.x(), box.y(), box.width(), box.height(), kind == CosmeticsPanel.Surface.PANEL ? 8 : 4,
                1, 1, fill, SoupColors.outline(1));
        }, SoupColors.text(1), SoupColors.description(), ui.accent | 0xFF000000);
    }

    // --- chat bar --------------------------------------------------------------------------------

    @Override
    public void drawChatBar(GuiGraphics graphics, ChatBarView view, int mouseX, int mouseY, int width, int height,
        GuiThemeContext context) {
        begin(graphics, context);
        bar.layout(view, text -> Ui.width(TEXT, text),
            text -> dev.kuruma.render.Fonts.covers(dev.kuruma.render.FontFamily.INTER_BOLD, text), 4, 2, CHIP, 2, height - 14 - 2);
        float textY = bar.top() + (CHIP - Ui.cell(TEXT) / 2) / 2 + 3;
        for (ChatBarView.Chip chip : ChatBarView.Chip.values()) {
            float chipX = bar.chipX(chip);
            float chipWidth = bar.chipWidth(chip);
            boolean on = chip == ChatBarView.Chip.STATE && view.enabled()
                || chip == ChatBarView.Chip.INCOMING && view.incoming();
            boolean over = chip == bar.chipAt(mouseX, mouseY);
            int fill = on ? SoupColors.alpha(ui.accent | 0xFF000000, 0.85f) : SoupColors.rect(over ? 1 : 0.9f);
            ui.box(chipX, bar.top(), chipWidth, CHIP, 3, 1, 1, fill, SoupColors.outline(1));
            boolean dim = !view.enabled() && chip != ChatBarView.Chip.STATE;
            ui.text(TEXT, view.text(chip), chipX + 4, textY, SoupColors.text(dim ? 0.45f : over ? 1 : 0.85f));
        }
        String status = view.status();
        if (status != null) {
            ui.text(TEXT, status, bar.statusX() + 2, textY, SoupColors.description());
        }
        if (bar.listShown()) {
            ui.box(bar.listX(), bar.listTop(), bar.listWidth(), bar.listHeight(), 3, 1, 1, SoupColors.guiRect(1),
                SoupColors.outline(1));
                        int over = bar.rowAt(mouseX, mouseY);
            for (int row = 0; row < bar.rows(); row++) {
                float rowTop = bar.rowTop(row);
                if (row == over) {
                    ui.fill(bar.listX() + 1, rowTop, bar.listWidth() - 2, bar.rowHeight(), 2, SoupColors.rect(1));
                }
                int color = row == view.chosen() ? ui.accent | 0xFF000000 : SoupColors.text(0.85f);
                ui.text(TEXT, bar.name(row), bar.listX() + 4, rowTop + (CHIP - Ui.cell(TEXT) / 2) / 2 + 3, color);
            }
        }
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
        long now = System.currentTimeMillis();
        float step = last == 0 ? 0 : (now - last) / FADE_MILLIS;
        last = now;
        shown = view != null ? Math.min(1, shown + step) : Math.max(0, shown - step);
        if (shown <= 0) {
            return;
        }
        begin(graphics, context);
        if (view != null) {
            var stacks = view.items();
            for (int i = 0; i < items.length; i++) {
                items[i] = i < stacks.size() ? stacks.get(i) : ItemStack.EMPTY;
            }
            title = view.title();
            columns = Math.max(1, view.columns());
        }
        int rows = (items.length + columns - 1) / columns;
        String name = title.getString();
        float panelWidth = Math.max(columns * SLOT + PADDING * 2, Ui.width(TEXT, name) + PADDING * 2);
        float panelHeight = PADDING + 10 + 3 + rows * SLOT + PADDING;
        if (view != null) {
            x = mouseX + 12;
            y = mouseY - panelHeight - 4;
            if (x + panelWidth > graphics.guiWidth()) {
                x = graphics.guiWidth() - panelWidth - 2;
            }
            if (y < 2) {
                y = mouseY + 12;
            }
        }
        float alpha = shown;
        ui.pushScale(x + panelWidth / 2, y + panelHeight / 2, 0.95f + 0.05f * alpha);
        ui.box(x, y, panelWidth, panelHeight, 5, 1, 1, SoupColors.guiRect(alpha), SoupColors.outline(alpha));
        ui.text(TEXT, name, x + PADDING, y + PADDING + 3, SoupColors.text(alpha));
        ui.fill(x + PADDING, y + PADDING + 10, panelWidth - PADDING * 2, 0.5f, 0, SoupColors.outline(alpha));
        float gridX = x + (panelWidth - columns * SLOT) / 2;
        float gridY = y + PADDING + 13;
        for (int i = 0; i < items.length; i++) {
            float slotX = gridX + i % columns * SLOT;
            float slotY = gridY + i / columns * SLOT;
            ItemStack stack = items[i];
            int outline = stack.isEmpty() ? SoupColors.outline(alpha) : SoupColors.alpha(ui.accent | 0xFF000000, alpha * 0.6f);
            ui.box(slotX + 0.5f, slotY + 0.5f, SLOT - 1, SLOT - 1, 3, 1, 1, SoupColors.rect(alpha), outline);
            if (!stack.isEmpty() && alpha > 0.5f) {
                graphics.renderItem(stack, (int) slotX + 1, (int) slotY + 1);
                graphics.renderItemDecorations(Minecraft.getInstance().font, stack, (int) slotX + 1, (int) slotY + 1);
            }
        }
        ui.pop();
    }
}
