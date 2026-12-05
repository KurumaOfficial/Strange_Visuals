package dev.kuruma.hud.style2;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.InfoCardView;
import dev.kuruma.api.hud.MusicView;
import dev.kuruma.render.Draw;
import dev.kuruma.render.hud.MusicKit;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;

/**
 * The music players of the style 2 family (ADR-0466), each its reference's.
 *
 * <p>Layout 2 (the legacy watermark's music bar): a header 144 wide and 18 high in the client rect - a note dot, two
 * hairlines (white at 0.2), the title at 7 and four small level bars - and, opened, a card 184 by 32 three under it,
 * centred under the header: the cover 22 across (radius 6.5), the title at 7 and the artist at 6 (0.6), previous /
 * play or pause / next 6.5 across and 10 apart at the right, and the time at 4 either side of a rail 2 high.
 *
 * <p>Layouts 8 (the media player): a panel 152 by 34: the cover 24 across, turning like a record while the track
 * plays, with a dark hub and an accent dot; the artist at 5 (0.4) over the title at 7, which scrolls when it is
 * long; the transport signs at the top right; and a hairline rail 1.2 high (white at 0.1) filled in the accent.
 */
final class MusicRenderer implements HudRenderer<InfoCardView> {

    private static final float HEADER_W = 144;
    private static final float HEADER_H = 18;
    private static final float CARD_W = 184;
    private static final float CARD_H = 32;
    private static final float CARD_GAP = 3;
    private static final float PLAYER_W = 152;
    private static final float PLAYER_H = 34;
    private static final float ART = 24;

    private final Kit kit;
    private final InfoCardRenderer card;
    private String headerFor;
    private String header = "";
    private String cardTitleFor;
    private String cardTitle = "";
    private String cardArtistFor;
    private String cardArtist = "";
    private String artistFor;
    private String artist = "";
    private float spin;
    private float spinRate;
    private float scroll;
    private long last;

    MusicRenderer(Kit kit) {
        this.kit = kit;
        this.card = new InfoCardRenderer(kit);
    }

    private boolean legacy() {
        return kit.layout() == Style2HudLayout.LEGACY;
    }

    @Override
    public void measure(InfoCardView view, HudBox box) {
        if (!(view instanceof MusicView music)) {
            card.measure(view, box);
            return;
        }
        float scale = view.scale();
        if (legacy()) {
            box.size(CARD_W * scale, (music.expanded() ? HEADER_H + CARD_GAP + CARD_H : HEADER_H) * scale);
        } else {
            box.size(PLAYER_W * scale, PLAYER_H * scale);
        }
    }

    @Override
    public void draw(GuiGraphics graphics, InfoCardView view, HudBox box) {
        if (!(view instanceof MusicView music)) {
            card.draw(graphics, view, box);
            return;
        }
        kit.update();
        long now = System.currentTimeMillis();
        view.frame(now);
        float delta = last == 0 ? 0 : Math.min(0.05f, (now - last) / 1000f);
        last = now;
        float opacity = (box.editing() && view.appear() < 1 ? 1 : view.appear()) * box.opacity();
        if (opacity < 0.01f) {
            return;
        }
        float scale = view.scale();
        graphics.pose().pushMatrix();
        graphics.pose().translate(box.x(), box.y());
        graphics.pose().scale(scale, scale);
        if (legacy()) {
            drawBar(graphics, music, opacity);
        } else {
            drawPlayer(graphics, music, opacity, delta);
        }
        graphics.pose().popMatrix();
    }

    private void drawBar(GuiGraphics graphics, MusicView music, float opacity) {
        float topX = (CARD_W - HEADER_W) / 2;
        kit.clientRect(graphics, topX, 0, HEADER_W, HEADER_H, opacity);
        int white = Kit.with(0xFFFFFF, 225, opacity);
        Draw.roundRect(graphics, topX + 7.5f, HEADER_H / 2 - 2.5f, 4.5f, 4.5f, 2.25f, white);
        Draw.rect(graphics, topX + 18.5f, 4, 1, HEADER_H - 8, Kit.with(0xFFFFFF, 51, opacity));
        Draw.rect(graphics, topX + HEADER_W - 24, 4, 1, HEADER_H - 8, Kit.with(0xFFFFFF, 51, opacity));
        if (music.title() != headerFor) {
            headerFor = music.title();
            header = kit.trim(headerFor, HEADER_W - 52, 7);
        }
        kit.text(graphics, 7, header, topX + 24, 12.4f, kit.text(235, opacity));
        MusicKit.bars(graphics, topX + HEADER_W - 19, HEADER_H - 5, 4, 1.7f, 2.6f, 2, 7, music.playing(), false,
            Kit.with(0xFFFFFF, 214, opacity), 0);
        if (!music.expanded()) {
            return;
        }
        float cardY = HEADER_H + CARD_GAP;
        kit.clientRect(graphics, 0, cardY, CARD_W, CARD_H, opacity);
        float cover = 22;
        Identifier picture = music.picture();
        if (picture != null) {
            Draw.roundPicture(graphics, picture, 4, cardY + 4, cover, cover, 6.5f, Kit.with(0xFFFFFF, 250, opacity));
        } else {
            Draw.roundRect(graphics, 4, cardY + 4, cover, cover, 6.5f, Kit.with(0x000000, 107, opacity));
            Draw.roundRect(graphics, 4 + cover / 2 - 2.5f, cardY + 4 + cover / 2 - 2.5f, 5, 5, 2.5f,
                Kit.with(0xFFFFFF, 179, opacity));
        }
        if (music.title() != cardTitleFor) {
            cardTitleFor = music.title();
            cardTitle = kit.trim(cardTitleFor, CARD_W - 86, 7);
        }
        if (music.artist() != cardArtistFor) {
            cardArtistFor = music.artist();
            cardArtist = kit.trim(cardArtistFor.isBlank() ? "-" : cardArtistFor, CARD_W - 86, 6);
        }
        kit.text(graphics, 7, cardTitle, 30, cardY + 11, kit.text(242, opacity));
        kit.text(graphics, 6, cardArtist, 30, cardY + 19, kit.text(153, opacity));
        float sign = 6.5f;
        float signsX = CARD_W - 6 - MusicKit.transportWidth(sign, 10 - sign);
        MusicKit.transport(graphics, signsX, cardY + 11 + sign / 2 - 4, sign, 10 - sign, music.playing(),
            Kit.with(0xFFFFFF, 225, opacity));
        float timeY = cardY + CARD_H - 3.6f;
        String left = music.elapsed();
        String right = music.length().isEmpty() ? "--:--" : music.length();
        float rightX = CARD_W - 6 - kit.width(4, right);
        kit.text(graphics, 4, left, 30, timeY, kit.text(214, opacity));
        kit.text(graphics, 4, right, rightX, timeY, kit.text(214, opacity));
        float railX = 30 + kit.width(4, left) + 3;
        float railY = cardY + CARD_H - 6;
        float rail = Math.max(0, rightX - 3 - railX);
        Draw.roundRect(graphics, railX, railY, rail, 2, 1, Kit.with(0xFFFFFF, 46, opacity));
        Draw.roundRect(graphics, railX, railY, rail * music.progress(), 2, 1, Kit.with(kit.accent() & 0xFFFFFF, 235, opacity));
    }

    private void drawPlayer(GuiGraphics graphics, MusicView music, float opacity, float delta) {
        kit.clientRect(graphics, 0, 0, PLAYER_W, PLAYER_H, opacity);
        spinRate += ((music.playing() ? 1 : 0) - spinRate) * Math.min(1, delta * 6);
        spin = (spin + delta * 40 * spinRate) % 360;
        float artX = 5;
        float artY = (PLAYER_H - ART) / 2;
        float cx = artX + ART / 2;
        float cy = artY + ART / 2;
        int accent = kit.accent() & 0xFFFFFF;
        Draw.roundRect(graphics, artX, artY, ART, ART, 3, Kit.with(0xFFFFFF, 18, opacity));
        Identifier picture = music.picture();
        if (picture != null) {
            var pose = graphics.pose();
            pose.pushMatrix();
            pose.translate(cx, cy);
            pose.rotate((float) Math.toRadians(spin));
            Draw.roundPicture(graphics, picture, -ART / 2, -ART / 2, ART, ART, ART / 2, Kit.with(0xFFFFFF, 255, opacity));
            pose.popMatrix();
        } else {
            Draw.roundRect(graphics, cx - ART * 0.3f, cy - ART * 0.3f, ART * 0.6f, ART * 0.6f, ART * 0.3f,
                Kit.with(0xFFFFFF, 40, opacity));
        }
        Draw.roundRect(graphics, cx - ART * 0.11f, cy - ART * 0.11f, ART * 0.22f, ART * 0.22f, ART * 0.11f,
            Kit.with(0x101114, 255, opacity));
        Draw.roundRect(graphics, cx - ART * 0.05f, cy - ART * 0.05f, ART * 0.1f, ART * 0.1f, ART * 0.05f,
            Kit.with(accent, 220, opacity));

        float contentX = artX + ART + 8;
        float contentRight = PLAYER_W - 10;
        float contentW = contentRight - contentX;
        if (music.artist() != artistFor) {
            artistFor = music.artist();
            artist = kit.trim(artistFor, contentW - 44, 5);
        }
        if (!artist.isEmpty()) {
            kit.text(graphics, 5, artist, contentX, 11, kit.text(105, opacity));
        }
        MusicKit.transport(graphics, contentRight - 30, 9, 6, 6, music.playing(), Kit.with(0xFFFFFF, 215, opacity));

        String title = music.title();
        float titleWidth = kit.width(7, title);
        float titleY = PLAYER_H - 9.5f;
        int ink = kit.text(242, opacity);
        if (titleWidth <= contentW) {
            scroll = 0;
            kit.text(graphics, 7, title, contentX, titleY, ink);
        } else {
            float span = titleWidth + 24;
            scroll = (scroll + delta * 16) % span;
            graphics.enableScissor((int) contentX, (int) (titleY - 9), (int) (contentX + contentW), (int) (titleY + 3));
            kit.text(graphics, 7, title, contentX - scroll, titleY, ink);
            kit.text(graphics, 7, title, contentX - scroll + span, titleY, ink);
            graphics.disableScissor();
        }
        float railY = PLAYER_H - 7;
        Draw.rect(graphics, contentX, railY, contentW, 1.2f, Kit.with(0xFFFFFF, 26, opacity));
        if (!music.length().isEmpty()) {
            Draw.rect(graphics, contentX, railY, contentW * music.progress(), 1.2f, Kit.with(accent, 215, opacity));
        }
    }
}
