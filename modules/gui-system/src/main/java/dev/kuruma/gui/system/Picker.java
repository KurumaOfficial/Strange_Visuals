package dev.kuruma.gui.system;

import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

/**
 * The colour picker that takes a card's place, as the reference's: the colour's name on top, a
 * saturation and brightness square, then bars of hue and of opacity, each with a round knob 11
 * units wide. The hue is kept while the colour is grey, so it does not jump back to red.
 */
final class Picker {

    private static final float SQUARE_X = 10;
    private static final float SQUARE_Y = 48;
    private static final float SQUARE_WIDTH = 266;
    private static final float SQUARE_HEIGHT = 112;
    private static final float BAR_HEIGHT = 8;
    private static final float HUE_Y = 168;
    private static final float ALPHA_Y = 184;
    private static final float KNOB = 11;

    private final String name;
    private final IntSupplier get;
    private final IntConsumer set;
    private float hue;
    private float saturation;
    private float brightness;
    private float alpha;
    private int dragging = -1;
    private int lastSeen;

    Picker(String name, IntSupplier get, IntConsumer set) {
        this.name = name;
        this.get = get;
        this.set = set;
        read(get.getAsInt());
    }

    private void read(int argb) {
        float[] hsb = java.awt.Color.RGBtoHSB(argb >> 16 & 0xFF, argb >> 8 & 0xFF, argb & 0xFF, null);
        if (hsb[1] > 0 && hsb[2] > 0) {
            hue = hsb[0];
        }
        saturation = hsb[1];
        brightness = hsb[2];
        alpha = (argb >>> 24) / 255f;
        lastSeen = argb;
    }

    private void write() {
        int rgb = java.awt.Color.HSBtoRGB(hue, saturation, brightness) & 0xFFFFFF;
        int argb = Math.round(alpha * 255) << 24 | rgb;
        lastSeen = argb;
        set.accept(argb);
    }

    void draw(Ui ui, Card card, float mouseX, float mouseY, float seconds, float cardAlpha, float alphaAll) {
        int now = get.getAsInt();
        if (now != lastSeen && dragging < 0) {
            read(now);
        }
        card.drawPickerFrame(ui, name, mouseX, mouseY, seconds, cardAlpha, alphaAll);
        float x = card.x;
        float y = card.y;
        int pure = java.awt.Color.HSBtoRGB(hue, 1, 1) | 0xFF000000;
        // Saturation across, from white to the pure hue; brightness down, black laid over.
        float sx = x + SQUARE_X;
        float sy = y + SQUARE_Y;
        Draw.gradientRect(ui.graphics, sx, sy, SQUARE_WIDTH, SQUARE_HEIGHT, 6,
            Argb.fade(0xFFFFFFFF, cardAlpha), Argb.fade(pure, cardAlpha), Argb.fade(pure, cardAlpha), Argb.fade(0xFFFFFFFF, cardAlpha));
        Draw.gradientRect(ui.graphics, sx, sy, SQUARE_WIDTH, SQUARE_HEIGHT, 6,
            0, 0, Argb.fade(0xFF000000, cardAlpha), Argb.fade(0xFF000000, cardAlpha));
        knob(ui, sx + saturation * SQUARE_WIDTH, sy + (1 - brightness) * SQUARE_HEIGHT, cardAlpha);
        // The hue bar: six stretches round the colour circle.
        float hx = x + SQUARE_X;
        float hy = y + HUE_Y;
        float part = SQUARE_WIDTH / 6;
        for (int i = 0; i < 6; i++) {
            int from = java.awt.Color.HSBtoRGB(i / 6f, 1, 1) | 0xFF000000;
            int to = java.awt.Color.HSBtoRGB((i + 1) / 6f, 1, 1) | 0xFF000000;
            float left = i == 0 ? 4 : 0;
            float right = i == 5 ? 4 : 0;
            // Each stretch reaches a unit into the next, so no seam shows between their smoothed edges.
            float reach = i < 5 ? 1 : 0;
            Draw.shape(ui.graphics, hx + i * part, hy, part + reach, BAR_HEIGHT, left, right, right, left, 0, 0,
                Argb.fade(from, cardAlpha), Argb.fade(i < 5 ? mixed(from, to, reach / part) : to, cardAlpha),
                Argb.fade(i < 5 ? mixed(from, to, reach / part) : to, cardAlpha), Argb.fade(from, cardAlpha));
        }
        knob(ui, hx + hue * SQUARE_WIDTH, hy + BAR_HEIGHT / 2, cardAlpha);
        // Opacity: the colour fading in over a dark panel.
        float ay = y + ALPHA_Y;
        int rgb = java.awt.Color.HSBtoRGB(hue, saturation, brightness) & 0xFFFFFF;
        ui.panel(hx, ay, SQUARE_WIDTH, BAR_HEIGHT, 4, cardAlpha);
        Draw.gradientRect(ui.graphics, hx, ay, SQUARE_WIDTH, BAR_HEIGHT, 4,
            Argb.fade(rgb, 0), Argb.fade(0xFF000000 | rgb, cardAlpha), Argb.fade(0xFF000000 | rgb, cardAlpha), Argb.fade(rgb, 0));
        knob(ui, hx + alpha * SQUARE_WIDTH, ay + BAR_HEIGHT / 2, cardAlpha);
    }

    /** The colour {@code t} beyond {@code to} along the line from {@code from}: where a stretch ends when made longer. */
    private static int mixed(int from, int to, float t) {
        int out = 0xFF000000;
        for (int shift = 0; shift <= 16; shift += 8) {
            float a = from >> shift & 0xFF;
            float b = to >> shift & 0xFF;
            int value = Math.round(Math.max(0, Math.min(255, b + (b - a) * t)));
            out |= value << shift;
        }
        return out;
    }

    /** The reference's knob: a dark ring 11 wide around a lighter middle 9 wide. */
    private static void knob(Ui ui, float centerX, float centerY, float alpha) {
        ui.panel(centerX - KNOB / 2, centerY - KNOB / 2, KNOB, KNOB, KNOB / 2, alpha);
        ui.control(centerX - KNOB / 2 + 1, centerY - KNOB / 2 + 1, KNOB - 2, KNOB - 2, (KNOB - 2) / 2, alpha);
    }

    boolean press(Card card, float mouseX, float mouseY, int button) {
        if (button != 0) {
            return true;
        }
        float x = card.x + SQUARE_X;
        if (Card.inside(mouseX, mouseY, x, card.y + SQUARE_Y, SQUARE_WIDTH, SQUARE_HEIGHT)) {
            dragging = 0;
        } else if (Card.inside(mouseX, mouseY, x - 4, card.y + HUE_Y - 4, SQUARE_WIDTH + 8, BAR_HEIGHT + 8)) {
            dragging = 1;
        } else if (Card.inside(mouseX, mouseY, x - 4, card.y + ALPHA_Y - 4, SQUARE_WIDTH + 8, BAR_HEIGHT + 8)) {
            dragging = 2;
        } else {
            return true;
        }
        drag(card, mouseX, mouseY);
        return true;
    }

    void drag(Card card, float mouseX, float mouseY) {
        float across = Math.max(0, Math.min(1, (mouseX - card.x - SQUARE_X) / SQUARE_WIDTH));
        switch (dragging) {
            case 0 -> {
                saturation = across;
                brightness = 1 - Math.max(0, Math.min(1, (mouseY - card.y - SQUARE_Y) / SQUARE_HEIGHT));
            }
            case 1 -> hue = Math.min(across, 0.9999f);
            case 2 -> alpha = across;
            default -> {
                return;
            }
        }
        write();
    }

    void release() {
        dragging = -1;
    }
}
