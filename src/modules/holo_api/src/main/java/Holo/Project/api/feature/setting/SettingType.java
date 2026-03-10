/**
 * Типы настроек для GUI и сериализации.
 *
 * <p>Соответствует типам из оригинала 1:1.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting;

public enum SettingType {
    /** Вкл/выкл (boolean) */
    BOOLEAN,

    /** Числовое значение с диапазоном */
    VALUE,

    /** Один цвет (ARGB) */
    COLOR,

    /** Несколько цветов (градиент) */
    MULTI_COLOR,

    /** Выбор одного варианта */
    SELECT,

    /** Выбор нескольких вариантов */
    MULTI_SELECT,

    /** Текстовое поле */
    TEXT,

    /** Привязка клавиши */
    BIND,

    /** Группа настроек */
    GROUP,

    /** Кнопка (действие) */
    BUTTON
}
