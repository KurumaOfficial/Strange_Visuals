package dev.kuruma.hud.style4;

import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.hud.ItemDecorator;
import dev.kuruma.api.hud.ItemOverlayView;
import dev.kuruma.render.Draw;
import java.util.Locale;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/**
 * Item decorations in style 4's way; the reference has none (ADR-0026). The durability is a fill
 * in the accent, or in the chosen colours (flowing or still), over black where its shadow is on;
 * the count is in style 4's text (white, or the chosen colour, with an "x" where asked) or the
 * game's; the cooldown is a veil shrinking downwards or a ring, in the accent or the chosen colour
 * at the chosen opacity, its fraction written in style 4's text where asked.
 */
final class Style4ItemDecorator implements ItemDecorator {

    private static final float COUNT = 9;
    private static final float NUMBER = 8;

    private final Look look;

    Style4ItemDecorator(Look look) {
        this.look = look;
    }

    @Override
    public boolean bar(GuiGraphics graphics, ItemOverlayView view, ItemStack stack, int x, int y) {
        if (!view.customBar() || !stack.isBarVisible()) {
            return false;
        }
        float width = 13;
        float height = 2;
        float barX = x + 2;
        float barY = y + 13;
        if (view.barShadow()) {
            Draw.rect(graphics, barX, barY, width, height, 0xFF000000);
        }
        int color;
        int[] colors = view.barColors();
        if (colors.length == 0) {
            look.prepare();
            color = look.accent() | 0xFF000000;
        } else if (view.barColorFlow() == ItemOverlayView.ColorFlow.WAVE) {
            color = ColorCycles.wave(colors, System.currentTimeMillis()) | 0xFF000000;
        } else {
            color = colors[0] | 0xFF000000;
        }
        Draw.rect(graphics, barX, barY, Math.max(1, stack.getBarWidth()), height / (view.barShadow() ? 2 : 1), color);
        return true;
    }

    @Override
    public boolean count(GuiGraphics graphics, ItemOverlayView view, Font font, ItemStack stack, int x, int y, String text) {
        if (!view.customCount() || stack.getCount() == 1 && text == null) {
            return false;
        }
        String shown = text == null ? String.valueOf(stack.getCount()) : text;
        if (view.countPrefix() && text == null) {
            shown = "x" + shown;
        }
        int color = view.countColor() != 0 ? view.countColor() : Look.WHITE;
        if (view.countFont()) {
            look.prepare();
            look.beginAt(graphics, x + 17, y + 17, 1);
            look.text(COUNT, shown, -look.width(COUNT, shown), -COUNT - 1, color, 1);
            look.end();
        } else {
            graphics.drawString(font, shown, x + 17 - font.width(shown), y + 9, color, true);
        }
        return true;
    }

    @Override
    public boolean cooldown(GuiGraphics graphics, ItemOverlayView view, ItemStack stack, int x, int y, float progress) {
        if (!view.customCooldown() || progress <= 0) {
            return false;
        }
        look.prepare();
        int base = view.cooldownColorMode() == ItemOverlayView.ColorMode.CUSTOM ? view.cooldownColor() : look.accent();
        int color = base & 0x00FFFFFF | Math.round(Math.clamp(view.cooldownAlpha(), 0, 1) * 255) << 24;
        if (progress >= 0.01f) {
            if (view.cooldownStyle() == ItemOverlayView.CooldownStyle.RING) {
                Draw.progressArc(graphics, x + 8, y + 8, 10 * 0.54f, 10 * 0.79f, progress, color, color);
            } else {
                float height = 16 * progress;
                Draw.roundRect(graphics, x, y + 16 - height, 16, height, Math.min(2, height / 2), color);
            }
        }
        if (view.cooldownNumber()) {
            String number = String.format(Locale.ROOT, "%.1f", progress);
            look.beginAt(graphics, x + 8, y + 8, 1);
            look.text(NUMBER, number, -look.width(NUMBER, number) / 2, Look.centered(NUMBER, 0), Look.WHITE, 1);
            look.end();
        }
        return true;
    }
}
