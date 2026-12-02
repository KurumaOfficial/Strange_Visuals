package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.ArmorView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Style7Look;
import dev.kuruma.render.Style7Tones;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

/**
 * Style 7's armour ({@code ArmorHUDModule}): right of the vanilla hotbar (28 further when the off hand
 * slot sits there), the hotbar texture's first 61 columns and last 22 as the background, the head
 * first, each piece with the vanilla decorations and its durability left in the vanilla font at
 * 75 % above it: green above 55 %, yellow above 25 %, red below.
 *
 * <p>With Kuruma's styled hotbar on, the vanilla hotbar is gone, so the background is style 7's panel
 * over the blurred scene instead of the texture and the row sits as high as that hotbar.
 */
final class Style7ArmorRenderer implements HudRenderer<ArmorView> {

    private static final Identifier HOTBAR = Identifier.withDefaultNamespace("textures/gui/sprites/hud/hotbar.png");
    private static final float DURABILITY_SCALE = 0.75f;

    private final ClientTheme theme;
    private final Style7Tones tones = new Style7Tones();

    Style7ArmorRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    @Override
    public void measure(ArmorView view, HudBox box) {
        Minecraft minecraft = Minecraft.getInstance();
        int screenWidth = minecraft.getWindow().getGuiScaledWidth();
        int screenHeight = minecraft.getWindow().getGuiScaledHeight();
        boolean column = view.vertical();
        box.size(column ? 22 : 82, column ? 82 : 22);
        box.pin((screenWidth - 182) / 2 + 190 + (view.rightHanded() ? 0 : 28),
            screenHeight - 22 - (view.styledHotbar() ? 8 : 0) - (column ? 60 : 0));
    }

    /** Style 7's durability colour by the share left. */
    static int durabilityColor(float left) {
        return left > 0.55f ? 0xFF55FF55 : left > 0.25f ? 0xFFFFFF55 : 0xFFFF5555;
    }

    @Override
    public void draw(GuiGraphics graphics, ArmorView view, HudBox box) {
        int x = (int) box.x();
        int y = (int) box.y();
        float alpha = box.opacity();
        boolean column = view.vertical();
        if (view.styledHotbar() || column) {
            // The hotbar's texture is a row; upright, the plate is style 7's panel whatever the hotbar is.
            if (view.background()) {
                SurfaceLook look = SurfaceLook.resolve(theme.hudDesign(), SurfaceLook.STYLE7);
                tones.update(look, theme);
                float width = column ? 22 : 82;
                float height = column ? 82 : 22;
                tones.panelGlow(graphics, x, y, width, height, Style7Card.MARGIN, Style7Card.SCALE, alpha, look.glowLevel(theme));
                Style7Look.hudBlurred(graphics, x, y, width, height, Style7Card.MARGIN,
                    Style7Tones.withAlpha(tones.panel, (tones.panel >>> 24) / 255.0f * alpha));
            }
        } else if (view.background()) {
            int tint = Math.round(alpha * 255) << 24 | 0xFFFFFF;
            graphics.blit(RenderPipelines.GUI_TEXTURED, HOTBAR, x, y, 0, 0, 61, 22, 182, 22, tint);
            graphics.blit(RenderPipelines.GUI_TEXTURED, HOTBAR, x + 60, y, 160, 0, 22, 22, 182, 22, tint);
        }
        Minecraft minecraft = Minecraft.getInstance();
        for (int i = 0; i < ArmorView.SLOTS; i++) {
            // The view lists the feet first; style 7 draws the head first.
            ItemStack stack = view.stack(ArmorView.SLOTS - 1 - i);
            if (stack.isEmpty()) {
                continue;
            }
            int slotX = column ? x + 3 : x + i * 20 + 3;
            int slotY = column ? y + i * 20 + 3 : y + 3;
            // Upright, the figure sits over the item's lower edge: the rows are too close for one above it.
            if (!column && view.showDamage()) {
                durability(graphics, minecraft.font, stack, slotX, y - 7, alpha);
            }
            graphics.renderItem(stack, slotX, slotY);
            graphics.renderItemDecorations(minecraft.font, stack, slotX, slotY);
            if (column && view.showDamage()) {
                durability(graphics, minecraft.font, stack, slotX, slotY + 9, alpha);
            }
        }
    }

    private static void durability(GuiGraphics graphics, Font font, ItemStack stack, int x, int y, float alpha) {
        if (!stack.isDamageableItem()) {
            return;
        }
        int max = Math.max(stack.getMaxDamage(), 1);
        int left = Math.max(max - stack.getDamageValue(), 0);
        String text = String.valueOf(left);
        int color = durabilityColor((float) (max - stack.getDamageValue()) / max);
        int textX = Math.round((x + 8) / DURABILITY_SCALE - font.width(text) / 2.0f);
        int textY = Math.round(y / DURABILITY_SCALE);
        graphics.pose().pushMatrix();
        graphics.pose().scale(DURABILITY_SCALE, DURABILITY_SCALE);
        graphics.drawString(font, text, textX, textY, color & 0xFFFFFF | Math.round(alpha * 255) << 24, true);
        graphics.pose().popMatrix();
    }
}
