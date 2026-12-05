package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.InfoCardView;
import dev.kuruma.api.hud.MusicView;
import dev.kuruma.render.Draw;
import dev.kuruma.render.Style7Font;
import dev.kuruma.render.Style7Look;
import dev.kuruma.render.Style7Tones;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.hud.MusicKit;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;

/**
 * Style 7's media player line (ADR-0466) at its HUD size of 120 %: one bar of the header's height (26.64) and 111
 * wide over the blurred scene, radius 7.2, with the panel's glow; the cover square at the left (the bar's height less
 * 1.45 margins, radius 3.6); the title in the medium face at 7.2 in the title colour and the artist after it in the
 * regular face in the value colour, each given half the room when both are long; five level bars at the right,
 * 1.8 wide and 2.6 apart, over their tracks at 16 % of the title colour (8 % and low while paused). Opened, a drawer
 * 0.8 of the bar high hangs 2.4 under it with the time gone, previous / play or pause / next and the time left.
 */
final class Style7MusicRenderer implements HudRenderer<InfoCardView> {

    private static final float S = Style7Card.SCALE;
    private static final float MARGIN = Style7Card.MARGIN;
    private static final float HEIGHT = Style7Card.HEADER;
    private static final float WIDTH = 111 * S;
    private static final float RADIUS = 6 * S;
    private static final float TEXT = 6 * S;
    private static final float GAP = 2 * S;
    private static final float DRAWER = HEIGHT * 0.8f;
    private static final float SIGN = 4.6f * S;
    private static final float SIGN_GAP = 5 * S;
    private static final int BARS = 5;
    private static final float BAR = 1.8f * S;
    private static final float BAR_STEP = 2.6f * S;

    private final ClientTheme theme;
    private final InfoCardRenderer card;
    private final Style7Tones tones = new Style7Tones();
    private String titleFor;
    private String artistFor;
    private float roomFor = -1;
    private String title = "";
    private String artist = "";

    Style7MusicRenderer(ClientTheme theme) {
        this.theme = theme;
        this.card = new InfoCardRenderer(theme);
    }

    private static float height(MusicView view) {
        return view.expanded() ? HEIGHT + GAP + DRAWER : HEIGHT;
    }

    @Override
    public void measure(InfoCardView view, HudBox box) {
        if (!(view instanceof MusicView music)) {
            card.measure(view, box);
            return;
        }
        float scale = view.scale();
        box.size(WIDTH * scale, height(music) * scale);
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
        SurfaceLook look = SurfaceLook.resolve(theme.hudDesign(), SurfaceLook.STYLE7);
        tones.update(look, theme);
        float zoom = view.scale();
        var pose = graphics.pose();
        pose.pushMatrix();
        pose.translate(box.x(), box.y());
        pose.scale(zoom, zoom);
        boolean playing = music.playing();
        int titleColor = tones.title(alpha * (playing ? 1 : 0.72f));
        int valueColor = tones.value(alpha * (playing ? 1 : 0.82f));
        float totalHeight = height(music);
        tones.panelGlow(graphics, 0, 0, WIDTH, totalHeight, RADIUS, S, alpha, look.glowLevel(theme));
        if (music.expanded()) {
            drawer(graphics, music, alpha, titleColor, valueColor);
        }
        Style7Look.hudBlurred(graphics, 0, 0, WIDTH, HEIGHT, RADIUS, tones.panel(alpha));

        float art = HEIGHT - MARGIN * 1.45f;
        float artX = MARGIN / 1.5f;
        float artY = (HEIGHT - art) / 2;
        cover(graphics, music.picture(), artX, artY, art, alpha);

        float barsX = WIDTH - MARGIN - (BAR_STEP * (BARS - 1) + BAR);
        float textX = artX + art + 5 * S;
        float room = Math.max(20 * S, barsX - 4 * S - textX);
        fit(music, room);
        float textY = (HEIGHT - Style7Font.MEDIUM.height(TEXT)) / 2;
        Style7Look.text(graphics, Style7Font.MEDIUM, title, textX, textY, TEXT, titleColor);
        if (!artist.isEmpty()) {
            float artistX = textX + Style7Look.width(Style7Font.MEDIUM, title, TEXT) + MARGIN / 1.5f;
            Style7Look.text(graphics, Style7Font.REGULAR, artist, artistX, textY, TEXT, valueColor);
        }
        int bars = tones.title(alpha * (playing ? 1 : 0.45f));
        int track = tones.title(alpha * (playing ? 0.16f : 0.08f));
        float barsTop = artY + MARGIN / 4;
        float high = art - MARGIN / 2;
        MusicKit.bars(graphics, barsX, barsTop + high, BARS, BAR, BAR_STEP, 2.2f * S, high, playing, false, bars, track);
        pose.popMatrix();
    }

    /** Title and artist cut to share {@code room}: the title first, the artist the rest, halves when both are long. */
    private void fit(MusicView music, float room) {
        if (music.title() == titleFor && music.artist() == artistFor && room == roomFor) {
            return;
        }
        titleFor = music.title();
        artistFor = music.artist();
        roomFor = room;
        float gap = artistFor.isBlank() ? 0 : MARGIN / 1.5f;
        float titleWidth = Style7Look.width(Style7Font.MEDIUM, titleFor, TEXT);
        float artistWidth = artistFor.isBlank() ? 0 : Style7Look.width(Style7Font.REGULAR, artistFor, TEXT);
        float half = (room - gap) / 2;
        float titleRoom = artistWidth == 0 ? room : titleWidth > half && artistWidth > half ? half
            : titleWidth > half ? room - gap - artistWidth : titleWidth;
        title = cut(Style7Font.MEDIUM, titleFor, Math.max(12 * S, titleRoom));
        float artistRoom = room - gap - Style7Look.width(Style7Font.MEDIUM, title, TEXT);
        artist = artistFor.isBlank() || artistRoom < 8 * S ? "" : cut(Style7Font.REGULAR, artistFor, artistRoom);
    }

    private static String cut(Style7Font font, String text, float room) {
        if (Style7Look.width(font, text, TEXT) <= room) {
            return text;
        }
        int end = text.length();
        while (end > 0) {
            end = text.offsetByCodePoints(end, -1);
            String candidate = text.substring(0, end).stripTrailing() + "…";
            if (Style7Look.width(font, candidate, TEXT) <= room) {
                return candidate;
            }
        }
        return "";
    }

    private void drawer(GuiGraphics graphics, MusicView music, float alpha, int titleColor, int valueColor) {
        float top = HEIGHT + GAP;
        Style7Look.hudBlurred(graphics, 0, top, WIDTH, DRAWER, RADIUS * 0.8f, tones.panel(alpha));
        float middle = top + DRAWER / 2;
        float timeSize = 5.6f * S;
        float timeY = middle - Style7Font.REGULAR.height(timeSize) / 2;
        Style7Look.text(graphics, Style7Font.REGULAR, music.elapsed(), MARGIN, timeY, timeSize, valueColor);
        String right = music.remaining().isEmpty() ? music.length() : music.remaining();
        Style7Look.text(graphics, Style7Font.REGULAR, right,
            WIDTH - MARGIN - Style7Look.width(Style7Font.REGULAR, right, timeSize), timeY, timeSize, valueColor);
        float signs = MusicKit.transportWidth(SIGN, SIGN_GAP);
        MusicKit.transport(graphics, (WIDTH - signs) / 2, middle, SIGN, SIGN_GAP, music.playing(), titleColor);
        float rail = WIDTH - MARGIN * 2;
        Draw.roundRect(graphics, MARGIN, top + DRAWER - 2.2f * S, rail, 1.2f * S, 0.6f * S, tones.title(alpha * 0.16f));
        Draw.roundRect(graphics, MARGIN, top + DRAWER - 2.2f * S, rail * music.progress(), 1.2f * S, 0.6f * S, titleColor);
    }

    private void cover(GuiGraphics graphics, Identifier picture, float x, float y, float size, float alpha) {
        if (picture != null) {
            Draw.roundPicture(graphics, picture, x, y, size, size, 3 * S, Style7Tones.withAlpha(0xFFFFFFFF, alpha));
        } else {
            Style7Look.hudBlurred(graphics, x, y, size, size, 3 * S, tones.title(alpha * 0.12f));
            float note = size * 0.5f;
            MusicKit.note(graphics, x + (size - MusicKit.noteWidth(note)) / 2, y + (size - note) / 2, note,
                tones.title(alpha * 0.7f));
        }
    }
}
