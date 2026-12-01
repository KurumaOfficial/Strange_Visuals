package dev.kuruma.hud.style2;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.UseProgressView;
import dev.kuruma.render.Argb;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Use Progress in layouts 2 and 8: the round card their Target HUD shows beside a target using an
 * item - 22 across in the background colour at its own alpha, a faint full ring of dots and a bright arc of them from
 * the top, the item at 0.75 in the middle - on its own, times the element's scale. The completion
 * flash turns the bright dots to the accent, fading back as it spreads; the item grows from the
 * middle as the card appears.
 */
final class UseProgressRenderer implements HudRenderer<UseProgressView> {

    static final float CIRCLE = 22;
    private static final ItemStack SAMPLE = new ItemStack(Items.GOLDEN_APPLE);

    private final Kit kit;

    UseProgressRenderer(Kit kit) {
        this.kit = kit;
    }

    @Override
    public void measure(UseProgressView view, HudBox box) {
        float size = CIRCLE * view.scale();
        box.size(size, size);
    }

    @Override
    public void draw(GuiGraphics graphics, UseProgressView view, HudBox box) {
        view.frame(System.currentTimeMillis());
        boolean sample = box.editing() && view.item().isEmpty();
        float appear = sample ? 1 : view.appear();
        float opacity = appear * box.opacity();
        if (opacity < 0.01f) {
            return;
        }
        float scale = view.scale();
        float size = CIRCLE * scale;
        float x = box.x();
        float y = box.y();
        float cx = x + size / 2;
        float cy = y + size / 2;
        Kit.round(graphics, x, y, size, size, size / 2, kit.background(opacity));
        Kit.dotArc(graphics, cx, cy, size / 2, size / 2 - 2.5f * scale, 1, kit.text(38, opacity));
        float progress = sample ? 0.6f : view.progress();
        if (progress > 0.005f) {
            float flash = sample ? 0 : view.flash();
            float lit = flash <= 0 ? 0 : (1 - flash) * (1 - flash);
            int color = Argb.mix(kit.text(235, opacity), Kit.with(kit.accent(), 255, opacity), lit);
            Kit.dotArc(graphics, cx, cy, size / 2, size / 2 - 2.5f * scale, Math.min(1, progress), color);
        }
        float itemScale = 0.75f * scale * (float) (1 - Math.pow(1 - appear, 3));
        if (itemScale > 0.01f) {
            Kit.item(graphics, sample ? SAMPLE : view.item(), cx - 8 * itemScale, cy - 8 * itemScale, itemScale);
        }
    }
}
