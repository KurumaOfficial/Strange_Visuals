/**
 * Настройка типа boolean (вкл/выкл).
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting;

public interface BooleanSetting extends Setting<Boolean> {

    @Override
    default SettingType type() {
        return SettingType.BOOLEAN;
    }

    /**
     * Проверяет, включена ли настройка.
     *
     * @return true если включена
     */
    default boolean isEnabled() {
        return Boolean.TRUE.equals(value());
    }

    /**
     * Переключает значение.
     */
    default void toggle() {
        setValue(!value());
    }
}
