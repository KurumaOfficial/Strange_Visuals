package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.LowHpView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import dev.kuruma.render.SurfaceLook;
import dev.kuruma.render.hud.LowHpWarning;
import dev.kuruma.render.hud.WarningPlaces;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 6's Low HP, in its unit: the game's full heart 14 across, growing by up to 0.18 on the
 * beat, then 6 further the health in the medium face at 14, in the warning colour over a black
 * shadow one unit down and right at 0.65; above the hotbar, under the crosshair (34 below the
 * centre) or at the bottom right (14 in, 7 above the edge's 14). The edge tint lies under it.
 */
final class Style6LowHpRenderer implements HudRenderer<LowHpView> {

    private static final float HEART_SIZE = 14;
    private static final float GAP = 6;
    private static final float TEXT = 14;

    private final ClientTheme theme;
    private final Style6Unit unit;
    private float left;
    private float middle;

    Style6LowHpRenderer(ClientTheme theme, Style6Unit unit) {
        this.theme = theme;
        this.unit = unit;
    }

    private FontFamily font() {
        return SurfaceLook.resolve(theme.hudDesign(), SurfaceLook.STYLE6).font(FontFamily.INTER_MEDIUM);
    }

    @Override
    public void measure(LowHpView view, HudBox box) {
        float width = HEART_SIZE + GAP + Fonts.width(font(), TEXT, view.health());
        float screenWidth = unit.screenWidth();
        float screenHeight = unit.screenHeight();
        left = WarningPlaces.lowHpLeft(view, screenWidth, width);
        middle = WarningPlaces.lowHpMiddle(view, screenHeight, unit.factor());
        box.size(view.heart() ? width : 0, view.heart() ? HEART_SIZE : 0);
        box.pin(left, middle - HEART_SIZE / 2);
    }

    @Override
    public void draw(GuiGraphics graphics, LowHpView view, HudBox box) {
        view.frame(System.nanoTime());
        float alpha = box.editing() ? Math.max(view.appear(), 1) : view.appear();
        alpha *= box.opacity();
        if (!box.editing()) {
            LowHpWarning.edges(graphics, view, unit.screenWidth(), unit.screenHeight());
        }
        if (!view.heart() || alpha < 0.01f) {
            return;
        }
        float size = HEART_SIZE * (1 + 0.18f * view.beat());
        LowHpWarning.heart(graphics, left + (HEART_SIZE - size) / 2, middle - size / 2, size, alpha);
        FontFamily font = font();
        float x = left + HEART_SIZE + GAP;
        float y = middle - Fonts.inkHeight(font, TEXT, '0') / 2 - Fonts.inkTop(font, TEXT, '0');
        dev.kuruma.render.Draw.text(graphics, font, TEXT, view.health(), x + 1, y + 1, Argb.fade(0xFF000000, alpha * 0.65f));
        dev.kuruma.render.Draw.text(graphics, font, TEXT, view.health(), x, y,
            Argb.fade(LowHpView.color(view.severity()), alpha));
    }
}
