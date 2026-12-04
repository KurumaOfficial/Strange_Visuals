package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.MetricsView;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 9's readings list (ADR-0399): the reference's "Metrics" as bare text, a line to a reading - its name in the
 * colour of the HUD text, the value after it in white, or in the reading's own warning colour when it has one. Its right
 * edge stays where the player left it.
 */
final class Style9MetricsRenderer implements HudRenderer<MetricsView> {

    private static final float GAP = 4;
    /** What an empty list measures while the HUD is edited, so it can still be grabbed. */
    private static final float EMPTY_WIDTH = 60;

    private final Style9Text text;

    Style9MetricsRenderer(ClientTheme theme) {
        this.text = new Style9Text(theme);
    }

    @Override
    public void measure(MetricsView view, HudBox box) {
        float width = 0;
        for (int i = 0; i < view.size(); i++) {
            width = Math.max(width, Style9Text.width(view.label(i)) + GAP + Style9Text.width(view.value(i)));
        }
        box.size((float) Math.ceil(view.size() == 0 ? EMPTY_WIDTH : width), Math.max(view.size(), 1) * Style9Text.LINE);
        box.growLeftOnRightHalf();
        box.fitHorizontally();
    }

    @Override
    public void draw(GuiGraphics graphics, MetricsView view, HudBox box) {
        Style1Palette.use(text.theme());
        long now = System.currentTimeMillis();
        float y = box.y();
        for (int i = 0; i < view.size(); i++) {
            String label = view.label(i);
            Style9Text.draw(graphics, label, box.x(), y, text.line(now, y - box.y()), box.opacity());
            int tint = view.tint(i);
            Style9Text.draw(graphics, view.value(i), box.x() + Style9Text.width(label) + GAP, y,
                tint == 0 ? Style9Text.VALUE : tint | 0xFF000000, box.opacity());
            y += Style9Text.LINE;
        }
    }
}
