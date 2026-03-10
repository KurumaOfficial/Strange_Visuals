/**
 * Компоненты системного блока Watermark HUD.
 *
 * <p>Маппинг оригинал → RECODE (systemInfo MultiSelectSetting):</p>
 * <ul>
 *   <li>{@code "FPS"}       → {@code FPS} (выбран по умолчанию)</li>
 *   <li>{@code "Server IP"} → {@code SERVER_IP}</li>
 *   <li>{@code "Ping"}      → {@code PING}</li>
 *   <li>{@code "Memory"}    → {@code MEMORY}</li>
 *   <li>{@code "CPU"}       → {@code CPU}</li>
 * </ul>
 *
 * <p>Порядок ordinal соответствует порядку отображения в watermark.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part2.watermark;

public enum WatermarkSystemInfo {

    FPS("FPS"),
    SERVER_IP("Server IP"),
    PING("Ping"),
    MEMORY("Memory"),
    CPU("CPU");

    private final String displayName;

    WatermarkSystemInfo(String displayName) {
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
