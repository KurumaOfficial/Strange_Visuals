package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.InfoCardView;
import dev.kuruma.api.hud.MusicView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.hud.FittedText;
import dev.kuruma.render.hud.MusicKit;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;

/**
 * Style 6's music island (ADR-0466), in its unit and in the watermark island's colours. Closed it is a pill 22 high:
 * the cover 12 across (radius 3), the title in the medium face at 7.5 cut to 70, and six level bars 2 wide, 2.5 apart,
 * up to 12 high. Opened it grows to 160 by 75 (radius 14): the cover 31 across (radius 8), the title and, under it,
 * the artist at 6.5 in the island's value colour; the bars at the top right; under them the time gone and the time
 * left either side of a rail 4 high (the track colour, the gone part white); then previous, play or pause and next,
 * 8 across and 14 apart, centred. Between the two the island eases over 0.25 s. A view that is not music falls back to
 * the style's info card.
 */
final class Style6MusicRenderer implements HudRenderer<InfoCardView> {

    private static final float CLOSED_HEIGHT = 22;
    private static final float CLOSED_COVER = 12;
    private static final float CLOSED_TITLE = 70;
    private static final float OPEN_WIDTH = 160;
    private static final float OPEN_HEIGHT = 75;
    private static final float OPEN_COVER = 31;
    private static final float PAD = 7;
    private static final float TITLE = 7.5f;
    private static final float ARTIST = 6.5f;
    private static final float TIME = 5.5f;
    private static final int BARS = 6;
    private static final float BAR = 2;
    private static final float BAR_STEP = 2.5f;
    private static final float BARS_WIDTH = BAR_STEP * (BARS - 1) + BAR;
    private static final float SIGN = 8;
    private static final float SIGN_GAP = 14;
    private static final int TRACK = 0xFF313145;

    private final ClientTheme theme;
    private final Style6InfoCardRenderer card;
    private final FittedText closedTitle = new FittedText();
    private final FittedText openTitle = new FittedText();
    private final FittedText openArtist = new FittedText();
    private float open = -1;
    private long last;

    Style6MusicRenderer(ClientTheme theme) {
        this.theme = theme;
        this.card = new Style6InfoCardRenderer(theme);
    }

    private float closedWidth(MusicView view) {
        float title = Math.min(CLOSED_TITLE, Fonts.width(FontFamily.INTER_MEDIUM, TITLE, view.title()));
        return PAD + CLOSED_COVER + 6 + title + 6 + BARS_WIDTH + PAD;
    }

    private float openness(MusicView view) {
        long now = System.currentTimeMillis();
        float target = view.expanded() ? 1 : 0;
        if (open < 0) {
            open = target;
        } else {
            float step = Math.min(1, (now - last) / 250f);
            open = open < target ? Math.min(target, open + step) : Math.max(target, open - step);
        }
        last = now;
        float t = open;
        return t * t * (3 - 2 * t);
    }

    @Override
    public void measure(InfoCardView view, HudBox box) {
        if (!(view instanceof MusicView music)) {
            card.measure(view, box);
            return;
        }
        float t = open < 0 ? (music.expanded() ? 1 : 0) : open;
        float width = lerp(closedWidth(music), OPEN_WIDTH, t);
        float height = lerp(CLOSED_HEIGHT, OPEN_HEIGHT, t);
        float scale = view.scale();
        box.size((float) Math.ceil(width * scale), height * scale);
    }

    @Override
    public void draw(GuiGraphics graphics, InfoCardView view, HudBox box) {
        if (!(view instanceof MusicView music)) {
            card.draw(graphics, view, box);
            return;
        }
        view.frame(System.currentTimeMillis());
        float alpha = (box.editing() && view.appear() < 1 ? 1 : view.appear()) * box.opacity();
        if (alpha < 0.01f) {
            return;
        }
        float t = openness(music);
        SurfaceLook look = SurfaceLook.resolve(theme.hudDesign(), SurfaceLook.STYLE6);
        float zoom = view.scale();
        var pose = graphics.pose();
        pose.pushMatrix();
        pose.translate(box.x(), box.y());
        pose.scale(zoom, zoom);
        float width = lerp(closedWidth(music), OPEN_WIDTH, t);
        float height = lerp(CLOSED_HEIGHT, OPEN_HEIGHT, t);
        island(graphics, look, width, height, lerp(11, 14, t), alpha);
        int white = Argb.fade(0xFFFFFFFF, alpha);
        int value = Argb.fade(look == SurfaceLook.STYLE6 ? 0xFFDFDFF3 : look.paletteFor(theme).text(), alpha);

        float cover = lerp(CLOSED_COVER, OPEN_COVER, t);
        float coverY = lerp((CLOSED_HEIGHT - CLOSED_COVER) / 2, PAD, t);
        drawCover(graphics, music.picture(), PAD, coverY, cover, lerp(3, 8, t), alpha);

        float textX = PAD + cover + lerp(6, 7, t);
        float barsX = width - PAD - BARS_WIDTH;
        float barsY = lerp(CLOSED_HEIGHT / 2, PAD + 6, t);
        int barColor = Argb.mix(white, Argb.fade(0xFF8C8CA0, alpha), t * 0.5f);
        MusicKit.bars(graphics, barsX, barsY, BARS, BAR, BAR_STEP, 2, lerp(12, 14, t), music.playing(), true, barColor, 0);

        if (t < 0.5f) {
            float fade = 1 - t * 2;
            String title = closedTitle.fit(FontFamily.INTER_MEDIUM, TITLE, music.title(), CLOSED_TITLE);
            Draw.text(graphics, FontFamily.INTER_MEDIUM, TITLE, title, textX,
                CLOSED_HEIGHT / 2 - Fonts.lineHeight(FontFamily.INTER_MEDIUM, TITLE) / 2 - 0.5f, Argb.fade(white, fade));
        } else {
            float fade = (t - 0.5f) * 2;
            float room = barsX - 6 - textX;
            String title = openTitle.fit(FontFamily.INTER_MEDIUM, TITLE, music.title(), room);
            String artist = openArtist.fit(FontFamily.INTER, ARTIST, music.artist(), room);
            float top = PAD + 3;
            Draw.text(graphics, FontFamily.INTER_MEDIUM, TITLE, title, textX, top, Argb.fade(white, fade));
            Draw.text(graphics, FontFamily.INTER, ARTIST, artist, textX,
                top + Fonts.lineHeight(FontFamily.INTER_MEDIUM, TITLE) + 1, Argb.fade(value, fade));
            drawTime(graphics, music, width, Argb.fade(value, fade), Argb.fade(white, fade), Argb.fade(TRACK, alpha * fade));
            float signs = MusicKit.transportWidth(SIGN, SIGN_GAP);
            MusicKit.transport(graphics, (width - signs) / 2, OPEN_HEIGHT - PAD - SIGN / 2 - 1, SIGN, SIGN_GAP,
                music.playing(), Argb.fade(white, fade * 0.9f));
        }
        pose.popMatrix();
    }

    private void drawTime(GuiGraphics graphics, MusicView music, float width, int text, int fill, int track) {
        float rowY = PAD + OPEN_COVER + 6;
        float lineHeight = Fonts.lineHeight(FontFamily.INTER, TIME);
        String left = music.elapsed();
        String right = music.remaining().isEmpty() ? music.length() : music.remaining();
        float leftWidth = Fonts.width(FontFamily.INTER, TIME, left);
        float rightWidth = Fonts.width(FontFamily.INTER, TIME, right);
        Draw.text(graphics, FontFamily.INTER, TIME, left, PAD, rowY - lineHeight / 2, text);
        Draw.text(graphics, FontFamily.INTER, TIME, right, width - PAD - rightWidth, rowY - lineHeight / 2, text);
        float railX = PAD + leftWidth + 4;
        float railWidth = width - PAD * 2 - leftWidth - rightWidth - 8;
        if (railWidth <= 0) {
            return;
        }
        Draw.roundRect(graphics, railX, rowY - 2, railWidth, 4, 2, track);
        float gone = railWidth * Math.max(0.04f, music.progress());
        Draw.roundRect(graphics, railX, rowY - 2, gone, 4, 2, fill);
    }

    private void island(GuiGraphics graphics, SurfaceLook look, float width, float height, float radius, float alpha) {
        int edge;
        int top;
        int bottom;
        if (look == SurfaceLook.STYLE6) {
            edge = 0xFF131319;
            top = 0xFF0D0D11;
            bottom = 0xFF111117;
        } else {
            int bg = look.paletteFor(theme).mainGui() | 0xFF000000;
            edge = Argb.mix(bg, 0xFFFFFFFF, 0.04f);
            top = Argb.mix(bg, 0xFF000000, 0.235f);
            bottom = bg;
        }
        Draw.roundRect(graphics, -1, -1, width + 2, height + 2, radius + 1, Argb.fade(edge, alpha));
        Draw.gradientRect(graphics, 0, 0, width, height, radius, Argb.fade(top, alpha), Argb.fade(top, alpha),
            Argb.fade(bottom, alpha), Argb.fade(bottom, alpha));
    }

    /** The cover, or a soft placeholder with a note-like dot when the track has none. */
    static void drawCover(GuiGraphics graphics, Identifier picture, float x, float y, float size, float radius, float alpha) {
        if (picture != null) {
            Draw.roundPicture(graphics, picture, x, y, size, size, radius, Argb.fade(0xFFFFFFFF, alpha));
            return;
        }
        Draw.roundRect(graphics, x, y, size, size, radius, Argb.fade(0xFF26263A, alpha));
        float dot = size * 0.22f;
        Draw.roundRect(graphics, x + size / 2 - dot / 2, y + size / 2 - dot / 2, dot, dot, dot / 2, Argb.fade(0x66FFFFFF, alpha));
    }

    private static float lerp(float from, float to, float t) {
        return from + (to - from) * t;
    }
}
