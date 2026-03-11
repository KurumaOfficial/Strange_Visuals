/**
 * Service interface for HotBar HUD settings.
 *
 * <p>Реализуется {@code HotBarFeature} и регистрируется в ServiceRegistry.
 * Используется из {@code MixinInGameHud} (статус-бары, оверлей, XP уровень)
 * и {@code HotBarHudRenderer} (визуал слотов, биндов).</p>
 *
 * <h2>Соответствие оригиналу (1:1):</h2>
 * <pre>
 * HotBar.getStatusBarsMode()   → statusBarsMode()
 * HotBar.getShowBinds()        → showBinds()
 * HotBar.getBarsGlow()         → barsGlow()
 * HotBar.getBarsText()         → barsText()
 * HotBar.getExperienceBar()    → experienceBar()
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.hud;

public interface HotBarHudSettings {

    /**
     * Режим статус-баров.
     *
     * <p>1:1 с {@code statusBarsMode} SelectSetting оригинала.</p>
     *
     * @return "Default" — использовать ванильные HP/голод/воздух бары;
     *         "Bars" — кастомные стилизованные бары
     */
    String statusBarsMode();

    /**
     * Показывать клавиши биндов слотов хотбара.
     *
     * <p>1:1 с {@code showBinds} BooleanSetting оригинала, default=false.</p>
     *
     * @return true если нужно отображать клавиши (1, 2, ..., F и т.п.)
     */
    boolean showBinds();

    /**
     * Glow-эффект на заполненной части статус-баров.
     *
     * <p>1:1 с {@code barsGlow} BooleanSetting оригинала, default=true.
     * Видимо только если {@link #statusBarsMode()} == "Bars".</p>
     *
     * @return true если рисовать мягкое свечение за заполненным баром
     */
    boolean barsGlow();

    /**
     * Числовые значения на барах (HP/голод/воздух/броня).
     *
     * <p>1:1 с {@code barsText} BooleanSetting оригинала, default=true.
     * Видимо только если {@link #statusBarsMode()} == "Bars".</p>
     *
     * @return true если рисовать текст значений поверх баров
     */
    boolean barsText();

    /**
     * Полоска прогресса опыта (custom XP bar) в Bars-режиме.
     *
     * <p>1:1 с {@code experienceBar} BooleanSetting оригинала, default=false.
     * Видимо только если {@link #statusBarsMode()} == "Bars".</p>
     *
     * @return true если рисовать кастомную XP progress bar
     */
    boolean experienceBar();
}
