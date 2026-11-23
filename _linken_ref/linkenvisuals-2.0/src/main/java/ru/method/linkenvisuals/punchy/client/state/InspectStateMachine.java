package ru.method.linkenvisuals.punchy.client.state;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import ru.method.linkenvisuals.punchy.client.animation.ItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public class InspectStateMachine {
  public InspectStateMachine() {
  }

  public void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      if (!HandEquipStateMachine.isEquipInProgress()) {
        if (InspectActionTracker.consume()) {
          ItemAnimationManager.forceTypeOnce(Hand.MAIN_HAND, "inspect");
          InspectStateMachine.ClipSelection selection = this.resolveCustomClip(client, "inspect");
          if (selection.clip != null) {
            this.playClip(client, selection);
          }
        }
      }
    }
  }

  private void playClip(MinecraftClient client, InspectStateMachine.ClipSelection selection) {
    AnimationClip clip = selection.clip;
    if (clip != null) {
      CustomAnimationResolver.applyLoopSpeed(selection.entry);
      Arm arm = selection.hand == null ? null : PunchyAnimationManager.getUseArm(client, selection.hand);
      if (PunchyAnimationManager.isDualHandedActive(client, clip, 0.0F)) {
        arm = null;
      }

      PunchyAnimationManager.setSourceHand(client, selection.hand == null ? Hand.MAIN_HAND : selection.hand);
      PunchyAnimationManager.POSE_HANDLER.setActiveArm(arm);
      PunchyAnimationManager.POSE_HANDLER.setLooping(false);
      float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(clip);
      PunchyAnimationManager.POSE_HANDLER.play(clip, speedMultiplier, false);
    }
  }

  private InspectStateMachine.ClipSelection resolveCustomClip(MinecraftClient client, String type) {
    if (client != null && client.player != null) {
      ItemStack main = client.player.getMainHandStack();
      InspectStateMachine.ClipSelection selection = this.resolveFromStack(client, main, Hand.MAIN_HAND, type);
      if (selection.clip != null) {
        return selection;
      } else {
        ItemStack off = client.player.getOffHandStack();
        return this.resolveFromStack(client, off, Hand.OFF_HAND, type);
      }
    } else {
      return new InspectStateMachine.ClipSelection(null, null, null);
    }
  }

  private InspectStateMachine.ClipSelection resolveFromStack(MinecraftClient client, ItemStack stack, Hand hand, String type) {
    if (stack == null) {
      return new InspectStateMachine.ClipSelection(null, null, null);
    } else if (PunchyConfig.isItemBlacklisted(stack)) {
      return new InspectStateMachine.ClipSelection(null, null, null);
    } else {
      PunchyTuningConfig.CustomAnimationEntry entry = CustomAnimationResolver.findEntry(stack, type);
      CustomAnimationResolver.ClipLookup lookup = CustomAnimationResolver.resolveNamedOrTypeFallback(stack, type, entry, client, hand);
      return lookup.clip() == null
        ? new InspectStateMachine.ClipSelection(null, null, null)
        : new InspectStateMachine.ClipSelection(lookup.clip(), hand, entry);
    }
  }

  private record ClipSelection(AnimationClip clip, Hand hand, PunchyTuningConfig.CustomAnimationEntry entry) {
  }
}
