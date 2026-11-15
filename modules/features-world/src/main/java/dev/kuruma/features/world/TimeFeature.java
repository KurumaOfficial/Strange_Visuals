package dev.kuruma.features.world;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.FloatSetting;
import java.util.function.Consumer;

/**
 * Time: pins the time of day.
 *
 * <p>The reference's {@code Time} module: the setting is in hours of the day clock, 0-24 (default
 * 12), and its whole part times 1000 is the day time in ticks - 0 sunrise, 6 noon, 12 sunset,
 * 18 midnight.
 */
public final class TimeFeature extends Feature {

    /** Day-time ticks per hour of the setting. */
    static final long TICKS_PER_HOUR = 1000L;

    private final FloatSetting time = settings().floating("time", 12.0f, 0.0f, 24.0f);
    private final Consumer<Float> applyListener = value -> apply();
    private Overrides overrides;

    public TimeFeature() {
        super("time", FeatureCategory.WORLD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        time.addListener(applyListener);
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        time.removeListener(applyListener);
        if (overrides != null) {
            overrides.clear(OverrideSlots.DAY_TIME);
        }
        overrides = null;
    }

    /** The day time the setting stands for, in ticks. */
    static long dayTime(float hours) {
        return (long) hours * TICKS_PER_HOUR;
    }

    private void apply() {
        if (overrides != null) {
            overrides.set(OverrideSlots.DAY_TIME, dayTime(time.get()));
        }
    }
}
