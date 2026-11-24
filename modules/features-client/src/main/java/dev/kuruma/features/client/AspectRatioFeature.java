package dev.kuruma.features.client;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import java.util.function.Consumer;

/**
 * Aspect ratio: projects the world with a ratio of the player's choice, stretching or squeezing it
 * horizontally.
 *
 * <p>The reference's {@code AspectRatio} module: either a preset (16:9 by default) or a free factor
 * from 0.5 to 1.5 (default 1.0), which is used as the ratio itself. The ratio goes into the
 * {@link OverrideSlots#ASPECT_RATIO} slot. Style 2, style 4 and style 5 each expose their own
 * adjustable ratio as a preset, and so does the sixth style, whose ratio runs from 0.5 to 3.0 in
 * hundredths. With "smooth change" on, the ratio glides to each new value over a quarter of a
 * second, starting from the window's own ratio when the feature is turned on (ADR-0100).
 */
public final class AspectRatioFeature extends Feature {

    private final GroupSetting group = settings().group("main");
    private final BooleanSetting usePreset = settings().in(group).bool("usepreset", false);
    private final EnumSetting<AspectPreset> preset =
        settings().in(group).when(usePreset::get).enumValue("preset", AspectPreset.class, AspectPreset.WIDE_16_9);
    private final FloatSetting factor = settings().in(group).when(() -> !usePreset.get()).floating("factor", 1.0f, 0.5f, 1.5f);
    /** Style 2's custom ratio, width by height, with its range and default. */
    private final FloatSetting customRatio = settings().in(group)
        .when(() -> usePreset.get() && preset.value() == AspectPreset.CUSTOM).floating("customratio", 2.0f, 1.0f, 3.0f);
    private final FloatSetting stretchStrength = settings().in(group)
        .when(() -> usePreset.get() && preset.value() == AspectPreset.STYLE4)
        .floating("stretchstrength", 1.0f, 0.1f, 10.0f, 1);
    private final FloatSetting style5Ratio = settings().in(group)
        .when(() -> usePreset.get() && preset.value() == AspectPreset.STYLE5)
        .steppedFloat("style5ratio", 1.75f, 0.1f, 5.0f, 0.05f);
    private final FloatSetting style6Ratio = settings().in(group)
        .when(() -> usePreset.get() && preset.value() == AspectPreset.STYLE6)
        .steppedFloat("style6ratio", 1.78f, 0.5f, 3.0f, 0.01f);
    private final BooleanSetting smooth = settings().in(group).bool("smooth", false);
    private final RatioTransition transition = new RatioTransition(System::nanoTime);
    private final Consumer<Object> applyListener = value -> apply();
    private Overrides overrides;

    public AspectRatioFeature() {
        super("aspectratio", FeatureCategory.OTHER);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        usePreset.addListener(applyListener);
        preset.addListener(applyListener);
        factor.addListener(applyListener);
        customRatio.addListener(applyListener);
        stretchStrength.addListener(applyListener);
        style5Ratio.addListener(applyListener);
        style6Ratio.addListener(applyListener);
        smooth.addListener(applyListener);
        if (smooth.get()) {
            transition.restartFromWindow(ratio());
        } else {
            transition.snap(ratio());
        }
        overrides.set(OverrideSlots.ASPECT_RATIO, transition);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        usePreset.removeListener(applyListener);
        preset.removeListener(applyListener);
        factor.removeListener(applyListener);
        customRatio.removeListener(applyListener);
        stretchStrength.removeListener(applyListener);
        style5Ratio.removeListener(applyListener);
        style6Ratio.removeListener(applyListener);
        smooth.removeListener(applyListener);
        if (overrides != null) {
            overrides.clear(OverrideSlots.ASPECT_RATIO);
        }
        overrides = null;
    }

    /** The ratio the world is projected with. */
    float ratio() {
        if (!usePreset.get()) {
            return factor.get();
        }
        return switch (preset.value()) {
            case CUSTOM -> customRatio.get();
            case STYLE4 -> stretchStrength.get();
            case STYLE5 -> style5Ratio.get();
            case STYLE6 -> style6Ratio.get();
            default -> preset.value().ratio();
        };
    }

    private void apply() {
        if (overrides == null) {
            return;
        }
        if (smooth.get()) {
            transition.glide(ratio());
        } else {
            transition.snap(ratio());
        }
    }
}
