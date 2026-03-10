/**
 * Дополнительный контракт для фич с описанием.
 *
 * <p>Используется GUI темами для ModuleDescription.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature;

import org.jetbrains.annotations.NotNull;

public interface DescribedFeature {

    /**
     * Описание фичи для GUI.
     *
     * @return описание
     */
    @NotNull
    String description();
}
