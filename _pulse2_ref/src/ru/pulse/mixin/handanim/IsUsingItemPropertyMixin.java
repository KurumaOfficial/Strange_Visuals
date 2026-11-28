package ru.pulse.mixin.handanim;

import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.conditional.IsUsingItem;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.TridentItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.gq;
import pulse.hu;
import pulse.ij;

@Mixin({IsUsingItem.class})
public abstract class IsUsingItemPropertyMixin {
   @Inject(
      method = {"get(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/world/entity/LivingEntity;ILnet/minecraft/world/item/ItemDisplayContext;)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void handanim$suppressUseProperty(
      ItemStack var1, ClientLevel var2, LivingEntity var3, int var4, ItemDisplayContext var5, CallbackInfoReturnable<Boolean> var6
   ) {
      if (!isUsingBlacklistedItem(var3) && !shouldSkipBlacklist(var1, var3) && var3 instanceof Player var7) {
         Minecraft var8 = Minecraft.getInstance();
         if (var8 != null && var8.options != null && var8.options.getCameraType() == CameraType.FIRST_PERSON && var7 == var8.player && var7.isUsingItem()) {
            ItemStack var9 = var7.getUseItem();
            if (var9 != null && !var9.isEmpty() && !var1.isEmpty() && var9 == var1) {
               InteractionHand var10 = resolveHand(var7, var1);
               if (var10 != null) {
                  if (ij.a(var7, var10)) {
                     var6.setReturnValue(false);
                  } else if ((hu.c(var10) || hu.d()) && !shouldPreserveUseProperties(var9)) {
                     var6.setReturnValue(false);
                  }
               }
            }
         }
      }
   }

   private static boolean shouldSkipBlacklist(ItemStack var0, LivingEntity var1) {
      if (var0 == null || var0.isEmpty()) {
         return false;
      } else if (var1 instanceof Player var2) {
         if (!gq.a(var0)) {
            return false;
         } else {
            Minecraft var3 = Minecraft.getInstance();
            return var3 != null && var3.options != null && var3.options.getCameraType() == CameraType.FIRST_PERSON ? var3.player == var2 : false;
         }
      } else {
         return false;
      }
   }

   private static boolean isUsingBlacklistedItem(LivingEntity var0) {
      if (var0 instanceof Player var1) {
         if (!var1.isUsingItem()) {
            return false;
         } else {
            ItemStack var2 = var1.getUseItem();
            return gq.a(var2);
         }
      } else {
         return false;
      }
   }

   private static InteractionHand resolveHand(Player var0, ItemStack var1) {
      if (var1 == null) {
         return null;
      } else {
         ItemStack var2 = var0.getMainHandItem();
         ItemStack var3 = var0.getOffhandItem();
         if (ItemStack.isSameItemSameComponents(var2, var1)) {
            return InteractionHand.MAIN_HAND;
         } else {
            return ItemStack.isSameItemSameComponents(var3, var1) ? InteractionHand.OFF_HAND : null;
         }
      }
   }

   private static boolean shouldPreserveUseProperties(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         return !(var0.getItem() instanceof ShieldItem)
               && !(var0.getItem() instanceof TridentItem)
               && !(var0.getItem() instanceof BowItem)
               && !(var0.getItem() instanceof CrossbowItem)
            ? !hu.d()
            : false;
      } else {
         return false;
      }
   }
}
