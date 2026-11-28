package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.InventoryView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.hud.SlotHighlight;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The sixth layout's inventory grid, with independent backgrounds for the panel and slots; the item
 * highlights lie between a slot's background and its item.
 */
final class Style6InventoryRenderer implements HudRenderer<InventoryView> {

    private static final GuiTexture ICON = GuiTexture.classpath("/assets/kuruma/textures/hud/inv.png");
    private static final int COLUMNS = 9;
    private static final int ROWS = 3;
    private static final int CELL = 16;
    private static final int GAP = 2;
    private static final int PADDING = 3;
    private static final int HEADER = 15;
    private static final int WIDTH = COLUMNS * CELL + (COLUMNS - 1) * GAP + 2 * PADDING;
    private static final int HEIGHT = ROWS * CELL + (ROWS - 1) * GAP + 2 * PADDING;
    private static final int NATIVE_BACKGROUND = 0x50000000;
    private static final float PANEL_RADIUS = 4;
    private static final float SLOT_RADIUS = 2;

    private final ClientTheme theme;
    private final Style6Card colors;

    Style6InventoryRenderer(ClientTheme theme) {
        this.theme = theme;
        colors = new Style6Card(theme);
    }

    @Override
    public void measure(InventoryView view, HudBox box) {
        float scale = view.style6Scale();
        box.size(WIDTH * scale, height(view) * scale);
        box.growLeftOnRightHalf();
        box.fitHorizontally();
    }

    private static int height(InventoryView view) {
        return HEIGHT + (view.showHeader() ? HEADER : 0);
    }

    @Override
    public void draw(GuiGraphics graphics, InventoryView view, HudBox box) {
        SurfaceLook look = SurfaceLook.resolve(theme.hudDesign(), SurfaceLook.STYLE6);
        int outer = look == SurfaceLook.STYLE6 ? NATIVE_BACKGROUND : look.paletteFor(theme).rect();
        int slots = look == SurfaceLook.STYLE6 ? NATIVE_BACKGROUND
            : Argb.fade(look.paletteFor(theme).mainGui(), 0.72f);
        float opacity = box.opacity();
        colors.use(opacity);
        float scale = view.style6Scale();
        graphics.pose().pushMatrix();
        graphics.pose().translate(box.x(), box.y());
        graphics.pose().scale(scale, scale);
        try {
            if (view.style6Background()) {
                Draw.roundRect(graphics, 0, 0, WIDTH, height(view), PANEL_RADIUS, Argb.fade(outer, opacity));
                if (view.showHeader() && view.darkenHeader()) {
                    int shade = Argb.fade(Argb.mix(outer, 0xFF000000, 0.32f), opacity);
                    Draw.roundRect(graphics, 0, 0, WIDTH, HEADER, PANEL_RADIUS, PANEL_RADIUS, 0, 0, shade);
                }
            }
            if (view.showHeader()) {
                header(graphics, view, look, opacity);
            }
            drawSlots(graphics, view, Argb.fade(slots, opacity), opacity);
        } finally {
            graphics.pose().popMatrix();
        }
    }

    private void header(GuiGraphics graphics, InventoryView view, SurfaceLook look, float opacity) {
        float titleY = (HEADER - Fonts.lineHeight(colors.medium, Style6Card.TITLE)) / 2;
        Draw.text(graphics, colors.medium, Style6Card.TITLE, view.title(), PADDING * 2, titleY, colors.title);
        if (view.icons().visible()) {
            float icon = 8;
            var icons = view.icons();
            int tint = colors.title;
            if (icons.colored()) {
                int accent = look.accent(theme);
                tint = Argb.fade(icons.gradient() ? HudKit.fade(accent, System.currentTimeMillis(), 8) : accent, opacity);
            }
            Draw.sprite(graphics, ICON, WIDTH - PADDING * 2 - icon, (HEADER - icon) / 2, icon, icon, tint);
        }
    }

    private void drawSlots(GuiGraphics graphics, InventoryView view, int color, float opacity) {
        int top = PADDING + (view.showHeader() ? HEADER : 0);
        boolean showBackground = view.style6SlotBackground();
        var highlights = view.highlights();
        long millis = System.currentTimeMillis();
        var font = Minecraft.getInstance().font;
        for (int i = 0; i < InventoryView.SLOTS; i++) {
            int x = PADDING + (i % COLUMNS) * (CELL + GAP);
            int y = top + (i / COLUMNS) * (CELL + GAP);
            if (showBackground) {
                Draw.roundRect(graphics, x, y, CELL, CELL, SLOT_RADIUS, color);
            }
            var stack = view.stack(i);
            if (!stack.isEmpty()) {
                SlotHighlight.under(graphics, highlights, stack, x, y, opacity, millis);
                graphics.renderItem(stack, x, y);
                graphics.renderItemDecorations(font, stack, x, y);
            }
        }
    }
}
