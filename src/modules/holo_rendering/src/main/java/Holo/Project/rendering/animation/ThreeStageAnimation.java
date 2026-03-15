/**
 * ThreeStageAnimation — трёхфазная анимация (появление / существование / исчезновение).
 *
 * <p>1:1 порт оригинального {@code padej.holo.base.util.animation.ThreeStageAnimation}.
 * Используется HitBubbles для управления жизненным циклом каждого пузыря.</p>
 *
 * <h2>Фазы (AnimationStage):</h2>
 * <ol>
 *   <li>{@code APPEAR}    — интерполяция от 0 до 1 за appearDuration секунд</li>
 *   <li>{@code EXIST}     — значение = 1.0 в течение existDuration секунд</li>
 *   <li>{@code DISAPPEAR} — интерполяция от 1 до 0 за disappearDuration секунд</li>
 *   <li>{@code FINISHED}  — анимация завершена</li>
 * </ol>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.rendering.animation;

public final class ThreeStageAnimation {

    // ═══════════════════════════════════════════════════════════════════════════════
    // FIELDS
    // ═══════════════════════════════════════════════════════════════════════════════

    private final double appearDuration;
    private final double existDuration;
    private final double disappearDuration;
    private final double totalDuration;
    private final Interpolation appearInterpolation;
    private final Interpolation disappearInterpolation;

    // ═══════════════════════════════════════════════════════════════════════════════
    // CONSTRUCTOR
    // ═══════════════════════════════════════════════════════════════════════════════

    public ThreeStageAnimation(
            double appearDuration,
            double existDuration,
            double disappearDuration,
            Interpolation appearInterpolation,
            Interpolation disappearInterpolation
    ) {
        this.appearDuration       = appearDuration;
        this.existDuration        = existDuration;
        this.disappearDuration    = disappearDuration;
        this.totalDuration        = appearDuration + existDuration + disappearDuration;
        this.appearInterpolation  = appearInterpolation;
        this.disappearInterpolation = disappearInterpolation;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // ANIMATION VALUES
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Текущее анимационное значение [0.0 .. 1.0].
     *
     * <p>1:1: {@code ThreeStageAnimation.getValue(elapsedTime)} из оригинала.</p>
     *
     * @param elapsedTime прошедшее время в секундах
     * @return значение анимации
     */
    public double getValue(double elapsedTime) {
        if (elapsedTime >= totalDuration) {
            return 0.0;
        } else if (elapsedTime <= appearDuration) {
            double progress = elapsedTime / appearDuration;
            return appearInterpolation.interpolate(progress);
        } else if (elapsedTime <= appearDuration + existDuration) {
            return 1.0;
        } else {
            double progress = (elapsedTime - appearDuration - existDuration) / disappearDuration;
            return 1.0 - disappearInterpolation.interpolate(progress);
        }
    }

    /**
     * Текущая фаза анимации.
     *
     * <p>1:1: {@code ThreeStageAnimation.getStage(elapsedTime)} из оригинала.</p>
     */
    public AnimationStage getStage(double elapsedTime) {
        if (elapsedTime <= appearDuration) {
            return AnimationStage.APPEAR;
        } else if (elapsedTime <= appearDuration + existDuration) {
            return AnimationStage.EXIST;
        } else {
            return elapsedTime <= totalDuration
                ? AnimationStage.DISAPPEAR
                : AnimationStage.FINISHED;
        }
    }

    /**
     * Завершена ли анимация.
     *
     * <p>1:1: {@code ThreeStageAnimation.isFinished(elapsedTime)} из оригинала.</p>
     */
    public boolean isFinished(double elapsedTime) {
        return elapsedTime >= totalDuration;
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // GETTERS
    // ═══════════════════════════════════════════════════════════════════════════════

    public double getAppearDuration()    { return appearDuration; }
    public double getExistDuration()     { return existDuration; }
    public double getDisappearDuration() { return disappearDuration; }
    public double getTotalDuration()     { return totalDuration; }

    // ═══════════════════════════════════════════════════════════════════════════════
    // ENUM
    // ═══════════════════════════════════════════════════════════════════════════════

    /** Фазы анимации. 1:1 с оригиналом. */
    public enum AnimationStage {
        APPEAR,
        EXIST,
        DISAPPEAR,
        FINISHED
    }
}
