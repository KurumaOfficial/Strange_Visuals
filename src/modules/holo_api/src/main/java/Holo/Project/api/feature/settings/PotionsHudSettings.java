/**
 * Контракт для настроек Potions HUD.
 *
 * <p>Используется HUD theme renderers для получения актуальных настроек
 * без прямой зависимости от реализации {@code PotionsFeature}.</p>
 *
 * <p>Регистрируется в {@link Holo.Project.api.service.ServiceRegistry}
 * во время {@code PotionsFeature.onRegister(...)}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

public interface PotionsHudSettings {

    /**
     * @return true если заголовок должен отображаться
     */
    boolean showHeader();

    /**
     * @return true если заголовок должен быть темнее основного тела HUD
     */
    boolean darkenHeader();

    /**
     * @return true если уровни эффектов должны отображаться римскими цифрами
     */
    boolean romanNumerals();

    /**
     * @return true если полезные/вредные эффекты должны быть окрашены по типу
     */
    boolean coloredEffects();
}