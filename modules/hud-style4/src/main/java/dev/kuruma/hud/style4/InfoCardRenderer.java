package dev.kuruma.hud.style4;

import net.minecraft.resources.Identifier;
import dev.kuruma.render.hud.CardPicture;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.InfoCardView;
import dev.kuruma.render.Argb;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The info card (TNT timer, fall damage) in style 4, in the reference's units: a panel of the style
 * (radius 8) 44 high with the item 28 across at its left, the figure after it at 16, white and turning red
 * as the danger grows, and the line under it at 11 in the grey of names. The element's scale multiplies
 * all of it.
 */
final class InfoCardRenderer implements HudRenderer<InfoCardView> {

    static final float HEIGHT = 44;
    static final float VALUE = 16;
    static final float DETAIL = 11;
    private static final float PAD = 8;
    private static final float ICON = 28;
    private static final float MIN_WIDTH = 100;
    private static final int DANGER = 0xFFFF5555;

    private final Look look;

    InfoCardRenderer(Look look) {
        this.look = look;
    }

    private float width(InfoCardView view) {
        float text = Math.max(look.width(VALUE, view.value()), look.width(DETAIL, view.detail()));
        return Math.max(MIN_WIDTH, PAD + ICON + 7 + text + PAD);
    }

    @Override
    public void measure(InfoCardView view, HudBox box) {
        float scale = view.scale();
        Look.size(box, width(view) * scale, HEIGHT * scale);
    }

    @Override
    public void draw(GuiGraphics graphics, InfoCardView view, HudBox box) {
        view.frame(System.currentTimeMillis());
        float appear = box.editing() && view.appear() < 1 ? 1 : view.appear();
        if (appear < 0.01f) {
            return;
        }
        float scale = view.scale();
        look.begin(graphics, box);
        graphics.pose().pushMatrix();
        graphics.pose().scale(scale, scale);
        float width = width(view);
        look.panel(0, 0, width, HEIGHT, 8, appear);
        Identifier picture = view.picture();
        if (picture != null) {
            CardPicture.draw(graphics, picture, PAD, (HEIGHT - ICON) / 2, ICON, appear * box.opacity());
        } else {
            look.item(view.icon(), PAD, (HEIGHT - ICON) / 2, ICON);
        }
        float textX = PAD + ICON + 7;
        boolean detail = !view.detail().isEmpty();
        float block = detail ? VALUE + DETAIL : VALUE;
        float top = (HEIGHT - block) / 2;
        look.text(VALUE, view.value(), textX, top, Argb.mix(Look.WHITE, DANGER, view.danger()), appear);
        if (detail) {
            look.text(DETAIL, view.detail(), textX, top + VALUE, Look.NAME, appear);
        }
        graphics.pose().popMatrix();
        look.end();
    }
}
