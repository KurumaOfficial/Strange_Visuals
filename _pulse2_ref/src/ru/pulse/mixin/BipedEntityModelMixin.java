package ru.pulse.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.bJ;
import pulse.bK;
import pulse.bL;
import pulse.bz;

@Mixin({HumanoidModel.class})
public abstract class BipedEntityModelMixin {
   @Inject(
      method = {"setupAnim(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V"},
      at = {@At("HEAD")}
   )
   private void pulse$restoreLegs(HumanoidRenderState var1, CallbackInfo var2) {
      if (bJ.a()) {
         HumanoidModel var3 = (HumanoidModel)this;
         var3.rightLeg.visible = true;
         var3.leftLeg.visible = true;
      }
   }

   @Inject(
      method = {"setupAnim(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V"},
      at = {@At("TAIL")}
   )
   private void pulse$bobjPoseArmor(HumanoidRenderState var1, CallbackInfo var2) {
      if (var1 instanceof AvatarRenderState var3) {
         if (bz.a().h()) {
            Minecraft var4 = Minecraft.getInstance();
            if (var4.level != null) {
               if (var4.level.getEntity(var3.id) instanceof AbstractClientPlayer var5) {
                  bz.a var8 = bz.a().c(var5);
                  if (var8 != null) {
                     HumanoidModel var7 = (HumanoidModel)this;
                     bK.a(var7, var8);
                     if (bL.c(var3.id)) {
                        var7.rightLeg.visible = false;
                        var7.leftLeg.visible = false;
                     }
                  }
               }
            }
         }
      }
   }
}
