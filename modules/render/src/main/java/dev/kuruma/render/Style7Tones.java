package dev.kuruma.render;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.gui.GuiGraphics;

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

    private static final Transition SHARED_TRANSITION = new Transition();

    private int display = 0xFFFFFFFF;
    private boolean direct;
    private final Style7Anim glow = new Style7Anim();
    private int lastGlowLevel = 1;
    /** Style 7's palette: accent, panel, header (surface), title, value, icon, shadow. */
    public int accentBase;
    public int panel;
    public int header;
    public int title;
    public int value;
    public int icon;
    public int shadow;

    /** Uses the shared transition when the chosen design is style 7. */
    public void update(SurfaceLook look, ClientTheme theme) {
        if (look != SurfaceLook.STYLE7) {
            update(look.accent(theme));
            return;
        }
        Frame frame = frame(theme);
        direct = false;
        display = frame.color;
        accentBase = frame.accent;
        panel = frame.panel;
        header = frame.header;
        title = frame.title;
        value = frame.value;
        icon = frame.icon;
        shadow = frame.shadow;
    }

    /** Derives the tones of an opaque theme colour. */
    public void update(int designAccent) {
        int theme = designAccent | 0xFF000000;
        if (direct && theme == display) {
            return;
        }
        direct = true;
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

    /** Widgets, menu surfaces and the HUD share a monotonic clock and one sample per millisecond. */
    static Frame frame(ClientTheme theme) {
        return SHARED_TRANSITION.sample(theme.style7Color(), TimeUnit.NANOSECONDS.toMillis(System.nanoTime()));
    }

    /** One outer shadow for a panel. Small inset surfaces use the regular drawing primitives. */
    public void panelGlow(GuiGraphics graphics, float x, float y, float width, float height,
                          float radius, float unit, float alpha, int level) {
        if (level <= 0 && glow.current() <= 0.001f) {
            glow.snap(0);
            return;
        }
        float visible = glow.animate(level > 0 ? 1 : 0, 180, Style7Anim.STANDARD);
        if (level > 0) {
            lastGlowLevel = Math.min(level, 3);
        }
        if (visible <= 0.001f || alpha <= 0) {
            return;
        }
        float spread = (4f + 0.5f * (lastGlowLevel - 1)) * unit;
        int color = withAlpha(shadow, (0.4f + 0.05f * (lastGlowLevel - 1)) * alpha * visible);
        Draw.glow(graphics, x - spread, y - spread, width + 2 * spread, height + 2 * spread, radius + spread,
            14f * unit, color, color, color, color);
    }

    record Frame(int color, int accent, int panel, int header, int title, int value, int icon, int shadow,
                 Palette palette) {
        static Frame of(int color) {
            var tones = new Style7Tones();
            tones.update(color);
            Palette palette = color == 0xFFFFFFFF ? CLASSIC
                : new Palette(tones.panel, overPanel(tones, 0.19f), overPanel(tones, 0.22f),
                    withAlpha(tones.panel, 240 / 255f), withAlpha(tones.shadow, 245 / 255f), tones.title, tones.value,
                    withAlpha(tones.title, 0.055f), CLASSIC.friend(), true);
            return new Frame(color, tones.accentBase, tones.panel, tones.header, tones.title, tones.value,
                tones.icon, tones.shadow, palette);
        }

        Frame toward(Frame target, float weight) {
            Palette a = palette;
            Palette b = target.palette;
            int bg = lerp(panel, target.panel, weight);
            int text = lerp(title, target.title, weight);
            int description = lerp(value, target.value, weight);
            Palette blended = new Palette(bg, lerp(a.guiRect(), b.guiRect(), weight),
                lerp(a.guiRect2(), b.guiRect2(), weight), lerp(a.rect(), b.rect(), weight),
                lerp(a.rectDarker(), b.rectDarker(), weight), text, description,
                lerp(a.outline(), b.outline(), weight), a.friend(), true);
            return new Frame(lerp(color, target.color, weight), lerp(accent, target.accent, weight),
                bg, lerp(header, target.header, weight), text, description, lerp(icon, target.icon, weight),
                lerp(shadow, target.shadow, weight), blended);
        }
    }

    static final class Transition {
        private static final long DURATION_MS = 480;

        private Frame source;
        private Frame target;
        private Frame current;
        private long started;
        private long lastSample;

        Frame sample(int color, long now) {
            int opaque = color | 0xFF000000;
            if (target == null) {
                target = Frame.of(opaque);
                source = current = target;
                lastSample = now;
            } else if (opaque != target.color) {
                source = sampleCurrent(now);
                target = Frame.of(opaque);
                started = now;
            }
            return sampleCurrent(now);
        }

        private Frame sampleCurrent(long now) {
            if (now != lastSample) {
                lastSample = now;
                if (source != target) {
                    long elapsed = now - started;
                    if (elapsed >= DURATION_MS) {
                        source = current = target;
                    } else if (elapsed > 0) {
                        current = source.toward(target, Style7Anim.STANDARD.apply((float) elapsed / DURATION_MS));
                    }
                }
            }
            return current;
        }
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
