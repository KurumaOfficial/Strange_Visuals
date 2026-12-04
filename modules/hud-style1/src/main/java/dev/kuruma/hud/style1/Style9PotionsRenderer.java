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
 * Style 9's effects list (ADR-0399): the reference's "Effects", a line of bare text for each effect - its name and level
 * in the colour of the HUD text, the time left in white after it - one under the other, the new line fading in as it
 * appears. A header line, the effect's picture before the name, a bar of the time left under the line, two columns and
 * the colours by whether the effect helps are the player's settings, as in the other layouts. The layout has no card, so
 * the header has no band to darken and the separate-cards arrangement draws as the list.
 */
final class Style9PotionsRenderer implements HudRenderer<PotionsView> {

    private static final String TITLE = "Effects";
    private static final float ICON = 8;
    private static final float GAP = 4;
    private static final int GOOD = 0xFF55FF55;
    private static final int BAD = 0xFFFF5555;

    private final Style9Text text;

    Style9PotionsRenderer(ClientTheme theme) {
        this.text = new Style9Text(theme);
    }

    private static int columns(PotionsView view) {
        return view.arrangement() == PotionsView.Arrangement.COLUMNS ? 2 : 1;
    }

    /** The widest line: the picture, the name and the time. */
    private static float column(PotionsView view) {
        boolean named = view.showNames();
        boolean icons = view.icons().visible();
        float width = 0;
        for (int i = 0; i < view.size(); i++) {
            float line = (icons ? ICON + GAP : 0) + (named ? Style9Text.width(view.label(i)) + GAP : 0)
                + Style9Text.width(view.duration(i));
            width = Math.max(width, line);
        }
        return width;
    }

    @Override
    public void measure(PotionsView view, HudBox box) {
        long now = System.currentTimeMillis();
        int columns = columns(view);
        float width = Math.max(column(view) * columns + (columns - 1) * GAP * 2, view.showHeader() ? Style9Text.width(TITLE) : 0);
        float height = view.showHeader() ? Style9Text.LINE : 0;
        if (columns == 1) {
            for (int i = 0; i < view.size(); i++) {
                height += Style9Text.LINE * view.appear(i, now);
            }
        } else {
            height += (view.size() + 1) / 2 * Style9Text.LINE;
        }
        box.size((float) Math.ceil(Math.max(width, 20)), (float) Math.ceil(Math.max(height, Style9Text.LINE)));
    }

    @Override
    public void draw(GuiGraphics graphics, PotionsView view, HudBox box) {
        Style1Palette.use(text.theme());
        long now = System.currentTimeMillis();
        float opacity = box.opacity();
        float y = box.y();
        if (view.showHeader()) {
            Style9Text.draw(graphics, TITLE, box.x(), y, text.line(now, 0), opacity);
            y += Style9Text.LINE;
        }
        boolean named = view.showNames();
        boolean icons = view.icons().visible();
        int columns = columns(view);
        float columnWidth = column(view) + GAP * 2;
        float top = y;
        for (int i = 0; i < view.size(); i++) {
            float appear = view.appear(i, now);
            float alpha = appear * opacity;
            if (columns > 1) {
                y = top + i / 2 * Style9Text.LINE;
            }
            float x = box.x() + (columns > 1 ? i % 2 * columnWidth : 0);
            float down = y - box.y();
            if (icons) {
                graphics.blitSprite(RenderPipelines.GUI_TEXTURED, Gui.getMobEffectSprite(view.effect(i)), (int) x,
                    (int) (y + 1), (int) ICON, (int) ICON, Argb.fade(0xFFFFFFFF, alpha));
                x += ICON + GAP;
            }
            if (named) {
                int name = view.coloredEffects() ? (view.beneficial(i) ? GOOD : BAD) : text.line(now, down);
                String label = view.label(i);
                Style9Text.draw(graphics, label, x, y, name, alpha);
                x += Style9Text.width(label) + GAP;
            }
            int time = view.ending(i) ? HudKit.mix(Style9Text.VALUE, BAD, HudKit.blink(now, 1000, 8)) : Style9Text.VALUE;
            String duration = view.duration(i);
            Style9Text.draw(graphics, duration, x, y, time, alpha);
            if (view.timeBar().on(false) && view.ticksLeft(i) > 0) {
                float bar = Style9Text.width(duration) * view.durationProgress(i);
                Draw.rect(graphics, x, y + Style9Text.LINE - 1.5f, bar, 1, Argb.fade(text.line(now, down), alpha));
            }
            if (columns == 1) {
                y += Style9Text.LINE * appear;
            }
        }
    }
}
