package ru.pulse.mixin.optimization;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import pulse.nw;

@Mixin({LivingEntityRenderer.class})
public class LivingEntityRendererOptMixin {
   @Unique
   private static final Map<Component, Boolean> pulse$upsideDown = new IdentityHashMap<>();

   @ModifyExpressionValue(
      method = {"submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;shouldRenderLayers(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;)Z"
      )}
   )
   private boolean pulse$farFeatures(boolean var1, LivingEntityRenderState var2) {
      if (!var1) {
         return false;
      } else {
         return var2 instanceof AvatarRenderState ? !nw.b(var2.distanceToCameraSq) : !nw.a(var2.distanceToCameraSq);
      }
   }

   @WrapOperation(
      method = {"extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;isEntityUpsideDown(Lnet/minecraft/world/entity/LivingEntity;)Z"
      )}
   )
   private boolean pulse$cachedUpsideDown(LivingEntityRenderer<?, ?, ?> var1, LivingEntity var2, Operation<Boolean> var3) {
      if (nw.d && !(var2 instanceof Player)) {
         Component var4 = var2.getCustomName();
         if (var4 == null) {
            return (Boolean)var3.call(new Object[]{var1, var2});
         } else {
            Boolean var5 = pulse$upsideDown.get(var4);
            if (var5 == null) {
               if (pulse$upsideDown.size() >= 2048) {
                  pulse$upsideDown.clear();
               }

               var5 = (Boolean)var3.call(new Object[]{var1, var2});
               pulse$upsideDown.put(var4, var5);
            }

            return var5;
         }
      } else {
         return (Boolean)var3.call(new Object[]{var1, var2});
      }
   }

   @WrapOperation(
      method = {"shouldShowName(Lnet/minecraft/world/entity/LivingEntity;D)Z"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;isInvisibleTo(Lnet/minecraft/world/entity/player/Player;)Z"
      )}
   )
   private boolean pulse$visibleSkipsTeam(LivingEntity var1, Player var2, Operation<Boolean> var3) {
      return (var1.isInvisible() || !nw.d) && (Boolean)var3.call(new Object[]{var1, var2});
   }
}
