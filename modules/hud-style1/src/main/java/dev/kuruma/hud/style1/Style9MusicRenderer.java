package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.InfoCardView;
import dev.kuruma.api.hud.MusicView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.hud.MusicKit;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 9's music (ADR-0466): the reference's "Music" as one line of bare text, as its other elements (ADR-0411) -
 * {@code artist - title} in white, led, when the note sign is on, by a note in the colour of the HUD text. It fades
 * with the track as the card would.
 */
final class Style9MusicRenderer implements HudRenderer<InfoCardView> {

    private static final float NOTE = 7;
    private static final float GAP = 4;

    private final Style9Text text;
    private final InfoCardRenderer card;

    Style9MusicRenderer(ClientTheme theme) {
        this.text = new Style9Text(theme);
        this.card = new InfoCardRenderer(theme);
    }

    @Override
    public void measure(InfoCardView view, HudBox box) {
        if (!(view instanceof MusicView music)) {
            card.measure(view, box);
            return;
        }
        float width = Style9Text.width(music.line()) + (music.notePrefix() ? MusicKit.noteWidth(NOTE) + GAP : 0);
        box.size((float) Math.ceil(width), Style9Text.LINE);
    }

    @Override
    public void draw(GuiGraphics graphics, InfoCardView view, HudBox box) {
        if (!(view instanceof MusicView music)) {
            card.draw(graphics, view, box);
            return;
        }
        view.frame(System.currentTimeMillis());
        float opacity = (box.editing() && view.appear() < 1 ? 1 : view.appear()) * box.opacity();
        if (opacity < 0.01f) {
            return;
        }
        Style1Palette.use(text.theme());
        float x = box.x();
        if (music.notePrefix()) {
            MusicKit.note(graphics, x, box.y() + (Style9Text.LINE - NOTE) / 2,
                NOTE, Argb.fade(text.line(System.currentTimeMillis(), 0), opacity));
            x += MusicKit.noteWidth(NOTE) + GAP;
        }
        Style9Text.draw(graphics, music.line(), x, box.y(), Style9Text.VALUE, opacity);
    }
}
