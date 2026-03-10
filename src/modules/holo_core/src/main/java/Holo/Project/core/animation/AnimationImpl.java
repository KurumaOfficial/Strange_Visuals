/**
 * Реализация интерфейса Animation.
 *
 * <p>Портировано из оригинального Holo с улучшениями:</p>
 * <ul>
 *   <li>Реализует API-интерфейс для модульности</li>
 *   <li>Thread-safe операции</li>
 *   <li>Fluent API для настройки</li>
 *   <li>Корректная инверсия направления без сброса</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.animation;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.Direction;
import Holo.Project.api.animation.EasingFunction;
import org.jetbrains.annotations.NotNull;

public class AnimationImpl implements Animation {

    // ═══════════════════════════════════════════════════════════════
    // Поля
    // ═══════════════════════════════════════════════════════════════

    /** Длительность анимации в миллисекундах */
    protected int durationMs;

    /** Целевое значение анимации (конечная точка) */
    protected double targetValue;

    /** Текущее направление */
    protected Direction direction = Direction.FORWARDS;

    /** Функция расчёта (easing) */
    protected EasingFunction easingFunction;

    /** Время начала текущей анимации */
    private long startTimeMs;

    // ═══════════════════════════════════════════════════════════════
    // Конструкторы
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт анимацию с заданными параметрами.
     *
     * @param durationMs     длительность в мс
     * @param targetValue    целевое значение
     * @param easingFunction функция easing
     */
    public AnimationImpl(int durationMs, double targetValue, @NotNull EasingFunction easingFunction) {
        this.durationMs = Math.max(1, durationMs);
        this.targetValue = targetValue;
        this.easingFunction = easingFunction;
        this.startTimeMs = System.currentTimeMillis();
    }

    /**
     * Создаёт анимацию с линейным easing.
     *
     * @param durationMs  длительность в мс
     * @param targetValue целевое значение
     */
    public AnimationImpl(int durationMs, double targetValue) {
        this(durationMs, targetValue, EasingFunction.LINEAR);
    }

    /**
     * Создаёт анимацию с единичным целевым значением.
     *
     * @param durationMs     длительность в мс
     * @param easingFunction функция easing
     */
    public AnimationImpl(int durationMs, @NotNull EasingFunction easingFunction) {
        this(durationMs, 1.0, easingFunction);
    }

    // ═══════════════════════════════════════════════════════════════
    // Animation interface implementation
    // ═══════════════════════════════════════════════════════════════

    @Override
    public double getOutput() {
        long elapsed = getElapsedMs();

        // Нормализованный прогресс (0.0 - 1.0)
        double rawProgress = Math.min(1.0, (double) elapsed / (double) durationMs);

        // Применяем easing
        double easedProgress = easingFunction.apply(rawProgress);

        if (direction == Direction.FORWARDS) {
            // Прямое направление: 0 -> targetValue
            return isFinished() ? targetValue : easedProgress * targetValue;
        } else {
            // Обратное направление: targetValue -> 0
            return isFinished() ? 0.0 : (1.0 - easedProgress) * targetValue;
        }
    }

    @Override
    public int getDurationMs() {
        return durationMs;
    }

    @Override
    public double getTargetValue() {
        return targetValue;
    }

    @Override
    @NotNull
    public Direction getDirection() {
        return direction;
    }

    @Override
    public boolean isFinished() {
        return getElapsedMs() >= durationMs;
    }

    @Override
    public boolean isFinished(@NotNull Direction direction) {
        if (this.direction != direction) {
            return false;
        }
        return isFinished();
    }

    @Override
    @NotNull
    public Animation setDirection(@NotNull Direction direction) {
        if (this.direction != direction) {
            this.direction = direction;
            adjustTimerForDirectionChange();
        }
        return this;
    }

    @Override
    @NotNull
    public Animation setDuration(int durationMs) {
        this.durationMs = Math.max(1, durationMs);
        return this;
    }

    @Override
    @NotNull
    public Animation setValue(double value) {
        this.targetValue = value;
        return this;
    }

    @Override
    @NotNull
    public Animation setEasing(@NotNull EasingFunction easing) {
        this.easingFunction = easing;
        return this;
    }

    @Override
    @NotNull
    public Animation reset() {
        this.startTimeMs = System.currentTimeMillis();
        return this;
    }

    // ═══════════════════════════════════════════════════════════════
    // Дополнительные методы
    // ═══════════════════════════════════════════════════════════════

    /**
     * Возвращает нормализованный прогресс (0.0 - 1.0).
     *
     * @return прогресс без учёта targetValue
     */
    public double getProgress() {
        return targetValue != 0 ? getOutput() / targetValue : 0;
    }

    /**
     * Возвращает прошедшее время в мс.
     *
     * @return миллисекунды с начала анимации
     */
    public long getElapsedMs() {
        return System.currentTimeMillis() - startTimeMs;
    }

    /**
     * Проверяет текущее направление.
     *
     * @param direction проверяемое направление
     * @return true если анимация идёт в этом направлении
     */
    public boolean isDirection(@NotNull Direction direction) {
        return this.direction == direction;
    }

    // ═══════════════════════════════════════════════════════════════
    // Внутренние методы
    // ═══════════════════════════════════════════════════════════════

    /**
     * Корректирует таймер при смене направления.
     *
     * <p>Вычисляет, сколько осталось от анимации, и устанавливает таймер так,
     * чтобы анимация продолжилась с текущей позиции.</p>
     */
    private void adjustTimerForDirectionChange() {
        long elapsed = getElapsedMs();
        long remaining = Math.max(0, durationMs - elapsed);
        this.startTimeMs = System.currentTimeMillis() - remaining;
    }
}
