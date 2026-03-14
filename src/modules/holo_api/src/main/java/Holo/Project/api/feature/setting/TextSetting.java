package Holo.Project.api.feature.setting;

/**
 * Настройка текстового поля.
 *
 * <p>Настройка для текстового ввода.</p>
 *
 * @author Kuruma
 * @since 4.0.0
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
