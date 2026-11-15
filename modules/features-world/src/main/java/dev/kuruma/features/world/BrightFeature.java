package dev.kuruma.features.world;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.FloatSetting;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;

/**
 * Brightness: raises the vanilla gamma to the level of the setting while the feature is on.
 *
 * <p>This is deliberately the whole implementation. Vanilla already reads {@code options.gamma()}
 * when it builds the light texture, so the feature writes the option and pays nothing per frame: no
 * mixin, no shadow state, no extra uniform. The value the user had before is captured on the first
 * enable and restored on disable, so turning the feature off leaves the client exactly as it was —
 * the option itself is not part of the Kuruma config.
 *
 * <p>Only the client option is touched: the world, the light map and every other visual decision
 * stay vanilla's.
 */
public final class BrightFeature extends Feature {

    /** Default of {@code bright}: the maximum gamma vanilla allows. */
    public static final float DEFAULT_LEVEL = 1.0f;

    private final FloatSetting level = settings().floating("bright", DEFAULT_LEVEL, 0.0f, 1.0f);
    private final Consumer<Float> applyLevel = this::apply;
    private Double previousGamma;

    public BrightFeature() {
        super("bright", FeatureCategory.WORLD);
    }

    @Override
    public boolean enabledByDefault() {
        return false;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        OptionInstance<Double> gamma = Minecraft.getInstance().options.gamma();
        if (previousGamma == null) {
            previousGamma = gamma.get();
        }
        level.addListener(applyLevel);
        apply(level.get());
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        level.removeListener(applyLevel);
        if (previousGamma != null) {
            Minecraft.getInstance().options.gamma().set(previousGamma);
        }
    }

    private void apply(float value) {
        Minecraft.getInstance().options.gamma().set((double) value);
    }
}
