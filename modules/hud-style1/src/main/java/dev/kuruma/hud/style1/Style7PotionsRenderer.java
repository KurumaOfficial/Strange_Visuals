package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.PotionsView;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 7's Potions card ({@code PotionEffectsModule}): each effect's icon, its name with its level and
 * its time left in the badge. Coloured effects tint the name green or red and an ending effect's
 * time blinks red, as the shared cards do; the columns arrangement is the shared cards'.
 */
final class Style7PotionsRenderer implements HudRenderer<PotionsView> {

    private static final int GOOD = 0xFF8CD98C;
    private static final int BAD = 0xFFFF6464;
    private final Style7Card card;
    private final PotionsRenderer columns;

    Style7PotionsRenderer(ClientTheme theme) {
        this.card = new Style7Card(theme);
        this.columns = new PotionsRenderer(theme, false);
    }

    private static boolean list(PotionsView view) {
        return view.arrangement() != PotionsView.Arrangement.COLUMNS;
    }

    private void sync(PotionsView view) {
        card.use();
        long now = System.currentTimeMillis();
        List<Style7Card.Data> rows = new ArrayList<>();
        for (int i = 0; i < view.size(); i++) {
            if (view.appear(i, now) <= 0.0f) {
                continue;
            }
            int name = view.coloredEffects() ? (view.beneficial(i) ? GOOD : BAD) : card.tones.title;
            int time = view.ending(i) ? HudKit.mix(card.tones.title, BAD, HudKit.blink(now, 1000, 8)) : card.tones.title;
            rows.add(new Style7Card.Data(view.label(i), new Style7Card.Effect(view.effect(i)), view.duration(i), name, time,
                view.showNames(), view.timeBar().on(false) ? view.durationProgress(i) : -1));
        }
        card.sync(rows);
    }

    @Override
    public void measure(PotionsView view, HudBox box) {
        if (!list(view)) {
            columns.measure(view, box);
            return;
        }
        sync(view);
        float[] size = card.measure(box.editing(), view.showHeader());
        box.size((float) Math.ceil(size[0]), (float) Math.ceil(size[1]));
    }

    @Override
    public void draw(GuiGraphics graphics, PotionsView view, HudBox box) {
        if (!list(view)) {
            columns.draw(graphics, view, box);
            return;
        }
        card.draw(graphics, box.x(), box.y(), view.showHeader(), view.darkenHeader(), "Potions", "q", view.icons(),
            box.opacity());
    }
}
