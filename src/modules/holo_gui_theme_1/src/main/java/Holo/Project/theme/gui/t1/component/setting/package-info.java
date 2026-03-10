/**
 * Компоненты настроек для GUI Theme 1.
 *
 * <p>Предоставляет визуальные компоненты для редактирования настроек фич:</p>
 * <ul>
 *   <li>{@link CheckboxSettingComponent} — чекбокс для Boolean настроек</li>
 *   <li>{@link SliderSettingComponent} — слайдер для числовых настроек (Value)</li>
 *   <li>{@link SelectSettingComponent} — выпадающий список для enum/Select настроек</li>
 *   <li>{@link ColorSettingComponent} — цветной круг с Color Picker</li>
 * </ul>
 *
 * <h2>Архитектура:</h2>
 * <pre>
 * AbstractSettingComponent (базовый класс)
 *  ├── CheckboxSettingComponent
 *  ├── SliderSettingComponent
 *  ├── SelectSettingComponent
 *  └── ColorSettingComponent
 * </pre>
 *
 * <h2>Вспомогательные компоненты:</h2>
 * <ul>
 *   <li>{@link ResetIconComponent} — иконка сброса к дефолтному значению</li>
 * </ul>
 *
 * <h2>Пример использования:</h2>
 * <pre>{@code
 * Setting<?> setting = feature.settings().get("speed");
 *
 * AbstractSettingComponent component;
 * if (setting instanceof BooleanSetting bs) {
 *     component = new CheckboxSettingComponent(bs);
 * } else if (setting instanceof ValueSetting<?> vs) {
 *     component = new SliderSettingComponent(vs);
 * } else if (setting instanceof SelectSetting<?> ss) {
 *     component = new SelectSettingComponent(ss);
 * }
 *
 * component.setPosition(x, y).setSize(width, height);
 * component.render(context, mouseX, mouseY, delta);
 * }</pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.component.setting;
