package dev.kuruma.hud.style4;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.ScoreboardView;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

/**
 * The sidebar in style 4's way; the reference has none (ADR-0026). A list panel as the key binds':
 * the objective's title (16, in its own colours) centred in the header, then a line per score
 * holder - its name at the left, its score at the right, both 12 in their own colours (the score
 * red where it has none, as vanilla) - 16 tall and 2 apart, as many as a sidebar holds fitting in
 * the height of vanilla's. The header can be left out or given its own panel; the element grows to
 * the left when it sits on the screen's right half, as vanilla's sidebar.
 */
final class ScoreboardRenderer implements HudRenderer<ScoreboardView> {

    private static final float SIZE = 12;
    private static final float TITLE = 16;
    private static final float LINE = 16;
    private static final float LINE_GAP = 2;
    private static final int SCORE = 0xFFFF5555;

    private final Look look;
    private final dev.kuruma.render.hud.Style5ScoreboardCard card = new dev.kuruma.render.hud.Style5ScoreboardCard();
    private float width;

    ScoreboardRenderer(Look look) {
        this.look = look;
    }

    private static float rows(ScoreboardView view) {
        int lines = view.size();
        return lines == 0 ? 0 : lines * LINE + (lines - 1) * LINE_GAP;
    }

    @Override
    public void measure(ScoreboardView view, HudBox box) {
        if (look.theme.style5CustomScoreboard()) {
            card.measure(view, box, look.theme);
            return;
        }
        float widest = view.showHeader() ? look.width(TITLE, view.title()) + 20 : 0;
        for (int i = 0; i < view.size(); i++) {
            float score = look.width(SIZE, view.score(i));
            widest = Math.max(widest, 10 + look.width(SIZE, view.line(i)) + (score > 0 ? 15 + score : 0) + 10);
        }
        width = Math.max(widest, 120);
        Look.size(box, width, Look.listHeight(Math.max(rows(view), LINE), view.showHeader()));
        box.growLeftOnRightHalf();
    }

    @Override
    public void draw(GuiGraphics graphics, ScoreboardView view, HudBox box) {
        if (look.theme.style5CustomScoreboard()) {
            card.draw(graphics, box, look.theme);
            return;
        }
        look.begin(graphics, box);
        float height = box.height() / Look.scale();
        float top = look.listPanel(width, height, "", view.showHeader(), view.darkenHeader());
        if (view.showHeader()) {
            Component title = view.title();
            look.text(TITLE, title, (width - look.width(TITLE, title)) / 2, 5, Look.WHITE, 1);
        }
        for (int i = 0; i < view.size(); i++) {
            float y = top + i * (LINE + LINE_GAP) + (LINE - SIZE) / 2;
            look.text(SIZE, view.line(i), 10, y, Look.WHITE, 1);
            Component score = view.score(i);
            look.text(SIZE, score, width - 10 - look.width(SIZE, score), y, SCORE, 1);
        }
        look.end();
    }
}
