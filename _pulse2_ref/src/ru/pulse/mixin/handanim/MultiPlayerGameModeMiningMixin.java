package ru.pulse.mixin.handanim;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.hU;

@Mixin({MultiPlayerGameMode.class})
public class MultiPlayerGameModeMiningMixin {
   @Unique
   private boolean handanim$startTargetWasTrackable;
   @Unique
   private boolean handanim$continueTargetWasTrackable;

   @Inject(
      method = {"startDestroyBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Z"},
      at = {@At("HEAD")}
   )
   private void handanim$captureStartDestroy(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      this.handanim$startTargetWasTrackable = this.handanim$isTrackableMiningTarget(var1);
   }

   @Inject(
      method = {"startDestroyBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Z"},
      at = {@At("RETURN")}
   )
   private void handanim$onStartDestroy(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      if (this.handanim$startTargetWasTrackable) {
         Vec3 var4 = this.handanim$resolveHitLocation(var1, var2);
         if (Boolean.TRUE.equals(var3.getReturnValue())) {
            hU.a(var1, var2, var4);
         } else {
            hU.c(var1, var2, var4);
         }

         Minecraft var5 = Minecraft.getInstance();
         if (var5 != null && var5.player != null && var5.player.getVehicle() != null) {
            boolean var7 = true;
         } else {
            boolean var6 = false;
         }
      }
   }

   @Inject(
      method = {"continueDestroyBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Z"},
      at = {@At("HEAD")}
   )
   private void handanim$captureContinueDestroy(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      this.handanim$continueTargetWasTrackable = this.handanim$isTrackableMiningTarget(var1);
   }

   @Inject(
      method = {"continueDestroyBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Z"},
      at = {@At("RETURN")}
   )
   private void handanim$onContinueDestroy(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      if (Boolean.TRUE.equals(var3.getReturnValue()) && this.handanim$continueTargetWasTrackable) {
         hU.b(var1, var2, this.handanim$resolveHitLocation(var1, var2));
      }
   }

   @Inject(
      method = {"stopDestroyBlock()V"},
      at = {@At("HEAD")}
   )
   private void handanim$onStopDestroy(CallbackInfo var1) {
      hU.c();
   }

   @Unique
   private boolean handanim$isTrackableMiningTarget(BlockPos var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2 != null && var2.level != null && var1 != null) {
         BlockState var3 = var2.level.getBlockState(var1);
         return var3 != null && !var3.isAir();
      } else {
         return false;
      }
   }

   @Unique
   private Vec3 handanim$resolveHitLocation(BlockPos var1, Direction var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3 != null && var3.hitResult != null && var1 != null) {
         HitResult var4 = var3.hitResult;
         if (!(var4 instanceof BlockHitResult var5 && var4.getType() == Type.BLOCK)) {
            return null;
         } else if (!var1.equals(var5.getBlockPos())) {
            return null;
         } else {
            return var2 != null && var5.getDirection() != var2 ? null : var5.getLocation();
         }
      } else {
         return null;
      }
   }
}
