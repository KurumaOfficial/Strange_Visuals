package ru.pulse.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.bJ;
import pulse.bL;
import pulse.bO;
import pulse.bz;
import pulse.cj;
import pulse.jX;
import pulse.kC;
import pulse.mT;
import pulse.qn;

@Environment(EnvType.CLIENT)
@Mixin({LivingEntityRenderer.class})
public abstract class LivingEntityRendererMixin<T extends LivingEntity, S extends LivingEntityRenderState, M extends EntityModel<? super S>>
   extends EntityRenderer<T, S> {
   @Shadow
   protected M model;

   protected LivingEntityRendererMixin() {
      super(null);
   }

   @Inject(
      method = {"extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V"},
      at = {@At("HEAD")}
   )
   private void captureEntity(T var1, S var2, float var3, CallbackInfo var4) {
      ((jX)var2).pulse$setEntity(var1);
   }

   @Inject(
      method = {"getRenderType(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;ZZZ)Lnet/minecraft/client/renderer/rendertype/RenderType;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$hideBodyForBobj(S var1, boolean var2, boolean var3, boolean var4, CallbackInfoReturnable<RenderType> var5) {
      if (var1 instanceof AvatarRenderState var6) {
         if (bz.a().h()) {
            Minecraft var7 = Minecraft.getInstance();
            if (var7.level != null) {
               if (var7.level.getEntity(var6.id) instanceof AbstractClientPlayer var8 && bz.a().c(var8) != null) {
                  var5.setReturnValue(null);
               }
            }
         }
      }
   }

   @Inject(
      method = {"submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/EntityModel;setupAnim(Ljava/lang/Object;)V",
         shift = Shift.AFTER
      )}
   )
   private void onRenderHeadLayer(S var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      if (kC.aL.l() || kC.aK.l() || kC.aM.l()) {
         if (!qn.a(var1)) {
            if (bO.a.isListening(cj.class)) {
               LivingEntity var6 = ((jX)var1).pulse$getEntity();
               if (var6 != null) {
                  bO.a.post(new cj(var6, var1, var2, this.model, var3));
               }
            }
         }
      }
   }

   @Inject(
      method = {"submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/model/EntityModel;setupAnim(Ljava/lang/Object;)V",
         shift = Shift.AFTER
      )}
   )
   private void pulse$updateBobjLegs(S var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      if (!qn.a(this.model, var1)) {
         if (var1 instanceof AvatarRenderState && this.model instanceof PlayerModel var6) {
            int var11 = ((AvatarRenderState)var1).id;
            if (((jX)var1).pulse$getEntity() instanceof AbstractClientPlayer var9) {
               bz.a var10 = bz.a().c(var9);
               if (var10 == null) {
                  this.pulse$releaseSegments(var11);
               } else {
                  bJ.a(var6, var10.a(), var10.e());
                  if (bJ.a()) {
                     bL.a(var11);
                  } else {
                     bL.b(var11);
                  }
               }
            } else {
               this.pulse$releaseSegments(var11);
            }
         }
      }
   }

   @Unique
   private void pulse$releaseSegments(int var1) {
      if (bL.c(var1)) {
         bL.b(var1);
         bJ.b();
      }
   }

   @Inject(
      method = {"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;D)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$selfNametag(T var1, double var2, CallbackInfoReturnable<Boolean> var4) {
      mT var5 = kC.t;
      if (var5 != null && var5.l()) {
         Minecraft var6 = Minecraft.getInstance();
         if (var1 == var6.player) {
            if (var6.options != null) {
               if (!var6.options.getCameraType().isFirstPerson()) {
                  var4.setReturnValue(true);
               }
            }
         }
      }
   }
}
