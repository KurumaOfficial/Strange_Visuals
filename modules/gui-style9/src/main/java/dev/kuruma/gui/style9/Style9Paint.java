package dev.kuruma.gui.style9;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.api.client.Style9Colors;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.menu.MenuPaint;

/**
 * Style 9's surfaces: square boxes, the lavender of its UI colours at their alphas, light grey text
 * with a soft shadow in Liberation Sans (the metric twin of its Arial), and the widget glyphs drawn
 * from lines. In another design the colours, the face and the boxes are that design's.
 *
 * <p>The reference's UI colours, all lavender (199, 148, 244) at their own alpha: the panel header
 * ("Color") 130, the panel body ("BgColor") 30, a feature's gradient ("BgButton") 115, a feature
 * that is on ("BgEnabled") 90, the bottom of the screen gradient ("GradientColor") 15; the screen
 * tint ("Tint") is (32, 13, 48) at 100; text (225, 225, 225), text of a feature that is on white.
 */
final class Style9Paint extends MenuPaint {

    /** The reference's lavender, its theme colour. */
    static final int LAVENDER = 0xC794F4;
    static final int HEADER_ALPHA = 130;
    static final int BODY_ALPHA = 30;
    static final int BUTTON_ALPHA = 115;
    static final int ENABLED_ALPHA = 90;
    static final int GRADIENT_ALPHA = 15;
    static final int TINT = 0x64200D30;
    static final int CARD = 0xFF2A1F38;
    static final int TEXT = 0xFFE1E1E1;
    static final int ENABLED_TEXT = 0xFFFFFFFF;
    /** The text size: the reference's 16-point Arial drawn at half size, a line of 9 units. */
    static final float SIZE = 8;
    /** The reference's text shadow: 0.7 of black, half a unit down and right. */
    private static final float SHADOW = 0.7f;

    private SurfaceLook look = SurfaceLook.STYLE9;
    private Palette colors = look.palette(null);
    private int accent = 0xFF000000 | LAVENDER;
    /** The colours the player set (ADR-0395); the reference's until they change them. */
    private Style9Colors tones = Style9Colors.DEFAULT;

    @Override
    public void update(ClientTheme theme, long now) {
        look = SurfaceLook.resolve(theme.guiDesign(), SurfaceLook.STYLE9);
        accent = look.accent(theme);
        colors = look.paletteFor(theme);
        tones = theme.style9Colors();
    }

    @Override
    public void update(Palette palette, long now) {
        colors = look.palette(palette);
    }

    @Override
    public SurfaceLook look() {
        return look;
    }

    /** Whether the menu draws in its own design. */
    boolean native9() {
        return look == SurfaceLook.STYLE9;
    }

    /** The design's accent at {@code alpha} of 255: style 9's lavender in its own design. */
    int accent(int alpha) {
        return alpha(accent, alpha);
    }

    /** The panel header. */
    int header() {
        return native9() ? tones.header() : colors.guiRect2();
    }

    /** The panel body. */
    int body() {
        return native9() ? tones.body() : colors.rect();
    }

    /** The left end of a feature's gradient. */
    int button() {
        return native9() ? tones.button() : alpha(colors.guiRect(), 160);
    }

    /** The fill of a feature that is on, or of a switch that is on. */
    int enabled() {
        return native9() ? tones.enabled() : alpha(accent, 120);
    }

    /** Text of a feature that is on. */
    int enabledText() {
        return native9() ? ENABLED_TEXT : colors.text();
    }

    /** The tint over the game behind the menu. */
    int tint() {
        return native9() ? TINT : alpha(colors.mainGui(), 100);
    }

    /** The bottom of the gradient over the tint. */
    int gradientBottom() {
        return native9() ? tones.gradient() : alpha(accent, GRADIENT_ALPHA);
    }

    @Override
    public int bg() {
        return colors.mainGui();
    }

    /** A card of a shared page: deep violet, so the lavender accent reads on it. */
    @Override
    public int main() {
        return native9() ? CARD : colors.guiRect();
    }

    @Override
    public int text() {
        return native9() ? TEXT : colors.text();
    }

    /** Secondary text: values and hints. */
    int dim() {
        return colors.description();
    }

    @Override
    public int accent() {
        return accent;
    }

    @Override
    public boolean seeThrough() {
        return colors.mainGui() >>> 24 < 255;
    }

    @Override
    public int control() {
        return native9() ? alpha(accent, 60) : colors.guiRect2();
    }

    @Override
    public int cardBorder() {
        return colors.outline();
    }

    @Override
    public void rect(float x, float y, float width, float height, float radius, int color) {
        if (native9()) {
            Draw.rect(graphics, x, y, width, height, color);
        } else {
            Draw.roundRect(graphics, x, y, width, height, radius, color);
        }
    }

    @Override
    public void border(float x, float y, float width, float height, float radius, float thickness, int color) {
        Draw.outline(graphics, x, y, width, height, native9() ? 0 : radius, thickness, color);
    }

    @Override
    public void panel(float x, float y, float width, float height, float radius, int color) {
        look.panel(graphics, x, y, width, height, native9() ? 0 : radius, color, cardBorder());
    }

    /** A horizontal gradient from {@code left} to {@code right}. */
    void horizontal(float x, float y, float width, float height, int left, int right) {
        Draw.shape(graphics, x, y, width, height, 0, 0, 0, 0, 0, 0, left, right, right, left);
    }

    @Override
    public void icon(String id, float x, float y, float width, float height, int color) {
        float cx = x + width / 2;
        float cy = y + height / 2;
        float r = Math.min(width, height) / 2;
        switch (id) {
            case "plus" -> {
                line(cx - r, cy, cx + r, cy, 1, color);
                line(cx, cy - r, cx, cy + r, 1, color);
            }
            case "close" -> {
                line(cx - r * 0.8f, cy - r * 0.8f, cx + r * 0.8f, cy + r * 0.8f, 1, color);
                line(cx - r * 0.8f, cy + r * 0.8f, cx + r * 0.8f, cy - r * 0.8f, 1, color);
            }
            case "search" -> {
                Draw.outline(graphics, x + 1, y + 1, r * 1.3f, r * 1.3f, r * 0.65f, 1, color);
                line(x + 1 + r * 1.15f, y + 1 + r * 1.15f, x + width - 1, y + height - 1, 1, color);
            }
            case "person" -> {
                Draw.outline(graphics, cx - r * 0.4f, y + 1, r * 0.8f, r * 0.8f, r * 0.4f, 1, color);
                Draw.outline(graphics, cx - r * 0.8f, cy + r * 0.1f, r * 1.6f, r * 0.85f, r * 0.4f, 1, color);
            }
            case "menu" -> {
                for (int i = -1; i <= 1; i++) {
                    line(cx - r * 0.8f, cy + i * r * 0.6f, cx + r * 0.8f, cy + i * r * 0.6f, 1, color);
                }
            }
            default -> {
                // The shared pages ask only for the glyphs above.
            }
        }
    }

    @Override
    public void text(float size, String value, float x, float y, int color) {
        if (native9()) {
            shadowed(size, value, x, y - Fonts.ascent(FontFamily.STYLE9_SANS, size), color);
        } else {
            look.baselineText(graphics, FontFamily.INTER_MEDIUM, size, value, x, y, color);
        }
    }

    /** Text with the top of its line at {@code y}, in the menu's size. */
    void line(String value, float x, float y, int color) {
        line(SIZE, value, x, y, color);
    }

    /** Text of {@code size} with the top of its line at {@code y}. */
    void line(float size, String value, float x, float y, int color) {
        if (native9()) {
            shadowed(size, value, x, y, color);
        } else {
            look.text(graphics, FontFamily.INTER_MEDIUM, size, value, x, y, color);
        }
    }

    private void shadowed(float size, String value, float x, float y, int color) {
        int shadow = Math.round((color >>> 24) * SHADOW) << 24;
        Draw.text(graphics, FontFamily.STYLE9_SANS, size, value, x + 0.5f, y + 0.5f, shadow);
        Draw.text(graphics, FontFamily.STYLE9_SANS, size, value, x, y, color);
    }

    @Override
    public float measure(float size, String value) {
        return native9() ? Fonts.width(FontFamily.STYLE9_SANS, size, value)
            : look.width(FontFamily.INTER_MEDIUM, size, value);
    }

    /** Width of {@code value} in the menu's size. */
    float width(String value) {
        return measure(SIZE, value);
    }

    @Override
    public float ascent(float size) {
        return Fonts.ascent(native9() ? FontFamily.STYLE9_SANS : look.font(FontFamily.INTER_MEDIUM), size);
    }

    @Override
    public float lineHeight(float size) {
        return Fonts.lineHeight(native9() ? FontFamily.STYLE9_SANS : look.font(FontFamily.INTER_MEDIUM), size);
    }

    @Override
    public boolean covers(String value) {
        return Fonts.covers(native9() ? FontFamily.STYLE9_SANS : look.font(FontFamily.INTER_MEDIUM), value)
            || look.usesStyle4Font(value);
    }
}
