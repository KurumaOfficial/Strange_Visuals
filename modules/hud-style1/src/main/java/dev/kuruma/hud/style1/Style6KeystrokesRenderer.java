package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.KeystrokesView;
import dev.kuruma.api.hud.KeystrokesView.Key;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.HudBlur;
import dev.kuruma.render.hud.KeystrokesGrid;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 6's Keystrokes, in its unit: keys 24 across and 3 apart, each a small card of the HUD cards'
 * colours (radius 6, darkening towards the top) with a hairline of white at 10/255 inside its edge and
 * the key's name in the medium face at 8.5; a held key fills with the accent and its name turns white.
 * The mouse buttons carry their clicks per second under the name in the regular face at 6; the space
 * bar, 12 high, a short line in place of a name. The element's scale multiplies all of it. The
 * reference's look of the keys is in code its snapshot lacks; this follows its HUD cards.
 */
final class Style6KeystrokesRenderer implements HudRenderer<KeystrokesView> {

    static final KeystrokesGrid GRID = new KeystrokesGrid(24, 3, 12);
    static final float RADIUS = 6;
    static final float NAME = 8.5f;
    static final float CPS = 6;
    static final int HAIRLINE = 0x0AFFFFFF;

    private final Style6Card card;

    Style6KeystrokesRenderer(ClientTheme theme) {
        this.card = new Style6Card(theme);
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
        card.use(alpha);
        float scale = view.scale();
        graphics.pose().pushMatrix();
        graphics.pose().translate(box.x(), box.y());
        graphics.pose().scale(scale, scale);
        // The keys are close together: the blur is made for the grid as one region, each key then cuts its own layer from it.
        boolean blur = view.style6Blur() && HudBlur.region(graphics, 0, 0, GRID.width(), GRID.height(view), alpha);
        for (Key key : Key.values()) {
            if (view.shown(key)) {
                key(graphics, view, key, alpha, blur);
            }
        }
        graphics.pose().popMatrix();
    }

    private void key(GuiGraphics graphics, KeystrokesView view, Key key, float alpha, boolean blur) {
        float x = GRID.x(key);
        float y = GRID.y(view, key);
        float width = GRID.width(key);
        float height = GRID.height(key);
        float pressed = view.pressed(key);
        int top = Argb.mix(card.top, card.accentTop, pressed);
        int bottom = Argb.mix(card.bottom, card.accentTop, pressed);
        if (blur && HudBlur.layer(graphics, x, y, width, height, RADIUS, alpha)) {
            // A held key fills with the accent, which shows no blur through.
            float fill = HudBlur.FILL + (1 - HudBlur.FILL) * pressed;
            top = Argb.fade(top, fill);
            bottom = Argb.fade(bottom, fill);
        }
        Draw.gradientRect(graphics, x, y, width, height, RADIUS, top, top, bottom, bottom);
        Draw.outline(graphics, x, y, width, height, RADIUS, 0.5f, Argb.fade(HAIRLINE, alpha));
        int text = Argb.mix(card.text, card.title, pressed);
        if (key == Key.JUMP) {
            float line = width * 0.4f;
            Draw.roundRect(graphics, x + (width - line) / 2, y + height / 2 - 0.75f, line, 1.5f, 0.75f, text);
            return;
        }
        String name = view.label(key);
        boolean cps = key.mouse() && view.showCps();
        float nameHeight = Fonts.lineHeight(card.medium, NAME);
        float cpsHeight = cps ? Fonts.lineHeight(card.regular, CPS) : 0;
        float top0 = y + (height - nameHeight - cpsHeight) / 2;
        Draw.text(graphics, card.medium, NAME, name, x + (width - Fonts.width(card.medium, NAME, name)) / 2, top0, text);
        if (cps) {
            String value = KeystrokesGrid.cpsText(view.cps(key));
            Draw.text(graphics, card.regular, CPS, value, x + (width - Fonts.width(card.regular, CPS, value)) / 2,
                top0 + nameHeight, Argb.fade(text, 0.6f));
        }
    }
}
