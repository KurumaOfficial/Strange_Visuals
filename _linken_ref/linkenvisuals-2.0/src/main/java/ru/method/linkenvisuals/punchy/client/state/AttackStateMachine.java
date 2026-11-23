package ru.method.linkenvisuals.punchy.client.state;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.MaceItem;
import net.minecraft.item.TridentItem;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import ru.method.linkenvisuals.punchy.client.animation.ItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.render.ToolKindResolver;
import ru.method.linkenvisuals.punchy.client.renderer.layer.VanillaFirstPersonItemLayer;
import ru.method.linkenvisuals.punchy.compat.BetterCombatCompat;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public class AttackStateMachine {
  private static final long FAST_TRIGGER_WINDOW_TICKS = 4L;
  private static final double VISUAL_ATTACK_MAX_CPS = 3.5;
  private static final double VISUAL_ATTACK_INTERVAL_TICKS = 5.714285714285714;
  private static final float THROTTLED_VISUAL_SPEED_MULTIPLIER = 1.12F;
  private static final int RECENT_EQUIP_SKIP_BLEND_WINDOW_TICKS = 8;
  private static final long COMBO_RESET_TICKS = 30L;
  private static final long TOOL_MINING_FALLBACK_MAX_TICKS = 4L;
  private long lastTriggerTick = -1L;
  private long lastComboTick = -1L;
  private int comboIndex;
  private int lastComboSize;
  private boolean toolMiningFallbackActive;
  private boolean toolMiningFallbackStopImmediate;
  private boolean toolMiningFallbackSkipBlendOut;
  private long toolMiningFallbackExpireTick = -1L;
  private String toolMiningFallbackClipName;
  private double nextVisualAttackTick = -1.0;
  private boolean visualThrottlePending;

  public AttackStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      this.updateToolMiningFallback(client);
      boolean abortedEquipForAttack = false;
      Hand swingHand = AttackActionTracker.peekHand();
      if (swingHand != null) {
        if (this.isAttackAnimationCoolingDown(client)) {
          this.visualThrottlePending = true;
        } else if (PunchyAnimationManager.isHandBlacklisted(client, swingHand)) {
          AttackActionTracker.consumeHand();
        } else {
          if (this.shouldAbortEquipForHand(client, swingHand) && HandEquipStateMachine.isEquipInProgress()) {
            if (!HandEquipStateMachine.abortEquipForAction(client, swingHand)) {
              return;
            }

            abortedEquipForAttack = true;
          }

          swingHand = AttackActionTracker.consumeHand();
          if (swingHand != null) {
            this.playAttack(client, swingHand, abortedEquipForAttack);
          }
        }
      }
    }
  }

  private void playAttack(MinecraftClient client, Hand hand, boolean abortedEquipForAttack) {
    ItemStack stack = this.resolveAttackStack(client, hand);
    PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "attack");
    if (!this.requiresEntityHit(stack) || this.isEntityTarget(client) || entry != null) {
      ItemAnimationManager.forceTypeOnce(hand, "attack", true);
      boolean criticalHit = AttackActionTracker.consumeCritical();
      AnimationClip clip = null;
      boolean usedBetterCombat = false;
      if (criticalHit) {
        String criticalName = CustomAnimationResolver.resolveCriticalName(entry);
        if (criticalName != null) {
          clip = PunchyAnimationManager.resolveNamedClip(criticalName, client, hand);
        }
      }

      if (clip == null && BetterCombatCompat.isAvailable() && PunchyConfig.isBetterCombatCompatEnabled()) {
        clip = this.resolveBetterCombatClip(stack, hand, client);
        usedBetterCombat = clip != null;
      }

      if (clip == null) {
        clip = this.resolveCustomAttackClip(stack, hand, client, entry);
      }

      String preferredOption = PunchyTuningConfig.getMixPreferredOptionForStack(stack);
      if (clip == null) {
        CustomAnimationResolver.applyLoopSpeed(null);
        clip = PunchyAnimationManager.resolveHandedClip("attack", client, hand, preferredOption);
      } else if (usedBetterCombat) {
        CustomAnimationResolver.applyLoopSpeed(null);
      } else {
        CustomAnimationResolver.applyLoopSpeed(entry);
      }

      if (PunchyAnimationManager.isClipNamed(clip, "attack") && stack.getItem() instanceof MaceItem) {
        AnimationClip maceClip = PunchyAnimationManager.resolveHandedClip("attack_mace", client, hand, preferredOption);
        if (maceClip != null) {
          clip = maceClip;
        }
      }

      if (PunchyAnimationManager.isClipNamed(clip, "attack") && stack.getItem() instanceof TridentItem) {
        AnimationClip tridentClip = PunchyAnimationManager.resolveHandedClip("attack_trident", client, hand, preferredOption);
        if (tridentClip != null) {
          clip = tridentClip;
        }
      }

      if (clip != null) {
        Arm arm = PunchyAnimationManager.getUseArm(client, hand);
        boolean dualHanded = PunchyAnimationManager.isDualHandedActive(client, clip, 0.0F);
        boolean skipOffhandCombo = dualHanded && usedBetterCombat && !this.isOffhandWeapon(client, hand);
        boolean preserveOppositeEquipFlow = dualHanded && HandEquipStateMachine.isEquipInProgress() && arm != null;
        Arm offArm = arm == Arm.LEFT ? Arm.RIGHT : Arm.LEFT;
        PunchyAnimationManager.POSE_HANDLER.setForcedSkipArmForNextPlay(!skipOffhandCombo && !preserveOppositeEquipFlow ? null : offArm);
        PunchyAnimationManager.setSuppressOffhandForAttack(clip, false);
        if (dualHanded && !skipOffhandCombo && !preserveOppositeEquipFlow) {
          arm = null;
        }

        this.primeOppositeArmOverlapDuringEquip(client, hand, arm);
        PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
        PunchyAnimationManager.POSE_HANDLER.setLooping(false);
        long now = this.currentTick(client);
        float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
        if (this.visualThrottlePending) {
          speedMultiplier *= 1.12F;
        }

        boolean skipBlendIn = abortedEquipForAttack
          || HandEquipStateMachine.wasEquipTransitionRecent(client, 8)
          || this.shouldSkipBlendIn(client)
          || CustomAnimationResolver.shouldSkipBlendIn(entry);
        CustomAnimationResolver.playConfiguredClip(clip, entry, speedMultiplier, skipBlendIn, false);
        this.lastTriggerTick = now;
        this.scheduleNextVisualAttack(now);
        this.visualThrottlePending = false;
      }
    } else if (this.shouldSuppressToolMiningFallback(client)) {
      this.clearToolMiningFallbackState();
    } else {
      this.playToolMiningFallback(client, hand, stack);
    }
  }

  private boolean isOffhandWeapon(MinecraftClient client, Hand hand) {
    if (client != null && client.player != null) {
      Hand offhand = hand == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND;
      ItemStack stack = client.player.getStackInHand(offhand);
      return BetterCombatCompat.isWeaponStack(stack);
    } else {
      return false;
    }
  }

  private ItemStack resolveAttackStack(MinecraftClient client, Hand hand) {
    if (client != null && client.player != null) {
      Hand resolved = hand == null ? Hand.MAIN_HAND : hand;
      return client.player.getStackInHand(resolved);
    } else {
      return ItemStack.EMPTY;
    }
  }

  private boolean requiresEntityHit(ItemStack stack) {
    return stack != null && !stack.isEmpty()
      ? stack.isIn(TagKey.of(RegistryKeys.ITEM, Identifier.of("minecraft", "pickaxes")))
        || stack.isIn(TagKey.of(RegistryKeys.ITEM, Identifier.of("minecraft", "hoes")))
        || stack.isIn(TagKey.of(RegistryKeys.ITEM, Identifier.of("minecraft", "shovels")))
      : false;
  }

  private boolean isEntityTarget(MinecraftClient client) {
    if (client == null) {
      return false;
    } else {
      HitResult hit = client.crosshairTarget;
      if (hit == null || hit.getType() != Type.ENTITY) {
        return false;
      } else {
        return hit instanceof EntityHitResult entityHit ? entityHit.getEntity() != null : false;
      }
    }
  }

  private void playToolMiningFallback(MinecraftClient client, Hand hand, ItemStack stack) {
    if (client != null && stack != null && !stack.isEmpty()) {
      ItemAnimationManager.forceTypeOnce(hand, "mining", true);
      String preferredOption = PunchyTuningConfig.getMixPreferredOptionForStack(stack);
      PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, "mining");
      AnimationClip clip = this.resolveCustomMiningClip(client, hand, entry);
      if (clip == null) {
        VanillaFirstPersonItemLayer.ToolKind kind = ToolKindResolver.resolveItemKind(stack, VanillaFirstPersonItemLayer.ToolKind.INGREDIENT);
        if (kind == VanillaFirstPersonItemLayer.ToolKind.PICKAXE
          || kind == VanillaFirstPersonItemLayer.ToolKind.HOE
          || kind == VanillaFirstPersonItemLayer.ToolKind.AXE
          || kind == VanillaFirstPersonItemLayer.ToolKind.SHOVEL) {
          if (kind == VanillaFirstPersonItemLayer.ToolKind.AXE) {
            clip = PunchyAnimationManager.resolveHandedClip("mining_sideways", client, hand, preferredOption);
          }

          if (clip == null) {
            clip = PunchyAnimationManager.resolveTypeFallbackClip("mining", client, hand, preferredOption);
          }

          if (clip == null) {
            if (kind == VanillaFirstPersonItemLayer.ToolKind.PICKAXE || kind == VanillaFirstPersonItemLayer.ToolKind.HOE) {
              clip = PunchyAnimationManager.resolveHandedClip("mining_foward", client, hand, preferredOption);
            } else if (kind == VanillaFirstPersonItemLayer.ToolKind.AXE) {
              clip = PunchyAnimationManager.resolveHandedClip("mining_foward", client, hand, preferredOption);
            } else {
              clip = PunchyAnimationManager.resolveHandedClip("mining_digging", client, hand, preferredOption);
            }
          }
        }
      } else {
        CustomAnimationResolver.applyLoopSpeed(entry);
      }

      if (clip != null) {
        boolean stopImmediate = CustomAnimationResolver.shouldStopImmediately(entry);
        boolean skipBlendOut = CustomAnimationResolver.shouldSkipBlendOut(entry);
        Arm arm = PunchyAnimationManager.getUseArm(client, hand);
        this.primeOppositeArmOverlapDuringEquip(client, hand, arm);
        PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
        PunchyAnimationManager.POSE_HANDLER.setLooping(false);
        float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
        boolean skipBlendIn = this.shouldSkipBlendIn(client) || CustomAnimationResolver.shouldSkipBlendIn(entry);
        CustomAnimationResolver.playConfiguredClip(clip, entry, speedMultiplier, skipBlendIn, false);
        this.lastTriggerTick = this.currentTick(client);
        this.toolMiningFallbackActive = true;
        this.toolMiningFallbackStopImmediate = stopImmediate;
        this.toolMiningFallbackSkipBlendOut = skipBlendOut;
        this.toolMiningFallbackExpireTick = this.lastTriggerTick + 4L;
        this.toolMiningFallbackClipName = clip.getName();
      }
    }
  }

  private void updateToolMiningFallback(MinecraftClient client) {
    if (this.toolMiningFallbackActive) {
      if (client == null || client.player == null) {
        this.clearToolMiningFallbackState();
      } else if (this.shouldSuppressToolMiningFallback(client)) {
        this.clearToolMiningFallbackState();
      } else {
        AnimationClip activeClip = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
        if (PunchyAnimationManager.POSE_HANDLER.isPlaying()
          && activeClip != null
          && this.toolMiningFallbackClipName != null
          && this.toolMiningFallbackClipName.equals(activeClip.getName())) {
          long now = this.currentTick(client);
          boolean expired = this.toolMiningFallbackExpireTick >= 0L && now >= this.toolMiningFallbackExpireTick;
          if (expired) {
            PunchyAnimationManager.POSE_HANDLER.setLooping(false);
            if (this.toolMiningFallbackSkipBlendOut) {
              PunchyAnimationManager.POSE_HANDLER.setBlendOutDurationNext(0.0F);
            }

            if (this.toolMiningFallbackStopImmediate) {
              PunchyAnimationManager.POSE_HANDLER.stopImmediateWithBlendOut();
            } else {
              PunchyAnimationManager.POSE_HANDLER.requestStopAfterCurrent();
            }

            this.clearToolMiningFallbackState();
          }
        } else {
          this.clearToolMiningFallbackState();
        }
      }
    }
  }

  private boolean shouldSuppressToolMiningFallback(MinecraftClient client) {
    if (client == null) {
      return false;
    } else if (MiningActionTracker.isMiningActive()) {
      return true;
    } else {
      HitResult hit = client.crosshairTarget;
      return hit != null && hit.getType() == Type.BLOCK;
    }
  }

  private void clearToolMiningFallbackState() {
    this.toolMiningFallbackActive = false;
    this.toolMiningFallbackStopImmediate = false;
    this.toolMiningFallbackSkipBlendOut = false;
    this.toolMiningFallbackExpireTick = -1L;
    this.toolMiningFallbackClipName = null;
  }

  public void resetSessionState() {
    this.lastTriggerTick = -1L;
    this.lastComboTick = -1L;
    this.comboIndex = 0;
    this.lastComboSize = 0;
    this.nextVisualAttackTick = -1.0;
    this.visualThrottlePending = false;
    this.clearToolMiningFallbackState();
  }

  private AnimationClip resolveCustomMiningClip(MinecraftClient client, Hand hand, PunchyTuningConfig.CustomAnimationEntry entry) {
    if (client == null) {
      return null;
    } else {
      ItemStack stack = this.resolveAttackStack(client, hand);
      return CustomAnimationResolver.resolveNamedOrTypeFallback(stack, "mining", entry, client, hand).clip();
    }
  }

  private boolean shouldSkipBlendIn(MinecraftClient client) {
    long now = this.currentTick(client);
    return this.lastTriggerTick > 0L && now - this.lastTriggerTick <= 4L;
  }

  private boolean isAttackAnimationCoolingDown(MinecraftClient client) {
    double now = this.currentTick(client);
    return this.nextVisualAttackTick >= 0.0 && now < this.nextVisualAttackTick;
  }

  private void scheduleNextVisualAttack(long now) {
    if (!(this.nextVisualAttackTick < 0.0) && !(now >= this.nextVisualAttackTick + 5.714285714285714)) {
      this.nextVisualAttackTick += 5.714285714285714;
    } else {
      this.nextVisualAttackTick = now + 5.714285714285714;
    }
  }

  private long currentTick(MinecraftClient client) {
    return client.world == null ? 0L : client.world.getTime();
  }

  private boolean shouldAbortEquipForHand(MinecraftClient client, Hand hand) {
    if (client != null && hand != null) {
      Arm equipArm = PunchyAnimationManager.POSE_HANDLER.getActiveArm();
      if (equipArm == null) {
        return false;
      } else {
        Arm actionArm = PunchyAnimationManager.getUseArm(client, hand);
        return actionArm == null || actionArm == equipArm;
      }
    } else {
      return true;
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

  private AnimationClip resolveCustomAttackClip(ItemStack stack, Hand hand, MinecraftClient client, PunchyTuningConfig.CustomAnimationEntry entry) {
    if (stack == null) {
      return null;
    } else {
      String preferredOption = PunchyTuningConfig.getMixPreferredOptionForEntry(stack, entry);
      List<String> variants = CustomAnimationResolver.resolveComboNames(entry);
      if (variants.isEmpty()) {
        return null;
      } else {
        int index = this.nextComboIndex(this.currentTick(client), variants.size());
        String clipName = variants.get(index);
        return PunchyAnimationManager.resolveNamedClip(clipName, client, hand, preferredOption);
      }
    }
  }

  private AnimationClip resolveBetterCombatClip(ItemStack stack, Hand hand, MinecraftClient client) {
    PunchyTuningConfig.BetterCombatEntry entry = CustomAnimationResolver.findBetterCombatEntry(stack, "melee_combo");
    if (entry == null) {
      return null;
    } else {
      String preferredOption = PunchyTuningConfig.getMixPreferredOptionForStack(stack);
      boolean singleWeaponMode = !this.isOffhandWeapon(client, hand);
      List<String> variants = singleWeaponMode
        ? this.resolveSingleWeaponBetterCombatNames(entry)
        : CustomAnimationResolver.resolveBetterCombatComboNames(entry);
      if (variants.isEmpty()) {
        return null;
      } else {
        int index = this.nextComboIndex(this.currentTick(client), variants.size());
        String clipName = variants.get(index);
        return PunchyAnimationManager.resolveNamedClip(clipName, client, hand, preferredOption);
      }
    }
  }

  private List<String> resolveSingleWeaponBetterCombatNames(PunchyTuningConfig.BetterCombatEntry entry) {
    List<String> variants = new ArrayList<>(2);
    addIfPresent(variants, entry == null ? null : entry.attack_1);
    addIfPresent(variants, entry == null ? null : entry.attack_3);
    return !variants.isEmpty() ? variants : CustomAnimationResolver.resolveBetterCombatComboNames(entry);
  }

  private static void addIfPresent(List<String> out, String name) {
    if (out != null && name != null && !name.isBlank()) {
      String trimmed = name.trim();
      if (!trimmed.isEmpty()) {
        out.add(trimmed);
      }
    }
  }

  private int nextComboIndex(long now, int total) {
    if (total <= 1) {
      return 0;
    } else {
      if (this.lastComboTick < 0L || now - this.lastComboTick > 30L || total != this.lastComboSize) {
        this.comboIndex = 0;
      }

      if (this.comboIndex < 0 || this.comboIndex >= total) {
        this.comboIndex = 0;
      }

      int current = this.comboIndex;
      this.comboIndex = (this.comboIndex + 1) % total;
      this.lastComboTick = now;
      this.lastComboSize = total;
      return current;
    }
  }
}
