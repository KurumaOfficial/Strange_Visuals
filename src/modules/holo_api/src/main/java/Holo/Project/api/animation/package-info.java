/**
 * Animation API для Holo Visuals.
 *
 * <p>Предоставляет контракты для анимаций GUI/HUD:</p>
 * <ul>
 *   <li>{@link Holo.Project.api.animation.Animation} — интерфейс анимации</li>
 *   <li>{@link Holo.Project.api.animation.AnimationFactory} — фабрика анимаций</li>
 *   <li>{@link Holo.Project.api.animation.Direction} — направление воспроизведения</li>
 *   <li>{@link Holo.Project.api.animation.EasingFunction} — функции плавности</li>
 * </ul>
 *
 * <h2>Использование:</h2>
 * <pre>{@code
 * // Получить фабрику из ServiceRegistry
 * AnimationFactory factory = services.require(AnimationFactory.class);
 *
 * // Создать анимацию
 * Animation hover = factory.hover();
 * hover.setDirection(Direction.FORWARDS);
 *
 * // В render loop
 * float alpha = hover.getOutputFloat();
 * }</pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.animation;
