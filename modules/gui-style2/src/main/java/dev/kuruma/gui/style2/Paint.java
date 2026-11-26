package dev.kuruma.gui.style2;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.client.Palette;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.menu.MenuPaint;
import java.util.HashMap;
import java.util.Map;

/**
 * The colours and drawing calls of the style, as the reference: three theme colours (the window
 * and card colour, the bar and control colour, the text colour) that ease over about a fifth of
 * a second when the palette changes, and shapes measured from the box shrunk by one unit.
 */
final class Paint extends MenuPaint {

    /** The reference eases a theme change by 0.08 a frame at 60 frames a second. */
    private static final float CHANGE_MILLIS = 1000f / 60f / 0.08f;

    private final Map<String, GuiTexture> icons = new HashMap<>();
    private Palette current;
    private Palette previous;
    private DesignPreset design = DesignPreset.NATIVE;
    private SurfaceLook look = SurfaceLook.STYLE1;
    private long changedAt;
    private int bg;
    private int main;
    private int text;

    @Override
    public void update(ClientTheme theme, long now) {
        design = theme.guiDesign();
        look = SurfaceLook.resolve(design, SurfaceLook.STYLE1);
        Palette palette = look.paletteFor(theme);
        if (look == SurfaceLook.STYLE7) {
            current = previous = palette;
            bg = palette.mainGui();
            main = palette.guiRect();
            text = palette.text();
        } else {
            update(palette, now);
        }
    }

    /** Takes this frame's palette; a new one starts the ease from the colours shown before. */
    @Override
    public void update(Palette palette, long now) {
        if (current == null) {
            current = palette;
            previous = palette;
            changedAt = now - (long) CHANGE_MILLIS;
        } else if (!palette.equals(current)) {
            previous = current;
            current = palette;
            changedAt = now;
        }
        float t = Math.min(1, (now - changedAt) / CHANGE_MILLIS);
        bg = mix(previous.mainGui(), current.mainGui(), t);
        main = mix(previous.guiRect(), current.guiRect(), t);
        text = mix(previous.text(), current.text(), t);
    }

    @Override
    public int bg() {
        return bg;
    }

    @Override
    public int main() {
        return main;
    }

    @Override
    public int text() {
        return text;
    }

    /** The reference's see-through themes: a translucent window or bar colour. */
    @Override
    public boolean seeThrough() {
        return current.mainGui() >>> 24 < 255 || current.guiRect() >>> 24 < 255;
    }

    /** The reference's "pink" and "purple": a translucent window colour. */
    boolean tinted() {
        return current.mainGui() >>> 24 < 255;
    }

    /** The reference's transparent white and black: an opaque window under a translucent bar. */
    boolean glass() {
        return seeThrough() && !tinted();
    }

    /** The reference's black theme: dark and opaque. */
    boolean black() {
        return current.dark() && !seeThrough();
    }

    /** The colour of controls inside cards: the bar colour, half see-through in see-through themes. */
    @Override
    public int control() {
        return seeThrough() ? alpha(main, 125) : main;
    }

    /** The outline of cards: faint white on black, faint black otherwise. */
    @Override
    public int cardBorder() {
        if (design != DesignPreset.NATIVE) {
            return current.outline();
        }
        return black() ? alpha(0xFFFFFF, 80) : alpha(0x000000, seeThrough() ? 40 : 80);
    }

    @Override
    public void text(float size, String value, float x, float y, int color) {
        if (design == DesignPreset.NATIVE) {
            super.text(size, value, x, y, color);
        } else {
            look.baselineText(graphics, designFont(), size, value, x, y, color);
        }
    }

    @Override
    public float measure(float size, String value) {
        return design == DesignPreset.NATIVE ? super.measure(size, value) : look.width(designFont(), size, value);
    }

    private FontFamily designFont() {
        return look == SurfaceLook.STYLE1 ? FontFamily.INTER_BOLD : FontFamily.INTER_MEDIUM;
    }

    static int mix(int from, int to, float t) {
        int a = channel(from >>> 24, to >>> 24, t);
        int r = channel(from >> 16 & 0xFF, to >> 16 & 0xFF, t);
        int g = channel(from >> 8 & 0xFF, to >> 8 & 0xFF, t);
        int b = channel(from & 0xFF, to & 0xFF, t);
        return a << 24 | r << 16 | g << 8 | b;
    }

    private static int channel(int from, int to, float t) {
        return Math.round(from + (to - from) * t);
    }

    // --- drawing ---------------------------------------------------------------------------------

    @Override
    public void rect(float x, float y, float width, float height, float radius, int color) {
        if (look == SurfaceLook.STYLE4 && width >= 20 && height >= 10) {
            look.surface(graphics, x, y, width, height, radius, radius, radius, radius, color);
            return;
        }
        Draw.insetRect(graphics, x, y, width, height, radius, 1, color);
    }

    @Override
    public void border(float x, float y, float width, float height, float radius, float thickness, int color) {
        Draw.insetBorder(graphics, x, y, width, height, radius, thickness, color);
    }

    void image(GuiTexture texture, float x, float y, float width, float height, int color) {
        Draw.sprite(graphics, texture, x, y, width, height, color);
    }

    @Override
    public void icon(String id, float x, float y, float width, float height, int color) {
        image(icons.computeIfAbsent(id, Paint::texture), x, y, width, height, color);
    }

    static GuiTexture texture(String name) {
        return GuiTexture.classpath("/assets/kuruma/textures/gui/style2/" + name + ".png");
    }
}
