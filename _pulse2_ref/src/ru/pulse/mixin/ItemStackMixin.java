package ru.pulse.mixin;

import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.bO;
import pulse.ca;
import pulse.kC;
import pulse.kX;
import pulse.mA;

@Environment(EnvType.CLIENT)
@Mixin({ItemStack.class})
public class ItemStackMixin {
   @Inject(
      method = {"finishUsingItem"},
      at = {@At("HEAD")}
   )
   private void onItemUseFinish(Level var1, LivingEntity var2, CallbackInfoReturnable<ItemStack> var3) {
      ca var4 = new ca((ItemStack)this, var1, var2);
      bO.a.post(var4);
      if (var4.c()) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"getTooltipLines"},
      at = {@At("RETURN")}
   )
   private void pulse$highlightKnockbackTooltip(TooltipContext var1, @Nullable Player var2, TooltipFlag var3, CallbackInfoReturnable<List<Component>> var4) {
      kX var5 = kC.af;
      if (var5 != null) {
         var5.a((ItemStack)this, (List<Component>)var4.getReturnValue());
      }
   }

   @Inject(
      method = {"hasFoil"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$forceGlint(CallbackInfoReturnable<Boolean> var1) {
      if (mA.a((ItemStack)this)) {
         var1.setReturnValue(true);
      }
   }
}
