package ru.method.linkenvisuals.punchy.client.state;

import java.util.Objects;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.Component;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.MathHelper;
import ru.method.linkenvisuals.punchy.client.animation.ItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.PoseHandler;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.render.ToolKindResolver;
import ru.method.linkenvisuals.punchy.client.renderer.layer.VanillaFirstPersonItemLayer;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public class MiningStateMachine {
  private static final long MINING_TARGET_LOCK_NANOS = 250000000L;
  private static final long RECENT_TARGET_GRACE_NANOS = 90000000L;
  private static final long RECENT_MINING_CHAIN_NANOS = 180000000L;
  private static final long MIN_MINING_DURATION_TICKS = 2L;
  private static final long MINING_V2_FASTEST_TRIGGER_TICKS = 1L;
  private static final long MINING_V2_SLOWEST_TRIGGER_TICKS = 6L;
  private static final float MINING_V2_START_SPEED_MIN = 1.0F;
  private static final float MINING_V2_START_SPEED_MAX = 2.35F;
  private static final float MINING_V2_START_SPEED_RESPONSE = 0.45F;
  private static final float STOP_IMMEDIATE_BLEND_OUT_SECONDS = 0.3F;
  private static final int TARGETED_GRACE_TICKS = 2;
  private static final int RECENT_TARGET_GRACE_TICKS = 1;
  private static final int RECENT_CHAIN_GRACE_TICKS = 2;
  private boolean wasMining;
  private long lastTriggerTick = -1L;
  private static final long FAST_TRIGGER_WINDOW_TICKS = 4L;
  private int stopGraceTicks = 0;
  private boolean stopImmediateOnRelease;
  private boolean skipBlendOut;
  private AnimationClip activeClip;
  private Arm activeArm;
  private ItemStack lastMiningStack = ItemStack.EMPTY;
  private long minStopTick = -1L;
  private MiningStateMachine.MiningV2Phase miningV2Phase = MiningStateMachine.MiningV2Phase.NONE;
  private PunchyTuningConfig.CustomAnimationEntry miningV2Entry;
  private AnimationClip miningV2StartClip;
  private AnimationClip miningV2LoopClip;
  private AnimationClip miningV2EndClip;
  private ItemStack lastMiningV2Stack = ItemStack.EMPTY;
  private long miningV2LastTriggerTick = -1L;
  private float miningV2StartSpeed = 1.0F;

  public MiningStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null && client.interactionManager != null) {
      ItemStack stack = client.player.getMainHandStack();
      if (PunchyAnimationManager.isHandBlacklisted(client, Hand.MAIN_HAND)) {
        if (this.wasMining) {
          ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "mining");
          PunchyAnimationManager.POSE_HANDLER.setLooping(false);
          this.stopMiningAnimation(client, true);
          this.clearMiningState();
          this.resetMiningV2();
        } else {
          ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "mining");
        }

        this.wasMining = false;
      } else {
        boolean rawMining = MiningActionTracker.isMiningActive() && client.player != null && !client.player.isSpectator();
        long now = this.currentTick();
        boolean mining = this.shouldKeepMiningActive(rawMining, client, now);
        boolean triggered = MiningActionTracker.consumeTrigger();
        if (triggered && !mining && !client.player.isSpectator()) {
          mining = true;
        }

        if (HandEquipStateMachine.shouldTreatHandOutActive()) {
          this.clearMiningForEquipTransition();
        } else {
          boolean hasMiningV2 = this.hasMiningV2Entry(client, stack) || this.miningV2Phase != MiningStateMachine.MiningV2Phase.NONE;
          if (!this.isFunctionalSwapFromMainToOffhand(client, stack)) {
            if (!mining
              || !HandEquipStateMachine.isEquipInProgress()
              || !this.shouldAbortEquipForMainHand(client)
              || HandEquipStateMachine.abortEquipForAction(client, Hand.MAIN_HAND)) {
              if (!triggered
                || !hasMiningV2
                || !HandEquipStateMachine.isEquipInProgress()
                || !this.shouldAbortEquipForMainHand(client)
                || HandEquipStateMachine.abortEquipForAction(client, Hand.MAIN_HAND)) {
                if (hasMiningV2) {
                  if (!mining
                    && !triggered
                    && this.miningV2Phase != MiningStateMachine.MiningV2Phase.NONE
                    && this.stopImmediateOnRelease
                    && !this.isAttackDown(client)) {
                    PunchyAnimationManager.POSE_HANDLER.setLooping(false);
                    if (this.skipBlendOut) {
                      PunchyAnimationManager.POSE_HANDLER.setBlendOutDurationNext(0.0F);
                    } else {
                      PunchyAnimationManager.POSE_HANDLER.setBlendOutDurationNext(0.3F);
                    }

                    PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
                    ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "mining");
                    this.clearMiningState();
                    this.resetMiningV2();
                    this.wasMining = false;
                  } else {
                    if (!mining && !triggered && this.miningV2Phase == MiningStateMachine.MiningV2Phase.NONE) {
                      ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "mining");
                    } else {
                      ItemAnimationManager.setPersistentType(Hand.MAIN_HAND, "mining", true, true);
                      this.tickMiningV2(client, stack, rawMining, mining, triggered);
                    }

                    this.wasMining = mining;
                  }
                } else {
                  if (mining) {
                    ItemAnimationManager.setPersistentType(Hand.MAIN_HAND, "mining", true, true);
                    PunchyAnimationManager.POSE_HANDLER.setLooping(true);
                    boolean itemChanged = this.hasItemChanged(this.lastMiningStack, stack);
                    if (itemChanged && this.isFunctionalSwapFromMainToOffhand(client, stack)) {
                      this.wasMining = true;
                      return;
                    }

                    if (!this.wasMining || !PunchyAnimationManager.POSE_HANDLER.isPlaying() || itemChanged) {
                      this.playPunch();
                    }
                  } else if (this.wasMining) {
                    if (this.isFunctionalSwapFromMainToOffhand(client, stack)) {
                      this.wasMining = true;
                      return;
                    }

                    ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "mining");
                    PunchyAnimationManager.POSE_HANDLER.setLooping(false);
                    this.stopMiningAnimation(client, false);
                    this.clearMiningState();
                  } else {
                    ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "mining");
                  }

                  this.wasMining = mining;
                }
              }
            }
          }
        }
      }
    }
  }

  private void playPunch() {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc.player != null) {
      ItemStack stack = mc.player.getMainHandStack();
      VanillaFirstPersonItemLayer.ToolKind kind = ToolKindResolver.resolveItemKind(stack, VanillaFirstPersonItemLayer.ToolKind.INGREDIENT);
      PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "mining");
      AnimationClip clip = this.resolveCustomMiningClip(mc, stack, entry);
      String resolutionPath = "custom_entry";
      if (clip == null) {
        CustomAnimationResolver.applyLoopSpeed(null);
        String preferredOption = PunchyTuningConfig.getMixPreferredOptionForStack(stack);
        String preferredTypeOption = PunchyTuningConfig.getMixPreferredOptionForType(stack, "mining");
        clip = PunchyAnimationManager.resolveHandedClip("punch", mc, Hand.MAIN_HAND, preferredOption);
        resolutionPath = "fallback_punch";
        if (stack.getItem() instanceof TridentItem) {
          AnimationClip tridentClip = PunchyAnimationManager.resolveHandedClip("attack_trident", mc, Hand.MAIN_HAND, preferredOption);
          if (tridentClip != null) {
            clip = tridentClip;
            resolutionPath = "fallback_trident";
          }
        } else if (kind == VanillaFirstPersonItemLayer.ToolKind.PICKAXE
          || kind == VanillaFirstPersonItemLayer.ToolKind.HOE
          || kind == VanillaFirstPersonItemLayer.ToolKind.AXE
          || kind == VanillaFirstPersonItemLayer.ToolKind.SHOVEL) {
          if (kind == VanillaFirstPersonItemLayer.ToolKind.AXE) {
            clip = PunchyAnimationManager.resolveHandedClip("mining_sideways", mc, Hand.MAIN_HAND, preferredOption);
            if (clip != null) {
              resolutionPath = "fallback_kind_sideways";
            }
          }

          if (clip == null) {
            clip = PunchyAnimationManager.resolveTypeFallbackClip("mining", mc, Hand.MAIN_HAND, preferredOption);
            if (clip != null) {
              resolutionPath = "fallback_type_alias";
            }
          }

          if (clip == null) {
            if (kind == VanillaFirstPersonItemLayer.ToolKind.PICKAXE || kind == VanillaFirstPersonItemLayer.ToolKind.HOE) {
              clip = PunchyAnimationManager.resolveHandedClip("mining_foward", mc, Hand.MAIN_HAND, preferredOption);
              resolutionPath = "fallback_kind_forward";
            } else if (kind == VanillaFirstPersonItemLayer.ToolKind.AXE) {
              clip = PunchyAnimationManager.resolveHandedClip("mining_foward", mc, Hand.MAIN_HAND, preferredOption);
              resolutionPath = "fallback_kind_axe_forward";
            } else {
              clip = PunchyAnimationManager.resolveHandedClip("mining_digging", mc, Hand.MAIN_HAND, preferredOption);
              resolutionPath = "fallback_kind_digging";
            }
          }
        }
      } else {
        CustomAnimationResolver.applyLoopSpeed(entry);
      }

      if (clip != null) {
        this.stopImmediateOnRelease = CustomAnimationResolver.shouldStopImmediately(entry);
        this.skipBlendOut = CustomAnimationResolver.shouldSkipBlendOut(entry);
        Arm arm = PunchyAnimationManager.getMiningArm();
        this.activeArm = arm;
        this.activeClip = clip;
        this.primeOppositeArmOverlapDuringEquip(mc, Hand.MAIN_HAND, arm);
        PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
        float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
        boolean skipBlendIn = CustomAnimationResolver.shouldSkipBlendInOnIdlePose()
          || this.shouldSkipBlendIn()
          || CustomAnimationResolver.shouldSkipBlendIn(entry);
        CustomAnimationResolver.playConfiguredClip(clip, entry, speedMultiplier, skipBlendIn, false);
        this.lastTriggerTick = this.currentTick();
        this.minStopTick = this.lastTriggerTick + 2L;
        this.lastMiningStack = this.copyStack(stack);
      }
    }
  }

  private ItemStack copyStack(ItemStack stack) {
    return stack != null && !stack.isEmpty() ? stack.copy() : ItemStack.EMPTY;
  }

  private boolean hasItemChanged(ItemStack previous, ItemStack current) {
    ItemStack prev = previous == null ? ItemStack.EMPTY : previous;
    ItemStack now = current == null ? ItemStack.EMPTY : current;
    if (!prev.isOf(now.getItem())) {
      return true;
    } else {
      for (Component<?> dataComponent : now.getComponents()) {
        if (dataComponent.type() != DataComponentTypes.DAMAGE) {
          if (!prev.getComponents().contains(dataComponent.type())) {
            return true;
          }

          if (!Objects.equals(prev.get(dataComponent.type()), dataComponent.value())) {
            return true;
          }
        }
      }

      for (Component<?> dataComponentx : prev.getComponents()) {
        if (dataComponentx.type() != DataComponentTypes.DAMAGE && !now.getComponents().contains(dataComponentx.type())) {
          return true;
        }
      }

      return false;
    }
  }

  private boolean isFunctionalSwapFromMainToOffhand(MinecraftClient client, ItemStack currentMain) {
    if (client != null && client.player != null && this.lastMiningStack != null && !this.lastMiningStack.isEmpty()) {
      ItemStack currentOff = client.player.getOffHandStack();
      return !ItemStack.areItemsAndComponentsEqual(this.lastMiningStack, currentOff) ? false : this.hasItemChanged(this.lastMiningStack, currentMain);
    } else {
      return false;
    }
  }

  private AnimationClip resolveCustomMiningClip(MinecraftClient client, ItemStack stack, PunchyTuningConfig.CustomAnimationEntry entry) {
    return stack != null && entry != null ? CustomAnimationResolver.resolveNamedOrTypeFallback(stack, "mining", entry, client, Hand.MAIN_HAND).clip() : null;
  }

  private boolean hasMiningV2Entry(MinecraftClient client, ItemStack stack) {
    PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "mining_v2");
    if (entry == null) {
      return false;
    } else {
      MiningStateMachine.MiningV2Selection selection = this.resolveMiningV2Selection(client, stack, entry);
      return selection.isValid();
    }
  }

  private void tickMiningV2(MinecraftClient client, ItemStack stack, boolean rawMining, boolean mining, boolean triggered) {
    PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "mining_v2");
    MiningStateMachine.MiningV2Selection selection = entry != null
      ? this.resolveMiningV2Selection(client, stack, entry)
      : MiningStateMachine.MiningV2Selection.INVALID;
    boolean hasTrackableTarget = this.hasTrackableMiningTarget(client);
    if (triggered) {
      this.registerMiningV2Trigger();
    }

    if (this.miningV2Phase == MiningStateMachine.MiningV2Phase.NONE) {
      if (!selection.isValid()) {
        if (mining) {
          PunchyAnimationManager.POSE_HANDLER.setLooping(true);
          if (!this.wasMining || !PunchyAnimationManager.POSE_HANDLER.isPlaying() || this.hasItemChanged(this.lastMiningStack, stack)) {
            this.playPunch();
          }
        }

        return;
      }

      if (!mining && !triggered) {
        return;
      }
    }

    boolean needsRestart = this.miningV2Phase == MiningStateMachine.MiningV2Phase.NONE
      || this.hasItemChanged(this.lastMiningV2Stack, stack)
      || this.miningV2Entry != entry;
    if (needsRestart) {
      if (!selection.isValid()) {
        this.resetMiningV2();
      } else {
        this.miningV2Entry = entry;
        this.stopImmediateOnRelease = CustomAnimationResolver.shouldStopImmediately(entry);
        this.skipBlendOut = CustomAnimationResolver.shouldSkipBlendOut(entry);
        this.miningV2StartClip = selection.start();
        this.miningV2LoopClip = selection.loop();
        this.miningV2EndClip = selection.end();
        this.startMiningV2(selection.start());
        this.lastMiningV2Stack = this.copyStack(stack);
        this.lastMiningStack = this.copyStack(stack);
      }
    } else {
      PunchyTuningConfig.CustomAnimationEntry activeEntry = entry != null ? entry : this.miningV2Entry;
      if (activeEntry != null) {
        CustomAnimationResolver.applyLoopSpeed(activeEntry);
        this.stopImmediateOnRelease = CustomAnimationResolver.shouldStopImmediately(activeEntry);
        this.skipBlendOut = CustomAnimationResolver.shouldSkipBlendOut(activeEntry);
      }

      if (mining && this.miningV2Phase == MiningStateMachine.MiningV2Phase.END && selection.isValid()) {
        this.restartMiningV2FromTrigger(selection.start());
        this.lastMiningV2Stack = this.copyStack(stack);
        this.lastMiningStack = this.copyStack(stack);
      } else if (triggered && this.miningV2Phase == MiningStateMachine.MiningV2Phase.END) {
        this.restartMiningV2FromTrigger(selection.start());
        this.lastMiningV2Stack = this.copyStack(stack);
        this.lastMiningStack = this.copyStack(stack);
      } else {
        this.lastMiningV2Stack = this.copyStack(stack);
        this.lastMiningStack = this.copyStack(stack);
        MiningStateMachine.PoseHandlerWrapper handler = new MiningStateMachine.PoseHandlerWrapper();
        switch (this.miningV2Phase) {
          case START:
            this.applyMiningV2StartSpeed(selection.start());
            if (!handler.isPlaying(selection.start())) {
              if (this.isAttackDown(client) && mining) {
                this.transitionToMiningV2Loop(selection.loop());
              } else {
                this.transitionToMiningV2End(this.miningV2EndClip);
              }
            }
            break;
          case LOOP:
            if (!this.isAttackDown(client) || !mining) {
              this.beginMiningV2LoopEnd();
            } else if (!handler.isPlaying(selection.loop())) {
              this.transitionToMiningV2Loop(selection.loop());
            } else {
              PunchyAnimationManager.POSE_HANDLER.setLooping(true);
            }
            break;
          case LOOP_END_PENDING:
            if (triggered) {
              if (!mining) {
                return;
              }

              this.restartMiningV2FromTrigger(selection.start());
            } else if (handler.isPlaying(selection.loop())) {
              PunchyAnimationManager.POSE_HANDLER.setLooping(false);
            } else {
              this.transitionToMiningV2End(this.miningV2EndClip);
            }
            break;
          case END:
            if (!handler.isPlaying(this.miningV2EndClip) && !handler.isCurrentOrBlending(this.miningV2EndClip)) {
              this.resetMiningV2();
            }
        }
      }
    }
  }

  private void startMiningV2(AnimationClip startClip) {
    if (startClip != null) {
      Arm arm = PunchyAnimationManager.getMiningArm();
      this.activeArm = arm;
      this.activeClip = startClip;
      this.primeOppositeArmOverlapDuringEquip(MinecraftClient.getInstance(), Hand.MAIN_HAND, arm);
      PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
      PunchyAnimationManager.POSE_HANDLER.setLooping(false);
      float speedMultiplier = this.resolveMiningV2StartSpeed(startClip);
      boolean skipBlendIn = true;
      PunchyAnimationManager.POSE_HANDLER.setBlendInDurationNext(0.0F);
      PunchyAnimationManager.POSE_HANDLER.play(startClip, speedMultiplier, skipBlendIn);
      this.miningV2Phase = MiningStateMachine.MiningV2Phase.START;
      this.lastTriggerTick = this.currentTick();
      this.minStopTick = this.lastTriggerTick + 2L;
    }
  }

  private void restartMiningV2FromTrigger(AnimationClip startClip) {
    if (startClip != null) {
      PunchyAnimationManager.POSE_HANDLER.resetImmediate();
      this.startMiningV2(startClip);
    }
  }

  private void transitionToMiningV2Loop(AnimationClip loopClip) {
    if (loopClip != null) {
      Arm arm = PunchyAnimationManager.getMiningArm();
      this.activeArm = arm;
      this.activeClip = loopClip;
      this.primeOppositeArmOverlapDuringEquip(MinecraftClient.getInstance(), Hand.MAIN_HAND, arm);
      PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
      PunchyAnimationManager.POSE_HANDLER.setLooping(true);
      float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(loopClip);
      if (PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
        PunchyAnimationManager.POSE_HANDLER.setBlendInDurationNext(0.06F);
        PunchyAnimationManager.POSE_HANDLER.setBlendInEasingNext(PoseHandler.BlendInEasing.SMOOTH);
        PunchyAnimationManager.POSE_HANDLER.playWithBlendFromCurrentDynamic(loopClip, speedMultiplier, false);
      } else {
        PunchyAnimationManager.POSE_HANDLER.play(loopClip, speedMultiplier, true);
      }

      this.miningV2Phase = MiningStateMachine.MiningV2Phase.LOOP;
    }
  }

  private void transitionToMiningV2End(AnimationClip endClip) {
    this.transitionToMiningV2End(endClip, PoseHandler.BlendInEasing.SMOOTH, 0.08F);
  }

  private void transitionToMiningV2End(AnimationClip endClip, PoseHandler.BlendInEasing easing, float blendDuration) {
    if (endClip == null) {
      this.resetMiningV2();
    } else {
      Arm arm = PunchyAnimationManager.getMiningArm();
      this.activeArm = arm;
      this.activeClip = endClip;
      this.primeOppositeArmOverlapDuringEquip(MinecraftClient.getInstance(), Hand.MAIN_HAND, arm);
      PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
      PunchyAnimationManager.POSE_HANDLER.setLooping(false);
      float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(endClip);
      if (PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
        PunchyAnimationManager.POSE_HANDLER.setRebaseReturnSpeedNext(4.5F);
        PunchyAnimationManager.POSE_HANDLER.playAtTimeRebasedFromCurrentReturnToOrigin(endClip, speedMultiplier, false, 0.0F);
      } else {
        PunchyAnimationManager.POSE_HANDLER.play(endClip, speedMultiplier, true);
      }

      this.miningV2Phase = MiningStateMachine.MiningV2Phase.END;
    }
  }

  private void beginMiningV2LoopEnd() {
    PunchyAnimationManager.POSE_HANDLER.setLooping(false);
    this.transitionToMiningV2End(this.miningV2EndClip, PoseHandler.BlendInEasing.BACK, 0.12F);
  }

  private void registerMiningV2Trigger() {
    long now = this.currentTick();
    float targetSpeed = 1.0F;
    if (this.miningV2LastTriggerTick >= 0L) {
      long intervalTicks = Math.max(1L, now - this.miningV2LastTriggerTick);
      float normalized = 1.0F - (float)(intervalTicks - 1L) / 5.0F;
      normalized = MathHelper.clamp(normalized, 0.0F, 1.0F);
      normalized *= normalized;
      targetSpeed = MathHelper.lerp(normalized, 1.0F, 2.35F);
    }

    this.miningV2StartSpeed = MathHelper.lerp(0.45F, this.miningV2StartSpeed, targetSpeed);
    this.miningV2StartSpeed = MathHelper.clamp(this.miningV2StartSpeed, 1.0F, 2.35F);
    this.miningV2LastTriggerTick = now;
  }

  private float resolveMiningV2StartSpeed(AnimationClip startClip) {
    return PunchyAnimationManager.clipSpeedMultiplier(startClip) * this.miningV2StartSpeed;
  }

  private void applyMiningV2StartSpeed(AnimationClip startClip) {
    if (startClip != null) {
      if (PunchyAnimationManager.POSE_HANDLER.getCurrentClip() == startClip) {
        PunchyAnimationManager.POSE_HANDLER.setSpeedMultiplier(this.resolveMiningV2StartSpeed(startClip));
      }
    }
  }

  private boolean shouldSkipBlendIn() {
    long now = this.currentTick();
    return this.lastTriggerTick > 0L && now - this.lastTriggerTick <= 4L;
  }

  private boolean shouldKeepMiningActive(boolean rawMining, MinecraftClient client, long now) {
    if (rawMining) {
      this.stopGraceTicks = 0;
      return true;
    } else if (this.wasMining && this.minStopTick >= 0L && now < this.minStopTick) {
      return true;
    } else if (this.wasMining && this.isAttackDown(client) && this.isAimingTrackableBlockNow(client) && this.stopGraceTicks < 2) {
      this.stopGraceTicks++;
      return true;
    } else if (this.wasMining && this.isAttackDown(client) && this.hasVeryRecentMiningTarget() && this.stopGraceTicks < 1) {
      this.stopGraceTicks++;
      return true;
    } else if (this.wasMining && this.isAttackDown(client) && this.hasRecentMiningChain() && this.stopGraceTicks < 2) {
      this.stopGraceTicks++;
      return true;
    } else {
      return false;
    }
  }

  private boolean isAttackDown(MinecraftClient client) {
    return client.options != null && client.options.attackKey.isPressed();
  }

  private boolean isAimingTrackableBlockNow(MinecraftClient client) {
    if (client != null && client.world != null && client.crosshairTarget != null) {
      HitResult hit = client.crosshairTarget;
      if (hit.getType() == Type.BLOCK && hit instanceof BlockHitResult blockHit) {
        BlockState state = client.world.getBlockState(blockHit.getBlockPos());
        return state != null && !state.isAir();
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private boolean hasVeryRecentMiningTarget() {
    return MiningActionTracker.peekRecentTarget(90000000L) != null;
  }

  private boolean hasRecentMiningChain() {
    return MiningActionTracker.wasRecentMining(180000000L);
  }

  private void stopMiningAnimation(MinecraftClient client, boolean forceReset) {
    if (!forceReset && this.miningV2Phase != MiningStateMachine.MiningV2Phase.NONE) {
      this.transitionToMiningV2End(this.miningV2EndClip);
    } else {
      if (this.ownsActiveClip()) {
        if (this.skipBlendOut) {
          PunchyAnimationManager.POSE_HANDLER.setBlendOutDurationNext(0.0F);
        }

        if (this.stopImmediateOnRelease && !this.isAttackDown(client)) {
          PunchyAnimationManager.POSE_HANDLER.setBlendOutDurationNext(0.3F);
          PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
          return;
        }

        PunchyAnimationManager.POSE_HANDLER.requestStopAfterCurrent();
      }
    }
  }

  private void clearMiningState() {
    this.stopImmediateOnRelease = false;
    this.skipBlendOut = false;
    this.activeClip = null;
    this.activeArm = null;
    this.lastMiningStack = ItemStack.EMPTY;
    this.minStopTick = -1L;
    this.stopGraceTicks = 0;
    this.lastTriggerTick = -1L;
  }

  private long currentTick() {
    MinecraftClient mc = MinecraftClient.getInstance();
    return mc.world == null ? 0L : mc.world.getTime();
  }

  private void resetMiningV2() {
    this.miningV2Phase = MiningStateMachine.MiningV2Phase.NONE;
    this.miningV2Entry = null;
    this.miningV2StartClip = null;
    this.miningV2LoopClip = null;
    this.miningV2EndClip = null;
    this.activeClip = null;
    this.lastMiningV2Stack = ItemStack.EMPTY;
    this.miningV2LastTriggerTick = -1L;
    this.miningV2StartSpeed = 1.0F;
  }

  private boolean ownsActiveClip() {
    return PunchyAnimationManager.POSE_HANDLER.isCurrentClipOwnedBy(this.activeClip, this.activeArm);
  }

  private boolean shouldAbortEquipForMainHand(MinecraftClient client) {
    if (client == null) {
      return true;
    } else {
      Arm equipArm = PunchyAnimationManager.POSE_HANDLER.getActiveArm();
      if (equipArm == null) {
        return false;
      } else {
        Arm actionArm = PunchyAnimationManager.getUseArm(client, Hand.MAIN_HAND);
        return actionArm == null || actionArm == equipArm;
      }
    }
  }

  private void primeOppositeArmOverlapDuringEquip(MinecraftClient client, Hand hand, Arm actionArm) {
    if (client != null && hand != null && actionArm != null) {
      if (HandEquipStateMachine.isEquipInProgress()) {
        if (hand == Hand.MAIN_HAND) {
          HandEquipStateMachine.prepareOffhandForMainhandAction(client);
        }

        if (PunchyAnimationManager.POSE_HANDLER.getActiveArm() == null) {
          Arm opposite = actionArm == Arm.LEFT ? Arm.RIGHT : Arm.LEFT;
          PunchyAnimationManager.POSE_HANDLER.setActiveArm(opposite);
        }
      }
    }
  }

  private void clearMiningForEquipTransition() {
    ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "mining");
    this.wasMining = false;
    this.clearMiningState();
    this.resetMiningV2();
  }

  private MiningStateMachine.MiningV2Selection resolveMiningV2Selection(MinecraftClient client, ItemStack stack, PunchyTuningConfig.CustomAnimationEntry entry) {
    if (client != null && entry != null) {
      String preferredOption = PunchyTuningConfig.getMixPreferredOptionForEntry(stack, entry);
      AnimationClip start = this.resolveNamedClip(CustomAnimationResolver.resolveStartName(entry), client, preferredOption);
      AnimationClip loop = this.resolveNamedClip(CustomAnimationResolver.resolveLoopingName(entry), client, preferredOption);
      AnimationClip end = this.resolveNamedClip(CustomAnimationResolver.resolveEndName(entry), client, preferredOption);
      return start != null && loop != null && end != null
        ? new MiningStateMachine.MiningV2Selection(start, loop, end)
        : MiningStateMachine.MiningV2Selection.INVALID;
    } else {
      return MiningStateMachine.MiningV2Selection.INVALID;
    }
  }

  private AnimationClip resolveNamedClip(String name, MinecraftClient client, String preferredOption) {
    return name != null && !name.isBlank() ? PunchyAnimationManager.resolveNamedClip(name, client, Hand.MAIN_HAND, preferredOption) : null;
  }

  private boolean hasTrackableMiningTarget(MinecraftClient client) {
    if (client != null && client.world != null && client.crosshairTarget != null) {
      HitResult hit = client.crosshairTarget;
      if (hit.getType() == Type.BLOCK && hit instanceof BlockHitResult blockHit) {
        BlockState state = client.world.getBlockState(blockHit.getBlockPos());
        return state != null && !state.isAir() ? true : MiningActionTracker.peekRecentTarget(250000000L) != null;
      } else {
        return MiningActionTracker.peekRecentTarget(250000000L) != null;
      }
    } else {
      return MiningActionTracker.peekRecentTarget(250000000L) != null;
    }
  }

  private static enum MiningV2Phase {
    NONE,
    START,
    LOOP,
    LOOP_END_PENDING,
    END;

    private MiningV2Phase() {
    }
  }

  private record MiningV2Selection(AnimationClip start, AnimationClip loop, AnimationClip end) {
    private static final MiningStateMachine.MiningV2Selection INVALID = new MiningStateMachine.MiningV2Selection(null, null, null);

    private boolean isValid() {
      return this.start != null && this.loop != null && this.end != null;
    }
  }

  private static final class PoseHandlerWrapper {
    private PoseHandlerWrapper() {
    }

    private boolean isPlaying(AnimationClip clip) {
      return clip != null && PunchyAnimationManager.POSE_HANDLER.isPlaying() && PunchyAnimationManager.POSE_HANDLER.getCurrentClip() == clip;
    }

    private boolean isCurrentOrBlending(AnimationClip clip) {
      return clip != null && PunchyAnimationManager.POSE_HANDLER.getCurrentClip() == clip;
    }
  }
}
