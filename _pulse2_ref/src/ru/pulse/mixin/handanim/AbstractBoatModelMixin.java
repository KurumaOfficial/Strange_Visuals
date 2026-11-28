package ru.pulse.mixin.handanim;

import java.lang.reflect.Field;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.object.boat.AbstractBoatModel;
import net.minecraft.client.renderer.entity.state.BoatRenderState;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.gS;
import pulse.gq;
import pulse.hk;
import ru.pulse.mixin.handanim.accessor.ModelPartAccessor;

@Mixin({AbstractBoatModel.class})
public class AbstractBoatModelMixin {
   @Shadow
   protected ModelPart leftPaddle;
   @Shadow
   protected ModelPart rightPaddle;
   @Unique
   private static final Map<Object, ModelPart> LID_CACHE = new WeakHashMap<>();
   @Unique
   private static final String[] LID_NAMES = new String[]{"chest_lid", "lid", "chestlid", "chest_top", "chest", "top"};

   @Inject(
      method = {"setupAnim(Lnet/minecraft/client/renderer/entity/state/BoatRenderState;)V"},
      at = {@At("TAIL")}
   )
   private void handanim$applyPaddlePhysics(BoatRenderState var1, CallbackInfo var2) {
      if (!gq.t()) {
         if (var1 instanceof gS var3 && var3.handanim$isInHand()) {
            double var4 = var3.handanim$getVy();
            float var6 = var4 < -0.01 ? (float)(-var4) * 1.275F : 0.0F;
            float var7 = 0.0F;
            float var8 = Mth.clamp(var6 + var7, -1.275F, 1.275F);
            this.leftPaddle.xRot += var8;
            this.rightPaddle.xRot += var8;
            ModelPart var9 = findChestRoot(this);
            if (var9 != null) {
               setPartVisible(var9, false);
               var3.handanim$setChestPose(var9.x, var9.y, var9.z, var9.xRot, var9.yRot, var9.zRot);
               var3.handanim$setChestPoseValid(true);
            } else {
               var3.handanim$setChestPoseValid(false);
            }

            ModelPart var10 = resolveLidPart(this);
            if (var10 != null) {
               float var11 = hk.a(Minecraft.getInstance().player);
               float var12 = var3.handanim$getLidOpen();
               long var13 = System.nanoTime();
               float var15 = hk.a(var12, var11, var3.handanim$getLidLastUpdateNanos(), var13);
               var3.handanim$setLidOpen(var15);
               var3.handanim$setLidLastUpdateNanos(var13);
               var3.handanim$setLidApplied(true);
               var10.xRot = -var15 * (float) (Math.PI / 2);
            }
         }

         boolean var16 = gq.l() && shouldHidePaddles(var1);
         setPartVisible(this.leftPaddle, !var16);
         setPartVisible(this.rightPaddle, !var16);
      }
   }

   @Unique
   private static ModelPart resolveLidPart(Object var0) {
      if (var0 == null) {
         return null;
      } else {
         ModelPart var1 = LID_CACHE.get(var0);
         if (var1 != null) {
            return var1;
         } else {
            ModelPart var2 = findLidField(var0);
            if (var2 != null) {
               LID_CACHE.put(var0, var2);
               return var2;
            } else {
               ModelPart var3 = findRootPart(var0);
               if (var3 == null) {
                  return null;
               } else {
                  for (String var7 : LID_NAMES) {
                     var2 = findChildRecursive(var3, var7);
                     if (var2 != null) {
                        break;
                     }
                  }

                  if (var2 != null) {
                     LID_CACHE.put(var0, var2);
                  }

                  return var2;
               }
            }
         }
      }
   }

   @Unique
   private static ModelPart findLidField(Object var0) {
      for (Class var1 = var0.getClass(); var1 != null && var1 != Object.class; var1 = var1.getSuperclass()) {
         for (Field var5 : var1.getDeclaredFields()) {
            if (ModelPart.class.isAssignableFrom(var5.getType())) {
               String var6 = var5.getName().toLowerCase(Locale.ROOT);
               if (var6.contains("lid") || var6.contains("chest")) {
                  try {
                     var5.setAccessible(true);
                     ModelPart var7 = (ModelPart)var5.get(var0);
                     if (var7 != null) {
                        if (var6.contains("lid")) {
                           return var7;
                        }

                        for (String var11 : LID_NAMES) {
                           ModelPart var12 = findChildRecursive(var7, var11);
                           if (var12 != null) {
                              return var12;
                           }
                        }
                     }
                  } catch (IllegalAccessException var13) {
                  }
               }
            }
         }
      }

      return null;
   }

   @Unique
   private static boolean shouldHidePaddles(BoatRenderState var0) {
      if (!(var0 instanceof gS var1)) {
         return false;
      } else {
         Minecraft var2 = Minecraft.getInstance();
         return var2 != null && var2.options != null && var2.options.getCameraType().isFirstPerson() && var1.handanim$isPlayerRiding();
      }
   }

   @Unique
   private static ModelPart findChestRoot(Object var0) {
      ModelPart var1 = findRootPart(var0);
      if (var1 == null) {
         return null;
      } else {
         Map var2 = getChildren(var1);
         if (var2 != null) {
            for (Entry var4 : var2.entrySet()) {
               if (var4.getKey() instanceof String var5) {
                  String var12 = var5.toLowerCase(Locale.ROOT);
                  if (var12.contains("chest") && !var12.contains("lid") && var4.getValue() instanceof ModelPart var7) {
                     return var7;
                  }
               }
            }

            for (Entry var10 : var2.entrySet()) {
               if (var10.getValue() instanceof ModelPart var11 && findChildRecursive(var11, "lid") != null) {
                  return var11;
               }
            }
         }

         return null;
      }
   }

   @Unique
   private static void setPartVisible(ModelPart var0, boolean var1) {
      if (var0 != null) {
         var0.visible = var1;
         var0.skipDraw = !var1;
      }
   }

   @Unique
   private static ModelPart findRootPart(Object var0) {
      return var0 instanceof Model var1 ? var1.root() : null;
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
