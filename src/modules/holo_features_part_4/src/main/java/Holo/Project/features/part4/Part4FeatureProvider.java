package Holo.Project.features.part4;

import Holo.Project.api.feature.Feature;
import Holo.Project.api.feature.FeatureProvider;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * FeatureProvider для Part 4 (CrossHair, Trinket).
 *
 * <p>Лимит: 10 фич на провайдер.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public final class Part4FeatureProvider implements FeatureProvider {

    @Override
    @NotNull
    public List<Feature> provideFeatures() {
        return List.of(
            new CrossHairFeature(),        // F020 — CrossHair (HUD)
            new TrinketFeature()           // F049 — Trinket (OTHER)
        );
    }
}
