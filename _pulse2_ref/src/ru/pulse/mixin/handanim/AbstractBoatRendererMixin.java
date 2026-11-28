package ru.pulse.mixin.handanim;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.AbstractBoatRenderer;
import net.minecraft.client.renderer.entity.state.BoatRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.entity.vehicle.boat.AbstractChestBoat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.gQ;
import pulse.gS;
import pulse.hk;
import ru.pulse.mixin.handanim.accessor.AbstractBoatRendererAccessor;
import ru.pulse.mixin.handanim.accessor.ModelPartAccessor;

@Mixin({AbstractBoatRenderer.class})
public abstract class AbstractBoatRendererMixin {
   @Unique
   private static final Map<Object, ModelPart> RENDERER_LID_CACHE = new WeakHashMap<>();
   @Unique
   private static final String[] LID_NAMES = new String[]{"chest_lid", "lid", "chestlid", "chest_top", "chest", "top"};

   @Shadow
   protected abstract EntityModel<?> model();

   @Inject(
      method = {"extractRenderState(Lnet/minecraft/world/entity/vehicle/boat/AbstractBoat;Lnet/minecraft/client/renderer/entity/state/BoatRenderState;F)V"},
      at = {@At("TAIL")}
   )
   private void handanim$storeBoatState(AbstractBoat var1, BoatRenderState var2, float var3, CallbackInfo var4) {
      if (var2 instanceof gS var5) {
         var5.handanim$setInHand(gQ.c());
         var5.handanim$setVy(var1.getDeltaMovement().y);
         var5.handanim$setChestBoat(var1 instanceof AbstractChestBoat);
         var5.handanim$setLidApplied(false);
         LocalPlayer var6 = Minecraft.getInstance().player;
         var5.handanim$setPlayerRiding(var6 != null && var1.hasPassenger(var6));
      }
   }

   @Inject(
      method = {"submit(Lnet/minecraft/client/renderer/entity/state/BoatRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At("HEAD")}
   )
   private void handanim$animateChestLidFromRenderer(BoatRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      if (var1 instanceof gS var6 && var6.handanim$isInHand() && !var6.handanim$isLidApplied()) {
         ModelPart var7 = resolveRendererLid(this);
         if (var7 != null) {
            float var8 = hk.a(Minecraft.getInstance().player);
            float var9 = var6.handanim$getLidOpen();
            long var10 = System.nanoTime();
            float var12 = hk.a(var9, var8, var6.handanim$getLidLastUpdateNanos(), var10);
            var6.handanim$setLidOpen(var12);
            var6.handanim$setLidLastUpdateNanos(var10);
            var7.xRot = -var12 * (float) (Math.PI / 2);
         }
      }
   }

   @Unique
   private static ModelPart resolveRendererLid(Object var0) {
      if (var0 instanceof AbstractBoatRendererAccessor var1) {
         ModelPart var2 = RENDERER_LID_CACHE.get(var0);
         if (var2 != null) {
            return var2;
         } else {
            ModelPart var3 = findLidInModel(var1.handanim$invokeModel());
            if (var3 != null) {
               RENDERER_LID_CACHE.put(var0, var3);
            }

            return var3;
         }
      } else {
         return null;
      }
   }

   @Unique
   private static ModelPart findLidInModel(EntityModel<?> var0) {
      if (var0 == null) {
         return null;
      } else {
         ModelPart var1 = findRootPart(var0);
         if (var1 == null) {
            return null;
         } else {
            for (String var5 : LID_NAMES) {
               ModelPart var6 = findChildRecursive(var1, var5);
               if (var6 != null) {
                  return var6;
               }
            }

            return null;
         }
      }
   }

   @Unique
   private static ModelPart findLidInPart(ModelPart var0, String var1) {
      if (var0 == null) {
         return null;
      } else {
         if (var1 != null) {
            String var2 = var1.toLowerCase(Locale.ROOT);
            if (var2.contains("lid")) {
               return var0;
            }
         }

         for (String var5 : LID_NAMES) {
            ModelPart var6 = findChildRecursive(var0, var5);
            if (var6 != null) {
               return var6;
            }
         }

         return null;
      }
   }

   @Unique
   private static ModelPart findRootPart(EntityModel<?> var0) {
      return var0 == null ? null : var0.root();
   }

   @Unique
   private static ModelPart findChildRecursive(ModelPart var0, String var1) {
      if (var0 != null && var1 != null) {
         try {
            ModelPart var2 = var0.getChild(var1);
            if (var2 != null) {
               return var2;
            }
         } catch (Throwable var8) {
         }

         Map var9 = getChildren(var0);
         if (var9 != null && !var9.isEmpty()) {
            for (Entry var4 : var9.entrySet()) {
               if (var4.getKey() instanceof String var5 && var5.toLowerCase(Locale.ROOT).contains(var1) && var4.getValue() instanceof ModelPart var6) {
                  return var6;
               }
            }

            for (Object var11 : var9.values()) {
               if (var11 instanceof ModelPart var12) {
                  ModelPart var13 = findChildRecursive(var12, var1);
                  if (var13 != null) {
                     return var13;
                  }
               }
            }

            return null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   @Unique
   private static Map<?, ?> getChildren(ModelPart var0) {
      return var0 == null ? null : ((ModelPartAccessor)var0).handanim$getChildren();
   }
}
