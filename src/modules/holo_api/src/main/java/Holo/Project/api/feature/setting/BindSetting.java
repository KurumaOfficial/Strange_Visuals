package Holo.Project.api.feature.setting;

/**
 * Настройка привязки клавиши.
 *
 * <p>Настройка для привязки клавиши (keybind).</p>
 *
 * <p>Значение — код клавиши GLFW (или -1 если не назначено).</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public interface BindSetting extends Setting<Integer> {

    @Override
    default SettingType type() {
        return SettingType.BIND;
    }

    /**
     * Возвращает код привязанной клавиши.
     *
     * @return код клавиши GLFW или -1 если не назначено
     */
    default int key() {
        return value() != null ? value() : -1;
    }

    /**
     * Устанавливает код привязанной клавиши.
     *
     * @param key код клавиши GLFW или -1 для сброса
     */
    void setKey(int key);

    /**
     * Проверяет, назначена ли клавиша.
     *
     * @return true если клавиша назначена (не -1)
     */
    default boolean isBound() {
        return key() >= 0;
    }

    /**
     * Сбрасывает привязку клавиши.
     */
    default void unbind() {
        setKey(-1);
    }
}
