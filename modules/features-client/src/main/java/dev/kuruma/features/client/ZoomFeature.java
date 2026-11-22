package dev.kuruma.features.client;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.client.ZoomCamera;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

/** System's optical zoom with a held binding and temporary wheel adjustment. */
public final class ZoomFeature extends Feature implements ZoomCamera {

    private final KeyBindSetting key = settings().keyBind("key", GLFW.GLFW_KEY_C);
    private final IntSetting fov = settings().integer("fov", 30, ZoomMotion.MIN_FOV, ZoomMotion.UNZOOMED_FOV);
    private final FloatSetting speed = settings().steppedFloat("speed", 4.0f, 1.0f, 15.0f, 0.5f);
    private final BooleanSetting wheel = settings().bool("wheel", true);
    private final IntSetting wheelStep = settings().when(wheel::get).integer("wheelstep", 5, 1, 20);
    private final ZoomMotion motion = new ZoomMotion();

    public ZoomFeature() {
        super("zoom", FeatureCategory.VISUALS);
        fov.addListener(motion::target);
        wheel.addListener(ignored -> motion.target(fov.get()));
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        motion.reset(fov.get());
        services.require(Overrides.class).set(OverrideSlots.ZOOM_CAMERA, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Overrides.class).clear(OverrideSlots.ZOOM_CAMERA);
        motion.clearTransition();
    }

    @Override
    public void prepareFrame() {
        Minecraft minecraft = Minecraft.getInstance();
        if (!canZoom(minecraft)) {
            motion.clearTransition();
            return;
        }
        motion.advance(System.nanoTime(), held(minecraft), speed.get());
    }

    @Override
    public float factor() {
        return motion.factor();
    }

    @Override
    public boolean scroll(double delta) {
        if (!wheel.get() || delta == 0.0 || !Double.isFinite(delta)) {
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

    private boolean held(Minecraft minecraft) {
        return minecraft.screen == null && minecraft.isWindowActive() && minecraft.mouseHandler.isMouseGrabbed()
            && key.isDown(minecraft.getWindow());
    }
}
