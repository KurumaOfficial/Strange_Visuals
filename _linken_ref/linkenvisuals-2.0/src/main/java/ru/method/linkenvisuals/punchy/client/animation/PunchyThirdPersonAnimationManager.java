package ru.method.linkenvisuals.punchy.client.animation;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Arm;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.animation.io.PunchyThirdPersonAnimationLoader;

public class PunchyThirdPersonAnimationManager {
  public static final PoseHandler POSE_HANDLER = new PoseHandler();
  private static final Map<String, AnimationClip> ALL_CLIPS = new HashMap<>();
  private static String lastSourceClip;
  private static String manualClipName;

  public PunchyThirdPersonAnimationManager() {
  }

  public static void loadAnimations(ResourceManager manager) {
    ALL_CLIPS.clear();
    POSE_HANDLER.stopImmediateWithBlendOut();
    ALL_CLIPS.putAll(PunchyThirdPersonAnimationLoader.loadAll(manager));
  }

  public static AnimationClip resolveClip(String name) {
    return name != null && !name.isBlank() ? ALL_CLIPS.get(name.trim()) : null;
  }

  public static void tick(MinecraftClient client) {
    if (client != null) {
      if (!isManualPlaying()) {
        syncWithFirstPerson(client);
      }

      POSE_HANDLER.tick(0.05F, PunchyAnimationManager.ANIMATION_SPEED);
      if (manualClipName != null && !isManualPlaying()) {
        manualClipName = null;
      }
    }
  }

  private static void syncWithFirstPerson(MinecraftClient client) {
    if (client != null) {
      AnimationClip source = PunchyAnimationManager.POSE_HANDLER.getCurrentClip();
      boolean playing = PunchyAnimationManager.POSE_HANDLER.isPlaying();
      if (playing && source != null) {
        String sourceName = source.getName();
        AnimationClip target = resolveClip(sourceName);
        if (target == null) {
          if (POSE_HANDLER.isPlaying()) {
            POSE_HANDLER.stopImmediateWithBlendOut();
          }

          lastSourceClip = null;
        } else {
          if (lastSourceClip == null || !lastSourceClip.equals(sourceName) || POSE_HANDLER.getCurrentClip() != target || !POSE_HANDLER.isPlaying()) {
            Arm arm = PunchyAnimationManager.POSE_HANDLER.getActiveArm();
            POSE_HANDLER.setActiveArm(arm);
            POSE_HANDLER.setLooping(PunchyAnimationManager.POSE_HANDLER.isForceLooping());
            float speedMultiplier = PunchyAnimationManager.clipSpeedMultiplier(source);
            boolean hold = target.isHoldOnLastFrame();
            POSE_HANDLER.play(target, speedMultiplier, true, hold);
            lastSourceClip = sourceName;
          }
        }
      } else {
        if (POSE_HANDLER.isPlaying()) {
          POSE_HANDLER.stopImmediateWithBlendOut();
        }

        lastSourceClip = null;
      }
    }
  }

  public static void playManual(String name) {
    AnimationClip target = resolveClip(name);
    if (target != null) {
      manualClipName = target.getName();
      POSE_HANDLER.setActiveArm(null);
      POSE_HANDLER.setLooping(target.isLoop());
      POSE_HANDLER.play(target, 1.0F, true, target.isHoldOnLastFrame());
    }
  }

  private static boolean isManualPlaying() {
    if (manualClipName == null) {
      return false;
    } else {
      AnimationClip current = POSE_HANDLER.getCurrentClip();
      return POSE_HANDLER.isPlaying() && current != null && manualClipName.equals(current.getName());
    }
  }
}
