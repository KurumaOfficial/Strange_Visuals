package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HotKeysView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Argb;
import net.minecraft.client.gui.GuiGraphics;

/** Style 6's Hot Keys card: the feature's name and its key in a badge, at least 82 wide. */
final class Style6HotKeysRenderer implements HudRenderer<HotKeysView> {

    private final Style6Card card;

    Style6HotKeysRenderer(ClientTheme theme) {
        this.card = new Style6Card(theme);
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
        float lead = CategoryIcons.lead(CategoryIcons.shown(view.categoryIcons()) && view.icons().visible());
        for (int i = 0; i < view.size(); i++) {
            width = Math.max(width, Style6Card.INSET * 2 + lead + card.nameWidth(view.name(i)) + 8
                + card.badgeWidth(view.key(i)));
        }
        box.size((float) Math.ceil(width), (float) Math.ceil(Style6Card.height(view.showHeader(), rows(view, now))));
    }

    @Override
    public void draw(GuiGraphics graphics, HotKeysView view, HudBox box) {
        long now = System.currentTimeMillis();
        float x = box.x();
        float y = box.y();
        float width = box.width();
        card.use(box.opacity());
        card.blur = view.style6Blur();
        boolean header = view.showHeader();
        card.frame(graphics, x, y, width, box.height(), header, view.darkenHeader(), "", "Hot Keys", view.icons().visible());
        graphics.enableScissor((int) x, (int) (y + (header ? Style6Card.HEADER + 1 : 0)), (int) Math.ceil(x + width),
            (int) Math.ceil(y + box.height()));
        float rowY = y + Style6Card.rowsTop(header);
        // The category icon in front of the name, when the setting asks for it and the HUD's icons are on (ADR-0356).
        boolean categories = CategoryIcons.shown(view.categoryIcons()) && view.icons().visible();
        float lead = CategoryIcons.lead(categories);
        for (int i = 0; i < view.size(); i++) {
            float shown = view.activeOnly() ? view.appear(i, now) : 1;
            if (shown <= 0.01f) {
                continue;
            }
            // Switched-on features stand out in the All mode, as the shared cards make them bold.
            int color = !view.activeOnly() && !view.active(i) ? Argb.fade(card.text, 0.6f) : card.text;
            int faded = Argb.fade(color, shown);
            if (categories) {
                CategoryIcons.draw(graphics, view.category(i), x + Style6Card.INSET, rowY + (Style6Card.ROW - CategoryIcons.SIZE) / 2,
                    faded);
            }
            card.name(graphics, view.name(i), x + Style6Card.INSET + lead, rowY, faded);
            card.badge(graphics, view.key(i), x + width - Style6Card.INSET, rowY, faded);
            rowY += (Style6Card.ROW + Style6Card.ROW_GAP) * shown;
        }
        graphics.disableScissor();
    }
}
