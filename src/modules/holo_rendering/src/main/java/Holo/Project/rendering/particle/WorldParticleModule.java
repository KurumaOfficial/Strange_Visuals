/**
 * WorldParticleModule — интерфейс-мост между HitParticlesFeature (holo_features_part_3)
 * и WorldParticleBatchRenderer (holo_rendering).
 *
 * <p>Используется для передачи параметров цвета и анимации из фичи в рендерер
 * без нарушения модульной границы — holo_rendering не зависит от holo_api.</p>
 *
 * <h2>Паттерн:</h2>
 * <pre>
 *   HitParticlesFeature implements WorldParticleModule {
 *       &#64;Override public String getColorMode() { return colorMode.getValue(); }
 *       ...
 *   }
 * </pre>
 *
 * @author Kuruma (порт паттерна из {@code padej.holo.modules.particles.HitParticles})
 * @since 4.0.0
 */
package Holo.Project.rendering.particle;

public interface WorldParticleModule {

    /**
     * Режим цвета: {@code "Sync"} (использует цвет игрока/сущности)
     * или {@code "Custom"} (кастомные цвета).
     */
    String getColorMode();

    /**
     * Режим анимации цвета: {@code "Wave"} или {@code "Vertex"}.
     */
    String getColorAnimation();

    /**
     * Кастомные цвета в формате ARGB (1..4 цвета).
     * Возвращает массив размером 1-4.
     */
    int[] getCustomColors();

    /**
     * Текущий цвет темы (для режима "Sync").
     * Вычисляется в feature-слое через ThemeColorService.
     */
    int getSyncColor();

    /**
     * Цвет исцеления (для текстового режима "Text").
     */
    int getHealColor();

    /**
     * Цвет урона (для текстового режима "Text").
     */
    int getDamageColor();
}
