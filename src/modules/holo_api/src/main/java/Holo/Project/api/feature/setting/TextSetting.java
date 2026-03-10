/**
 * Настройка текстового поля.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting;

/**
 * Настройка для текстового ввода.
 */
public interface TextSetting extends Setting<String> {

    @Override
    default SettingType type() {
        return SettingType.TEXT;
    }

    /**
     * Максимальная длина текста.
     *
     * @return максимальная длина или -1 если без ограничений
     */
    int maxLength();

    /**
     * Минимальная длина текста.
     *
     * @return минимальная длина (0 по умолчанию)
     */
    default int minLength() {
        return 0;
    }

    /**
     * Placeholder текст (подсказка когда поле пустое).
     *
     * @return placeholder или пустая строка
     */
    String placeholder();

    /**
     * Проверяет, пустое ли значение.
     *
     * @return true если null или пустая строка
     */
    default boolean isEmpty() {
        String val = value();
        return val == null || val.isEmpty();
    }
}
