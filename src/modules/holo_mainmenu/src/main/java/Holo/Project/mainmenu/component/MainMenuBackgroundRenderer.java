/**
 * Рендерер анимированного фона главного меню.
 *
 * <p>Элегантный, минималистичный фон в стиле WeTTeA/Anthropic:</p>
 * <ul>
 *   <li>Тёплый кремовый градиент</li>
 *   <li>Мягкие плавающие точки (subtle)</li>
 *   <li>Нежная виньетка</li>
 *   <li>Декоративные тонкие линии</li>
 * </ul>
 *
 * <p>Оптимизации:</p>
 * <ul>
 *   <li>Минимум аллокаций в render()</li>
 *   <li>Пул частиц</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.mainmenu.component;

import Holo.Project.mainmenu.util.MainMenuColors;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class MainMenuBackgroundRenderer {

    private static final int MAX_PARTICLES = 30;
    private static final float PARTICLE_BASE_SPEED = 0.08f;

    private final List<Particle> particles = new ArrayList<>(MAX_PARTICLES);
    private final Random random = new Random(42);

    // Мягкая анимация для декоративных элементов
    private float animationPhase = 0f;

    public MainMenuBackgroundRenderer() {
        for (int i = 0; i < MAX_PARTICLES; i++) {
            particles.add(new Particle());
        }
    }

    /**
     * Обновляет анимации фона.
     */
    public void tick() {
        animationPhase += 0.02f;
        if (animationPhase > (float) (Math.PI * 2)) {
            animationPhase -= (float) (Math.PI * 2);
        }

        for (Particle p : particles) {
            p.update();
        }
    }

    /**
     * Рендерит фон.
     */
    public void render(
        @NotNull DrawContext context,
        int width,
        int height,
        float delta,
        float alpha
    ) {
        // 1. Тёплый кремовый градиент
        renderWarmGradient(context, width, height, alpha);

        // 2. Мягкие плавающие точки
        renderFloatingDots(context, width, height, alpha);

        // 3. Декоративные тонкие горизонтальные линии
        renderDecorativeLines(context, width, height, alpha);

        // 4. Нежная виньетка (едва заметная)
        renderSubtleVignette(context, width, height, alpha);
    }

    private void renderWarmGradient(DrawContext context, int width, int height, float alpha) {
        int topColor = MainMenuColors.withAlpha(MainMenuColors.BACKGROUND_GRADIENT_TOP, alpha);
        int bottomColor = MainMenuColors.withAlpha(MainMenuColors.BACKGROUND_GRADIENT_BOTTOM, alpha);
        context.fillGradient(0, 0, width, height, topColor, bottomColor);
    }

    private void renderFloatingDots(DrawContext context, int width, int height, float alpha) {
        if (alpha < 0.1f) return;

        for (Particle p : particles) {
            int x = (int) (p.x * width);
            int y = (int) (p.y * height);

            // Мягкая пульсация размера
            float sizeMod = 0.7f + 0.3f * (float) Math.sin(animationPhase + p.phaseOffset);
            int size = Math.max(1, (int) (p.size * 2.5f * sizeMod));

            // Некоторые частицы — акцентные, остальные — нейтральные
            int color;
            if (p.isAccent) {
                color = MainMenuColors.withAlpha(MainMenuColors.PARTICLE_ACCENT, alpha * p.opacity * 0.15f);
            } else {
                color = MainMenuColors.withAlpha(MainMenuColors.PARTICLE, alpha * p.opacity * 0.4f);
            }

            // Рисуем мягкую круглую точку (приближение квадратом при малом размере)
            if (size <= 2) {
                context.fill(x, y, x + size, y + size, color);
            } else {
                // Более мягкая точка — два слоя
                int innerColor = MainMenuColors.withAlpha(color, 1.0f);
                int outerColor = MainMenuColors.withAlpha(color, 0.4f);
                context.fill(x - 1, y, x + size + 1, y + size, outerColor);
                context.fill(x, y - 1, x + size, y + size + 1, outerColor);
                context.fill(x, y, x + size, y + size, innerColor);
            }
        }
    }

    private void renderDecorativeLines(DrawContext context, int width, int height, float alpha) {
        // Тонкие горизонтальные линии — едва заметные, как текстура бумаги
        int lineColor = MainMenuColors.withAlpha(MainMenuColors.DIVIDER, alpha * 0.3f);

        int spacing = Math.max(40, height / 12);
        for (int y = spacing; y < height; y += spacing) {
            // Линия не на всю ширину — с отступами
            int margin = width / 6;
            // Немного волнистости через фазу
            float wave = (float) Math.sin(animationPhase * 0.5f + y * 0.01f) * 3;
            int adjustedY = y + (int) wave;

            if (adjustedY > 0 && adjustedY < height) {
                context.fill(margin, adjustedY, width - margin, adjustedY + 1, lineColor);
            }
        }
    }

    private void renderSubtleVignette(DrawContext context, int width, int height, float alpha) {
        // Очень мягкая виньетка — кремовый цвет к краям
        int vignetteColor = MainMenuColors.withAlpha(0xFFF0EEE5, alpha * 0.5f);

        // Только верх и низ, мягко
        context.fillGradient(0, 0, width, height / 8, vignetteColor, 0x00000000);
        context.fillGradient(0, height - height / 8, width, height, 0x00000000, vignetteColor);
    }

    // ═══════════════════════════════════════════════════════════════
    // Частицы — мягкие плавающие элементы
    // ═══════════════════════════════════════════════════════════════

    private class Particle {
        float x;            // 0..1
        float y;            // 0..1
        float speedX;       // Горизонтальный дрейф
        float speedY;       // Вертикальный дрейф (медленный подъём)
        float size;         // 0..1
        float opacity;      // 0..1
        float phaseOffset;  // Для пульсации
        boolean isAccent;   // Акцентная или нейтральная

        Particle() {
            reset(true);
        }

        void reset(boolean randomizeY) {
            x = random.nextFloat();
            y = randomizeY ? random.nextFloat() : 1.05f;
            speedX = (random.nextFloat() - 0.5f) * PARTICLE_BASE_SPEED * 0.3f * 0.01f;
            speedY = (random.nextFloat() * 0.3f + 0.2f) * PARTICLE_BASE_SPEED * 0.01f;
            size = random.nextFloat() * 0.4f + 0.2f;
            opacity = random.nextFloat() * 0.5f + 0.3f;
            phaseOffset = random.nextFloat() * (float) (Math.PI * 2);
            isAccent = random.nextFloat() < 0.15f; // 15% акцентных
        }

        void update() {
            y -= speedY;
            x += speedX;

            // Мягкое горизонтальное колебание
            x += (float) Math.sin(animationPhase + phaseOffset) * 0.0003f;

            if (y < -0.05f || x < -0.05f || x > 1.05f) {
                reset(false);
            }
        }
    }
}