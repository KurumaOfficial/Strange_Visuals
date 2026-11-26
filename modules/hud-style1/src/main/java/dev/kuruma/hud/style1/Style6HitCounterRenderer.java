package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HitCounterView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.hud.WarningPlaces;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 6's Hit Counter, in its unit: "×" in (150, 150, 170) and the streak after it 1.5 apart in
 * the medium face at 13, each over a black shadow 1.5 down and right at 0.55; the number centred in
 * room for as many widest digits as it has, bumped by up to 0.18 on a hit. Under it, 3.5 below, a
 * bar 2 high and at least 22 wide, radius 1: black at 0.35, filled for the window left. Centred 34
 * under the crosshair, or above the hotbar.
 */
final class Style6HitCounterRenderer implements HudRenderer<HitCounterView> {

    private static final float TEXT = 13;
    private static final float SIGN_GAP = 1.5f;
    private static final float BAR_GAP = 3.5f;
    private static final float BAR = 2;
    private static final float MIN_WIDTH = 22;
    private static final float SHADOW = 1.5f;
    private static final String SIGN = "×";
    private static final String[] NUMBERS = new String[100];

    private final ClientTheme theme;
    private final Style6Unit unit;
    private float left;
    private float top;
    private float width;

    Style6HitCounterRenderer(ClientTheme theme, Style6Unit unit) {
        this.theme = theme;
        this.unit = unit;
    }

    private FontFamily font() {
        return SurfaceLook.resolve(theme.hudDesign(), SurfaceLook.STYLE6).font(FontFamily.INTER_MEDIUM);
    }

    /** The number as text; the common ones made once. */
    static String number(int count) {
        if (count < 0 || count >= NUMBERS.length) {
            return Integer.toString(count);
        }
        String text = NUMBERS[count];
        if (text == null) {
            text = Integer.toString(count);
            NUMBERS[count] = text;
        }
        return text;
    }

    private static float digit(FontFamily font) {
        float widest = 0;
        for (char c = '0'; c <= '9'; c++) {
            widest = Math.max(widest, Fonts.width(font, TEXT, DIGITS[c - '0']));
        }
        return widest;
    }

    private static final String[] DIGITS = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9"};

    private float content(FontFamily font, String count) {
        return Fonts.width(font, TEXT, SIGN) + SIGN_GAP + digit(font) * count.length();
    }

    @Override
    public void measure(HitCounterView view, HudBox box) {
        FontFamily font = font();
        String count = number(view.count());
        float text = Fonts.lineHeight(font, TEXT);
        width = Math.max(content(font, count), MIN_WIDTH);
        float height = text + BAR_GAP + BAR;
        left = (unit.screenWidth() - width) / 2;
        top = WarningPlaces.hitCounterTop(view, unit.screenHeight(), height, unit.factor());
        box.size(width, height);
        box.pin(left, top);
    }

    @Override
    public void draw(GuiGraphics graphics, HitCounterView view, HudBox box) {
        view.frame(System.currentTimeMillis());
        float alpha = (box.editing() ? 1 : view.appear()) * box.opacity();
        if (alpha < 0.01f || view.count() < 2 && !box.editing()) {
            return;
        }
        FontFamily font = font();
        String count = number(box.editing() && view.count() < 2 ? 2 : view.count());
        int color = view.broken() ? HitCounterView.BROKEN : view.color();
        float content = content(font, count);
        float signWidth = Fonts.width(font, TEXT, SIGN);
        float countWidth = Fonts.width(font, TEXT, count);
        float x = left + (width - content) / 2;
        shadowed(graphics, font, SIGN, x, top, HitCounterView.SIGN, alpha);
        float countX = x + signWidth + SIGN_GAP + (digit(font) * count.length() - countWidth) / 2;
        float text = Fonts.lineHeight(font, TEXT);
        float scale = 1 + 0.18f * view.pop();
        float centreX = countX + countWidth / 2;
        float centreY = top + text / 2;
        graphics.pose().pushMatrix();
        graphics.pose().translate(centreX, centreY);
        graphics.pose().scale(scale, scale);
        graphics.pose().translate(-centreX, -centreY);
        shadowed(graphics, font, count, countX, top, color, alpha);
        graphics.pose().popMatrix();
        float barY = top + text + BAR_GAP;
        Draw.roundRect(graphics, left, barY, width, BAR, 1, Argb.fade(0xFF000000, alpha * 0.35f));
        float filled = width * view.window();
        if (filled > BAR) {
            Draw.roundRect(graphics, left, barY, filled, BAR, 1, Argb.fade(color | 0xFF000000, alpha));
        }
    }

    private static void shadowed(GuiGraphics graphics, FontFamily font, String text, float x, float y, int color,
                                 float alpha) {
        Draw.text(graphics, font, TEXT, text, x + SHADOW, y + SHADOW, Argb.fade(0xFF000000, alpha * 0.55f));
        Draw.text(graphics, font, TEXT, text, x, y, Argb.fade(color | 0xFF000000, alpha));
    }
}
