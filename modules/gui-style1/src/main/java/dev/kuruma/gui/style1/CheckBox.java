package dev.kuruma.gui.style1;

import dev.kuruma.render.GuiTexture;

/** The reference's 8-unit check box: an accent square with a tick that grows in. */
final class CheckBox {

    static final float SIZE = 8;
    private static final GuiTexture TICK = GuiTexture.classpath("/assets/kuruma/textures/gui/check.png");

    private final Motion fill = Motion.decelerate(300, 255);
    private final Motion tick = Motion.decelerate(200, 8);

    CheckBox(boolean state) {
        if (!state) {
            fill.direction(false);
            tick.direction(false);
        }
    }

    void render(Ui ui, float x, float y, boolean state, float alpha) {
        fill.direction(state);
        tick.direction(state);
        int opacity = (int) fill.value();
        int fillColor = state ? ui.accent : Style1Colors.guiRect(1);
        int outline = state ? ui.accent : Style1Colors.outline();
        ui.box(x, y, SIZE, SIZE, 1.5f, 2, 0.5f, Style1Colors.alpha(Style1Colors.opacity(fillColor, opacity), alpha),
            Style1Colors.alpha(outline, alpha));
        float scale = tick.value() / 8.0f;
        if (scale > 0) {
            ui.pushScale(x + 4, y + 4, scale);
            ui.sprite(TICK, x + 2, y + 2, 4, 4, Style1Colors.alpha(Style1Colors.opacity(0xFFFFFFFF, opacity), alpha));
            ui.pop();
        }
    }

    static boolean hit(double mouseX, double mouseY, float x, float y) {
        return Ui.inside(mouseX, mouseY, x, y, SIZE, SIZE);
    }
}
