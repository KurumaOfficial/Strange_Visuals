package dev.kuruma.hud.style2;

import dev.kuruma.api.hud.HitCounterView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.hud.WarningPlaces;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The hit counter in this style's way (ADR-0115): the client rect round "×" in the dimmed text
 * colour and the streak at size 7, bumped on a hit, over a bar 2 high of the window left in the
 * streak's colour on a faint track; at style 6's places.
 */
final class HitCounterRenderer implements HudRenderer<HitCounterView> {

    private static final float PAD = 6;
    private static final float TEXT = 9;
    private static final float BAR = 2;
    private static final float BAR_GAP = 3;
    private static final float MIN_WIDTH = 34;
    private static final int SIZE = 7;
    private static final String SIGN = "×";
    private static final String[] NUMBERS = new String[100];

    private final Kit kit;

    HitCounterRenderer(Kit kit) {
        this.kit = kit;
    }

    static String number(int count) {
        if (count < 0 || count >= NUMBERS.length) {
            return Integer.toString(count);
        }
        if (NUMBERS[count] == null) {
            NUMBERS[count] = Integer.toString(count);
        }
        return NUMBERS[count];
    }

    private static String count(HitCounterView view, HudBox box) {
        return number(box.editing() && view.count() < 2 ? 2 : view.count());
    }

    private float content(String count) {
        return kit.width(SIZE, SIGN) + 2 + kit.width(SIZE, count);
    }

    @Override
    public void measure(HitCounterView view, HudBox box) {
        kit.update();
        var window = Minecraft.getInstance().getWindow();
        float width = Math.max(MIN_WIDTH, content(count(view, box)) + PAD * 2);
        float height = PAD + TEXT + BAR_GAP + BAR + PAD;
        box.size(width, height);
        box.pin(Math.round((window.getGuiScaledWidth() - width) / 2),
            Math.round(WarningPlaces.hitCounterTop(view, window.getGuiScaledHeight(), height, 1)));
    }

    @Override
    public void draw(GuiGraphics graphics, HitCounterView view, HudBox box) {
        view.frame(System.currentTimeMillis());
        float alpha = (box.editing() ? 1 : view.appear()) * box.opacity();
        if (alpha < 0.01f || view.count() < 2 && !box.editing()) {
            return;
        }
        float x = box.x();
        float y = box.y();
        float width = box.width();
        kit.clientRect(graphics, x, y, width, box.height(), alpha);
        String count = count(view, box);
        int color = view.broken() ? HitCounterView.BROKEN : view.color() | 0xFF000000;
        float baseline = y + PAD + TEXT / 2 + 2.5f;
        float textX = x + (width - content(count)) / 2;
        kit.text(graphics, SIZE, SIGN, textX, baseline, kit.text(150, alpha));
        float countX = textX + kit.width(SIZE, SIGN) + 2;
        float centreX = countX + kit.width(SIZE, count) / 2;
        float centreY = y + PAD + TEXT / 2;
        float scale = 1 + 0.18f * view.pop();
        graphics.pose().pushMatrix();
        graphics.pose().translate(centreX, centreY);
        graphics.pose().scale(scale, scale);
        graphics.pose().translate(-centreX, -centreY);
        kit.text(graphics, SIZE, count, countX, baseline, Kit.fade(color, alpha));
        graphics.pose().popMatrix();
        float barY = y + PAD + TEXT + BAR_GAP;
        float barWidth = width - PAD * 2;
        Kit.round(graphics, x + PAD, barY, barWidth, BAR, 1, kit.text(36, alpha));
        float filled = barWidth * view.window();
        if (filled > BAR) {
            Kit.round(graphics, x + PAD, barY, filled, BAR, 1, Kit.fade(color, alpha));
        }
    }
}
