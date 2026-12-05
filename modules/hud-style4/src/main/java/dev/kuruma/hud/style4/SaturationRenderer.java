package dev.kuruma.hud.style4;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.SaturationView;
import dev.kuruma.render.hud.CachedFormat;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The saturation in style 4's way; the reference has none (ADR-0026). A bar as this style's status
 * bars - a faint panel, a fill in the number's colour with its white outline, its length the
 * saturation out of 20 from the right as the food bar fills - 81 by 4 just above the food: above
 * vanilla's food icons, or above this style's food bar when its bars stand in for them. With the
 * number, the saturation to one decimal (11, in its colour) after the bar's right end.
 */
final class SaturationRenderer implements HudRenderer<SaturationView> {
    /** The number, formatted only when it changes (P-10). */
    private static final CachedFormat NUMBER = new CachedFormat(Locale.ROOT, "%.1f");

    private static final float WIDTH = 81;
    private static final float BAND = 4;
    private static final float SIZE = 11;

    private final Look look;

    SaturationRenderer(Look look) {
        this.look = look;
    }

    private static String number(SaturationView view) {
        return NUMBER.of(view.saturation());
    }

    @Override
    public void measure(SaturationView view, HudBox box) {
        var window = Minecraft.getInstance().getWindow();
        int right = window.getGuiScaledWidth() / 2 + 91;
        float top = view.overStatusBars() ? window.getGuiScaledHeight() - 43 - 1.5f - BAND : window.getGuiScaledHeight() - 39 - 2 - BAND;
        float extra = view.showNumber() ? 3 + look.width(SIZE, number(view)) * Look.scale() : 0;
        box.size(WIDTH + extra, BAND);
        box.pin(right - WIDTH, top);
    }

    @Override
    public void draw(GuiGraphics graphics, SaturationView view, HudBox box) {
        if (!view.showEmpty() && view.saturation() <= 0) {
            return;
        }
        float u = 1 / Look.scale();
        look.beginAt(graphics, box.x(), box.y(), box.opacity());
        if (view.showEmpty()) {
            look.panel(0, 0, WIDTH * u, BAND * u, BAND * u / 2, 0.3f);
        }
        float progress = Math.max(0, Math.min(1, view.saturation() / 20f));
        int color = view.numberColor() | 0xFF000000;
        if (progress > 0.001f) {
            float width = Math.max(WIDTH * u * progress, BAND * u);
            look.fill(WIDTH * u - width, 0, width, BAND * u, BAND * u / 2, color);
            look.outline(WIDTH * u - width, 0, width, BAND * u, BAND * u / 2, 1);
        }
        if (view.showNumber()) {
            look.text(SIZE, number(view), WIDTH * u + 3 * u, Look.centered(SIZE, BAND * u / 2), view.numberColor(), 1);
        }
        look.end();
    }
}
