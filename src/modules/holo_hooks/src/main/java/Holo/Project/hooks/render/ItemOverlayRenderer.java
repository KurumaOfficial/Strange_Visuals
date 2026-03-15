/**
 * Утилита для рендеринга overlay-элементов на предметах хотбара.
 *
 * <h2>1:1 маппинг с оригиналом (ItemOverlayRenderer.java):</h2>
 * <ul>
 *   <li>{@link #renderItemBar}          — кастомный прогрессбар прочности</li>
 *   <li>{@link #renderStackCount}       — кастомный счётчик стопок</li>
 *   <li>{@link #renderCooldownProgress} — кастомный кулдаун (Bar или Ring)</li>
 * </ul>
 *
 * <p>Получает настройки через ServiceRegistry → ItemOverlaySettings.
 * Вызывается из {@code MixinDrawContext}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.hooks.render;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.feature.settings.ItemOverlaySettings;
import Holo.Project.rendering.font.FontRenderer;
import Holo.Project.rendering.font.Fonts;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

/**
 * Утилитный класс, не предназначен для инстанциации.
 */
public final class ItemOverlayRenderer {

    // ═══════════════════════════════════════════════════════════════════════════════
    // RENDER ITEM BAR (кастомная полоска прочности)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Рисует кастомный прогрессбар прочности предмета.
     *
     * <p>1:1 с оригинальным {@code renderItemBar()}.</p>
     *
     * @return true если рендер выполнен (нужно отменить vanilla)
     */
    public static boolean renderItemBar(DrawContext context, ItemStack stack, int x, int y) {
        ItemOverlaySettings s = getSettings();
        if (s == null || !s.isEnabled() || !s.isCustomDurabilityBar()) {
            return false;
        }
        if (!stack.isItemBarVisible()) {
            return false;
        }

        int barX = x + 2;
        int barY = y + 13;
        int barWidth = stack.getItemBarStep();
        boolean drawShadow = s.isDurabilityBarShadow();
        int barColor = getBarColor(s);

        if (drawShadow) {
            context.fill(RenderLayer.getGui(), barX, barY, barX + 13, barY + 2, 200, 0xFF000000);
        }
        context.fill(RenderLayer.getGui(), barX, barY, barX + barWidth, barY + 1, 200, barColor);
        return true;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // RENDER STACK COUNT (кастомный счётчик стопок)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Рисует кастомный счётчик стопок предмета.
     *
     * <p>1:1 с оригинальным {@code renderStackCount()}.</p>
     *
     * @return true если рендер выполнен (нужно отменить vanilla)
     */
    public static boolean renderStackCount(
            DrawContext context, TextRenderer textRenderer,
            ItemStack stack, int x, int y, @Nullable String stackCountText) {

        ItemOverlaySettings s = getSettings();
        if (s == null || !s.isEnabled() || !s.isCustomStackCount()) {
            return false;
        }
        // Если предмет одиночный и нет пользовательского текста — не рисуем
        if (stack.getCount() == 1 && stackCountText == null) {
            return false;
        }

        String text = stackCountText == null ? String.valueOf(stack.getCount()) : stackCountText;

        // 1:1: addPrefix — добавляем "x" перед числом
        if (s.isAddPrefix() && stackCountText == null) {
            text = "x" + text;
        }

        MatrixStack matrices = context.getMatrices();
        matrices.push();
        matrices.translate(0.0F, 0.0F, 200.0F);

        // 1:1: цвет — кастомный или из текста темы (0xFFCCCCCC)
        int color = s.isEnableCustomColor() ? s.getStackCountColor() : 0xFFCCCCCC;

        if (s.isUseCustomFont()) {
            // 1:1: Fonts.getSize(18, SF_BOLD) → RECODE: Fonts.getSize(18) (INTER_BOLD)
            FontRenderer font = Fonts.getSize(18);
            int textX = x + 19 - 2 - (int) font.getStringWidth(text);
            int textY = y + 6 + 4;
            font.drawString(matrices, text, textX, textY, color);
        } else {
            int textX = x + 19 - 2 - textRenderer.getWidth(text);
            int textY = y + 6 + 3;
            context.drawText(textRenderer, text, textX, textY, color, true);
        }

        matrices.pop();
        return true;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // RENDER COOLDOWN PROGRESS (кастомный кулдаун)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Рисует кастомный кулдаун-оверлей на предмете.
     *
     * <p>1:1 с оригинальным {@code renderCooldownProgress()}.</p>
     *
     * @return true если рендер выполнен (нужно отменить vanilla)
     */
    public static boolean renderCooldownProgress(DrawContext context, int x, int y, float cooldownProgress) {
        ItemOverlaySettings s = getSettings();
        if (s == null || !s.isEnabled() || !s.isCustomCooldown()) {
            return false;
        }
        if (cooldownProgress <= 0.0F) {
            return false;
        }

        int color = getCooldownColor(s);

        if ("Ring".equals(s.getCooldownStyle())) {
            renderCooldownRing(context, x, y, cooldownProgress, color);
        } else {
            renderCooldownBar(context, x, y, cooldownProgress, color);
        }

        if (s.isShowCooldownNumber()) {
            renderCooldownNumber(context, x, y, cooldownProgress);
        }

        return true;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // PRIVATE — Bar rendering
    // ═══════════════════════════════════════════════════════════════════════════════

    /** 1:1: renderCooldownBar() — заполняет снизу вверх по прогрессу. */
    private static void renderCooldownBar(DrawContext context, int x, int y, float progress, int color) {
        if (progress < 0.01F) return;
        MatrixStack matrices = context.getMatrices();
        matrices.push();
        matrices.translate(x, y, 0.0F);
        matrices.translate(0.0F, 16.0F * (1.0F - progress), 0.0F);
        matrices.scale(1.0F, progress, 1.0F);
        context.fill(RenderLayer.getGui(), 0, 0, 16, 16, 200, color);
        matrices.pop();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // PRIVATE — Ring rendering (arc)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Рисует кольцевой arc-прогресс вокруг предмета.
     *
     * <p>1:1 с оригинальным {@code renderCooldownRing()}:
     * размер 20x20 с отступом (-2,-2) от позиции предмета (16x16).</p>
     */
    private static void renderCooldownRing(DrawContext context, int x, int y, float progress, int color) {
        if (progress < 0.01F) return;

        // 1:1: ShapeProperties.create(..., x - 2, y - 2, 20.0, 20.0) → центр (x+8, y+8), размер 20
        float cx = x + 8.0F;
        float cy = y + 8.0F;
        // 1:1: thickness=0.25F на 20px → внешний r=10, внутренний r=10*(1-0.25*2)=5 → ~7.5
        float outerR = 10.5F;
        float innerR = 6.5F;

        float sweepDeg = progress * 360.0F;
        int segments = Math.max(8, (int) (sweepDeg / 5.0F));

        MatrixStack matrices = context.getMatrices();
        Matrix4f matrix = matrices.peek().getPositionMatrix();

        int a = (color >> 24) & 0xFF;
        int r = (color >> 16) & 0xFF;
        int g = (color >> 8) & 0xFF;
        int b = color & 0xFF;

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();

        // TRIANGLE_STRIP: чередуем outer/inner по дуге
        BufferBuilder buffer = Tessellator.getInstance()
                .begin(VertexFormat.DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);

        // Начинаем с -90° (верхушка) и идём по часовой стрелке
        float startRad = (float) (-Math.PI / 2.0);
        float endRad   = startRad + (float) (sweepDeg * Math.PI / 180.0);

        for (int i = 0; i <= segments; i++) {
            float angle = startRad + (endRad - startRad) * i / segments;
            float cosA = (float) Math.cos(angle);
            float sinA = (float) Math.sin(angle);

            // Outer vertex
            buffer.vertex(matrix, cx + outerR * cosA, cy + outerR * sinA, 200).color(r, g, b, a);
            // Inner vertex
            buffer.vertex(matrix, cx + innerR * cosA, cy + innerR * sinA, 200).color(r, g, b, a);
        }

        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.disableBlend();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // PRIVATE — Cooldown number rendering
    // ═══════════════════════════════════════════════════════════════════════════════

    /** 1:1: renderCooldownNumber() — показывает оставшееся время в центре предмета. */
    private static void renderCooldownNumber(DrawContext context, int x, int y, float remainingSeconds) {
        String text = String.format("%.1f", remainingSeconds);
        MatrixStack matrices = context.getMatrices();
        matrices.push();
        matrices.translate(0.0F, 0.0F, 250.0F);
        FontRenderer font = Fonts.getSize(14);
        float textWidth = font.getStringWidth(text);
        float textX = x + 8.0F - textWidth / 2.0F;
        float textY = y + 4.0F;
        font.drawString(matrices, text, textX, textY, 0xFFCCCCCC);
        matrices.pop();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // PRIVATE — Color helpers
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Вычисляет финальный цвет для durability bar. */
    private static int getBarColor(ItemOverlaySettings s) {
        int[] colors = s.getCustomBarColors();
        if (colors == null) {
            // 1:1: Sync mode → client accent color с 100% alpha
            return multAlpha(s.getClientAccentColor(), 1.0F);
        }
        // 1:1: Custom mode → анимация или статика
        if ("Wave".equals(s.getBarColorAnimation())) {
            return getWaveColor(colors, s.getClientAccentColor());
        }
        return multAlpha(colors[0], 1.0F);
    }

    /** 1:1: getWaveColor() — анимированный волновой переход между цветами. */
    private static int getWaveColor(int[] colors, int fallbackAccent) {
        if (colors.length == 0) return multAlpha(fallbackAccent, 1.0F);
        if (colors.length == 1) return multAlpha(colors[0], 1.0F);
        if (colors.length == 2) {
            // 1:1: осциллирует по времени 0..360 → 360..0 (ping-pong)
            int angle = (int) (System.currentTimeMillis() / 8L % 360L);
            angle = angle >= 180 ? 360 - angle : angle;
            return multAlpha(lerpColor(colors[0], colors[1], angle / 180.0F), 1.0F);
        }
        // 3+ цветов: непрерывный цикл
        float timeProgress = (float) (System.currentTimeMillis() / 10L % (colors.length * 360L)) / 360.0F;
        int idx1 = (int) Math.floor(timeProgress) % colors.length;
        int idx2 = (idx1 + 1) % colors.length;
        float lerp = timeProgress - (int) Math.floor(timeProgress);
        return multAlpha(lerpColor(colors[idx1], colors[idx2], lerp), 1.0F);
    }

    /** Вычисляет финальный цвет для cooldown оверлея. */
    private static int getCooldownColor(ItemOverlaySettings s) {
        int base = "Custom".equals(s.getCooldownColorMode())
                   ? s.getCooldownColor()
                   : s.getClientAccentColor();
        return replAlpha(base, s.getCooldownAlpha());
    }

    // ─── ARGB color utils (1:1 с ColorUtil оригинала) ────────────────────────────

    /**
     * Умножает alpha на переданный float (1.0F = без изменений).
     * 1:1: {@code ColorUtil.multAlpha(int, float)}
     */
    private static int multAlpha(int argb, float alpha) {
        int a = (int) (((argb >> 24) & 0xFF) * alpha);
        return (argb & 0x00FFFFFF) | ((a & 0xFF) << 24);
    }

    /**
     * Заменяет alpha-канал на переданный float.
     * 1:1: {@code ColorUtil.replAlpha(int, float)}
     */
    private static int replAlpha(int argb, float alpha) {
        int a = Math.max(0, Math.min(255, (int) (alpha * 255)));
        return (argb & 0x00FFFFFF) | (a << 24);
    }

    /**
     * Линейная интерполяция двух ARGB цветов.
     * 1:1: {@code ColorUtil.overCol(int, int, float)}
     */
    private static int lerpColor(int c1, int c2, float t) {
        int a1 = (c1 >> 24) & 0xFF, a2 = (c2 >> 24) & 0xFF;
        int r1 = (c1 >> 16) & 0xFF, r2 = (c2 >> 16) & 0xFF;
        int g1 = (c1 >> 8) & 0xFF,  g2 = (c2 >> 8) & 0xFF;
        int b1 = c1 & 0xFF,          b2 = c2 & 0xFF;
        return (((int) (a1 + (a2 - a1) * t) & 0xFF) << 24)
             | (((int) (r1 + (r2 - r1) * t) & 0xFF) << 16)
             | (((int) (g1 + (g2 - g1) * t) & 0xFF) << 8)
             |  ((int) (b1 + (b2 - b1) * t) & 0xFF);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // PRIVATE — ServiceRegistry access
    // ═══════════════════════════════════════════════════════════════════════════════

    @Nullable
    private static ItemOverlaySettings getSettings() {
        HoloCoreAccessor core = HoloCoreAccessor.getInstance();
        if (core == null || !core.isInitialized()) return null;
        return core.services().get(ItemOverlaySettings.class).orElse(null);
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // Utility class constructor guard
    // ═══════════════════════════════════════════════════════════════════════════════

    private ItemOverlayRenderer() {
        throw new UnsupportedOperationException("Utility class");
    }
}
