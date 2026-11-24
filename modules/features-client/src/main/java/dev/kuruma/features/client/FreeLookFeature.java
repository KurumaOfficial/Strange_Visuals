package dev.kuruma.features.client;

import dev.kuruma.api.client.FreeLookCamera;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.lwjgl.glfw.GLFW;

/**
 * Strange Visuals' Free Look: while the key is held the camera looks around on its own and, if
 * chosen, switches to third person; walking keys turn the player to the way the camera faces.
 *
 * <p>The sixth style's Free Look (ADR-0100) adds the toggle mode - a press turns it on, the next
 * one off - and leaves the player's heading alone ("steer" off).
 */
public final class FreeLookFeature extends Feature implements FreeLookCamera {

    /** Free look while the key is held, or from one press to the next. */
    public enum Activation { HOLD, TOGGLE }

    private final KeyBindSetting key = settings().keyBind("key", GLFW.GLFW_KEY_LEFT_ALT);
    private final EnumSetting<Activation> activation = settings().enumValue("activation", Activation.class, Activation.HOLD);
    private final BooleanSetting autoThirdPerson = settings().bool("autothirdperson", true);
    private final BooleanSetting steerPlayer = settings().bool("steer", true);
    private boolean wasDown;
    private boolean toggled;
    private Overrides overrides;
    private boolean holding;
    private CameraType previous = CameraType.FIRST_PERSON;
    private float yaw;
    private float pitch;

    public FreeLookFeature() {
        super("freelook", FeatureCategory.CLIENT);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (holding) {
            release(Minecraft.getInstance());
        }
        overrides = null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null || minecraft.level == null || key.get() == KeyBindSetting.UNBOUND) {
            return;
        }
        boolean down = minecraft.screen == null && key.isDown(minecraft.getWindow());
        boolean active = active(activation.value(), down, wasDown);
        wasDown = down;
        if (minecraft.screen != null && activation.value() == Activation.HOLD) {
            return;
        }
        if (active) {
            if (!holding) {
                holding = true;
                yaw = player.getYRot();
                pitch = player.getXRot();
                if (autoThirdPerson.get()) {
                    previous = minecraft.options.getCameraType();
                    minecraft.options.setCameraType(CameraType.THIRD_PERSON_BACK);
                }
                overrides.set(OverrideSlots.FREE_LOOK, this);
            }
            if (steerPlayer.get()) {
                steer(minecraft, player);
            }
        } else if (holding) {
            release(minecraft);
        }
    }

    /**
     * Whether free look is on this tick: while held, or flipped by each new press in the toggle
     * mode.
     */
    boolean active(Activation mode, boolean down, boolean before) {
        if (mode == Activation.HOLD) {
            toggled = false;
            return down;
        }
        if (down && !before) {
            toggled = !toggled;
        }
        return toggled;
    }

    private void release(Minecraft minecraft) {
        holding = false;
        toggled = false;
        if (autoThirdPerson.get()) {
            minecraft.options.setCameraType(previous);
        }
        if (overrides != null) {
            overrides.clear(OverrideSlots.FREE_LOOK);
        }
    }

    /** Turns the player to walk the way the camera faces, as the reference: 45 degrees per side key. */
    private void steer(Minecraft minecraft, LocalPlayer player) {
        boolean forward = minecraft.options.keyUp.isDown();
        boolean back = minecraft.options.keyDown.isDown();
        boolean left = minecraft.options.keyLeft.isDown();
        boolean right = minecraft.options.keyRight.isDown();
        if (!forward && !back && !left && !right) {
            return;
        }
        int ahead = (forward ? 1 : 0) - (back ? 1 : 0);
        int side = (right ? 1 : 0) - (left ? 1 : 0);
        float direction = yaw;
        if (ahead > 0) {
            direction -= side * 45;
        } else if (ahead < 0) {
            direction += 180 + side * 45;
        } else {
            direction -= side * 90;
        }
        player.setYRot(direction);
    }

    @Override
    public float yaw() {
        return yaw;
    }

    @Override
    public float pitch() {
        return pitch;
    }

    @Override
    public void turn(double yawDelta, double pitchDelta) {
        yaw += (float) (yawDelta * 0.15);
        pitch = Math.max(-90, Math.min(90, pitch + (float) (pitchDelta * 0.15)));
    }
}
