/**
 * Рендерер анимированного фона главного меню.
 *
 * <p>Включает:</p>
 * <ul>
 *   <li>Градиентный фон</li>
 *   <li>Анимированные частицы (опционально)</li>
 *   <li>Эффект виньетки</li>
 * </ul>
 *
 * <p>Оптимизации:</p>
 * <ul>
 *   <li>Минимум аллокаций в render()</li>
 *   <li>Кэширование расчётов</li>
 *   <li>Пул частиц вместо создания новых</li>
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

    private static final int MAX_PARTICLES = 50;
    private static final float PARTICLE_SPEED = 0.3f;

    // Пул частиц (избегаем аллокаций)
    private final List<Particle> particles = new ArrayList<>(MAX_PARTICLES);
    private final Random random = new Random();

    // Состояние анимации
    private float time = 0;

    public MainMenuBackgroundRenderer() {
        // Инициализируем пул частиц
        for (int i = 0; i < MAX_PARTICLES; i++) {
            particles.add(new Particle());
        }
    }

    /**
     * Обновляет анимации фона.
     */
    public void tick() {
        time += 0.05f;

        // Обновляем частицы
        for (Particle p : particles) {
            p.update();
        }
    }

    /**
     * Рендерит фон.
     *
     * @param context контекст рисования
     * @param width ширина экрана
     * @param height высота экрана
     * @param delta дельта времени
     * @param alpha прозрачность (для fade-in)
     */
    public void render(
        @NotNull DrawContext context,
        int width,
        int height,
        float delta,
        float alpha
    ) {
        // 1. Градиентный фон
        renderGradientBackground(context, width, height, alpha);

        // 2. Частицы
        renderParticles(context, width, height, alpha);

        // 3. Виньетка
        renderVignette(context, width, height, alpha);
    }

    private void renderGradientBackground(DrawContext context, int width, int height, float alpha) {
        // Верхняя часть (темнее)
        int topColor = MainMenuColors.withAlpha(MainMenuColors.BACKGROUND_GRADIENT_TOP, alpha);
        // Нижняя часть (ещё темнее)
        int bottomColor = MainMenuColors.withAlpha(MainMenuColors.BACKGROUND_GRADIENT_BOTTOM, alpha);

        // Рисуем градиент (сверху вниз)
        context.fillGradient(0, 0, width, height, topColor, bottomColor);
    }

    private void renderParticles(DrawContext context, int width, int height, float alpha) {
        if (alpha < 0.1f) return; // Не рисуем, если почти невидимо

        int particleColor = MainMenuColors.withAlpha(MainMenuColors.PARTICLE, alpha * 0.5f);

        for (Particle p : particles) {
            // Преобразуем нормализованные координаты в экранные
            int x = (int) (p.x * width);
            int y = (int) (p.y * height);
            int size = (int) (p.size * 3);

            if (size > 0) {
                context.fill(x, y, x + size, y + size, particleColor);
            }
        }
    }

    private void renderVignette(DrawContext context, int width, int height, float alpha) {
        // Упрощённая виньетка — затемнение по краям
        int vignetteColor = MainMenuColors.withAlpha(0xFF000000, alpha * 0.3f);

        // Верхний край
        context.fillGradient(0, 0, width, height / 6, vignetteColor, 0x00000000);
        // Нижний край
        context.fillGradient(0, height - height / 6, width, height, 0x00000000, vignetteColor);
        // Левый край
        context.fillGradient(0, 0, width / 8, height, vignetteColor, vignetteColor);
        // Правый край
        context.fillGradient(width - width / 8, 0, width, height, vignetteColor, vignetteColor);
    }

    // ═══════════════════════════════════════════════════════════════
    // Внутренний класс для частиц
    // ═══════════════════════════════════════════════════════════════

    private class Particle {
        float x;        // 0..1 (нормализованные координаты)
        float y;        // 0..1
        float speedY;   // Скорость по Y
        float size;     // 0..1

        Particle() {
            reset();
        }

        void reset() {
            x = random.nextFloat();
            y = random.nextFloat();
            speedY = (random.nextFloat() * 0.5f + 0.5f) * PARTICLE_SPEED * 0.01f;
            size = random.nextFloat() * 0.5f + 0.3f;
        }

        void update() {
            y -= speedY; // Движение вверх

            // Если вышла за экран — респавн снизу
            if (y < -0.05f) {
                y = 1.05f;
                x = random.nextFloat();
            }
        }
    }
}
