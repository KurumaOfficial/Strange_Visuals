package dev.kuruma.features.client;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.ZoomCamera;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

/** Held optical zoom with style 4, style 5 and sixth-style (ADR-0100) transitions. */
public final class ZoomFeature extends Feature implements ZoomCamera {
    enum Mode { STYLE4, STYLE5, STYLE6 }

    private final KeyBindSetting key = settings().keyBind("key", GLFW.GLFW_KEY_C);
    private final EnumSetting<Mode> mode = settings().enumValue("mode", Mode.class, Mode.STYLE4);
    private final IntSetting fov = settings().when(this::style4Mode)
        .integer("fov", 30, ZoomMotion.MIN_FOV, ZoomMotion.UNZOOMED_FOV);
    private final FloatSetting speed = settings().when(this::style4Mode)
        .steppedFloat("speed", 4.0f, 1.0f, 15.0f, 0.5f);
    private final BooleanSetting wheel = settings().when(this::style4Mode).bool("wheel", true);
    private final IntSetting wheelStep = settings().when(() -> style4Mode() && wheel.get())
        .integer("wheelstep", 5, 1, 20);
    private final FloatSetting strength = settings().when(() -> mode.value() == Mode.STYLE5)
        .steppedFloat("style5strength", 0.80f, Style5ZoomMotion.MIN_STRENGTH, Style5ZoomMotion.MAX_STRENGTH, 0.01f);
    private final FloatSetting smoothness = settings().when(() -> mode.value() == Mode.STYLE5)
        .steppedFloat("style5smoothness", 0.89f, Style5ZoomMotion.MIN_SMOOTHNESS, Style5ZoomMotion.MAX_SMOOTHNESS, 0.01f);
    private final IntSetting style6Fov = settings().when(() -> mode.value() == Mode.STYLE6).integer("style6fov", 50, 5, 120);
    private final HalfLifeZoom halfLife = new HalfLifeZoom();
    private final ZoomMotion motion = new ZoomMotion();
    private final Style5ZoomMotion style5 = new Style5ZoomMotion();
    private float style5Factor = 1.0f;

    public ZoomFeature() {
        super("zoom", FeatureCategory.VISUALS);
        fov.addListener(motion::target);
        wheel.addListener(ignored -> motion.target(fov.get()));
        mode.addListener(ignored -> resetMotion());
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        resetMotion();
        services.require(Overrides.class).set(OverrideSlots.ZOOM_CAMERA, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Overrides.class).clear(OverrideSlots.ZOOM_CAMERA);
        motion.clearTransition();
        halfLife.reset();
        resetStyle5();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (mode.value() != Mode.STYLE5) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (canZoom(minecraft)) {
            style5.advance(held(minecraft), smoothness.get());
        } else {
            resetStyle5();
        }
    }

    @Override
    public void prepareFrame() {
        Minecraft minecraft = Minecraft.getInstance();
        if (!canZoom(minecraft)) {
            motion.clearTransition();
            resetStyle5();
            halfLife.reset();
            return;
        }
        if (mode.value() == Mode.STYLE6) {
            halfLife.frame(System.nanoTime(), held(minecraft), minecraft.options.fov().get(), style6Fov.get());
        } else if (style4Mode()) {
            motion.advance(System.nanoTime(), held(minecraft), speed.get());
        } else {
            float partialTick = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(true);
            style5Factor = style5.factor(partialTick, strength.get());
        }
    }

    @Override
    public float factor() {
        return switch (mode.value()) {
            case STYLE4 -> motion.factor();
            case STYLE5 -> style5Factor;
            case STYLE6 -> halfLife.factor();
        };
    }

    @Override
    public boolean scroll(double delta) {
        if (mode.value() == Mode.STYLE6) {
            Minecraft minecraft = Minecraft.getInstance();
            return delta != 0.0 && Double.isFinite(delta) && canZoom(minecraft) && held(minecraft) && halfLife.scroll(delta);
        }
        if (!style4Mode() || !wheel.get() || delta == 0.0 || !Double.isFinite(delta)) {
            return false;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (!canZoom(minecraft) || !held(minecraft)) {
            return false;
        }
        motion.scroll(delta, wheelStep.get());
        return true;
    }

    private static boolean canZoom(Minecraft minecraft) {
        return minecraft.player != null && minecraft.level != null && !minecraft.player.isScoping();
    }

    private boolean style4Mode() {
        return mode.value() == Mode.STYLE4;
    }

    private void resetMotion() {
        motion.reset(fov.get());
        halfLife.reset();
        resetStyle5();
    }

    private void resetStyle5() {
        style5.reset();
        style5Factor = 1.0f;
    }

    private boolean held(Minecraft minecraft) {
        return minecraft.screen == null && minecraft.isWindowActive() && minecraft.mouseHandler.isMouseGrabbed()
            && key.isDown(minecraft.getWindow());
    }
}
