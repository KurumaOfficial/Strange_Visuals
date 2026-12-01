package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.ArmorView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Argb;
import dev.kuruma.render.ItemDecorations;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

/**
 * The reference's Armor beside the vanilla hotbar: two slices of the hotbar texture as the
 * background, the four armour pieces boots first, on the side away from the main hand.
 */
final class ArmorRenderer implements HudRenderer<ArmorView> {

    private static final Identifier HOTBAR = Identifier.withDefaultNamespace("hud/hotbar");
    private static final int SLICE = 41;
    private static final float PERCENT_SCALE = 0.5f;

    private final ClientTheme theme;
    private final boolean style6;

    ArmorRenderer(ClientTheme theme) {
        this(theme, false);
    }

    ArmorRenderer(ClientTheme theme, boolean style6) {
        this.theme = theme;
        this.style6 = style6;
    }

    @Override
    public void measure(ArmorView view, HudBox box) {
        Minecraft minecraft = Minecraft.getInstance();
        int screenWidth = minecraft.getWindow().getGuiScaledWidth();
        int screenHeight = minecraft.getWindow().getGuiScaledHeight();
        boolean column = view.vertical();
        box.size(column ? 22 : 82, column ? 82 : 22);
        // Upright, the column keeps the hotbar-side edge of the row and the row's bottom.
        box.pin(screenWidth / 2 + (view.rightHanded() ? 100 : column ? -127 : -187),
            screenHeight - (view.styledHotbar() ? 27 : 19) - (column ? 60 : 0));
    }

    @Override
    public void draw(GuiGraphics graphics, ArmorView view, HudBox box) {
        int x = (int) box.x();
        int y = (int) box.y();
        boolean column = view.vertical();
        if (view.styledHotbar() || column) {
            // The hotbar's texture is a row; upright, the plate is the layout's panel whatever the hotbar is.
            Style1Palette.use(theme);
            if (view.background()) {
                HudKit.panel(graphics, x - 0.5f, y - 0.5f, column ? 23 : 83, column ? 83 : 23, 3, 3, 3, 3,
                    Style1Palette.rect(0.7f), box.opacity());
            }
            drawSlots(graphics, view, x + 3, y + 3, box.opacity(), column);
            return;
        }
        if (view.background()) {
            graphics.enableScissor(x - 3, y - 3, x - 3 + SLICE, y - 3 + 22);
            graphics.blitSprite(RenderPipelines.GUI_TEXTURED, HOTBAR, x - 3, y - 3, 182, 22);
            graphics.disableScissor();
            graphics.enableScissor(x + SLICE - 3, y - 3, x + SLICE - 3 + SLICE, y - 3 + 22);
            graphics.blitSprite(RenderPipelines.GUI_TEXTURED, HOTBAR, x - 103, y - 3, 182, 22);
            graphics.disableScissor();
        }
        drawSlots(graphics, view, x, y, box.opacity(), false);
    }

    private void drawSlots(GuiGraphics graphics, ArmorView view, int x, int y, float opacity, boolean column) {
        Font font = Minecraft.getInstance().font;
        ArmorView.Durability mode = style6 ? view.style6Durability() : ArmorView.Durability.BAR;
        for (int i = 0; i < ArmorView.SLOTS; i++) {
            ItemStack stack = view.stack(i);
            if (stack.isEmpty()) {
                continue;
            }
            // Upright, the helmet is on top.
            int itemX = column ? x : x + i * 20;
            int itemY = column ? y + (ArmorView.SLOTS - 1 - i) * 20 : y;
            graphics.renderItem(stack, itemX, itemY);
            if (mode != ArmorView.Durability.BAR && stack.getMaxDamage() > 0
                && graphics instanceof ItemDecorations decorations) {
                decorations.kuruma$renderDecorationsWithoutBar(font, stack, itemX, itemY);
                if (mode != ArmorView.Durability.HIDDEN) {
                    drawLeft(graphics, font, stack, itemX, itemY, opacity, mode == ArmorView.Durability.NUMBERS);
                }
            } else {
                graphics.renderItemDecorations(font, stack, itemX, itemY);
            }
        }
    }

    private static void drawLeft(GuiGraphics graphics, Font font, ItemStack stack, int x, int y, float opacity,
                                 boolean points) {
        int percent = remainingPercent(stack.getMaxDamage(), stack.getDamageValue());
        int color = Argb.fade(percentColor(percent), opacity);
        if ((color >>> 24) < 4) {
            return; // The vanilla font treats a near-zero alpha as opaque.
        }
        String label = points ? String.valueOf(remainingPoints(stack.getMaxDamage(), stack.getDamageValue())) : percent + "%";
        graphics.pose().pushMatrix();
        try {
            graphics.pose().translate(x, y + 12).scale(PERCENT_SCALE, PERCENT_SCALE);
            int centered = (int) (8.5f / PERCENT_SCALE - font.width(label) / 2f);
            graphics.drawString(font, label, centered, 0, color, true);
        } finally {
            graphics.pose().popMatrix();
        }
    }

    /** The uses left, from none to the most the piece has. */
    static int remainingPoints(int maxDamage, int damage) {
        return maxDamage - Math.clamp(damage, 0, maxDamage);
    }

    static int remainingPercent(int maxDamage, int damage) {
        return Math.round((1 - Math.clamp(damage, 0, maxDamage) / (float) maxDamage) * 100);
    }

    static int percentColor(int percent) {
        return percent > 50 ? 0xFF55FF55 : percent > 25 ? 0xFFFFFF55 : 0xFFFF5555;
    }
}
