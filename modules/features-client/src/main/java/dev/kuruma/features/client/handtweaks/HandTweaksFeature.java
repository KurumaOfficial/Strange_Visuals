package dev.kuruma.features.client.handtweaks;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.render.HandTweakService;
import dev.kuruma.api.setting.Setting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;

import java.util.List;

/**
 * Soup-compatible HandTweaks feature.
 *
 * <p>Applies main/off-hand position, rotation and scale offsets in the first-person item pass and
 * can replace the vanilla swing with one of Soup's six presets or a fully custom transform.</p>
 */
public final class HandTweaksFeature implements Feature, HandTweakService {
    /** Stable feature identifier. */
    public static final String ID = "handtweaks";

    private final HandTweaksSettings settings;
    private boolean active;

    /**
     * Creates the HandTweaks feature.
     */
    public HandTweaksFeature() {
        this.settings = new HandTweaksSettings();
    }

    @Override
    public String id() {
        return ID;
    }

    @Override
    public FeatureCategory category() {
        return FeatureCategory.OTHER;
    }

    @Override
    public List<Setting<?>> settings() {
        return settings.all();
    }

    @Override
    public void onEnable() {
        active = true;
    }

    @Override
    public void onDisable() {
        active = false;
    }

    @Override
    public boolean active() {
        return active;
    }

    @Override
    public void applyOffsets(InteractionHand hand, ItemStack stack, PoseStack pose) {
        if (!active) {
            return;
        }
        if (hand == InteractionHand.MAIN_HAND && stack.getItem() instanceof CrossbowItem) {
            return;
        }
        if (hand == InteractionHand.MAIN_HAND) {
            pose.translate(settings.mainHandX(), settings.mainHandY(), settings.mainHandZ());
            rotate(
                pose,
                settings.mainHandPitch(),
                settings.mainHandYaw(),
                settings.mainHandRoll()
            );
        } else {
            pose.translate(settings.offHandX(), settings.offHandY(), settings.offHandZ());
            rotate(
                pose,
                settings.offHandPitch(),
                settings.offHandYaw(),
                settings.offHandRoll()
            );
        }
    }

    private static void rotate(PoseStack pose, float pitch, float yaw, float roll) {
        if (pitch != 0.0f) {
            pose.mulPose(Axis.XP.rotationDegrees(pitch));
        }
        if (yaw != 0.0f) {
            pose.mulPose(Axis.YP.rotationDegrees(yaw));
        }
        if (roll != 0.0f) {
            pose.mulPose(Axis.ZP.rotationDegrees(roll));
        }
    }

    @Override
    public float scale(InteractionHand hand) {
        if (!active) {
            return 1.0f;
        }
        return hand == InteractionHand.MAIN_HAND
            ? settings.mainHandScale()
            : settings.offHandScale();
    }

    @Override
    public boolean overridesSwing(InteractionHand hand) {
        return active
            && hand == InteractionHand.MAIN_HAND
            && settings.enableSwing()
            && settings.swingType() != SwingType.VANILLA;
    }

    @Override
    public void applySwing(PoseStack pose, float swingProgress) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft == null ? null : minecraft.player;
        int direction = player != null && player.getMainArm() == HumanoidArm.RIGHT ? 1 : -1;
        float sin1 = Mth.sin(swingProgress * swingProgress * Math.PI);
        float sin2 = Mth.sin(Mth.sqrt(swingProgress) * Math.PI);
        float sinSmooth = (float) (Math.sin(swingProgress * Math.PI) * 0.5);
        switch (settings.swingType()) {
            case SWIPE -> {
                pose.translate(0.56f * direction, -0.32f, -0.72f);
                pose.mulPose(Axis.YP.rotationDegrees(60 * direction));
                pose.mulPose(Axis.ZP.rotationDegrees(-60 * direction));
                pose.mulPose(Axis.YP.rotationDegrees(sin2 * sin1 * -5.0f));
                pose.mulPose(Axis.XP.rotationDegrees(sin2 * sin1 * -120.0f));
                pose.mulPose(Axis.XP.rotationDegrees(-60.0f));
            }
            case DOWN -> {
                pose.translate(direction * 0.56f, -0.32f, -0.72f);
                pose.mulPose(Axis.YP.rotationDegrees(76 * direction));
                pose.mulPose(Axis.YP.rotationDegrees(sin2 * -5.0f));
                pose.mulPose(Axis.XN.rotationDegrees(sin2 * -100.0f));
                pose.mulPose(Axis.XP.rotationDegrees(sin2 * -155.0f));
                pose.mulPose(Axis.XP.rotationDegrees(-100.0f));
            }
            case SMOOTH -> {
                pose.translate(direction * 0.56f, -0.42f, -0.72f);
                pose.mulPose(
                    Axis.YP.rotationDegrees(direction * (45.0f + sin1 * -20.0f))
                );
                pose.mulPose(Axis.ZP.rotationDegrees(direction * sin2 * -20.0f));
                pose.mulPose(Axis.XP.rotationDegrees(sin2 * -80.0f));
                pose.mulPose(Axis.YP.rotationDegrees(direction * -45.0f));
                pose.translate(0.0, -0.1, 0.0);
            }
            case POWER -> {
                pose.translate(direction * 0.56f, -0.32f, -0.72f);
                pose.translate(-sinSmooth * sinSmooth * sin1 * direction, 0.0f, 0.0f);
                pose.mulPose(Axis.YP.rotationDegrees(61 * direction));
                pose.mulPose(Axis.ZP.rotationDegrees(sin2));
                pose.mulPose(Axis.YP.rotationDegrees(sin2 * sin1 * -5.0f));
                pose.mulPose(Axis.XP.rotationDegrees(sin2 * sin1 * -30.0f));
                pose.mulPose(Axis.XP.rotationDegrees(-60.0f));
                pose.mulPose(Axis.XP.rotationDegrees(sinSmooth * -60.0f));
            }
            case FEAST -> {
                pose.translate(direction * 0.56f, -0.32f, -0.72f);
                pose.mulPose(Axis.YP.rotationDegrees(30 * direction));
                pose.mulPose(Axis.YP.rotationDegrees(sin2 * 75.0f * direction));
                pose.mulPose(Axis.XP.rotationDegrees(sin2 * -45.0f));
                pose.mulPose(Axis.YP.rotationDegrees(30 * direction));
                pose.mulPose(Axis.XP.rotationDegrees(-80.0f));
                pose.mulPose(Axis.YP.rotationDegrees(35 * direction));
            }
            case CUSTOM -> applyCustomSwing(pose, direction, sin2);
            default -> {
            }
        }
    }

    private void applyCustomSwing(PoseStack pose, int direction, float sin2) {
        pose.translate(
            direction * settings.customTranslateX(),
            settings.customTranslateY(),
            settings.customTranslateZ()
        );
        if (settings.customRotateX() != 0.0f) {
            pose.mulPose(Axis.XP.rotationDegrees(settings.customRotateX()));
        }
        if (settings.customRotateY() != 0.0f) {
            pose.mulPose(Axis.YP.rotationDegrees(settings.customRotateY() * direction));
        }
        if (settings.customRotateZ() != 0.0f) {
            pose.mulPose(Axis.ZP.rotationDegrees(settings.customRotateZ() * direction));
        }
        if (settings.customSwingRotateX() != 0.0f) {
            pose.mulPose(
                Axis.XP.rotationDegrees(sin2 * settings.customSwingRotateX())
            );
        }
        if (settings.customSwingRotateY() != 0.0f) {
            pose.mulPose(
                Axis.YP.rotationDegrees(sin2 * settings.customSwingRotateY() * direction)
            );
        }
        if (settings.customSwingRotateZ() != 0.0f) {
            pose.mulPose(
                Axis.ZP.rotationDegrees(sin2 * settings.customSwingRotateZ() * direction)
            );
        }
    }

    @Override
    public int swingDuration(int vanillaDuration) {
        if (!active || !settings.enableSwing()) {
            return vanillaDuration;
        }
        return Math.max(1, Math.round(vanillaDuration * settings.swingSpeed()));
    }
}
