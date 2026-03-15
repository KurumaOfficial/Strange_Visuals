/**
 * HitSoundsSettings — интерфейс настроек HitSounds для использования в миксинах.
 *
 * <p>Позволяет {@link Holo.Project.hooks.mixin.MixinClientWorld} изменять громкость
 * vanilla звуков атаки без прямой зависимости от реализации фичи.</p>
 *
 * <h2>Vanilla-звуки, регулируемые этим интерфейсом:</h2>
 * <ul>
 *   <li>{@code ENTITY_PLAYER_ATTACK_SWEEP} — sweepVolume (широкий удар)</li>
 *   <li>{@code ENTITY_PLAYER_ATTACK_CRIT} — critVolume (крит)</li>
 *   <li>{@code ENTITY_PLAYER_ATTACK_KNOCKBACK} — knockbackVolume (откидывание)</li>
 * </ul>
 *
 * <h2>Оригинальный контракт (1:1):</h2>
 * <ul>
 *   <li>{@code HitSounds.getSweepVolume().getValue()} → {@code getSweepVolume()}</li>
 *   <li>{@code HitSounds.getCritVolume().getValue()} → {@code getCritVolume()}</li>
 *   <li>{@code HitSounds.getKnockbackVolume().getValue()} → {@code getKnockbackVolume()}</li>
 * </ul>
 *
 * <p>Реализуется классом {@code HitSoundsFeature}.
 * Регистрируется в {@code ServiceRegistry} при вызове {@code onRegister}.
 * Доступ: {@code HoloCoreAccessor → services().get(HitSoundsSettings.class)}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

public interface HitSoundsSettings {

    /**
     * Проверяет, включена ли фича HitSounds.
     *
     * <p>1:1: {@code HitSounds.isEnabled()}</p>
     *
     * @return true если фича активна
     */
    boolean isEnabled();

    /**
     * Возвращает множитель громкости для звука ENTITY_PLAYER_ATTACK_SWEEP.
     *
     * <p>1:1: {@code HitSounds.getSweepVolume().getValue()}</p>
     * <p>Default: 1.0, range [0.0, 2.0]</p>
     *
     * @return float множитель громкости
     */
    float getSweepVolume();

    /**
     * Возвращает множитель громкости для звука ENTITY_PLAYER_ATTACK_CRIT.
     *
     * <p>1:1: {@code HitSounds.getCritVolume().getValue()}</p>
     * <p>Default: 1.0, range [0.0, 2.0]</p>
     *
     * @return float множитель громкости
     */
    float getCritVolume();

    /**
     * Возвращает множитель громкости для звука ENTITY_PLAYER_ATTACK_KNOCKBACK.
     *
     * <p>1:1: {@code HitSounds.getKnockbackVolume().getValue()}</p>
     * <p>Default: 1.0, range [0.0, 2.0]</p>
     *
     * @return float множитель громкости
     */
    float getKnockbackVolume();
}
