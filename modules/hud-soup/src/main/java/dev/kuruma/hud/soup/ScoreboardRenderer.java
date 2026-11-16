package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.ScoreboardView;
import dev.kuruma.render.Argb;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's ScoreBoard: an optional header with the objective's title, then the names in a
 * blurred panel, at least 100 units wide. On the right half of the screen it grows to the left.
 */
final class ScoreboardRenderer implements HudRenderer<ScoreboardView> {

    private static final float HEADER = 14;
    private static final float PADDING = 3;
    private static final float TEXT_SIZE = 16;

    private final ClientTheme theme;

    ScoreboardRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    private float content(ScoreboardView view) {
        return view.size() * HudKit.cell(TEXT_SIZE) / 2.16f + PADDING;
    }

    @Override
    public void measure(ScoreboardView view, HudBox box) {
        float widest = 0;
        for (int i = 0; i < view.size(); i++) {
            widest = Math.max(widest, HudKit.styledWidth(TEXT_SIZE, view.line(i)));
        }
        float width = (int) Math.max(widest + PADDING * 2 + 1, 100);
        box.size(width, (int) ((view.showHeader() ? HEADER : 0) + content(view)));
        box.growLeftOnRightHalf();
    }

    @Override
    public void draw(GuiGraphics graphics, ScoreboardView view, HudBox box) {
        SoupPalette.use(theme.palette());
        float x = box.x();
        float y = box.y();
        float width = box.width();
        float opacity = box.opacity();
        float content = content(view);
        int text = Argb.fade(SoupPalette.text(1), opacity);
        if (view.showHeader()) {
            int tint = view.darkenHeader() ? SoupPalette.rectDarker(0.9f) : SoupPalette.rect(0.7f);
            HudKit.panel(graphics, x, y, width, HEADER, 4, 4, 0, 0, tint, opacity);
            HudKit.panel(graphics, x, y + HEADER, width, content, 0, 0, 4, 4, SoupPalette.rect(0.7f), opacity);
            float titleWidth = HudKit.styledWidth(TEXT_SIZE, view.title());
            HudKit.styled(graphics, TEXT_SIZE, view.title(), (int) (x + (width - titleWidth) / 2), y + PADDING + 1.5f, text);
        } else {
            HudKit.panel(graphics, x, y, width, content, 4, 4, 4, 4, SoupPalette.rect(0.7f), opacity);
        }
        float lineY = y + (view.showHeader() ? (int) (HEADER + PADDING) : PADDING);
        float step = (HudKit.cell(TEXT_SIZE) - 2) / 2;
        for (int i = 0; i < view.size(); i++) {
            HudKit.styled(graphics, TEXT_SIZE, view.line(i), x + PADDING, lineY, text);
            lineY += step;
        }
    }
}
