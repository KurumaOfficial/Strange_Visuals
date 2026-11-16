package dev.kuruma.features.world;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.FloatSetting;
import java.util.function.Consumer;

/**
 * Strange Visuals' Item Physics: dropped items stop bobbing and turning and lie flat on the ground
 * at a smaller scale; in the air they spin flat.
 */
public final class ItemPhysicsFeature extends Feature {

    private final FloatSetting scale = settings().floating("itemscale", 0.75f, 0.3f, 1.0f);
    private final Consumer<Float> applyListener = value -> apply();
    private Overrides overrides;

    public ItemPhysicsFeature() {
        super("itemphysics", FeatureCategory.WORLD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        scale.addListener(applyListener);
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        scale.removeListener(applyListener);
        if (overrides != null) {
            overrides.clear(OverrideSlots.ITEM_PHYSICS);
        }
        overrides = null;
    }

    private void apply() {
        if (overrides != null) {
            overrides.set(OverrideSlots.ITEM_PHYSICS, scale.get());
        }
    }
}
