package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.AvatarScale;
import dev.kuruma.api.client.AvatarSkins;
import dev.kuruma.api.client.ClientEntities;
import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.PlayerNameplates;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.hooks.RuntimeBridge;
import dev.kuruma.hooks.gui.CosmeticDoll;
import dev.kuruma.hooks.SelfNameTag;
import dev.kuruma.hooks.layer.DecorationLayer;
import dev.kuruma.render.PlayerNameplate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.EntityAttachment;
import net.minecraft.world.scores.Team;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Adds the decoration layer, swaps the skin picture in the render state (SkinSwap) and applies visual remote-player scaling
 * at the vanilla model transform.
 */
@Mixin(AvatarRenderer.class)
abstract class AvatarRendererMixin extends LivingEntityRenderer<net.minecraft.world.entity.Avatar, AvatarRenderState, PlayerModel> {

    private AvatarRendererMixin(EntityRendererProvider.Context context, PlayerModel model, float shadow) {
        super(context, model, shadow);
    }

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
        at = @At("TAIL"))
    private void kuruma$swapSkin(Avatar entity, AvatarRenderState state, float tickDelta, CallbackInfo callback) {
        AvatarSkins skins = RuntimeBridge.override(OverrideSlots.AVATAR_SKINS);
        if (skins != null && state.skin != null) {
            state.skin = skins.forAvatar(state.id, state.skin);
        }
    }

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
        at = @At("TAIL"))
    private void kuruma$cosmeticAppearance(Avatar entity, AvatarRenderState state, float tickDelta, CallbackInfo callback) {
        if (KurumaRuntime.isReady()) {
            KurumaRuntime.services().require(Cosmetics.class).prepare(state, CosmeticDoll.drawing());
        }
        ((dev.kuruma.hooks.CharacterRenderState) state).kuruma$character(
            RuntimeBridge.replacedByCharacter(state, CosmeticDoll.drawing()));
        if (RuntimeBridge.animated(state)) {
            state.rightHandItemState.clear();
            state.leftHandItemState.clear();
        }
    }

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
        at = @At("TAIL"))
    private void kuruma$captureSelfNameTag(Avatar entity, AvatarRenderState state, float tickDelta, CallbackInfo ci) {
        SelfNameTag.State labelState = (SelfNameTag.State) state;
        labelState.kuruma$selfNameTag(null);
        var mc = Minecraft.getInstance();
        if (entity != mc.player || mc.getCameraEntity() != entity || state.nameTag != null) {
            return;
        }
        var names = RuntimeBridge.override(OverrideSlots.PLAYER_NAMEPLATES);
        if (names == null || !names.showSelf() || !Minecraft.renderNames() || state.isSpectator
            || state.isInvisible || state.isInvisibleToPlayer || entity.isVehicle()) {
            return;
        }
        var team = entity.getTeam();
        var visibility = team == null ? Team.Visibility.ALWAYS : team.getNameTagVisibility();
        if (!SelfNameTag.eligible(mc.options.getCameraType(), state.distanceToCameraSq, state.isDiscrete, visibility)) {
            return;
        }
        var attachment = entity.getAttachments().getNullable(EntityAttachment.NAME_TAG, 0, entity.getYRot(tickDelta));
        var name = getNameTag(entity);
        if (attachment != null && name != null) {
            labelState.kuruma$selfNameTag(new SelfNameTag(name, attachment));
        }
    }

    @Inject(method = "scale(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;)V",
        at = @At("HEAD"), cancellable = true)
    private void kuruma$scaleVisiblePlayer(AvatarRenderState state, PoseStack pose, CallbackInfo callbackInfo) {
        AvatarScale scaling = RuntimeBridge.override(OverrideSlots.AVATAR_SCALE);
        if (scaling == null || state.isInvisible || state.isInvisibleToPlayer || state.isSpectator) {
            return;
        }
        AvatarScale.Factors factors = scaling.forPlayer(state.id);
        if (factors != null) {
            pose.scale(factors.x(), factors.y(), factors.z());
            callbackInfo.cancel();
        }
    }

    @Inject(method = "setupRotations(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;FF)V",
        at = @At("TAIL"))
    private void kuruma$leanBody(AvatarRenderState state, PoseStack pose, float bodyRot, float scale, CallbackInfo callback) {
        RuntimeBridge.leanBody(state, pose);
    }

    @Inject(method = "submitNameTag(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
        at = @At("HEAD"), cancellable = true)
    private void kuruma$nameplate(AvatarRenderState state, PoseStack pose, SubmitNodeCollector nodes,
                                  CameraRenderState camera, CallbackInfo ci) {
        var self = ((SelfNameTag.State) state).kuruma$selfNameTag();
        if (self != null && camera.initialized) {
            // The vanilla collector's final text pass checks depth. Skip its see-through pass.
            nodes.submitNameTag(pose, self.attachment(), state.showExtraEars ? -10 : 0, self.name(),
                false, state.lightCoords, state.distanceToCameraSq, camera);
        }
        PlayerNameplates names = RuntimeBridge.override(OverrideSlots.PLAYER_NAMEPLATES);
        var level = Minecraft.getInstance().level;
        if (names == null || level == null || !(level.getEntity(state.id) instanceof RemotePlayer player)
            || ClientEntities.fakePlayer(player)) {
            return;
        }
        ci.cancel();
        if (state.isInvisible || state.isInvisibleToPlayer || state.isSpectator) {
            return;
        }
        var tag = names.visibleTag(state.id);
        if (tag != null) {
            PlayerNameplate.submit(state, tag, names.format(), pose, nodes, camera, getFont());
        }
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void kuruma$decorations(EntityRendererProvider.Context context, boolean slim, CallbackInfo callbackInfo) {
        addLayer(new DecorationLayer(this));
    }
}
