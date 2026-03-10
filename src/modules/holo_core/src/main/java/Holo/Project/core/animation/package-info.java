/**
 * Пакет реализаций системы анимаций Holo (Core).
 *
 * <p>Содержит конкретные реализации API-интерфейсов из {@code holo_api.animation}:</p>
 * <ul>
 *   <li>{@link AnimationImpl} — реализует {@link Holo.Project.api.animation.Animation}</li>
 *   <li>{@link AnimationFactoryImpl} — реализует {@link Holo.Project.api.animation.AnimationFactory},
 *       регистрируется в ServiceRegistry при старте Core</li>
 * </ul>
 *
 * <h2>Типичное использование (через API):</h2>
 * <pre>{@code
 * // Получить фабрику через ServiceRegistry
 * AnimationFactory factory = services.require(AnimationFactory.class);
 *
 * // Создать анимации через фабрику
 * Animation hover = factory.hover();
 * hover.setDirection(isHovered ? Direction.FORWARDS : Direction.BACKWARDS);
 * float alpha = hover.getOutputFloat();
 *
 * // Или через утилиту Animations в GUI-темах
 * Animation expand = Animations.expand();
 * }</pre>
 *
 * <h2>Длительности в оригинальном GUI Holo:</h2>
 * <ul>
 *   <li>Hover: 200ms</li>
 *   <li>Selection/Toggle: 200ms</li>
 *   <li>Expand/Collapse: 350ms</li>
 *   <li>Window appear/close: 300ms</li>
 *   <li>Scroll: 200ms</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.animation;
