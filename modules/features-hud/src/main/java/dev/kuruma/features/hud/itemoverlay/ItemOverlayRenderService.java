package dev.kuruma.features.hud.itemoverlay;

import dev.kuruma.api.render.ItemOverlayService;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.text.KurumaFontFamily;
import dev.kuruma.render.text.KurumaFonts;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.world.item.ItemStack;

import java.util.Locale;
import java.util.Objects;

/**
 * Soup-compatible item-overlay renderer.
 *
 * <p>Draws the durability bar, stack count and cooldown overlay from the live settings. The
 * hooks mixin cancels the corresponding vanilla path only when a method returns {@code true};
 * while the feature is disabled every method is a no-op.</p>
 */
final class ItemOverlayRenderService implements ItemOverlayService {
    static final int BAR_X_OFFSET = 2;
    static final int BAR_Y_OFFSET = 13;
    static final int BAR_WIDTH = 13;
    static final int BAR_HEIGHT = 1;
    static final int BAR_SHADOW_HEIGHT = 2;
    static final int BAR_SHADOW_COLOR = 0xFF000000;
    static final int COUNT_FONT_SIZE = 18;
    static final int COUNT_TEXT_X_OFFSET = 19 - 2;
    static final int COUNT_CUSTOM_Y_OFFSET = 6 + 4;
    static final int COUNT_VANILLA_Y_OFFSET = 6 + 3;
    static final int COOLDOWN_NUMBER_FONT_SIZE = 14;
    static final float RING_X_OFFSET = -2.0f;
    static final float RING_Y_OFFSET = -2.0f;
    static final float RING_SIZE = 20.0f;
    static final float RING_RADIUS = 0.27f;
    static final float RING_THICKNESS = 0.25f;
    static final float MIN_VISIBLE_PROGRESS = 0.01f;

    private final ItemOverlaySettings settings;
    private final ThemeService theme;
    private boolean active;

    ItemOverlayRenderService(ItemOverlaySettings settings, ThemeService theme) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.theme = Objects.requireNonNull(theme, "theme");
    }

    @Override
    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public boolean active() {
        return active;
    }

    @Override
    public float itemScale() {
        if (!active || !settings.enableItemScale()) {
            return 1.0f;
        }
        return settings.itemScale();
    }

    @Override
    public boolean renderItemBar(GuiGraphics graphics, ItemStack stack, int x, int y) {
        if (!active || !settings.customDurabilityBar() || !stack.isBarVisible()) {
            return false;
        }
        int barX = x + BAR_X_OFFSET;
        int barY = y + BAR_Y_OFFSET;
        int barWidth = stack.getBarWidth();
        if (settings.durabilityBarShadow()) {
            graphics.fill(
                RenderPipelines.GUI,
                barX,
                barY,
                barX + BAR_WIDTH,
                barY + BAR_SHADOW_HEIGHT,
                BAR_SHADOW_COLOR
            );
        }
        graphics.fill(
            RenderPipelines.GUI,
            barX,
            barY,
            barX + barWidth,
            barY + BAR_HEIGHT,
            barColor()
        );
        return true;
    }

    @Override
    public boolean renderItemCount(
        GuiGraphics graphics,
        Font font,
        ItemStack stack,
        int x,
        int y,
        String stackCountText
    ) {
        if (!active || !settings.customStackCount()) {
            return false;
        }
        if (stack.getCount() == 1 && stackCountText == null) {
            return false;
        }
        String text = countText(stack.getCount(), stackCountText, settings.addPrefix());
        int color = settings.enableCustomColor()
            ? settings.stackCountColor()
            : theme.palette().textColor();
        if (settings.useCustomFont()) {
            int width = (int) KurumaFonts.width(
                text,
                COUNT_FONT_SIZE,
                KurumaFontFamily.INTER_BOLD
            );
            KurumaRender.text(
                graphics,
                text,
                x + COUNT_TEXT_X_OFFSET - width,
                y + COUNT_CUSTOM_Y_OFFSET,
                color,
                COUNT_FONT_SIZE,
                KurumaFontFamily.INTER_BOLD
            );
        } else {
            int width = font.width(text);
            graphics.drawString(
                font,
                text,
                x + COUNT_TEXT_X_OFFSET - width,
                y + COUNT_VANILLA_Y_OFFSET,
                color,
                true
            );
        }
        return true;
    }

    @Override
    public boolean renderItemCooldown(
        GuiGraphics graphics,
        int x,
        int y,
        float cooldownProgress
    ) {
        if (!active || !settings.customCooldown() || cooldownProgress <= 0.0f) {
            return false;
        }
        if (settings.cooldownStyle() == CooldownStyle.RING) {
            renderCooldownRing(graphics, x, y, cooldownProgress);
        } else {
            renderCooldownBar(graphics, x, y, cooldownProgress);
        }
        if (settings.showCooldownNumber()) {
            renderCooldownNumber(graphics, x, y, cooldownProgress);
        }
        return true;
    }

    private void renderCooldownRing(
        GuiGraphics graphics,
        int x,
        int y,
        float cooldownProgress
    ) {
        if (cooldownProgress < MIN_VISIBLE_PROGRESS) {
            return;
        }
        int color = cooldownColor();
        KurumaRender.arc(
            graphics,
            x + RING_X_OFFSET,
            y + RING_Y_OFFSET,
            RING_SIZE,
            RING_SIZE,
            RING_RADIUS,
            RING_THICKNESS,
            cooldownProgress * 360.0f,
            color,
            color
        );
    }

    private void renderCooldownBar(
        GuiGraphics graphics,
        int x,
        int y,
        float cooldownProgress
    ) {
        if (cooldownProgress < MIN_VISIBLE_PROGRESS) {
            return;
        }
        int color = cooldownColor();
        graphics.pose().pushMatrix();
        try {
            graphics.pose().translate(x, y);
            graphics.pose().translate(0.0f, 16.0f * (1.0f - cooldownProgress));
            graphics.pose().scale(1.0f, cooldownProgress);
            graphics.fill(RenderPipelines.GUI, 0, 0, 16, 16, color);
        } finally {
            graphics.pose().popMatrix();
        }
    }

    private void renderCooldownNumber(
        GuiGraphics graphics,
        int x,
        int y,
        float cooldownProgress
    ) {
        String text = cooldownNumber(cooldownProgress);
        float width = KurumaFonts.width(
            text,
            COOLDOWN_NUMBER_FONT_SIZE,
            KurumaFontFamily.INTER_BOLD
        );
        KurumaRender.text(
            graphics,
            text,
            Math.round(x + 8.0f - width / 2.0f),
            y + 8,
            theme.palette().textColor(),
            COOLDOWN_NUMBER_FONT_SIZE,
            KurumaFontFamily.INTER_BOLD
        );
    }

    private int barColor() {
        if (settings.barColorMode() == BarColorMode.SYNC) {
            return theme.primaryClientColor();
        }
        int[] colors = barColors(settings.customBarColorsCount(), settings.customBarColors());
        if (settings.barColorAnimation() == BarColorAnimation.STATIC) {
            return colors[0];
        }
        return waveColor(colors, System.currentTimeMillis());
    }

    private int cooldownColor() {
        int base = settings.cooldownColorMode() == CooldownColorMode.CUSTOM
            ? settings.cooldownColor()
            : theme.primaryClientColor();
        return withCooldownAlpha(base, settings.cooldownAlpha());
    }

    static int[] barColors(BarColorCount count, MultiColor colors) {
        return switch (count) {
            case SOLO -> new int[]{colors.color1()};
            case DUO -> new int[]{colors.color1(), colors.color2()};
            case TRIPLE -> new int[]{colors.color1(), colors.color2(), colors.color3()};
            case QUARTET -> colors.toArray();
        };
    }

    static int waveColor(int[] colors, long nowMs) {
        if (colors.length == 1) {
            return colors[0];
        }
        if (colors.length == 2) {
            int angle = (int) (nowMs / 8L % 360L);
            if (angle >= 180) {
                angle = 360 - angle;
            }
            return HudPaint.mix(colors[0], colors[1], angle / 180.0f);
        }
        float timeProgress = (float) (nowMs / 10L % (colors.length * 360L)) / 360.0f;
        int index1 = (int) Math.floor(timeProgress) % colors.length;
        int index2 = (index1 + 1) % colors.length;
        float lerp = timeProgress - (float) Math.floor(timeProgress);
        return HudPaint.mix(colors[index1], colors[index2], lerp);
    }

    static int withCooldownAlpha(int color, float alpha) {
        int value = Math.max(0, Math.min(255, Math.round(alpha * 255.0f)));
        return HudPaint.replaceAlpha(color, value);
    }

    static String countText(int count, String stackCountText, boolean addPrefix) {
        String text = stackCountText == null ? Integer.toString(count) : stackCountText;
        if (addPrefix && stackCountText == null) {
            return "x" + text;
        }
        return text;
    }

    static String cooldownNumber(float cooldownProgress) {
        return String.format(Locale.ROOT, "%.1f", cooldownProgress);
    }
}
