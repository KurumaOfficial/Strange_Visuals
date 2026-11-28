package ru.pulse.mixin.optimization;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.SpawnerRenderer;
import net.minecraft.client.renderer.blockentity.state.SpawnerRenderState;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.nG;
import pulse.nH;
import pulse.nw;

@Mixin({SpawnerRenderer.class})
public class MobSpawnerRendererOptMixin {
   @WrapOperation(
      method = {"extractRenderState(Lnet/minecraft/world/level/block/entity/SpawnerBlockEntity;Lnet/minecraft/client/renderer/blockentity/state/SpawnerRenderState;FLnet/minecraft/world/phys/Vec3;Lnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/blockentity/TrialSpawnerRenderer;extractSpawnerData(Lnet/minecraft/client/renderer/blockentity/state/SpawnerRenderState;FLnet/minecraft/world/entity/Entity;Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;DD)V"
      )}
   )
   private void pulse$cachedDisplayEntity(
      SpawnerRenderState var1,
      float var2,
      Entity var3,
      EntityRenderDispatcher var4,
      double var5,
      double var7,
      Operation<Void> var9,
      SpawnerBlockEntity var10,
      SpawnerRenderState var11,
      float var12,
      Vec3 var13,
      CrumblingOverlay var14
   ) {
      double var15 = nG.a(var10.getBlockPos(), var13);
      if (nw.r && var15 > nw.s) {
         var1.displayEntity = null;
      } else if (var3 != null && nw.e) {
         long var17 = var3.level().getGameTime();
         nH var19 = (nH)var10.getSpawner();
         EntityRenderState var20 = var19.pulse$cachedTick() == var17 ? (EntityRenderState)var19.pulse$cached() : null;
         if (var20 == null) {
            var9.call(new Object[]{var1, var2, var3, var4, var5, var7});
            var19.pulse$setCached(var1.displayEntity, var17);
         } else {
            var1.displayEntity = var20;
            var20.lightCoords = var1.lightCoords;
            var1.spin = (float)Mth.lerp(var2, var5, var7) * 10.0F;
            var1.scale = 0.53125F;
            float var21 = Math.max(var3.getBbWidth(), var3.getBbHeight());
            if (var21 > 1.0F) {
               var1.scale /= var21;
            }
         }

         if (var15 > 36.0) {
            var1.spin = (float)var7 * 10.0F;
         }
      } else {
         var9.call(new Object[]{var1, var2, var3, var4, var5, var7});
      }
   }

   @WrapOperation(
      method = {"submit(Lnet/minecraft/client/renderer/blockentity/state/SpawnerRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/blockentity/SpawnerRenderer;submitEntityInSpawner(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;FFLnet/minecraft/client/renderer/state/level/CameraRenderState;)V"
      )}
   )
   private void pulse$replayFar(
      PoseStack var1,
      SubmitNodeCollector var2,
      EntityRenderState var3,
      EntityRenderDispatcher var4,
      float var5,
      float var6,
      CameraRenderState var7,
      Operation<Void> var8,
      SpawnerRenderState var9
   ) {
      Minecraft var10 = Minecraft.getInstance();
      if (nw.e && var10.level != null && var9.blockPos != null && var7.pos != null && !(nG.a(var9.blockPos, var7.pos) <= 36.0)) {
         if (!nG.a(var3, var10.level.getGameTime(), var7.pos, var2)) {
            nG.a(var3, var7.pos, var2, var7x -> var8.call(new Object[]{var1, var7x, var3, var4, var5, var6, var7}));
         }
      } else {
         var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      }
   }
}
