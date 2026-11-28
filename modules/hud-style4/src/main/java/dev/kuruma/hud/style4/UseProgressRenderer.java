package dev.kuruma.hud.style4;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.UseProgressView;
import dev.kuruma.render.Argb;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Use Progress in style 4: the card its Target HUD shows beside a target using an item - a panel 34
 * across, radius 8, the item 20 tall near the top and a bar 2 high along the bottom, black under white
 * - on its own, in the reference's units times the element's scale. The completion flash turns the bar
 * to the accent, fading back as it spreads; the item grows from its middle as the card appears.
 */
final class UseProgressRenderer implements HudRenderer<UseProgressView> {

    static final float SIZE = 34;
    static final float ITEM = 20;
    private static final ItemStack SAMPLE = new ItemStack(Items.GOLDEN_APPLE);

    private final Look look;

    UseProgressRenderer(Look look) {
        this.look = look;
    }

    @Override
    public void measure(UseProgressView view, HudBox box) {
        float size = SIZE * view.scale();
        Look.size(box, size, size);
    }

    @Override
    public void draw(GuiGraphics graphics, UseProgressView view, HudBox box) {
        view.frame(System.currentTimeMillis());
        boolean sample = box.editing() && view.item().isEmpty();
        float appear = sample ? 1 : view.appear();
        if (appear < 0.01f) {
            return;
        }
        float scale = view.scale();
        float size = SIZE * scale;
        look.begin(graphics, box);
        look.panel(0, 0, size, size, 8 * scale, appear);
        float grown = (float) (1 - Math.pow(1 - appear, 3));
        float item = ITEM * scale * grown;
        if (item > 0.2f) {
            look.item(sample ? SAMPLE : view.item(), (size - item) / 2, 4 * scale + (ITEM * scale - item) / 2, item);
        }
        float barWidth = size - 10 * scale;
        float barY = size - 6 * scale;
        look.fill(5 * scale, barY, barWidth, 2 * scale, scale, Argb.fade(0xFF000000, appear));
        float progress = Math.clamp(sample ? 0.6f : view.progress(), 0, 1);
        if (progress > 0.005f) {
            float flash = sample ? 0 : view.flash();
            float lit = flash <= 0 ? 0 : (1 - flash) * (1 - flash);
            int color = Argb.mix(Look.WHITE, look.accent() | 0xFF000000, lit);
            look.fill(5 * scale, barY, barWidth * progress, 2 * scale, scale, Argb.fade(color, appear));
        }
        look.end();
    }
}
