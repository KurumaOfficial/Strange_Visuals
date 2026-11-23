package ru.method.linkenvisuals.punchy.client.state;

import java.util.List;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import ru.method.linkenvisuals.punchy.client.animation.ItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public class FallingStateMachine {
  private static final float MIN_FALL_DISTANCE_BLOCKS = 0.5F;
  private static final float FALLING_ENTRY_EPSILON = 1.0E-4F;
  private static final double FALLING_GROUND_DISTANCE_TRIGGER = 2.0;
  private static final double GROUND_SCAN_DEPTH = 12.0;
  private static final double EARLY_TRIGGER_FALL_VELOCITY = -0.04;
  private static final float FALLING_SPEED_START_BOOST = 15.0F;
  private static final float FALLING_SPEED_END_BOOST = 8.0F;
  private static final long FALLING_SPEED_RAMP_NANOS = 1000000000L;
  private static String activeType;
  private AnimationClip activeClip;
  private PunchyTuningConfig.CustomAnimationEntry activeEntry;
  private long fallingStartNanos = -1L;

  public FallingStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      if (HandEquipStateMachine.isEquipInProgress()) {
        ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "falling");
        ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "falling");
      } else {
        boolean onGround = client.player.isOnGround();
        boolean inWater = client.player.isTouchingWater() || client.player.isSubmergedInWater();
        ClientPlayerEntity player = client.player;
        double deltaY = player.getVelocity().y;
        boolean descending = deltaY < 0.0 || player.fallDistance > 0.0;
        boolean largeFall = client.player.fallDistance >= 0.5 || deltaY <= -0.04;
        double groundDistance = distanceToGround(player);
        float triggerFallBlocks = resolveTriggerFallBlocks(player, groundDistance);
        boolean twoBlocksAboveGround = groundDistance >= 2.0;
        boolean falling = !onGround && !inWater && (twoBlocksAboveGround || descending && largeFall);
        if (!falling) {
          ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "falling");
          ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "falling");
          this.stopIfActive();
        } else {
          ItemAnimationManager.setPersistentType(Hand.MAIN_HAND, "falling", true, true);
          ItemAnimationManager.setPersistentType(Hand.OFF_HAND, "falling", true, true);
          activeType = "falling";
          String desiredType = "falling";
          FallingStateMachine.ClipSelection selection = this.resolveCustomClip(client, desiredType, triggerFallBlocks);
          if (selection.clip == null) {
            if (this.activeClip != null) {
              this.stopIfActive();
            }
          } else {
            AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
            boolean playing = PunchyAnimationManager.POSE_HANDLER.isPlaying();
            if (!playing || !isAttackLikeClip(current)) {
              if (playing && current != selection.clip) {
                this.stopIfActive();
                playing = PunchyAnimationManager.POSE_HANDLER.isPlaying();
                current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
              }

              float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(selection.clip) * this.resolveFallingSpeedBoost();
              if (current == selection.clip && playing) {
                PunchyAnimationManager.POSE_HANDLER.setSpeedMultiplier(speedMultiplier);
              } else {
                Arm arm = selection.hand == null ? null : PunchyAnimationManager.getUseArm(client, selection.hand);
                if (PunchyAnimationManager.isDualHandedActive(client, selection.clip, 0.0F)) {
                  arm = null;
                }

                CustomAnimationResolver.applyLoopSpeed(selection.entry);
                PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
                PunchyAnimationManager.POSE_HANDLER.setLooping(true);
                boolean skipBlendIn = true;
                PunchyAnimationManager.POSE_HANDLER.play(selection.clip, speedMultiplier, skipBlendIn, false);
                this.activeClip = selection.clip;
                this.activeEntry = selection.entry;
                activeType = desiredType;
              }
            }
          }
        }
      }
    }
  }

  private void stopIfActive() {
    if (this.activeClip != null) {
      AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      if (current == this.activeClip) {
        PunchyAnimationManager.POSE_HANDLER.setLooping(false);
        if (CustomAnimationResolver.shouldSkipBlendOut(this.activeEntry)) {
          PunchyAnimationManager.POSE_HANDLER.setBlendOutDurationNext(0.0F);
        }

        PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
      }
    }

    this.activeClip = null;
    activeType = null;
    this.activeEntry = null;
    this.fallingStartNanos = -1L;
  }

  public static String getActiveType() {
    return activeType;
  }

  private FallingStateMachine.ClipSelection resolveCustomClip(MinecraftClient client, String type, float triggerFallBlocks) {
    if (client != null && client.player != null) {
      ItemStack main = client.player.getMainHandStack();
      FallingStateMachine.ClipSelection selection = this.resolveFromStack(client, main, Hand.MAIN_HAND, type, triggerFallBlocks);
      if (selection.clip != null) {
        return selection;
      } else {
        ItemStack off = client.player.getOffHandStack();
        return this.resolveFromStack(client, off, Hand.OFF_HAND, type, triggerFallBlocks);
      }
    } else {
      return new FallingStateMachine.ClipSelection(null, null, null);
    }
  }

  private FallingStateMachine.ClipSelection resolveFromStack(MinecraftClient client, ItemStack stack, Hand hand, String type, float triggerFallBlocks) {
    if (stack == null) {
      return new FallingStateMachine.ClipSelection(null, null, null);
    } else {
      PunchyTuningConfig.CustomAnimationEntry entry = this.resolveBestEntryForFalling(stack, type, triggerFallBlocks);
      CustomAnimationResolver.ClipLookup lookup = CustomAnimationResolver.resolveNamedOrTypeFallback(stack, type, entry, client, hand);
      return lookup.clip() == null
        ? new FallingStateMachine.ClipSelection(null, null, null)
        : new FallingStateMachine.ClipSelection(lookup.clip(), hand, entry);
    }
  }

  private PunchyTuningConfig.CustomAnimationEntry resolveBestEntryForFalling(ItemStack stack, String type, float triggerFallBlocks) {
    List<PunchyTuningConfig.CustomAnimationEntry> entries = CustomAnimationResolver.findEntries(stack, type);
    if (entries != null && !entries.isEmpty()) {
      PunchyTuningConfig.CustomAnimationEntry best = null;
      float bestMinBlocks = -1.0F;

      for (PunchyTuningConfig.CustomAnimationEntry candidate : entries) {
        if (candidate != null) {
          float minBlocks = resolveMinBlocks(candidate);
          if (!(triggerFallBlocks + 1.0E-4F < minBlocks) && (best == null || minBlocks > bestMinBlocks)) {
            best = candidate;
            bestMinBlocks = minBlocks;
          }
        }
      }

      return best;
    } else {
      return null;
    }
  }

  private static float resolveMinBlocks(PunchyTuningConfig.CustomAnimationEntry entry) {
    return entry != null && entry.min_blocks != null ? Math.max(0.0F, entry.min_blocks) : 0.0F;
  }

  private static float resolveTriggerFallBlocks(ClientPlayerEntity player, double groundDistance) {
    if (player == null) {
      return 0.0F;
    } else {
      float current = (float)Math.max(0.0, player.fallDistance);
      float distanceToGround = (float)Math.max(0.0, groundDistance);
      return current + distanceToGround;
    }
  }

  private static double distanceToGround(ClientPlayerEntity player) {
    if (player != null && player.getWorld() != null) {
      Box box = player.getBoundingBox();
      double feetY = box.minY + 0.01;
      double insetX = Math.max(0.01, (box.maxX - box.minX) * 0.35);
      double insetZ = Math.max(0.01, (box.maxZ - box.minZ) * 0.35);
      double centerX = (box.minX + box.maxX) * 0.5;
      double centerZ = (box.minZ + box.maxZ) * 0.5;
      double[] xs = new double[]{centerX, box.minX + insetX, box.maxX - insetX, box.minX + insetX, box.maxX - insetX};
      double[] zs = new double[]{centerZ, box.minZ + insetZ, box.minZ + insetZ, box.maxZ - insetZ, box.maxZ - insetZ};
      double best = -1.0;

      for (int i = 0; i < xs.length; i++) {
        Vec3d start = new Vec3d(xs[i], feetY, zs[i]);
        Vec3d end = start.subtract(0.0, 12.0, 0.0);
        BlockHitResult hit = player.getWorld().raycast(new RaycastContext(start, end, ShapeType.COLLIDER, FluidHandling.NONE, player));
        if (hit.getType() == Type.BLOCK) {
          double distance = Math.max(0.0, start.y - hit.getPos().y);
          if (distance > best) {
            best = distance;
          }
        }
      }

      return best;
    } else {
      return -1.0;
    }
  }

  private float resolveFallingSpeedBoost() {
    long now = System.nanoTime();
    if (this.fallingStartNanos < 0L) {
      this.fallingStartNanos = now;
      return 15.0F;
    } else {
      long elapsed = Math.max(0L, now - this.fallingStartNanos);
      float t = Math.min(1.0F, (float)elapsed / 1.0E9F);
      return MathHelper.lerp(t, 15.0F, 8.0F);
    }
  }

  private static boolean isAttackLikeClip(AnimationClip clip) {
    if (clip == null) {
      return false;
    } else {
      String name = clip.getName();
      if (name != null && !name.isBlank()) {
        String normalized = name.trim().toLowerCase(Locale.ROOT);
        return normalized.contains("attack") || normalized.contains("critical");
      } else {
        return false;
      }
    }
  }

  private record ClipSelection(AnimationClip clip, Hand hand, PunchyTuningConfig.CustomAnimationEntry entry) {
  }
}
