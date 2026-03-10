/**
 * Стиль отображения Watermark HUD.
 *
 * <p>Маппинг оригинал → RECODE:</p>
 * <ul>
 *   <li>{@code "Mono"}  → {@code MONO}  — все компоненты в одной горизонтальной строке
 *                          с разделителями (сепараторами)</li>
 *   <li>{@code "Split"} → {@code SPLIT} — каждый компонент в отдельном боксе</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

public enum WatermarkStyle {

    MONO("Mono"),
    SPLIT("Split");

    private final String displayName;

    WatermarkStyle(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Читаемое имя варианта (1:1 с оригиналом).
     *
     * <p>Используется в GUI настроек и сериализации.</p>
     */
    @Override
    public String toString() {
        return displayName;
    }
}
