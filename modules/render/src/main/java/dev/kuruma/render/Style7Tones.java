package dev.kuruma.render;

import dev.kuruma.api.client.Palette;

/**
 * The colours of the style 7 layout (style 7's {@code ClientTheme.paletteFor} and
 * {@code ThemeColors}): seven colours drawn from one theme colour. The active design supplies its
 * accent, including the selected theme colour for the style 7 design.
 * Alphas are set as style 7 sets them - replaced, not multiplied, the
 * fraction times 255 truncated - and colours mixed as style 7 mixes them, each channel truncated.
 */
public final class Style7Tones {

    static final Palette CLASSIC = new Palette(0xFF080808, 0xFF252525, 0xFF2B2B2B, 0xF0080808, 0xF5050505,
        0xFFECECF0, 0xFF808080, 0x0EECECF0, 0xFF87CAA0, true);

    private record CachedPalette(int color, Palette palette) {}

    private static volatile CachedPalette sharedPalette = new CachedPalette(0xFFFFFFFF, CLASSIC);

    private int display = 0xFFFFFFFF;
    /** Style 7's palette: accent, panel, header (surface), title, value, icon, shadow. */
    public int accentBase;
    public int panel;
    public int header;
    public int title;
    public int value;
    public int icon;
    public int shadow;

    /** Derives the tones of an opaque theme colour. */
    public void update(int designAccent) {
        int theme = designAccent | 0xFF000000;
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

    /** Adapts native tones to the shared palette used by other layouts and widgets. */
    static Palette surfacePalette(int color) {
        CachedPalette cached = sharedPalette;
        if (cached.color() == color) {
            return cached.palette();
        }
        if (color == 0xFFFFFFFF) {
            return CLASSIC;
        }
        Style7Tones tones = new Style7Tones();
        tones.update(color);
        Palette palette = new Palette(tones.panel, overPanel(tones, 0.19f), overPanel(tones, 0.22f),
            withAlpha(tones.panel, 240 / 255f), withAlpha(tones.shadow, 245 / 255f), tones.title, tones.value,
            withAlpha(tones.title, 0.055f), CLASSIC.friend(), true);
        sharedPalette = new CachedPalette(color, palette);
        return palette;
    }

    private static int overPanel(Style7Tones tones, float alpha) {
        return lerp(tones.panel, tones.header | 0xFF000000, alpha);
    }

    /** {@code ThemeColors.accent}: the theme colour lifted 18 % towards white. */
    public int accent(float alpha) {
        return withAlpha(lerp(display, 0xFFFFFFFF, 0.18f), alpha);
    }

    public int panel(float alpha) {
        return withAlpha(panel, alpha);
    }

    public int surface(float alpha) {
        return withAlpha(header, alpha);
    }

    public int title(float alpha) {
        return withAlpha(title, alpha);
    }

    public int value(float alpha) {
        return withAlpha(value, alpha);
    }

    public int icon(float alpha) {
        return withAlpha(icon, alpha);
    }

    /** {@code ThemeColors.surface()} with its default: the header's own alpha plus 5, over 255. */
    public float surfaceDefault() {
        return ((header >>> 24) + 5.0f) / 255.0f;
    }

    /** Style 7's {@code setAlpha}: the colour with its alpha replaced by {@code alpha * 255}, truncated. */
    public static int withAlpha(int color, float alpha) {
        int a = Math.clamp((int) (Math.clamp(alpha, 0.0f, 1.0f) * 255.0f), 0, 255);
        return a << 24 | color & 0xFFFFFF;
    }

    /** Style 7's {@code multiplyAlpha}: the colour with its own alpha times {@code factor}, truncated. */
    public static int multiplyAlpha(int color, float factor) {
        int a = Math.clamp((int) ((color >>> 24) * Math.clamp(factor, 0.0f, 1.0f)), 0, 255);
        return a << 24 | color & 0xFFFFFF;
    }

    /** Style 7's {@code interpolateColor}: every channel, alpha too, truncated. */
    public static int lerp(int from, int to, float t) {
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
