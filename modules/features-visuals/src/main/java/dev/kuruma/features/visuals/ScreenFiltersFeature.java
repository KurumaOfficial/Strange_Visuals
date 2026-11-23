package dev.kuruma.features.visuals;

import dev.kuruma.api.client.HandPass;
import dev.kuruma.api.client.OverrideSlots.EffectLimits;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.render.ScreenFilter;
import dev.kuruma.render.ScreenMotionBlur;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;

/**
 * Strange Visuals' Screen Filters: brightness, contrast, saturation, exposure, gamma, vignette,
 * grain and a tint over the world image, the GUI left untouched. While every setting is neutral
 * nothing is drawn; any change also turns on the reference's exposure curve.
 *
 * <p>The reference's "Убавление цветов" and "Повышение контраста" only held settings that nothing
 * read; their saturation, brightness, contrast and gamma are all here.
 */
public final class ScreenFiltersFeature extends Feature implements HandPass.Listener {

    private final FloatSetting saturation = settings().floating("saturation", 1.0f, 0.0f, 2.2f);
    private final FloatSetting exposure = settings().floating("exposure", 1.0f, 0.3f, 2.3f);
    private final FloatSetting gamma = settings().floating("gamma", 1.0f, 0.4f, 2.2f);
    private final FloatSetting contrast = settings().floating("contrast", 1.0f, 0.4f, 2.0f);
    private final FloatSetting brightness = settings().floating("brightness", 0.0f, -0.4f, 0.4f);
    private final FloatSetting vignette = settings().floating("vignette", 0.0f, 0.0f, 1.0f);
    private final FloatSetting grain = settings().floating("grain", 0.0f, 0.0f, 1.0f);
    private final BooleanSetting tint = settings().bool("tint", false);
    private final ColorSetting tintColor = settings().when(() -> tint.get()).color("tintcolor", 0xFFFFEBD2);
    private final FloatSetting tintStrength = settings().when(() -> tint.get()).floating("tintstrength", 0.12f, 0.0f, 1.0f);

    private final BooleanSetting motionBlur = settings().bool("motionblur", false);
    private final FloatSetting motionIntensity = settings().when(motionBlur::get)
        .steppedFloat("motionblurintensity", 50f, 5f, 90f, 5f);

    private final ScreenFilter.Params params = new ScreenFilter.Params();
    private final ScreenMotionBlur motion = new ScreenMotionBlur();
    private final Consumer<Boolean> motionListener = enabled -> {
        if (!enabled) {
            Minecraft.getInstance().execute(motion::close);
        }
    };
    private HandPass pass;
    private Overrides overrides;

    public ScreenFiltersFeature() {
        super("screenfilters", FeatureCategory.OTHER);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        pass = services.require(HandPass.class);
        overrides = services.require(Overrides.class);
        pass.add(this);
        motionBlur.addListener(motionListener);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        motionBlur.removeListener(motionListener);
        if (pass != null) {
            pass.remove(this);
        }
        Minecraft.getInstance().execute(() -> {
            motion.close();
            ScreenFilter.release();
        });
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (motionBlur.get()) {
            motion.observeWorld(Minecraft.getInstance().level);
        }
    }

    @Override
    public void afterHand() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.level == null || EffectLimits.of(overrides).skipScreenFilters()) {
            motion.close();
            return;
        }
        params.saturation = saturation.get();
        params.exposure = exposure.get();
        params.gamma = gamma.get();
        params.contrast = contrast.get();
        params.brightness = brightness.get();
        params.vignette = vignette.get();
        params.grain = grain.get();
        params.tint = tintColor.get();
        params.tintStrength = tint.get() ? tintStrength.get() : 0;
        if (motionBlur.get()) {
            motion.observeWorld(minecraft.level);
            ScreenFilter.apply(params, motion, motionIntensity.get() / 100f);
        } else {
            ScreenFilter.apply(params);
        }
    }
}
