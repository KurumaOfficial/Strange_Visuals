package ru.method.linkenvisuals.punchy.client.state;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import ru.method.linkenvisuals.punchy.client.animation.ItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public class TriggerableStateMachine {
  private static final Map<Integer, Boolean> LAST_KEY_STATE = new HashMap<>();

  public TriggerableStateMachine() {
  }

  public static void trigger(Hand hand) {
    TriggerableActionTracker.record(hand, -1);
  }

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      TriggerableActionTracker.Trigger trigger = TriggerableActionTracker.consumeTrigger();
      if (trigger == null) {
        trigger = this.pollKeyTrigger(client);
      }

      if (trigger != null) {
        ItemAnimationManager.forceTypeOnce(trigger.hand(), "triggerable");
        TriggerableStateMachine.ClipSelection selection;
        if (trigger.hand() != null) {
          ItemStack stack = client.player.getStackInHand(trigger.hand());
          selection = this.resolveFromStack(client, stack, trigger.hand(), "triggerable", trigger.keyCode());
        } else {
          selection = this.resolveCustomClip(client, "triggerable", trigger.keyCode());
        }

        if (selection.clip != null) {
          if (!HandEquipStateMachine.isEquipInProgress()
            || !this.shouldAbortEquipForHand(client, selection.hand)
            || HandEquipStateMachine.abortEquipForAction(client, selection.hand)) {
            this.playClip(client, selection);
          }
        }
      }
    }
  }

  private void playClip(MinecraftClient client, TriggerableStateMachine.ClipSelection selection) {
    AnimationClip clip = selection.clip;
    if (clip != null) {
      CustomAnimationResolver.applyLoopSpeed(selection.entry);
      Arm arm = selection.hand == null ? null : PunchyAnimationManager.getUseArm(client, selection.hand);
      if (PunchyAnimationManager.isDualHandedActive(client, clip, 0.0F)) {
        arm = null;
      }

      PunchyAnimationManager.setSourceHand(client, selection.hand == null ? Hand.MAIN_HAND : selection.hand);
      this.primeOppositeArmOverlapDuringEquip(client, selection.hand, arm);
      PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
      PunchyAnimationManager.POSE_HANDLER.setLooping(false);
      float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
      boolean skipBlendIn = CustomAnimationResolver.shouldSkipBlendIn(selection.entry);
      CustomAnimationResolver.playConfiguredClip(clip, selection.entry, speedMultiplier, skipBlendIn, false);
    }
  }

  private TriggerableStateMachine.ClipSelection resolveCustomClip(MinecraftClient client, String type, int keyCode) {
    if (client != null && client.player != null) {
      ItemStack main = client.player.getMainHandStack();
      TriggerableStateMachine.ClipSelection selection = this.resolveFromStack(client, main, Hand.MAIN_HAND, type, keyCode);
      if (selection.clip != null) {
        return selection;
      } else {
        ItemStack off = client.player.getOffHandStack();
        return this.resolveFromStack(client, off, Hand.OFF_HAND, type, keyCode);
      }
    } else {
      return new TriggerableStateMachine.ClipSelection(null, null, null);
    }
  }

  private TriggerableStateMachine.ClipSelection resolveFromStack(MinecraftClient client, ItemStack stack, Hand hand, String type, int keyCode) {
    if (stack == null) {
      return new TriggerableStateMachine.ClipSelection(null, null, null);
    } else if (PunchyConfig.isItemBlacklisted(stack)) {
      return new TriggerableStateMachine.ClipSelection(null, null, null);
    } else {
      PunchyTuningConfig.CustomAnimationEntry entry = this.resolveEntryForKey(CustomAnimationResolver.findEntries(stack, type), keyCode);
      CustomAnimationResolver.ClipLookup lookup = CustomAnimationResolver.resolveNamedOrTypeFallback(stack, type, entry, client, hand);
      return lookup.clip() == null
        ? new TriggerableStateMachine.ClipSelection(null, null, null)
        : new TriggerableStateMachine.ClipSelection(lookup.clip(), hand, entry);
    }
  }

  private PunchyTuningConfig.CustomAnimationEntry resolveEntryForKey(List<PunchyTuningConfig.CustomAnimationEntry> entries, int keyCode) {
    if (entries != null && !entries.isEmpty()) {
      if (keyCode >= 0) {
        for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
          if (entry != null && TriggerableKeyResolver.matches(entry.key, keyCode)) {
            return entry;
          }
        }

        return null;
      } else {
        for (PunchyTuningConfig.CustomAnimationEntry entryx : entries) {
          if (entryx != null && (entryx.key == null || entryx.key.isBlank())) {
            return entryx;
          }
        }

        return entries.get(0);
      }
    } else {
      return null;
    }
  }

  private TriggerableActionTracker.Trigger pollKeyTrigger(MinecraftClient client) {
    if (client != null && client.player != null && client.currentScreen == null) {
      Window window = client.getWindow();
      if (window == null) {
        return null;
      } else {
        List<PunchyTuningConfig.CustomAnimationEntry> mainEntries = CustomAnimationResolver.findEntries(client.player.getMainHandStack(), "triggerable");
        List<PunchyTuningConfig.CustomAnimationEntry> offEntries = CustomAnimationResolver.findEntries(client.player.getOffHandStack(), "triggerable");
        if (mainEntries.isEmpty() && offEntries.isEmpty()) {
          LAST_KEY_STATE.clear();
          return null;
        } else {
          List<TriggerableStateMachine.KeyCandidate> candidates = new ArrayList<>();
          this.addCandidates(candidates, mainEntries, Hand.MAIN_HAND);
          this.addCandidates(candidates, offEntries, Hand.OFF_HAND);
          if (candidates.isEmpty()) {
            LAST_KEY_STATE.clear();
            return null;
          } else {
            Set<Integer> activeCodes = new HashSet<>();
            TriggerableStateMachine.KeyCandidate fired = null;

            for (TriggerableStateMachine.KeyCandidate candidate : candidates) {
              int code = candidate.keyCode;
              activeCodes.add(code);
              boolean down = InputUtil.isKeyPressed(window.getHandle(), code);
              boolean wasDown = LAST_KEY_STATE.getOrDefault(code, false);
              if (down && !wasDown && fired == null) {
                fired = candidate;
              }

              LAST_KEY_STATE.put(code, down);
            }

            LAST_KEY_STATE.keySet().removeIf(codex -> !activeCodes.contains(codex));
            return fired == null ? null : new TriggerableActionTracker.Trigger(fired.hand, fired.keyCode);
          }
        }
      }
    } else {
      return null;
    }
  }

  private void addCandidates(List<TriggerableStateMachine.KeyCandidate> out, List<PunchyTuningConfig.CustomAnimationEntry> entries, Hand hand) {
    if (entries != null && !entries.isEmpty()) {
      for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
        if (entry != null) {
          int keyCode = TriggerableKeyResolver.resolveKeyCode(entry.key);
          if (keyCode >= 0) {
            out.add(new TriggerableStateMachine.KeyCandidate(hand, keyCode));
          }
        }
      }
    }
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
      return false;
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

  private record ClipSelection(AnimationClip clip, Hand hand, PunchyTuningConfig.CustomAnimationEntry entry) {
  }

  private record KeyCandidate(Hand hand, int keyCode) {
  }
}
