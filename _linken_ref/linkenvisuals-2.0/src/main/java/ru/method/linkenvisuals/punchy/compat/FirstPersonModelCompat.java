package ru.method.linkenvisuals.punchy.compat;

import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Hand;
import ru.method.linkenvisuals.punchy.client.animation.ItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.PoseHandler;
import ru.method.linkenvisuals.punchy.client.animation.PunchyAnimationManager;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.render.PunchyArmRenderer;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.platform.Services;

public final class FirstPersonModelCompat {
  private static final String MOD_ID = "firstperson";
  private static final String FPM_API_CLASS = "dev.tr7zw.firstperson.api.FirstPersonAPI";
  private static final String FPM_ACTIVATION_HANDLER = "dev.tr7zw.firstperson.api.ActivationHandler";
  private static boolean available;
  private static boolean checked;
  private static boolean active;
  private static boolean hidden;
  private static int transitionTicks;
  private static boolean pendingHide;
  private static boolean pendingShow;
  private static FirstPersonModelCompat.State state = FirstPersonModelCompat.State.VISIBLE;
  private static boolean fpmLookupDone;
  private static Method fpmIsRenderingPlayer;
  private static boolean activationRegistered;
  private static boolean bodyRenderActive;

  private FirstPersonModelCompat() {
  }

  public static boolean isAvailable() {
    if (!checked) {
      checked = true;
      available = Services.PLATFORM != null && Services.PLATFORM.isModLoaded("firstperson");
    }

    return available;
  }

  public static void tick(MinecraftClient client) {
    if (client != null && client.player != null) {
      boolean activeNow = isAvailable() && client.options.getPerspective().isFirstPerson();
      if (!activeNow) {
        deactivate();
      } else {
        ensureActivationHandlerRegistered();
        active = true;
        if (!PunchyConfig.isFirstPersonModelHideEnabled()) {
          pendingHide = false;
          pendingShow = false;
          hidden = false;
          transitionTicks = 0;
          state = FirstPersonModelCompat.State.VISIBLE;
          bodyRenderActive = false;
          PunchyArmRenderer.setFirstPersonHidden(false);
        } else if (PunchyConfig.isFirstPersonModelHideNever()) {
          pendingHide = false;
          pendingShow = false;
          hidden = false;
          transitionTicks = 0;
          state = FirstPersonModelCompat.State.VISIBLE;
          bodyRenderActive = true;
          PunchyArmRenderer.setFirstPersonHidden(false);
        } else {
          float pitch = client.player.getPitch();
          float hidePitch = PunchyConfig.getFirstPersonModelHidePitch();
          boolean wantsHide = pitch > hidePitch;
          if (wantsHide) {
            pendingHide = true;
            pendingShow = false;
            if ((state == FirstPersonModelCompat.State.VISIBLE || state == FirstPersonModelCompat.State.SHOWING) && beginHide(client)) {
              pendingHide = false;
            }
          } else {
            pendingShow = true;
            pendingHide = false;
            if ((state == FirstPersonModelCompat.State.HIDDEN || state == FirstPersonModelCompat.State.HIDING) && beginShow(client)) {
              pendingShow = false;
            }
          }

          advanceTransitions();
          PunchyArmRenderer.setFirstPersonHidden(hidden);
        }
      }
    } else {
      deactivate();
    }
  }

  public static boolean shouldHideHands() {
    return hidden && active;
  }

  public static boolean shouldApplyThirdPersonAnimations(MinecraftClient client) {
    if (client == null || client.player == null || client.options == null) {
      return false;
    } else {
      return isAvailable() && client.options.getPerspective().isFirstPerson()
        ? state == FirstPersonModelCompat.State.HIDDEN || state == FirstPersonModelCompat.State.HIDING
        : false;
    }
  }

  public static boolean isRenderingPlayer() {
    if (!isAvailable()) {
      return false;
    } else {
      if (!fpmLookupDone) {
        fpmLookupDone = true;

        try {
          Class<?> api = Class.forName("dev.tr7zw.firstperson.api.FirstPersonAPI");
          fpmIsRenderingPlayer = api.getMethod("isRenderingPlayer");
        } catch (Throwable var1) {
          fpmIsRenderingPlayer = null;
        }
      }

      if (fpmIsRenderingPlayer == null) {
        return false;
      } else {
        try {
          Object value = fpmIsRenderingPlayer.invoke(null);
          return value instanceof Boolean && (Boolean)value;
        } catch (Throwable var2) {
          return false;
        }
      }
    }
  }

  private static void ensureActivationHandlerRegistered() {
    if (!activationRegistered && isAvailable()) {
      try {
        Class<?> api = Class.forName("dev.tr7zw.firstperson.api.FirstPersonAPI");
        Class<?> activationHandler = Class.forName("dev.tr7zw.firstperson.api.ActivationHandler");
        Object handler = Proxy.newProxyInstance(
          FirstPersonModelCompat.class.getClassLoader(),
          new Class[]{activationHandler},
          (proxy, method, args) -> "preventFirstperson".equals(method.getName()) ? !shouldAllowBodyRender(MinecraftClient.getInstance()) : null
        );
        api.getMethod("registerPlayerHandler", Object.class).invoke(null, handler);
        activationRegistered = true;
      } catch (Throwable var3) {
        activationRegistered = false;
      }
    }
  }

  private static boolean shouldAllowBodyRender(MinecraftClient client) {
    if (client == null || client.player == null) {
      return false;
    } else if (!PunchyConfig.isFirstPersonModelHideEnabled()) {
      bodyRenderActive = false;
      return false;
    } else if (PunchyConfig.isFirstPersonModelHideNever()) {
      bodyRenderActive = true;
      return true;
    } else {
      float pitch = client.player.getPitch();
      float hidePitch = PunchyConfig.getFirstPersonModelHidePitch();
      boolean wantsBody = pitch > hidePitch;
      bodyRenderActive = wantsBody;
      return wantsBody;
    }
  }

  private static void deactivate() {
    if (active && state != FirstPersonModelCompat.State.VISIBLE) {
      ItemAnimationManager.forceTypeOnce(Hand.MAIN_HAND, "hand_in");
      ItemAnimationManager.forceTypeOnce(Hand.OFF_HAND, "hand_in");
    }

    active = false;
    hidden = false;
    transitionTicks = 0;
    pendingHide = false;
    pendingShow = false;
    bodyRenderActive = false;
    state = FirstPersonModelCompat.State.VISIBLE;
    PunchyArmRenderer.setFirstPersonHidden(false);
  }

  private static boolean beginHide(MinecraftClient client) {
    hidden = true;
    state = FirstPersonModelCompat.State.HIDDEN;
    transitionTicks = 0;
    return true;
  }

  private static boolean beginShow(MinecraftClient client) {
    if (!canPlayEquipClip()) {
      hidden = false;
      state = FirstPersonModelCompat.State.VISIBLE;
      transitionTicks = 0;
      return true;
    } else {
      ItemAnimationManager.forceTypeOnce(Hand.MAIN_HAND, "hand_in");
      ItemAnimationManager.forceTypeOnce(Hand.OFF_HAND, "hand_in");
      playEquipClip(client, "hand_in");
      state = FirstPersonModelCompat.State.SHOWING;
      transitionTicks = 0;
      hidden = false;
      return true;
    }
  }

  private static void advanceTransitions() {
    if (state == FirstPersonModelCompat.State.SHOWING) {
      transitionTicks++;
      if (isPoseClipPlaying("hand_in")) {
        return;
      }

      if (transitionTicks <= 2) {
        return;
      }

      if (transitionTicks > 30 || !isPoseClipPlaying("hand_in")) {
        hidden = false;
        state = FirstPersonModelCompat.State.VISIBLE;
        transitionTicks = 0;
      }
    }

    if (state == FirstPersonModelCompat.State.VISIBLE && pendingHide) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (beginHide(client)) {
        pendingHide = false;
      }
    } else if (state == FirstPersonModelCompat.State.HIDDEN && pendingShow) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (beginShow(client)) {
        pendingShow = false;
      }
    }
  }

  private static boolean canPlayEquipClip() {
    PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
    if (handler != null && handler.isPlaying()) {
      AnimationClip current = handler.getCurrentClip();
      return current == null ? true : PunchyAnimationManager.isClipNamed(current, "hand_in") || PunchyAnimationManager.isClipNamed(current, "hand_out");
    } else {
      return true;
    }
  }

  private static void playEquipClip(MinecraftClient client, String name) {
    if (client != null && name != null && !name.isBlank()) {
      AnimationClip clip = PunchyAnimationManager.resolveHandedClip(name, client, Hand.MAIN_HAND);
      if (clip == null) {
        clip = "hand_in".equals(name) ? PunchyAnimationManager.HAND_IN_CLIP : PunchyAnimationManager.HAND_OUT_CLIP;
      }

      if (clip != null) {
        PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
        handler.setActiveArm(null);
        handler.setLooping(false);
        float speed = PunchyAnimationManager.clipSpeedMultiplier(clip);
        handler.play(clip, speed, true, false);
      }
    }
  }

  private static boolean isPoseClipPlaying(String name) {
    PoseHandler handler = PunchyAnimationManager.POSE_HANDLER;
    if (handler != null && handler.isPlaying()) {
      AnimationClip clip = handler.getCurrentClip();
      return PunchyAnimationManager.isClipNamed(clip, name);
    } else {
      return false;
    }
  }

  private static enum State {
    VISIBLE,
    HIDING,
    HIDDEN,
    SHOWING;

    private State() {
    }
  }
}
