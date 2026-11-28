package ru.pulse.mixin.handanim;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.ii;
import pulse.ij;

@Mixin({MultiPlayerGameMode.class})
public class MultiPlayerGameModeMixin {
   @Inject(
      method = {"useItem(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;"},
      at = {@At("HEAD")}
   )
   private void handanim$onUseItemHead(Player var1, InteractionHand var2, CallbackInfoReturnable<InteractionResult> var3) {
      ItemStack var4 = var1 == null ? ItemStack.EMPTY : var1.getItemInHand(var2);
      ij.a(var2, var4);
   }

   @Inject(
      method = {"useItemOn(Lnet/minecraft/client/player/LocalPlayer;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/phys/BlockHitResult;)Lnet/minecraft/world/InteractionResult;"},
      at = {@At("HEAD")}
   )
   private void handanim$onUseItemOnHead(LocalPlayer var1, InteractionHand var2, BlockHitResult var3, CallbackInfoReturnable<InteractionResult> var4) {
      ItemStack var5 = var1 != null && var2 != null ? var1.getItemInHand(var2) : ItemStack.EMPTY;
      ij.c(var2, var5);
      ii.b(var2, ii.b.b, var3);
      ij.a(Minecraft.getInstance(), var2, var3);
   }

   @Inject(
      method = {"useItemOn(Lnet/minecraft/client/player/LocalPlayer;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/phys/BlockHitResult;)Lnet/minecraft/world/InteractionResult;"},
      at = {@At("RETURN")}
   )
   private void handanim$onUseItemOn(LocalPlayer var1, InteractionHand var2, BlockHitResult var3, CallbackInfoReturnable<InteractionResult> var4) {
      InteractionResult var5 = (InteractionResult)var4.getReturnValue();
      boolean var6 = this.shouldTrackUse(var5);
      if (var6) {
         ii.a(var2, ii.b.b, var3);
      } else if (!ij.a(var2) && !this.isBoneMealUse(var1, var2)) {
         ii.a(var2);
      } else {
         ii.a(var2, ii.b.b, var3);
      }
   }

   @Inject(
      method = {"useItem(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;"},
      at = {@At("RETURN")}
   )
   private void handanim$onUseItem(Player var1, InteractionHand var2, CallbackInfoReturnable<InteractionResult> var3) {
      InteractionResult var4 = (InteractionResult)var3.getReturnValue();
      boolean var5 = this.shouldTrackUse(var4);
      if (var5) {
         ii.a(var2, ii.b.a);
      } else {
         ii.a(var2);
      }
   }

   @Inject(
      method = {"interact(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/EntityHitResult;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;"},
      at = {@At("RETURN")}
   )
   private void handanim$onInteract(Player var1, Entity var2, EntityHitResult var3, InteractionHand var4, CallbackInfoReturnable<InteractionResult> var5) {
      InteractionResult var6 = (InteractionResult)var5.getReturnValue();
      boolean var7 = this.shouldTrackUse(var6);
      if (var7) {
         ii.a(var4, ii.b.d);
      }
   }

   private boolean shouldTrackUse(InteractionResult var1) {
      return var1 != null && var1.consumesAction();
   }

   private boolean isBoneMealUse(Player var1, InteractionHand var2) {
      if (var1 != null && var2 != null) {
         ItemStack var3 = var1.getItemInHand(var2);
         return var3 != null && var3.is(Items.BONE_MEAL);
      } else {
         return false;
      }
   }
}
