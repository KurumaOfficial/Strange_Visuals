/**
 * Interpolation — интерфейс функции интерполяции.
 *
 * <p>1:1 порт оригинального {@code padej.holo.base.util.animation.Interpolation}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.rendering.animation;

public interface Interpolation {

    /**
     * Интерполирует значение.
     *
     * @param progress прогресс [0.0 .. 1.0]
     * @return интерполированное значение [0.0 .. 1.0+]
     */
    double interpolate(double progress);

    /**
     * Название интерполяции (для GUI).
     *
     * @return имя (например, "Bounce")
     */
    String getName();
}
