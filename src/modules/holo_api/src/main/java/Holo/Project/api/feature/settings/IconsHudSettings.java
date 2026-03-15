package Holo.Project.api.feature.settings;

/**
 * Контракт настроек модуля Icons.
 *
 * <h2>Маппинг 1:1 с оригиналом (Icons.java):</h2>
 * <pre>
 * showIcons    — BooleanSetting, default=true   → showIcons()
 * coloredIcons — BooleanSetting, default=true   → coloredIcons()
 * iconGradient — BooleanSetting, default=true   → iconGradient()
 *                (visible: coloredIcons)
 * </pre>
 *
 * <h2>Логика цвета иконок (getIconColor):</h2>
 * <pre>
 * !coloredIcons                   → TEXT_COLOR (0xFFCCCCCC)
 * coloredIcons &amp;&amp; iconGradient    → ThemeColorService.getClientColorFade(HUD, themeId, 8)
 * coloredIcons &amp;&amp; !iconGradient   → ThemeColorService.getClientColor(HUD, themeId)
 * </pre>
 *
 * <h2>Использование:</h2>
 * <p>Регистрируется в ServiceRegistry при загрузке {@code IconsFeature}.
 * HUD-рендереры получают через {@code HoloCoreAccessor → services().get(IconsHudSettings.class)}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 * @see Holo.Project.features.part1.IconsFeature
 */
public interface IconsHudSettings {

    /**
     * Проверяет, включён ли модуль Icons.
     *
     * <p>Если false — иконки не показываются независимо от {@link #showIcons()}.</p>
     *
     * @return true если модуль активен
     */
    boolean isEnabled();

    /**
     * Настройка видимости иконок.
     *
     * <p>1:1: {@code showIcons} (default=true).</p>
     *
     * @return true если иконки должны отображаться
     */
    boolean showIcons();

    /**
     * Настройка цветных иконок.
     *
     * <p>1:1: {@code coloredIcons} (default=true).</p>
     *
     * @return true если иконки должны окрашиваться в цвет клиента
     */
    boolean coloredIcons();

    /**
     * Настройка градиента цвета иконок.
     *
     * <p>1:1: {@code iconGradient} (default=true).
     * Актуально только если {@link #coloredIcons()} = true.</p>
     *
     * @return true если использовать анимированный fade-градиент
     */
    boolean iconGradient();

    /**
     * Вычисляет и возвращает итоговый цвет иконок.
     *
     * <h3>Алгоритм (1:1 с оригинальным getIconColor()):</h3>
     * <ul>
     *   <li>{@code !coloredIcons} → 0xFFCCCCCC (текстовый цвет)</li>
     *   <li>{@code coloredIcons &amp;&amp; iconGradient} → fade-цвет клиента (offset=8)</li>
     *   <li>{@code coloredIcons &amp;&amp; !iconGradient} → основной цвет клиента</li>
     * </ul>
     *
     * @return ARGB цвет иконок
     */
    int getIconColor();
}
