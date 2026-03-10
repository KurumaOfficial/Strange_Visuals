/**
 * Интерфейс GUI темы.
 *
 * <p>GUI тема определяет визуальный стиль всех GUI элементов:
 * меню настроек, модальные окна, кнопки и т.д.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.theme;

import org.jetbrains.annotations.NotNull;

public interface GuiTheme {

    /**
     * Уникальный ID темы.
     *
     * <p>Используется для сохранения выбора пользователя.</p>
     *
     * @return ID темы (например, "dark", "light", "holo_blue")
     */
    @NotNull
    String id();

    /**
     * Отображаемое имя темы.
     *
     * @return имя для UI
     */
    @NotNull
    String displayName();

    /**
     * Описание темы (опционально).
     *
     * @return описание или пустая строка
     */
    @NotNull
    default String description() {
        return "";
    }
}
