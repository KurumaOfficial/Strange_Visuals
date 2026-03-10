/**
 * Сервисный интерфейс для FeatureManager.
 *
 * <p>Предоставляет доступ к управлению фичами из других модулей
 * без прямой зависимости от реализации в holo_core.</p>
 *
 * <p>Модули должны получать этот сервис через {@link Holo.Project.api.service.ServiceRegistry}:</p>
 * <pre>{@code
 * ServiceRegistry registry = HoloCoreAccessor.getInstance().services();
 * Optional<FeatureManagerService> fmOpt = registry.get(FeatureManagerService.class);
 * }</pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature;

import Holo.Project.api.feature.health.HealthStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.Optional;

public interface FeatureManagerService {

    // ═══════════════════════════════════════════════════════════════════════════════
    // QUERY
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Возвращает все зарегистрированные фичи.
     *
     * @return неизменяемая коллекция фич
     */
    @NotNull
    Collection<Feature> getAllFeatures();

    /**
     * Возвращает фичу по ID.
     *
     * @param featureId ID фичи
     * @return Optional с фичей или empty если не найдена
     */
    @NotNull
    Optional<Feature> getFeature(@NotNull String featureId);

    /**
     * Проверяет, существует ли фича с данным ID.
     *
     * @param featureId ID фичи
     * @return true если фича зарегистрирована
     */
    boolean hasFeature(@NotNull String featureId);

    /**
     * Возвращает количество зарегистрированных фич.
     *
     * @return количество фич
     */
    int getFeatureCount();

    // ═══════════════════════════════════════════════════════════════════════════════
    // ENABLE / DISABLE
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Включает фичу.
     *
     * @param featureId ID фичи
     * @return true если успешно включена
     */
    boolean enable(@NotNull String featureId);

    /**
     * Выключает фичу.
     *
     * @param featureId ID фичи
     * @return true если успешно выключена
     */
    boolean disable(@NotNull String featureId);

    /**
     * Переключает состояние фичи (toggle).
     *
     * @param featureId ID фичи
     * @return новое состояние (true = enabled)
     */
    boolean toggle(@NotNull String featureId);

    /**
     * Проверяет, включена ли фича.
     *
     * @param featureId ID фичи
     * @return true если фича включена
     */
    boolean isEnabled(@NotNull String featureId);

    // ═══════════════════════════════════════════════════════════════════════════════
    // HEALTH
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Возвращает статус здоровья фичи.
     *
     * @param featureId ID фичи
     * @return статус здоровья или null если фича не найдена
     */
    @Nullable
    HealthStatus getFeatureStatus(@NotNull String featureId);

    /**
     * Возвращает количество фич со статусом OK.
     *
     * @return количество здоровых фич
     */
    int getHealthyFeatureCount();

    /**
     * Возвращает количество фич со статусом DEGRADED.
     *
     * @return количество degraded фич
     */
    int getDegradedFeatureCount();

    /**
     * Возвращает количество фич со статусом FAILED.
     *
     * @return количество failed фич
     */
    int getFailedFeatureCount();

    // ═══════════════════════════════════════════════════════════════════════════════
    // CATEGORIES
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Возвращает фичи по категории.
     *
     * @param category категория
     * @return коллекция фич в данной категории
     */
    @NotNull
    Collection<Feature> getFeaturesByCategory(@NotNull FeatureCategory category);

    /**
     * Возвращает количество enabled фич.
     *
     * @return количество включённых фич
     */
    int getEnabledFeatureCount();

    // ═══════════════════════════════════════════════════════════════════════════════
    // ITERATION
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Итерирует по всем фичам с их статусами здоровья.
     *
     * @param consumer consumer (featureId, feature, status, sourceModId)
     */
    void forEachWithStatus(@NotNull FeatureStatusConsumer consumer);

    /**
     * Функциональный интерфейс для итерации фич со статусами.
     */
    @FunctionalInterface
    interface FeatureStatusConsumer {
        void accept(
            @NotNull String featureId,
            @NotNull Feature feature,
            @NotNull HealthStatus status,
            @NotNull String sourceModId
        );
    }
}
