package dev.kuruma.gui.style9;

import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.render.menu.MenuWidgetHost;
import java.awt.Color;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;
import org.lwjgl.glfw.GLFW;

/**
 * A colour: its name and a swatch; pressed, it unfolds a picker under the line - a field of
 * saturation and brightness for the hue, a hue strip and an alpha strip beside it.
 */
final class Style9ColorRow extends Style9Item {

    private static final float PICKER = 44;
    private static final float STRIP = 6;
    private static final int[] HUES = {0xFFFF0000, 0xFFFFFF00, 0xFF00FF00, 0xFF00FFFF, 0xFF0000FF, 0xFFFF00FF,
        0xFFFF0000};

    private final IntSupplier value;
    private final IntConsumer set;
    private final String slot;
    private boolean unfolded;
    private Part sliding = Part.NONE;
    private final float[] hsv = new float[3];
    private int lastArgb;

    private enum Part { NONE, FIELD, HUE, ALPHA }

    Style9ColorRow(Setting<?> setting, IntSupplier value, IntConsumer set, String slot, MenuWidgetHost host) {
        super(setting, host);
        this.value = value;
        this.set = set;
        this.slot = slot;
    }

    @Override
    String name() {
        return slot == null ? super.name() : super.name() + " " + slot;
    }

    @Override
    float height() {
        return unfolded ? ROW + PICKER + 3 : ROW;
    }

    @Override
    void draw(Style9Paint paint, float x, float y, float width, double mouseX, double mouseY) {
        hover(inside(mouseX, mouseY, x, y, width, ROW));
        int argb = value.getAsInt();
        sync(argb);
        paint.line(name(), textX(x), textY(y), paint.text());
        float swatch = x + width - 13;
        paint.rect(swatch - 0.5f, y + 2.5f, 9, 8, 0, 0xFF000000);
        paint.rect(swatch, y + 3, 8, 7, 0, argb);
        if (!unfolded) {
            return;
        }
        float left = x + 2 + depth * INDENT;
        float top = y + ROW + 1;
        float field = fieldWidth(x, width);
        int pure = hueColor(hsv[0]);
        paint.horizontal(left, top, field, PICKER, 0xFFFFFFFF, pure);
        paint.gradient(left, top, field, PICKER, 0, 0x00000000, 0xFF000000);
        float markX = left + hsv[1] * field;
        float markY = top + (1 - hsv[2]) * PICKER;
        paint.border(markX - 1.5f, markY - 1.5f, 3, 3, 0, 0.5f, 0xFFFFFFFF);
        float hueX = left + field + 2;
        for (int i = 0; i < HUES.length - 1; i++) {
            float segment = PICKER / (HUES.length - 1);
            paint.gradient(hueX, top + i * segment, STRIP, segment, 0, HUES[i], HUES[i + 1]);
        }
        paint.rect(hueX - 0.5f, top + hsv[0] * PICKER - 0.5f, STRIP + 1, 1, 0, 0xFFFFFFFF);
        float alphaX = hueX + STRIP + 2;
        paint.gradient(alphaX, top, STRIP, PICKER, 0, argb | 0xFF000000, argb & 0xFFFFFF);
        paint.rect(alphaX - 0.5f, top + (1 - (argb >>> 24) / 255f) * PICKER - 0.5f, STRIP + 1, 1, 0, 0xFFFFFFFF);
    }

    private static float fieldWidth(float x, float width) {
        return width - 7 - 2 * (STRIP + 2);
    }

    @Override
    boolean press(double mouseX, double mouseY, float x, float y, float width, int button) {
        if (mouseY < y + ROW) {
            if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT && button != GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
                return false;
            }
            unfolded = !unfolded;
            host.interfaceSound(InterfaceEvent.GROUP_OPEN);
            return true;
        }
        if (!unfolded || button != GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            return false;
        }
        float left = x + 2 + depth * INDENT;
        float field = fieldWidth(x, width);
        float hueX = left + field + 2;
        if (mouseX < hueX) {
            sliding = Part.FIELD;
        } else if (mouseX < hueX + STRIP + 1) {
            sliding = Part.HUE;
        } else {
            sliding = Part.ALPHA;
        }
        drag(mouseX, mouseY, x, y, width);
        return true;
    }

    @Override
    void drag(double mouseX, double mouseY, float x, float y, float width) {
        if (sliding == Part.NONE) {
            return;
        }
        float left = x + 2 + depth * INDENT;
        float top = y + ROW + 1;
        float field = fieldWidth(x, width);
        float down = (float) Math.clamp((mouseY - top) / PICKER, 0, 1);
        int argb = value.getAsInt();
        int alpha = argb >>> 24;
        switch (sliding) {
            case FIELD -> {
                hsv[1] = (float) Math.clamp((mouseX - left) / field, 0, 1);
                hsv[2] = 1 - down;
            }
            case HUE -> hsv[0] = Math.min(down, 0.9999f);
            case ALPHA -> alpha = Math.round((1 - down) * 255);
            case NONE -> {
                return;
            }
        }
        int next = alpha << 24 | hsvToRgb(hsv[0], hsv[1], hsv[2]);
        lastArgb = next;
        set.accept(next);
    }

    @Override
    void release() {
        sliding = Part.NONE;
    }

    /** Takes hue, saturation and brightness from {@code argb} unless the picker set it. */
    private void sync(int argb) {
        if (argb == lastArgb) {
            return;
        }
        lastArgb = argb;
        rgbToHsv(argb, hsv);
    }

    static int hueColor(float hue) {
        return 0xFF000000 | hsvToRgb(hue, 1, 1);
    }

    /** The RGB of a hue, saturation and brightness, each 0 to 1. */
    static int hsvToRgb(float hue, float saturation, float value) {
        return Color.HSBtoRGB(hue, saturation, value) & 0xFFFFFF;
    }

    /** Hue, saturation and brightness of {@code argb}, each 0 to 1, into {@code out}. */
    static void rgbToHsv(int argb, float[] out) {
        Color.RGBtoHSB(argb >> 16 & 0xFF, argb >> 8 & 0xFF, argb & 0xFF, out);
    }
}
