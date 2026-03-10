/**
 * Фабрика для создания компонентов настроек.
 *
 * <p>Автоматически определяет тип настройки и создаёт
 * соответствующий визуальный компонент.</p>
 *
 * <p>Поддерживаемые типы:</p>
 * <ul>
 *   <li>{@link BooleanSetting} → {@link CheckboxSettingComponent}</li>
 *   <li>{@link ValueSetting} → {@link SliderSettingComponent}</li>
 *   <li>{@link SelectSetting} → {@link SelectSettingComponent}</li>
 *   <li>{@link MultiSelectSetting} → {@link MultiSelectSettingComponent}</li>
 *   <li>{@link ColorSetting} → {@link ColorSettingComponent}</li>
 *   <li>{@link MultiColorSetting} → {@link MultiColorSettingComponent}</li>
 *   <li>{@link BindSetting} → {@link BindSettingComponent}</li>
 *   <li>{@link TextSetting} → {@link TextSettingComponent}</li>
 *   <li>{@link GroupSetting} → {@link GroupSettingComponent}</li>
 *   <li>{@link ButtonSetting} → {@link ButtonSettingComponent}</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component.setting;

import Holo.Project.api.feature.setting.BindSetting;
import Holo.Project.api.feature.setting.BooleanSetting;
import Holo.Project.api.feature.setting.ButtonSetting;
import Holo.Project.api.feature.setting.ColorSetting;
import Holo.Project.api.feature.setting.GroupSetting;
import Holo.Project.api.feature.setting.MultiColorSetting;
import Holo.Project.api.feature.setting.MultiSelectSetting;
import Holo.Project.api.feature.setting.SelectSetting;
import Holo.Project.api.feature.setting.Setting;
import Holo.Project.api.feature.setting.TextSetting;
import Holo.Project.api.feature.setting.ValueSetting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Фабрика компонентов настроек.
 */
public final class SettingComponentFactory {

    private SettingComponentFactory() {
        throw new AssertionError("No instances");
    }

    /**
     * Создаёт визуальный компонент для настройки.
     *
     * @param setting настройка
     * @return компонент или null если тип не поддерживается
     */
    @Nullable
    public static AbstractSettingComponent create(@NotNull Setting<?> setting) {
        // Boolean → Checkbox
        if (setting instanceof BooleanSetting booleanSetting) {
            return new CheckboxSettingComponent(booleanSetting);
        }

        // Value (Number) → Slider
        if (setting instanceof ValueSetting<?> valueSetting) {
            return new SliderSettingComponent(valueSetting);
        }

        // Select (Enum) → Select dropdown
        if (setting instanceof SelectSetting<?> selectSetting) {
            return new SelectSettingComponent(selectSetting);
        }

        // MultiSelect (множественный выбор)
        if (setting instanceof MultiSelectSetting<?> multiSelectSetting) {
            return new MultiSelectSettingComponent(multiSelectSetting);
        }

        // Color (один цвет)
        if (setting instanceof ColorSetting colorSetting) {
            return new ColorSettingComponent(colorSetting);
        }

        // MultiColor (несколько цветов)
        if (setting instanceof MultiColorSetting multiColorSetting) {
            return new MultiColorSettingComponent(multiColorSetting);
        }

        // Bind (привязка клавиши)
        if (setting instanceof BindSetting bindSetting) {
            return new BindSettingComponent(bindSetting);
        }

        // Text (текстовое поле)
        if (setting instanceof TextSetting textSetting) {
            return new TextSettingComponent(textSetting);
        }

        // Group (группа вложенных настроек)
        if (setting instanceof GroupSetting groupSetting) {
            return new GroupSettingComponent(groupSetting);
        }

        // Button (кнопка-действие)
        if (setting instanceof ButtonSetting buttonSetting) {
            return new ButtonSettingComponent(buttonSetting);
        }

        // Неизвестный тип
        return null;
    }

    /**
     * Проверяет, поддерживается ли тип настройки.
     *
     * @param setting настройка
     * @return true если можно создать компонент
     */
    public static boolean isSupported(@NotNull Setting<?> setting) {
        return setting instanceof BooleanSetting
            || setting instanceof ValueSetting<?>
            || setting instanceof SelectSetting<?>
            || setting instanceof MultiSelectSetting<?>
            || setting instanceof ColorSetting
            || setting instanceof MultiColorSetting
            || setting instanceof BindSetting
            || setting instanceof TextSetting
            || setting instanceof GroupSetting
            || setting instanceof ButtonSetting;
    }
}
