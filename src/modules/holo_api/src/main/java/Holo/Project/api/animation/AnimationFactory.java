/**
 * Фабрика для создания анимаций.
 *
 * <p>Предоставляет удобные методы для создания типичных анимаций
 * GUI/HUD без зависимости от конкретной реализации.</p>
 *
 * <h2>Получение фабрики:</h2>
 * <pre>{@code
 * AnimationFactory factory = services.require(AnimationFactory.class);
 * Animation hover = factory.decelerate(200);
 * }</pre>
 *
 * <h2>Типичный сценарий:</h2>
 * <pre>{@code
 * Animation hover = factory.decelerate(200);
 * Animation expand = factory.backOut(250, 1.05);
 * }</pre>
 *
 * <p>Use the injected factory instance; this API does not expose static helper methods.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.animation;

import org.jetbrains.annotations.NotNull;

public interface AnimationFactory {

    // ═══════════════════════════════════════════════════════════════
    // Базовые методы создания
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт анимацию с заданными параметрами.
     *
     * @param durationMs     длительность в мс
     * @param targetValue    целевое значение
     * @param easingFunction функция easing
     * @return новая анимация
     */
    @NotNull
    Animation create(int durationMs, double targetValue, @NotNull EasingFunction easingFunction);

    /**
     * Создаёт анимацию с линейным easing.
     *
     * @param durationMs  длительность в мс
     * @param targetValue целевое значение
     * @return новая анимация
     */
    @NotNull
    default Animation linear(int durationMs, double targetValue) {
        return create(durationMs, targetValue, EasingFunction.LINEAR);
    }

    /**
     * Создаёт анимацию с линейным easing и единичным значением.
     *
     * @param durationMs длительность в мс
     * @return новая анимация
     */
    @NotNull
    default Animation linear(int durationMs) {
        return linear(durationMs, 1.0);
    }

    /**
     * Создаёт анимацию с замедлением (decelerate).
     *
     * @param durationMs  длительность в мс
     * @param targetValue целевое значение
     * @return новая анимация
     */
    @NotNull
    default Animation decelerate(int durationMs, double targetValue) {
        return create(durationMs, targetValue, EasingFunction.DECELERATE);
    }

    /**
     * Создаёт анимацию с замедлением и единичным значением.
     *
     * @param durationMs длительность в мс
     * @return новая анимация
     */
    @NotNull
    default Animation decelerate(int durationMs) {
        return decelerate(durationMs, 1.0);
    }

    // ═══════════════════════════════════════════════════════════════
    // Пресеты для типичных случаев GUI Holo
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт анимацию для hover-эффекта (200ms, decelerate).
     *
     * @return анимация hover
     */
    @NotNull
    default Animation hover() {
        return decelerate(200);
    }

    /**
     * Создаёт анимацию для selection/toggle (200ms, decelerate).
     *
     * @return анимация selection
     */
    @NotNull
    default Animation selection() {
        return decelerate(200);
    }

    /**
     * Создаёт анимацию для expand/collapse (350ms, decelerate).
     *
     * @return анимация expand
     */
    @NotNull
    default Animation expand() {
        return decelerate(350);
    }

    /**
     * Создаёт анимацию для появления окна (300ms, decelerate).
     *
     * @return анимация window
     */
    @NotNull
    default Animation window() {
        return decelerate(300);
    }

    /**
     * Создаёт анимацию для скролла (200ms, decelerate).
     *
     * @return анимация scroll
     */
    @NotNull
    default Animation scroll() {
        return decelerate(200);
    }

    /**
     * Создаёт анимацию для fade-эффекта (150ms, linear).
     *
     * @return анимация fade
     */
    @NotNull
    default Animation fade() {
        return linear(150);
    }

    /**
     * Создаёт анимацию для быстрого эффекта (100ms, decelerate).
     *
     * @return быстрая анимация
     */
    @NotNull
    default Animation fast() {
        return decelerate(100);
    }

    /**
     * Создаёт анимацию для медленного эффекта (500ms, decelerate).
     *
     * @return медленная анимация
     */
    @NotNull
    default Animation slow() {
        return decelerate(500);
    }
}
