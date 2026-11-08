package dev.kuruma.features.hud.watermark;

import dev.kuruma.render.text.KurumaFont;
import dev.kuruma.render.text.KurumaFontFamily;
import dev.kuruma.render.text.KurumaFonts;

/**
 * Soup-compatible component width measurement.
 *
 * <p>Widths follow the Soup component formulas exactly: an 8 px component icon plus a 2 px gap for
 * every component except {@code Icon} and {@code Client Name}; FPS subtracts one pixel because Soup
 * measures the widest glyph string and then removes the trailing advance. Digit widths are cached,
 * so the render path does not build {@code "888"} strings per frame.</p>
 */
final class WatermarkMetrics {
    static final int LINE_HEIGHT = 16;
    static final float ICON_OFFSET = 10.0f;
    private static final int FONT_SIZE = 15;
    private static final int MAX_DIGITS = 10;

    private final float[] digitWidths = new float[MAX_DIGITS + 1];
    private KurumaFont font;
    private float fpsSuffix;
    private float pingSuffix;
    private float percentSuffix;
    private float cpuSuffix;
    private float clientNameWidth;
    private float roleWidth;
    private boolean constantsReady;
    private String cachedUser = "";
    private float cachedUserWidth;
    private String cachedServer = "";
    private float cachedServerWidth;

    float width(WatermarkComponent component, WatermarkState state, boolean showIcons) {
        ensureConstants();
        float iconOffset = showIcons ? ICON_OFFSET : 0.0f;
        return switch (component) {
            case ICON -> LINE_HEIGHT;
            case CLIENT_NAME -> clientNameWidth;
            case ROLE -> iconOffset + roleWidth;
            case USER -> iconOffset + textWidth(state.userText(), true);
            case FPS -> iconOffset + digitWidth(digits(state.fpsCount())) + fpsSuffix - 1.0f;
            case SERVER_IP -> iconOffset + textWidth(state.serverText(), false);
            case PING -> iconOffset + digitWidth(digits(state.ping())) + pingSuffix;
            case MEMORY -> iconOffset + digitWidth(digits(state.memoryPercent())) + percentSuffix;
            case CPU -> iconOffset + digitWidth(digits((int) state.cpuPercent())) + cpuSuffix;
        };
    }

    private void ensureConstants() {
        if (constantsReady) {
            return;
        }
        KurumaFont atlas = font();
        fpsSuffix = atlas.width(" FPS");
        pingSuffix = atlas.width(" ms");
        percentSuffix = atlas.width("%");
        cpuSuffix = atlas.width(".8%");
        clientNameWidth = atlas.width("Kuruma");
        roleWidth = atlas.width("USER");
        constantsReady = true;
    }

    private KurumaFont font() {
        if (font == null) {
            font = KurumaFonts.get(FONT_SIZE, KurumaFontFamily.INTER);
        }
        return font;
    }

    private float digitWidth(int digits) {
        int clamped = Math.max(1, Math.min(MAX_DIGITS, digits));
        float width = digitWidths[clamped];
        if (width <= 0.0f) {
            width = font().width("8".repeat(clamped));
            digitWidths[clamped] = width;
        }
        return width;
    }

    private float textWidth(String text, boolean user) {
        if (user) {
            if (!text.equals(cachedUser)) {
                cachedUser = text;
                cachedUserWidth = font().width(text);
            }
            return cachedUserWidth;
        }
        if (!text.equals(cachedServer)) {
            cachedServer = text;
            cachedServerWidth = font().width(text);
        }
        return cachedServerWidth;
    }

    static int digits(int value) {
        int remaining = Math.abs(value);
        int count = 1;
        while (remaining >= 10) {
            remaining /= 10;
            count++;
        }
        return count;
    }
}
