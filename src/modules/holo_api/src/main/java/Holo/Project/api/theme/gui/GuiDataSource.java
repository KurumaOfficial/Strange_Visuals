/**
 * Источник данных для GUI тем.
 *
 * <p>Доступен через ServiceRegistry.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.theme.gui;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.List;

public interface GuiDataSource {

    /**
     * Все фичи (модули) для отображения в GUI.
     */
    @NotNull
    Collection<Feature> features();

    /**
     * Категории для группировки.
     */
    @NotNull
    List<FeatureCategory> categories();

    /**
     * Описание фичи (если доступно).
     */
    @Nullable
    String description(@NotNull Feature feature);
}
