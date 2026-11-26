package dev.kuruma.render.hud;

import dev.kuruma.api.hud.LowHpView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

/**
 * The parts of the low health warning every HUD style shares: the edge tint and the game's heart.
 * The tint is bands 0.3 of the screen's height from the top and the bottom and 0.2 of its width
 * from the sides, fading inwards from the warning colour with its green and blue cut to a third, at
 * most 90 of 255; brighter on the beat and the lower the health.
 */
public final class LowHpWarning {

    private static final Identifier HEART = Identifier.withDefaultNamespace("hud/heart/full");

    private static final int MAX_ALPHA = 90;

    private LowHpWarning() {
    }

    /** Draws the tint over a screen {@code width} by {@code height} in the pose's units. */
    public static void edges(GuiGraphics graphics, LowHpView view, float width, float height) {
        if (!view.edges()) {
            return;
        }
        float severity = view.severity();
        float strength = view.appear() * view.edgeStrength() * (0.35f + 0.65f * view.beat()) * (0.55f + 0.45f * severity);
        int alpha = (int) (Math.clamp(strength, 0, 1) * MAX_ALPHA);
        if (alpha <= 1) {
            return;
        }
        int color = LowHpView.color(severity);
        int edge = alpha << 24 | (color >> 16 & 0xFF) << 16 | (color >> 8 & 0xFF) / 3 << 8 | (color & 0xFF) / 3;
        int clear = edge & 0x00FFFFFF;
        float band = height * 0.3f;
        float side = width * 0.2f;
        Draw.gradientRect(graphics, 0, 0, width, band, 0, edge, edge, clear, clear);
        Draw.gradientRect(graphics, 0, height - band, width, band, 0, clear, clear, edge, edge);
        Draw.gradientRect(graphics, 0, 0, side, height, 0, edge, clear, clear, edge);
        Draw.gradientRect(graphics, width - side, 0, side, height, 0, clear, edge, edge, clear);
    }

    /** The game's full heart, {@code size} across at a fractional place, its pixel art kept sharp. */
    public static void heart(GuiGraphics graphics, float x, float y, float size, float alpha) {
        graphics.pose().pushMatrix();
        graphics.pose().translate(x, y);
        graphics.pose().scale(size / 9, size / 9);
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, HEART, 0, 0, 9, 9, Argb.fade(0xFFFFFFFF, alpha));
        graphics.pose().popMatrix();
    }
}
