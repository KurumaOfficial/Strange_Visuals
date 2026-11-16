package dev.kuruma.hud.soup;

import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.hud.ItemDecorator;
import dev.kuruma.api.hud.ItemOverlayView;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import dev.kuruma.render.FontFamily;
import dev.kuruma.render.Fonts;
import java.util.Locale;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

/**
 * The reference's item overlay: a one-pixel durability line in the accent (or custom colours) over
 * a dark track, the count right-aligned in the client font with an "x", and the cooldown as a
 * shrinking veil or a ring.
 */
final class SoupItemDecorator implements ItemDecorator {

    private final ClientTheme theme;

    SoupItemDecorator(ClientTheme theme) {
        this.theme = theme;
    }

    /** The custom colours flowing: two swing back and forth, more cycle through in turn. */
    private static int wave(int[] colors, long now) {
        if (colors.length == 1) {
            return colors[0];
        }
        if (colors.length == 2) {
            int angle = (int) (now / 8 % 360);
            angle = angle >= 180 ? 360 - angle : angle;
            return HudKit.mix(colors[0], colors[1], angle / 180f);
        }
        float progress = (float) (now / 10 % (colors.length * 360L)) / 360f;
        int first = (int) Math.floor(progress) % colors.length;
        return HudKit.mix(colors[first], colors[(first + 1) % colors.length], progress - (float) Math.floor(progress));
    }

    @Override
    public boolean bar(GuiGraphics graphics, ItemOverlayView view, ItemStack stack, int x, int y) {
        if (!view.customBar() || !stack.isBarVisible()) {
            return false;
        }
        int[] colors = view.barColors();
        int color;
        if (colors.length == 0) {
            color = theme.accent() | 0xFF000000;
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
        SoupPalette.use(theme.palette());
        int color = view.countColor() != 0 ? view.countColor() : SoupPalette.text(1);
        if (view.countFont()) {
            int textX = x + 17 - (int) Fonts.width(FontFamily.INTER_BOLD, 9, shown);
            Draw.text(graphics, FontFamily.INTER_BOLD, 9, shown, textX, y + 10 - 3, color);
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
        int base = view.cooldownColorMode() == ItemOverlayView.ColorMode.CUSTOM ? view.cooldownColor() : theme.accent();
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
            SoupPalette.use(theme.palette());
            Draw.centeredText(graphics, FontFamily.INTER_BOLD, 7, number, x + 8, y + 8 - 3, SoupPalette.text(1));
        }
        return true;
    }
}
