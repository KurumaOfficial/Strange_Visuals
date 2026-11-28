package dev.kuruma.gui.style4;

import dev.kuruma.api.client.Palette;
import dev.kuruma.render.Draw;
import dev.kuruma.render.menu.MenuPaint;

/**
 * Lets the shared activity page paint in this style's units: rectangles and text go through the
 * style's own drawing calls, so the page follows the selected design and the screen's fade.
 */
final class ActivityCanvas extends MenuPaint {

    private static final int TEXT = 0xFFFFFFFF;
    private static final int CONTROL = 0x26FFFFFF;

    private Ui ui;
    private float alpha = 1;

    /** Prepares the canvas for one frame. */
    void begin(Ui ui, float alpha) {
        this.ui = ui;
        this.alpha = alpha;
        graphics(ui.graphics);
    }

    @Override
    public void update(Palette palette, long now) {
        // The colours are the style's own; there is no palette to read.
    }

    @Override
    public int bg() {
        return 0xFF000000;
    }

    @Override
    public int main() {
        return CONTROL;
    }

    @Override
    public int text() {
        return TEXT;
    }

    @Override
    public int accent() {
        return ui.accent(TEXT);
    }

    @Override
    public boolean seeThrough() {
        return true;
    }

    @Override
    public int control() {
        return CONTROL;
    }

    @Override
    public int cardBorder() {
        return 0x33FFFFFF;
    }

    @Override
    public void rect(float x, float y, float width, float height, float radius, int color) {
        ui.fill(x, y, width, height, radius, color, alpha);
    }

    @Override
    public void border(float x, float y, float width, float height, float radius, float thickness, int color) {
        // Style 4 draws its borders inside the panel look; the page asks for none of its own.
    }

    @Override
    public void icon(String id, float x, float y, float width, float height, int color) {
        // The page draws no widget glyphs.
    }

    @Override
    public void line(float x1, float y1, float x2, float y2, float width, int color) {
        Draw.line(graphics, x1, y1, x2, y2, width, color);
    }

    @Override
    public void text(float size, String value, float x, float y, int color) {
        ui.text(size, value, x, y - ascent(size), color, alpha);
    }

    @Override
    public float measure(float size, String value) {
        return ui.width(size, value);
    }
}
