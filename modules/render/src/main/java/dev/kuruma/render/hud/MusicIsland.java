package dev.kuruma.render.hud;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.Palette;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.InfoCardView;
import dev.kuruma.api.hud.MusicView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.SurfaceLook;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 5's island in its music state (ADR-0466), in the island's design panel (ADR-0186). Closed it is the island's
 * pill, 19 high: the cover at 0.72 of the inner height (radius 22 % of it), the title in the island's bold face at 8,
 * and four wave bars 2.85 wide and 0.95 apart after it, tallest in the middle. Opened it grows to 76 high: the cover
 * 31 across, the title and the artist (the medium face at 7, the text colour), the bars beside them, a progress rail
 * 4.5 high (at least 110 wide) between the time gone and the length at 6, and previous / play or pause / next 9
 * across, 7 apart, centred at the bottom. Open and close ease over 0.3 s.
 */
public final class MusicIsland implements HudRenderer<InfoCardView> {

    private static final float CLOSED = 19;
    private static final float OPEN = 76;
    private static final float PADDING = 2.3f;
    private static final float TITLE = 8;
    private static final float ARTIST = 7;
    private static final float TIME = 6;
    private static final float RAIL = 4.5f;
    private static final float RAIL_MIN = 110;
    private static final float OPEN_COVER = 31;
    private static final float SIGN = 9;
    private static final float SIGN_GAP = 7;
    private static final float BAR = 2.85f;
    private static final float BAR_GAP = 0.95f;
    private static final int BARS = 4;
    private static final float WAVES = BARS * BAR + (BARS - 1) * BAR_GAP;
    private static final FontFamily BOLD = FontFamily.INTER_BOLD;
    private static final FontFamily MEDIUM = FontFamily.INTER_MEDIUM;

    private final ClientTheme theme;
    private final SurfaceLook nativeLook;
    private final HudRenderer<InfoCardView> card;
    private final FittedText title = new FittedText();
    private final FittedText artist = new FittedText();
    private float open = -1;
    private long last;

    public MusicIsland(ClientTheme theme, SurfaceLook nativeLook, HudRenderer<InfoCardView> card) {
        this.theme = theme;
        this.nativeLook = nativeLook;
        this.card = card;
    }

    private SurfaceLook design() {
        SurfaceLook look = SurfaceLook.resolve(theme.hudDesign(), nativeLook);
        return look == null ? SurfaceLook.STYLE5 : look;
    }

    private static float closedCover() {
        return (CLOSED - PADDING * 2) * 0.72f;
    }

    private float closedWidth(SurfaceLook design, MusicView view) {
        float text = Math.min(110, design.width(BOLD, TITLE, view.title()));
        return PADDING + closedCover() + PADDING + text + 2.8f + WAVES + PADDING * 2;
    }

    private float openWidth(SurfaceLook design, MusicView view) {
        float times = design.width(MEDIUM, TIME, "00:00") * 2 + 1.8f * 4;
        return Math.max(RAIL_MIN + times + PADDING * 2 + 8, MusicKit.transportWidth(SIGN, SIGN_GAP) + PADDING * 2 + 40);
    }

    private float openness(boolean expanded) {
        long now = System.currentTimeMillis();
        float target = expanded ? 1 : 0;
        if (open < 0) {
            open = target;
        } else {
            float step = Math.min(1, (now - last) / 300f);
            open = open < target ? Math.min(target, open + step) : Math.max(target, open - step);
        }
        last = now;
        return open * open * (3 - 2 * open);
    }

    @Override
    public void measure(InfoCardView view, HudBox box) {
        if (!(view instanceof MusicView music)) {
            card.measure(view, box);
            return;
        }
        SurfaceLook design = design();
        float t = open < 0 ? (music.expanded() ? 1 : 0) : open;
        float scale = view.scale();
        box.size((float) Math.ceil(lerp(closedWidth(design, music), openWidth(design, music), t) * scale),
            lerp(CLOSED, OPEN, t) * scale);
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
        float t = openness(music.expanded());
        SurfaceLook design = design();
        Palette palette = design.paletteFor(theme);
        float zoom = view.scale();
        var pose = graphics.pose();
        pose.pushMatrix();
        pose.translate(box.x(), box.y());
        pose.scale(zoom, zoom);
        float width = lerp(closedWidth(design, music), openWidth(design, music), t);
        float height = lerp(CLOSED, OPEN, t);
        DesignPanel.draw(graphics, design, theme, palette, 0, 0, width, height, lerp(CLOSED / 2, 14, t), alpha);
        int text = Argb.fade(palette.text(), alpha);

        float cover = lerp(closedCover(), OPEN_COVER, t);
        float coverX = PADDING + 2 * t + (CLOSED - PADDING * 2 - closedCover()) / 2 * (1 - t);
        float coverY = lerp((CLOSED - closedCover()) / 2, PADDING + 3, t);
        float radius = Math.max(2.5f, cover * 0.22f);
        if (music.picture() != null) {
            Draw.roundPicture(graphics, music.picture(), coverX, coverY, cover, cover, radius, Argb.fade(0xFFFFFFFF, alpha));
        } else {
            Draw.roundRect(graphics, coverX, coverY, cover, cover, radius,
                Argb.fade(design.accent(theme), alpha * (0.35f + 0.2f * t)));
        }

        float textX = coverX + cover + PADDING + 1;
        float wavesRoom = 2.8f + WAVES + PADDING * 2;
        float room = Math.max(10, width - textX - wavesRoom);
        String shownTitle = title.fit(design.font(BOLD), TITLE, music.title(), room);
        float titleHeight = TITLE;
        boolean showArtist = t > 0.05f && !music.artist().isEmpty();
        float block = titleHeight + (showArtist ? ARTIST + 2 : 0);
        float textY = lerp((CLOSED - TITLE) / 2, coverY + (cover - block) / 2, t);
        design.text(graphics, BOLD, TITLE, shownTitle, textX, textY, text);
        if (showArtist) {
            String shownArtist = artist.fit(design.font(MEDIUM), ARTIST, music.artist(), room);
            design.text(graphics, MEDIUM, ARTIST, shownArtist, textX, textY + titleHeight + 2, Argb.fade(text, t));
        }
        float wavesX = Math.min(textX + design.width(BOLD, TITLE, shownTitle) + 2.8f, width - PADDING * 2 - WAVES);
        if (t > 0.05f) {
            wavesX = width - PADDING * 2 - WAVES;
        }
        float wavesY = lerp(CLOSED / 2, coverY + cover / 2, t);
        float maxBar = lerp((CLOSED - PADDING) * 0.65f, 12, t);
        MusicKit.bars(graphics, wavesX, wavesY, BARS, BAR, BAR + BAR_GAP, 2, maxBar, music.playing(), true,
            Argb.fade(text, 0.95f * (1 - 0.25f * t)), 0);

        if (t > 0.05f) {
            int detail = Argb.fade(text, t);
            float bottom = height - PADDING;
            float signsY = bottom - SIGN / 2 - 1;
            float signs = MusicKit.transportWidth(SIGN, SIGN_GAP);
            MusicKit.transport(graphics, (width - signs) / 2, signsY, SIGN, SIGN_GAP, music.playing(), detail);
            float railY = bottom - SIGN - 3.5f - RAIL - 2;
            String left = music.elapsed();
            String right = music.length().isEmpty() ? "--:--" : music.length();
            float leftWidth = design.width(MEDIUM, TIME, left);
            float rightWidth = design.width(MEDIUM, TIME, right);
            float railX = PADDING + 4 + leftWidth + 3.6f;
            float railWidth = width - railX - rightWidth - 3.6f - PADDING - 4;
            float timeY = railY + RAIL / 2 - TIME / 2 - 0.5f;
            design.text(graphics, MEDIUM, TIME, left, PADDING + 4, timeY, detail);
            design.text(graphics, MEDIUM, TIME, right, width - PADDING - 4 - rightWidth, timeY, detail);
            if (railWidth > 0) {
                Draw.roundRect(graphics, railX, railY, railWidth, RAIL, RAIL / 2, Argb.fade(text, 0.22f * t));
                Draw.roundRect(graphics, railX, railY, railWidth * music.progress(), RAIL, RAIL / 2,
                    Argb.fade(design.accent(theme), alpha * t));
            }
        }
        pose.popMatrix();
    }

    private static float lerp(float from, float to, float t) {
        return from + (to - from) * t;
    }
}
