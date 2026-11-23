package ru.method.linkenvisuals.punchy.client.state;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Locale;
import java.util.Objects;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.Component;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ShieldItem;
import net.minecraft.item.TridentItem;
import net.minecraft.registry.Registries;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import org.joml.Vector3f;
import ru.method.linkenvisuals.punchy.client.PunchyClient;
import ru.method.linkenvisuals.punchy.client.animation.ItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.animation.data.BoneTrack;
import ru.method.linkenvisuals.punchy.client.animation.data.Keyframe;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;
import ru.method.linkenvisuals.punchy.platform.Services;

public class HandEquipStateMachine {
  private static final boolean LOG_OFFHAND_DETACH_DEBUG = false;
  private static final boolean LOG_WALK_ON_WATER_EQUIP_DEBUG = true;
  private static final long OFFHAND_USE_UNSUPPRESS_WINDOW_NANOS = 1800000000L;
  private static HandEquipStateMachine instance;
  private static volatile boolean equipActive;
  private static volatile String activeType;
  private static volatile int handOutGraceTicks;
  private static volatile boolean syncRequested;
  private static volatile int vanillaHandOutMainTicks;
  private static volatile int vanillaHandOutOffTicks;
  private static volatile int lastEquipTransitionPlayerTick = -1;
  private static final String EFFECT_SWAP_END = "swap_end";
  private static final String EFFECT_SWAP = "swap_items";
  private static final String EFFECT_SWAP_ITEM = "swap_item";
  private static final int VANILLA_HAND_OUT_TICKS = 4;
  private static final int HOTBAR_RAPID_WINDOW_TICKS = 4;
  private static final int HOTBAR_RAPID_MIN_STREAK = 2;
  private static final int F_SWAP_BURST_WINDOW_TICKS = 10;
  private static final int F_SWAP_BURST_MIN_COUNT = 2;
  private static final float HOTBAR_HAND_OUT_SPEED_BOOST = 2.6F;
  private static final float HAND_OUT_ACTION_BLEND_SECONDS = 0.1F;
  private static final float HAND_OUT_TO_HAND_IN_EARLY_TRANSITION_SECONDS = 0.05F;
  private static final float WALK_ON_WATER_MIN_REBASE_TIME = 5.0E-4F;
  private HandEquipStateMachine.Phase phase = HandEquipStateMachine.Phase.IDLE;
  private boolean initialized;
  private int lastHotbarSlot = -1;
  private int hotbarRapidWindowTicks;
  private int hotbarChangeStreak;
  private final Deque<Integer> recentFunctionalSwapTicks = new ArrayDeque<>();
  private ItemStack renderedMain = ItemStack.EMPTY;
  private ItemStack renderedOff = ItemStack.EMPTY;
  private ItemStack pendingMain = ItemStack.EMPTY;
  private ItemStack pendingOff = ItemStack.EMPTY;
  private boolean pendingMainChange;
  private boolean pendingOffChange;
  private boolean pickupRevealMainOnRaise;
  private boolean pickupRevealOffOnRaise;
  private boolean deferSwapWithoutEquip;
  private boolean skipNextEquipMain;
  private boolean skipNextEquipOff;
  private boolean swapTriggered;
  private boolean cycleMain;
  private boolean cycleOff;
  private boolean pausedByUseClip;
  private boolean suppressOffhandRender;
  private boolean hideOffhandTridentThrowCache;
  private boolean offhandRevealPending;
  private boolean offhandAwaitingHandIn;
  private boolean pendingBlacklistHandInMain;
  private boolean pendingBlacklistHandInOff;
  private boolean blacklistTransitionHandIn;
  private boolean lastOffhandEmpty = true;
  private boolean pendingMainActionClear;
  private boolean pendingOffActionClear;
  private AnimationClip pendingMainActionClearClip;
  private AnimationClip pendingOffActionClearClip;
  private float pendingMainActionClearTime;
  private float pendingOffActionClearTime;
  private AnimationClip activeHandInClip;
  private AnimationClip activeHandOutClip;
  private Arm activeHandInArm;
  private boolean detachedOffhandEquip;
  private boolean shieldOppositeEquip;
  private String lastOffhandDebugSnapshot = "";

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      ClientPlayerEntity player = client.player;
      if (!this.initialized) {
        this.initialize(player);
      }

      if (syncRequested && !this.shouldDeferRenderedSyncDuringShieldOppositeEquip()) {
        syncRequested = false;
        this.syncRenderedItems(player);
      }

      ItemStack currentMain = player.getMainHandStack();
      ItemStack currentOff = player.getOffHandStack();
      this.updateSkipEquipLatches(currentMain, currentOff);
      boolean hotbarChanged = this.updateHotbarSlot(player);
      if (hotbarChanged) {
        this.hotbarChangeStreak = Math.min(8, this.hotbarChangeStreak + 1);
        this.hotbarRapidWindowTicks = 4;
      } else if (this.hotbarRapidWindowTicks > 0) {
        this.hotbarRapidWindowTicks--;
      } else {
        this.hotbarChangeStreak = 0;
      }

      boolean blockingClipActive = this.isBlockingEquipClipActive(currentMain);
      if (blockingClipActive) {
        this.pausedByUseClip = true;
        if (currentMain.isEmpty() && !this.renderedMain.isEmpty()) {
          this.renderedMain = ItemStack.EMPTY;
        }
      } else if (this.pausedByUseClip && this.phase != HandEquipStateMachine.Phase.IDLE) {
        this.resumeEquipClip(player);
        this.pausedByUseClip = false;
      } else if (this.pausedByUseClip) {
        this.pausedByUseClip = false;
      }

      boolean suppressMainEquipChange = this.updatePendingActionClearMain(currentMain, currentOff);
      boolean suppressOffEquipChange = this.updatePendingActionClearOff(currentOff, currentMain);
      boolean mainChanged = !suppressMainEquipChange
        && (this.hasItemChanged(this.renderedMain, currentMain) || hotbarChanged && this.shouldAnimateHotbarChange(this.renderedMain, currentMain));
      boolean offChanged = !suppressOffEquipChange && this.hasItemChanged(this.renderedOff, currentOff);
      this.updateOffhandRevealPending(player, currentOff, offChanged);
      this.updateOffhandAwaitingHandIn(player, currentOff);
      this.suppressOffhandRender = this.shouldSuppressOffhandRender(currentOff);
      switch (this.phase) {
        case IDLE:
          this.handleIdle(client, player, currentMain, currentOff, mainChanged, offChanged);
          break;
        case LOWERING:
          this.handleLowering(client, player, currentMain, currentOff, hotbarChanged);
          break;
        case RAISING:
          this.handleRaising(client, player, currentMain, currentOff, hotbarChanged);
      }

      equipActive = this.phase != HandEquipStateMachine.Phase.IDLE;

      activeType = switch (this.phase) {
        case IDLE -> null;
        case LOWERING -> "hand_out";
        case RAISING -> "hand_in";
      };
      if ("hand_out".equals(activeType) && this.cycleOff) {
        handOutGraceTicks = 2;
      } else if (handOutGraceTicks > 0) {
        handOutGraceTicks--;
      }

      if (this.phase == HandEquipStateMachine.Phase.LOWERING) {
        if (this.cycleMain) {
          ItemAnimationManager.setPersistentType(Hand.MAIN_HAND, "hand_out", false);
        } else {
          ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "hand_out");
        }

        if (this.cycleOff && !this.shouldSuppressOffhandHandOut(player, currentOff)) {
          ItemAnimationManager.setPersistentType(Hand.OFF_HAND, "hand_out", false);
        } else {
          ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "hand_out");
        }

        ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "hand_in");
        ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "hand_in");
      } else if (this.phase == HandEquipStateMachine.Phase.RAISING) {
        if (this.cycleMain) {
          ItemAnimationManager.setPersistentType(Hand.MAIN_HAND, "hand_in", false);
        } else {
          ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "hand_in");
        }

        if (this.cycleOff) {
          ItemAnimationManager.setPersistentType(Hand.OFF_HAND, "hand_in", false);
        } else {
          ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "hand_in");
        }

        ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "hand_out");
        ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "hand_out");
      } else {
        ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "hand_out");
        ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "hand_out");
        ItemAnimationManager.clearPersistentType(Hand.MAIN_HAND, "hand_in");
        ItemAnimationManager.clearPersistentType(Hand.OFF_HAND, "hand_in");
      }

      this.logOffhandState(player, currentOff);
    }
  }

  public HandEquipStateMachine() {
    instance = this;
  }

  public static void requestRenderedSync() {
    syncRequested = true;
  }

  public static void triggerPickupEquipCycle(MinecraftClient client, Hand hand) {
    if (instance != null && client != null) {
      ClientPlayerEntity targetHand = client.player;
      if (targetHand instanceof ClientPlayerEntity) {
        Hand targetHandx = hand == null ? Hand.MAIN_HAND : hand;
        instance.forcePickupEquipCycle(targetHand, targetHandx);
        return;
      }
    }
  }

  public static void triggerImmediateEquipCycle(MinecraftClient client, Hand hand) {
    if (instance != null && client != null) {
      ClientPlayerEntity targetHand = client.player;
      if (targetHand instanceof ClientPlayerEntity) {
        Hand targetHandx = hand == null ? Hand.MAIN_HAND : hand;
        instance.forceImmediateEquipCycle(targetHand, targetHandx);
        return;
      }
    }
  }

  private void handleIdle(
    MinecraftClient client, ClientPlayerEntity player, ItemStack currentMain, ItemStack currentOff, boolean mainChanged, boolean offChanged
  ) {
    boolean walkOnWaterActive = this.isWalkOnWaterPoseActive() || CustomAnimationResolver.shouldAutoBlendFromWalkOnWater();
    boolean functionalOffhandSwap = this.isFunctionalOffhandSwap(this.renderedMain, this.renderedOff, currentMain, currentOff, mainChanged, offChanged, false);
    boolean allowWalkOnWaterEquip = walkOnWaterActive && (mainChanged && !offChanged || functionalOffhandSwap);
    if (!this.handleBlacklistToPunchyTransition(player, currentMain, currentOff, mainChanged, offChanged)) {
      if (this.deferSwapWithoutEquip) {
        if (mainChanged || offChanged) {
          this.queuePending(player, currentMain, currentOff, mainChanged, offChanged, false);
        }

        if (!this.isSkipHandEquipWindowActive()) {
          this.applyPending(player);
          this.deferSwapWithoutEquip = false;
          this.skipNextEquipMain = false;
          this.skipNextEquipOff = false;
        } else {
          this.applyEquipOverrides(player);
        }
      } else if (!mainChanged && !offChanged
        || !this.shouldPreserveCurrentClipForHandOut()
        || !ItemAnimationManager.isTypeActive("mining") && !MiningActionTracker.wasRecentMining(250000000L)) {
        if (this.isLoopingActionClip() && !allowWalkOnWaterEquip) {
          if (mainChanged) {
            this.renderedMain = this.copyStack(currentMain);
          }

          if (offChanged) {
            this.renderedOff = this.copyStack(currentOff);
          }

          this.pendingMainChange = false;
          this.pendingOffChange = false;
          this.applyEquipOverrides(player);
        } else {
          boolean blockEquip = this.shouldBlockEquip(client, currentMain, mainChanged, offChanged);
          if (allowWalkOnWaterEquip || !blockEquip || !mainChanged && !offChanged) {
            if ((allowWalkOnWaterEquip || !blockEquip) && (mainChanged || offChanged)) {
              if (this.shouldSkipHandEquipOnSwap(currentMain, currentOff, mainChanged, offChanged)) {
                this.queuePending(player, currentMain, currentOff, mainChanged, offChanged, false);
                this.deferSwapWithoutEquip = true;
                this.applyEquipOverrides(player);
              } else {
                this.queuePending(player, currentMain, currentOff, mainChanged, offChanged, false);
                this.hideOffhandTridentThrowCache = this.shouldHideOffhandTridentThrowCache(currentOff, offChanged);
                this.startLowering(player);
              }
            } else {
              this.renderedMain = this.copyStack(currentMain);
              this.renderedOff = this.copyStack(currentOff);
              this.hideOffhandTridentThrowCache = false;
              this.applyEquipOverrides(player);
            }
          } else {
            this.clearRenderedEmptyHandsWhileUseBlocksEquip(player, currentMain, currentOff, mainChanged, offChanged);
            this.queuePending(player, currentMain, currentOff, mainChanged, offChanged, false);
            this.applyEquipOverrides(player);
          }
        }
      } else {
        this.queuePending(player, currentMain, currentOff, mainChanged, offChanged, false);
        this.startLowering(player);
      }
    }
  }

  private void forcePickupEquipCycle(ClientPlayerEntity player, Hand hand) {
    if (player != null) {
      ItemStack currentMain = player.getMainHandStack();
      ItemStack currentOff = player.getOffHandStack();
      if (hand == Hand.OFF_HAND) {
        this.pendingOffChange = true;
        this.pendingOff = this.copyStack(currentOff);
        this.renderedOff = ItemStack.EMPTY;
        this.pendingMainChange = false;
        this.pickupRevealOffOnRaise = true;
        this.pickupRevealMainOnRaise = false;
      } else {
        this.pendingMainChange = true;
        this.pendingMain = this.copyStack(currentMain);
        this.renderedMain = ItemStack.EMPTY;
        this.pendingOffChange = false;
        this.pickupRevealMainOnRaise = true;
        this.pickupRevealOffOnRaise = false;
      }

      this.deferSwapWithoutEquip = false;
      this.skipNextEquipMain = false;
      this.skipNextEquipOff = false;
      this.pausedByUseClip = false;
      if (this.phase == HandEquipStateMachine.Phase.IDLE) {
        this.startLowering(player);
      } else if (this.phase == HandEquipStateMachine.Phase.RAISING) {
        this.activeHandInClip = null;
        this.activeHandInArm = null;
        this.phase = HandEquipStateMachine.Phase.IDLE;
        this.startLowering(player);
      } else {
        this.applyEquipOverrides(player);
      }
    }
  }

  private void forceImmediateEquipCycle(ClientPlayerEntity player, Hand hand) {
    if (player != null) {
      ItemStack currentMain = player.getMainHandStack();
      ItemStack currentOff = player.getOffHandStack();
      if (hand == Hand.OFF_HAND) {
        this.pendingOffChange = true;
        this.pendingOff = this.copyStack(currentOff);
        this.pendingMainChange = false;
      } else {
        this.pendingMainChange = true;
        this.pendingMain = this.copyStack(currentMain);
        this.pendingOffChange = false;
      }

      this.pickupRevealMainOnRaise = false;
      this.pickupRevealOffOnRaise = false;
      this.deferSwapWithoutEquip = false;
      this.skipNextEquipMain = false;
      this.skipNextEquipOff = false;
      this.pausedByUseClip = false;
      if (this.phase == HandEquipStateMachine.Phase.RAISING) {
        this.activeHandInClip = null;
        this.activeHandInArm = null;
        this.phase = HandEquipStateMachine.Phase.IDLE;
      }

      if (this.phase == HandEquipStateMachine.Phase.IDLE) {
        this.startLowering(player);
      } else {
        this.applyEquipOverrides(player);
      }
    }
  }

  private boolean handleBlacklistToPunchyTransition(
    ClientPlayerEntity player, ItemStack currentMain, ItemStack currentOff, boolean mainChanged, boolean offChanged
  ) {
    if (player == null) {
      return false;
    } else {
      boolean queued = false;
      if (!this.pendingBlacklistHandInMain && mainChanged && this.wasItemBlacklisted(this.renderedMain) && !this.isHandBlacklisted(player, Hand.MAIN_HAND)) {
        this.pendingBlacklistHandInMain = true;
        this.pendingMainChange = true;
        this.pendingMain = this.copyStack(currentMain);
        vanillaHandOutMainTicks = 4;
        queued = true;
      }

      if (!this.pendingBlacklistHandInOff && offChanged && this.wasItemBlacklisted(this.renderedOff) && !this.isHandBlacklisted(player, Hand.OFF_HAND)) {
        this.pendingBlacklistHandInOff = true;
        this.pendingOffChange = true;
        this.pendingOff = this.copyStack(currentOff);
        vanillaHandOutOffTicks = 4;
        queued = true;
      }

      if (!queued && !this.pendingBlacklistHandInMain && !this.pendingBlacklistHandInOff) {
        return false;
      } else {
        if (this.pendingBlacklistHandInMain && vanillaHandOutMainTicks > 0) {
          vanillaHandOutMainTicks--;
        }

        if (this.pendingBlacklistHandInOff && vanillaHandOutOffTicks > 0) {
          vanillaHandOutOffTicks--;
        }

        boolean readyMain = this.pendingBlacklistHandInMain && vanillaHandOutMainTicks <= 0;
        boolean readyOff = this.pendingBlacklistHandInOff && vanillaHandOutOffTicks <= 0;
        if (!readyMain && !readyOff) {
          this.applyEquipOverrides(player);
          return true;
        } else {
          if (readyMain) {
            this.pendingBlacklistHandInMain = false;
            this.pendingMainChange = true;
            this.pendingMain = this.copyStack(currentMain);
          }

          if (readyOff) {
            this.pendingBlacklistHandInOff = false;
            this.pendingOffChange = true;
            this.pendingOff = this.copyStack(currentOff);
          }

          this.cycleMain = readyMain;
          this.cycleOff = readyOff;
          this.blacklistTransitionHandIn = true;
          this.applyPending(player);
          this.startRaising(player);
          return true;
        }
      }
    }
  }

  private void handleLowering(MinecraftClient client, ClientPlayerEntity player, ItemStack currentMain, ItemStack currentOff, boolean hotbarChanged) {
    if (!this.shieldOppositeEquip && this.isLoopingActionClip()) {
      this.resetToCurrent(player);
    } else if (!this.shieldOppositeEquip && this.isBlockingEquipClipActive(currentMain)) {
      this.pausedByUseClip = true;
    } else if (this.isInterruptedByOtherClip()) {
      if (!this.tryDetachOffhandDuringAction(player)) {
        this.exitEquipPreservingSecondary(player);
      }
    } else {
      boolean changedNow = this.updatePendingIfChanged(player, currentMain, currentOff, hotbarChanged);
      if (changedNow) {
        if (this.isRapidHotbarScrollActive() && this.pendingMainChange && !this.pendingOffChange) {
          this.swapTriggered = true;
          this.applyPending(player);
          this.startRaising(player);
        } else if (this.shouldForceDirectHandInOnRapidRepeat(player)) {
          this.forceDirectHandInFromPending(player);
        } else {
          this.startLowering(player);
        }
      } else {
        boolean handOutReadyToSwap = this.shouldSwapNow() || this.isHandOutInEarlyTransitionWindow();
        if (!this.swapTriggered && handOutReadyToSwap) {
          this.swapTriggered = true;
          boolean skipRaise = this.shouldSkipRaiseForOffhandRemovalBefore();
          this.applyPending(player);
          if (!skipRaise && !this.shouldSkipRaiseForOffhandRemovalAfter(player)) {
            this.startRaising(player);
          } else {
            this.finishLoweringWithoutRaise(player);
          }
        } else {
          if (!this.isClipPlaying(this.activeHandOutClip)) {
            boolean skipRaise = this.shouldSkipRaiseForOffhandRemovalBefore();
            this.applyPending(player);
            if (!skipRaise && !this.shouldSkipRaiseForOffhandRemovalAfter(player)) {
              this.startRaising(player);
            } else {
              this.finishLoweringWithoutRaise(player);
            }
          }
        }
      }
    }
  }

  private void handleRaising(MinecraftClient client, ClientPlayerEntity player, ItemStack currentMain, ItemStack currentOff, boolean hotbarChanged) {
    this.revealPickupStackOnRaise(player);
    if (!this.shieldOppositeEquip && this.isLoopingActionClip()) {
      this.resetToCurrent(player);
    } else if (!this.shieldOppositeEquip && this.isBlockingEquipClipActive(currentMain)) {
      this.pausedByUseClip = true;
    } else if (this.isInterruptedByOtherClip()) {
      if (!this.tryDetachOffhandDuringAction(player)) {
        this.exitEquipPreservingSecondary(player);
      }
    } else {
      boolean changedNow = this.updatePendingIfChanged(player, currentMain, currentOff, hotbarChanged);
      if (changedNow) {
        if (this.shouldForceDirectHandInOnRapidRepeat(player)) {
          this.forceDirectHandInFromPending(player);
        } else {
          this.startLowering(player);
        }
      } else {
        if (!this.isClipPlaying(this.activeHandInClip)) {
          this.finishRaise(player);
        }
      }
    }
  }

  private boolean shouldForceDirectHandInOnRapidRepeat(ClientPlayerEntity player) {
    return this.wasFunctionalSwapRecordedThisTick(player) || this.isFunctionalSwapBurstActive(player);
  }

  private void initialize(ClientPlayerEntity player) {
    this.renderedMain = this.copyStack(player.getMainHandStack());
    this.renderedOff = this.copyStack(player.getOffHandStack());
    this.lastHotbarSlot = this.resolveSelectedSlot(player);
    this.lastOffhandEmpty = this.renderedOff == null || this.renderedOff.isEmpty();
    this.offhandAwaitingHandIn = false;
    this.offhandRevealPending = false;
    this.suppressOffhandRender = false;
    this.activeHandInClip = null;
    this.activeHandOutClip = null;
    this.activeHandInArm = null;
    this.detachedOffhandEquip = false;
    this.shieldOppositeEquip = false;
    this.pendingBlacklistHandInMain = false;
    this.pendingBlacklistHandInOff = false;
    this.blacklistTransitionHandIn = false;
    this.pickupRevealMainOnRaise = false;
    this.pickupRevealOffOnRaise = false;
    vanillaHandOutMainTicks = 0;
    vanillaHandOutOffTicks = 0;
    this.hotbarRapidWindowTicks = 0;
    this.hotbarChangeStreak = 0;
    this.recentFunctionalSwapTicks.clear();
    this.clearPendingActionClears();
    PunchyAnimationManager.POSE_HANDLER.clearSecondaryClip();
    this.initialized = true;
  }

  private void resetToCurrent(ClientPlayerEntity player) {
    this.resetEquipState(player, true);
    this.phase = HandEquipStateMachine.Phase.IDLE;
    this.markEquipTransitionTick(player);
    this.applyEquipOverrides(player);
  }

  private void resetEquipState(ClientPlayerEntity player, boolean clearSecondaryClip) {
    this.renderedMain = this.copyStack(player.getMainHandStack());
    this.renderedOff = this.copyStack(player.getOffHandStack());
    this.pendingMainChange = false;
    this.pendingOffChange = false;
    this.deferSwapWithoutEquip = false;
    this.skipNextEquipMain = false;
    this.skipNextEquipOff = false;
    this.swapTriggered = false;
    this.cycleMain = false;
    this.cycleOff = false;
    this.suppressOffhandRender = false;
    this.offhandRevealPending = false;
    this.offhandAwaitingHandIn = false;
    this.lastOffhandEmpty = this.renderedOff == null || this.renderedOff.isEmpty();
    this.activeHandInClip = null;
    this.activeHandOutClip = null;
    this.activeHandInArm = null;
    this.detachedOffhandEquip = false;
    this.shieldOppositeEquip = false;
    this.pendingBlacklistHandInMain = false;
    this.pendingBlacklistHandInOff = false;
    this.blacklistTransitionHandIn = false;
    vanillaHandOutMainTicks = 0;
    vanillaHandOutOffTicks = 0;
    this.hotbarRapidWindowTicks = 0;
    this.hotbarChangeStreak = 0;
    this.clearPendingActionClears();
    PunchyAnimationManager.POSE_HANDLER.setIgnoreDualHanded(false);
    if (clearSecondaryClip) {
      PunchyAnimationManager.POSE_HANDLER.clearSecondaryClip();
    }
  }

  private void exitEquipPreservingSecondary(ClientPlayerEntity player) {
    this.resetEquipState(player, false);
    this.phase = HandEquipStateMachine.Phase.IDLE;
    this.markEquipTransitionTick(player);
    this.applyEquipOverrides(player);
  }

  private void syncRenderedItems(ClientPlayerEntity player) {
    this.renderedMain = this.copyStack(player.getMainHandStack());
    this.renderedOff = this.copyStack(player.getOffHandStack());
    this.pendingMainChange = false;
    this.pendingOffChange = false;
    this.deferSwapWithoutEquip = false;
    this.skipNextEquipMain = false;
    this.skipNextEquipOff = false;
    this.suppressOffhandRender = false;
    this.offhandRevealPending = false;
    this.offhandAwaitingHandIn = false;
    this.lastOffhandEmpty = this.renderedOff == null || this.renderedOff.isEmpty();
    this.pendingBlacklistHandInMain = false;
    this.pendingBlacklistHandInOff = false;
    this.blacklistTransitionHandIn = false;
    this.detachedOffhandEquip = false;
    this.shieldOppositeEquip = false;
    vanillaHandOutMainTicks = 0;
    vanillaHandOutOffTicks = 0;
    this.hotbarRapidWindowTicks = 0;
    this.hotbarChangeStreak = 0;
    this.recentFunctionalSwapTicks.clear();
    this.clearPendingActionClears();
    PunchyAnimationManager.POSE_HANDLER.setIgnoreDualHanded(false);
    if (!this.shouldPreserveWalkOnWaterOffhandSecondary()) {
      PunchyAnimationManager.POSE_HANDLER.clearSecondaryClip();
    }

    this.applyEquipOverrides(player);
  }

  private void finishRaise(ClientPlayerEntity player) {
    this.phase = HandEquipStateMachine.Phase.IDLE;
    this.cycleMain = false;
    this.cycleOff = false;
    this.deferSwapWithoutEquip = false;
    this.skipNextEquipMain = false;
    this.skipNextEquipOff = false;
    this.suppressOffhandRender = false;
    this.offhandRevealPending = false;
    this.offhandAwaitingHandIn = false;
    this.activeHandInClip = null;
    this.activeHandInArm = null;
    this.detachedOffhandEquip = false;
    this.shieldOppositeEquip = false;
    this.pendingBlacklistHandInMain = false;
    this.pendingBlacklistHandInOff = false;
    this.blacklistTransitionHandIn = false;
    vanillaHandOutMainTicks = 0;
    vanillaHandOutOffTicks = 0;
    boolean preserveWalkOnWaterSecondary = this.shouldPreserveWalkOnWaterOffhandSecondary();
    this.debugWalkOnWaterEquip("finishRaise", preserveWalkOnWaterSecondary);
    PunchyAnimationManager.POSE_HANDLER.setIgnoreDualHanded(false);
    if (!preserveWalkOnWaterSecondary) {
      PunchyAnimationManager.POSE_HANDLER.clearSecondaryClip();
    }

    this.clearPendingActionClears();
    this.markEquipTransitionTick(player);
    this.applyEquipOverrides(player);
    if (player != null) {
      PunchyClient.getWalkOnWaterStateMachine().reattachMainhandAfterEquip(player);
    }

    if (this.pendingMainChange || this.pendingOffChange) {
      this.restartRaisingFromPending(player);
    }
  }

  private void restartRaisingFromPending(ClientPlayerEntity player) {
    if (this.pendingMainChange || this.pendingOffChange) {
      this.cycleMain = this.pendingMainChange;
      this.cycleOff = this.pendingOffChange;
      this.applyPending(player);
      this.startRaising(player);
    }
  }

  private void forceDirectHandInFromPending(ClientPlayerEntity player) {
    if (this.pendingMainChange || this.pendingOffChange) {
      this.clearSecondaryClipUnlessPreservingWalkOnWater("forceDirectHandInFromPending");
      this.activeHandOutClip = null;
      this.activeHandInClip = null;
      this.activeHandInArm = null;
      this.detachedOffhandEquip = false;
      this.shieldOppositeEquip = false;
      this.swapTriggered = true;
      this.cycleMain = this.pendingMainChange;
      this.cycleOff = this.pendingOffChange;
      this.applyPending(player);
      this.startRaising(player);
    }
  }

  private void queuePending(
    ClientPlayerEntity player, ItemStack currentMain, ItemStack currentOff, boolean mainChanged, boolean offChanged, boolean hotbarChanged
  ) {
    this.recordFunctionalSwapIfNeeded(player, currentMain, currentOff, mainChanged, offChanged, hotbarChanged);
    this.pendingMainChange = mainChanged;
    this.pendingOffChange = offChanged;
    if (mainChanged) {
      this.pendingMain = this.copyStack(currentMain);
    }

    if (offChanged) {
      this.pendingOff = this.copyStack(currentOff);
    }
  }

  private void startLowering(ClientPlayerEntity player) {
    this.deferSwapWithoutEquip = false;
    this.cycleMain = this.pendingMainChange;
    this.cycleOff = this.pendingOffChange;
    if (!this.cycleOff
      || this.pendingOff == null
      || !this.pendingOff.isEmpty()
      || this.renderedOff == null
      || !(this.renderedOff.getItem() instanceof TridentItem)) {
      this.hideOffhandTridentThrowCache = false;
    }

    boolean autoWalkOnWaterBlend = this.isWalkOnWaterPoseActive() || CustomAnimationResolver.shouldAutoBlendFromWalkOnWater();
    if (!autoWalkOnWaterBlend || !this.shouldDelayWalkOnWaterHandOut()) {
      boolean rapidHotbarLowering = this.cycleMain && this.isRapidHotbarScrollActive();
      this.shieldOppositeEquip = this.shouldRunOppositeHandEquipOverShield(player);
      if (!this.shieldOppositeEquip && !this.shouldPreserveCurrentClipForHandOut()) {
        this.stopConflictingClip();
      }

      HandEquipStateMachine.EquipSelection selection = this.resolveHandOutClip();
      AnimationClip clip = selection.clip;
      boolean customSingleHand = this.cycleMain && this.cycleOff && selection.explicitCustom && selection.hand != null;
      boolean splitRebasedSwapHands = false;
      Hand customSingleHandOther = null;
      AnimationClip customSingleHandSecondary = null;
      if (customSingleHand) {
        MinecraftClient client = MinecraftClient.getInstance();
        Hand other = selection.hand == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND;
        AnimationClip defaultClip = PunchyAnimationManager.resolveHandedClip("hand_out", client, other);
        Arm otherArm = player == null ? null : this.resolveArm(player, other);
        if (defaultClip != null && !this.clipHasTracksForArm(selection.clip, otherArm)) {
          customSingleHandOther = other;
          customSingleHandSecondary = defaultClip;
          clip = selection.clip;
          CustomAnimationResolver.applyLoopSpeed(selection.entry);
        } else {
          customSingleHand = false;
          CustomAnimationResolver.applyLoopSpeed(selection.entry);
        }
      }

      if (clip == null) {
        CustomAnimationResolver.applyLoopSpeed(null);
        MinecraftClient client = MinecraftClient.getInstance();
        Hand hand = this.cycleOff && !this.cycleMain ? Hand.OFF_HAND : Hand.MAIN_HAND;
        clip = PunchyAnimationManager.resolveHandedClip("hand_out", client, hand);
      } else if (!customSingleHand) {
        CustomAnimationResolver.applyLoopSpeed(selection.entry);
      }

      if (!customSingleHand && this.cycleMain && this.cycleOff && !autoWalkOnWaterBlend && this.shouldBlendHandOutFromCurrent() && player != null) {
        Arm previousActionArm = PunchyAnimationManager.POSE_HANDLER.getActiveArm();
        if (previousActionArm != null) {
          Hand primaryHand = this.resolveHandForArm(player, previousActionArm);
          Hand otherHand = primaryHand == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND;
          MinecraftClient client = MinecraftClient.getInstance();
          AnimationClip primaryClip = PunchyAnimationManager.resolveHandedClip("hand_out", client, primaryHand);
          AnimationClip secondaryClip = PunchyAnimationManager.resolveHandedClip("hand_out", client, otherHand);
          if (primaryClip != null && secondaryClip != null) {
            clip = primaryClip;
            customSingleHandOther = otherHand;
            customSingleHandSecondary = secondaryClip;
            splitRebasedSwapHands = true;
          }
        }
      }

      if (clip == null) {
        if (this.cycleMain) {
          ItemAnimationManager.forceTypeOnce(Hand.MAIN_HAND, "hand_out");
        }

        if (this.cycleOff && !this.shouldSuppressOffhandHandOut(player, player.getOffHandStack())) {
          ItemAnimationManager.forceTypeOnce(Hand.OFF_HAND, "hand_out");
        }

        this.clearSecondaryClipUnlessPreservingWalkOnWater("startLowering:noClip");
        this.applyPending(player);
        this.startRaising(player);
      } else {
        this.activeHandOutClip = clip;
        this.swapTriggered = false;
        this.applyEquipOverrides(player);
        Arm arm = this.resolveActiveArm(player);
        if (customSingleHand) {
          arm = this.resolveArm(player, selection.hand);
        } else if (splitRebasedSwapHands && player != null) {
          arm = PunchyAnimationManager.POSE_HANDLER.getActiveArm();
        }

        if (autoWalkOnWaterBlend && this.cycleMain && this.cycleOff) {
          arm = null;
        }

        boolean forceSingleArmEquip = this.cycleMain ^ this.cycleOff;
        boolean customDualHandedEquip = selection.explicitCustom && PunchyAnimationManager.hasAnyDualHandedEffect(clip);
        boolean ignoreDynamicDualHanded = autoWalkOnWaterBlend || forceSingleArmEquip && !customDualHandedEquip;
        if (!ignoreDynamicDualHanded && PunchyAnimationManager.isDualHandedActive(MinecraftClient.getInstance(), clip, 0.0F)) {
          arm = null;
        }

        float speedMultiplier = this.resolveEquipSpeedMultiplier();
        if (rapidHotbarLowering) {
          speedMultiplier *= 2.6F;
        }

        if (this.shieldOppositeEquip) {
          float handOutStartTime = this.resolveEquipBlendStartTime(clip);
          PunchyAnimationManager.POSE_HANDLER.setSecondaryClipAtTime(clip, arm, speedMultiplier, handOutStartTime);
          this.phase = HandEquipStateMachine.Phase.LOWERING;
        } else {
          PunchyAnimationManager.POSE_HANDLER.setIgnoreDualHanded(ignoreDynamicDualHanded);
          PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
          PunchyAnimationManager.POSE_HANDLER.setLooping(false);
          this.preserveWalkOnWaterOffhandDuringMainhandEquip(player, autoWalkOnWaterBlend);
          if ((customSingleHand || splitRebasedSwapHands) && customSingleHandSecondary != null && customSingleHandOther != null) {
            Arm otherArm = this.resolveArm(player, customSingleHandOther);
            PunchyAnimationManager.POSE_HANDLER.setSecondaryClip(customSingleHandSecondary, otherArm, speedMultiplier);
          }

          boolean skipBlendIn = rapidHotbarLowering || selection.entry == null || CustomAnimationResolver.shouldSkipBlendIn(selection.entry);
          if (autoWalkOnWaterBlend) {
            float handOutStartTime = this.resolveEquipBlendStartTime(clip);
            if (this.cycleMain && this.cycleOff) {
              PunchyAnimationManager.setSourceHand(MinecraftClient.getInstance(), Hand.OFF_HAND);
              PunchyAnimationManager.POSE_HANDLER.setRebaseUseBothArmsForNextPlay(true);
            } else {
              PunchyAnimationManager.setSourceHand(MinecraftClient.getInstance(), this.resolveHandForArm(player, arm));
              if (arm != null) {
                PunchyAnimationManager.POSE_HANDLER.setRebaseSourceArmForNextPlay(arm);
              }
            }

            PunchyAnimationManager.POSE_HANDLER.setRebaseReturnSpeedNext(0.95F);
            PunchyAnimationManager.POSE_HANDLER.setBlendInDurationNext(0.0F);
            PunchyAnimationManager.POSE_HANDLER.playAtTimeRebasedFromCurrent(clip, speedMultiplier, false, handOutStartTime);
          } else if (this.shouldBlendHandOutFromSwim()) {
            float handOutStartTime = this.resolveEquipBlendStartTime(clip);
            PunchyAnimationManager.POSE_HANDLER
              .playAtTimeRebasedFromHandlerReturnToOrigin(PunchyAnimationManager.SWIM_HANDLER, clip, speedMultiplier, false, handOutStartTime);
          } else if (CustomAnimationResolver.shouldBlendFromCurrentOrigin(selection.entry, clip)) {
            float handOutStartTime = this.resolveEquipBlendStartTime(clip);
            PunchyAnimationManager.POSE_HANDLER.playAtTimeRebasedFromCurrentReturnToOrigin(clip, speedMultiplier, false, handOutStartTime);
          } else if (this.shouldBlendHandOutFromCurrent()) {
            float handOutStartTime = this.resolveEquipBlendStartTime(clip);
            PunchyAnimationManager.POSE_HANDLER.playAtTimeWithBlendFromCurrent(clip, speedMultiplier, false, handOutStartTime);
          } else {
            PunchyAnimationManager.POSE_HANDLER.play(clip, speedMultiplier, skipBlendIn, false);
          }

          this.phase = HandEquipStateMachine.Phase.LOWERING;
        }
      }
    }
  }

  private void startRaising(ClientPlayerEntity player) {
    if (this.detachedOffhandEquip && this.cycleOff && !this.cycleMain) {
      this.startDetachedOffhandRaising(player);
    } else {
      this.suppressOffhandRender = false;
      boolean autoWalkOnWaterBlend = CustomAnimationResolver.shouldAutoBlendFromWalkOnWater();
      if (!this.shieldOppositeEquip) {
        this.stopConflictingClip();
      }

      if (player != null && this.cycleOff) {
        ItemStack currentOff = player.getOffHandStack();
        if (currentOff == null || currentOff.isEmpty()) {
          if (!this.cycleMain) {
            this.finishLoweringWithoutRaise(player);
            return;
          }

          this.cycleOff = false;
        }
      }

      HandEquipStateMachine.EquipSelection selection = this.resolveHandInClip(player);
      AnimationClip clip = selection.clip;
      boolean splitDualHandIn = false;
      HandEquipStateMachine.EquipSelection splitMainSelection = null;
      HandEquipStateMachine.EquipSelection splitOffSelection = null;
      if (this.cycleMain && this.cycleOff && player != null) {
        ItemStack mainTarget = this.resolveRaiseTargetStack(Hand.MAIN_HAND, this.pendingMain, this.renderedMain, player);
        ItemStack offTarget = this.resolveRaiseTargetStack(Hand.OFF_HAND, this.pendingOff, this.renderedOff, player);
        splitMainSelection = this.resolveCustomEquipClip(mainTarget, Hand.MAIN_HAND, "hand_in");
        splitOffSelection = this.resolveCustomEquipClip(offTarget, Hand.OFF_HAND, "hand_in");
        if (splitMainSelection.clip != null && splitOffSelection.clip != null) {
          String mainClipName = this.clipName(splitMainSelection.clip);
          String offClipName = this.clipName(splitOffSelection.clip);
          if (!Objects.equals(mainClipName, offClipName)) {
            splitDualHandIn = true;
            selection = splitMainSelection;
            clip = splitMainSelection.clip;
          }
        }
      }

      boolean customSingleHand = !splitDualHandIn && this.cycleMain && this.cycleOff && selection.explicitCustom && selection.hand != null;
      Hand customSingleHandOther = null;
      AnimationClip customSingleHandSecondary = null;
      if (customSingleHand) {
        MinecraftClient client = MinecraftClient.getInstance();
        Hand other = selection.hand == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND;
        AnimationClip defaultClip = PunchyAnimationManager.resolveHandedClip("hand_in", client, other);
        Arm otherArm = player == null ? null : this.resolveArm(player, other);
        if (defaultClip != null && !this.clipHasTracksForArm(selection.clip, otherArm)) {
          customSingleHandOther = other;
          customSingleHandSecondary = defaultClip;
          clip = selection.clip;
          CustomAnimationResolver.applyLoopSpeed(selection.entry);
        } else {
          customSingleHand = false;
          CustomAnimationResolver.applyLoopSpeed(selection.entry);
        }
      }

      if (clip == null) {
        CustomAnimationResolver.applyLoopSpeed(null);
        MinecraftClient client = MinecraftClient.getInstance();
        Hand hand = this.cycleOff && !this.cycleMain ? Hand.OFF_HAND : Hand.MAIN_HAND;
        clip = PunchyAnimationManager.resolveHandedClip("hand_in", client, hand);
      } else if (!customSingleHand) {
        CustomAnimationResolver.applyLoopSpeed(selection.entry);
      }

      if (clip == null) {
        if (this.cycleMain) {
          ItemAnimationManager.forceTypeOnce(Hand.MAIN_HAND, "hand_in");
        }

        if (this.cycleOff) {
          ItemAnimationManager.forceTypeOnce(Hand.OFF_HAND, "hand_in");
        }

        PunchyAnimationManager.clearAllEquipOverrides();
        this.clearSecondaryClipUnlessPreservingWalkOnWater("startRaising:noClip");
        this.phase = HandEquipStateMachine.Phase.IDLE;
        this.cycleMain = false;
        this.cycleOff = false;
        this.blacklistTransitionHandIn = false;
        this.pickupRevealMainOnRaise = false;
        this.pickupRevealOffOnRaise = false;
      } else {
        this.activeHandInClip = clip;
        this.applyEquipOverrides(player);
        if (!this.shieldOppositeEquip && (!autoWalkOnWaterBlend || !this.cycleMain || this.cycleOff)) {
          this.clearSecondaryClipUnlessPreservingWalkOnWater("startRaising");
        }

        Arm poseArm = this.resolveActiveArm(player);
        if (customSingleHand) {
          poseArm = this.resolveArm(player, selection.hand);
        }

        boolean forceSingleArmEquip = this.cycleMain ^ this.cycleOff;
        boolean customDualHandedEquip = selection.explicitCustom && PunchyAnimationManager.hasAnyDualHandedEffect(clip);
        boolean ignoreDynamicDualHanded = splitDualHandIn || autoWalkOnWaterBlend || forceSingleArmEquip && !customDualHandedEquip;
        if (splitDualHandIn) {
          poseArm = this.resolveArm(player, Hand.MAIN_HAND);
        }

        if (!ignoreDynamicDualHanded && PunchyAnimationManager.isDualHandedActive(MinecraftClient.getInstance(), clip, 0.0F)) {
          poseArm = null;
        }

        this.activeHandInArm = customSingleHand ? null : poseArm;
        float speedMultiplier = this.resolveEquipSpeedMultiplier();
        if (this.shieldOppositeEquip) {
          PunchyAnimationManager.POSE_HANDLER.setSecondaryClipAtTime(clip, poseArm, speedMultiplier, 0.0F);
          this.blacklistTransitionHandIn = false;
          this.phase = HandEquipStateMachine.Phase.RAISING;
        } else {
          PunchyAnimationManager.POSE_HANDLER.setIgnoreDualHanded(ignoreDynamicDualHanded);
          PunchyAnimationManager.POSE_HANDLER.setActiveArm(poseArm);
          PunchyAnimationManager.POSE_HANDLER.setLooping(false);
          this.preserveWalkOnWaterOffhandDuringMainhandEquip(player, autoWalkOnWaterBlend);
          if (splitDualHandIn && splitOffSelection != null && splitOffSelection.clip != null && player != null) {
            Arm offArm = this.resolveArm(player, Hand.OFF_HAND);
            PunchyAnimationManager.POSE_HANDLER.requestClearArm(offArm);
            PunchyAnimationManager.POSE_HANDLER.setSecondaryClip(splitOffSelection.clip, offArm, speedMultiplier);
          }

          if (customSingleHand && customSingleHandSecondary != null && customSingleHandOther != null) {
            Arm otherArm = this.resolveArm(player, customSingleHandOther);
            PunchyAnimationManager.POSE_HANDLER.setSecondaryClip(customSingleHandSecondary, otherArm, speedMultiplier);
          }

          boolean skipBlendIn = this.blacklistTransitionHandIn || selection.entry == null || CustomAnimationResolver.shouldSkipBlendIn(selection.entry);
          if (!autoWalkOnWaterBlend
            && !CustomAnimationResolver.shouldBlendFromCurrentOrigin(selection.entry, clip)
            && !this.shouldBlendHandInFromCurrentDuringSwim()) {
            PunchyAnimationManager.POSE_HANDLER.play(clip, speedMultiplier, skipBlendIn, false);
          } else {
            if (autoWalkOnWaterBlend) {
              PunchyAnimationManager.POSE_HANDLER.setRebaseReturnSpeedNext(0.95F);
            }

            if (poseArm == null) {
              PunchyAnimationManager.POSE_HANDLER.setRebaseUseBothArmsForNextPlay(true);
            }

            PunchyAnimationManager.POSE_HANDLER.playAtTimeRebasedFromCurrentReturnToOrigin(clip, speedMultiplier, false, 0.0F);
          }

          this.blacklistTransitionHandIn = false;
          this.phase = HandEquipStateMachine.Phase.RAISING;
        }
      }
    }
  }

  private void applyPending(ClientPlayerEntity player) {
    boolean deferMainForPickupReveal = this.pickupRevealMainOnRaise && this.phase == HandEquipStateMachine.Phase.LOWERING;
    boolean deferOffForPickupReveal = this.pickupRevealOffOnRaise && this.phase == HandEquipStateMachine.Phase.LOWERING;
    if (this.pendingMainChange && !deferMainForPickupReveal) {
      this.renderedMain = this.copyStack(this.pendingMain);
      this.pendingMainChange = false;
      this.pickupRevealMainOnRaise = false;
    }

    if (this.pendingOffChange && !deferOffForPickupReveal) {
      this.renderedOff = this.copyStack(this.pendingOff);
      this.pendingOffChange = false;
      this.pickupRevealOffOnRaise = false;
    }

    this.applyEquipOverrides(player);
  }

  private void revealPickupStackOnRaise(ClientPlayerEntity player) {
    boolean changed = false;
    if (this.phase == HandEquipStateMachine.Phase.RAISING) {
      if (this.pickupRevealMainOnRaise && this.pendingMainChange) {
        this.renderedMain = this.copyStack(this.pendingMain);
        this.pendingMainChange = false;
        this.pickupRevealMainOnRaise = false;
        changed = true;
      }

      if (this.pickupRevealOffOnRaise && this.pendingOffChange) {
        this.renderedOff = this.copyStack(this.pendingOff);
        this.pendingOffChange = false;
        this.pickupRevealOffOnRaise = false;
        changed = true;
      }

      if (changed) {
        this.applyEquipOverrides(player);
      }
    }
  }

  private void applyEquipOverrides(ClientPlayerEntity player) {
    Arm mainArm = this.resolveArm(player, Hand.MAIN_HAND);
    Arm offArm = this.resolveArm(player, Hand.OFF_HAND);
    PunchyAnimationManager.setEquipOverride(mainArm, this.renderedMain);
    if (!this.cycleOff && this.renderedOff.isEmpty()) {
      PunchyAnimationManager.clearEquipOverride(offArm);
    } else {
      if (this.suppressOffhandRender && (this.renderedOff == null || this.renderedOff.isEmpty())) {
        PunchyAnimationManager.clearEquipOverride(offArm);
        return;
      }

      PunchyAnimationManager.setEquipOverride(offArm, this.renderedOff);
    }

    if (this.detachedOffhandEquip && this.cycleOff && !this.cycleMain) {
      PunchyAnimationManager.POSE_HANDLER.requestClearArm(offArm);
    }
  }

  private boolean updatePendingIfChanged(ClientPlayerEntity player, ItemStack currentMain, ItemStack currentOff, boolean hotbarChanged) {
    boolean mainChanged = false;
    boolean offChanged = false;
    ItemStack previousMain = this.pendingMainChange ? this.pendingMain : this.renderedMain;
    ItemStack previousOff = this.pendingOffChange ? this.pendingOff : this.renderedOff;
    if (this.pendingMainChange) {
      mainChanged = this.hasItemChanged(this.pendingMain, currentMain);
    } else {
      mainChanged = this.hasItemChanged(this.renderedMain, currentMain) || hotbarChanged && this.shouldAnimateHotbarChange(this.renderedMain, currentMain);
    }

    if (this.pendingOffChange) {
      offChanged = this.hasItemChanged(this.pendingOff, currentOff);
    } else {
      offChanged = this.hasItemChanged(this.renderedOff, currentOff);
    }

    this.recordFunctionalSwapIfNeeded(player, previousMain, previousOff, currentMain, currentOff, mainChanged, offChanged, hotbarChanged);
    if (mainChanged) {
      this.pendingMainChange = true;
      this.pendingMain = this.copyStack(currentMain);
    }

    if (offChanged) {
      this.pendingOffChange = true;
      this.pendingOff = this.copyStack(currentOff);
    }

    return mainChanged || offChanged;
  }

  private boolean shouldBlockEquip(MinecraftClient client, ItemStack currentMain, boolean mainChanged, boolean offChanged) {
    if (client == null || client.player == null) {
      return true;
    } else if (TridentStateMachine.isRecentActionBlockingEquip(client)) {
      return true;
    } else if (this.isLoopingActionClip()) {
      return true;
    } else if (ConsumeStateMachine.isEquipBlockedByConsumeAnimation()) {
      return true;
    } else {
      return client.player.isUsingItem()
          && !this.isUsingStaleSwappedItem(client.player)
          && !this.isOppositeHandSwapDuringShieldUse(client.player, mainChanged, offChanged)
        ? true
        : this.isBlockingEquipClipActive(currentMain);
    }
  }

  private boolean isUsingStaleSwappedItem(ClientPlayerEntity player) {
    if (player != null && player.isUsingItem()) {
      ItemStack useStack = player.getActiveItem();
      if (useStack != null && !useStack.isEmpty()) {
        Hand usedHand = player.getActiveHand();
        if (usedHand == null) {
          return false;
        } else {
          ItemStack currentStack = player.getStackInHand(usedHand);
          return currentStack == null || currentStack.isEmpty() || !ItemStack.areItemsAndComponentsEqual(currentStack, useStack);
        }
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private boolean isOppositeHandSwapDuringShieldUse(ClientPlayerEntity player, boolean mainChanged, boolean offChanged) {
    if (player == null) {
      return false;
    } else {
      Hand usedHand = this.resolveActiveShieldHand(player);
      return usedHand == null ? false : usedHand == Hand.OFF_HAND && mainChanged && !offChanged || usedHand == Hand.MAIN_HAND && offChanged && !mainChanged;
    }
  }

  private boolean shouldRunOppositeHandEquipOverShield(ClientPlayerEntity player) {
    return this.isOppositeHandSwapDuringShieldUse(player, this.cycleMain, this.cycleOff);
  }

  private boolean shouldDeferRenderedSyncDuringShieldOppositeEquip() {
    return this.shieldOppositeEquip && this.phase != HandEquipStateMachine.Phase.IDLE && (this.cycleMain && !this.cycleOff || this.cycleOff && !this.cycleMain);
  }

  private Hand resolveActiveShieldHand(ClientPlayerEntity player) {
    if (player == null) {
      return null;
    } else {
      if (player.isUsingItem()) {
        ItemStack useStack = player.getActiveItem();
        if (useStack != null && useStack.getItem() instanceof ShieldItem) {
          return player.getActiveHand();
        }
      }

      MinecraftClient client = MinecraftClient.getInstance();
      if (client != null && client.options != null && client.options.useKey.isPressed()) {
        AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
        if (!PunchyAnimationManager.POSE_HANDLER.isPlaying() || !PunchyAnimationManager.isClipNamed(clip, "use_shield")) {
          return null;
        } else if (player.getOffHandStack().getItem() instanceof ShieldItem) {
          return Hand.OFF_HAND;
        } else {
          return player.getMainHandStack().getItem() instanceof ShieldItem ? Hand.MAIN_HAND : null;
        }
      } else {
        return null;
      }
    }
  }

  private boolean isInterruptedByOtherClip() {
    if (this.detachedOffhandEquip && this.cycleOff && !this.cycleMain) {
      AnimationClip secondary = PunchyAnimationManager.POSE_HANDLER.getSecondaryClip();
      if (secondary != null && this.isEquipClip(secondary)) {
        return false;
      }
    }

    if (this.shieldOppositeEquip) {
      AnimationClip secondary = PunchyAnimationManager.POSE_HANDLER.getSecondaryClip();
      if (secondary != null && this.isEquipClip(secondary)) {
        return false;
      }
    }

    AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    return this.isBlockingEquipClip(clip) ? false : PunchyAnimationManager.POSE_HANDLER.isPlaying() && !this.isEquipClip(clip);
  }

  private void stopConflictingClip() {
    AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    if (clip != null && !this.isEquipClip(clip) && !this.isBlockingEquipClip(clip)) {
      PunchyAnimationManager.POSE_HANDLER.setLooping(false);
      PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
      PunchyAnimationManager.clearSourceHand();
    }
  }

  public static boolean isEquipInProgress() {
    return equipActive;
  }

  public static boolean isOppositeShieldEquipInProgress(Hand shieldHand) {
    return instance != null && shieldHand != null && instance.shieldOppositeEquip
      ? shieldHand == Hand.OFF_HAND && instance.cycleMain && !instance.cycleOff || shieldHand == Hand.MAIN_HAND && instance.cycleOff && !instance.cycleMain
      : false;
  }

  public static String getActiveType() {
    return activeType;
  }

  public static boolean shouldTreatHandOutActive() {
    return "hand_out".equals(activeType) ? true : handOutGraceTicks > 0;
  }

  public static boolean shouldAllowVanillaHandOut(Hand hand) {
    if (isDualHandedPoseBlockingVanillaHandOut()) {
      return false;
    } else {
      Hand resolved = hand == null ? Hand.MAIN_HAND : hand;
      return resolved == Hand.OFF_HAND ? vanillaHandOutOffTicks > 0 : vanillaHandOutMainTicks > 0;
    }
  }

  public static boolean shouldKeepOffhandVisibleUntilHandOutEnds() {
    return instance == null
      ? false
      : instance.phase == HandEquipStateMachine.Phase.LOWERING
        && instance.cycleOff
        && instance.pendingOffChange
        && (instance.pendingOff == null || instance.pendingOff.isEmpty());
  }

  public static boolean isOffhandEquipTransitionActive() {
    if (instance == null) {
      return false;
    } else {
      return instance.phase == HandEquipStateMachine.Phase.IDLE
        ? false
        : instance.cycleOff || instance.pendingOffChange || instance.offhandRevealPending || instance.offhandAwaitingHandIn;
    }
  }

  public static boolean cancelOffhandTransitionForPoseOverride(ClientPlayerEntity player) {
    return instance != null && player != null ? instance.cancelOffhandTransitionForPoseOverrideInternal(player) : false;
  }

  public static boolean shouldHideIncomingOffhandUntilHandInStarts(ClientPlayerEntity player) {
    if (instance != null && player != null) {
      ItemStack currentOff = player.getOffHandStack();
      if (currentOff != null && !currentOff.isEmpty()) {
        if (instance.isHandInActive()) {
          Arm offArm = instance.resolveArm(player, Hand.OFF_HAND);
          boolean offhandHandInActive = instance.cycleOff || instance.activeHandInArm == null || instance.activeHandInArm == offArm;
          if (offhandHandInActive) {
            return false;
          }
        }

        boolean renderedEmpty = instance.renderedOff == null || instance.renderedOff.isEmpty();
        boolean pendingHasItem = instance.pendingOff != null && !instance.pendingOff.isEmpty();
        return instance.offhandRevealPending || instance.offhandAwaitingHandIn && !instance.isHandInActive() || renderedEmpty && !pendingHasItem;
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  public static ItemStack getVisualOffhandStack(ClientPlayerEntity player) {
    if (player == null) {
      return ItemStack.EMPTY;
    } else if (instance == null) {
      ItemStack off = player.getOffHandStack();
      return off == null ? ItemStack.EMPTY : off.copy();
    } else {
      boolean offhandTransitionActive = instance.cycleOff
        || instance.pendingOffChange
        || instance.detachedOffhandEquip
        || instance.offhandRevealPending
        || instance.offhandAwaitingHandIn;
      if (offhandTransitionActive) {
        if (instance.renderedOff != null && !instance.renderedOff.isEmpty()) {
          return instance.renderedOff.copy();
        }

        if (instance.pendingOff != null && !instance.pendingOff.isEmpty()) {
          return instance.pendingOff.copy();
        }
      }

      ItemStack off = player.getOffHandStack();
      return off == null ? ItemStack.EMPTY : off.copy();
    }
  }

  private static boolean isDualHandedPoseBlockingVanillaHandOut() {
    AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    return clip != null && PunchyAnimationManager.POSE_HANDLER.isPlaying() && PunchyAnimationManager.hasAnyDualHandedEffect(clip);
  }

  public static boolean abortEquipForAction(MinecraftClient client) {
    return abortEquipForAction(client, null);
  }

  public static boolean abortEquipForAction(MinecraftClient client, Hand hand) {
    return instance != null && client != null && client.player != null ? instance.abortEquipForActionInternal(client.player, hand) : false;
  }

  public static boolean prepareOffhandForMainhandAction(MinecraftClient client) {
    return instance != null && client != null && client.player != null ? instance.prepareDetachedOffhandForMainhandAction(client.player) : false;
  }

  public static void requestFlightOffhandLandingHide(ClientPlayerEntity player) {
    if (instance != null && player != null) {
      instance.requestFlightOffhandLandingHideInternal(player);
    }
  }

  private boolean abortEquipForActionInternal(ClientPlayerEntity player, Hand hand) {
    if (!equipActive) {
      return false;
    } else if (isOppositeShieldEquipInProgress(hand)) {
      return true;
    } else if (hand == Hand.MAIN_HAND && this.prepareDetachedOffhandForMainhandAction(player)) {
      return true;
    } else {
      AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      Arm actionArm = hand == null ? null : this.resolveArm(player, hand);
      if (clip != null && this.isEquipClip(clip) && PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
        Arm equipArm = PunchyAnimationManager.POSE_HANDLER.getActiveArm();
        if (actionArm != null && equipArm != null && equipArm != actionArm) {
          return true;
        }

        PunchyAnimationManager.POSE_HANDLER.setLooping(false);
        PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
        PunchyAnimationManager.clearSourceHand();
      }

      this.resetToCurrent(player);
      return true;
    }
  }

  private boolean prepareDetachedOffhandForMainhandAction(ClientPlayerEntity player) {
    if (player != null && !this.detachedOffhandEquip && this.cycleOff) {
      Arm offArm = this.resolveArm(player, Hand.OFF_HAND);
      HandEquipStateMachine.PoseHandlerState preserved = this.captureOffhandEquipState(offArm);
      if (preserved == null) {
        return false;
      } else {
        this.renderedMain = this.copyStack(player.getMainHandStack());
        this.pendingMain = this.copyStack(player.getMainHandStack());
        this.pendingMainChange = false;
        this.cycleMain = false;
        this.skipNextEquipMain = false;
        this.pendingBlacklistHandInMain = false;
        vanillaHandOutMainTicks = 0;
        this.clearPendingMainActionClear();
        this.detachedOffhandEquip = true;
        if (this.phase == HandEquipStateMachine.Phase.LOWERING) {
          this.activeHandOutClip = preserved.clip();
          this.swapTriggered = true;
          this.applyPending(player);
          this.startDetachedOffhandRaising(player);
          this.debugOffhandDetach("prepareDetachedOffhandForMainhandAction.forceRaise", player, player.getOffHandStack());
          return true;
        } else {
          if (this.phase == HandEquipStateMachine.Phase.RAISING) {
            this.activeHandInClip = preserved.clip();
            this.activeHandInArm = offArm;
          }

          PunchyAnimationManager.POSE_HANDLER.setSecondaryClipAtTime(preserved.clip(), offArm, this.resolveEquipSpeedMultiplier(), preserved.time());
          this.debugOffhandDetach("prepareDetachedOffhandForMainhandAction", player, player.getOffHandStack());
          this.applyEquipOverrides(player);
          return true;
        }
      }
    } else {
      return false;
    }
  }

  private void requestFlightOffhandLandingHideInternal(ClientPlayerEntity player) {
    if (player != null && this.phase == HandEquipStateMachine.Phase.IDLE) {
      ItemStack currentOff = player.getOffHandStack();
      if (currentOff == null || currentOff.isEmpty()) {
        if (!player.isGliding() && !player.getAbilities().flying && player.isOnGround()) {
          if (!this.pendingMainChange && !this.pendingOffChange && !this.cycleMain && !this.cycleOff) {
            this.pendingMainChange = false;
            this.pendingOffChange = true;
            this.pendingOff = ItemStack.EMPTY;
            this.suppressOffhandRender = false;
            this.offhandRevealPending = false;
            this.offhandAwaitingHandIn = false;
            this.startLowering(player);
          }
        }
      }
    }
  }

  private HandEquipStateMachine.PoseHandlerState captureOffhandEquipState(Arm offArm) {
    AnimationClip secondary = PunchyAnimationManager.POSE_HANDLER.getSecondaryClip();
    if (secondary != null && this.isEquipClip(secondary) && PunchyAnimationManager.POSE_HANDLER.getSecondaryArm() == offArm) {
      return new HandEquipStateMachine.PoseHandlerState(secondary, PunchyAnimationManager.POSE_HANDLER.getSecondaryTime());
    } else {
      AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      if (current != null && this.isEquipClip(current)) {
        Arm activeArm = PunchyAnimationManager.POSE_HANDLER.getActiveArm();
        return activeArm != null && activeArm != offArm
          ? null
          : new HandEquipStateMachine.PoseHandlerState(current, PunchyAnimationManager.POSE_HANDLER.getCurrentTime());
      } else {
        return null;
      }
    }
  }

  private boolean isEquipClip(AnimationClip clip) {
    if (clip == null) {
      return false;
    } else if (clip != this.activeHandInClip && clip != this.activeHandOutClip) {
      String name = clip.getName();
      return name == null || !name.equals("hand_in") && !name.equals("hand_out") && !name.startsWith("hand_in_") && !name.startsWith("hand_out_")
        ? PunchyAnimationManager.isClipNamed(clip, "hand_in") || PunchyAnimationManager.isClipNamed(clip, "hand_out")
        : true;
    } else {
      return true;
    }
  }

  private boolean isLoopingActionClip() {
    AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    if (clip == null || !PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
      return false;
    } else if (this.isEquipClip(clip) || this.isBlockingEquipClip(clip)) {
      return false;
    } else {
      return this.isInspectLikeClip(clip) ? false : clip.isLoop() || PunchyAnimationManager.POSE_HANDLER.isForceLooping();
    }
  }

  private boolean isActionClipActive() {
    AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    return clip == null || !PunchyAnimationManager.POSE_HANDLER.isPlaying() ? false : !this.isEquipClip(clip) && !this.isBlockingEquipClip(clip);
  }

  private boolean updatePendingActionClearMain(ItemStack currentMain, ItemStack currentOff) {
    if (currentMain != null && !currentMain.isEmpty()) {
      this.clearPendingMainActionClear();
      return false;
    } else if (this.pendingMainActionClear) {
      if (this.shouldFinishPendingActionClear(this.pendingMainActionClearClip, this.pendingMainActionClearTime)) {
        this.renderedMain = ItemStack.EMPTY;
        this.pendingMainChange = false;
        this.clearPendingMainActionClear();
        return false;
      } else {
        return true;
      }
    } else if (!this.shouldDelayActionClear(currentMain, currentOff, this.renderedMain, this.renderedOff, this.pendingMainChange, this.cycleMain)) {
      return false;
    } else {
      AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      this.pendingMainActionClear = true;
      this.pendingMainActionClearClip = clip;
      this.pendingMainActionClearTime = this.resolveActionClearTime(clip);
      return true;
    }
  }

  private boolean updatePendingActionClearOff(ItemStack currentOff, ItemStack currentMain) {
    if (currentOff != null && !currentOff.isEmpty()) {
      this.clearPendingOffActionClear();
      return false;
    } else if (this.pendingOffActionClear) {
      if (this.shouldFinishPendingActionClear(this.pendingOffActionClearClip, this.pendingOffActionClearTime)) {
        this.renderedOff = ItemStack.EMPTY;
        this.pendingOffChange = false;
        this.clearPendingOffActionClear();
        return false;
      } else {
        return true;
      }
    } else if (!this.shouldDelayActionClear(currentOff, currentMain, this.renderedOff, this.renderedMain, this.pendingOffChange, this.cycleOff)) {
      return false;
    } else {
      AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      this.pendingOffActionClear = true;
      this.pendingOffActionClearClip = clip;
      this.pendingOffActionClearTime = this.resolveActionClearTime(clip);
      return true;
    }
  }

  private boolean shouldDelayActionClear(
    ItemStack current, ItemStack oppositeCurrent, ItemStack rendered, ItemStack oppositeRendered, boolean pendingChange, boolean cycle
  ) {
    if (!this.isActionClipActive()) {
      return false;
    } else if (this.isFunctionalOffhandSwap(rendered, oppositeRendered, current, oppositeCurrent, true, true, false)) {
      return false;
    } else if (this.shouldPreserveCurrentClipForHandOut() && !this.shouldFinishUseClipBeforeClearing(current, rendered)) {
      return false;
    } else {
      return this.phase == HandEquipStateMachine.Phase.IDLE && !pendingChange && !cycle
        ? current != null && current.isEmpty() && rendered != null && !rendered.isEmpty()
        : false;
    }
  }

  private boolean shouldFinishUseClipBeforeClearing(ItemStack current, ItemStack rendered) {
    if (current != null && current.isEmpty() && rendered != null && !rendered.isEmpty()) {
      AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      return clip != null && PunchyAnimationManager.POSE_HANDLER.isPlaying()
        ? ItemAnimationManager.isTypeActive("useItem") || PunchyAnimationManager.isClipNamed(clip, "interact")
        : false;
    } else {
      return false;
    }
  }

  private float resolveActionClearTime(AnimationClip clip) {
    return clip == null ? 0.0F : Math.max(0.0F, clip.getLength() * 0.5F);
  }

  private boolean shouldFinishPendingActionClear(AnimationClip expectedClip, float clearTime) {
    AnimationClip currentClip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    if (expectedClip == null || currentClip != expectedClip) {
      return true;
    } else {
      return !PunchyAnimationManager.POSE_HANDLER.isPlaying() ? true : PunchyAnimationManager.POSE_HANDLER.getCurrentTime() >= clearTime;
    }
  }

  private void clearPendingActionClears() {
    this.clearPendingMainActionClear();
    this.clearPendingOffActionClear();
  }

  private void clearPendingMainActionClear() {
    this.pendingMainActionClear = false;
    this.pendingMainActionClearClip = null;
    this.pendingMainActionClearTime = 0.0F;
  }

  private void clearPendingOffActionClear() {
    this.pendingOffActionClear = false;
    this.pendingOffActionClearClip = null;
    this.pendingOffActionClearTime = 0.0F;
  }

  private boolean shouldBlendHandOutFromCurrent() {
    AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    if (current != null && (PunchyAnimationManager.POSE_HANDLER.isPlaying() || PunchyAnimationManager.POSE_HANDLER.isBlendOutActive())) {
      if (this.isBlockingEquipClip(current)) {
        return false;
      } else {
        return current == this.activeHandInClip || PunchyAnimationManager.isClipNamed(current, "hand_in") ? true : !this.isEquipClip(current);
      }
    } else {
      return false;
    }
  }

  private boolean shouldBlendHandInFromCurrentDuringSwim() {
    if (!PunchyAnimationManager.SWIM_HANDLER.isPlaying()) {
      return false;
    } else {
      AnimationClip swimClip = PunchyAnimationManager.SWIM_HANDLER.getCurrentClip();
      if (swimClip != PunchyAnimationManager.SWIMING_CLIP && swimClip != PunchyAnimationManager.SWIMING_ABOVE_CLIP) {
        return false;
      } else {
        AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
        if (current != null && (PunchyAnimationManager.POSE_HANDLER.isPlaying() || PunchyAnimationManager.POSE_HANDLER.isBlendOutActive())) {
          return this.isBlockingEquipClip(current) ? false : current == this.activeHandOutClip || PunchyAnimationManager.isClipNamed(current, "hand_out");
        } else {
          return false;
        }
      }
    }
  }

  private boolean shouldBlendHandOutFromSwim() {
    if (!PunchyAnimationManager.SWIM_HANDLER.isPlaying()) {
      return false;
    } else {
      AnimationClip swimClip = PunchyAnimationManager.SWIM_HANDLER.getCurrentClip();
      if (swimClip != PunchyAnimationManager.SWIMING_CLIP && swimClip != PunchyAnimationManager.SWIMING_ABOVE_CLIP) {
        return false;
      } else {
        AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
        return current == null || !PunchyAnimationManager.POSE_HANDLER.isPlaying() && !PunchyAnimationManager.POSE_HANDLER.isBlendOutActive();
      }
    }
  }

  private boolean isInspectLikeClip(AnimationClip clip) {
    if (clip == null) {
      return false;
    } else {
      String name = clip.getName();
      return name != null && !name.isBlank() ? name.trim().toLowerCase(Locale.ROOT).contains("inspect") : false;
    }
  }

  private boolean isWalkOnWaterPoseActive() {
    AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    if (current == null) {
      return false;
    } else if (!PunchyAnimationManager.POSE_HANDLER.isPlaying() && !PunchyAnimationManager.POSE_HANDLER.isBlendOutActive()) {
      return false;
    } else {
      String name = current.getName();
      if (name != null && !name.isBlank()) {
        String normalized = name.trim().toLowerCase(Locale.ROOT);
        return normalized.contains("walk_on_water_start") || normalized.contains("walk_on_water_loop") || normalized.contains("walk_on_water_end");
      } else {
        return false;
      }
    }
  }

  private void preserveWalkOnWaterOffhandDuringMainhandEquip(ClientPlayerEntity player, boolean autoWalkOnWaterBlend) {
    if (autoWalkOnWaterBlend && player != null && this.cycleMain && !this.cycleOff) {
      Arm offArm = this.resolveArm(player, Hand.OFF_HAND);
      AnimationClip secondary = PunchyAnimationManager.POSE_HANDLER.getSecondaryClip();
      if (secondary != null && PunchyAnimationManager.POSE_HANDLER.getSecondaryArm() == offArm) {
        this.syncWalkOnWaterSecondaryPause(secondary);
      } else {
        AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
        if (current != null && this.containsWalkOnWaterName(current)) {
          PunchyAnimationManager.POSE_HANDLER
            .setSecondaryClipAtTime(current, offArm, PunchyAnimationManager.clipSpeedMultiplier(current), PunchyAnimationManager.POSE_HANDLER.getCurrentTime());
          this.syncWalkOnWaterSecondaryPause(current);
        }
      }
    }
  }

  private void syncWalkOnWaterSecondaryPause(AnimationClip clip) {
    if (clip != null && this.containsWalkOnWaterLoopName(clip)) {
      MinecraftClient client = MinecraftClient.getInstance();
      boolean movementActive = client != null
        && client.options != null
        && (
          client.options.forwardKey.isPressed()
            || client.options.backKey.isPressed()
            || client.options.leftKey.isPressed()
            || client.options.rightKey.isPressed()
        );
      PunchyAnimationManager.POSE_HANDLER.setSecondaryPaused(!movementActive);
    } else {
      PunchyAnimationManager.POSE_HANDLER.setSecondaryPaused(false);
    }
  }

  private boolean shouldPreserveWalkOnWaterOffhandSecondary() {
    if (!this.cycleOff && !this.pendingOffChange && !this.detachedOffhandEquip && !this.offhandRevealPending && !this.offhandAwaitingHandIn) {
      AnimationClip secondary = PunchyAnimationManager.POSE_HANDLER.getSecondaryClip();
      Arm secondaryArm = PunchyAnimationManager.POSE_HANDLER.getSecondaryArm();
      if (secondary != null && secondaryArm != null && this.containsWalkOnWaterName(secondary)) {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client == null ? null : client.player;
        return player == null ? false : secondaryArm == this.resolveArm(player, Hand.OFF_HAND);
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private void debugWalkOnWaterEquip(String event, boolean preserveSecondary) {
    AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    AnimationClip secondary = PunchyAnimationManager.POSE_HANDLER.getSecondaryClip();
  }

  private void clearSecondaryClipUnlessPreservingWalkOnWater(String event) {
    boolean preserveWalkOnWaterSecondary = this.shouldPreserveWalkOnWaterOffhandSecondary();
    this.debugWalkOnWaterEquip(event, preserveWalkOnWaterSecondary);
    if (!preserveWalkOnWaterSecondary) {
      PunchyAnimationManager.POSE_HANDLER.clearSecondaryClip();
    }
  }

  private static String debugClipName(AnimationClip clip) {
    return clip == null ? "null" : String.valueOf(clip.getName());
  }

  private boolean shouldDelayWalkOnWaterHandOut() {
    AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    if (!this.containsWalkOnWaterStartName(current)) {
      return false;
    } else {
      return !PunchyAnimationManager.POSE_HANDLER.isPlaying() ? false : PunchyAnimationManager.POSE_HANDLER.getCurrentTime() <= 5.0E-4F;
    }
  }

  private boolean containsWalkOnWaterStartName(AnimationClip clip) {
    return this.containsWalkOnWaterNamedPhase(clip, "walk_on_water_start");
  }

  private boolean containsWalkOnWaterLoopName(AnimationClip clip) {
    return this.containsWalkOnWaterNamedPhase(clip, "walk_on_water_loop");
  }

  private boolean containsWalkOnWaterName(AnimationClip clip) {
    return this.containsWalkOnWaterNamedPhase(clip, "walk_on_water_");
  }

  private boolean containsWalkOnWaterNamedPhase(AnimationClip clip, String needle) {
    if (clip != null && clip.getName() != null) {
      String normalized = clip.getName().trim().toLowerCase(Locale.ROOT);
      return normalized.contains(needle);
    } else {
      return false;
    }
  }

  private boolean shouldPreserveCurrentClipForHandOut() {
    return this.shouldBlendHandOutFromCurrent();
  }

  private float resolveEquipBlendStartTime(AnimationClip clip) {
    if (clip == null) {
      return 0.0F;
    } else {
      float firstActiveTime = 1.0F / 0.0F;

      for (BoneTrack track : clip.getTracks().values()) {
        if (track != null) {
          for (Keyframe keyframe : track.getKeyframes()) {
            if (keyframe != null) {
              float time = keyframe.timeStamp();
              if (!(time <= 0.0F) && !this.isNeutralKeyframe(keyframe)) {
                firstActiveTime = Math.min(firstActiveTime, time);
                break;
              }
            }
          }
        }
      }

      return !Float.isFinite(firstActiveTime) ? 0.0F : Math.max(0.0F, Math.min(firstActiveTime, clip.getLength()));
    }
  }

  private boolean isNeutralKeyframe(Keyframe keyframe) {
    return this.isZeroVector(keyframe.position()) && this.isZeroVector(keyframe.rotationEuler()) && this.isIdentityScale(keyframe.scale());
  }

  private boolean isZeroVector(Vector3f vector) {
    return vector == null || Math.abs(vector.x) < 1.0E-4F && Math.abs(vector.y) < 1.0E-4F && Math.abs(vector.z) < 1.0E-4F;
  }

  private boolean clipHasTracksForArm(AnimationClip clip, Arm arm) {
    if (clip != null && arm != null && !clip.getTracks().isEmpty()) {
      for (String boneName : clip.getTracks().keySet()) {
        if (this.isBoneForArm(boneName, arm)) {
          return true;
        }
      }

      return false;
    } else {
      return false;
    }
  }

  private boolean isBoneForArm(String boneName, Arm arm) {
    if (boneName != null && arm != null) {
      String normalized = boneName.toLowerCase(Locale.ROOT);
      return arm == Arm.LEFT ? normalized.contains("left") : normalized.contains("right");
    } else {
      return false;
    }
  }

  private boolean isIdentityScale(Vector3f vector) {
    return vector == null || Math.abs(vector.x - 1.0F) < 1.0E-4F && Math.abs(vector.y - 1.0F) < 1.0E-4F && Math.abs(vector.z - 1.0F) < 1.0E-4F;
  }

  private boolean isBlockingEquipClip(AnimationClip clip) {
    return PunchyAnimationManager.isClipNamed(clip, "use_trident_throw")
      || PunchyAnimationManager.isClipNamed(clip, "use_trident_throw_loyalty")
      || PunchyAnimationManager.isClipNamed(clip, "use_trident_throw_riptide")
      || PunchyAnimationManager.isClipNamed(clip, "use_crossbow_shot");
  }

  private boolean isBlockingEquipClipActive(ItemStack currentMain) {
    AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    return PunchyAnimationManager.POSE_HANDLER.isPlaying() && this.isBlockingEquipClip(clip);
  }

  private void clearRenderedEmptyHandsWhileUseBlocksEquip(
    ClientPlayerEntity player, ItemStack currentMain, ItemStack currentOff, boolean mainChanged, boolean offChanged
  ) {
    if (player != null && player.isUsingItem()) {
      Hand usedHand = player.getActiveHand();
      if (mainChanged && usedHand != Hand.MAIN_HAND && (currentMain == null || currentMain.isEmpty())) {
        this.renderedMain = ItemStack.EMPTY;
      }

      if (offChanged && usedHand != Hand.OFF_HAND && (currentOff == null || currentOff.isEmpty())) {
        this.renderedOff = ItemStack.EMPTY;
      }
    }
  }

  private void resumeEquipClip(ClientPlayerEntity player) {
    if (player != null) {
      if (this.phase == HandEquipStateMachine.Phase.LOWERING && !this.isClipPlaying(this.activeHandOutClip)) {
        this.startLowering(player);
      } else {
        if (this.phase == HandEquipStateMachine.Phase.RAISING && !this.isClipPlaying(this.activeHandInClip)) {
          this.startRaising(player);
        }
      }
    }
  }

  private boolean shouldSkipRaiseForOffhandRemovalBefore() {
    if (this.cycleMain || !this.cycleOff) {
      return false;
    } else {
      return !this.pendingOffChange ? false : this.pendingOff == null || this.pendingOff.isEmpty();
    }
  }

  private boolean shouldSkipRaiseForOffhandRemovalAfter(ClientPlayerEntity player) {
    if (this.cycleMain || !this.cycleOff) {
      return false;
    } else if (this.renderedOff != null && !this.renderedOff.isEmpty()) {
      return false;
    } else {
      ItemStack currentOff = player == null ? ItemStack.EMPTY : player.getOffHandStack();
      return currentOff == null || currentOff.isEmpty();
    }
  }

  private void finishLoweringWithoutRaise(ClientPlayerEntity player) {
    this.phase = HandEquipStateMachine.Phase.IDLE;
    this.cycleMain = false;
    this.cycleOff = false;
    this.swapTriggered = false;
    this.suppressOffhandRender = false;
    this.offhandRevealPending = false;
    this.offhandAwaitingHandIn = false;
    this.activeHandOutClip = null;
    this.detachedOffhandEquip = false;
    this.shieldOppositeEquip = false;
    this.pendingBlacklistHandInMain = false;
    this.pendingBlacklistHandInOff = false;
    this.blacklistTransitionHandIn = false;
    vanillaHandOutMainTicks = 0;
    vanillaHandOutOffTicks = 0;
    boolean preserveWalkOnWaterSecondary = this.shouldPreserveWalkOnWaterOffhandSecondary();
    this.debugWalkOnWaterEquip("finishLoweringWithoutRaise", preserveWalkOnWaterSecondary);
    PunchyAnimationManager.POSE_HANDLER.setIgnoreDualHanded(false);
    if (!preserveWalkOnWaterSecondary) {
      PunchyAnimationManager.POSE_HANDLER.clearSecondaryClip();
    }

    this.markEquipTransitionTick(player);
    this.applyEquipOverrides(player);
    if (player != null) {
      PunchyClient.getWalkOnWaterStateMachine().reattachMainhandAfterEquip(player);
    }

    if (this.pendingMainChange || this.pendingOffChange) {
      this.startLowering(player);
    }
  }

  private void markEquipTransitionTick(ClientPlayerEntity player) {
    if (player != null) {
      lastEquipTransitionPlayerTick = player.age;
    }
  }

  public static boolean wasEquipTransitionRecent(MinecraftClient client, int maxTicks) {
    if (client != null && client.player != null && maxTicks >= 0) {
      int mark = lastEquipTransitionPlayerTick;
      if (mark < 0) {
        return false;
      } else {
        int now = client.player.age;
        return now >= mark && now - mark <= maxTicks;
      }
    } else {
      return false;
    }
  }

  private boolean shouldBypassTridentThrowBlock(ItemStack currentMain) {
    if (currentMain != null && !currentMain.isEmpty()) {
      AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      return !PunchyAnimationManager.isClipNamed(clip, "use_trident_throw")
          && !PunchyAnimationManager.isClipNamed(clip, "use_trident_throw_loyalty")
          && !PunchyAnimationManager.isClipNamed(clip, "use_trident_throw_riptide")
        ? false
        : this.hasItemChanged(this.renderedMain, currentMain);
    } else {
      return false;
    }
  }

  public boolean isOffhandRenderSuppressed() {
    return UseActionTracker.wasRecentUseForHand(Hand.OFF_HAND, 1800000000L)
      ? false
      : this.suppressOffhandRender || this.offhandAwaitingHandIn && !this.isHandInActive();
  }

  public static boolean shouldHideOffhandTridentThrowCacheRender() {
    HandEquipStateMachine instance = HandEquipStateMachine.instance;
    return instance != null && instance.hideOffhandTridentThrowCache && instance.phase == HandEquipStateMachine.Phase.LOWERING && instance.cycleOff;
  }

  public boolean isHandInActiveForOffhand() {
    return this.isHandInActive();
  }

  private boolean shouldSuppressOffhandHandOut(ClientPlayerEntity player, ItemStack currentOff) {
    return !isFabricPlatform() ? false : currentOff == null || currentOff.isEmpty();
  }

  private static boolean isFabricPlatform() {
    try {
      return Services.PLATFORM != null && "fabric".equalsIgnoreCase(Services.PLATFORM.getPlatformName());
    } catch (Throwable var1) {
      return false;
    }
  }

  public boolean shouldLowerOffhand(ClientPlayerEntity player) {
    if (player == null) {
      return false;
    } else if (UseActionTracker.wasRecentUseForHand(Hand.OFF_HAND, 1800000000L)) {
      return false;
    } else if (this.suppressOffhandRender || this.offhandRevealPending) {
      return true;
    } else if (!this.offhandAwaitingHandIn) {
      return false;
    } else if (!this.isHandInActive()) {
      return true;
    } else {
      Arm offArm = this.resolveArm(player, Hand.OFF_HAND);
      return this.activeHandInArm != null && this.activeHandInArm != offArm;
    }
  }

  private boolean shouldSuppressOffhandRender(ItemStack currentOff) {
    return this.offhandRevealPending
      ? true
      : this.phase == HandEquipStateMachine.Phase.LOWERING && this.cycleOff && (this.renderedOff == null || this.renderedOff.isEmpty());
  }

  private void updateOffhandRevealPending(ClientPlayerEntity player, ItemStack currentOff, boolean offChanged) {
    if (this.isHandInActive() && this.shouldClearOffhandReveal(player)) {
      this.offhandRevealPending = false;
    } else {
      boolean renderedEmpty = this.renderedOff == null || this.renderedOff.isEmpty();
      boolean currentHasItem = currentOff != null && !currentOff.isEmpty();
      if (!renderedEmpty || !currentHasItem || !offChanged && !this.pendingOffChange) {
        if (!currentHasItem && (this.pendingOff == null || this.pendingOff.isEmpty()) && !this.pendingOffChange) {
          this.offhandRevealPending = false;
        }
      } else {
        this.offhandRevealPending = true;
      }
    }
  }

  private void updateOffhandAwaitingHandIn(ClientPlayerEntity player, ItemStack currentOff) {
    boolean handInActive = this.isHandInActive();
    if (handInActive && this.shouldClearOffhandReveal(player)) {
      this.offhandAwaitingHandIn = false;
      this.lastOffhandEmpty = currentOff == null || currentOff.isEmpty();
    } else {
      boolean currentEmpty = currentOff == null || currentOff.isEmpty();
      if (this.lastOffhandEmpty && !currentEmpty) {
        this.offhandAwaitingHandIn = true;
      } else if (currentEmpty) {
        this.offhandAwaitingHandIn = false;
      }

      this.lastOffhandEmpty = currentEmpty;
    }
  }

  private boolean isHandInActive() {
    boolean detachedOffhandHandIn = this.detachedOffhandEquip && this.cycleOff && !this.cycleMain;
    AnimationClip clip = detachedOffhandHandIn ? PunchyAnimationManager.POSE_HANDLER.getSecondaryClip() : PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    return this.phase == HandEquipStateMachine.Phase.RAISING
      && clip != null
      && clip == this.activeHandInClip
      && (detachedOffhandHandIn || PunchyAnimationManager.POSE_HANDLER.isPlaying());
  }

  private boolean shouldClearOffhandReveal(ClientPlayerEntity player) {
    if (player == null) {
      return true;
    } else if (this.cycleOff) {
      return true;
    } else {
      Arm offArm = this.resolveArm(player, Hand.OFF_HAND);
      return this.activeHandInArm == null ? false : this.activeHandInArm == offArm;
    }
  }

  private boolean cancelOffhandTransitionForPoseOverrideInternal(ClientPlayerEntity player) {
    if (player == null) {
      return false;
    } else {
      Arm offArm = this.resolveArm(player, Hand.OFF_HAND);
      AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      AnimationClip secondary = PunchyAnimationManager.POSE_HANDLER.getSecondaryClip();
      boolean primaryOffhandEquip = current != null
        && PunchyAnimationManager.POSE_HANDLER.isPlaying()
        && this.isEquipClip(current)
        && PunchyAnimationManager.POSE_HANDLER.getActiveArm() == offArm;
      boolean secondaryOffhandEquip = secondary != null && this.isEquipClip(secondary);
      boolean offhandStateActive = this.cycleOff
        || this.pendingOffChange
        || this.offhandRevealPending
        || this.offhandAwaitingHandIn
        || primaryOffhandEquip
        || secondaryOffhandEquip;
      if (!offhandStateActive) {
        return false;
      } else {
        this.pendingOff = this.copyStack(player.getOffHandStack());
        this.renderedOff = this.copyStack(player.getOffHandStack());
        this.pendingOffChange = false;
        this.cycleOff = false;
        this.suppressOffhandRender = false;
        this.offhandRevealPending = false;
        this.offhandAwaitingHandIn = false;
        this.detachedOffhandEquip = false;
        this.shieldOppositeEquip = false;
        this.pendingBlacklistHandInOff = false;
        vanillaHandOutOffTicks = 0;
        if (primaryOffhandEquip) {
          PunchyAnimationManager.POSE_HANDLER.setLooping(false);
          PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
          PunchyAnimationManager.clearSourceHand();
        }

        if (secondaryOffhandEquip) {
          this.clearSecondaryClipUnlessPreservingWalkOnWater("finishPrimaryOffhandEquip");
        }

        if (!this.cycleMain) {
          this.phase = HandEquipStateMachine.Phase.IDLE;
          this.activeHandInClip = null;
          this.activeHandOutClip = null;
          this.activeHandInArm = null;
        }

        this.applyEquipOverrides(player);
        return true;
      }
    }
  }

  private void startDetachedOffhandRaising(ClientPlayerEntity player) {
    this.suppressOffhandRender = false;
    if (player != null) {
      ItemStack targetOff = this.pendingOff != null && !this.pendingOff.isEmpty() ? this.pendingOff : player.getOffHandStack();
      if (targetOff == null || targetOff.isEmpty()) {
        this.finishLoweringWithoutRaise(player);
        return;
      }

      this.renderedOff = this.copyStack(targetOff);
      this.pendingOff = this.copyStack(targetOff);
      this.pendingOffChange = false;
      this.debugOffhandDetach("startDetachedOffhandRaising.sync", player, targetOff);
    }

    HandEquipStateMachine.EquipSelection selection = this.resolveHandInClip(player);
    AnimationClip clip = selection.clip;
    if (clip == null) {
      CustomAnimationResolver.applyLoopSpeed(null);
      clip = PunchyAnimationManager.resolveHandedClip("hand_in", MinecraftClient.getInstance(), Hand.OFF_HAND);
    } else {
      CustomAnimationResolver.applyLoopSpeed(selection.entry);
    }

    if (clip == null) {
      ItemAnimationManager.forceTypeOnce(Hand.OFF_HAND, "hand_in");
      this.phase = HandEquipStateMachine.Phase.IDLE;
      this.cycleOff = false;
      this.detachedOffhandEquip = false;
      this.shieldOppositeEquip = false;
      this.blacklistTransitionHandIn = false;
    } else {
      this.activeHandInClip = clip;
      this.activeHandInArm = player == null ? null : this.resolveArm(player, Hand.OFF_HAND);
      this.applyEquipOverrides(player);
      if (this.activeHandInArm != null) {
        PunchyAnimationManager.POSE_HANDLER.requestClearArm(this.activeHandInArm);
      }

      PunchyAnimationManager.POSE_HANDLER.setSecondaryClipAtTime(clip, this.activeHandInArm, this.resolveEquipSpeedMultiplier(), 0.0F);
      this.debugOffhandDetach("startDetachedOffhandRaising.play", player, player != null ? player.getOffHandStack() : ItemStack.EMPTY);
      this.blacklistTransitionHandIn = false;
      this.phase = HandEquipStateMachine.Phase.RAISING;
    }
  }

  private void debugOffhandTransition(String event, ClientPlayerEntity player) {
  }

  private boolean tryDetachOffhandDuringAction(ClientPlayerEntity player) {
    if (player != null && !this.detachedOffhandEquip && this.cycleOff) {
      AnimationClip secondary = PunchyAnimationManager.POSE_HANDLER.getSecondaryClip();
      Arm offArm = this.resolveArm(player, Hand.OFF_HAND);
      if (secondary != null && this.isEquipClip(secondary) && PunchyAnimationManager.POSE_HANDLER.getSecondaryArm() == offArm) {
        this.renderedMain = this.copyStack(player.getMainHandStack());
        this.pendingMain = this.copyStack(player.getMainHandStack());
        this.pendingMainChange = false;
        this.cycleMain = false;
        this.skipNextEquipMain = false;
        this.pendingBlacklistHandInMain = false;
        vanillaHandOutMainTicks = 0;
        this.clearPendingMainActionClear();
        this.detachedOffhandEquip = true;
        if (this.phase == HandEquipStateMachine.Phase.RAISING) {
          this.activeHandInArm = offArm;
        }

        this.applyEquipOverrides(player);
        this.debugOffhandDetach("tryDetachOffhandDuringAction.detach", player, player.getOffHandStack());
        return true;
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private void logOffhandState(ClientPlayerEntity player, ItemStack currentOff) {
  }

  private boolean shouldSwapNow() {
    if ((!this.detachedOffhandEquip || !this.cycleOff || this.cycleMain) && !this.shieldOppositeEquip) {
      AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      if (clip == null) {
        return true;
      } else {
        float time = PunchyAnimationManager.POSE_HANDLER.getCurrentTime();
        return clip.isEffectActive("swap_end", time) || clip.isEffectActive("swap_items", time) || clip.isEffectActive("swap_item", time);
      }
    } else {
      AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getSecondaryClip();
      if (clip == null) {
        return true;
      } else {
        float time = PunchyAnimationManager.POSE_HANDLER.getSecondaryTime();
        return clip.isEffectActive("swap_end", time) || clip.isEffectActive("swap_items", time) || clip.isEffectActive("swap_item", time);
      }
    }
  }

  private boolean isClipPlaying(AnimationClip clip) {
    return (!this.detachedOffhandEquip || !this.cycleOff || this.cycleMain) && !this.shieldOppositeEquip
      ? clip != null && PunchyAnimationManager.POSE_HANDLER.isPlaying() && PunchyAnimationManager.POSE_HANDLER.getCurrentClip() == clip
      : clip != null && PunchyAnimationManager.POSE_HANDLER.getSecondaryClip() == clip;
  }

  private boolean isHandOutInEarlyTransitionWindow() {
    if ((!this.detachedOffhandEquip || !this.cycleOff || this.cycleMain) && !this.shieldOppositeEquip) {
      AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      if (clip != null && clip == this.activeHandOutClip && PunchyAnimationManager.POSE_HANDLER.isPlaying()) {
        float length = clip.getLength();
        return length <= 0.0F ? true : PunchyAnimationManager.POSE_HANDLER.getCurrentTime() >= Math.max(0.0F, length - 0.05F);
      } else {
        return false;
      }
    } else {
      AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getSecondaryClip();
      if (clip != null && clip == this.activeHandOutClip) {
        float length = clip.getLength();
        if (length <= 0.0F) {
          return true;
        } else {
          float time = PunchyAnimationManager.POSE_HANDLER.getSecondaryTime();
          return time > 0.05F && time >= Math.max(0.0F, length - 0.05F);
        }
      } else {
        return false;
      }
    }
  }

  private boolean updateHotbarSlot(ClientPlayerEntity player) {
    int slot = this.resolveSelectedSlot(player);
    if (slot < 0) {
      return false;
    } else {
      boolean changed = slot != this.lastHotbarSlot;
      this.lastHotbarSlot = slot;
      return changed;
    }
  }

  private boolean shouldAnimateHotbarChange(ItemStack rendered, ItemStack current) {
    return !rendered.isEmpty() || !current.isEmpty();
  }

  private boolean isRapidHotbarScrollActive() {
    return this.hotbarRapidWindowTicks > 0 && this.hotbarChangeStreak >= 2;
  }

  private void recordFunctionalSwapIfNeeded(
    ClientPlayerEntity player, ItemStack currentMain, ItemStack currentOff, boolean mainChanged, boolean offChanged, boolean hotbarChanged
  ) {
    ItemStack previousMain = this.pendingMainChange ? this.pendingMain : this.renderedMain;
    ItemStack previousOff = this.pendingOffChange ? this.pendingOff : this.renderedOff;
    this.recordFunctionalSwapIfNeeded(player, previousMain, previousOff, currentMain, currentOff, mainChanged, offChanged, hotbarChanged);
  }

  private void recordFunctionalSwapIfNeeded(
    ClientPlayerEntity player,
    ItemStack previousMain,
    ItemStack previousOff,
    ItemStack currentMain,
    ItemStack currentOff,
    boolean mainChanged,
    boolean offChanged,
    boolean hotbarChanged
  ) {
    if (player != null && this.isFunctionalOffhandSwap(previousMain, previousOff, currentMain, currentOff, mainChanged, offChanged, hotbarChanged)) {
      this.trimFunctionalSwapTicks(player.age);
      this.recentFunctionalSwapTicks.addLast(player.age);
    }
  }

  private boolean isFunctionalSwapBurstActive(ClientPlayerEntity player) {
    if (player == null) {
      return false;
    } else {
      this.trimFunctionalSwapTicks(player.age);
      return this.recentFunctionalSwapTicks.size() >= 2;
    }
  }

  private boolean wasFunctionalSwapRecordedThisTick(ClientPlayerEntity player) {
    if (player == null) {
      return false;
    } else {
      this.trimFunctionalSwapTicks(player.age);
      Integer latestTick = this.recentFunctionalSwapTicks.peekLast();
      return latestTick != null && latestTick == player.age;
    }
  }

  private void trimFunctionalSwapTicks(int now) {
    while (!this.recentFunctionalSwapTicks.isEmpty()) {
      int tick = this.recentFunctionalSwapTicks.peekFirst();
      if (now - tick > 10) {
        this.recentFunctionalSwapTicks.removeFirst();
        continue;
      }
      break;
    }
  }

  private boolean isFunctionalOffhandSwap(
    ItemStack previousMain, ItemStack previousOff, ItemStack currentMain, ItemStack currentOff, boolean mainChanged, boolean offChanged, boolean hotbarChanged
  ) {
    return !hotbarChanged && mainChanged && offChanged
      ? this.areEquivalentStacks(previousMain, currentOff) && this.areEquivalentStacks(previousOff, currentMain)
      : false;
  }

  private boolean areEquivalentStacks(ItemStack left, ItemStack right) {
    return !this.hasItemChanged(left, right);
  }

  private Arm resolveActiveArm(ClientPlayerEntity player) {
    if (this.cycleMain && this.cycleOff) {
      return null;
    } else if (this.cycleMain) {
      return this.resolveArm(player, Hand.MAIN_HAND);
    } else {
      return this.cycleOff ? this.resolveArm(player, Hand.OFF_HAND) : null;
    }
  }

  private Arm resolveArm(ClientPlayerEntity player, Hand hand) {
    boolean mainRight = player.getMainArm() == Arm.RIGHT;
    if (hand == Hand.MAIN_HAND) {
      return mainRight ? Arm.RIGHT : Arm.LEFT;
    } else {
      return mainRight ? Arm.LEFT : Arm.RIGHT;
    }
  }

  private Hand resolveHandForArm(ClientPlayerEntity player, Arm arm) {
    if (player != null && arm != null) {
      return this.resolveArm(player, Hand.MAIN_HAND) == arm ? Hand.MAIN_HAND : Hand.OFF_HAND;
    } else {
      return Hand.MAIN_HAND;
    }
  }

  private HandEquipStateMachine.EquipSelection resolveHandOutClip() {
    HandEquipStateMachine.EquipSelection mainSelection = this.cycleMain
      ? this.resolveCustomEquipClip(this.renderedMain, Hand.MAIN_HAND, "hand_out")
      : new HandEquipStateMachine.EquipSelection(null, null, Hand.MAIN_HAND, false);
    HandEquipStateMachine.EquipSelection offSelection = this.cycleOff
      ? this.resolveCustomEquipClip(this.renderedOff, Hand.OFF_HAND, "hand_out")
      : new HandEquipStateMachine.EquipSelection(null, null, Hand.OFF_HAND, false);
    return this.chooseEquipSelection(mainSelection, offSelection);
  }

  private HandEquipStateMachine.EquipSelection resolveHandInClip(ClientPlayerEntity player) {
    ItemStack mainTarget = this.resolveRaiseTargetStack(Hand.MAIN_HAND, this.pendingMain, this.renderedMain, player);
    ItemStack offTarget = this.resolveRaiseTargetStack(Hand.OFF_HAND, this.pendingOff, this.renderedOff, player);
    HandEquipStateMachine.EquipSelection mainSelection = this.cycleMain
      ? this.resolveCustomEquipClip(mainTarget, Hand.MAIN_HAND, "hand_in")
      : new HandEquipStateMachine.EquipSelection(null, null, Hand.MAIN_HAND, false);
    HandEquipStateMachine.EquipSelection offSelection = this.cycleOff
      ? this.resolveCustomEquipClip(offTarget, Hand.OFF_HAND, "hand_in")
      : new HandEquipStateMachine.EquipSelection(null, null, Hand.OFF_HAND, false);
    return this.chooseEquipSelection(mainSelection, offSelection);
  }

  private ItemStack resolveRaiseTargetStack(Hand hand, ItemStack pending, ItemStack rendered, ClientPlayerEntity player) {
    if (pending != null && !pending.isEmpty()) {
      return pending;
    } else {
      ItemStack live = ItemStack.EMPTY;
      if (player != null) {
        live = hand == Hand.OFF_HAND ? player.getOffHandStack() : player.getMainHandStack();
      }

      if (live != null && !live.isEmpty()) {
        return live;
      } else {
        return rendered != null && !rendered.isEmpty() ? rendered : ItemStack.EMPTY;
      }
    }
  }

  private HandEquipStateMachine.EquipSelection resolveCustomEquipClip(ItemStack stack, Hand hand, String type) {
    if (stack != null && type != null) {
      PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, type);
      MinecraftClient mc = MinecraftClient.getInstance();
      CustomAnimationResolver.ClipLookup lookup = CustomAnimationResolver.resolveNamedOrTypeFallback(stack, type, entry, mc, hand);
      if (lookup.clip() == null) {
        return new HandEquipStateMachine.EquipSelection(null, entry, hand, false);
      } else {
        boolean explicitCustom = !lookup.usedTypeFallback() && lookup.resolvedName() != null && !lookup.resolvedName().isBlank();
        return new HandEquipStateMachine.EquipSelection(lookup.clip(), entry, hand, explicitCustom);
      }
    } else {
      return new HandEquipStateMachine.EquipSelection(null, null, hand, false);
    }
  }

  private HandEquipStateMachine.EquipSelection chooseEquipSelection(
    HandEquipStateMachine.EquipSelection mainSelection, HandEquipStateMachine.EquipSelection offSelection
  ) {
    if (mainSelection.clip == null) {
      return offSelection;
    } else if (offSelection.clip == null) {
      return mainSelection;
    } else if (this.isWalkOnWaterPoseActive() && this.cycleOff && !this.cycleMain) {
      return offSelection;
    } else if (mainSelection.explicitCustom != offSelection.explicitCustom) {
      return mainSelection.explicitCustom ? mainSelection : offSelection;
    } else {
      return mainSelection;
    }
  }

  private float resolveEquipSpeedMultiplier() {
    return 1.0F / Math.max(0.01F, PunchyAnimationManager.ANIMATION_SPEED);
  }

  private ItemStack copyStack(ItemStack stack) {
    return stack != null && !stack.isEmpty() ? stack.copy() : ItemStack.EMPTY;
  }

  private String debugStack(ItemStack stack) {
    return stack != null && !stack.isEmpty() ? String.valueOf(Registries.ITEM.getId(stack.getItem())) : "empty";
  }

  private String clipName(AnimationClip clip) {
    if (clip == null) {
      return "null";
    } else {
      String name = clip.getName();
      return name != null && !name.isBlank() ? name : "<unnamed>";
    }
  }

  private String formatDebugTime(float value) {
    return String.format(Locale.ROOT, "%.3f", value);
  }

  private void debugOffhandDetach(String event, ClientPlayerEntity player, ItemStack currentOff) {
  }

  private boolean wasItemBlacklisted(ItemStack stack) {
    return PunchyConfig.isItemBlacklisted(stack);
  }

  private boolean isHandBlacklisted(ClientPlayerEntity player, Hand hand) {
    return PunchyConfig.isHandBlacklisted(player, hand);
  }

  private boolean hasItemChanged(ItemStack previous, ItemStack current) {
    ItemStack prev = previous == null ? ItemStack.EMPTY : previous;
    ItemStack now = current == null ? ItemStack.EMPTY : current;
    if (!prev.isOf(now.getItem())) {
      return true;
    } else if (prev.getItem() instanceof CrossbowItem && now.getItem() instanceof CrossbowItem) {
      return false;
    } else {
      for (Component<?> dataComponent : now.getComponents()) {
        if (!this.shouldIgnoreComponentForEquipDiff(dataComponent.type())) {
          if (!prev.getComponents().contains(dataComponent.type())) {
            return true;
          }

          if (!Objects.equals(prev.get(dataComponent.type()), dataComponent.value())) {
            return true;
          }
        }
      }

      for (Component<?> dataComponentx : prev.getComponents()) {
        if (!this.shouldIgnoreComponentForEquipDiff(dataComponentx.type()) && !now.getComponents().contains(dataComponentx.type())) {
          return true;
        }
      }

      return false;
    }
  }

  private boolean shouldIgnoreComponentForEquipDiff(ComponentType<?> type) {
    if (type == null) {
      return false;
    } else if (type == DataComponentTypes.DAMAGE) {
      return true;
    } else {
      Identifier id = Registries.DATA_COMPONENT_TYPE.getId(type);
      return id != null && !"minecraft".equals(id.getNamespace());
    }
  }

  private boolean shouldSkipHandEquipOnSwap(ItemStack currentMain, ItemStack currentOff, boolean mainChanged, boolean offChanged) {
    if (!mainChanged && !offChanged) {
      return false;
    } else if (mainChanged && this.shouldIgnoreMainhandTridentSwap(currentMain)) {
      this.skipNextEquipMain = false;
      return true;
    } else if (!mainChanged || !this.hasSkipHandEquipFlag(this.renderedMain, currentMain) && !this.skipNextEquipMain) {
      if (!offChanged || !this.hasSkipHandEquipFlag(this.renderedOff, currentOff) && !this.skipNextEquipOff) {
        return false;
      } else {
        this.skipNextEquipOff = false;
        return true;
      }
    } else {
      this.skipNextEquipMain = false;
      return true;
    }
  }

  private boolean shouldIgnoreMainhandTridentSwap(ItemStack currentMain) {
    ItemStack previousMain = this.renderedMain == null ? ItemStack.EMPTY : this.renderedMain;
    ItemStack nextMain = currentMain == null ? ItemStack.EMPTY : currentMain;
    boolean tridentRelated = previousMain.getItem() instanceof TridentItem || nextMain.getItem() instanceof TridentItem;
    if (!tridentRelated) {
      return false;
    } else {
      MinecraftClient client = MinecraftClient.getInstance();
      if (TridentStateMachine.isRecentActionBlockingEquip(client)) {
        return true;
      } else {
        AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
        return !PunchyAnimationManager.isClipNamed(clip, "use_trident")
            && !PunchyAnimationManager.isClipNamed(clip, "use_trident_throw")
            && !PunchyAnimationManager.isClipNamed(clip, "use_trident_throw_loyalty")
            && !PunchyAnimationManager.isClipNamed(clip, "use_trident_throw_riptide")
          ? PunchyAnimationManager.POSE_HANDLER.isBlendOutActive()
            && (
              PunchyAnimationManager.isClipNamed(clip, "use_trident_throw")
                || PunchyAnimationManager.isClipNamed(clip, "use_trident_throw_loyalty")
                || PunchyAnimationManager.isClipNamed(clip, "use_trident_throw_riptide")
            )
          : true;
      }
    }
  }

  private boolean shouldHideOffhandTridentThrowCache(ItemStack currentOff, boolean offChanged) {
    if (offChanged && currentOff != null && currentOff.isEmpty()) {
      ItemStack previousOff = this.renderedOff == null ? ItemStack.EMPTY : this.renderedOff;
      return previousOff.getItem() instanceof TridentItem;
    } else {
      return false;
    }
  }

  private void updateSkipEquipLatches(ItemStack currentMain, ItemStack currentOff) {
    if (this.isSkipHandEquipWindowActive()) {
      if (this.hasSkipHandEquipFlagForStack(currentMain)) {
        this.skipNextEquipMain = true;
      }

      if (this.hasSkipHandEquipFlagForStack(currentOff)) {
        this.skipNextEquipOff = true;
      }
    }
  }

  private boolean hasSkipHandEquipFlag(ItemStack previous, ItemStack current) {
    return this.isThrowableConsumedToEmpty(previous, current)
      ? true
      : this.hasSkipHandEquipFlagForStack(previous) || this.hasSkipHandEquipFlagForStack(current);
  }

  private boolean isThrowableConsumedToEmpty(ItemStack previous, ItemStack current) {
    if (!this.isThrowableSkipEquipStack(previous)) {
      return false;
    } else if (current != null && !current.isEmpty()) {
      return false;
    } else {
      AnimationClip activeClip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      if (activeClip == null) {
        return false;
      } else {
        PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(previous, "useItem");
        return entry != null && this.isEntryActiveForCurrentUseClip(entry, "useItem", activeClip)
          ? true
          : PunchyAnimationManager.isClipNamed(activeClip, "throw_item");
      }
    }
  }

  private boolean isThrowableSkipEquipStack(ItemStack stack) {
    return stack != null && !stack.isEmpty()
      ? stack.isOf(Items.SPLASH_POTION)
        || stack.isOf(Items.LINGERING_POTION)
        || stack.isOf(Items.EXPERIENCE_BOTTLE)
        || stack.isOf(Items.SNOWBALL)
        || stack.isOf(Items.EGG)
        || stack.isOf(Items.ENDER_PEARL)
        || stack.isOf(Items.ENDER_EYE)
      : false;
  }

  private boolean hasSkipHandEquipFlagForStack(ItemStack stack) {
    if (stack != null && !stack.isEmpty()) {
      AnimationClip activeClip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      if (activeClip == null) {
        return false;
      } else {
        String[] types = new String[]{"useDrink", "useEat", "useItem"};

        for (String type : types) {
          PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, type);
          if (CustomAnimationResolver.shouldSkipHandEquip(entry) && this.isEntryActiveForCurrentUseClip(entry, type, activeClip)) {
            return true;
          }
        }

        return false;
      }
    } else {
      return false;
    }
  }

  private boolean isSkipHandEquipWindowActive() {
    AnimationClip clip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    return clip == null || !PunchyAnimationManager.POSE_HANDLER.isPlaying() ? false : !this.isEquipClip(clip) && !this.isBlockingEquipClip(clip);
  }

  private boolean isEntryActiveForCurrentUseClip(PunchyTuningConfig.CustomAnimationEntry entry, String type, AnimationClip activeClip) {
    if (activeClip != null && type != null) {
      String customName = CustomAnimationResolver.resolveSingleName(entry);
      if (customName != null && !customName.isBlank()) {
        return PunchyAnimationManager.isClipNamed(activeClip, customName);
      } else {
        String normalized = type.trim().toLowerCase(Locale.ROOT).replace("_", "");
        if ("usedrink".equals(normalized)) {
          return PunchyAnimationManager.isClipNamed(activeClip, "use_drink");
        } else if ("useeat".equals(normalized)) {
          return PunchyAnimationManager.isClipNamed(activeClip, "use_eat");
        } else {
          return !"useitem".equals(normalized)
            ? false
            : PunchyAnimationManager.isClipNamed(activeClip, "interact")
              || PunchyAnimationManager.isClipNamed(activeClip, "mining_use_foward")
              || PunchyAnimationManager.isClipNamed(activeClip, "mining_use_digging");
        }
      }
    } else {
      return false;
    }
  }

  private int resolveSelectedSlot(ClientPlayerEntity player) {
    if (player == null) {
      return -1;
    } else {
      PlayerInventory inventory = player.getInventory();
      if (inventory == null) {
        return -1;
      } else {
        try {
          return inventory.selectedSlot;
        } catch (Exception var4) {
          return -1;
        }
      }
    }
  }

  private record EquipSelection(AnimationClip clip, PunchyTuningConfig.CustomAnimationEntry entry, Hand hand, boolean explicitCustom) {
  }

  private static enum Phase {
    IDLE,
    LOWERING,
    RAISING;

    private Phase() {
    }
  }

  private record PoseHandlerState(AnimationClip clip, float time) {
  }
}
