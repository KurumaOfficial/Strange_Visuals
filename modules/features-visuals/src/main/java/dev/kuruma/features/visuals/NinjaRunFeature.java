package dev.kuruma.features.visuals;

import dev.kuruma.api.client.BodyPose;
import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.Pose;

/**
 * The ninja run (ADR-0474): while one's own player runs, the body leans forward, both arms stream straight back with a
 * little swing, and the head dips. Worn from the cosmetics menu with the poses; drawn on this client only, on one's
 * own player. Off, the body pose slot is empty and nothing is asked.
 */
public final class NinjaRunFeature extends Feature implements BodyPose {

    private Overrides overrides;

    public NinjaRunFeature() {
        super("ninjarun", FeatureCategory.VISUALS);
    }

    @Override
    public boolean visibleInMenu() {
        return false;
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        var catalog = services.require(FeatureCatalog.class);
        services.require(Cosmetics.class).register(new Cosmetics.Category("poses", "cosmetics.category.poses"),
            new Cosmetics.Item(id(), nameKey(), descriptionKey(), settingList(), () -> catalog.isEnabled(id()),
                enabled -> catalog.setEnabled(id(), enabled), (Cosmetics.AvatarAppearance) state -> { }));
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        overrides.set(OverrideSlots.BODY_POSE, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.BODY_POSE);
        }
        overrides = null;
    }

    @Override
    public float lean(AvatarRenderState state) {
        float run = run(state);
        return run > 0.0f ? NinjaRun.lean(run) : 0.0f;
    }

    @Override
    public void pose(HumanoidRenderState state, HumanoidModel<?> model) {
        if (!(state instanceof AvatarRenderState avatar)) {
            return;
        }
        float run = run(avatar);
        if (run <= 0.0f) {
            return;
        }
        float back = NinjaRun.armBack(run, state.ageInTicks);
        float roll = NinjaRun.armRoll(run);
        float turn = NinjaRun.armTurn(run);
        model.rightArm.xRot = back;
        model.leftArm.xRot = back;
        model.rightArm.zRot = roll;
        model.leftArm.zRot = -roll;
        model.rightArm.yRot += turn;
        model.leftArm.yRot -= turn;
        model.head.xRot += NinjaRun.headDip(run);
    }

    /** How much of the run pose one's own player has in {@code state}: 0 when it is not one's own, not running or busy. */
    private static float run(AvatarRenderState state) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null || state.id != player.getId() || state.isVisuallySwimming || state.isFallFlying
            || state.isUsingItem || state.isCrouching || state.isPassenger || state.hasPose(Pose.SLEEPING)) {
            return 0.0f;
        }
        var motion = player.getDeltaMovement();
        return NinjaRun.run(Math.sqrt(motion.x * motion.x + motion.z * motion.z));
    }
}
