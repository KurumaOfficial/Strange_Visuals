package dev.kuruma.features.client.animation;

import java.util.Objects;

/**
 * Soup three-stage appear/exist/disappear animation.
 */
public final class ThreeStageAnimation {
    /** Animation stage. */
    public enum Stage {
        APPEAR,
        EXIST,
        DISAPPEAR,
        FINISHED
    }

    private final double appearDuration;
    private final double existDuration;
    private final double disappearDuration;
    private final double totalDuration;
    private final AnimationInterpolation appearInterpolation;
    private final AnimationInterpolation disappearInterpolation;

    /**
     * Creates an animation.
     *
     * @param appearDuration        appear stage seconds
     * @param existDuration         hold stage seconds
     * @param disappearDuration     disappear stage seconds
     * @param appearInterpolation   appear curve
     * @param disappearInterpolation disappear curve
     */
    public ThreeStageAnimation(
        double appearDuration,
        double existDuration,
        double disappearDuration,
        AnimationInterpolation appearInterpolation,
        AnimationInterpolation disappearInterpolation
    ) {
        this.appearDuration = appearDuration;
        this.existDuration = existDuration;
        this.disappearDuration = disappearDuration;
        this.totalDuration = appearDuration + existDuration + disappearDuration;
        this.appearInterpolation = Objects.requireNonNull(
            appearInterpolation,
            "appearInterpolation"
        );
        this.disappearInterpolation = Objects.requireNonNull(
            disappearInterpolation,
            "disappearInterpolation"
        );
    }

    /**
     * Returns the normalized animation value.
     *
     * @param elapsedSeconds seconds since spawn
     * @return value in {@code [0, 1]}, or {@code 0} when finished
     */
    public double value(double elapsedSeconds) {
        if (elapsedSeconds >= totalDuration) {
            return 0.0;
        }
        if (elapsedSeconds <= appearDuration) {
            return appearInterpolation.apply(elapsedSeconds / appearDuration);
        }
        if (elapsedSeconds <= appearDuration + existDuration) {
            return 1.0;
        }
        double progress = (elapsedSeconds - appearDuration - existDuration)
            / disappearDuration;
        return 1.0 - disappearInterpolation.apply(progress);
    }

    /**
     * Returns the current stage.
     *
     * @param elapsedSeconds seconds since spawn
     * @return stage
     */
    public Stage stage(double elapsedSeconds) {
        if (elapsedSeconds <= appearDuration) {
            return Stage.APPEAR;
        }
        if (elapsedSeconds <= appearDuration + existDuration) {
            return Stage.EXIST;
        }
        if (elapsedSeconds <= totalDuration) {
            return Stage.DISAPPEAR;
        }
        return Stage.FINISHED;
    }

    /**
     * Returns whether the animation has ended.
     *
     * @param elapsedSeconds seconds since spawn
     * @return {@code true} after the total duration
     */
    public boolean finished(double elapsedSeconds) {
        return elapsedSeconds >= totalDuration;
    }

    /**
     * Returns normalized disappear progress.
     *
     * @param elapsedSeconds seconds since spawn
     * @return progress in {@code [0, 1]}
     */
    public double disappearProgress(double elapsedSeconds) {
        double start = appearDuration + existDuration;
        if (elapsedSeconds <= start) {
            return 0.0;
        }
        return Math.min(1.0, (elapsedSeconds - start) / disappearDuration);
    }

    /**
     * Returns the total duration.
     *
     * @return total seconds
     */
    public double totalDuration() {
        return totalDuration;
    }
}
