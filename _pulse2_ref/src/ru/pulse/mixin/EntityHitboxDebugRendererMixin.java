package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.debug.EntityHitboxDebugRenderer;
import net.minecraft.client.renderer.extract.LevelExtractor;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kC;
import pulse.mJ;
import pulse.nw;

@Environment(EnvType.CLIENT)
@Mixin({EntityHitboxDebugRenderer.class})
public abstract class EntityHitboxDebugRendererMixin {
   @Inject(
      method = {"showHitboxes(Lnet/minecraft/world/entity/Entity;FZ)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onDrawHitbox(Entity var1, float var2, boolean var3, CallbackInfo var4) {
      mJ var5 = kC.j;
      if (var5 != null && var5.l()) {
         var5.a(var1, var2);
         var4.cancel();
      }
   }

   @WrapOperation(
      method = {"emitGizmos(DDDLnet/minecraft/util/debug/DebugValueAccess;Lnet/minecraft/client/renderer/culling/Frustum;F)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/extract/LevelExtractor;isEntityVisible(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/client/renderer/culling/Frustum;DDDFJ)Z"
      )}
   )
   private boolean pulse$plainVisibility(
      LevelExtractor var1, Entity var2, Frustum var3, double var4, double var6, double var8, float var10, long var11, Operation<Boolean> var13
   ) {
      nw.z = true;

      boolean var14;
      try {
         var14 = (Boolean)var13.call(new Object[]{var1, var2, var3, var4, var6, var8, var10, var11});
      } finally {
         nw.z = false;
      }

      return var14;
   }
}
