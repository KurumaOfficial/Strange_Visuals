package dev.kuruma.features.visuals;

import com.mojang.blaze3d.pipeline.RenderTarget;
import dev.kuruma.api.client.LatePasses;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.render.WorldFogBlur;
import dev.kuruma.render.frame.DeferredWorld;
import net.minecraft.client.Minecraft;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The distance-masked style 5 blur, independent of vanilla atmospheric fog. It blurs the world either in the late
 * stage of the frame, after the clouds, the precipitation and the particles (ADR-0360), or, with {@code latelayers}
 * off, in vanilla's main pass, where it blurs the terrain and the entities and the mod's own world drawing stays sharp.
 */
public final class FogBlurFeature extends Feature {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/fogblur");
    private static final long RETRY_AFTER_NANOS = 5_000_000_000L;

    private final FloatSetting strength = settings().steppedFloat("strength", 6, 1, 20, 1);
    private final FloatSetting distance = settings().when(() -> !dof()).steppedFloat("distance", 50, 0, 200, 10);
    private final BooleanSetting linearSampling = settings().bool("linearsampling", true);
    private final BooleanSetting lateLayers = settings().bool("latelayers", true);
    /**
     * Whether the mod's own world drawing (marks, trajectories, damage numbers, outlines, effects) is blurred with the
     * world. Off by default: it is drawn after the blur and stays sharp (ADR-0379). Only the late blur has a say: the
     * early one runs before the mod's drawing and leaves it sharp anyway.
     */
    private final BooleanSetting blurGeometry = settings().when(lateLayers::get).bool("blurgeometry", false);
    private final BooleanSetting rainbow = settings().when(() -> !dof()).bool("rainbow", false);
    private final ColorSetting color = settings().when(() -> !dof() && !rainbow.get()).color("color", 0x4178AAFF);
    private final FloatSetting rainbowOpacity = settings().when(() -> !dof() && rainbow.get()).steppedFloat("rainbowopacity", 30, 1, 100, 1);
    private final FloatSetting rainbowSaturation = settings().when(() -> !dof() && rainbow.get()).steppedFloat("rainbowsaturation", 70, 0, 100, 1);
    private final FloatSetting rainbowBrightness = settings().when(rainbow::get)
        .steppedFloat("rainbowbrightness", 100, 0, 100, 1);

    // Depth of field (the ninth style's Ambience, ADR-0314): sharp around the focus, blurred in front and behind.
    private final BooleanSetting depthOfField = settings().bool("depthoffield", false);
    private final BooleanSetting focusAuto = settings().when(depthOfField::get).bool("focusauto", true);
    private final FloatSetting focusDistance = settings().when(depthOfField::get)
        .steppedFloat("focusdistance", 12, 1, 100, 1);
    private final FloatSetting focusRange = settings().when(depthOfField::get).steppedFloat("focusrange", 4, 0.5f, 40, 0.5f);
    private final FloatSetting focusTransition = settings().when(depthOfField::get)
        .steppedFloat("focustransition", 16, 1, 80, 1);
    private final BooleanSetting focusNear = settings().when(depthOfField::get).bool("focusnear", true);

    private final WorldFogBlur renderer = new WorldFogBlur();
    private final WorldRender.DepthEffect lateBlur = this::render;
    private final WorldRender.DepthEffect sharpDraw = this::drawSharp;
    private ServiceRegistry services;
    private WorldFogBlur.Look look;
    private long retryAt;
    private boolean warned;
    private float focused = Float.NaN;
    private long focusedAt;
    private WorldFogBlur.Look focusedLook;
    private WorldFogBlur.Look focusedBase;

    public FogBlurFeature() {
        super("fogblur", FeatureCategory.VISUALS);
        settingList().forEach(setting -> setting.addListener(ignored -> updateLook()));
        lateLayers.addListener(ignored -> place());
        blurGeometry.addListener(ignored -> place());
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        updateLook();
        focused = Float.NaN;
        focusedAt = 0;
        retryAt = 0;
        warned = false;
        this.services = services;
        place();
    }

    /**
     * Puts the blur where the setting says: in the late stage, or in the main pass. Nothing is held while off. In the
     * late stage the mod's own world drawing waits for the blur and is drawn after it, unless it is to be blurred too.
     */
    private void place() {
        if (services == null) {
            return;
        }
        Overrides overrides = services.require(Overrides.class);
        LatePasses late = services.require(LatePasses.class);
        WorldRender world = services.require(WorldRender.class);
        if (lateLayers.get()) {
            overrides.clear(OverrideSlots.FOG_BLUR);
            late.add(LatePasses.Stage.BLUR, lateBlur);
            keepGeometrySharp(late, world, !blurGeometry.get());
        } else {
            late.remove(lateBlur);
            keepGeometrySharp(late, world, false);
            overrides.set(OverrideSlots.FOG_BLUR, this::render);
        }
    }

    private void keepGeometrySharp(LatePasses late, WorldRender world, boolean sharp) {
        world.deferToLate(this, sharp);
        if (sharp) {
            late.add(LatePasses.Stage.AFTER_BLUR, sharpDraw);
        } else {
            late.remove(sharpDraw);
        }
    }

    /** Draws the world drawing the main pass held back, over the blurred world. */
    private void drawSharp(RenderTarget target, float far, float yaw, float pitch) {
        DeferredWorld.instance().draw(services.require(WorldRender.class));
    }

    @Override
    public void onTick(ServiceRegistry services) {
        // Improved Transparency composites after the main pass: only the late stage can blur its result.
        if (Minecraft.getInstance().level == null || !lateLayers.get() && Minecraft.useShaderTransparency()) {
            renderer.close();
        }
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Overrides.class).clear(OverrideSlots.FOG_BLUR);
        services.require(LatePasses.class).remove(lateBlur);
        keepGeometrySharp(services.require(LatePasses.class), services.require(WorldRender.class), false);
        this.services = null;
        Minecraft.getInstance().execute(() -> {
            renderer.close();
            DeferredWorld.instance().close();
        });
    }

    private void render(RenderTarget target, float far, float yaw, float pitch) {
        if (retryAt != 0 && System.nanoTime() - retryAt < 0) {
            return;
        }
        try {
            renderer.render(target, depthOfField.get() ? focusedLook() : look, far, yaw, pitch);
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

    private boolean dof() {
        return depthOfField.get();
    }

    /** Smooths a focus distance towards {@code target} over about a fifth of a second. */
    static float follow(float current, float target, float seconds) {
        if (Float.isNaN(current)) {
            return target;
        }
        return current + (target - current) * (1.0f - (float) Math.exp(-Math.max(0.0f, seconds) / 0.2f));
    }

    /**
     * The look with the focus of this frame. While the focus holds still (a fixed distance, or the aim on one point) the look of
     * the frame before is handed back and nothing is made (ADR-0449, audit item P-07); a moving focus makes two small objects
     * per frame, as before.
     */
    private WorldFogBlur.Look focusedLook() {
        float distance = focusDistanceNow();
        WorldFogBlur.Look made = withFocus(look, focusedBase, focusedLook, distance, focusRange.get(), focusTransition.get(),
            focusNear.get());
        focusedLook = made;
        focusedBase = look;
        return made;
    }

    /**
     * {@code cached} when it is {@code base} (the very object it was made from, {@code cachedBase}) with exactly this focus,
     * else {@code base} with a new focus. Makes nothing in the first case.
     */
    static WorldFogBlur.Look withFocus(WorldFogBlur.Look base, WorldFogBlur.Look cachedBase, WorldFogBlur.Look cached,
                                       float distance, float range, float transition, boolean near) {
        if (cached != null && base == cachedBase) {
            WorldFogBlur.Focus held = cached.focus();
            if (held.distance() == distance && held.range() == range && held.transition() == transition && held.near() == near) {
                return cached;
            }
        }
        return base.withFocus(new WorldFogBlur.Focus(distance, range, transition, near));
    }

    /** The focus distance of this frame, smoothed towards the aim or the setting. */
    private float focusDistanceNow() {
        float wanted = focusDistance.get();
        Minecraft minecraft = Minecraft.getInstance();
        if (focusAuto.get() && minecraft.hitResult != null && minecraft.hitResult.getType() != net.minecraft.world.phys.HitResult.Type.MISS
            && minecraft.getCameraEntity() != null) {
            wanted = (float) Math.min(100.0, minecraft.hitResult.getLocation().distanceTo(minecraft.getCameraEntity().getEyePosition()));
        }
        long now = System.nanoTime();
        focused = follow(focused, wanted, focusedAt == 0 ? 0.0f : (now - focusedAt) / 1e9f);
        focusedAt = now;
        return focused;
    }

    private void updateLook() {
        look = new WorldFogBlur.Look(strength.get(), distance.get(), linearSampling.get(), color.get(),
            rainbow.get() && !depthOfField.get(),
            rainbowOpacity.get() / 100, rainbowSaturation.get() / 100, rainbowBrightness.get() / 100);
    }
}
