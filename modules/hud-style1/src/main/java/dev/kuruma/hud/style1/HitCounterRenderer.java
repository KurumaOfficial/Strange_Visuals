package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HitCounterView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.hud.WarningPlaces;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The hit counter in the card look (ADR-0115): the layout's panel round "×" in the description
 * colour and the streak in bold at the reference's size 16, bumped on a hit, over a bar 2 high of
 * the window left in the streak's colour; at style 6's places.
 */
final class HitCounterRenderer implements HudRenderer<HitCounterView> {

    private static final float PAD = 5;
    private static final float SIZE = 16;
    private static final float BAR = 2;
    private static final float BAR_GAP = 3;
    private static final float MIN_WIDTH = 34;
    private static final String SIGN = "×";

    private final ClientTheme theme;

    HitCounterRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    private static String count(HitCounterView view, HudBox box) {
        return Style6HitCounterRenderer.number(box.editing() && view.count() < 2 ? 2 : view.count());
    }

    private static float content(String count) {
        return HudKit.boldWidth(SIZE, SIGN) + 1.5f + HudKit.boldWidth(SIZE, count);
    }

    private static float height() {
        return PAD + HudKit.cell(SIZE) / 2 + BAR_GAP + BAR + PAD;
    }

    @Override
    public void measure(HitCounterView view, HudBox box) {
        Minecraft minecraft = Minecraft.getInstance();
        float width = Math.max(MIN_WIDTH, content(count(view, box)) + PAD * 2);
        float height = height();
        box.size(width, height);
        box.pin(Math.round((minecraft.getWindow().getGuiScaledWidth() - width) / 2),
            Math.round(WarningPlaces.hitCounterTop(view, minecraft.getWindow().getGuiScaledHeight(), height, 1)));
    }

    @Override
    public void draw(GuiGraphics graphics, HitCounterView view, HudBox box) {
        view.frame(System.currentTimeMillis());
        float alpha = (box.editing() ? 1 : view.appear()) * box.opacity();
        if (alpha < 0.01f || view.count() < 2 && !box.editing()) {
            return;
        }
        Style1Palette.use(theme);
        float x = box.x();
        float y = box.y();
        float width = box.width();
        HudKit.panel(graphics, x, y, width, box.height(), 4, 4, 4, 4, Style1Palette.rect(0.7f), alpha);
        String count = count(view, box);
        int color = view.broken() ? HitCounterView.BROKEN : view.color() | 0xFF000000;
        float line = HudKit.cell(SIZE) / 2;
        float textX = x + (width - content(count)) / 2;
        HudKit.boldText(graphics, SIZE, SIGN, textX, y + PAD + 3, Argb.fade(Style1Palette.description() | 0xFF000000, alpha));
        float countX = textX + HudKit.boldWidth(SIZE, SIGN) + 1.5f;
        float countWidth = HudKit.boldWidth(SIZE, count);
        float scale = 1 + 0.18f * view.pop();
        float centreX = countX + countWidth / 2;
        float centreY = y + PAD + line / 2;
        graphics.pose().pushMatrix();
        graphics.pose().translate(centreX, centreY);
        graphics.pose().scale(scale, scale);
        graphics.pose().translate(-centreX, -centreY);
        HudKit.boldText(graphics, SIZE, count, countX, y + PAD + 3, Argb.fade(color, alpha));
        graphics.pose().popMatrix();
        float barY = y + PAD + line + BAR_GAP;
        float barWidth = width - PAD * 2;
        Draw.roundRect(graphics, x + PAD, barY, barWidth, BAR, 1, Argb.fade(Style1Palette.text(0.15f), alpha));
        float filled = barWidth * view.window();
        if (filled > BAR) {
            Draw.roundRect(graphics, x + PAD, barY, filled, BAR, 1, Argb.fade(color, alpha));
        }
    }
}
