package ru.method.linkenvisuals.punchy.mixin.client;

import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.method.linkenvisuals.punchy.client.state.MiningActionTracker;

@Mixin(ClientPlayerInteractionManager.class)
public class MultiPlayerGameModeMiningMixin {
  @Unique
  private boolean punchy$startTargetWasTrackable;
  @Unique
  private boolean punchy$continueTargetWasTrackable;

  public MultiPlayerGameModeMiningMixin() {
  }

  @Inject(method = "attackBlock(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)Z", at = @At("HEAD"))
  private void punchy$captureStartDestroy(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
    this.punchy$startTargetWasTrackable = this.punchy$isTrackableMiningTarget(pos);
  }

  @Inject(method = "attackBlock(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)Z", at = @At("RETURN"))
  private void punchy$onStartDestroy(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
    if (this.punchy$startTargetWasTrackable) {
      Vec3d hitLocation = this.punchy$resolveHitLocation(pos, direction);
      if (Boolean.TRUE.equals(cir.getReturnValue())) {
        MiningActionTracker.recordStart(pos, direction, hitLocation);
      } else {
        MiningActionTracker.recordAttempt(pos, direction, hitLocation);
      }
    }
  }

  @Inject(method = "updateBlockBreakingProgress(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)Z", at = @At("HEAD"))
  private void punchy$captureContinueDestroy(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
    this.punchy$continueTargetWasTrackable = this.punchy$isTrackableMiningTarget(pos);
  }

  @Inject(method = "updateBlockBreakingProgress(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)Z", at = @At("RETURN"))
  private void punchy$onContinueDestroy(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir) {
    if (Boolean.TRUE.equals(cir.getReturnValue()) && this.punchy$continueTargetWasTrackable) {
      MiningActionTracker.recordContinue(pos, direction, this.punchy$resolveHitLocation(pos, direction));
    }
  }

  @Inject(method = "cancelBlockBreaking()V", at = @At("HEAD"))
  private void punchy$onStopDestroy(CallbackInfo ci) {
    MiningActionTracker.recordStop();
  }

  @Unique
  private boolean punchy$isTrackableMiningTarget(BlockPos pos) {
    MinecraftClient client = MinecraftClient.getInstance();
    if (client != null && client.world != null && pos != null) {
      BlockState state = client.world.getBlockState(pos);
      return state != null && !state.isAir();
    } else {
      return false;
    }
  }

  @Unique
  private Vec3d punchy$resolveHitLocation(BlockPos pos, Direction direction) {
    MinecraftClient client = MinecraftClient.getInstance();
    if (client != null && client.crosshairTarget != null && pos != null) {
      HitResult hit = client.crosshairTarget;
      if (!(hit instanceof BlockHitResult blockHit && hit.getType() == Type.BLOCK)) {
        return null;
      } else if (!pos.equals(blockHit.getBlockPos())) {
        return null;
      } else {
        return direction != null && blockHit.getSide() != direction ? null : blockHit.getPos();
      }
    } else {
      return null;
    }
  }
}
