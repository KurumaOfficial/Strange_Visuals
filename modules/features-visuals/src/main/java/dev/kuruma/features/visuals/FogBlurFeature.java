package dev.kuruma.features.visuals;

import com.mojang.blaze3d.pipeline.RenderTarget;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.render.WorldFogBlur;
import net.minecraft.client.Minecraft;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** The distance-masked style 5 blur, independent of vanilla atmospheric fog. */
public final class FogBlurFeature extends Feature {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/fogblur");
    private static final long RETRY_AFTER_NANOS = 5_000_000_000L;

    private final FloatSetting strength = settings().steppedFloat("strength", 6, 1, 20, 1);
    private final FloatSetting distance = settings().steppedFloat("distance", 50, 0, 200, 10);
    private final BooleanSetting linearSampling = settings().bool("linearsampling", true);
    private final BooleanSetting rainbow = settings().bool("rainbow", false);
    private final ColorSetting color = settings().when(() -> !rainbow.get()).color("color", 0x4178AAFF);
    private final FloatSetting rainbowOpacity = settings().when(rainbow::get).steppedFloat("rainbowopacity", 30, 1, 100, 1);
    private final FloatSetting rainbowSaturation = settings().when(rainbow::get).steppedFloat("rainbowsaturation", 70, 0, 100, 1);
    private final FloatSetting rainbowBrightness = settings().when(rainbow::get)
        .steppedFloat("rainbowbrightness", 100, 0, 100, 1);

    private final WorldFogBlur renderer = new WorldFogBlur();
    private WorldFogBlur.Look look;
    private long retryAt;
    private boolean warned;

    public FogBlurFeature() {
        super("fogblur", FeatureCategory.VISUALS);
        settingList().forEach(setting -> setting.addListener(ignored -> updateLook()));
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        updateLook();
        retryAt = 0;
        warned = false;
        services.require(Overrides.class).set(OverrideSlots.FOG_BLUR, this::render);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (Minecraft.getInstance().level == null || Minecraft.useShaderTransparency()) {
            renderer.close();
        }
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Overrides.class).clear(OverrideSlots.FOG_BLUR);
        Minecraft.getInstance().execute(renderer::close);
    }

    private void render(RenderTarget target, float far, float yaw, float pitch) {
        if (retryAt != 0 && System.nanoTime() - retryAt < 0) {
            return;
        }
        try {
            renderer.render(target, look, far, yaw, pitch);
            retryAt = 0;
            warned = false;
        } catch (RuntimeException failure) {
            retryAt = System.nanoTime() + RETRY_AFTER_NANOS;
            if (!warned) {
                LOGGER.warn("Fog Blur failed, retrying after a delay", failure);
                warned = true;
            }
            renderer.close();
        }
    }

    private void updateLook() {
        look = new WorldFogBlur.Look(strength.get(), distance.get(), linearSampling.get(), color.get(), rainbow.get(),
            rainbowOpacity.get() / 100, rainbowSaturation.get() / 100, rainbowBrightness.get() / 100);
    }
}
