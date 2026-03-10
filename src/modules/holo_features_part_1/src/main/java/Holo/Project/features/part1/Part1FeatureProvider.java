/**
 * Провайдер фич для Part 1.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part1;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureProvider;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class Part1FeatureProvider implements FeatureProvider {

    @Override
    @NotNull
    public List<Feature> provideFeatures() {
        return List.of(
            new LanguageFeature(),
            new NoFireFeature(),
            new HudFeature(),
            new StyleSwitcherFeature(),
            new ThemeFeature()
        );
    }

    @Override
    @NotNull
    public String providerId() {
        return "holo_features_part_1";
    }
}
