/**
 * Провайдер фич для Part 3.
 *
 * <p>Текущие фичи:</p>
 * <ul>
 *   <li>F040 HitBubbles — 3D-пузыри при ударе</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.features.part3;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureProvider;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class Part3FeatureProvider implements FeatureProvider {

    @Override
    @NotNull
    public List<Feature> provideFeatures() {
        return List.of(
            new HitBubblesFeature()  // F040 — HitBubbles (PARTICLES/OTHER)
        );
    }
}
