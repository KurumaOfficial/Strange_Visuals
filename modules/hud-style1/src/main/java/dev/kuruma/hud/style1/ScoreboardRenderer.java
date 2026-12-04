package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.ScoreboardView;
import dev.kuruma.render.Argb;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's ScoreBoard: an optional header with the objective's title, then the names in a
 * blurred panel, at least 100 units wide. On the right half of the screen it grows to the left. The
 * reference writes the names only; as every layout of the pool shows the objective's scores
 * (ADR-0026), a line that has a score gets it at the right edge in its own colours, and the panel is
 * as wide as the longest name with its score (ADR-0336).
 */
final class ScoreboardRenderer implements HudRenderer<ScoreboardView> {

    private static final float HEADER = 14;
    private static final float PADDING = 3;
    private static final float TEXT_SIZE = 16;
    /** Between a name and its score. */
    private static final float SCORE_GAP = 8;

    private final ClientTheme theme;
    private final dev.kuruma.render.hud.Style5ScoreboardCard card = new dev.kuruma.render.hud.Style5ScoreboardCard();

    ScoreboardRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    private float content(ScoreboardView view) {
        return view.size() * HudKit.cell(TEXT_SIZE) / 2.16f + PADDING;
    }

    /** What a line takes: its name, and its score after a gap when it has one. */
    static float lineWidth(float name, float score) {
        return score > 0 ? name + SCORE_GAP + score : name;
    }

    @Override
    public void measure(ScoreboardView view, HudBox box) {
        if (theme.style5CustomScoreboard()) {
            card.measure(view, box, theme);
            return;
        }
        float widest = 0;
        for (int i = 0; i < view.size(); i++) {
            widest = Math.max(widest, lineWidth(HudKit.styledWidth(TEXT_SIZE, view.line(i)),
                HudKit.styledWidth(TEXT_SIZE, view.score(i))));
        }
        float width = (int) Math.max(widest + PADDING * 2 + 1, 100);
        box.size(width, (int) ((view.showHeader() ? HEADER : 0) + content(view)));
        box.growLeftOnRightHalf();
    }

    @Override
    public void draw(GuiGraphics graphics, ScoreboardView view, HudBox box) {
        if (theme.style5CustomScoreboard()) {
            card.draw(graphics, box, theme);
            return;
        }
        Style1Palette.use(theme);
        float x = box.x();
        float y = box.y();
        float width = box.width();
        float opacity = box.opacity();
        float content = content(view);
        int text = Argb.fade(Style1Palette.text(1), opacity);
        if (view.showHeader()) {
            HudKit.headed(graphics, x, y, width, HEADER, HEADER + content, view.darkenHeader(), opacity);
            float titleWidth = HudKit.styledWidth(TEXT_SIZE, view.title());
            HudKit.styled(graphics, TEXT_SIZE, view.title(), (int) (x + (width - titleWidth) / 2), y + PADDING + 1.5f, text);
        } else {
            HudKit.panel(graphics, x, y, width, content, 4, 4, 4, 4, Style1Palette.rect(0.7f), opacity);
        }
        float lineY = y + (view.showHeader() ? (int) (HEADER + PADDING) : PADDING);
        float step = (HudKit.cell(TEXT_SIZE) - 2) / 2;
        for (int i = 0; i < view.size(); i++) {
            HudKit.styled(graphics, TEXT_SIZE, view.line(i), x + PADDING, lineY, text);
            float score = HudKit.styledWidth(TEXT_SIZE, view.score(i));
            if (score > 0) {
                HudKit.styled(graphics, TEXT_SIZE, view.score(i), x + width - PADDING - 1 - score, lineY, text);
            }
            lineY += step;
        }
    }
}
