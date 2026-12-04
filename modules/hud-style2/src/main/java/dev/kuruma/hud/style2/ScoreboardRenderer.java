package dev.kuruma.hud.style2;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.ScoreboardView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;

/**
 * The reference's scoreboard: vanilla's sidebar - the title centred above, the names on the left
 * and the scores on the right in the vanilla font - with its dark fills swapped for the client rect
 * behind the lines. The title keeps no backing, as in the reference.
 */
final class ScoreboardRenderer implements HudRenderer<ScoreboardView> {

    private static final int LINE = 9;

    private final Kit kit;
    private final dev.kuruma.render.hud.Style5ScoreboardCard card = new dev.kuruma.render.hud.Style5ScoreboardCard();
    private int contentWidth;

    ScoreboardRenderer(Kit kit) {
        this.kit = kit;
    }

    @Override
    public void measure(ScoreboardView view, HudBox box) {
        if (kit.theme().style5CustomScoreboard()) {
            card.measure(view, box, kit.theme());
            return;
        }
        Font font = Minecraft.getInstance().font;
        int separator = font.width(": ");
        int width = view.showHeader() ? font.width(view.title()) : 0;
        for (int i = 0; i < view.size(); i++) {
            int score = font.width(view.score(i));
            width = Math.max(width, font.width(view.line(i)) + (score > 0 ? separator + score : 0));
        }
        contentWidth = width;
        box.size(width + 4, view.size() * LINE + (view.showHeader() ? 10 : 1));
        box.growLeftOnRightHalf();
    }

    @Override
    public void draw(GuiGraphics graphics, ScoreboardView view, HudBox box) {
        if (kit.theme().style5CustomScoreboard()) {
            card.draw(graphics, box, kit.theme());
            return;
        }
        kit.update();
        float opacity = box.opacity();
        int alpha = Math.round(255 * opacity);
        if (alpha < 4) {
            return;
        }
        Font font = Minecraft.getInstance().font;
        int left = Math.round(box.x());
        int top = Math.round(box.y()) + (view.showHeader() ? 10 : 1);
        int right = left + contentWidth + 4;
        int bottom = top + view.size() * LINE;
        kit.clientRect(graphics, left, top - 1, right - left, bottom - top + 1, opacity);
        int white = alpha << 24 | 0xFFFFFF;
        // The title can be left out, or set on a darker band (ADR-0026); the reference's has no backing.
        if (view.showHeader()) {
            if (view.darkenHeader()) {
                kit.darkBand(graphics, left, top - LINE - 1, right - left, LINE, opacity);
            }
            Component title = view.title();
            graphics.drawString(font, title, left + 2 + contentWidth / 2 - font.width(title) / 2, top - LINE, white, false);
        }
        for (int i = 0; i < view.size(); i++) {
            int y = top + i * LINE;
            graphics.drawString(font, view.line(i), left + 2, y, white, false);
            Component score = view.score(i);
            graphics.drawString(font, score, right - font.width(score), y, white, false);
        }
    }
}
