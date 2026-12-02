package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HotKeysView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Style7Icons;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 7's KeyBinds card ({@code KeybindsModule}): each bound feature with its category's glyph,
 * its name and its key in the badge. In the All mode the switched-off features stay, their text
 * at 60 %, as the shared cards keep them apart.
 */
final class Style7HotKeysRenderer implements HudRenderer<HotKeysView> {

    private final Style7Card card;

    Style7HotKeysRenderer(ClientTheme theme) {
        this.card = new Style7Card(theme);
    }

    private void sync(HotKeysView view) {
        card.use();
        long now = System.currentTimeMillis();
        List<Style7Card.Data> rows = new ArrayList<>();
        for (int i = 0; i < view.size(); i++) {
            if (view.activeOnly() && view.appear(i, now) <= 0.0f) {
                continue;
            }
            int text = !view.activeOnly() && !view.active(i) ? card.tones.title(0.6f) : card.tones.title;
            // This card has its glyph by itself; the setting can take it away (ADR-0356).
            Style7Card.Leading glyph = view.categoryIcons().shown(true) ? new Style7Card.Glyph(
                Style7Icons.font(view.category(i)), Style7Icons.glyph(view.category(i))) : null;
            rows.add(new Style7Card.Data(view.name(i), glyph, view.key(i), text, card.tones.title));
        }
        card.sync(rows);
    }

    @Override
    public void measure(HotKeysView view, HudBox box) {
        sync(view);
        float[] size = card.measure(box.editing(), view.showHeader());
        box.size((float) Math.ceil(size[0]), (float) Math.ceil(size[1]));
    }

    @Override
    public void draw(GuiGraphics graphics, HotKeysView view, HudBox box) {
        card.draw(graphics, box.x(), box.y(), view.showHeader(), view.darkenHeader(), "KeyBinds", "r", view.icons(),
            box.opacity());
    }
}
