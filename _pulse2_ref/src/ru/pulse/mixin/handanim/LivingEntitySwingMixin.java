package ru.pulse.mixin.handanim;

import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.phys.HitResult.Type;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.gm;
import pulse.hz;
import pulse.ia;
import pulse.ii;

@Mixin({LivingEntity.class})
public class LivingEntitySwingMixin {
   private static final long USE_SWING_GUARD_NANOS = 250000000L;

   @Inject(
      method = {"swing(Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/item/component/SwingAnimation;Z)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void handanim$onSwing(InteractionHand var1, SwingAnimation var2, boolean var3, CallbackInfoReturnable<Boolean> var4) {
      Minecraft var5 = Minecraft.getInstance();
      if (var5 != null && var5.player != null && this == var5.player) {
         if (gm.b(var5)) {
            if (!var3) {
               var4.setReturnValue(false);
            }
         } else if (ii.a() == null
            && !ii.a(250000000L)
            && (var5.options == null || !var5.options.keyUse.isDown() || var5.options.keyAttack.isDown())
            && (var5.hitResult == null || var5.hitResult.getType() != Type.BLOCK || !shouldIgnoreBlockSwing(var5.player.getItemInHand(var1)))) {
            hz.b(var1);
         }
      }
   }

   private static boolean shouldIgnoreBlockSwing(ItemStack var0) {
      return !ia.a(var0);
   }
}
