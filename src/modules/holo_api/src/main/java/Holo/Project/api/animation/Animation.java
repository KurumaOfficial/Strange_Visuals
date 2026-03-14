/**
 * Интерфейс анимации для GUI/HUD компонентов.
 *
 * <p>Определяет контракт для анимаций с поддержкой:</p>
 * <ul>
 *   <li>Направления (вперёд/назад)</li>
 *   <li>Easing-функций</li>
 *   <li>Fluent API для настройки</li>
 * </ul>
 *
 * <h2>Пример использования:</h2>
 * <pre>{@code
 * AnimationFactory factory = services.require(AnimationFactory.class);
 * Animation anim = factory.decelerate(200);
 * anim.setDirection(Direction.FORWARDS);
 *
 * // В render loop:
 * double progress = anim.getOutput();
 * float alpha = (float) progress;
 * }</pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.animation;

import org.jetbrains.annotations.NotNull;

public interface Animation {

    // ═══════════════════════════════════════════════════════════════
    // Getters
    // ═══════════════════════════════════════════════════════════════

    /**
     * Получает текущее значение анимации.
     *
     * <p>Возвращает значение от 0 до targetValue в зависимости от
     * направления и прогресса.</p>
     *
     * @return текущее значение анимации
     */
    double getOutput();

    /**
     * Получает текущее значение как float.
     *
     * @return текущее значение анимации (float)
     */
    default float getOutputFloat() {
        return (float) getOutput();
    }

    /**
     * Получает длительность анимации.
     *
     * @return длительность в мс
     */
    int getDurationMs();

    /**
     * Получает целевое значение.
     *
     * @return целевое значение
     */
    double getTargetValue();

    /**
     * Получает текущее направление.
     *
     * @return направление
     */
    @NotNull
    Direction getDirection();

    /**
     * Проверяет, завершена ли анимация.
     *
     * @return true если достигла конечного значения
     */
    boolean isFinished();

    /**
     * Проверяет, завершена ли анимация для указанного направления.
     *
     * <p>Если текущее направление не совпадает с указанным,
     * возвращает false.</p>
     *
     * @param direction направление для проверки
     * @return true если завершена в указанном направлении
     */
    boolean isFinished(@NotNull Direction direction);

    // ═══════════════════════════════════════════════════════════════
    // Setters / Fluent API
    // ═══════════════════════════════════════════════════════════════

    /**
     * Устанавливает направление анимации.
     *
     * @param direction направление
     * @return this для chaining
     */
    @NotNull
    Animation setDirection(@NotNull Direction direction);

    /**
     * Устанавливает длительность анимации.
     *
     * @param durationMs длительность в мс
     * @return this для chaining
     */
    @NotNull
    Animation setDuration(int durationMs);

    /**
     * Устанавливает целевое значение.
     *
     * @param value целевое значение
     * @return this для chaining
     */
    @NotNull
    Animation setValue(double value);

    /**
     * Устанавливает easing-функцию.
     *
     * @param easing функция расчёта
     * @return this для chaining
     */
    @NotNull
    Animation setEasing(@NotNull EasingFunction easing);

    /**
     * Сбрасывает анимацию в начальное состояние.
     *
     * @return this для chaining
     */
    @NotNull
    Animation reset();

    // ═══════════════════════════════════════════════════════════════
    // Convenience methods
    // ═══════════════════════════════════════════════════════════════

    /**
     * Переключает направление на противоположное.
     *
     * @return this для chaining
     */
    @NotNull
    default Animation toggleDirection() {
        return setDirection(getDirection().opposite());
    }

    /**
     * Устанавливает направление FORWARDS.
     *
     * @return this для chaining
     */
    @NotNull
    default Animation forwards() {
        return setDirection(Direction.FORWARDS);
    }

    /**
     * Устанавливает направление BACKWARDS.
     *
     * @return this для chaining
     */
    @NotNull
    default Animation backwards() {
        return setDirection(Direction.BACKWARDS);
    }
}
