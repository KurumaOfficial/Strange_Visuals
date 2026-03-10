/**
 * Контракт для настроек Watermark HUD.
 *
 * <p>Используется HUD theme renderers для получения актуальных настроек
 * без прямой зависимости от реализации {@code WatermarkFeature}.</p>
 *
 * <p>Регистрируется в {@link Holo.Project.api.service.ServiceRegistry}
 * во время {@code WatermarkFeature.onRegister(...)}.</p>
 *
 * <h2>Маппинг оригинала (Watermark.java):</h2>
 * <pre>
 * style (SelectSetting)              →  style()
 * showBackground (BooleanSetting)    →  showBackground()
 * coloredSeparators (BooleanSetting) →  coloredSeparators()
 * separatorGradient (BooleanSetting) →  separatorGradient()
 * clientInfo + systemInfo combined   →  activeComponents()
 * </pre>
 *
 * <h2>activeComponents() format:</h2>
 * <p>Возвращает display-имена активных компонентов в порядке ordinal:
 * Icon → Client Name → Role → User → FPS → Server IP → Ping → Memory → CPU.
 * Рендерер сам фильтрует компоненты по этому сету.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import java.util.Set;

public interface WatermarkHudSettings {

    /**
     * @return стиль отображения (Mono или Split)
     */
    WatermarkStyle style();

    /**
     * @return true если под компонентами должен отображаться полупрозрачный фон
     */
    boolean showBackground();

    /**
     * @return true если разделители должны быть окрашены в цвет клиента
     *         (только для {@link WatermarkStyle#MONO})
     */
    boolean coloredSeparators();

    /**
     * @return true если цвет разделителей должен быть в виде градиента
     *         (только когда {@link #coloredSeparators()} == true)
     */
    boolean separatorGradient();

    /**
     * Возвращает display-имена активных компонентов (объединение clientInfo + systemInfo).
     *
     * <p>Пример: {@code ["FPS", "Server IP"]} — активны только эти два компонента.<br>
     * Пустой Set означает что watermark ничего не показывает.</p>
     *
     * <p>Рендерер должен отображать компоненты в стандартном порядке:<br>
     * Icon → Client Name → Role → User → FPS → Server IP → Ping → Memory → CPU</p>
     *
     * @return неизменяемый набор display-имён активных компонентов
     */
    Set<String> activeComponents();
}
