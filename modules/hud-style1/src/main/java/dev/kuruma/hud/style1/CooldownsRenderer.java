package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.CooldownsView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.IntTexts;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's CoolDowns: per item its icon at half size, a separator, its name and the time
 * left, which flashes green in the last five seconds.
 */
final class CooldownsRenderer implements HudRenderer<CooldownsView> {

    private static final GuiTexture ICON = GuiTexture.classpath("/assets/kuruma/textures/hud/clock.png");
    private static final float LINE = 11;
    private static final float LINE_SIZE = 13;
    private static final int READY = 0xFF55FF55;

    private final ClientTheme theme;

    CooldownsRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    /** The times of the rows, each made once (P-10). */
    private static final IntTexts TIMES = new IntTexts(3600, CooldownsRenderer::format);

    private static String time(int seconds) {
        return TIMES.of(seconds);
    }

    private static String format(int seconds) {
        return seconds / 60 + ":" + String.format("%02d", seconds % 60);
    }

    @Override
    public void measure(CooldownsView view, HudBox box) {
        long now = System.currentTimeMillis();
        boolean named = view.showNames();
        float width = named ? 80 : 52;
        float height = view.showHeader() ? 23 : 7;
        for (int i = 0; i < view.size(); i++) {
            float name = named
                ? dev.kuruma.render.Fonts.width(FontFamily.INTER, LINE_SIZE / 2, view.name(i).getVisualOrderText()) : 0;
            width = Math.max(width, (int) (name + HudKit.width(LINE_SIZE, time(view.secondsLeft(i)))) + 30);
            height += (int) (LINE * view.appear(i, now));
        }
        box.size(width, height);
    }

    @Override
    public void draw(GuiGraphics graphics, CooldownsView view, HudBox box) {
        Style1Palette.use(theme);
        long now = System.currentTimeMillis();
        float x = box.x();
        float width = box.width();
        float opacity = box.opacity();
        float lineY = HudKit.headerPanel(graphics, x, box.y(), width, box.height(), view.showHeader(),
            view.darkenHeader(), "CoolDowns", ICON, view.icons(), theme, opacity, now);
        int separator = Argb.fade(Style1Palette.outline(1, 0.5f), opacity);
        float centerX = x + width / 2;
        for (int i = 0; i < view.size(); i++) {
            float appear = view.appear(i, now);
            graphics.pose().pushMatrix();
            graphics.pose().translate(centerX, lineY);
            graphics.pose().scale(1, appear);
            graphics.pose().translate(-centerX, -lineY);
            HudKit.item(graphics, view.stack(i), x + 4, lineY - 3, 0.5f, false);
            Draw.rect(graphics, x + 15, lineY - 1, 0.5f, 6, separator);
            int text = Argb.fade(Style1Palette.text(1), opacity);
            if (view.showNames()) {
                Draw.text(graphics, FontFamily.INTER, LINE_SIZE / 2, view.name(i).getVisualOrderText(), x + 18, lineY + 1 - 3, text);
            }
            int seconds = view.secondsLeft(i);
            int timeColor = seconds <= 5 ? HudKit.mix(Style1Palette.text(1), READY, HudKit.blink(now, 1000, 8)) : Style1Palette.text(1);
            String time = time(seconds);
            HudKit.text(graphics, LINE_SIZE, time, x + width - 5 - HudKit.width(LINE_SIZE, time), lineY + 1,
                Argb.fade(timeColor, opacity));
            if (view.timeBar().on(false)) {
                Draw.roundRect(graphics, x + 5, lineY + 8, width - 10, 1, 0.5f, Argb.fade(Style1Palette.text(0.15f), opacity));
                float filled = (width - 10) * Math.clamp(view.progress(i), 0, 1);
                if (filled > 0.5f) {
                    Draw.roundRect(graphics, x + 5, lineY + 8, filled, 1, 0.5f,
                        Argb.fade(Style1Palette.accent(theme, 0), opacity));
                }
            }
            graphics.pose().popMatrix();
            lineY += (int) (LINE * appear);
        }
    }
}
