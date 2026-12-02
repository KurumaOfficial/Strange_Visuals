package dev.kuruma.hud.style4;

import dev.kuruma.api.hud.BossBarColorMode;
import dev.kuruma.api.hud.BossBarsView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.hud.BossBarColors;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.BossEvent;

/**
 * Boss bars in style 4's way; the reference has none (ADR-0026). One panel per boss, 300 by 44, 5
 * apart: the name (13, in its own colours) at the left, the share left in grey at the right, and
 * under them the bar as the target HUD's - 10 tall, rounded 4, with its white outline - here in
 * the colour of the game's own bar (the bright top row of its sprite; the setting can give the theme's colour instead, ADR-0355) over a faint panel. While the layout is edited without a boss a sample
 * stands in.
 */
final class BossBarsRenderer implements HudRenderer<BossBarsView> {

    private static final float WIDTH = 300;
    private static final float HEIGHT = 44;
    private static final float GAP = 5;
    private static final float SIZE = 13;
    private static final float BAR = 10;

    private final Look look;
    private int count;
    private boolean preview;

    BossBarsRenderer(Look look) {
        this.look = look;
    }

    @Override
    public void measure(BossBarsView view, HudBox box) {
        preview = view.size() == 0 && box.editing();
        count = preview ? 1 : view.size();
        if (count == 0) {
            box.size(0, 0);
            return;
        }
        Look.size(box, WIDTH, count * HEIGHT + (count - 1) * GAP);
    }

    /**
     * The bar's colour: the bright top row of the game's own bar of that colour, as this layout does by itself (ADR-0355);
     * with the setting at the theme's colour, the accent.
     */
    static int fill(BossBarColorMode mode, BossEvent.BossBarColor color, int accent) {
        return mode.bossColor(true) ? BossBarColors.bright(color) : accent | 0xFF000000;
    }

    @Override
    public void draw(GuiGraphics graphics, BossBarsView view, HudBox box) {
        if (count == 0) {
            return;
        }
        look.begin(graphics, box);
        for (int i = 0; i < count; i++) {
            float y = i * (HEIGHT + GAP);
            Component name = preview ? Component.literal("Boss Bar") : view.name(i);
            float progress = Math.max(0, Math.min(1, preview ? 0.68f : view.progress(i)));
            int color = fill(view.colorMode(), preview ? BossEvent.BossBarColor.PURPLE : view.color(i), look.accent());
            look.panel(0, y, WIDTH, HEIGHT, 8, 1);
            String percent = Math.round(progress * 100) + "%";
            float percentWidth = look.width(SIZE, percent);
            look.text(SIZE, percent, WIDTH - 10 - percentWidth, y + 6, Look.NAME, 1);
            Component shown = name.getString().isBlank() ? Component.literal("Boss") : name;
            float room = WIDTH - 30 - percentWidth;
            if (look.width(SIZE, shown) > room) {
                look.text(SIZE, look.trim(shown.getString(), SIZE, room), 10, y + 6, Look.WHITE, 1);
            } else {
                look.text(SIZE, shown, 10, y + 6, Look.WHITE, 1);
            }
            float barY = y + 26;
            float barWidth = WIDTH - 20;
            look.panel(10, barY, barWidth, BAR, 4, 0.3f);
            if (progress > 0.001f) {
                float fill = Math.max(barWidth * progress, BAR);
                look.fill(10, barY, fill, BAR, 4, color);
                look.outline(10, barY, fill, BAR, 4, 1);
            }
        }
        look.end();
    }
}
