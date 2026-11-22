package dev.kuruma.gui.strange.legacy;

import dev.kuruma.api.client.Palette;
import dev.kuruma.api.gui.ChatBarView;
import dev.kuruma.api.gui.CosmeticsView;
import dev.kuruma.api.gui.GuiOverlayRenderer;
import dev.kuruma.api.gui.GuiThemeContext;
import dev.kuruma.api.gui.ItemPreviewView;
import dev.kuruma.render.ChatBarLayout;
import dev.kuruma.render.CosmeticsPanel;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

/**
 * Strange Legacy's parts outside its menu.
 *
 * <p>The shulker preview is the reference's (Strange Visuals' Shulker Preview): its background
 * picture stretched over the panel (so only its top-left part with the drawn grid shows, under the
 * slots, as there), an accent dash in the theme's bar colour, the name, a thin line, and rounded
 * slots outlined in the bar colour where they hold something. The panel glides to the mouse, fades
 * and grows a little as it appears, at the reference's rates per frame of 60 a second.
 *
 * <p>The chat translator's bar has no reference; it is drawn as the menu's controls: small cards in
 * the window colour with Inter Medium text, the "on" chip in the bar colour, the language list a
 * card above its chip.
 */
final class StrangeLegacyOverlays implements GuiOverlayRenderer {

    private static final int COLUMNS = 9;
    /** The slots a preview holds: a shulker box's 27. */
    private static final int SLOTS = 27;
    private static final int SLOT = 18;
    private static final int PADDING = 4;
    private static final GuiTexture BACKGROUND = Paint.texture("shulker_background");
    private static final float TEXT = 6;
    private static final float CHIP = 12;

    private final Paint paint = new Paint();
    private final ChatBarLayout bar = new ChatBarLayout();
    private Component title = Component.empty();
    private final ItemStack[] items = new ItemStack[SLOTS];
    private float x;
    private float y;
    private float width;
    private float height;
    private float alpha;
    private float targetX;
    private float targetY;
    private float targetWidth;
    private float targetHeight;
    private float targetAlpha;
    private boolean placed;
    private int columns = COLUMNS;
    private long lastFrame;

    @Override
    public void drawCosmetics(GuiGraphics graphics, CosmeticsView view, GuiThemeContext context) {
        paint.graphics = graphics;
        paint.update(context.theme().palette(), System.currentTimeMillis());
        CosmeticsPanel.draw(graphics, context.client().font, view, (box, kind) -> {
            int fill = switch (kind) {
                case PANEL -> Paint.alpha(paint.bg(), 250);
                case DOLL -> Paint.alpha(paint.bg(), 170);
                case CATEGORY -> Paint.alpha(paint.main(), 210);
                case ROW -> Paint.alpha(paint.bg(), 222);
                case SELECTED, HOVER -> Paint.alpha(paint.main(), 140);
            };
            float radius = kind == CosmeticsPanel.Surface.PANEL ? 6 : 3;
            paint.rect(box.x(), box.y(), box.width(), box.height(), radius, fill);
            paint.border(box.x(), box.y(), box.width(), box.height(), radius, 0.6f, paint.cardBorder());
        }, paint.text(), Paint.alpha(paint.text(), 192), paint.text());
    }

    StrangeLegacyOverlays() {
        java.util.Arrays.fill(items, ItemStack.EMPTY);
    }

    // --- chat bar --------------------------------------------------------------------------------

    @Override
    public void drawChatBar(GuiGraphics graphics, ChatBarView view, int mouseX, int mouseY, int width, int height,
        GuiThemeContext context) {
        paint.graphics = graphics;
        paint.update(context.theme().palette(), System.currentTimeMillis());
        bar.layout(view, text -> Paint.width(TEXT, text),
            text -> dev.kuruma.render.Fonts.covers(dev.kuruma.render.FontFamily.INTER_MEDIUM, text), 4, 2, CHIP, 2, height - 14 - 2);
        for (ChatBarView.Chip chip : ChatBarView.Chip.values()) {
            float chipX = bar.chipX(chip);
            float chipWidth = bar.chipWidth(chip);
            boolean on = chip == ChatBarView.Chip.STATE && view.enabled()
                || chip == ChatBarView.Chip.INCOMING && view.incoming();
            boolean over = chip == bar.chipAt(mouseX, mouseY);
            paint.rect(chipX, bar.top(), chipWidth, CHIP, 3, on ? paint.main() : Paint.alpha(paint.bg(), over ? 255 : 225));
            paint.border(chipX, bar.top(), chipWidth, CHIP, 3, 0.6f, paint.cardBorder());
            boolean dim = !view.enabled() && chip != ChatBarView.Chip.STATE;
            paint.text(TEXT, view.text(chip), chipX + 4, bar.top() + 8, Paint.alpha(paint.text(), dim ? 110 : over ? 255 : 220));
        }
        String status = view.status();
        if (status != null) {
            paint.text(TEXT, status, bar.statusX() + 2, bar.top() + 8, Paint.alpha(paint.text(), 200));
        }
        if (bar.listShown()) {
            paint.rect(bar.listX(), bar.listTop(), bar.listWidth(), bar.listHeight(), 3, Paint.alpha(paint.bg(), 240));
            paint.border(bar.listX(), bar.listTop(), bar.listWidth(), bar.listHeight(), 3, 0.6f, paint.cardBorder());
            int over = bar.rowAt(mouseX, mouseY);
            for (int row = 0; row < bar.rows(); row++) {
                float rowTop = bar.rowTop(row);
                boolean chosen = row == view.chosen();
                // The chosen row is filled like an enabled chip; the accent is too dark to be text on the list.
                if (chosen || row == over) {
                    paint.rect(bar.listX() + 1, rowTop, bar.listWidth() - 2, bar.rowHeight(), 2,
                        chosen ? paint.main() : Paint.alpha(paint.main(), 120));
                }
                int color = chosen ? Paint.alpha(paint.text(), 255) : Paint.alpha(paint.text(), 220);
                paint.text(TEXT, bar.name(row), bar.listX() + 4, rowTop + 8, color);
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
        Minecraft minecraft = Minecraft.getInstance();
        long now = System.nanoTime();
        float frames = lastFrame == 0 ? 1 : Math.min(60, (now - lastFrame) / (1_000_000_000f / 60f));
        lastFrame = now;
        target(minecraft.font, view, mouseX, mouseY, graphics.guiWidth());
        boolean showing = targetAlpha > alpha;
        float move = showing ? 0.26f : 0.18f;
        x = ease(x, targetX, move, frames);
        y = ease(y, targetY, move, frames);
        width = ease(width, targetWidth, move, frames);
        height = ease(height, targetHeight, move, frames);
        alpha = ease(alpha, targetAlpha, showing ? 0.24f : 0.16f, frames);
        if (alpha <= 0.01f && targetAlpha <= 0) {
            alpha = 0;
            placed = false;
            return;
        }
        drawPreview(graphics, minecraft.font, context.theme().palette());
    }

    /** Where the panel heads this frame: by the mouse over a shulker box, otherwise away. */
    private void target(Font font, ItemPreviewView view, int mouseX, int mouseY, int screenWidth) {
        if (view == null) {
            targetAlpha = 0;
            return;
        }
        var stacks = view.items();
        for (int i = 0; i < items.length; i++) {
            items[i] = i < stacks.size() ? stacks.get(i) : ItemStack.EMPTY;
        }
        title = view.title();
        columns = Math.max(1, view.columns());
        int rows = (items.length + columns - 1) / columns;
        float panelWidth = Math.max(columns * SLOT + PADDING * 2 + 2, font.width(title) + PADDING * 2 + 6);
        float panelHeight = rows * SLOT + PADDING * 2 + 14 + 4;
        float panelX = mouseX + 12f;
        float panelY = mouseY - panelHeight - 4f;
        if (panelX + panelWidth > screenWidth) {
            panelX = screenWidth - panelWidth - 2f;
        }
        if (panelY < 2f) {
            panelY = mouseY + 12f;
        }
        targetX = panelX;
        targetY = panelY;
        targetWidth = panelWidth;
        targetHeight = panelHeight;
        targetAlpha = 1;
        if (!placed || alpha <= 0.01f) {
            x = targetX;
            y = targetY;
            width = targetWidth;
            height = targetHeight;
            placed = true;
        }
    }

    private void drawPreview(GuiGraphics graphics, Font font, Palette palette) {
        int left = Math.round(x);
        int top = Math.round(y);
        int panelWidth = Math.round(width);
        int panelHeight = Math.round(height);
        float centerX = left + panelWidth / 2f;
        float centerY = top + panelHeight / 2f;
        float t = 1 - alpha;
        float scale = 0.96f + 0.04f * (1 - t * t * t);
        graphics.pose().pushMatrix();
        graphics.pose().translate(centerX, centerY);
        graphics.pose().scale(scale, scale);
        graphics.pose().translate(-centerX, -centerY);
        Draw.sprite(graphics, BACKGROUND, left, top, panelWidth, panelHeight, with(0xFFFFFF, 255));
        int main = palette.guiRect();
        Draw.insetRect(graphics, left + 6, top + 4, Math.min(44, panelWidth - 12), 2, 1, 1, with(main, 210));
        graphics.drawString(font, title, left + PADDING, top + 6, with(palette.text(), 235), true);
        Draw.insetRect(graphics, left + PADDING, top + 14, panelWidth - PADDING * 2, 1.2f, 0.6f, 1, with(palette.text(), 42));
        int rows = (items.length + columns - 1) / columns;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns && row * columns + column < items.length; column++) {
                ItemStack stack = items[row * columns + column];
                int slotX = left + PADDING + column * SLOT;
                int slotY = top + PADDING + 18 + row * SLOT;
                Draw.insetRect(graphics, slotX, slotY, SLOT - 1, SLOT - 1, 4, 1, with(palette.mainGui(), 120));
                Draw.insetBorder(graphics, slotX, slotY, SLOT - 1, SLOT - 1, 4, 0.8f,
                    stack.isEmpty() ? with(palette.text(), 34) : with(main, 96));
                if (!stack.isEmpty()) {
                    graphics.renderItem(stack, slotX + 1, slotY + 1);
                    graphics.renderItemDecorations(font, stack, slotX + 1, slotY + 1);
                }
            }
        }
        graphics.pose().popMatrix();
    }

    /** {@code color} with alpha {@code alpha} at the panel's fade, as the reference's replAlpha. */
    private int with(int color, int alphaValue) {
        return Math.round(alphaValue * alpha) << 24 | color & 0xFFFFFF;
    }

    /** The reference's per-frame approach at 60 frames a second, over {@code frames} frames. */
    private static float ease(float from, float to, float perFrame, float frames) {
        return to + (from - to) * (float) Math.pow(1 - perFrame, frames);
    }
}
