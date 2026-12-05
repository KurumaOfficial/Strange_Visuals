package dev.kuruma.hud.style1;

import net.minecraft.resources.Identifier;
import dev.kuruma.render.hud.CardPicture;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.InfoCardView;
import dev.kuruma.render.Argb;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The info card (TNT timer, fall damage) in the card layouts 1, 5 and 7: a panel of the cards (radius 4, the
 * panel colour at 0.7) 22 high with the item 16 across at its left, the figure after it at the cards' row
 * size, turning red as the danger grows, and a line under it at two thirds of that size. The element's scale
 * multiplies all of it; the card fades with the view.
 */
final class InfoCardRenderer implements HudRenderer<InfoCardView> {

    static final float HEIGHT = 22;
    static final float VALUE = 14;
    static final float DETAIL = 10;
    private static final float PAD = 5;
    private static final float ICON = 16;
    private static final float MIN_WIDTH = 48;
    private static final int DANGER = 0xFFFF5555;

    private final ClientTheme theme;

    InfoCardRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    private static float width(InfoCardView view) {
        float text = Math.max(HudKit.width(VALUE, view.value()), HudKit.width(DETAIL, view.detail()));
        return Math.max(MIN_WIDTH, PAD + ICON + 3 + text + PAD);
    }

    @Override
    public void measure(InfoCardView view, HudBox box) {
        float scale = view.scale();
        box.size(width(view) * scale, HEIGHT * scale);
    }

    @Override
    public void draw(GuiGraphics graphics, InfoCardView view, HudBox box) {
        view.frame(System.currentTimeMillis());
        float alpha = (box.editing() && view.appear() < 1 ? 1 : view.appear()) * box.opacity();
        if (alpha < 0.01f) {
            return;
        }
        float scale = view.scale();
        graphics.pose().pushMatrix();
        graphics.pose().translate(box.x(), box.y());
        graphics.pose().scale(scale, scale);
        float width = width(view);
        HudKit.panel(graphics, 0, 0, width, HEIGHT, 4, 4, 4, 4, Style1Palette.rect(0.7f), alpha);
        Identifier picture = view.picture();
        if (picture != null) {
            CardPicture.draw(graphics, picture, PAD, (HEIGHT - ICON) / 2, ICON, alpha);
        } else {
            HudKit.item(graphics, view.icon(), PAD - 1, (HEIGHT - ICON) / 2 - 1, 1, false);
        }
        float textX = PAD + ICON + 3;
        boolean detail = !view.detail().isEmpty();
        float valueHeight = HudKit.cell(VALUE) / 2;
        float detailHeight = detail ? HudKit.cell(DETAIL) / 2 : 0;
        float top = (HEIGHT - valueHeight - detailHeight) / 2;
        int color = HudKit.mix(Style1Palette.text(1), DANGER, view.danger());
        HudKit.text(graphics, VALUE, view.value(), textX, top, Argb.fade(color, alpha));
        if (detail) {
            HudKit.text(graphics, DETAIL, view.detail(), textX, top + valueHeight, Argb.fade(Style1Palette.text(0.6f), alpha));
        }
        graphics.pose().popMatrix();
    }
}
