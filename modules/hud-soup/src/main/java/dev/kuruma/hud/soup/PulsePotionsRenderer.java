package dev.kuruma.hud.soup;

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
 * Pulse's Potions card, at least 112 wide: the effect's icon 8 across, its name 2.5 after it and
 * its time in a badge; harmful effects follow the others under a line 1 high, 6 below and above.
 */
final class PulsePotionsRenderer implements HudRenderer<PotionsView> {

    private static final int GOOD = 0xFF8CD98C;
    private static final int BAD = 0xFFFF6464;
    private final PulseCard card;
    private final PotionsRenderer columns;

    PulsePotionsRenderer(ClientTheme theme) {
        this.card = new PulseCard(theme);
        this.columns = new PotionsRenderer(theme, false);
    }

    /** Pulse lays its effects out as a list, a separate slot being a list of one; columns are the shared cards'. */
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
        float width = 112;
        float rows = 0;
        for (int i = 0; i < view.size(); i++) {
            width = Math.max(width, PulseCard.INSET * 2 + 8 + 2.5f + card.nameWidth(view.label(i)) + 8
                + card.badgeWidth(view.duration(i)));
            rows += view.appear(i, now);
        }
        if (box.editing() && view.arrangement() == PotionsView.Arrangement.SEPARATE && view.size() == 0) {
            rows = 1;
        }
        float height = PulseCard.height(view.showHeader(), rows) + (split(view) ? 6 + 1 + 6 - PulseCard.ROW_GAP : 0);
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
        boolean header = view.showHeader();
        card.frame(graphics, x, y, width, box.height(), header, "", "Potions", view.icons().visible());
        graphics.enableScissor((int) x, (int) (y + (header ? PulseCard.HEADER + 1 : 0)), (int) Math.ceil(x + width),
            (int) Math.ceil(y + box.height()));
        float rowY = y + PulseCard.rowsTop(header);
        boolean split = split(view);
        for (int pass = 0; pass < 2; pass++) {
            boolean beneficial = pass == 0;
            if (!beneficial && split) {
                rowY += 6 - PulseCard.ROW_GAP;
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
                float middle = rowY + PulseCard.ROW / 2;
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, Gui.getMobEffectSprite(view.effect(i)),
                    Math.round(x + PulseCard.INSET), Math.round(middle - 4), 8, 8, Argb.fade(0xFFFFFFFF, opacity * shown));
                int nameColor = view.coloredEffects() ? (view.beneficial(i) ? GOOD : BAD) : card.text;
                int timeColor = view.ending(i) ? HudKit.mix(card.text, BAD, HudKit.blink(now, 1000, 8)) : card.text;
                card.name(graphics, view.label(i), x + PulseCard.INSET + 8 + 2.5f, rowY,
                    Argb.fade(nameColor | 0xFF000000, opacity * shown));
                card.badge(graphics, view.duration(i), x + width - PulseCard.INSET, rowY,
                    Argb.fade(timeColor, shown));
                rowY += (PulseCard.ROW + PulseCard.ROW_GAP) * shown;
            }
        }
        graphics.disableScissor();
    }
}
