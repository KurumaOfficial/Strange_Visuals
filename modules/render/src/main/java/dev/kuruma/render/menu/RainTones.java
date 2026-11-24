package dev.kuruma.render.menu;

import dev.kuruma.render.SurfaceLook;

/**
 * The colours of the Rain layout (Rain Visuals' {@code ClientTheme.paletteFor} and
 * {@code ThemeColors}): seven colours drawn from one theme colour. In the Rain design the theme
 * colour is Rain's default, white ("Классика"); in any other design it is that design's accent, so
 * the layout takes its tint. Alphas are set as Rain sets them - replaced, not multiplied, the
 * fraction times 255 truncated - and colours mixed as Rain mixes them, each channel truncated.
 */
final class RainTones {

    private int display = 0xFFFFFFFF;
    /** Rain's palette: accent, panel, header (surface), title, value, icon, shadow. */
    int accentBase;
    int panel;
    int header;
    int title;
    int value;
    int icon;
    int shadow;

    void update(MenuPaint paint) {
        int theme = paint.look() == SurfaceLook.RAIN ? 0xFFFFFFFF : paint.accent() | 0xFF000000;
        if (theme == display && accentBase != 0) {
            return;
        }
        display = theme;
        boolean white = (theme & 0xFFFFFF) == 0xFFFFFF;
        int accent = white ? 0xFFFFFFFF : lerp(theme, 0xFF505050, 0.14f);
        int lifted = lerp(accent, 0xFFFFFFFF, 0.18f);
        accentBase = accent;
        panel = white ? 0xFF080808 : lerp(0xFF0C0C0E, accent, 0.18f);
        header = white ? 0x19FFFFFF : 0x30000000 | lifted & 0xFFFFFF;
        title = white ? 0xFFECECF0 : lerp(0xFFECECF0, accent, 0.18f);
        value = white ? 0xFF808080 : lerp(accent, 0xFFFFFFFF, 0.48f);
        icon = white ? 0xFF808080 : lifted;
        shadow = white ? 0xFF000000 : lerp(0xFF000000, accent, 0.12f);
    }

    /** {@code ThemeColors.accent}: the theme colour lifted 18 % towards white. */
    int accent(float alpha) {
        return withAlpha(lerp(display, 0xFFFFFFFF, 0.18f), alpha);
    }

    int panel(float alpha) {
        return withAlpha(panel, alpha);
    }

    int surface(float alpha) {
        return withAlpha(header, alpha);
    }

    int title(float alpha) {
        return withAlpha(title, alpha);
    }

    int value(float alpha) {
        return withAlpha(value, alpha);
    }

    int icon(float alpha) {
        return withAlpha(icon, alpha);
    }

    /** {@code ThemeColors.surface()} with its default: the header's own alpha plus 5, over 255. */
    float surfaceDefault() {
        return ((header >>> 24) + 5.0f) / 255.0f;
    }

    /** Rain's {@code setAlpha}: the colour with its alpha replaced by {@code alpha * 255}, truncated. */
    static int withAlpha(int color, float alpha) {
        int a = Math.clamp((int) (Math.clamp(alpha, 0.0f, 1.0f) * 255.0f), 0, 255);
        return a << 24 | color & 0xFFFFFF;
    }

    /** Rain's {@code interpolateColor}: every channel, alpha too, truncated. */
    static int lerp(int from, int to, float t) {
        float f = Math.clamp(t, 0.0f, 1.0f);
        int a = channel(from >>> 24, to >>> 24, f);
        int r = channel(from >> 16 & 0xFF, to >> 16 & 0xFF, f);
        int g = channel(from >> 8 & 0xFF, to >> 8 & 0xFF, f);
        int b = channel(from & 0xFF, to & 0xFF, f);
        return a << 24 | r << 16 | g << 8 | b;
    }

    private static int channel(int from, int to, float t) {
        return Math.clamp((int) (from + (to - from) * t), 0, 255);
    }
}
