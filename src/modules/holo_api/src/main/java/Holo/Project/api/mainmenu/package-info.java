/**
 * API для главного меню и экрана загрузки Holo.
 *
 * <h2>Архитектура:</h2>
 * <ul>
 *   <li>Интерфейсы живут здесь ({@code holo_api})</li>
 *   <li>Реализация — в {@code holo_mainmenu}</li>
 *   <li>Миксины в {@code holo_hooks} получают сервис через {@code ServiceRegistry}</li>
 * </ul>
 *
 * <h2>Зависимости (Gradle):</h2>
 * <pre>
 * holo_api      ← (все модули)
 * holo_core     → holo_api
 * holo_mainmenu → holo_api  (регистрирует MainMenuService)
 * holo_hooks    → holo_api, holo_core (НЕ зависит от holo_mainmenu!)
 * </pre>
 *
 * <p>Это позволяет {@code holo_hooks} подменять TitleScreen без
 * прямой зависимости от {@code holo_mainmenu}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.mainmenu;
