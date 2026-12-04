package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.DirectionView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 9's facing (ADR-0411): the reference's "Direction" as one line of bare text, the side in words in the colour of
 * the HUD text and the degrees after it in white.
 */
final class Style9DirectionRenderer implements HudRenderer<DirectionView> {

    private static final float GAP = 4;

    private final Style9Text text;

    Style9DirectionRenderer(ClientTheme theme) {
        this.text = new Style9Text(theme);
    }

    @Override
    public void measure(DirectionView view, HudBox box) {
        String heading = view.heading();
        float width = Style9Text.width(view.detail()) + (heading.isEmpty() ? 0 : Style9Text.width(heading) + GAP);
        box.size((float) Math.ceil(width), Style9Text.LINE);
    }

    @Override
    public void draw(GuiGraphics graphics, DirectionView view, HudBox box) {
        Style1Palette.use(text.theme());
        float x = box.x();
        String heading = view.heading();
        if (!heading.isEmpty()) {
            Style9Text.draw(graphics, heading, x, box.y(), text.line(System.currentTimeMillis(), 0), box.opacity());
            x += Style9Text.width(heading) + GAP;
        }
        Style9Text.draw(graphics, view.detail(), x, box.y(), Style9Text.VALUE, box.opacity());
    }
}
