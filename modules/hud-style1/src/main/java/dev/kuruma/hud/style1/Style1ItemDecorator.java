package dev.kuruma.hud.style1;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.ItemDecorator;
import dev.kuruma.api.hud.ItemOverlayView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import java.util.Locale;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/**
 * The reference's item overlay: a one-pixel durability line in the accent (or custom colours) over
 * a dark track, the count right-aligned in the client font with an "x", and the cooldown as a
 * shrinking veil or a ring.
 */
final class Style1ItemDecorator implements ItemDecorator {

    private final ClientTheme theme;

    Style1ItemDecorator(ClientTheme theme) {
        this.theme = theme;
    }

    private static int wave(int[] colors, long now) {
        return dev.kuruma.api.anim.ColorCycles.wave(colors, now);
    }


    @Override
    public boolean bar(GuiGraphics graphics, ItemOverlayView view, ItemStack stack, int x, int y) {
        if (!view.customBar() || !stack.isBarVisible()) {
            return false;
        }
        int[] colors = view.barColors();
        int color;
        if (colors.length == 0) {
            color = Style1Palette.accent(theme) | 0xFF000000;
        } else if (view.barColorFlow() == ItemOverlayView.ColorFlow.WAVE) {
            color = wave(colors, System.currentTimeMillis()) | 0xFF000000;
        } else {
            color = colors[0] | 0xFF000000;
        }
        int barX = x + 2;
        int barY = y + 13;
        if (view.barShadow()) {
            graphics.fill(barX, barY, barX + 13, barY + 2, 0xFF000000);
        }
        graphics.fill(barX, barY, barX + stack.getBarWidth(), barY + 1, color);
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
        Style1Palette.use(theme);
        int color = view.countColor() != 0 ? view.countColor() : Style1Palette.text(1);
        if (view.countFont()) {
            var look = Style1Palette.look();
            int textX = x + 17 - (int) look.width(FontFamily.INTER_BOLD, 9, shown);
            look.text(graphics, FontFamily.INTER_BOLD, 9, shown, textX, y + 10 - 3, color);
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
        int base = view.cooldownColorMode() == ItemOverlayView.ColorMode.CUSTOM ? view.cooldownColor() : Style1Palette.accent(theme);
        int color = base & 0x00FFFFFF | Math.round(Math.clamp(view.cooldownAlpha(), 0, 1) * 255) << 24;
        if (progress >= 0.01f) {
            if (view.cooldownStyle() == ItemOverlayView.CooldownStyle.RING) {
                // The reference's arc at the usual GUI scale: a band from 0.54 to 0.79 of the radius.
                HudKit.arc(graphics, x + 8, y + 8, 10 * 0.54f, 10 * 0.79f, progress, color, color);
            } else {
                float height = 16 * progress;
                Draw.rect(graphics, x, y + 16 - height, 16, height, color);
            }
        }
        if (view.cooldownNumber()) {
            // The reference prints the fraction left, not seconds.
            String number = String.format(Locale.ROOT, "%.1f", progress);
            Style1Palette.use(theme);
            var look = Style1Palette.look();
            float textX = x + 8 - look.width(FontFamily.INTER_BOLD, 7, number) / 2;
            look.text(graphics, FontFamily.INTER_BOLD, 7, number, textX, y + 8 - 3, Style1Palette.text(1));
        }
        return true;
    }
}
