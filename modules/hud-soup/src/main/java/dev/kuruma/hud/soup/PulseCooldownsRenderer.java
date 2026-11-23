package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.CooldownsView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Pulse's Cooldowns card: the item at half size, its name and the time left in a badge, with a
 * bar 1 high under the row running out with the cooldown.
 */
final class PulseCooldownsRenderer implements HudRenderer<CooldownsView> {

    private final PulseCard card;
    private final ClientTheme theme;

    PulseCooldownsRenderer(ClientTheme theme) {
        this.theme = theme;
        this.card = new PulseCard(theme);
    }

    private static String time(int seconds) {
        return seconds >= 60 ? seconds / 60 + ":" + String.format("%02d", seconds % 60) : seconds + "s";
    }

    private static float nameWidth(CooldownsView view, int index) {
        return Fonts.width(FontFamily.INTER, PulseCard.NAME, view.name(index).getVisualOrderText());
    }

    @Override
    public void measure(CooldownsView view, HudBox box) {
        long now = System.currentTimeMillis();
        float width = 112;
        float rows = 0;
        for (int i = 0; i < view.size(); i++) {
            width = Math.max(width, PulseCard.INSET * 2 + 8 + 2.5f + nameWidth(view, i) + 8
                + PulseCard.badgeWidth(time(view.secondsLeft(i))));
            rows += view.appear(i, now);
        }
        box.size((float) Math.ceil(width), (float) Math.ceil(PulseCard.height(view.showHeader(), rows)));
    }

    @Override
    public void draw(GuiGraphics graphics, CooldownsView view, HudBox box) {
        SoupPalette.use(theme);
        long now = System.currentTimeMillis();
        float x = box.x();
        float y = box.y();
        float width = box.width();
        float opacity = box.opacity();
        card.use(opacity);
        boolean header = view.showHeader();
        card.frame(graphics, x, y, width, box.height(), header, "", "Cooldowns", view.icons().visible());
        float rowY = y + PulseCard.rowsTop(header);
        for (int i = 0; i < view.size(); i++) {
            float shown = view.appear(i, now);
            if (shown <= 0.01f) {
                continue;
            }
            float middle = rowY + PulseCard.ROW / 2;
            HudKit.item(graphics, view.stack(i), x + PulseCard.INSET, middle - 4, 0.5f, false);
            int text = Argb.fade(card.text, shown);
            Draw.text(graphics, FontFamily.INTER, PulseCard.NAME, view.name(i).getVisualOrderText(),
                x + PulseCard.INSET + 8 + 2.5f, middle - Fonts.lineHeight(FontFamily.INTER, PulseCard.NAME) / 2, text);
            int seconds = view.secondsLeft(i);
            int timeColor = seconds <= 5 ? HudKit.mix(card.text, 0xFF8CD98C, HudKit.blink(now, 1000, 8)) : card.text;
            card.badge(graphics, time(seconds), x + width - PulseCard.INSET, rowY, Argb.fade(timeColor, shown));
            float progress = Math.clamp(view.progress(i), 0, 1);
            if (view.ticksLeft(i) > 0 && progress > 0) {
                float barWidth = width - PulseCard.INSET * 2;
                Draw.rect(graphics, x + PulseCard.INSET, middle + 6.5f, barWidth * progress, 0.5f,
                    Argb.fade(card.accentTop, shown));
            }
            rowY += (PulseCard.ROW + PulseCard.ROW_GAP) * shown;
        }
    }
}
