package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.LowHpView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.hud.LowHpWarning;
import dev.kuruma.render.hud.WarningPlaces;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The low health warning in the card look (ADR-0115), which the reference of these layouts does
 * not have: the layout's panel 18 high, the game's heart 9 across beating up to 0.18 larger, and
 * the health in bold at the reference's size 16 in the warning colour; the edge tint under it, at
 * style 6's places.
 */
final class LowHpRenderer implements HudRenderer<LowHpView> {

    private static final float HEIGHT = 18;
    private static final float PAD = 5;
    private static final float HEART = 9;
    private static final float GAP = 4;
    private static final float SIZE = 16;

    private final ClientTheme theme;

    LowHpRenderer(ClientTheme theme) {
        this.theme = theme;
    }

    private static float textWidth(LowHpView view) {
        return HudKit.boldWidth(SIZE, view.health().toString());
    }

    @Override
    public void measure(LowHpView view, HudBox box) {
        Minecraft minecraft = Minecraft.getInstance();
        float width = PAD + HEART + GAP + textWidth(view) + PAD;
        float left = WarningPlaces.lowHpLeft(view, minecraft.getWindow().getGuiScaledWidth(), width);
        float middle = WarningPlaces.lowHpMiddle(view, minecraft.getWindow().getGuiScaledHeight(), 1);
        box.size(view.heart() ? width : 0, view.heart() ? HEIGHT : 0);
        box.pin(Math.round(left), Math.round(middle - HEIGHT / 2));
    }

    @Override
    public void draw(GuiGraphics graphics, LowHpView view, HudBox box) {
        view.frame(System.nanoTime());
        Style1Palette.use(theme);
        float alpha = (box.editing() ? 1 : view.appear()) * box.opacity();
        if (!box.editing()) {
            LowHpWarning.edges(graphics, view, graphics.guiWidth(), graphics.guiHeight());
        }
        if (!view.heart() || alpha < 0.01f) {
            return;
        }
        float x = box.x();
        float y = box.y();
        HudKit.panel(graphics, x, y, box.width(), HEIGHT, 4, 4, 4, 4, Style1Palette.rect(0.7f), alpha);
        float size = HEART * (1 + 0.18f * view.beat());
        float middle = y + HEIGHT / 2;
        LowHpWarning.heart(graphics, x + PAD + (HEART - size) / 2, middle - size / 2, size, alpha);
        float line = HudKit.cell(SIZE) / 2;
        HudKit.boldText(graphics, SIZE, view.health().toString(), x + PAD + HEART + GAP,
            middle - line / 2 + 3, Argb.fade(LowHpView.color(view.severity()), alpha));
    }
}
