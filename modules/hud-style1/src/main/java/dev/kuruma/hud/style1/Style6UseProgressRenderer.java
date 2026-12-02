package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.UseProgressView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.HudBlur;
import dev.kuruma.render.Style6Ring;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Style 6's Use Progress, from its 2.0 reference, in its unit: a round surface 32 across in the cards'
 * colours (darkening towards the top) with a hairline of white at 10/255 inside its edge, the item
 * 16 across in the middle, and around it the reference's progress ring (radius 13, 2 thick) in the
 * accent over a track of white at 38/255. The element's scale multiplies all of it; it fades in and
 * out with the view, the item growing from the middle as it appears. The sizes and the track are this
 * client's: the reference sets them in code that is not in its snapshot.
 */
final class Style6UseProgressRenderer implements HudRenderer<UseProgressView> {

    static final float SIZE = 32;
    static final float ITEM = 16;
    static final float RING_RADIUS = 13;
    static final float RING_THICKNESS = 2;
    static final int TRACK = 0x26FFFFFF;
    static final int HAIRLINE = 0x0AFFFFFF;
    /** What the editor shows while nothing is in use. */
    private static final ItemStack SAMPLE = new ItemStack(Items.GOLDEN_APPLE);

    private final Style6Card card;

    Style6UseProgressRenderer(ClientTheme theme) {
        this.card = new Style6Card(theme);
    }

    @Override
    public void measure(UseProgressView view, HudBox box) {
        float size = SIZE * view.scale();
        box.size(size, size);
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
        float cx = x + size / 2;
        float cy = y + size / 2;
        card.use(alpha);
        int fillTop = card.top;
        int fillBottom = card.bottom;
        if (view.style6Blur() && HudBlur.panel(graphics, x, y, size, size, size / 2, alpha)) {
            fillTop = Argb.fade(fillTop, HudBlur.FILL);
            fillBottom = Argb.fade(fillBottom, HudBlur.FILL);
        }
        Draw.gradientRect(graphics, x, y, size, size, size / 2, fillTop, fillTop, fillBottom, fillBottom);
        Draw.outline(graphics, x, y, size, size, size / 2, 0.5f, Argb.fade(HAIRLINE, alpha));
        float progress = sample ? 0.6f : view.progress();
        Style6Ring.draw(graphics, cx, cy, RING_RADIUS * scale, RING_THICKNESS * scale, progress,
            sample ? 0 : view.flash(), System.nanoTime() / 1e9, card.accentTop, TRACK, alpha);
        ItemStack item = sample ? SAMPLE : view.item();
        float itemScale = scale * (float) (1 - Math.pow(1 - appear, 3));
        if (itemScale > 0.01f) {
            graphics.pose().pushMatrix();
            graphics.pose().translate(cx - ITEM / 2 * itemScale, cy - ITEM / 2 * itemScale);
            graphics.pose().scale(itemScale, itemScale);
            graphics.renderItem(item, 0, 0);
            graphics.pose().popMatrix();
        }
    }
}
