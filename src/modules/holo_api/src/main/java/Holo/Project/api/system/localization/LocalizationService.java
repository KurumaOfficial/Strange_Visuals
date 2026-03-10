/**
 * Сервис локализации.
 *
 * <p>Используется в GUI для получения локализованных строк
 * без прямой зависимости на реализацию.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.system.localization;

import org.jetbrains.annotations.NotNull;

public interface LocalizationService {

    /**
     * Получает локализованную строку по ключу.
     *
     * @param key ключ локализации
     * @return локализованная строка или key, если не найдена
     */
    @NotNull
    String get(@NotNull String key);

    /**
     * Форматирует локализованную строку.
     *
     * @param key ключ локализации
     * @param args аргументы
     * @return отформатированная строка
     */
    @NotNull
    String format(@NotNull String key, @NotNull Object... args);

    /**
     * Проверяет наличие перевода.
     *
     * @param key ключ локализации
     * @return true если перевод найден
     */
    boolean has(@NotNull String key);

    /**
     * Переключает активный язык мода.
     *
     * <p>Вызывается {@code LanguageFeature} при изменении настройки или при загрузке
     * конфига. Перезагружает таблицу переводов для указанной локали.<br>
     * Английский всегда загружается как fallback-слой.</p>
     *
     * <p>Допустимые коды: {@code "en_us"}, {@code "ru_ru"} (и любые, для которых
     * существует {@code assets/holo_core/lang/<locale>.ini}).</p>
     *
     * @param locale код локали Minecraft в нижнем регистре (например {@code "en_us"})
     */
    void setLanguage(@NotNull String locale);
}
