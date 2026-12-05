package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.CooldownsView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.IntTexts;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 7's Cooldowns card ({@code ItemCooldownsModule}): each item, its name and the time left in the
 * badge as style 7 writes it - tenths of a second under ten seconds, whole seconds, then minutes and
 * seconds. The last five seconds blink green, as the shared cards do.
 */
final class Style7CooldownsRenderer implements HudRenderer<CooldownsView> {

    private final Style7Card card;

    Style7CooldownsRenderer(ClientTheme theme) {
        this.card = new Style7Card(theme);
    }

    /** The times of the rows by ticks left, each made once (P-10): ten minutes of ticks. */
    private static final IntTexts TIMES = new IntTexts(12_000, Style7CooldownsRenderer::format);

    /** Style 7's {@code formatDuration}. */
    static String time(int ticks) {
        return TIMES.of(ticks);
    }

    private static String format(int ticks) {
        float seconds = ticks / 20.0f;
        if (seconds < 10.0f) {
            return String.format(Locale.ROOT, "%.1fs", seconds);
        }
        int whole = (int) Math.ceil(seconds);
        int minutes = whole / 60;
        return minutes > 0 ? String.format(Locale.ROOT, "%d:%02d", minutes, whole % 60) : whole + "";
    }

    private void sync(CooldownsView view) {
        card.use();
        long now = System.currentTimeMillis();
        List<Style7Card.Data> rows = new ArrayList<>();
        for (int i = 0; i < view.size(); i++) {
            if (view.appear(i, now) <= 0.0f) {
                continue;
            }
            int ticks = view.ticksLeft(i);
            int value = view.secondsLeft(i) <= 5 && view.progress(i) > 0
                ? HudKit.mix(card.tones.title, 0xFF8CD98C, HudKit.blink(now, 1000, 8)) : card.tones.title;
            rows.add(new Style7Card.Data(view.name(i).getString(), new Style7Card.Item(view.stack(i)), time(ticks),
                card.tones.title, value, view.showNames(), view.timeBar().on(false) ? view.progress(i) : -1));
        }
        card.sync(rows);
    }

    @Override
    public void measure(CooldownsView view, HudBox box) {
        sync(view);
        float[] size = card.measure(box.editing(), view.showHeader());
        box.size((float) Math.ceil(size[0]), (float) Math.ceil(size[1]));
    }

    @Override
    public void draw(GuiGraphics graphics, CooldownsView view, HudBox box) {
        card.draw(graphics, box.x(), box.y(), view.showHeader(), view.darkenHeader(), "Cooldowns", "l", view.icons(),
            box.opacity());
    }
}
