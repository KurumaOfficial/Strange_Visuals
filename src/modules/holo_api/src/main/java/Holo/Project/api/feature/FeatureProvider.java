/**
 * Провайдер фич для регистрации через entrypoint.
 *
 * <p>Каждый модуль с фичами реализует этот интерфейс и регистрирует
 * его через entrypoint "holo:features" в fabric.mod.json:</p>
 *
 * <pre>{@code
 * "entrypoints": {
 *   "holo:features": ["Holo.Project.features.part1.Part1FeatureProvider"]
 * }
 * }</pre>
 *
 * <p>FeatureManager автоматически обнаруживает все провайдеры через
 * FabricLoader и регистрирует предоставленные фичи.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 * @see Feature
 */
package Holo.Project.api.feature;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface FeatureProvider {

    /**
     * Ключ entrypoint для регистрации провайдеров фич.
     */
    String ENTRYPOINT_KEY = "holo:features";

    /**
     * Возвращает список фич, предоставляемых этим провайдером.
     *
     * <p>Вызывается один раз при загрузке. Возвращённые фичи
     * регистрируются в FeatureManager.</p>
     *
     * @return неизменяемый список фич, никогда не null
     */
    @NotNull
    List<Feature> provideFeatures();

    /**
     * ID провайдера для логирования и диагностики.
     *
     * <p>По умолчанию возвращает имя класса.</p>
     *
     * @return ID провайдера
     */
    @NotNull
    default String providerId() {
        return getClass().getSimpleName();
    }
}
