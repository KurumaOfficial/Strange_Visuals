package dev.kuruma.hud.style2;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.LowHpView;
import dev.kuruma.render.hud.LowHpWarning;
import dev.kuruma.render.hud.WarningPlaces;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The low health warning in this style's way, which style 2 does not have (ADR-0115): the client
 * rect 16 high round the game's heart 9 across, beating up to 0.18 larger, and the health at size 7
 * in the warning colour; the edge tint under it, at style 6's places.
 */
final class LowHpRenderer implements HudRenderer<LowHpView> {

    private static final float HEIGHT = 16;
    private static final float PAD = 6;
    private static final float HEART = 9;
    private static final float GAP = 4;
    private static final int SIZE = 7;

    private final Kit kit;

    LowHpRenderer(Kit kit) {
        this.kit = kit;
    }

    @Override
    public void measure(LowHpView view, HudBox box) {
        kit.update();
        var window = Minecraft.getInstance().getWindow();
        float width = PAD + HEART + GAP + kit.width(SIZE, view.health()) + PAD;
        float left = WarningPlaces.lowHpLeft(view, window.getGuiScaledWidth(), width);
        float middle = WarningPlaces.lowHpMiddle(view, window.getGuiScaledHeight(), 1);
        box.size(view.heart() ? width : 0, view.heart() ? HEIGHT : 0);
        box.pin(Math.round(left), Math.round(middle - HEIGHT / 2));
    }

    @Override
    public void draw(GuiGraphics graphics, LowHpView view, HudBox box) {
        view.frame(System.nanoTime());
        float alpha = (box.editing() ? 1 : view.appear()) * box.opacity();
        if (!box.editing()) {
            LowHpWarning.edges(graphics, view, graphics.guiWidth(), graphics.guiHeight());
        }
        if (!view.heart() || alpha < 0.01f) {
            return;
        }
        float x = box.x();
        float y = box.y();
        kit.clientRect(graphics, x, y, box.width(), HEIGHT, alpha);
        float size = HEART * (1 + 0.18f * view.beat());
        float middle = y + HEIGHT / 2;
        LowHpWarning.heart(graphics, x + PAD + (HEART - size) / 2, middle - size / 2, size, alpha);
        kit.text(graphics, SIZE, view.health(), x + PAD + HEART + GAP, middle + 2.5f,
            Kit.fade(LowHpView.color(view.severity()), alpha));
    }
}
