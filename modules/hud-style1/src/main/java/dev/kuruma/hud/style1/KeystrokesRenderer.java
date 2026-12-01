package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.KeystrokesView;
import dev.kuruma.api.hud.KeystrokesView.Key;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.hud.KeystrokesGrid;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Keystrokes in the card layouts 1, 5, 7 and 9: keys 20 across and 2 apart, each a panel of the cards
 * (radius 4, the panel colour at 0.7) with its name in the regular face at the cards' row size; a held
 * key takes the accent, its name the text colour at full strength. The mouse buttons carry their
 * clicks per second under the name, the space bar (10 high) a short line. The element's scale
 * multiplies all of it.
 */
final class KeystrokesRenderer implements HudRenderer<KeystrokesView> {

    static final KeystrokesGrid GRID = new KeystrokesGrid(20, 2, 10);
    static final float NAME = 14;
    static final float CPS = 10;

    private final ClientTheme theme;

    KeystrokesRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    @Override
    public void measure(KeystrokesView view, HudBox box) {
        float scale = view.scale();
        box.size(GRID.width() * scale, GRID.height(view) * scale);
    }

    @Override
    public void draw(GuiGraphics graphics, KeystrokesView view, HudBox box) {
        view.frame(System.currentTimeMillis());
        float alpha = box.opacity();
        if (alpha < 0.01f) {
            return;
        }
        float scale = view.scale();
        long now = System.currentTimeMillis();
        int accent = HudKit.fade(Style1Palette.accent(theme), now, 0);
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
            int tint = Argb.mix(Style1Palette.rect(0.7f), Argb.fade(accent, 0.85f), pressed);
            HudKit.panel(graphics, x, y, width, height, 4, 4, 4, 4, tint, alpha);
            int text = Argb.fade(Style1Palette.text(0.75f + 0.25f * pressed), alpha);
            if (key == Key.JUMP) {
                float line = width * 0.4f;
                Draw.roundRect(graphics, x + (width - line) / 2, y + height / 2 - 0.5f, line, 1, 0.5f, text);
                continue;
            }
            String name = view.label(key);
            boolean cps = key.mouse() && view.showCps();
            float nameHeight = HudKit.cell(NAME) / 2;
            float cpsHeight = cps ? HudKit.cell(CPS) / 2 : 0;
            float top = y + (height - nameHeight - cpsHeight) / 2;
            HudKit.text(graphics, NAME, name, x + (width - HudKit.width(NAME, name)) / 2, top, text);
            if (cps) {
                String value = KeystrokesGrid.cpsText(view.cps(key));
                HudKit.text(graphics, CPS, value, x + (width - HudKit.width(CPS, value)) / 2, top + nameHeight,
                    Argb.fade(text, 0.6f));
            }
        }
        graphics.pose().popMatrix();
    }
}
