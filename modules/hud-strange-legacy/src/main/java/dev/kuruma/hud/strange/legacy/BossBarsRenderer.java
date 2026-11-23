package dev.kuruma.hud.strange.legacy;

import dev.kuruma.api.hud.BossBarsView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's boss bar card: the boss's name, the percentage at the right, and a bar in the
 * theme's main colour over its background colour. One card per boss, 4 units apart; while the
 * layout is edited and there is no boss, the reference's sample stands in.
 *
 * <p>Strange Visuals 1.6.0 has this card but never draws it, leaving the vanilla bars on screen; it
 * is the card its HUD was built with, so this style draws it.
 */
final class BossBarsRenderer implements HudRenderer<BossBarsView> {

    private static final float WIDTH = 178;
    private static final float HEIGHT = 28;
    private static final float GAP = 4;
    private static final int SIZE = 6;

    private final Kit kit;
    private int count;
    private boolean preview;

    BossBarsRenderer(Kit kit) {
        this.kit = kit;
    }

    @Override
    public void measure(BossBarsView view, HudBox box) {
        preview = view.size() == 0 && box.editing();
        count = preview ? 1 : view.size();
        box.size(WIDTH, count == 0 ? 0 : count * HEIGHT + (count - 1) * GAP);
    }

    @Override
    public void draw(GuiGraphics graphics, BossBarsView view, HudBox box) {
        kit.update();
        float opacity = box.opacity();
        for (int i = 0; i < count; i++) {
            String name = preview ? "Boss Bar" : view.name(i).getString();
            float progress = preview ? 0.68f : view.progress(i);
            card(graphics, box.x(), box.y() + i * (HEIGHT + GAP), name.isBlank() ? "Boss" : name, progress, opacity);
        }
    }

    private void card(GuiGraphics graphics, float x, float y, String name, float progress, float opacity) {
        progress = Math.max(0, Math.min(1, progress));
        kit.clientRect(graphics, x, y, WIDTH, HEIGHT, opacity);
        kit.text(graphics, SIZE, kit.trim(name, WIDTH - 62, SIZE), x + 8, y + 9, kit.text(225, opacity));
        String percent = Math.round(progress * 100) + "%";
        kit.text(graphics, SIZE, percent, x + WIDTH - 8 - kit.width(SIZE, percent), y + 9, kit.text(165, opacity));
        float barWidth = WIDTH - 16;
        Kit.round(graphics, x + 8, y + 18, barWidth, 6, 2, kit.background(210, opacity));
        if (progress > 0) {
            Kit.round(graphics, x + 8, y + 18, barWidth * progress, 6, 2, kit.main(225, opacity));
        }
    }
}
