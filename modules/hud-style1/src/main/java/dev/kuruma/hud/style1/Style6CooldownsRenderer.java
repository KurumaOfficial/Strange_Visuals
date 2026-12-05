package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.CooldownsView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.IntTexts;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 6's Cooldowns card: the item at half size, its name and the time left in a badge, with a
 * bar 1 high under the row running out with the cooldown.
 */
final class Style6CooldownsRenderer implements HudRenderer<CooldownsView> {

    private final Style6Card card;
    private final ClientTheme theme;

    Style6CooldownsRenderer(ClientTheme theme) {
        this.theme = theme;
        this.card = new Style6Card(theme);
    }

    /** The times of the rows, each made once (P-10). */
    private static final IntTexts TIMES = new IntTexts(3600, Style6CooldownsRenderer::format);

    private static String time(int seconds) {
        return TIMES.of(seconds);
    }

    private static String format(int seconds) {
        return seconds >= 60 ? seconds / 60 + ":" + String.format("%02d", seconds % 60) : seconds + "s";
    }

    private float nameWidth(CooldownsView view, int index) {
        return Fonts.width(card.regular, Style6Card.NAME, view.name(index).getVisualOrderText());
    }

    @Override
    public void measure(CooldownsView view, HudBox box) {
        card.use(1);
        long now = System.currentTimeMillis();
        boolean named = view.showNames();
        float width = named ? 100 : 60;
        float rows = 0;
        for (int i = 0; i < view.size(); i++) {
            width = Math.max(width, Style6Card.INSET * 2 + 8 + 2.5f + (named ? nameWidth(view, i) : 0) + 8
                + card.badgeWidth(time(view.secondsLeft(i))));
            rows += view.appear(i, now);
        }
        box.size((float) Math.ceil(width), (float) Math.ceil(Style6Card.height(view.showHeader(), rows)));
    }

    @Override
    public void draw(GuiGraphics graphics, CooldownsView view, HudBox box) {
        Style1Palette.use(theme);
        long now = System.currentTimeMillis();
        float x = box.x();
        float y = box.y();
        float width = box.width();
        float opacity = box.opacity();
        card.use(opacity);
        card.blur = view.style6Blur();
        boolean header = view.showHeader();
        card.frame(graphics, x, y, width, box.height(), header, view.darkenHeader(), "", "Cooldowns", view.icons().visible());
        float rowY = y + Style6Card.rowsTop(header);
        for (int i = 0; i < view.size(); i++) {
            float shown = view.appear(i, now);
            if (shown <= 0.01f) {
                continue;
            }
            float middle = rowY + Style6Card.ROW / 2;
            HudKit.item(graphics, view.stack(i), x + Style6Card.INSET, middle - 4, 0.5f, false);
            int text = Argb.fade(card.text, shown);
            if (view.showNames()) {
                Draw.text(graphics, card.regular, Style6Card.NAME, view.name(i).getVisualOrderText(),
                    x + Style6Card.INSET + 8 + 2.5f, middle - Fonts.lineHeight(card.regular, Style6Card.NAME) / 2, text);
            }
            int seconds = view.secondsLeft(i);
            int timeColor = seconds <= 5 ? HudKit.mix(card.text, 0xFF8CD98C, HudKit.blink(now, 1000, 8)) : card.text;
            card.badge(graphics, time(seconds), x + width - Style6Card.INSET, rowY, Argb.fade(timeColor, shown));
            float progress = Math.clamp(view.progress(i), 0, 1);
            if (view.timeBar().on(true) && view.ticksLeft(i) > 0 && progress > 0) {
                float barWidth = width - Style6Card.INSET * 2;
                Draw.rect(graphics, x + Style6Card.INSET, middle + 6.5f, barWidth * progress, 0.5f,
                    Argb.fade(card.accentTop, shown));
            }
            rowY += (Style6Card.ROW + Style6Card.ROW_GAP) * shown;
        }
    }
}
