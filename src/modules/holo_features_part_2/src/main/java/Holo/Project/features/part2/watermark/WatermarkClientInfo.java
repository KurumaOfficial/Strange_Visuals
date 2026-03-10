/**
 * Компоненты клиентского блока Watermark HUD.
 *
 * <p>Маппинг оригинал → RECODE (clientInfo MultiSelectSetting):</p>
 * <ul>
 *   <li>{@code "Icon"}        → {@code ICON}</li>
 *   <li>{@code "Client Name"} → {@code CLIENT_NAME}</li>
 *   <li>{@code "Role"}        → {@code ROLE}</li>
 *   <li>{@code "User"}        → {@code USER}</li>
 * </ul>
 *
 * <p>Порядок ordinal соответствует порядку отображения в watermark.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part2.watermark;

public enum WatermarkClientInfo {

    ICON("Icon"),
    CLIENT_NAME("Client Name"),
    ROLE("Role"),
    USER("User");

    private final String displayName;

    WatermarkClientInfo(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Возвращает читаемое имя компонента (совпадает с оригиналом 1:1).
     *
     * <p>Используется в GUI настроек и при сериализации ({@code SettingSerializer}).</p>
     */
    @Override
    public String toString() {
        return displayName;
    }
}
