package Holo.Project.api.feature.settings;

/**
 * Контракт для настроек NoFire фичи.
 *
 * <p>Настройки отображения огня на экране игрока.</p>
 *
 * <p>Используется mixin'ом в holo_hooks для получения настроек
 * без прямой зависимости от реализации фичи.</p>
 *
 * <p>Регистрируется в ServiceRegistry при включении фичи.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public interface NoFireSettings {

    /**
     * Проверяет, включена ли фича.
     *
     * @return true если фича активна
     */
    boolean isEnabled();

    /**
     * Проверяет, нужно ли полностью скрыть огонь.
     *
     * @return true если огонь должен быть скрыт
     */
    boolean shouldHideFire();

    /**
     * Получает смещение огня по вертикали.
     *
     * <p>Используется только если {@link #shouldHideFire()} = false.</p>
     *
     * @return смещение в диапазоне [-0.5, 0.0]
     */
    float getYOffset();

    /**
     * Получает прозрачность огня.
     *
     * <p>Используется только если {@link #shouldHideFire()} = false.</p>
     *
     * @return прозрачность в диапазоне [0.0, 1.0]
     */
    float getFireAlpha();
}
