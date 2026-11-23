package ru.method.linkenvisuals.punchy.client.state;

import net.minecraft.client.MinecraftClient;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public class TridentStateMachine {
  private static final int THROW_MIN_CHARGE_TICKS = 10;
  private static final int RECENT_ACTION_BLOCK_TICKS = 12;
  private static int lastRecentActionPlayerTick = -1;
  private boolean wasUsing;
  private Hand lastHand = Hand.MAIN_HAND;
  private AnimationClip activeClip;
  private boolean lastWasRiptide;
  private boolean lastWasLoyalty;
  private int lastUseTicks;
  private Hand lastUsedHand;
  private boolean waitingLoyaltyReturn;
  private boolean loyaltyHandBecameEmpty;
  private int loyaltyThrowStartTick = -1;
  private int loyaltyThrowStartHotbarSlot = -1;
  private Hand loyaltyReturnHand = Hand.MAIN_HAND;
  private String lastPreferredOption;
  private int chargedHotbarSlot = -1;

  public TridentStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      ItemStack usingStack = client.player.getActiveItem();
      boolean isTrident = usingStack.getItem() instanceof TridentItem;
      boolean useDown = client.options != null && client.options.useKey.isPressed();
      boolean usingTrident = client.player.isUsingItem() && isTrident && useDown;
      Hand usedHand = client.player.getActiveHand();
      if (usingTrident && PunchyAnimationManager.isHandBlacklisted(client, usedHand)) {
        if (this.wasUsing) {
          this.activeClip = null;
          PunchyAnimationManager.clearSourceHand();
        }

        this.wasUsing = false;
      } else if (!usingTrident || !HandEquipStateMachine.isEquipInProgress() || HandEquipStateMachine.abortEquipForAction(client, usedHand)) {
        if (usingTrident) {
          lastRecentActionPlayerTick = client.player.age;
          this.lastUseTicks = usingStack.getMaxUseTime(client.player) - (client.player.getItemUseTimeLeft() + 1);
          this.lastPreferredOption = PunchyTuningConfig.getMixPreferredOptionForStack(usingStack);

          try {
            if (client.world != null) {
              Registry<Enchantment> registry = client.world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT);
              RegistryEntry<Enchantment> riptide = registry.getOrThrow(Enchantments.RIPTIDE);
              RegistryEntry<Enchantment> loyalty = registry.getOrThrow(Enchantments.LOYALTY);
              this.lastWasRiptide = EnchantmentHelper.getLevel(riptide, usingStack) > 0;
              this.lastWasLoyalty = EnchantmentHelper.getLevel(loyalty, usingStack) > 0;
            }
          } catch (Throwable var10) {
            this.lastWasRiptide = false;
            this.lastWasLoyalty = false;
          }

          if (this.wasUsing && this.lastUsedHand != null && this.lastUsedHand != usedHand) {
            PunchyAnimationManager.POSE_HANDLER.setLooping(false);
            PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
            this.activeClip = null;
            PunchyAnimationManager.clearSourceHand();
            HandEquipStateMachine.requestRenderedSync();
          }

          if (!this.wasUsing || this.lastUsedHand != usedHand) {
            this.chargedHotbarSlot = usedHand == Hand.MAIN_HAND ? client.player.getInventory().selectedSlot : -1;
          }

          if (!this.wasUsing || this.lastUsedHand != usedHand || !PunchyAnimationManager.POSE_HANDLER.isPlaying() || this.activeClip == null) {
            this.lastHand = client.player.getActiveHand();
            this.playUse(client, this.lastHand);
          }
        } else if (this.wasUsing) {
          boolean releasedUseKey = !useDown;
          boolean sameMainHandSlot = this.lastHand != Hand.MAIN_HAND
            || this.chargedHotbarSlot < 0
            || client.player.getInventory().selectedSlot == this.chargedHotbarSlot;
          boolean cancelledByHotbarSwap = this.lastHand == Hand.MAIN_HAND
            && this.chargedHotbarSlot >= 0
            && client.player.getInventory().selectedSlot != this.chargedHotbarSlot;
          if (releasedUseKey && sameMainHandSlot && this.lastUseTicks >= 10) {
            this.playThrow(client, this.lastHand);
            lastRecentActionPlayerTick = client.player.age;
          } else {
            PunchyAnimationManager.POSE_HANDLER.setLooping(false);
            PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
            if (cancelledByHotbarSwap) {
              lastRecentActionPlayerTick = -1;
              HandEquipStateMachine.triggerImmediateEquipCycle(client, this.lastHand);
            }
          }

          this.activeClip = null;
          PunchyAnimationManager.clearSourceHand();
          this.lastUseTicks = 0;
          this.lastUsedHand = null;
          this.lastPreferredOption = null;
          this.chargedHotbarSlot = -1;
        }

        if (this.waitingLoyaltyReturn) {
          if (this.shouldCancelLoyaltyThrowOnEquipSwap(client)) {
            this.cancelLoyaltyThrowForEquipSwap();
          }

          this.monitorLoyaltyReturn(client);
        }

        this.wasUsing = usingTrident;
        this.lastUsedHand = usingTrident ? usedHand : null;
      }
    }
  }

  private void playUse(MinecraftClient client, Hand hand) {
    AnimationClip clip = PunchyAnimationManager.resolveHandedClip("use_trident", client, hand, this.lastPreferredOption);
    if (clip != null) {
      PunchyAnimationManager.setSourceHand(client, hand);
      boolean dualHanded = PunchyAnimationManager.isDualHandedActive(client, clip, 0.0F);
      if (dualHanded) {
        PunchyAnimationManager.POSE_HANDLER.setActiveArm(null);
      } else {
        Arm arm = PunchyAnimationManager.getUseArm(client, hand);
        PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
      }

      boolean hold = clip.isHoldOnLastFrame();
      PunchyAnimationManager.POSE_HANDLER.setLooping(!hold);
      float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
      CustomAnimationResolver.playConfiguredClip(clip, null, speedMultiplier, true, hold);
      this.activeClip = clip;
    }
  }

  private void playThrow(MinecraftClient client, Hand hand) {
    AnimationClip clip = PunchyAnimationManager.resolveHandedClip("use_trident_throw", client, hand, this.lastPreferredOption);
    if (this.lastWasRiptide) {
      clip = PunchyAnimationManager.resolveHandedClip("use_trident_throw_riptide", client, hand, this.lastPreferredOption);
    } else if (this.lastWasLoyalty) {
      clip = PunchyAnimationManager.resolveHandedClip("use_trident_throw_loyalty", client, hand, this.lastPreferredOption);
    }

    if (clip == null) {
      clip = PunchyAnimationManager.resolveHandedClip("use_trident_throw", client, hand, this.lastPreferredOption);
    }

    if (clip != null) {
      PunchyAnimationManager.setSourceHand(client, hand);
      boolean dualHanded = PunchyAnimationManager.isDualHandedActive(client, clip, 0.0F);
      if (dualHanded) {
        PunchyAnimationManager.POSE_HANDLER.setActiveArm(null);
      } else {
        Arm arm = PunchyAnimationManager.getUseArm(client, hand);
        PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
      }

      PunchyAnimationManager.POSE_HANDLER.setLooping(false);
      float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
      CustomAnimationResolver.playConfiguredClip(clip, null, speedMultiplier, true, false);
      if (this.lastWasLoyalty && !this.lastWasRiptide) {
        this.waitingLoyaltyReturn = true;
        this.loyaltyHandBecameEmpty = false;
        this.loyaltyThrowStartTick = client.player != null ? client.player.age : -1;
        this.loyaltyThrowStartHotbarSlot = client.player != null ? client.player.getInventory().selectedSlot : -1;
        this.loyaltyReturnHand = hand;
      } else {
        this.waitingLoyaltyReturn = false;
        this.loyaltyHandBecameEmpty = false;
        this.loyaltyThrowStartTick = -1;
        this.loyaltyThrowStartHotbarSlot = -1;
      }
    }
  }

  private void monitorLoyaltyReturn(MinecraftClient client) {
    if (client == null || client.player == null) {
      this.clearLoyaltyReturnTracking();
    } else if (!client.player.isUsingItem()) {
      int nowTick = client.player.age;
      if (this.loyaltyThrowStartTick >= 0 && nowTick - this.loyaltyThrowStartTick > 200) {
        this.clearLoyaltyReturnTracking();
      } else {
        ItemStack stack = client.player.getStackInHand(this.loyaltyReturnHand);
        boolean handEmpty = stack == null || stack.isEmpty();
        if (!this.loyaltyHandBecameEmpty) {
          if (handEmpty) {
            this.loyaltyHandBecameEmpty = true;
          }
        } else if (!handEmpty && stack.getItem() instanceof TridentItem) {
          AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
          if (isThrowClip(current)) {
            PunchyAnimationManager.POSE_HANDLER.setLooping(false);
            PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
          }

          PunchyAnimationManager.clearSourceHand();
          this.activeClip = null;
          lastRecentActionPlayerTick = -1;
          HandEquipStateMachine.triggerPickupEquipCycle(client, this.loyaltyReturnHand);
          this.clearLoyaltyReturnTracking();
        }
      }
    }
  }

  private void clearLoyaltyReturnTracking() {
    this.waitingLoyaltyReturn = false;
    this.loyaltyHandBecameEmpty = false;
    this.loyaltyThrowStartTick = -1;
    this.loyaltyThrowStartHotbarSlot = -1;
  }

  private boolean shouldCancelLoyaltyThrowOnEquipSwap(MinecraftClient client) {
    if (client != null && client.player != null && this.waitingLoyaltyReturn) {
      ItemStack handStack = client.player.getStackInHand(this.loyaltyReturnHand);
      boolean handEmpty = handStack == null || handStack.isEmpty();
      if (!this.loyaltyHandBecameEmpty) {
        return false;
      } else if (!handEmpty && !(handStack.getItem() instanceof TridentItem)) {
        return true;
      } else {
        if (this.loyaltyReturnHand == Hand.MAIN_HAND && this.loyaltyThrowStartHotbarSlot >= 0) {
          int selectedNow = client.player.getInventory().selectedSlot;
          if (selectedNow != this.loyaltyThrowStartHotbarSlot) {
            return true;
          }
        }

        return false;
      }
    } else {
      return false;
    }
  }

  private void cancelLoyaltyThrowForEquipSwap() {
    AnimationClip current = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
    if (isThrowClip(current)) {
      PunchyAnimationManager.POSE_HANDLER.setLooping(false);
      PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
    }

    PunchyAnimationManager.clearSourceHand();
    this.activeClip = null;
    lastRecentActionPlayerTick = -1;
    this.clearLoyaltyReturnTracking();
  }

  private static boolean isThrowClip(AnimationClip clip) {
    return PunchyAnimationManager.isClipNamed(clip, "use_trident_throw")
      || PunchyAnimationManager.isClipNamed(clip, "use_trident_throw_loyalty")
      || PunchyAnimationManager.isClipNamed(clip, "use_trident_throw_riptide");
  }

  public static boolean isRecentActionBlockingEquip(MinecraftClient client) {
    if (client != null && client.player != null) {
      int tick = lastRecentActionPlayerTick;
      if (tick < 0) {
        return false;
      } else {
        int now = client.player.age;
        return now >= tick && now - tick <= 12;
      }
    } else {
      return false;
    }
  }
}
