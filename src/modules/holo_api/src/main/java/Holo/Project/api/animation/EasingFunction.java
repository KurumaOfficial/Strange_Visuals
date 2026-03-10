/**
 * Функции плавности (easing) для анимаций.
 *
 * <p>Определяет, как значение анимации изменяется от начала к концу.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.animation;

import java.util.function.DoubleUnaryOperator;

public enum EasingFunction {
    /**
     * Линейная интерполяция: f(t) = t
     */
    LINEAR(t -> t),

    /**
     * Замедление: f(t) = 1 - (1-t)²
     * <p>Быстрый старт, плавное замедление к концу.</p>
     */
    DECELERATE(t -> 1.0 - Math.pow(1.0 - t, 2)),

    /**
     * Ускорение: f(t) = t²
     * <p>Медленный старт, ускорение к концу.</p>
     */
    ACCELERATE(t -> t * t),

    /**
     * Ease-in-out: плавный старт и финиш
     * <p>f(t) = t < 0.5 ? 2t² : 1 - (-2t+2)²/2</p>
     */
    EASE_IN_OUT(t -> t < 0.5 ? 2 * t * t : 1 - Math.pow(-2 * t + 2, 2) / 2),

    /**
     * Cubic decelerate: f(t) = 1 - (1-t)³
     * <p>Более выраженное замедление.</p>
     */
    CUBIC_DECELERATE(t -> 1.0 - Math.pow(1.0 - t, 3)),

    /**
     * Elastic: пружинящий эффект
     */
    ELASTIC(t -> {
        if (t == 0 || t == 1) return t;
        double p = 0.3;
        return Math.pow(2, -10 * t) * Math.sin((t - p / 4) * (2 * Math.PI) / p) + 1;
    }),

    /**
     * Bounce: эффект отскока
     */
    BOUNCE(t -> {
        if (t < 1 / 2.75) {
            return 7.5625 * t * t;
        } else if (t < 2 / 2.75) {
            t -= 1.5 / 2.75;
            return 7.5625 * t * t + 0.75;
        } else if (t < 2.5 / 2.75) {
            t -= 2.25 / 2.75;
            return 7.5625 * t * t + 0.9375;
        } else {
            t -= 2.625 / 2.75;
            return 7.5625 * t * t + 0.984375;
        }
    });

    private final DoubleUnaryOperator function;

    EasingFunction(DoubleUnaryOperator function) {
        this.function = function;
    }

    /**
     * Применяет easing-функцию к нормализованному времени.
     *
     * @param t нормализованное время [0..1]
     * @return значение после применения easing
     */
    public double apply(double t) {
        return function.applyAsDouble(Math.max(0, Math.min(1, t)));
    }
}
