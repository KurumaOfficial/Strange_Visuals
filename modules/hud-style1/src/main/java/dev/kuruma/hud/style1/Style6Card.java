package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.HudBlur;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The list cards of style 6's HUD (HotKeys, Potions, Cooldowns): a panel radius 8 lightening
 * from (13, 13, 17) at the top to (17, 17, 23) at the bottom, a header 24 high with the card's icon
 * in the accent and its title, a line 1 high under it, then rows 12 high and 2 apart from 5 below
 * the line; a row's value sits in a badge 13 high at the right. In another design the card takes
 * that design's colours in the same roles.
 */
final class Style6Card {

    static final float HEADER = 24;
    static final float ROW = 12;
    static final float ROW_GAP = 2;
    static final float INSET = 8.5f;
    static final float TOP = HEADER + 1 + 5;
    static final float BOTTOM = 5;
    static final float TITLE = 8;
    static final float NAME = 7.5f;
    static final float VALUE = 7;

    private final ClientTheme theme;
    /** The faces of the design: SF Pro Display in style 6's, the design's own otherwise. */
    FontFamily regular = FontFamily.SF_PRO_REGULAR;
    FontFamily medium = FontFamily.SF_PRO_MEDIUM;
    int top;
    int bottom;
    int line;
    int text;
    int title;
    int badgeTop;
    int badgeBottom;
    int badgeInnerTop;
    int badgeInnerBottom;
    int accentTop;
    /** Whether this card blurs the frame under it (the view's setting, ADR-0382); set before {@link #frame}. */
    boolean blur;
    /** The opacity {@link #use} was given: the blur layer's. */
    private float shown = 1;
    /**
     * The header icon: the reference passes the accent's top and bottom, (115, 83, 255) and
     * (70, 46, 174), and its text drawer paints their channel average, (92, 64, 214).
     */
    int iconColor;

    Style6Card(ClientTheme theme) {
        this.theme = theme;
    }

    /** Reads the colours for this frame, faded by {@code opacity}. */
    void use(float opacity) {
        shown = opacity;
        SurfaceLook look = SurfaceLook.resolve(theme.hudDesign(), SurfaceLook.STYLE6);
        regular = look.font(FontFamily.INTER);
        medium = look.font(FontFamily.INTER_MEDIUM);
        if (look == SurfaceLook.STYLE6) {
            top = 0xFF0D0D11;
            bottom = 0xFF111117;
            line = 0xFF14141C;
            text = 0xFFDFDFF3;
            title = 0xFFFFFFFF;
            badgeTop = 0xFF17171E;
            badgeBottom = 0xFF121218;
            badgeInnerTop = 0xFF101015;
            badgeInnerBottom = 0xFF111117;
            accentTop = 0xFF7353FF;
            iconColor = 0xFF5C40D6;
        } else {
            var palette = look.paletteFor(theme);
            int bg = palette.mainGui() | 0xFF000000;
            top = Argb.mix(bg, 0xFF000000, 0.235f);
            bottom = bg;
            line = Argb.mix(palette.outline() | 0xFF000000, bg, 0.4f);
            text = palette.text();
            title = palette.text();
            badgeTop = Argb.mix(bg, 0xFFFFFFFF, 0.05f);
            badgeBottom = Argb.mix(bg, 0xFFFFFFFF, 0.01f);
            badgeInnerTop = Argb.mix(bg, 0xFF000000, 0.06f);
            badgeInnerBottom = bg;
            accentTop = look.accent(theme);
            iconColor = average(accentTop, Argb.mix(accentTop, 0xFF000000, 0.39f));
        }
        top = Argb.fade(top, opacity);
        bottom = Argb.fade(bottom, opacity);
        line = Argb.fade(line, opacity);
        text = Argb.fade(text, opacity);
        title = Argb.fade(title, opacity);
        badgeTop = Argb.fade(badgeTop, opacity);
        badgeBottom = Argb.fade(badgeBottom, opacity);
        badgeInnerTop = Argb.fade(badgeInnerTop, opacity);
        badgeInnerBottom = Argb.fade(badgeInnerBottom, opacity);
        accentTop = Argb.fade(accentTop, opacity);
        iconColor = Argb.fade(iconColor, opacity);
    }

    /**
     * The panel, and the header with {@code glyph} and {@code name} when {@code header}. The reference's
     * panel darkens towards its top, which sets the header apart; with {@code darken} off (the shared
     * "darken header" setting) the card is one flat body colour, the header no darker than the rows.
     */
    void frame(GuiGraphics graphics, float x, float y, float width, float height, boolean header, boolean darken,
               String glyph, String name, boolean icon) {
        int panelTop = header && !darken ? bottom : top;
        int fillTop = panelTop;
        int fillBottom = bottom;
        if (blur && HudBlur.panel(graphics, x, y, width, height, 8, shown)) {
            fillTop = Argb.fade(panelTop, HudBlur.FILL);
            fillBottom = Argb.fade(bottom, HudBlur.FILL);
        }
        Draw.gradientRect(graphics, x, y, width, height, 8, fillTop, fillTop, fillBottom, fillBottom);
        if (!header) {
            return;
        }
        float middle = y + HEADER / 2;
        float left = x + INSET;
        if (icon) {
            float size = 11;
            float glyphWidth = Fonts.width(FontFamily.STYLE6_ICONS, size, glyph);
            Draw.text(graphics, FontFamily.STYLE6_ICONS, size, glyph, left + (16 - glyphWidth) / 2 - 4,
                middle - Fonts.lineHeight(FontFamily.STYLE6_ICONS, size) / 2 + 0.5f, iconColor);
        }
        Draw.text(graphics, medium, TITLE, name, left + 16 - 2,
            middle - Fonts.lineHeight(medium, TITLE) / 2 + 1, title);
        Draw.rect(graphics, x, y + HEADER, width, 1, line);
    }

    /** Where the rows start below the top of a card. */
    static float rowsTop(boolean header) {
        return header ? TOP : 5;
    }

    /** A card {@code rows} rows high. */
    static float height(boolean header, float rows) {
        return rowsTop(header) + Math.max(0, rows * (ROW + ROW_GAP) - ROW_GAP) + BOTTOM;
    }

    /** The row's name, vertically centred on the row, from {@code x}. */
    void name(GuiGraphics graphics, String value, float x, float rowY, int color) {
        Draw.text(graphics, regular, NAME, value, x, rowY + ROW / 2 - Fonts.lineHeight(regular, NAME) / 2, color);
    }

    /** The width the badge of {@code value} takes. */
    float badgeWidth(String value) {
        return Fonts.width(regular, VALUE, value) + 6.5f * 2 + 0.5f * 2 - 2;
    }

    /** A value badge ending at {@code right}: an outer box and an inner one half a unit in. */
    void badge(GuiGraphics graphics, String value, float right, float rowY, int color) {
        float width = badgeWidth(value);
        float x = right - width;
        float y = rowY + ROW / 2 - 6 - 0.5f;
        Draw.gradientRect(graphics, x, y, width, 13, 6, badgeTop, badgeTop, badgeBottom, badgeBottom);
        Draw.gradientRect(graphics, x + 0.5f, y + 0.5f, width - 1, 12, 5.5f, badgeInnerTop, badgeInnerTop,
            badgeInnerBottom, badgeInnerBottom);
        Draw.text(graphics, regular, VALUE, value, x + (width - Fonts.width(regular, VALUE, value)) / 2,
            rowY + ROW / 2 - Fonts.lineHeight(regular, VALUE) / 2, color);
    }

    float nameWidth(String value) {
        return Fonts.width(regular, NAME, value);
    }

    /** Channel-wise average of two colours, alpha included, rounding down as the reference does. */
    static int average(int a, int b) {
        int alpha = (a >>> 24) + (b >>> 24) >>> 1;
        int red = (a >> 16 & 0xFF) + (b >> 16 & 0xFF) >>> 1;
        int green = (a >> 8 & 0xFF) + (b >> 8 & 0xFF) >>> 1;
        int blue = (a & 0xFF) + (b & 0xFF) >>> 1;
        return alpha << 24 | red << 16 | green << 8 | blue;
    }
}
