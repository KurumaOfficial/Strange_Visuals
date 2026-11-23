package dev.kuruma.gui.strange.beta;

import net.minecraft.client.gui.GuiGraphics;

/** Menu bounds in unscaled GUI units. */
record Panel(int x, int y, int width, int height) {

    int right() {
        return x + width;
    }

    int bottom() {
        return y + height;
    }

    boolean contains(double px, double py) {
        return px >= x && py >= y && px < right() && py < bottom();
    }

    void clip(GuiGraphics graphics) {
        graphics.enableScissor(x, y, right(), bottom());
    }
}
