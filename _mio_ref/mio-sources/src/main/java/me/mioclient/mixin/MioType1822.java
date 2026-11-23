package me.mioclient.mixin;

import me.mioclient.MioType1663;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemPlacementContext.class)
public class MioType1822 extends ItemUsageContext {
   private static int protectionSeed;

   public MioType1822(PlayerEntity var1, Hand var2, BlockHitResult var3) {
      super(var1, var2, var3);
   }

   @Inject(method = "getPlayerLookDirection()Lnet/minecraft/util/math/Direction;", at = @At("HEAD"), cancellable = true)
   private void m$$9oBuHERRMLEgT1Qm8BrdcdhDOAir857nrXq0Tw8lZV4QJjrcl3cASCsX3wzhNJ7FBILUlP1VnvKYaOOhE3BXhjE7aZd6Uf3eI(CallbackInfoReturnable var1) {
      PlayerEntity var2 = this.getPlayer();
      if (var2 != null) {
         var1.setReturnValue(
            MioType1663.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
               var2.getPitch(), var2.getYaw(), 1430462858 ^ protectionSeed
            )
         );
      }
   }
}
