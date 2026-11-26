package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.HudView;
import dev.kuruma.render.StyleUnits;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 6's unit for the elements that follow its fixed scale: the renderer measures,
 * pins and draws in units, and this scales the box, the pins and the drawing to GUI units. The
 * factor is read once per measure, and renderers that place themselves read the screen's size in
 * units from here.
 */
final class Style6Unit {

    private final ClientTheme theme;
    private float factor = 1;

    Style6Unit(ClientTheme theme) {
        this.theme = theme;
    }

    /** GUI units per unit, as of the last measure. */
    float factor() {
        return factor;
    }

    /** The screen's width in units. */
    float screenWidth() {
        return Minecraft.getInstance().getWindow().getGuiScaledWidth() / factor;
    }

    /** The screen's height in units. */
    float screenHeight() {
        return Minecraft.getInstance().getWindow().getGuiScaledHeight() / factor;
    }

    /** {@code renderer} drawn in units. */
    <V extends HudView> HudRenderer<V> scaled(HudRenderer<V> renderer) {
        return new Scaled<>(this, renderer);
    }

    private record Scaled<V extends HudView>(Style6Unit unit, HudRenderer<V> renderer) implements HudRenderer<V> {
        @Override
        public void measure(V view, HudBox box) {
            float f = StyleUnits.guiPerUnit(unit.theme.unitScale(), 2, Minecraft.getInstance().getWindow().getGuiScale());
            unit.factor = f;
            renderer.measure(view, box);
            if (f == 1) {
                return;
            }
            box.size(box.width() * f, box.height() * f);
            if (box.pinned()) {
                box.pin(box.pinnedLeft() * f, box.pinnedY() * f);
            } else if (box.pinnedX()) {
                box.pinX(box.pinnedLeft() * f);
            } else if (box.pinnedYOnly()) {
                box.pinY(box.pinnedY() * f);
            }
        }

        @Override
        public void draw(GuiGraphics graphics, V view, HudBox box) {
            float f = unit.factor;
            if (f == 1) {
                renderer.draw(graphics, view, box);
                return;
            }
            float x = box.x();
            float y = box.y();
            float width = box.width();
            float height = box.height();
            box.position(x / f, y / f);
            box.size(width / f, height / f);
            graphics.pose().pushMatrix();
            graphics.pose().scale(f, f);
            try {
                renderer.draw(graphics, view, box);
            } finally {
                graphics.pose().popMatrix();
                box.position(x, y);
                box.size(width, height);
            }
        }
    }
}
