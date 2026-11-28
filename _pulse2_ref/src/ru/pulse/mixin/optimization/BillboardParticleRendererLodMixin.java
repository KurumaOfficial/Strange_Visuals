package ru.pulse.mixin.optimization;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Camera;
import net.minecraft.client.particle.QuadParticleGroup;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.nw;

@Mixin({QuadParticleGroup.class})
public class BillboardParticleRendererLodMixin {
   @WrapOperation(
      method = {"extractRenderState"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/culling/Frustum;pointInFrustum(DDD)Z"
      )}
   )
   private boolean pulse$particleLod(
      Frustum var1, double var2, double var4, double var6, Operation<Boolean> var8, @Local(argsOnly = true) Camera var9, @Local SingleQuadParticle var10
   ) {
      if (!(Boolean)var8.call(new Object[]{var1, var2, var4, var6})) {
         return false;
      } else if (!nw.p) {
         return true;
      } else {
         Vec3 var11 = var9.position();
         double var12 = var2 - var11.x;
         double var14 = var4 - var11.y;
         double var16 = var6 - var11.z;
         return nw.a(var10, var12 * var12 + var14 * var14 + var16 * var16);
      }
   }
}
