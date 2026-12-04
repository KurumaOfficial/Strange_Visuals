package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.IndicatorView;
import dev.kuruma.render.Draw;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 9's effect timers (ADR-0437): the reference's "Indicator" as lines of bare text - the effect's name in the colour
 * of the HUD text, the time left in white after it - one under the other, each with a thin bar of what remains under the
 * line, in the effect's own colour (the reference's progress-bar rendering). No panel.
 */
final class Style9IndicatorRenderer implements HudRenderer<IndicatorView> {

    private static final float GAP = 4;
    private static final float BAR_HEIGHT = 1;
    private static final float MIN_WIDTH = 40;

    private final Style9Text text;

    Style9IndicatorRenderer(ClientTheme theme) {
        this.text = new Style9Text(theme);
    }

    @Override
    public void measure(IndicatorView view, HudBox box) {
        float width = MIN_WIDTH;
        for (int i = 0; i < view.size(); i++) {
            width = Math.max(width, Style9Text.width(view.label(i)) + GAP + Style9Text.width(view.value(i)));
        }
        box.size((float) Math.ceil(width), Math.max(view.size(), 1) * Style9Text.LINE);
        box.growLeftOnRightHalf();
        box.fitHorizontally();
    }

    @Override
    public void draw(GuiGraphics graphics, IndicatorView view, HudBox box) {
        Style1Palette.use(text.theme());
        long now = System.currentTimeMillis();
        float opacity = box.opacity();
        float y = box.y();
        for (int i = 0; i < view.size(); i++) {
            String label = view.label(i);
            Style9Text.draw(graphics, label, box.x(), y, text.line(now, y - box.y()), opacity);
            Style9Text.draw(graphics, view.value(i), box.x() + Style9Text.width(label) + GAP, y, Style9Text.VALUE, opacity);
            Draw.rect(graphics, box.x(), y + Style9Text.LINE - BAR_HEIGHT - 0.5f, box.width() * view.progress(i), BAR_HEIGHT,
                dev.kuruma.render.Argb.fade(view.tint(i), opacity));
            y += Style9Text.LINE;
        }
    }
}
