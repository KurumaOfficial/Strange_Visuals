/**
 * Провайдер анимаций для GUI Theme 1.
 *
 * <p>Получает AnimationFactory из ServiceRegistry и предоставляет
 * удобные методы для создания анимаций без прямой зависимости от holo_core.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.util;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.AnimationFactory;
import Holo.Project.api.animation.Direction;
import Holo.Project.api.animation.EasingFunction;
import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.util.HoloLogger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Утилита для создания анимаций в GUI Theme 1.
 *
 * <p>Использует ленивую инициализацию для получения AnimationFactory.</p>
 */
public final class Animations {

    private static final AnimationFactory FALLBACK_FACTORY = new FallbackAnimationFactory();

    @Nullable
    private static AnimationFactory factory;

    /** Rate-limit flag: логируем fallback только один раз */
    private static boolean fallbackLogged = false;

    private Animations() {
        throw new AssertionError("No instances");
    }

    /**
     * Получает AnimationFactory.
     *
     * @return фабрика анимаций
     */
    @NotNull
    private static AnimationFactory factory() {
        if (factory == null) {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core != null && core.isInitialized()) {
                factory = core.services().get(AnimationFactory.class).orElse(null);
            }
        }

        if (factory == null) {
            // Fallback — создаём простую реализацию с логированием (rate-limited)
            if (!fallbackLogged) {
                HoloLogger.warn("AnimationFactory not available in ServiceRegistry, " +
                    "using fallback implementation (animations may be simplified)");
                fallbackLogged = true;
            }
            return FALLBACK_FACTORY;
        }

        return factory;
    }

    // ═══════════════════════════════════════════════════════════════
    // Factory методы (делегируют к AnimationFactory)
    // ═══════════════════════════════════════════════════════════════

    /**
     * Создаёт анимацию с заданными параметрами.
     */
    @NotNull
    public static Animation create(int durationMs, double targetValue, @NotNull EasingFunction easing) {
        return factory().create(durationMs, targetValue, easing);
    }

    /**
     * Создаёт анимацию с замедлением.
     */
    @NotNull
    public static Animation decelerate(int durationMs, double targetValue) {
        return factory().decelerate(durationMs, targetValue);
    }

    /**
     * Создаёт анимацию с замедлением и единичным значением.
     */
    @NotNull
    public static Animation decelerate(int durationMs) {
        return factory().decelerate(durationMs);
    }

    /**
     * Создаёт анимацию для hover-эффекта (200ms).
     */
    @NotNull
    public static Animation hover() {
        return factory().hover();
    }

    /**
     * Создаёт анимацию для selection (200ms).
     */
    @NotNull
    public static Animation selection() {
        return factory().selection();
    }

    /**
     * Создаёт анимацию для expand/collapse (350ms).
     */
    @NotNull
    public static Animation expand() {
        return factory().expand();
    }

    /**
     * Создаёт анимацию для появления окна (300ms).
     */
    @NotNull
    public static Animation window() {
        return factory().window();
    }

    /**
     * Создаёт анимацию для скролла (200ms).
     */
    @NotNull
    public static Animation scroll() {
        return factory().scroll();
    }

    /**
     * Создаёт линейную анимацию с единичным значением.
     *
     * @param durationMs длительность в мс
     */
    @NotNull
    public static Animation linear(int durationMs) {
        return factory().linear(durationMs);
    }

    // ═══════════════════════════════════════════════════════════════
    // Fallback реализация (если Core ещё не инициализирован)
    // ═══════════════════════════════════════════════════════════════

    /**
     * Простая fallback реализация AnimationFactory.
     */
    private static final class FallbackAnimationFactory implements AnimationFactory {
        @Override
        @NotNull
        public Animation create(int durationMs, double targetValue, @NotNull EasingFunction easingFunction) {
            return new SimpleAnimation(durationMs, targetValue, easingFunction);
        }
    }

    /**
     * Простая реализация Animation для fallback.
     */
    private static final class SimpleAnimation implements Animation {
        private final int durationMs;
        private final double targetValue;
        private final EasingFunction easingFunction;
        private Direction direction = Direction.FORWARDS;
        private long startTimeMs = System.currentTimeMillis();

        SimpleAnimation(int durationMs, double targetValue, EasingFunction easingFunction) {
            this.durationMs = Math.max(1, durationMs);
            this.targetValue = targetValue;
            this.easingFunction = easingFunction;
        }

        @Override
        public double getOutput() {
            long elapsed = System.currentTimeMillis() - startTimeMs;
            double rawProgress = Math.min(1.0, (double) elapsed / durationMs);
            double easedProgress = easingFunction.apply(rawProgress);

            if (direction == Direction.FORWARDS) {
                return isFinished() ? targetValue : easedProgress * targetValue;
            } else {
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
            return (System.currentTimeMillis() - startTimeMs) >= durationMs;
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
                long elapsed = System.currentTimeMillis() - startTimeMs;
                long remaining = Math.max(0, durationMs - elapsed);
                this.startTimeMs = System.currentTimeMillis() - remaining;
                this.direction = direction;
            }
            return this;
        }

        @Override
        @NotNull
        public Animation setDuration(int durationMs) {
            // Immutable in fallback
            return this;
        }

        @Override
        @NotNull
        public Animation setValue(double value) {
            // Immutable in fallback
            return this;
        }

        @Override
        @NotNull
        public Animation setEasing(@NotNull EasingFunction easing) {
            // Immutable in fallback
            return this;
        }

        @Override
        @NotNull
        public Animation reset() {
            this.startTimeMs = System.currentTimeMillis();
            return this;
        }
    }
}
