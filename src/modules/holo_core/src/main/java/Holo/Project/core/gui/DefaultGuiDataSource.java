/**
 * Базовый источник данных для GUI тем.
 *
 * <p>Адаптер над FeatureManager.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.gui;

import Holo.Project.api.feature.DescribedFeature;
import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureCategory;
import Holo.Project.api.theme.gui.GuiDataSource;
import Holo.Project.core.feature.FeatureManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public final class DefaultGuiDataSource implements GuiDataSource {

    private final FeatureManager featureManager;

    public DefaultGuiDataSource(@NotNull FeatureManager featureManager) {
        this.featureManager = Objects.requireNonNull(featureManager, "featureManager cannot be null");
    }

    @Override
    @NotNull
    public Collection<Feature> features() {
        // FeatureCategory.HUD зарезервирован как внутренний маркер (S48).
        // HUD-фичи (Armor, Potions, Watermark и т.д.) используют FeatureCategory.CLIENT
        // и отображаются в CLIENT-вкладке GUI как отдельные модули (1:1 с оригиналом).
        // Фильтр страхует от случайного использования FeatureCategory.HUD в будущем.
        return featureManager.getAllFeatures().stream()
            .filter(f -> f.category() != FeatureCategory.HUD)
            .collect(Collectors.toList());
    }

    @Override
    @NotNull
    public List<FeatureCategory> categories() {
        // Стабильный порядок категорий
        EnumSet<FeatureCategory> available = EnumSet.noneOf(FeatureCategory.class);
        for (Feature feature : features()) {
            available.add(feature.category());
        }
        List<FeatureCategory> ordered = new ArrayList<>();
        for (FeatureCategory category : FeatureCategory.values()) {
            if (available.contains(category)) {
                ordered.add(category);
            }
        }
        return ordered;
    }

    @Override
    @Nullable
    public String description(@NotNull Feature feature) {
        if (feature instanceof DescribedFeature described) {
            return described.description();
        }
        return null;
    }
}
