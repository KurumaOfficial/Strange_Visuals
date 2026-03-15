package Holo.Project.api.feature.settings;

/**
 * Контракт для настроек Fog фичи.
 *
 * <p>Управление дальностью и цветом тумана (fog).</p>
 *
 * <p>Используется mixin'ом в holo_hooks для получения настроек
 * без прямой зависимости от реализации фичи.</p>
 *
 * <p>Регистрируется в ServiceRegistry при включении фичи.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public interface FogSettings {

    /**
     * Проверяет, включена ли фича.
     *
     * @return true если фича активна
     */
    boolean isEnabled();

    /**
     * Получает дальность тумана.
     *
     * @return дальность в диапазоне [20, 200], default 100
     */
    float getDistance();

    /**
     * Возвращает эффективный ARGB-цвет тумана.
     *
     * <p>Если useCustomFogColor=true — возвращает fogColor из настроек.
     * Иначе — возвращает клиентский акцент-цвет из ThemeColorService.</p>
     *
     * @return цвет в формате ARGB
     */
    int getEffectiveFogColor();
}
