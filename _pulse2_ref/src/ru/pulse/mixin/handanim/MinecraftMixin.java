package ru.pulse.mixin.handanim;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.HitResult.Type;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.gr;
import pulse.hU;
import pulse.hV;
import pulse.hz;
import pulse.ii;
import pulse.ij;

@Mixin({Minecraft.class})
public class MinecraftMixin {
   @Inject(
      method = {"handleKeybinds()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;dropItem(Lnet/minecraft/client/player/LocalPlayer;Z)V"
      )}
   )
   private void handanim$onDropKeyUse(CallbackInfo var1) {
      Minecraft var2 = (Minecraft)this;
      if (var2.player != null) {
         LocalPlayer var3 = var2.player;
         ItemStack var4 = var3.getMainHandItem();
         if (var4 != null && !var4.isEmpty()) {
            ij.b(InteractionHand.MAIN_HAND, var4);
            ii.a(InteractionHand.MAIN_HAND, ii.b.c);
         }
      }
   }

   @Inject(
      method = {"startAttack()Z"},
      at = {@At("HEAD")}
   )
   private void handanim$onStartAttackHead(CallbackInfoReturnable<Boolean> var1) {
      Minecraft var2 = (Minecraft)this;
      hz.a();
      hz.a(var2);
   }

   @Inject(
      method = {"startAttack()Z"},
      at = {@At("RETURN")}
   )
   private void handanim$onStartAttackReturn(CallbackInfoReturnable<Boolean> var1) {
      Minecraft var2 = (Minecraft)this;
      boolean var3 = var2.player != null && var2.hitResult != null && var2.hitResult.getType() == Type.BLOCK && gr.d(var2.player.getMainHandItem());
      if (var1.getReturnValue() != null && (Boolean)var1.getReturnValue()) {
         if (var2.player != null && var2.hitResult != null && var2.hitResult.getType() == Type.BLOCK && hV.a(var2.player.getMainHandItem())) {
            hz.f();
         } else if (!var3 || !hU.d() && !hU.l()) {
            hz.g();
         }
      } else if (!var3) {
         hz.f();
      }
   }
}
