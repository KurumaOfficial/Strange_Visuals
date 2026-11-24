package dev.kuruma.render;

import dev.kuruma.api.hud.CrossHairView;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The sixth style's cross (ADR-0100): four arms round the centre, an optional 2x2 dot, each with a
 * black rim half a unit wide drawn first. Its unit is two framebuffer pixels whatever the GUI scale;
 * the arms spread by up to eight units while the attack recharges, and turn red over a living
 * entity.
 */
final class PlainCrossHair {

    /** Width of the black rim, in the style's units. */
    static final float RIM = 0.5f;
    /** Side of the centre dot. */
    static final float DOT = 2.0f;
    /** Furthest the arms spread with the attack fully spent. */
    static final float SPREAD = 8.0f;
    /** Colour over a living entity. */
    static final int TARGET = 0xFFFF4040;
    private static final int BLACK = 0xFF000000;

    private PlainCrossHair() {
    }

    /** The gap from the centre: the setting, plus the spread while recharging when dynamic. */
    static float gap(CrossHairView.PlainCross cross, float attackStrength) {
        return cross.dynamic() ? cross.gap() + SPREAD * (1.0f - attackStrength) : cross.gap();
    }

    /**
     * Draws the cross round ({@code cx}, {@code cy}), in GUI units.
     *
     * @param unit GUI units in one of the style's units: two framebuffer pixels over the GUI scale
     */
    static void draw(GuiGraphics graphics, CrossHairView view, float cx, float cy, float unit) {
        CrossHairView.PlainCross cross = view.plainCross();
        int color = cross.targetColor() && view.overLivingEntity() ? TARGET : cross.color();
        float gap = gap(cross, view.attackStrength());
        float length = cross.length();
        float thickness = cross.thickness();
        if (cross.outline()) {
            arms(graphics, cx, cy, unit, gap - RIM, length + RIM * 2, thickness + RIM * 2, BLACK);
            if (cross.dot()) {
                square(graphics, cx, cy, unit, DOT + RIM * 2, BLACK);
            }
        }
        arms(graphics, cx, cy, unit, gap, length, thickness, color);
        if (cross.dot()) {
            square(graphics, cx, cy, unit, DOT, color);
        }
    }

    /** Right, left, top and bottom arms: {@code along} long, {@code across} thick, from {@code gap}. */
    private static void arms(GuiGraphics graphics, float cx, float cy, float unit, float gap, float along, float across,
                             int color) {
        // The rim's arms start half a unit closer and are a unit longer, as the reference draws them.
        Draw.rect(graphics, cx + gap * unit, cy - across / 2 * unit, along * unit, across * unit, color);
        Draw.rect(graphics, cx - (gap + along) * unit, cy - across / 2 * unit, along * unit, across * unit, color);
        Draw.rect(graphics, cx - across / 2 * unit, cy - (gap + along) * unit, across * unit, along * unit, color);
        Draw.rect(graphics, cx - across / 2 * unit, cy + gap * unit, across * unit, along * unit, color);
    }

    private static void square(GuiGraphics graphics, float cx, float cy, float unit, float side, int color) {
        Draw.rect(graphics, cx - side / 2 * unit, cy - side / 2 * unit, side * unit, side * unit, color);
    }
}
