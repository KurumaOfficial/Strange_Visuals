package ru.pulse.mixin.handanim;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState.LayerRenderState;
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.gY;
import pulse.gg;
import pulse.gq;
import pulse.he;
import pulse.hu;
import ru.pulse.mixin.handanim.accessor.ItemStackRenderStateAccessor;
import ru.pulse.mixin.handanim.accessor.ItemStackRenderStateLayerAccessor;

@Mixin({ItemModelResolver.class})
public class ItemModelResolverMixin {
   private static final ThreadLocal<Boolean> HANDANIM_REENTRANT = ThreadLocal.withInitial(() -> false);
   private static final Map<Item, EnumMap<ItemDisplayContext, ItemTransform>> BASELINE_DISPLAY_CACHE = new HashMap<>();

   private static boolean isBlacklistedForDisplay(ItemStack var0, ItemDisplayContext var1, LivingEntity var2) {
      if (var0 == null || var0.isEmpty()) {
         return false;
      } else if (var2 instanceof Player var3) {
         InteractionHand var4 = resolveInteractionHand(var3, var1);
         return var4 == null ? gq.a(var0) : gq.a(var3, var4);
      } else {
         return gq.a(var0);
      }
   }

   private static InteractionHand resolveInteractionHand(Player var0, ItemDisplayContext var1) {
      if (var0 != null && var1 != null) {
         HumanoidArm var2;
         if (var1 != ItemDisplayContext.FIRST_PERSON_RIGHT_HAND && var1 != ItemDisplayContext.THIRD_PERSON_RIGHT_HAND) {
            if (var1 != ItemDisplayContext.FIRST_PERSON_LEFT_HAND && var1 != ItemDisplayContext.THIRD_PERSON_LEFT_HAND) {
               return null;
            }

            var2 = HumanoidArm.LEFT;
         } else {
            var2 = HumanoidArm.RIGHT;
         }

         boolean var3 = var0.getMainArm() == HumanoidArm.RIGHT;
         if (var2 == HumanoidArm.RIGHT) {
            return var3 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
         } else {
            return var3 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
         }
      } else {
         return null;
      }
   }

   @Inject(
      method = {"updateForLiving(Lnet/minecraft/client/renderer/item/ItemStackRenderState;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lnet/minecraft/world/entity/LivingEntity;)V"},
      at = {@At("RETURN")}
   )
   private void handanim$neutralizeUseTransforms(ItemStackRenderState var1, ItemStack var2, ItemDisplayContext var3, LivingEntity var4, CallbackInfo var5) {
      if (gq.l()) {
         if (!HANDANIM_REENTRANT.get()
            && var2 != null
            && !var2.isEmpty()
            && !isBlacklistedForDisplay(var2, var3, var4)
            && (var3 == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND || var3 == ItemDisplayContext.FIRST_PERSON_LEFT_HAND)
            && var4 != null
            && var2 != null
            && !var2.isEmpty()) {
            if (!var4.isUsingItem()) {
               if (getCachedBaselineTransform(var2, var3) == null) {
                  ItemTransform var6 = resolveLayerTransform(var1);
                  if (var6 != null) {
                     cacheBaselineTransform(var2, var3, var6);
                  }
               }
            } else {
               ItemStack var22 = var4.getUseItem();
               if (var22 != null && !var22.isEmpty() && ItemStack.isSameItemSameComponents(var2, var22)) {
                  ItemTransform var23 = getCachedBaselineTransform(var2, var3);
                  if (var23 != null) {
                     applyTransformToLayers(var1, var23);
                     if (var3 == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND || var3 == ItemDisplayContext.FIRST_PERSON_LEFT_HAND) {
                        gY.a(var2, var1, resolveHand(var3));
                        applyVanillaWeaponDisplay(var1, var2, var3, var4);
                     }
                  } else {
                     ItemStackRenderState var8 = new ItemStackRenderState();
                     boolean var9 = hu.d();
                     HANDANIM_REENTRANT.set(true);
                     hu.a(true);

                     try {
                        ((ItemModelResolver)this).updateForLiving(var8, var2, var3, var4);
                     } finally {
                        hu.a(var9);
                        HANDANIM_REENTRANT.set(false);
                     }

                     ItemStackRenderStateAccessor var10 = (ItemStackRenderStateAccessor)var1;
                     ItemStackRenderStateAccessor var11 = (ItemStackRenderStateAccessor)var8;
                     LayerRenderState[] var12 = var10.handanim$getLayers();
                     LayerRenderState[] var13 = var11.handanim$getLayers();
                     int var14 = Math.min(var10.handanim$getActiveLayerCount(), var11.handanim$getActiveLayerCount());
                     if (var12 != null && var13 != null && var14 > 0) {
                        for (int var15 = 0; var15 < var14 && var15 < var12.length && var15 < var13.length; var15++) {
                           LayerRenderState var16 = var12[var15];
                           LayerRenderState var17 = var13[var15];
                           if (var16 != null && var17 != null) {
                              ItemTransform var18 = ((ItemStackRenderStateLayerAccessor)var16).handanim$getTransform();
                              ItemTransform var19 = ((ItemStackRenderStateLayerAccessor)var17).handanim$getTransform();
                              if (var18 != null && var19 != null) {
                                 ((ItemStackRenderStateLayerAccessor)var16).handanim$setTransform(cloneTransform(var19));
                              }
                           }
                        }

                        if (getCachedBaselineTransform(var2, var3) == null) {
                           ItemTransform var24 = resolveLayerTransform(var8);
                           if (var24 != null) {
                              cacheBaselineTransform(var2, var3, var24);
                           }
                        }

                        if (var3 == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND || var3 == ItemDisplayContext.FIRST_PERSON_LEFT_HAND) {
                           gY.a(var2, var1, resolveHand(var3));
                           applyVanillaWeaponDisplay(var1, var2, var3, var4);
                        }
                     }
                  }
               } else if (getCachedBaselineTransform(var2, var3) == null) {
                  ItemTransform var7 = resolveLayerTransform(var1);
                  if (var7 != null) {
                     cacheBaselineTransform(var2, var3, var7);
                  }
               }
            }
         }
      }
   }

   @Inject(
      method = {"appendItemLayers(Lnet/minecraft/client/renderer/item/ItemStackRenderState;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/ItemOwner;I)V"},
      at = {@At("RETURN")}
   )
   private void handanim$splitAxolotlLayers(
      ItemStackRenderState var1, ItemStack var2, ItemDisplayContext var3, Level var4, ItemOwner var5, int var6, CallbackInfo var7
   ) {
      LivingEntity var8 = var5 instanceof LivingEntity var9 ? var9 : null;
      if (gq.l()) {
         if (!HANDANIM_REENTRANT.get()
            && var2 != null
            && !var2.isEmpty()
            && !isBlacklistedForDisplay(var2, var3, var8)
            && (
               var3 == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND
                  || var3 == ItemDisplayContext.FIRST_PERSON_LEFT_HAND
                  || var3 == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND
                  || var3 == ItemDisplayContext.THIRD_PERSON_LEFT_HAND
            )) {
            gY.a(var2, var1, resolveHand(var3));
            applyVanillaWeaponDisplay(var1, var2, var3, null);
         }
      }
   }

   private static void applyVanillaWeaponDisplay(ItemStackRenderState var0, ItemStack var1, ItemDisplayContext var2, LivingEntity var3) {
      if (var0 != null
         && var1 != null
         && !var1.isEmpty()
         && !isBlacklistedForDisplay(var1, var2, var3)
         && var3 != null
         && gg.b()
         && gq.f()
         && gg.a(var1)
         && (var2 == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND || var2 == ItemDisplayContext.THIRD_PERSON_LEFT_HAND)) {
         ItemTransform var4 = he.a(var1, var2);
         if (var4 == null) {
            var4 = resolveVanillaTransform(var1, var2, var3);
            if (var4 != null) {
               he.a(var1, var2, var4);
            }
         }

         if (var4 != null) {
            ItemStackRenderStateAccessor var5 = (ItemStackRenderStateAccessor)var0;
            LayerRenderState[] var6 = var5.handanim$getLayers();
            int var7 = var5.handanim$getActiveLayerCount();
            if (var6 != null && var7 > 0) {
               for (int var8 = 0; var8 < var7 && var8 < var6.length; var8++) {
                  LayerRenderState var9 = var6[var8];
                  if (var9 != null) {
                     ((ItemStackRenderStateLayerAccessor)var9).handanim$setTransform(var4);
                  }
               }
            }
         }
      }
   }

   private static ItemTransform getCachedBaselineTransform(ItemStack var0, ItemDisplayContext var1) {
      if (var0 != null && !var0.isEmpty() && var1 != null) {
         Item var2 = var0.getItem();
         if (var2 == null) {
            return null;
         } else {
            EnumMap var3 = BASELINE_DISPLAY_CACHE.get(var2);
            if (var3 == null) {
               return null;
            } else {
               ItemTransform var4 = (ItemTransform)var3.get(var1);
               return var4 == null ? null : cloneTransform(var4);
            }
         }
      } else {
         return null;
      }
   }

   private static void cacheBaselineTransform(ItemStack var0, ItemDisplayContext var1, ItemTransform var2) {
      if (var0 != null && !var0.isEmpty() && var1 != null && var2 != null) {
         Item var3 = var0.getItem();
         if (var3 != null) {
            EnumMap var4 = BASELINE_DISPLAY_CACHE.computeIfAbsent(var3, var0x -> new EnumMap<>(ItemDisplayContext.class));
            var4.put(var1, cloneTransform(var2));
         }
      }
   }

   private static ItemTransform cloneTransform(ItemTransform var0) {
      return var0 == null ? null : new ItemTransform(new Vector3f(var0.rotation()), new Vector3f(var0.translation()), new Vector3f(var0.scale()));
   }

   private static void applyTransformToLayers(ItemStackRenderState var0, ItemTransform var1) {
      if (var0 != null && var1 != null) {
         ItemStackRenderStateAccessor var2 = (ItemStackRenderStateAccessor)var0;
         LayerRenderState[] var3 = var2.handanim$getLayers();
         int var4 = var2.handanim$getActiveLayerCount();
         if (var3 != null && var4 > 0) {
            for (int var5 = 0; var5 < var4 && var5 < var3.length; var5++) {
               LayerRenderState var6 = var3[var5];
               if (var6 != null) {
                  ((ItemStackRenderStateLayerAccessor)var6).handanim$setTransform(var1);
               }
            }
         }
      }
   }

   private static ItemTransform resolveVanillaTransform(ItemStack var0, ItemDisplayContext var1, LivingEntity var2) {
      if (var0 == null || var0.isEmpty() || var1 == null) {
         return null;
      } else if (var2 == null) {
         return null;
      } else {
         Minecraft var3 = Minecraft.getInstance();
         if (var3 == null) {
            return null;
         } else {
            ItemModelResolver var4 = var3.getItemModelResolver();
            if (var4 == null) {
               return null;
            } else {
               ItemStackRenderState var5 = new ItemStackRenderState();
               boolean var6 = hu.d();
               HANDANIM_REENTRANT.set(true);
               hu.a(true);

               try {
                  var4.updateForLiving(var5, var0, var1, var2);
               } finally {
                  hu.a(var6);
                  HANDANIM_REENTRANT.set(false);
               }

               return resolveLayerTransform(var5);
            }
         }
      }
   }

   private static ItemTransform resolveLayerTransform(ItemStackRenderState var0) {
      if (var0 == null) {
         return null;
      } else {
         ItemStackRenderStateAccessor var1 = (ItemStackRenderStateAccessor)var0;
         LayerRenderState[] var2 = var1.handanim$getLayers();
         int var3 = var1.handanim$getActiveLayerCount();
         if (var2 != null && var3 > 0) {
            for (int var4 = 0; var4 < var3 && var4 < var2.length; var4++) {
               LayerRenderState var5 = var2[var4];
               if (var5 != null) {
                  ItemTransform var6 = ((ItemStackRenderStateLayerAccessor)var5).handanim$getTransform();
                  if (var6 != null) {
                     return var6;
                  }
               }
            }

            return null;
         } else {
            return null;
         }
      }
   }

   private static boolean isLeftHand(ItemDisplayContext var0) {
      return var0 == ItemDisplayContext.FIRST_PERSON_LEFT_HAND || var0 == ItemDisplayContext.THIRD_PERSON_LEFT_HAND;
   }

   private static InteractionHand resolveHand(ItemDisplayContext var0) {
      return var0 != ItemDisplayContext.FIRST_PERSON_LEFT_HAND && var0 != ItemDisplayContext.THIRD_PERSON_LEFT_HAND
         ? InteractionHand.MAIN_HAND
         : InteractionHand.OFF_HAND;
   }
}
