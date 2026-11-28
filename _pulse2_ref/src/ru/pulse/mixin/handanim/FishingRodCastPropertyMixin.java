package ru.pulse.mixin.handanim;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.entity.FishingHookRenderer;
import net.minecraft.client.renderer.item.properties.conditional.FishingRodCast;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.gq;
import ru.pulse.mixin.handanim.accessor.PlayerFishingAccessor;

@Mixin({FishingRodCast.class})
public class FishingRodCastPropertyMixin {
   @Inject(
      method = {"get(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/world/entity/LivingEntity;ILnet/minecraft/world/item/ItemDisplayContext;)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void handanim$fixCastWhenStackIsCopied(
      ItemStack var1, ClientLevel var2, LivingEntity var3, int var4, ItemDisplayContext var5, CallbackInfoReturnable<Boolean> var6
   ) {
      if (gq.l()) {
         if (var3 instanceof Player var7
            && var1 != null
            && !var1.isEmpty()
            && (
               var5 == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND
                  || var5 == ItemDisplayContext.FIRST_PERSON_LEFT_HAND
                  || var5 == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND
                  || var5 == ItemDisplayContext.THIRD_PERSON_LEFT_HAND
            )
            && ((PlayerFishingAccessor)var7).handanim$getFishing() != null) {
            HumanoidArm var8 = FishingHookRenderer.getHoldingArm(var7);
            if (var8 != null) {
               ItemStack var9 = var7.getItemHeldByArm(var8);
               if (var9 != null && !var9.isEmpty() && ItemStack.isSameItemSameComponents(var9, var1)) {
                  var6.setReturnValue(true);
               }
            }
         }
      }
   }
}
