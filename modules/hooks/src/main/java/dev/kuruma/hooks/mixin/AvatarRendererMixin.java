package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.AvatarScale;
import dev.kuruma.api.client.ClientEntities;
import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.PlayerNameplates;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.hooks.RuntimeBridge;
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
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Adds the decoration layer and applies visual remote-player scaling at the vanilla model transform. */
@Mixin(AvatarRenderer.class)
abstract class AvatarRendererMixin extends LivingEntityRenderer<net.minecraft.world.entity.Avatar, AvatarRenderState, PlayerModel> {

    private AvatarRendererMixin(EntityRendererProvider.Context context, PlayerModel model, float shadow) {
        super(context, model, shadow);
    }

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V",
        at = @At("TAIL"))
    private void kuruma$cosmeticAppearance(Avatar entity, AvatarRenderState state, float tickDelta, CallbackInfo callback) {
        if (KurumaRuntime.isReady()) {
            KurumaRuntime.services().require(Cosmetics.class).prepare(state);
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

    @Inject(method = "submitNameTag(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
        at = @At("HEAD"), cancellable = true)
    private void kuruma$nameplate(AvatarRenderState state, PoseStack pose, SubmitNodeCollector nodes,
                                  CameraRenderState camera, CallbackInfo ci) {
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
