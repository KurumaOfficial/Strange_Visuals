package dev.kuruma.hud.style1;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.TotemBarView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiTexture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Style 6's Totem Bar, in GUI units as the game's own bars: up to ten icons 9 across, 8 apart,
 * ending at the hotbar's right edge 51 above the bottom, raised as the view says; the last as many
 * as are held in a hand are full, the rest empty.
 */
final class Style6TotemBarRenderer implements HudRenderer<TotemBarView> {

    private static final GuiTexture FULL = GuiTexture.classpath("/assets/kuruma/textures/hud/style6/totem.png").pixelated();
    private static final GuiTexture EMPTY = GuiTexture.classpath("/assets/kuruma/textures/hud/style6/totem_empty.png")
        .pixelated();
    private static final int ICON = 9;
    private static final int STEP = 8;

    private static int shown(TotemBarView view, HudBox box) {
        int count = Math.min(view.count(), TotemBarView.MAX);
        return count == 0 && box.editing() ? 1 : count;
    }

    @Override
    public void measure(TotemBarView view, HudBox box) {
        Minecraft minecraft = Minecraft.getInstance();
        int count = shown(view, box);
        int right = minecraft.getWindow().getGuiScaledWidth() / 2 + 91;
        int width = ICON + (count - 1) * STEP;
        box.size(width, ICON);
        box.pin(right - width, minecraft.getWindow().getGuiScaledHeight() - 51 - view.raise());
    }

    @Override
    public void draw(GuiGraphics graphics, TotemBarView view, HudBox box) {
        int count = shown(view, box);
        int full = count - Math.min(view.held(), count);
        int color = Argb.fade(0xFFFFFFFF, box.opacity());
        for (int i = 0; i < count; i++) {
            Draw.sprite(graphics, i >= full ? FULL : EMPTY, box.x() + i * STEP, box.y(), ICON, ICON, color);
        }
    }
}
