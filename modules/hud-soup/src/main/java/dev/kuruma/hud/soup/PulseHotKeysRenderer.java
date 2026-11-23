package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HotKeysView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Argb;
import net.minecraft.client.gui.GuiGraphics;

/** Pulse's Hot Keys card: the feature's name and its key in a badge, at least 82 wide. */
final class PulseHotKeysRenderer implements HudRenderer<HotKeysView> {

    private final PulseCard card;

    PulseHotKeysRenderer(ClientTheme theme) {
        this.card = new PulseCard(theme);
    }

    private static float rows(HotKeysView view, long now) {
        float rows = 0;
        for (int i = 0; i < view.size(); i++) {
            rows += view.activeOnly() ? view.appear(i, now) : 1;
        }
        return rows;
    }

    @Override
    public void measure(HotKeysView view, HudBox box) {
        card.use(1);
        long now = System.currentTimeMillis();
        float width = 82;
        for (int i = 0; i < view.size(); i++) {
            width = Math.max(width, PulseCard.INSET * 2 + card.nameWidth(view.name(i)) + 8
                + card.badgeWidth(view.key(i)));
        }
        box.size((float) Math.ceil(width), (float) Math.ceil(PulseCard.height(view.showHeader(), rows(view, now))));
    }

    @Override
    public void draw(GuiGraphics graphics, HotKeysView view, HudBox box) {
        long now = System.currentTimeMillis();
        float x = box.x();
        float y = box.y();
        float width = box.width();
        card.use(box.opacity());
        boolean header = view.showHeader();
        card.frame(graphics, x, y, width, box.height(), header, "", "Hot Keys", view.icons().visible());
        graphics.enableScissor((int) x, (int) (y + (header ? PulseCard.HEADER + 1 : 0)), (int) Math.ceil(x + width),
            (int) Math.ceil(y + box.height()));
        float rowY = y + PulseCard.rowsTop(header);
        for (int i = 0; i < view.size(); i++) {
            float shown = view.activeOnly() ? view.appear(i, now) : 1;
            if (shown <= 0.01f) {
                continue;
            }
            // Switched-on features stand out in the All mode, as the shared cards make them bold.
            int color = !view.activeOnly() && !view.active(i) ? Argb.fade(card.text, 0.6f) : card.text;
            int faded = Argb.fade(color, shown);
            card.name(graphics, view.name(i), x + PulseCard.INSET, rowY, faded);
            card.badge(graphics, view.key(i), x + width - PulseCard.INSET, rowY, faded);
            rowY += (PulseCard.ROW + PulseCard.ROW_GAP) * shown;
        }
        graphics.disableScissor();
    }
}
