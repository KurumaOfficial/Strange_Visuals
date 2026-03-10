/**
 * Реализация AnimationFactory.
 *
 * <p>Создаёт анимации с различными easing-функциями.
 * Регистрируется в ServiceRegistry при инициализации Core.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.animation;

import Holo.Project.api.animation.Animation;
import Holo.Project.api.animation.AnimationFactory;
import Holo.Project.api.animation.EasingFunction;
import org.jetbrains.annotations.NotNull;

public final class AnimationFactoryImpl implements AnimationFactory {

    /**
     * Singleton instance.
     */
    public static final AnimationFactoryImpl INSTANCE = new AnimationFactoryImpl();

    private AnimationFactoryImpl() {
        // Singleton
    }

    @Override
    @NotNull
    public Animation create(int durationMs, double targetValue, @NotNull EasingFunction easingFunction) {
        return new AnimationImpl(durationMs, targetValue, easingFunction);
    }
}
