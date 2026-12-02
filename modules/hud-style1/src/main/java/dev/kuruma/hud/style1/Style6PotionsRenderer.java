package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.PotionsView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;

/**
 * Style 6's Potions card, at least 112 wide: the effect's icon 8 across, its name 2.5 after it and
 * its time in a badge; harmful effects follow the others under a line 1 high, 6 below and above.
 */
final class Style6PotionsRenderer implements HudRenderer<PotionsView> {

    private static final int GOOD = 0xFF8CD98C;
    private static final int BAD = 0xFFFF6464;
    private final Style6Card card;
    private final PotionsRenderer columns;

    Style6PotionsRenderer(ClientTheme theme) {
        this.card = new Style6Card(theme);
        this.columns = new PotionsRenderer(theme, false);
    }

    /** Style 6 lays its effects out as a list, a separate slot being a list of one; columns are the shared cards'. */
    private static boolean list(PotionsView view) {
        return view.arrangement() != PotionsView.Arrangement.COLUMNS;
    }

    private static boolean split(PotionsView view) {
        boolean good = false;
        boolean bad = false;
        for (int i = 0; i < view.size(); i++) {
            if (view.beneficial(i)) {
                good = true;
            } else {
                bad = true;
            }
        }
        return good && bad;
    }

    @Override
    public void measure(PotionsView view, HudBox box) {
        card.use(1);
        if (!list(view)) {
            columns.measure(view, box);
            return;
        }
        long now = System.currentTimeMillis();
        boolean named = view.showNames();
        float width = named ? 112 : 64;
        float rows = 0;
        for (int i = 0; i < view.size(); i++) {
            width = Math.max(width, Style6Card.INSET * 2 + 8 + 2.5f + (named ? card.nameWidth(view.label(i)) : 0) + 8
                + card.badgeWidth(view.duration(i)));
            rows += view.appear(i, now);
        }
        if (box.editing() && view.arrangement() == PotionsView.Arrangement.SEPARATE && view.size() == 0) {
            rows = 1;
        }
        float height = Style6Card.height(view.showHeader(), rows) + (split(view) ? 6 + 1 + 6 - Style6Card.ROW_GAP : 0);
        box.size((float) Math.ceil(width), (float) Math.ceil(height));
    }

    @Override
    public void draw(GuiGraphics graphics, PotionsView view, HudBox box) {
        if (!list(view)) {
            columns.draw(graphics, view, box);
            return;
        }
        long now = System.currentTimeMillis();
        float x = box.x();
        float y = box.y();
        float width = box.width();
        float opacity = box.opacity();
        card.use(opacity);
        card.blur = view.style6Blur();
        boolean header = view.showHeader();
        card.frame(graphics, x, y, width, box.height(), header, view.darkenHeader(), "", "Potions", view.icons().visible());
        graphics.enableScissor((int) x, (int) (y + (header ? Style6Card.HEADER + 1 : 0)), (int) Math.ceil(x + width),
            (int) Math.ceil(y + box.height()));
        float rowY = y + Style6Card.rowsTop(header);
        boolean split = split(view);
        for (int pass = 0; pass < 2; pass++) {
            boolean beneficial = pass == 0;
            if (!beneficial && split) {
                rowY += 6 - Style6Card.ROW_GAP;
                Draw.rect(graphics, x, rowY, width, 1, card.line);
                rowY += 1 + 6;
            }
            for (int i = 0; i < view.size(); i++) {
                if (view.beneficial(i) != beneficial) {
                    continue;
                }
                float shown = view.appear(i, now);
                if (shown <= 0.01f) {
                    continue;
                }
                float middle = rowY + Style6Card.ROW / 2;
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, Gui.getMobEffectSprite(view.effect(i)),
                    Math.round(x + Style6Card.INSET), Math.round(middle - 4), 8, 8, Argb.fade(0xFFFFFFFF, opacity * shown));
                int nameColor = view.coloredEffects() ? (view.beneficial(i) ? GOOD : BAD) : card.text;
                int timeColor = view.ending(i) ? HudKit.mix(card.text, BAD, HudKit.blink(now, 1000, 8)) : card.text;
                if (view.showNames()) {
                    card.name(graphics, view.label(i), x + Style6Card.INSET + 8 + 2.5f, rowY,
                        Argb.fade(nameColor | 0xFF000000, opacity * shown));
                }
                card.badge(graphics, view.duration(i), x + width - Style6Card.INSET, rowY,
                    Argb.fade(timeColor, shown));
                float left = view.durationProgress(i);
                if (view.timeBar().on(false) && left > 0) {
                    Draw.rect(graphics, x + Style6Card.INSET, middle + 6.5f, (width - Style6Card.INSET * 2) * left, 0.5f,
                        Argb.fade(view.coloredEffects() ? nameColor | 0xFF000000 : card.accentTop, opacity * shown));
                }
                rowY += (Style6Card.ROW + Style6Card.ROW_GAP) * shown;
            }
        }
        graphics.disableScissor();
    }
}
