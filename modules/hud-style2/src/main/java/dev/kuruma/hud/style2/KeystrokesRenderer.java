package dev.kuruma.hud.style2;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.KeystrokesView;
import dev.kuruma.api.hud.KeystrokesView.Key;
import dev.kuruma.render.Argb;
import dev.kuruma.render.hud.KeystrokesGrid;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Keystrokes in layouts 2 and 8: keys 20 across and 2 apart, each a rounded box of the background
 * colour (radius 4) with its name in the design font at 7; a held key takes the accent and its name
 * full white text. The mouse buttons carry their clicks per second under the name at 5, the space bar
 * (10 high) a short line. The element's scale multiplies all of it.
 */
final class KeystrokesRenderer implements HudRenderer<KeystrokesView> {

    static final KeystrokesGrid GRID = new KeystrokesGrid(20, 2, 10);
    static final int NAME = 7;
    static final int CPS = 5;

    private final Kit kit;

    KeystrokesRenderer(Kit kit) {
        this.kit = kit;
    }

    @Override
    public void measure(KeystrokesView view, HudBox box) {
        float scale = view.scale();
        box.size(GRID.width() * scale, GRID.height(view) * scale);
    }

    @Override
    public void draw(GuiGraphics graphics, KeystrokesView view, HudBox box) {
        view.frame(System.currentTimeMillis());
        float opacity = box.opacity();
        if (opacity < 0.01f) {
            return;
        }
        float scale = view.scale();
        int accent = Kit.with(kit.accent(), 220, opacity);
        graphics.pose().pushMatrix();
        graphics.pose().translate(box.x(), box.y());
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
            Kit.round(graphics, x, y, width, height, 4, Argb.mix(kit.background(opacity), accent, pressed));
            int text = kit.text(Math.round(190 + 65 * pressed), opacity);
            if (key == Key.JUMP) {
                float line = width * 0.4f;
                Kit.round(graphics, x + (width - line) / 2, y + height / 2 - 0.5f, line, 1, 0.5f, text);
                continue;
            }
            String name = view.label(key);
            boolean cps = key.mouse() && view.showCps();
            float baseline = cps ? y + height / 2 : y + height / 2 + NAME * 0.35f;
            kit.text(graphics, NAME, name, x + (width - kit.width(NAME, name)) / 2, baseline, text);
            if (cps) {
                String value = KeystrokesGrid.cpsText(view.cps(key));
                kit.text(graphics, CPS, value, x + (width - kit.width(CPS, value)) / 2, baseline + CPS + 1,
                    Argb.fade(text, 0.6f));
            }
        }
        graphics.pose().popMatrix();
    }
}
