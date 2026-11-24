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
import dev.kuruma.api.client.WorldProjection;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.render.CameraMotionBlur;
import dev.kuruma.render.ColorGrade;
import dev.kuruma.render.ScreenFilter;
import dev.kuruma.render.ScreenMotionBlur;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import org.joml.Matrix4f;
import org.joml.Vector3d;

/**
 * Strange Visuals' Screen Filters: brightness, contrast, saturation, exposure, gamma, vignette,
 * grain and a tint over the world image, the GUI left untouched. While every setting is neutral
 * nothing is drawn; any change also turns on the reference's exposure curve.
 *
 * <p>Motion blur has two kinds: {@link MotionBlurKind#FRAMES} blends the world and hand with the
 * frames before them after the hand is drawn; {@link MotionBlurKind#CAMERA} smears the world alone,
 * before the hand, along the path each pixel took as the camera moved (ADR-0090).
 *
 * <p>Colour grading ({@code grading}) runs after the filters: exposure in stops, vibrance and a
 * multiplied tint (ADR-0093).
 *
 * <p>The reference's "Убавление цветов" and "Повышение контраста" only held settings that nothing
 * read; their saturation, brightness, contrast and gamma are all here.
 */
public final class ScreenFiltersFeature extends Feature implements HandPass.Listener {

    /** How motion blur is made: from the frames before, or from the camera's motion. */
    public enum MotionBlurKind { FRAMES, CAMERA }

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

    private final BooleanSetting grading = settings().bool("grading", false);
    private final ColorSetting gradingTint = settings().when(grading::get).color("gradingtint", 0xFFFFFFFF);
    private final FloatSetting vibrance = settings().when(grading::get).steppedFloat("vibrance", 0.0f, -1.0f, 1.0f, 0.01f);
    private final FloatSetting gradingExposure = settings().when(grading::get)
        .steppedFloat("gradingexposure", 0.0f, -2.0f, 2.0f, 0.05f);

    private final BooleanSetting motionBlur = settings().bool("motionblur", false);
    private final EnumSetting<MotionBlurKind> motionKind = settings().when(motionBlur::get)
        .enumValue("motionblurkind", MotionBlurKind.class, MotionBlurKind.FRAMES);
    private final FloatSetting motionIntensity = settings()
        .when(() -> motionBlur.get() && motionKind.value() == MotionBlurKind.FRAMES)
        .steppedFloat("motionblurintensity", 50f, 5f, 90f, 5f);
    private final FloatSetting cameraStrength = settings()
        .when(() -> motionBlur.get() && motionKind.value() == MotionBlurKind.CAMERA)
        .steppedFloat("camerablurstrength", 50f, 1f, 100f, 1f);

    private final ScreenFilter.Params params = new ScreenFilter.Params();
    private final ScreenMotionBlur motion = new ScreenMotionBlur();
    private final CameraMotionBlur cameraBlur = new CameraMotionBlur();
    private final Matrix4f viewProjection = new Matrix4f();
    private final Vector3d camera = new Vector3d();
    private final Consumer<Boolean> motionListener = enabled -> {
        if (!enabled) {
            Minecraft.getInstance().execute(this::closeMotion);
        }
    };
    private final Consumer<MotionBlurKind> kindListener = kind -> Minecraft.getInstance().execute(this::closeMotion);
    private HandPass pass;
    private Overrides overrides;
    private WorldProjection projection;
    private Object cameraWorld;

    public ScreenFiltersFeature() {
        super("screenfilters", FeatureCategory.OTHER);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        pass = services.require(HandPass.class);
        overrides = services.require(Overrides.class);
        projection = services.require(WorldProjection.class);
        pass.add(this);
        motionBlur.addListener(motionListener);
        motionKind.addListener(kindListener);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        motionBlur.removeListener(motionListener);
        motionKind.removeListener(kindListener);
        if (pass != null) {
            pass.remove(this);
        }
        Minecraft.getInstance().execute(() -> {
            closeMotion();
            ScreenFilter.release();
        });
    }

    private void closeMotion() {
        motion.close();
        cameraBlur.close();
        cameraWorld = null;
    }

    private boolean frameBlur() {
        return motionBlur.get() && motionKind.value() == MotionBlurKind.FRAMES;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (frameBlur()) {
            motion.observeWorld(Minecraft.getInstance().level);
        }
    }

    @Override
    public void beforeHand() {
        if (!motionBlur.get() || motionKind.value() != MotionBlurKind.CAMERA) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.level == null || EffectLimits.of(overrides).skipScreenFilters()) {
            cameraBlur.close();
            cameraWorld = null;
            return;
        }
        if (cameraWorld != minecraft.level) {
            // A new world starts from a still camera, as a teleport does.
            cameraWorld = minecraft.level;
            cameraBlur.reset();
        }
        if (projection.lastFrame(viewProjection, camera)) {
            cameraBlur.apply(viewProjection, camera, cameraStrength.get());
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
        if (frameBlur()) {
            motion.observeWorld(minecraft.level);
            ScreenFilter.apply(params, motion, motionIntensity.get() / 100f);
        } else {
            ScreenFilter.apply(params);
        }
        if (grading.get()) {
            ColorGrade.apply(gradingTint.get(), vibrance.get(), gradingExposure.get());
        }
    }
}
