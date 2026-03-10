/**
 * Система всплывающих окон для GUI Theme 1.
 *
 * <p>Предоставляет:</p>
 * <ul>
 *   <li>{@link WindowManager} — менеджер окон (singleton)</li>
 *   <li>{@link AbstractWindow} — базовый класс окна с анимацией и перетаскиванием</li>
 *   <li>{@link ColorWindow} — окно выбора цвета (Color Picker)</li>
 * </ul>
 *
 * <h2>Пример использования:</h2>
 * <pre>{@code
 * // Открытие ColorWindow
 * ColorWindow colorWindow = new ColorWindow(
 *     () -> setting.getColor(),
 *     color -> setting.setColor(color),
 *     "Primary Color"
 * );
 * colorWindow.position(mouseX + 10, mouseY + 10);
 * WindowManager.getInstance().add(colorWindow);
 *
 * // Закрытие окна
 * WindowManager.getInstance().close(colorWindow);
 * }</pre>
 *
 * <h2>Z-ordering:</h2>
 * <p>Последнее кликнутое окно автоматически перемещается на верх стека.</p>
 *
 * <h2>Анимации:</h2>
 * <ul>
 *   <li>Открытие: scale 0→1 (200ms decelerate)</li>
 *   <li>Закрытие: scale 1→0 (200ms decelerate)</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.window;
