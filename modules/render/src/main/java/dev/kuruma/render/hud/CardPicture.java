package dev.kuruma.render.hud;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

/**
 * A square picture in place of a card's item icon, such as a track's cover art (ADR-0461): the whole texture drawn
 * into {@code size} units, faded with the card. No allocation.
 */
public final class CardPicture {

    private CardPicture() {
    }

    public static void draw(GuiGraphics graphics, Identifier picture, float x, float y, float size, float alpha) {
        int a = Math.round(Math.max(0, Math.min(1, alpha)) * 255);
        if (a == 0) {
            return;
        }
        graphics.pose().pushMatrix();
        graphics.pose().translate(x, y);
        graphics.pose().scale(size / 16f, size / 16f);
        graphics.blit(RenderPipelines.GUI_TEXTURED, picture, 0, 0, 0, 0, 16, 16, 16, 16, a << 24 | 0xFFFFFF);
        graphics.pose().popMatrix();
    }
}
