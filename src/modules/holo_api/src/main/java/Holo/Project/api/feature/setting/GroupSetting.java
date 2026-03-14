package Holo.Project.api.feature.setting;

import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Настройка-группа для вложенных настроек.
 *
 * <p>Группа настроек (раскрывается в отдельном окне).</p>
 *
 * <p>Может опционально иметь чекбокс для включения/выключения.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public interface GroupSetting extends Setting<Boolean> {

    @Override
    default SettingType type() {
        return SettingType.GROUP;
    }

    /**
     * Вложенные настройки этой группы.
     *
     * @return список настроек
     */
    @NotNull
    List<Setting<?>> children();

    /**
     * Есть ли чекбокс для включения группы.
     *
     * @return true если группа имеет toggle
     */
    boolean hasCheckbox();

    /**
     * Включена ли группа (если есть чекбокс).
     *
     * @return true если включена или если нет чекбокса
     */
    default boolean isEnabled() {
        if (!hasCheckbox()) {
            return true;
        }
        return value() != null && value();
    }

    /**
     * Переключает состояние группы (если есть чекбокс).
     */
    default void toggle() {
        if (hasCheckbox()) {
            setValue(!isEnabled());
        }
    }
}
