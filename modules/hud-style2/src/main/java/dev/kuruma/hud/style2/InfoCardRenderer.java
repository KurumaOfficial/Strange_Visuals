package dev.kuruma.hud.style2;

import net.minecraft.resources.Identifier;
import dev.kuruma.render.hud.CardPicture;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.InfoCardView;
import dev.kuruma.render.Argb;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The info card (TNT timer, fall damage) in layouts 2 and 8: a box of the background colour (radius 4) 22
 * high with the item 12 across at its left, the figure after it in the design font at 7, turning red as the
 * danger grows, and the line under it at 5 in the text colour at 0.6. The element's scale multiplies all
 * of it.
 */
final class InfoCardRenderer implements HudRenderer<InfoCardView> {

    static final float HEIGHT = 22;
    static final int VALUE = 7;
    static final int DETAIL = 5;
    private static final float PAD = 5;
    private static final float ICON = 12;
    private static final float MIN_WIDTH = 46;
    private static final int DANGER = 0xFFFF5C5C;

    private final Kit kit;

    InfoCardRenderer(Kit kit) {
        this.kit = kit;
    }

    private float width(InfoCardView view) {
        float text = Math.max(kit.width(VALUE, view.value()), kit.width(DETAIL, view.detail()));
        return Math.max(MIN_WIDTH, PAD + ICON + 4 + text + PAD);
    }

    @Override
    public void measure(InfoCardView view, HudBox box) {
        float scale = view.scale();
        box.size(width(view) * scale, HEIGHT * scale);
    }

    @Override
    public void draw(GuiGraphics graphics, InfoCardView view, HudBox box) {
        kit.update();
        view.frame(System.currentTimeMillis());
        float opacity = (box.editing() && view.appear() < 1 ? 1 : view.appear()) * box.opacity();
        if (opacity < 0.01f) {
            return;
        }
        float scale = view.scale();
        graphics.pose().pushMatrix();
        graphics.pose().translate(box.x(), box.y());
        graphics.pose().scale(scale, scale);
        float width = width(view);
        Kit.round(graphics, 0, 0, width, HEIGHT, 4, kit.background(opacity));
        Identifier picture = view.picture();
        if (picture != null) {
            CardPicture.draw(graphics, picture, PAD, (HEIGHT - ICON) / 2, ICON, opacity);
        } else {
            Kit.item(graphics, view.icon(), PAD, (HEIGHT - ICON) / 2, ICON / 16f);
        }
        float textX = PAD + ICON + 4;
        boolean detail = !view.detail().isEmpty();
        float block = detail ? VALUE + DETAIL + 1 : VALUE;
        float baseline = (HEIGHT - block) / 2 + VALUE * 0.85f;
        int color = Argb.mix(kit.text(235, opacity), Kit.with(DANGER & 0xFFFFFF, 255, opacity), view.danger());
        kit.text(graphics, VALUE, view.value(), textX, baseline, color);
        if (detail) {
            kit.text(graphics, DETAIL, view.detail(), textX, baseline + DETAIL + 1, kit.text(150, opacity));
        }
        graphics.pose().popMatrix();
    }
}
