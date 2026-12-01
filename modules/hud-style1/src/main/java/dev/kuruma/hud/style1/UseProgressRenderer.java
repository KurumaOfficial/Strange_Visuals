package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.UseProgressView;
import dev.kuruma.render.Argb;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Use Progress in the card layouts 1, 5 and 7: the round card their Target HUD shows beside a target
 * that is using an item - 24 across, the cards' panel at 0.7, the accent's arc from 9.6 to 12 round the
 * item in the middle - on its own, times the element's scale. The completion flash lights the arc,
 * mixing it towards white by up to 0.45 and fading as the flash spreads; the item grows from the
 * middle as the card appears.
 */
final class UseProgressRenderer implements HudRenderer<UseProgressView> {

    static final float SIZE = 24;
    static final float ITEM = 16;
    private static final ItemStack SAMPLE = new ItemStack(Items.GOLDEN_APPLE);

    private final ClientTheme theme;

    UseProgressRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    @Override
    public void measure(UseProgressView view, HudBox box) {
        float size = SIZE * view.scale();
        box.size(size, size);
    }

    /** How far the flash lights a colour towards white: 0.45 at its start, gone as it spreads. */
    static float flashLight(float flash) {
        return flash <= 0 ? 0 : 0.45f * (1 - flash) * (1 - flash);
    }

    @Override
    public void draw(GuiGraphics graphics, UseProgressView view, HudBox box) {
        view.frame(System.currentTimeMillis());
        boolean sample = box.editing() && view.item().isEmpty();
        float appear = sample ? 1 : view.appear();
        float alpha = appear * box.opacity();
        if (alpha < 0.01f) {
            return;
        }
        float scale = view.scale();
        float size = SIZE * scale;
        float x = box.x();
        float y = box.y();
        float radius = size / 2;
        HudKit.panel(graphics, x, y, size, size, radius, radius, radius, radius, Style1Palette.rect(0.7f), alpha);
        long now = System.currentTimeMillis();
        float light = sample ? 0 : flashLight(view.flash());
        int from = Argb.mix(HudKit.fade(Style1Palette.accent(theme), now, 0), 0xFFFFFFFF, light);
        int to = Argb.mix(HudKit.fade(Style1Palette.accent(theme), now, 200), 0xFFFFFFFF, light);
        HudKit.arc(graphics, x + radius, y + radius, 9.6f * scale, 12 * scale, sample ? 0.6f : view.progress(),
            Argb.fade(from, alpha), Argb.fade(to, alpha));
        float itemScale = scale * (float) (1 - Math.pow(1 - appear, 3));
        if (itemScale > 0.01f) {
            graphics.pose().pushMatrix();
            graphics.pose().translate(x + radius - ITEM / 2 * itemScale, y + radius - ITEM / 2 * itemScale);
            graphics.pose().scale(itemScale, itemScale);
            graphics.renderItem(sample ? SAMPLE : view.item(), 0, 0);
            graphics.pose().popMatrix();
        }
    }
}
