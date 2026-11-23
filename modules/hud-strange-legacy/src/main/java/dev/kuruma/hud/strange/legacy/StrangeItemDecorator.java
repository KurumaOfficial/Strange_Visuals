package dev.kuruma.hud.strange.legacy;

import dev.kuruma.api.anim.ColorCycles;
import dev.kuruma.api.hud.ItemDecorator;
import dev.kuruma.api.hud.ItemOverlayView;
import dev.kuruma.render.Draw;
import java.util.Locale;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/**
 * The item overlay in this style, which Strange Visuals did not have (ADR-0026): the durability line
 * a rounded bar in the accent (or the custom colours) over a dark rounded track, the count in the
 * style's font with an "x" where chosen, and the cooldown a rounded veil shrinking downwards or a
 * ring, its fraction written in the style's font.
 */
final class StrangeItemDecorator implements ItemDecorator {

    private static final int COUNT_SIZE = 7;
    private static final int NUMBER_SIZE = 6;

    private final Kit kit;

    StrangeItemDecorator(Kit kit) {
        this.kit = kit;
    }

    @Override
    public boolean bar(GuiGraphics graphics, ItemOverlayView view, ItemStack stack, int x, int y) {
        if (!view.customBar() || !stack.isBarVisible()) {
            return false;
        }
        int[] colors = view.barColors();
        int color;
        if (colors.length == 0) {
            kit.update();
            color = kit.accent() | 0xFF000000;
        } else if (view.barColorFlow() == ItemOverlayView.ColorFlow.WAVE) {
            color = ColorCycles.wave(colors, System.currentTimeMillis()) | 0xFF000000;
        } else {
            color = colors[0] | 0xFF000000;
        }
        float barX = x + 2;
        float barY = y + 13;
        if (view.barShadow()) {
            Kit.round(graphics, barX, barY, 13, 2, 1, 0xC0000000);
        }
        Kit.round(graphics, barX, barY, Math.max(1, stack.getBarWidth()), 1.5f, 0.75f, color);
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
        kit.update();
        int color = view.countColor() != 0 ? view.countColor() : kit.text(255, 1);
        if (view.countFont()) {
            float width = kit.width(COUNT_SIZE, shown);
            kit.text(graphics, COUNT_SIZE, shown, x + 17 - width, y + 16.5f, color);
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
        kit.update();
        int base = view.cooldownColorMode() == ItemOverlayView.ColorMode.CUSTOM ? view.cooldownColor() : kit.accent();
        int color = base & 0x00FFFFFF | Math.round(Math.clamp(view.cooldownAlpha(), 0, 1) * 255) << 24;
        if (progress >= 0.01f) {
            if (view.cooldownStyle() == ItemOverlayView.CooldownStyle.RING) {
                Draw.progressArc(graphics, x + 8, y + 8, 10 * 0.54f, 10 * 0.79f, progress, color, color);
            } else {
                float height = 16 * progress;
                Kit.round(graphics, x, y + 16 - height, 16, height, Math.min(3, height / 2), color);
            }
        }
        if (view.cooldownNumber()) {
            String number = String.format(Locale.ROOT, "%.1f", progress);
            kit.text(graphics, NUMBER_SIZE, number, x + 8 - kit.width(NUMBER_SIZE, number) / 2, y + 10.5f, kit.text(255, 1));
        }
        return true;
    }
}
