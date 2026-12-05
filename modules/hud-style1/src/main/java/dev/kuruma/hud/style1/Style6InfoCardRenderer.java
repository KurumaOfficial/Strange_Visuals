package dev.kuruma.hud.style1;

import net.minecraft.resources.Identifier;
import dev.kuruma.render.hud.CardPicture;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.InfoCardView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.HudBlur;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 6's info card (TNT timer, fall damage), in its unit: a card of the HUD cards' colours, 28 high and
 * radius 8 as the target card's, darkening towards the top with a hairline of white at 10/255 inside its
 * edge; the item 12 across at (7, 8); the figure after it in the medium face at 9.5,
 * red as the danger grows, and the line under it in the regular face at 6 in the card's text colour at 0.6.
 * The element's scale multiplies all of it.
 */
final class Style6InfoCardRenderer implements HudRenderer<InfoCardView> {

    static final float HEIGHT = 28;
    static final float RADIUS = 8;
    static final float VALUE = 9.5f;
    static final float DETAIL = 6;
    static final int HAIRLINE = 0x0AFFFFFF;
    private static final float PAD = 7;
    private static final float ICON = 12;
    private static final float MIN_WIDTH = 52;
    private static final int DANGER = 0xFFFF6464;

    private final Style6Card card;

    Style6InfoCardRenderer(ClientTheme theme) {
        this.card = new Style6Card(theme);
    }

    private float width(InfoCardView view) {
        card.use(1);
        float text = Math.max(Fonts.width(card.medium, VALUE, view.value()), Fonts.width(card.regular, DETAIL, view.detail()));
        return Math.max(MIN_WIDTH, PAD + ICON + 4 + text + PAD);
    }

    @Override
    public void measure(InfoCardView view, HudBox box) {
        float scale = view.scale();
        box.size((float) Math.ceil(width(view) * scale), HEIGHT * scale);
    }

    @Override
    public void draw(GuiGraphics graphics, InfoCardView view, HudBox box) {
        view.frame(System.currentTimeMillis());
        float alpha = (box.editing() && view.appear() < 1 ? 1 : view.appear()) * box.opacity();
        if (alpha < 0.01f) {
            return;
        }
        card.use(alpha);
        float zoom = view.scale();
        var pose = graphics.pose();
        pose.pushMatrix();
        pose.translate(box.x(), box.y());
        pose.scale(zoom, zoom);
        float x = 0;
        float y = 0;
        float width = box.width() / zoom;
        int fillTop = card.top;
        int fillBottom = card.bottom;
        if (view.style6Blur() && HudBlur.panel(graphics, x, y, width, HEIGHT, RADIUS, alpha)) {
            fillTop = Argb.fade(fillTop, HudBlur.FILL);
            fillBottom = Argb.fade(fillBottom, HudBlur.FILL);
        }
        Draw.gradientRect(graphics, x, y, width, HEIGHT, RADIUS, fillTop, fillTop, fillBottom, fillBottom);
        Draw.outline(graphics, x, y, width, HEIGHT, RADIUS, 0.5f, Argb.fade(HAIRLINE, alpha));
        float scale = ICON / 16f;
        graphics.pose().pushMatrix();
        graphics.pose().translate(x + PAD, y + (HEIGHT - ICON) / 2);
        graphics.pose().scale(scale, scale);
        Identifier picture = view.picture();
        if (picture != null) {
            CardPicture.draw(graphics, picture, 0, 0, 16, alpha);
        } else {
            graphics.renderItem(view.icon(), 0, 0);
        }
        graphics.pose().popMatrix();
        float textX = x + PAD + ICON + 4;
        boolean detail = !view.detail().isEmpty();
        float valueHeight = Fonts.lineHeight(card.medium, VALUE);
        float detailHeight = detail ? Fonts.lineHeight(card.regular, DETAIL) : 0;
        float top = y + (HEIGHT - valueHeight - detailHeight) / 2;
        int color = Argb.mix(card.title, DANGER, view.danger());
        Draw.text(graphics, card.medium, VALUE, view.value(), textX, top, color);
        if (detail) {
            Draw.text(graphics, card.regular, DETAIL, view.detail(), textX, top + valueHeight, Argb.fade(card.text, 0.6f));
        }
        pose.popMatrix();
    }
}
