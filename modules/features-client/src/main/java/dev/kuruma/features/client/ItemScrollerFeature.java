package dev.kuruma.features.client;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.IntSetting;
import java.util.function.Consumer;

/**
 * Strange Visuals' Item Scroller: in container screens, scrolling over a stack or dragging over
 * stacks with shift held moves them as a shift-click does. Speed 1 waits 210 ms between moves,
 * each step 20 ms less, never under 15 ms.
 */
public final class ItemScrollerFeature extends Feature {

    private final IntSetting speed = settings().integer("speed", 1, 1, 10);
    private final Consumer<Integer> applyListener = value -> apply();
    private Overrides overrides;

    public ItemScrollerFeature() {
        super("itemscroller", FeatureCategory.CLIENT);
    }

    /** The least milliseconds between two moves at {@code speed}, as the reference. */
    static long delay(int speed) {
        return Math.max(15L, Math.round(230.0f - Math.max(1, speed) * 20.0f));
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        speed.addListener(applyListener);
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        speed.removeListener(applyListener);
        if (overrides != null) {
            overrides.clear(OverrideSlots.ITEM_SCROLLER);
        }
        overrides = null;
    }

    private void apply() {
        if (overrides != null) {
            overrides.set(OverrideSlots.ITEM_SCROLLER, delay(speed.get()));
        }
    }
}
