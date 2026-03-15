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
            new StyleSwitcherFeature(),
            new ThemeFeature(),
            new IconsFeature(),       // F021: Icons HUD module
            new AspectRatioFeature(), // F043: AspectRatio OTHER module
            new FogFeature(),         // F035: Fog VISUAL module
            new HitSoundsFeature(),   // F046: HitSounds OTHER module
            new BalancerFeature(),    // F050: Balancer MCTIERS module
            new GpsFeature()          // F036: Gps WORLD module
        );
    }

    @Override
    @NotNull
    public String providerId() {
        return "holo_features_part_1";
    }
}
