package dev.kuruma.hud.style4;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.KeystrokesView;
import dev.kuruma.api.hud.KeystrokesView.Key;
import dev.kuruma.render.Argb;
import dev.kuruma.render.hud.KeystrokesGrid;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Keystrokes in style 4, in the reference's units: keys 40 across and 4 apart, each a panel of the
 * style (radius 8) with its name at 16; a held key lays the accent over its panel. The mouse buttons
 * carry their clicks per second under the name at 11, the space bar (20 high) a short line. The
 * element's scale multiplies all of it.
 */
final class KeystrokesRenderer implements HudRenderer<KeystrokesView> {

    static final KeystrokesGrid GRID = new KeystrokesGrid(40, 4, 20);
    static final float NAME = 16;
    static final float CPS = 11;

    private final Look look;

    KeystrokesRenderer(Look look) {
        this.look = look;
    }

    @Override
    public void measure(KeystrokesView view, HudBox box) {
        float scale = view.scale();
        Look.size(box, GRID.width() * scale, GRID.height(view) * scale);
    }

    @Override
    public void draw(GuiGraphics graphics, KeystrokesView view, HudBox box) {
        view.frame(System.currentTimeMillis());
        float scale = view.scale();
        int accent = look.accent() | 0xFF000000;
        look.begin(graphics, box);
        graphics.pose().pushMatrix();
        graphics.pose().scale(scale, scale);
        for (Key key : Key.values()) {
            if (!view.shown(key)) {
                continue;
            }
            float x = GRID.x(key);
            float y = GRID.y(view, key);
            float width = GRID.width(key);
            float height = GRID.height(key);
            float pressed = view.pressed(key);
            look.panel(x, y, width, height, 8, 1);
            if (pressed > 0.01f) {
                look.fill(x, y, width, height, 8, Argb.fade(accent, 0.75f * pressed));
            }
            if (key == Key.JUMP) {
                float line = width * 0.4f;
                look.fill(x + (width - line) / 2, y + height / 2 - 1, line, 2, 1, Look.WHITE);
                continue;
            }
            String name = view.label(key);
            boolean cps = key.mouse() && view.showCps();
            float block = cps ? NAME + CPS : NAME;
            float top = y + (height - block) / 2;
            look.text(NAME, name, x + (width - look.width(NAME, name)) / 2, top, Look.WHITE, 1);
            if (cps) {
                String value = KeystrokesGrid.cpsText(view.cps(key));
                look.text(CPS, value, x + (width - look.width(CPS, value)) / 2, top + NAME, Look.WHITE, 0.6f);
            }
        }
        graphics.pose().popMatrix();
        look.end();
    }
}
