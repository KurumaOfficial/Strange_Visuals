package ru.method.linkenvisuals.punchy.client.state;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public final class MiningActionTracker {
  private static boolean miningActive;
  private static boolean triggered;
  private static boolean miningMud;
  private static BlockPos miningPos;
  private static Direction miningFace = Direction.NORTH;
  private static Vec3d miningHitLocation;
  private static long triggerEpoch;
  private static long lastRecordNano;
  private static BlockPos lastTrackablePos;
  private static Direction lastTrackableFace = Direction.NORTH;
  private static Vec3d lastTrackableHitLocation;
  private static BlockState lastTrackableState;
  private static long lastTrackableNano;

  private MiningActionTracker() {
  }

  public static void recordStart() {
    recordStart(null, null);
  }

  public static void recordContinue() {
    recordContinue(null, null);
  }

  public static void recordStart(BlockPos pos) {
    recordStart(pos, null);
  }

  public static void recordStart(BlockPos pos, Direction face) {
    recordStart(pos, face, null);
  }

  public static void recordStart(BlockPos pos, Direction face, Vec3d hitLocation) {
    miningActive = true;
    triggered = true;
    triggerEpoch++;
    miningPos = pos;
    if (face != null) {
      miningFace = face;
    }

    miningHitLocation = hitLocation;
    BlockState state = resolveState(pos);
    miningMud = isMudBlock(state);
    cacheTrackableTarget(pos, face, hitLocation, state);
    lastRecordNano = System.nanoTime();
  }

  public static void recordContinue(BlockPos pos) {
    recordContinue(pos, null);
  }

  public static void recordContinue(BlockPos pos, Direction face) {
    recordContinue(pos, face, null);
  }

  public static void recordContinue(BlockPos pos, Direction face, Vec3d hitLocation) {
    miningActive = true;
    miningPos = pos;
    if (face != null) {
      miningFace = face;
    }

    miningHitLocation = hitLocation;
    BlockState state = resolveState(pos);
    miningMud = isMudBlock(state);
    cacheTrackableTarget(pos, face, hitLocation, state);
    lastRecordNano = System.nanoTime();
  }

  public static void recordAttempt(BlockPos pos, Direction face, Vec3d hitLocation) {
    triggered = true;
    triggerEpoch++;
    miningPos = pos;
    if (face != null) {
      miningFace = face;
    }

    miningHitLocation = hitLocation;
    BlockState state = resolveState(pos);
    miningMud = isMudBlock(state);
    cacheTrackableTarget(pos, face, hitLocation, state);
    lastRecordNano = System.nanoTime();
  }

  public static void recordStop() {
    miningActive = false;
    miningMud = false;
    miningPos = null;
    miningFace = Direction.NORTH;
    miningHitLocation = null;
  }

  public static boolean isMiningActive() {
    return miningActive;
  }

  public static boolean isMiningMud() {
    return miningMud;
  }

  public static boolean consumeTrigger() {
    if (!triggered) {
      return false;
    } else {
      triggered = false;
      return true;
    }
  }

  public static MiningActionTracker.Target peekTarget() {
    if (!miningActive) {
      return null;
    } else {
      BlockState state = resolveState(miningPos);
      return miningPos != null && state != null && !state.isAir()
        ? new MiningActionTracker.Target(miningPos, miningFace, state, miningHitLocation)
        : null;
    }
  }

  public static MiningActionTracker.Target peekRecentTarget(long windowNanos) {
    if (windowNanos > 0L && lastTrackableNano > 0L) {
      if (System.nanoTime() - lastTrackableNano > windowNanos) {
        return null;
      } else {
        return lastTrackablePos != null && lastTrackableState != null && !lastTrackableState.isAir()
          ? new MiningActionTracker.Target(lastTrackablePos, lastTrackableFace, lastTrackableState, lastTrackableHitLocation)
          : null;
      }
    } else {
      return null;
    }
  }

  public static BlockPos peekPos() {
    return miningPos;
  }

  public static Direction peekFace() {
    return miningFace;
  }

  public static BlockState peekState() {
    return resolveState(miningPos);
  }

  public static long peekEpoch() {
    return triggerEpoch;
  }

  public static boolean wasRecentMining(long windowNanos) {
    return windowNanos > 0L && lastRecordNano > 0L ? System.nanoTime() - lastRecordNano <= windowNanos : false;
  }

  private static BlockState resolveState(BlockPos pos) {
    MinecraftClient mc = MinecraftClient.getInstance();
    return mc != null && mc.world != null && pos != null ? mc.world.getBlockState(pos) : null;
  }

  private static boolean isMudBlock(BlockState state) {
    return state == null
      ? false
      : state.isOf(Blocks.MUD)
        || state.isOf(Blocks.PACKED_MUD)
        || state.isOf(Blocks.MUD_BRICKS)
        || state.isOf(Blocks.MUDDY_MANGROVE_ROOTS);
  }

  private static void cacheTrackableTarget(BlockPos pos, Direction face, Vec3d hitLocation, BlockState state) {
    if (pos != null && state != null && !state.isAir()) {
      lastTrackablePos = pos.toImmutable();
      lastTrackableFace = face != null ? face : miningFace;
      lastTrackableHitLocation = hitLocation;
      lastTrackableState = state;
      lastTrackableNano = System.nanoTime();
    }
  }

  public record Target(BlockPos pos, Direction face, BlockState state, Vec3d hitLocation) {
  }
}
