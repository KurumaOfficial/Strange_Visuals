/**
 * Реализация сервисов главного меню.
 *
 * <h2>ВАЖНО:</h2>
 * <p>Реализация {@link Holo.Project.api.mainmenu.MainMenuService} живёт здесь,
 * в {@code holo_mainmenu}, а НЕ в {@code holo_core}.</p>
 *
 * <p>Это критически важно для соблюдения модульной архитектуры:</p>
 * <ul>
 *   <li>{@code holo_core} НЕ зависит от {@code holo_mainmenu}</li>
 *   <li>{@code holo_hooks} НЕ зависит от {@code holo_mainmenu}</li>
 *   <li>Связь через {@code ServiceRegistry} в рантайме</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.mainmenu.service;
