package ru.method.linkenvisuals.punchy.client.animation;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.function.BiFunction;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.method.linkenvisuals.punchy.client.access.TransformablePart;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.animation.data.BoneTrack;
import ru.method.linkenvisuals.punchy.client.animation.data.Keyframe;
import ru.method.linkenvisuals.punchy.client.render.ToolKindResolver;
import ru.method.linkenvisuals.punchy.client.render.ToolTuning;
import ru.method.linkenvisuals.punchy.client.renderer.layer.VanillaFirstPersonItemLayer;
import ru.method.linkenvisuals.punchy.client.state.MovementStateMachine;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public class PoseHandler {
  private static final Logger LOGGER = LoggerFactory.getLogger("Punchy/PoseHandler");
  private static final boolean DEBUG_COMPAT_IDLE = false;
  private static final float BLEND_OUT_SECONDS = 0.28F;
  private static final float BLEND_IN_SECONDS = 0.2F;
  private static final float BLEND_OUT_SLOW = 1.8F;
  private static final float BLEND_IN_SLOW = 1.0F;
  private static final float ANIM_POS_X_OFFSET = 0.0F;
  private static final float ANIM_POS_Z_OFFSET = 0.0F;
  private static final String ANIM_SPEED_PREFIX = "anim_speed_";
  private static final Pattern ANIM_SPEED_VALUE_PATTERN = Pattern.compile("^[-+]?\\d+(?:[\\.,]\\d+)?");
  private static final float MIN_TIMELINE_SPEED = 0.5F;
  private static final float MAX_TIMELINE_SPEED = 5.5F;
  private static final float DEFAULT_LOOP_SPEED_MAX = 2.0F;
  private static final float DEFAULT_LOOP_SPEED_RAMP = 0.6F;
  private static final float LOOP_SPEED_MAX_LIMIT = 1.0F;
  private static final float LOOP_SPEED_RAMP_LIMIT = 1.0F;
  private static final float ARM_TUNING_SUPPRESS_IN_SECONDS = 0.18F;
  private static final float ARM_TUNING_SUPPRESS_OUT_SECONDS = 0.48F;
  private static final float REBASE_RETURN_SPEED_MULTIPLIER = 1.7F;
  private static final String HIDE_OFFHAND_IF_EMPTY_EFFECT = "hide_offhand_if_empty";
  private static final String SHOW_OFFHAND_IF_EMPTY_EFFECT = "show_offhand_if_empty";
  private static final String START_WITH_OFFHAND_EFFECT = "start_here_if_off_hand_item";
  private static final String START_WITH_OFFHAND_EFFECT_ALIAS = "start_if_offhand_item";
  private static final String STOP_WITH_OFFHAND_EFFECT = "stop_if_offhand_item";
  private AnimationClip currentClip;
  private float currentTime;
  private float prevTime;
  private float expressionTime;
  private float prevExpressionTime;
  private boolean isPlaying;
  private float blendRemaining;
  private float prevBlendRemaining;
  private float blendInRemaining;
  private float prevBlendInRemaining;
  private final Map<String, PoseHandler.Sample> blendFrom = new HashMap<>();
  private final Map<String, PoseHandler.Sample> blendInFrom = new HashMap<>();
  private final Map<String, PoseHandler.Sample> rebaseFrom = new HashMap<>();
  private final Map<String, PoseHandler.Sample> rebaseOrigin = new HashMap<>();
  private boolean rebaseActive;
  private boolean rebaseReturnToOrigin;
  private float rebaseStartTime;
  private float rebaseReturnSpeedMultiplier = 1.7F;
  private Float nextRebaseReturnSpeedMultiplier;
  private Arm nextRebaseSourceArm;
  private boolean nextRebaseUseBothArms;
  private boolean blendInFromActive;
  private boolean blendInDynamic;
  private AnimationClip blendInClip;
  private float blendInTime;
  private float blendInPrevTime;
  private float blendInSpeedMultiplier = 1.0F;
  private Arm activeArm;
  private Arm clipArm;
  private boolean clipArmFilter;
  private Arm blendArm;
  private boolean blendArmFilter;
  private float blendOutDuration = 0.28F;
  private float blendInDuration = 0.2F;
  private float blendOutSlow = 1.8F;
  private PoseHandler.BlendInEasing blendInEasing = PoseHandler.BlendInEasing.BACK;
  private Float nextBlendInDuration;
  private Float nextBlendOutDuration;
  private Float nextBlendOutSlow;
  private PoseHandler.BlendInEasing nextBlendInEasing;
  private boolean stopAfterCurrent;
  private boolean forceLoop;
  private float speedMultiplier = 1.0F;
  private float timelineSpeedScale = 1.0F;
  private boolean preBlendInActive;
  private boolean holdOnLastFrame;
  private boolean holdReleasePending;
  private boolean hasLooped;
  private boolean skipClearOnStop;
  private Arm pendingClearArm;
  private int pendingClearArmTick = -1;
  private Arm pendingSkipArm;
  private int pendingSkipArmTick = -1;
  private Arm forcedSkipArm;
  private Arm nextForcedSkipArm;
  private boolean nextForcedSkipArmSet;
  private float leftArmBlendRemaining;
  private float leftArmBlendPrevRemaining;
  private float rightArmBlendRemaining;
  private float rightArmBlendPrevRemaining;
  private int tickCounter;
  private boolean frozen;
  private boolean swapTranslationYZ;
  private boolean javaBlock;
  private boolean mirrorX;
  private float loopSpeedBoost = 1.0F;
  private float loopSpeedMax = 2.0F;
  private float loopSpeedRamp = 0.6F;
  private boolean ignoreDualHanded;
  private boolean paused;
  private Arm pendingOverlapSourceArm;
  private AnimationClip overlapClip;
  private float overlapTime;
  private float overlapPrevTime;
  private float overlapSpeedMultiplier = 1.0F;
  private float overlapBlendRemaining;
  private float overlapPrevBlendRemaining;
  private Arm overlapArm;
  private boolean overlapPaused;
  private boolean overlapCompatIdle;
  private final Map<String, PoseHandler.Sample> overlapBlendFrom = new HashMap<>();
  private float overlapBlendInRemaining;
  private float overlapPrevBlendInRemaining;
  private float overlapBlendInDuration = 0.2F;
  private float armTuningSuppressAlpha;
  private float prevArmTuningSuppressAlpha;
  private boolean latchedKeepTriggerArmTuning;
  private PunchyTuningConfig.CustomFlags overlapCustomFlags;
  private Arm latchedTriggerArm;
  private String lastCompatIdleSnapshot = "";

  public PoseHandler() {
  }

  public PunchyTuningConfig.CustomFlags getOverlapCustomFlags() {
    return this.overlapCustomFlags;
  }

  public void setSecondaryClipAtTimeWithFlags(AnimationClip clip, Arm arm, float speedMultiplier, float startTime, PunchyTuningConfig.CustomFlags flags) {
    this.setSecondaryClipAtTime(clip, arm, speedMultiplier, startTime);
    this.overlapCustomFlags = flags;
  }

  public void setSecondaryClipAtTimeWithBlendFromCurrentAndFlags(
    AnimationClip clip, Arm arm, float speedMultiplier, float startTime, boolean armPoseOnlyBlend, float blendInDuration, PunchyTuningConfig.CustomFlags flags
  ) {
    this.setSecondaryClipAtTimeWithBlendFromCurrent(clip, arm, speedMultiplier, startTime, armPoseOnlyBlend, blendInDuration);
    this.overlapCustomFlags = flags;
  }

  public void play(AnimationClip clip) {
    this.play(clip, 1.0F);
  }

  public void play(AnimationClip clip, float speedMultiplier) {
    this.play(clip, speedMultiplier, false);
  }

  public void play(AnimationClip clip, float speedMultiplier, boolean skipBlendIn) {
    this.play(clip, speedMultiplier, skipBlendIn, false);
  }

  public void play(AnimationClip clip, float speedMultiplier, boolean skipBlendIn, boolean holdOnLastFrame) {
    this.playInternal(clip, speedMultiplier, skipBlendIn, holdOnLastFrame, false);
  }

  public void playAtTime(AnimationClip clip, float speedMultiplier, boolean skipBlendIn, boolean holdOnLastFrame, float startTime) {
    this.playInternal(clip, speedMultiplier, skipBlendIn, holdOnLastFrame, false);
    if (clip != null) {
      float length = clip.getLength();
      float time;
      if (length > 0.0F) {
        if (clip.isLoop()) {
          time = startTime % length;
          if (time < 0.0F) {
            time += length;
          }
        } else {
          time = MathHelper.clamp(startTime, 0.0F, length);
        }
      } else {
        time = 0.0F;
      }

      this.currentTime = time;
      this.prevTime = time;
      this.expressionTime = startTime;
      this.prevExpressionTime = startTime;
      this.preBlendInActive = false;
    }
  }

  public void playAtTimeWithBlendFromCurrent(AnimationClip clip, float speedMultiplier, boolean holdOnLastFrame, float startTime) {
    this.playWithBlendFromCurrentDynamic(clip, speedMultiplier, holdOnLastFrame);
    if (clip != null) {
      float length = clip.getLength();
      float time;
      if (length > 0.0F) {
        if (clip.isLoop()) {
          time = startTime % length;
          if (time < 0.0F) {
            time += length;
          }
        } else {
          time = MathHelper.clamp(startTime, 0.0F, length);
        }
      } else {
        time = 0.0F;
      }

      this.currentTime = time;
      this.prevTime = time;
      this.expressionTime = startTime;
      this.prevExpressionTime = startTime;
      this.preBlendInActive = false;
    }
  }

  public void playAtTimeRebasedFromCurrent(AnimationClip clip, float speedMultiplier, boolean holdOnLastFrame, float startTime) {
    this.playAtTimeRebasedFromCurrentInternal(clip, speedMultiplier, holdOnLastFrame, startTime, false);
  }

  public void playAtTimeRebasedFromCurrentReturnToOrigin(AnimationClip clip, float speedMultiplier, boolean holdOnLastFrame, float startTime) {
    this.playAtTimeRebasedFromCurrentInternal(clip, speedMultiplier, holdOnLastFrame, startTime, true);
  }

  public void playAtTimeRebasedFromHandlerReturnToOrigin(
    PoseHandler sourceHandler, AnimationClip clip, float speedMultiplier, boolean holdOnLastFrame, float startTime
  ) {
    if (sourceHandler != null && sourceHandler != this) {
      AnimationClip previousClip = sourceHandler.currentClip;
      Map<String, PoseHandler.Sample> previousRebaseFrom = new HashMap<>(sourceHandler.rebaseFrom);
      Map<String, PoseHandler.Sample> previousRebaseOrigin = new HashMap<>(sourceHandler.rebaseOrigin);
      boolean previousRebaseActive = sourceHandler.rebaseActive;
      boolean previousRebaseReturnToOrigin = sourceHandler.rebaseReturnToOrigin;
      float previousRebaseStartTime = sourceHandler.rebaseStartTime;
      float previousRebaseReturnSpeedMultiplier = sourceHandler.rebaseReturnSpeedMultiplier;
      Arm previousArm = sourceHandler.clipArmFilter ? sourceHandler.clipArm : sourceHandler.activeArm;
      float previousTime = sourceHandler.currentTime;
      float previousExpressionTime = sourceHandler.expressionTime;
      boolean previousActive = previousClip != null && (sourceHandler.isPlaying || sourceHandler.blendRemaining > 0.0F);
      this.playAtTime(clip, speedMultiplier, true, holdOnLastFrame, startTime);
      this.rebaseFrom.clear();
      this.rebaseOrigin.clear();
      this.rebaseActive = false;
      this.rebaseReturnToOrigin = false;
      this.rebaseStartTime = startTime;
      this.rebaseReturnSpeedMultiplier = this.nextRebaseReturnSpeedMultiplier != null ? Math.max(0.01F, this.nextRebaseReturnSpeedMultiplier) : 1.7F;
      this.nextRebaseReturnSpeedMultiplier = null;
      if (previousActive && clip != null) {
        for (Entry<String, BoneTrack> entry : clip.getTracks().entrySet()) {
          String boneName = entry.getKey();
          BoneTrack targetTrack = entry.getValue();
          if (targetTrack != null) {
            Arm boneArm = this.resolveBoneArm(boneName);
            if (previousArm == null || boneArm == null || boneArm == previousArm) {
              PoseHandler.Sample from = sourceHandler.sampleVisibleSourceForRebase(
                boneName,
                boneArm,
                previousClip,
                previousTime,
                previousExpressionTime,
                previousRebaseFrom,
                previousRebaseOrigin,
                previousRebaseActive,
                previousRebaseReturnToOrigin,
                previousRebaseStartTime,
                previousRebaseReturnSpeedMultiplier
              );
              PoseHandler.Sample origin = this.sampleTrack(targetTrack, startTime, startTime, clip);
              this.rebaseFrom.put(boneName, from);
              this.rebaseOrigin.put(boneName, origin);
            }
          }
        }

        this.rebaseActive = !this.rebaseFrom.isEmpty();
        this.rebaseReturnToOrigin = this.rebaseActive;
      }
    } else {
      this.playAtTimeRebasedFromCurrentReturnToOrigin(clip, speedMultiplier, holdOnLastFrame, startTime);
    }
  }

  private void playAtTimeRebasedFromCurrentInternal(AnimationClip clip, float speedMultiplier, boolean holdOnLastFrame, float startTime, boolean returnToOrigin) {
    AnimationClip previousClip = this.currentClip;
    Map<String, PoseHandler.Sample> previousRebaseFrom = new HashMap<>(this.rebaseFrom);
    Map<String, PoseHandler.Sample> previousRebaseOrigin = new HashMap<>(this.rebaseOrigin);
    boolean previousRebaseActive = this.rebaseActive;
    boolean previousRebaseReturnToOrigin = this.rebaseReturnToOrigin;
    float previousRebaseStartTime = this.rebaseStartTime;
    float previousRebaseReturnSpeedMultiplier = this.rebaseReturnSpeedMultiplier;
    Arm previousArm = this.nextRebaseSourceArm;
    boolean forceBothArms = this.nextRebaseUseBothArms;
    this.nextRebaseSourceArm = null;
    this.nextRebaseUseBothArms = false;
    if (forceBothArms) {
      previousArm = null;
    }

    if (previousArm == null) {
      if (previousClip != null) {
        previousArm = this.clipArmFilter ? this.clipArm : this.activeArm;
      } else {
        previousArm = this.activeArm != null ? this.activeArm : (this.clipArmFilter ? this.clipArm : null);
      }

      if (forceBothArms) {
        previousArm = null;
      }
    }

    float previousTime = this.currentTime;
    float previousExpressionTime = this.expressionTime;
    boolean previousActive = previousClip != null && (this.isPlaying || this.blendRemaining > 0.0F);
    if (!previousActive && this.overlapCompatIdle && this.overlapClip != null && this.overlapArm != null) {
      previousClip = this.overlapClip;
      previousArm = this.overlapArm;
      previousTime = this.overlapTime;
      previousExpressionTime = this.overlapTime;
      previousRebaseFrom.clear();
      previousRebaseOrigin.clear();
      previousRebaseActive = false;
      previousRebaseReturnToOrigin = false;
      previousRebaseStartTime = 0.0F;
      previousRebaseReturnSpeedMultiplier = 1.7F;
      previousActive = true;
    }

    this.playAtTime(clip, speedMultiplier, true, holdOnLastFrame, startTime);
    this.rebaseFrom.clear();
    this.rebaseOrigin.clear();
    this.rebaseActive = false;
    this.rebaseReturnToOrigin = false;
    this.rebaseStartTime = startTime;
    this.rebaseReturnSpeedMultiplier = this.nextRebaseReturnSpeedMultiplier != null ? Math.max(0.01F, this.nextRebaseReturnSpeedMultiplier) : 1.7F;
    this.nextRebaseReturnSpeedMultiplier = null;
    if (previousActive && clip != null && previousClip != clip) {
      for (Entry<String, BoneTrack> entry : clip.getTracks().entrySet()) {
        String boneName = entry.getKey();
        BoneTrack targetTrack = entry.getValue();
        if (targetTrack != null) {
          Arm boneArm = this.resolveBoneArm(boneName);
          if (previousArm == null || boneArm == null || boneArm == previousArm) {
            PoseHandler.Sample from = this.sampleVisibleSourceForRebase(
              boneName,
              boneArm,
              previousClip,
              previousTime,
              previousExpressionTime,
              previousRebaseFrom,
              previousRebaseOrigin,
              previousRebaseActive,
              previousRebaseReturnToOrigin,
              previousRebaseStartTime,
              previousRebaseReturnSpeedMultiplier
            );
            PoseHandler.Sample origin = this.sampleTrack(targetTrack, startTime, startTime, clip);
            this.rebaseFrom.put(boneName, from);
            this.rebaseOrigin.put(boneName, origin);
          }
        }
      }

      this.rebaseActive = !this.rebaseFrom.isEmpty();
      this.rebaseReturnToOrigin = this.rebaseActive && returnToOrigin;
    }
  }

  private PoseHandler.Sample sampleVisibleSourceForRebase(
    String boneName,
    Arm boneArm,
    AnimationClip previousClip,
    float previousTime,
    float previousExpressionTime,
    Map<String, PoseHandler.Sample> previousRebaseFrom,
    Map<String, PoseHandler.Sample> previousRebaseOrigin,
    boolean previousRebaseActive,
    boolean previousRebaseReturnToOrigin,
    float previousRebaseStartTime,
    float previousRebaseReturnSpeedMultiplier
  ) {
    if (this.overlapCompatIdle
      && this.overlapClip != null
      && this.overlapArm != null
      && boneArm != null
      && boneArm == this.overlapArm
      && !this.isItemGripOrHeldItemBone(boneName)) {
      BoneTrack overlapTrack = this.overlapClip.getTracks().get(boneName);
      if (overlapTrack != null) {
        return this.sampleTrack(overlapTrack, this.overlapTime, this.overlapTime, this.overlapClip);
      }
    }

    if (previousClip == null) {
      return PoseHandler.Sample.identity();
    } else {
      BoneTrack previousTrack = previousClip.getTracks().get(boneName);
      return previousTrack == null
        ? PoseHandler.Sample.identity()
        : this.samplePreviousVisibleTrack(
          previousTrack,
          boneName,
          previousTime,
          previousExpressionTime,
          previousClip,
          previousRebaseFrom,
          previousRebaseOrigin,
          previousRebaseActive,
          previousRebaseReturnToOrigin,
          previousRebaseStartTime,
          previousRebaseReturnSpeedMultiplier
        );
    }
  }

  private PoseHandler.Sample samplePreviousVisibleTrack(
    BoneTrack track,
    String boneName,
    float time,
    float evalTime,
    AnimationClip clip,
    Map<String, PoseHandler.Sample> capturedRebaseFrom,
    Map<String, PoseHandler.Sample> capturedRebaseOrigin,
    boolean capturedRebaseActive,
    boolean capturedRebaseReturnToOrigin,
    float capturedRebaseStartTime,
    float capturedRebaseReturnSpeedMultiplier
  ) {
    PoseHandler.Sample sample = this.sampleTrack(track, time, evalTime, clip);
    if (!capturedRebaseActive) {
      return sample;
    } else {
      PoseHandler.Sample from = capturedRebaseFrom.get(boneName);
      PoseHandler.Sample origin = capturedRebaseOrigin.get(boneName);
      if (from != null && origin != null) {
        PoseHandler.Sample rebased = this.rebaseSample(from, origin, sample);
        if (capturedRebaseReturnToOrigin && clip != null) {
          float progress = this.resolveCapturedRebaseReturnProgress(clip, evalTime, capturedRebaseStartTime, capturedRebaseReturnSpeedMultiplier);
          if (progress <= 0.0F) {
            return rebased;
          } else {
            return progress >= 1.0F ? sample : this.blendBetweenSamples(rebased, sample, progress);
          }
        } else {
          return rebased;
        }
      } else {
        return sample;
      }
    }
  }

  private float resolveCapturedRebaseReturnProgress(AnimationClip clip, float evalTime, float startTime, float returnSpeedMultiplier) {
    if (clip == null) {
      return 0.0F;
    } else {
      float length = clip.getLength();
      if (length <= 0.0F) {
        return 1.0F;
      } else {
        float start = Math.max(0.0F, Math.min(startTime, length));
        if (evalTime <= start) {
          return 0.0F;
        } else {
          float duration = Math.max(1.0E-4F, length - start);
          float rawProgress = MathHelper.clamp((evalTime - start) / duration * Math.max(0.01F, returnSpeedMultiplier), 0.0F, 1.0F);
          return this.easeOutCubic(rawProgress);
        }
      }
    }
  }

  public void playWithBlendFromCurrentDynamic(AnimationClip clip, float speedMultiplier, boolean holdOnLastFrame) {
    AnimationClip previousClip = this.currentClip;
    float previousTime = this.currentTime;
    float previousPrevTime = this.prevTime;
    float previousSpeedMultiplier = this.speedMultiplier;
    boolean previousPlaying = previousClip != null && (this.isPlaying || this.blendRemaining > 0.0F);
    this.playInternal(clip, speedMultiplier, false, holdOnLastFrame, true);
    this.blendInFrom.clear();
    this.blendInFromActive = false;
    if (previousPlaying && this.currentClip == clip) {
      this.blendInDynamic = true;
      this.blendInClip = previousClip;
      this.blendInTime = previousTime;
      this.blendInPrevTime = previousPrevTime;
      this.blendInSpeedMultiplier = previousSpeedMultiplier;
      if (this.blendInRemaining <= 0.0F) {
        this.blendInDynamic = false;
        this.blendInClip = null;
        this.blendInTime = 0.0F;
        this.blendInPrevTime = 0.0F;
        this.blendInSpeedMultiplier = 1.0F;
      }
    } else {
      this.blendInDynamic = false;
      this.blendInClip = null;
      this.blendInTime = 0.0F;
      this.blendInPrevTime = 0.0F;
      this.blendInSpeedMultiplier = 1.0F;
    }
  }

  public void playWithBlendFromCurrent(AnimationClip clip, float speedMultiplier, boolean holdOnLastFrame) {
    if (this.shouldForceBlendInFromVisibleSource()) {
      this.captureVisibleArmSamplesForBlendIn(this.resolveVisibleSourceArm());
    } else if (this.currentClip != null && (this.isPlaying || this.blendRemaining > 0.0F)) {
      this.blendInFrom.clear();

      for (Entry<String, BoneTrack> entry : this.currentClip.getTracks().entrySet()) {
        PoseHandler.Sample sample = this.sampleTrack(entry.getValue(), this.currentTime, this.currentClip);
        this.blendInFrom.put(entry.getKey(), sample);
      }

      this.blendInFromActive = !this.blendInFrom.isEmpty();
    } else {
      this.blendInFrom.clear();
      this.blendInFromActive = false;
    }

    this.playInternal(clip, speedMultiplier, false, holdOnLastFrame, true);
  }

  private void playInternal(AnimationClip clip, float speedMultiplier, boolean skipBlendIn, boolean holdOnLastFrame, boolean forceBlendIn) {
    if (!PunchyAnimationManager.shouldBlockClip(clip, this.activeArm)) {
      if (!forceBlendIn && this.shouldForceBlendInFromVisibleSource()) {
        this.captureVisibleArmSamplesForBlendIn(this.resolveVisibleSourceArm());
        forceBlendIn = this.blendInFromActive;
      }

      boolean preserveOverlap = false;
      Arm preserveOverlapArm = null;
      if (!preserveOverlap) {
        Arm previousArm = this.pendingOverlapSourceArm != null ? this.pendingOverlapSourceArm : (this.clipArmFilter ? this.clipArm : this.activeArm);
        Arm targetArm = this.activeArm;
        boolean previousDual = this.isPlaying && this.currentClip != null && this.isDualHandedActive(this.currentClip, this.currentTime);
        boolean incomingDual = clip != null && this.isDualHandedActive(clip, 0.0F);
        if (previousDual && !incomingDual && targetArm != null) {
          preserveOverlap = true;
          preserveOverlapArm = targetArm == Arm.LEFT ? Arm.RIGHT : Arm.LEFT;
        }

        if (!preserveOverlap) {
          preserveOverlap = this.isPlaying
            && this.currentClip != null
            && previousArm != null
            && targetArm != null
            && clip != null
            && previousArm != targetArm
            && !this.isDualHandedActive(this.currentClip, this.currentTime);
          if (preserveOverlap) {
            preserveOverlapArm = previousArm;
          }
        }

        if (preserveOverlap && preserveOverlapArm != null) {
          this.preserveOverlapClip(preserveOverlapArm);
        }
      }

      this.pendingOverlapSourceArm = null;
      boolean effectiveSkip = skipBlendIn || !forceBlendIn && (this.isPlaying || this.blendRemaining > 0.0F);
      this.currentClip = clip;
      if (this.nextForcedSkipArmSet) {
        this.forcedSkipArm = this.nextForcedSkipArm;
        this.nextForcedSkipArm = null;
        this.nextForcedSkipArmSet = false;
      } else {
        this.forcedSkipArm = null;
      }

      float initialTime = this.resolveConditionalDualStartTime(clip);
      this.currentTime = initialTime;
      this.prevTime = initialTime;
      this.expressionTime = initialTime;
      this.prevExpressionTime = initialTime;
      this.isPlaying = true;
      this.hasLooped = false;
      this.blendRemaining = 0.0F;
      this.prevBlendRemaining = 0.0F;
      if (this.nextBlendInDuration != null) {
        this.blendInDuration = this.nextBlendInDuration;
        this.nextBlendInDuration = null;
      } else {
        this.blendInDuration = 0.2F;
      }

      if (this.nextBlendInEasing != null) {
        this.blendInEasing = this.nextBlendInEasing;
        this.nextBlendInEasing = null;
      } else {
        this.blendInEasing = PoseHandler.BlendInEasing.BACK;
      }

      this.blendInRemaining = effectiveSkip ? 0.0F : this.blendInDuration;
      this.prevBlendInRemaining = effectiveSkip ? 0.0F : this.blendInDuration;
      this.blendFrom.clear();
      this.blendArm = null;
      this.blendArmFilter = false;
      if (!forceBlendIn) {
        this.blendInFrom.clear();
        this.blendInFromActive = false;
      }

      this.rebaseFrom.clear();
      this.rebaseOrigin.clear();
      this.rebaseActive = false;
      this.rebaseReturnToOrigin = false;
      this.rebaseStartTime = 0.0F;
      this.blendInDynamic = false;
      this.blendInClip = null;
      this.blendInTime = 0.0F;
      this.blendInPrevTime = 0.0F;
      this.blendInSpeedMultiplier = 1.0F;
      this.stopAfterCurrent = false;
      this.forceLoop = false;
      this.speedMultiplier = Math.max(0.01F, speedMultiplier);
      this.preBlendInActive = !effectiveSkip && this.blendInRemaining > 0.0F;
      this.holdOnLastFrame = holdOnLastFrame;
      this.holdReleasePending = false;
      this.paused = false;
      this.clipArm = this.activeArm;
      this.clipArmFilter = this.activeArm != null;
      this.latchCompatKeepTriggerArmState();
      this.clearArmBlend();
      if (clip != null && this.activeArm != null && !this.isDualHandedActive(clip, 0.0F) && !this.isEquipClip(clip)) {
        MovementStateMachine.get().triggerIdleBalance(this.activeArm == Arm.LEFT ? Arm.RIGHT : Arm.LEFT);
      }

      if (clip != null && this.activeArm != null && !this.isEquipClip(clip) && !this.isIdleLikeClip(clip)) {
        MovementStateMachine.get().triggerActionAnimation(this.activeArm);
      }
    }
  }

  public void setActiveArm(Arm arm) {
    if (this.isPlaying
      && this.currentClip != null
      && arm != null
      && this.activeArm != null
      && arm != this.activeArm
      && !this.isDualHandedActive(this.currentClip, this.currentTime)) {
      this.pendingOverlapSourceArm = this.clipArmFilter ? this.clipArm : this.activeArm;
    }

    this.activeArm = arm;
    if (!this.isPlaying) {
      this.clipArm = arm;
      this.clipArmFilter = arm != null;
    }
  }

  public void prepareOverlapBlendOut(Arm newArm, AnimationClip newClip) {
    if (this.isPlaying && this.currentClip != null && newArm != null && newClip != null) {
      if (!this.isDualHandedActive(this.currentClip, this.currentTime)) {
        Arm previousArm = this.clipArmFilter ? this.clipArm : this.activeArm;
        if (previousArm != null && previousArm != newArm) {
          this.pendingOverlapSourceArm = previousArm;
        }
      }
    }
  }

  public void requestClearArm(Arm arm) {
    this.pendingClearArm = arm;
    this.pendingClearArmTick = this.tickCounter;
  }

  public void requestSkipArm(Arm arm) {
    this.pendingSkipArm = arm;
    this.pendingSkipArmTick = this.tickCounter;
  }

  public void clearRequestedArmFilters() {
    this.pendingClearArm = null;
    this.pendingClearArmTick = -1;
    this.pendingSkipArm = null;
    this.pendingSkipArmTick = -1;
    this.forcedSkipArm = null;
  }

  public void setForcedSkipArmForNextPlay(Arm arm) {
    this.nextForcedSkipArm = arm;
    this.nextForcedSkipArmSet = true;
  }

  public void requestBlendInArm(Arm arm) {
    if (arm != null && this.currentClip != null && this.isPlaying) {
      this.setArmBlendRemaining(arm, 0.2F);
      this.setArmBlendPrevRemaining(arm, 0.2F);
    }
  }

  public void setSecondaryClip(AnimationClip clip, Arm arm, float speedMultiplier) {
    this.setSecondaryClipAtTime(clip, arm, speedMultiplier, 0.0F);
  }

  public void setSecondaryClipAtTime(AnimationClip clip, Arm arm, float speedMultiplier, float startTime) {
    if (clip != null && arm != null) {
      this.overlapClip = clip;
      this.overlapArm = arm;
      float clampedStartTime = MathHelper.clamp(startTime, 0.0F, clip.getLength());
      this.overlapTime = clampedStartTime;
      this.overlapPrevTime = clampedStartTime;
      this.overlapSpeedMultiplier = Math.max(0.01F, speedMultiplier);
      this.overlapBlendRemaining = 0.0F;
      this.overlapPrevBlendRemaining = 0.0F;
      this.overlapPaused = false;
      this.overlapCompatIdle = false;
      this.overlapBlendFrom.clear();
      this.overlapBlendInRemaining = 0.0F;
      this.overlapPrevBlendInRemaining = 0.0F;
      this.overlapBlendInDuration = 0.2F;
      this.debugCompatIdle("setSecondary", "clip=" + this.clipName(clip) + " arm=" + arm + " start=" + clampedStartTime + " compat=" + this.overlapCompatIdle);
    } else {
      this.clearSecondaryClip();
    }
  }

  public void setSecondaryClipAtTimeWithBlendFromCurrent(AnimationClip clip, Arm arm, float speedMultiplier, float startTime) {
    this.setSecondaryClipAtTimeWithBlendFromCurrent(clip, arm, speedMultiplier, startTime, false, 0.2F);
  }

  public void setSecondaryClipAtTimeWithBlendFromCurrent(AnimationClip clip, Arm arm, float speedMultiplier, float startTime, boolean armPoseOnlyBlend) {
    this.setSecondaryClipAtTimeWithBlendFromCurrent(clip, arm, speedMultiplier, startTime, armPoseOnlyBlend, 0.2F);
  }

  public void setSecondaryClipAtTimeWithBlendFromCurrent(
    AnimationClip clip, Arm arm, float speedMultiplier, float startTime, boolean armPoseOnlyBlend, float blendInDuration
  ) {
    this.setSecondaryClipAtTime(clip, arm, speedMultiplier, startTime);
    if (clip != null && arm != null) {
      this.captureVisibleSamplesForTargetClip(this.overlapBlendFrom, arm, clip, armPoseOnlyBlend);
      if (!this.overlapBlendFrom.isEmpty()) {
        float duration = Math.max(1.0E-4F, blendInDuration);
        this.overlapBlendInDuration = duration;
        this.overlapBlendInRemaining = duration;
        this.overlapPrevBlendInRemaining = duration;
      } else {
        this.overlapBlendInDuration = 0.2F;
      }

      this.debugCompatIdle(
        "setSecondaryBlendFromCurrent",
        "clip=" + this.clipName(clip) + " arm=" + arm + " armOnly=" + armPoseOnlyBlend + " blendFromSize=" + this.overlapBlendFrom.size()
      );
    }
  }

  public void clearSecondaryClipWithBlendOut() {
    if (this.overlapClip != null && this.overlapArm != null) {
      this.overlapPaused = true;
      this.overlapPrevTime = this.overlapTime;
      this.overlapBlendFrom.clear();
      this.overlapBlendInRemaining = 0.0F;
      this.overlapPrevBlendInRemaining = 0.0F;
      this.overlapBlendInDuration = 0.2F;
      this.overlapPrevBlendRemaining = 0.28F;
      this.overlapBlendRemaining = 0.28F;
      this.debugCompatIdle(
        "clearSecondaryBlendOut", "clip=" + this.clipName(this.overlapClip) + " arm=" + this.overlapArm + " compat=" + this.overlapCompatIdle
      );
    } else {
      this.clearSecondaryClip();
    }
  }

  public void setSecondaryPaused(boolean paused) {
    this.overlapPaused = paused;
  }

  public void setSecondaryCompatIdle(boolean compatIdle) {
    this.overlapCompatIdle = compatIdle && this.overlapClip != null && this.overlapArm != null;
    this.debugCompatIdle("setCompatIdle", "clip=" + this.clipName(this.overlapClip) + " arm=" + this.overlapArm + " compat=" + this.overlapCompatIdle);
  }

  public boolean isSecondaryCompatIdle() {
    return this.overlapCompatIdle && this.overlapClip != null && this.overlapArm != null;
  }

  public void clearSecondaryClip() {
    this.debugCompatIdle("clearSecondary", "clip=" + this.clipName(this.overlapClip) + " arm=" + this.overlapArm + " compat=" + this.overlapCompatIdle);
    this.overlapClip = null;
    this.overlapTime = 0.0F;
    this.overlapPrevTime = 0.0F;
    this.overlapSpeedMultiplier = 1.0F;
    this.overlapBlendRemaining = 0.0F;
    this.overlapPrevBlendRemaining = 0.0F;
    this.overlapArm = null;
    this.overlapPaused = false;
    this.overlapCompatIdle = false;
    this.overlapBlendFrom.clear();
    this.overlapBlendInRemaining = 0.0F;
    this.overlapPrevBlendInRemaining = 0.0F;
    this.overlapBlendInDuration = 0.2F;
    this.pendingOverlapSourceArm = null;
    this.latchedKeepTriggerArmTuning = false;
    this.latchedTriggerArm = null;
    this.overlapCustomFlags = null;
  }

  public void setFrozen(boolean frozen) {
    this.frozen = frozen;
    if (frozen) {
      this.currentTime = 0.0F;
      this.prevTime = 0.0F;
      this.expressionTime = 0.0F;
      this.prevExpressionTime = 0.0F;
    }
  }

  public void setPaused(boolean paused) {
    this.paused = paused;
  }

  public boolean isBlendOutActive() {
    return this.blendRemaining > 0.0F;
  }

  public float getBlendOutProgress(float partialTicks) {
    if (this.blendRemaining <= 0.0F) {
      return 1.0F;
    } else {
      float blendRem = MathHelper.lerp(partialTicks, this.prevBlendRemaining, this.blendRemaining);
      float t = 1.0F - blendRem / Math.max(1.0E-4F, this.blendOutDuration);
      return MathHelper.clamp(Easing.easeOutBack(t), 0.0F, 1.0F);
    }
  }

  public void setRebaseSourceArmForNextPlay(Arm arm) {
    this.nextRebaseSourceArm = arm;
  }

  public void setRebaseUseBothArmsForNextPlay(boolean useBothArms) {
    this.nextRebaseUseBothArms = useBothArms;
  }

  public boolean isRebaseReturnToOriginActive() {
    return this.rebaseActive && this.rebaseReturnToOrigin;
  }

  public float getRebaseReturnToOriginProgress(float partialTicks) {
    if (this.rebaseActive && this.rebaseReturnToOrigin && this.currentClip != null) {
      float evalTime = MathHelper.lerp(partialTicks, this.prevExpressionTime, this.expressionTime);
      return this.resolveRebaseReturnProgress(this.currentClip, evalTime);
    } else {
      return 0.0F;
    }
  }

  public void resetImmediate() {
    this.stop();
    this.currentClip = null;
    this.blendRemaining = 0.0F;
    this.prevBlendRemaining = 0.0F;
    this.blendInRemaining = 0.0F;
    this.prevBlendInRemaining = 0.0F;
    this.blendFrom.clear();
    this.blendInFrom.clear();
    this.blendInFromActive = false;
    this.rebaseReturnToOrigin = false;
    this.rebaseStartTime = 0.0F;
    this.blendInDynamic = false;
    this.blendInClip = null;
    this.blendInTime = 0.0F;
    this.blendInPrevTime = 0.0F;
    this.blendInSpeedMultiplier = 1.0F;
    this.overlapClip = null;
    this.overlapTime = 0.0F;
    this.overlapPrevTime = 0.0F;
    this.overlapSpeedMultiplier = 1.0F;
    this.overlapBlendRemaining = 0.0F;
    this.overlapPrevBlendRemaining = 0.0F;
    this.overlapArm = null;
    this.overlapPaused = false;
    this.pendingOverlapSourceArm = null;
  }

  public void setSwapTranslationYZ(boolean swapTranslationYZ) {
    this.swapTranslationYZ = swapTranslationYZ;
  }

  public void setJavaBlock(boolean javaBlock) {
    this.javaBlock = javaBlock;
  }

  public void setMirrorX(boolean mirrorX) {
    this.mirrorX = mirrorX;
  }

  public void setLooping(boolean loop) {
    this.forceLoop = loop;
  }

  public void setSpeedMultiplier(float speedMultiplier) {
    this.speedMultiplier = Math.max(0.01F, speedMultiplier);
  }

  public void setTimelineSpeedScale(float timelineSpeedScale) {
    this.timelineSpeedScale = Math.max(0.01F, timelineSpeedScale);
  }

  public void setIgnoreDualHanded(boolean ignore) {
    this.ignoreDualHanded = ignore;
  }

  public boolean isCurrentDualHandedActive() {
    return this.isPlaying && this.currentClip != null ? this.isDualHandedActive(this.currentTime) : false;
  }

  public void setLoopSpeedParams(Float max, Float ramp) {
    float resolvedMax = max == null ? 2.0F : max;
    float resolvedRamp = ramp == null ? 0.6F : ramp;
    this.loopSpeedMax = MathHelper.clamp(resolvedMax, 1.0F, 1.0F);
    this.loopSpeedRamp = MathHelper.clamp(resolvedRamp, 0.0F, 1.0F);
  }

  public void setBlendInDurationNext(float seconds) {
    this.nextBlendInDuration = Math.max(0.0F, seconds);
  }

  public void setBlendInEasingNext(PoseHandler.BlendInEasing easing) {
    this.nextBlendInEasing = easing == null ? PoseHandler.BlendInEasing.BACK : easing;
  }

  public void setBlendOutDurationNext(float seconds) {
    this.nextBlendOutDuration = Math.max(0.0F, seconds);
  }

  public void setBlendOutSlowNext(float slow) {
    this.nextBlendOutSlow = Math.max(0.01F, slow);
  }

  public void setRebaseReturnSpeedNext(float multiplier) {
    this.nextRebaseReturnSpeedMultiplier = Math.max(0.01F, multiplier);
  }

  public void resetLoopSpeedParams() {
    this.setLoopSpeedParams(null, null);
  }

  public void requestStopAfterCurrent() {
    this.stopAfterCurrent = true;
    this.forceLoop = false;
  }

  public boolean isLooping(AnimationClip clip) {
    return this.isPlaying && this.currentClip == clip;
  }

  public boolean isForceLooping() {
    return this.forceLoop;
  }

  public boolean hasLooped() {
    return this.hasLooped;
  }

  public boolean isPlaying() {
    return this.isPlaying;
  }

  public AnimationClip getCurrentClip() {
    return this.currentClip;
  }

  public boolean isCurrentClipOwnedBy(AnimationClip clip, Arm arm) {
    if (clip == null || this.currentClip != clip) {
      return false;
    } else if (arm == null) {
      return true;
    } else {
      Arm ownerArm = this.clipArmFilter ? this.clipArm : this.activeArm;
      return ownerArm == null ? this.isDualHandedActive(this.currentClip, this.currentTime) : ownerArm == arm;
    }
  }

  public float getCurrentTime() {
    return this.currentTime;
  }

  public AnimationClip getSecondaryClip() {
    return this.overlapClip;
  }

  public float getSecondaryTime() {
    return this.overlapTime;
  }

  public Arm getSecondaryArm() {
    return this.overlapArm;
  }

  public float getTuningFactor(float partialTicks, Arm arm) {
    if (this.currentClip == null) {
      return 1.0F;
    } else {
      float renderTime = MathHelper.lerp(partialTicks, this.prevTime, this.currentTime);
      float renderEvalTime = MathHelper.lerp(partialTicks, this.prevExpressionTime, this.expressionTime);
      if (this.preBlendInActive) {
        renderTime = 0.0F;
      }

      boolean useKeyframesV2 = this.currentClip.isEffectActive("use_keyframes_v2", renderTime);
      if (useKeyframesV2) {
        return 0.0F;
      } else {
        boolean disableTuning = this.currentClip.hasEffectAny("disable_tuning")
          && this.isPlaying
          && this.currentClip.isEffectActive("disable_tuning", renderTime);
        if (disableTuning && this.activeArm != null && arm != null && arm != this.activeArm) {
          boolean dualHanded = this.isDualHandedActive(renderTime);
          if (!dualHanded) {
            disableTuning = false;
          }
        }

        if (disableTuning) {
          return 0.0F;
        } else if (this.isPlaying) {
          return 1.0F;
        } else {
          return this.blendRemaining > 0.0F ? 1.0F : 1.0F;
        }
      }
    }
  }

  public float getArmTuningFactor(float partialTicks, Arm arm) {
    AnimationClip armTuningClip = this.currentClip;
    float renderTime = MathHelper.lerp(partialTicks, this.prevTime, this.currentTime);
    Arm tuningArm = this.activeArm;
    if (armTuningClip == null && this.overlapCompatIdle && this.overlapClip != null) {
      armTuningClip = this.overlapClip;
      renderTime = MathHelper.lerp(partialTicks, this.overlapPrevTime, this.overlapTime);
      tuningArm = this.overlapArm;
    }

    if (armTuningClip == null && this.armTuningSuppressAlpha <= 1.0E-4F && this.prevArmTuningSuppressAlpha <= 1.0E-4F) {
      return 1.0F;
    } else if (armTuningClip == null) {
      return 1.0F;
    } else {
      float renderEvalTime = MathHelper.lerp(partialTicks, this.prevExpressionTime, this.expressionTime);
      if (this.preBlendInActive) {
        renderTime = 0.0F;
      }

      boolean keepArmTuning = this.isArmTuningKeepActive(renderTime);
      boolean useKeyframesV2 = armTuningClip.isEffectActive("use_keyframes_v2", renderTime);
      boolean keepTriggerArmTuning = this.isCompatKeepTriggerArmTuningActive(renderTime, arm);
      boolean keepLatchedTriggerDuringBlend = this.latchedKeepTriggerArmTuning
        && this.latchedTriggerArm != null
        && arm != null
        && arm == this.latchedTriggerArm
        && (this.blendRemaining > 0.0F || this.prevBlendRemaining > 0.0F);
      boolean primaryClipActive = armTuningClip == this.currentClip && this.isPlaying;
      boolean disableArmTuning = armTuningClip.hasEffectAny("disable_arm_tuning")
        && (armTuningClip == this.overlapClip && this.overlapCompatIdle || primaryClipActive)
        && armTuningClip.isEffectActive("disable_arm_tuning", renderTime);
      if (this.isWalkOnWaterClip(armTuningClip)) {
        disableArmTuning = false;
      }

      if (keepArmTuning && !disableArmTuning) {
        disableArmTuning = false;
      }

      if (disableArmTuning && tuningArm != null && arm != null && arm != tuningArm) {
        boolean dualHanded = this.isDualHandedActive(armTuningClip, renderTime);
        if (!dualHanded) {
          disableArmTuning = false;
        }
      }

      boolean equipClipActive = primaryClipActive && this.isEquipClip(armTuningClip);
      if (useKeyframesV2 && !keepArmTuning && (!disableArmTuning || !equipClipActive)) {
        disableArmTuning = false;
      }

      float suppressAlpha = MathHelper.lerp(partialTicks, this.prevArmTuningSuppressAlpha, this.armTuningSuppressAlpha);
      suppressAlpha = MathHelper.clamp(suppressAlpha, 0.0F, 1.0F);
      boolean dualHanded = this.isDualHandedActive(armTuningClip, renderTime);
      if (!dualHanded && tuningArm != null && arm != null && arm != tuningArm) {
        suppressAlpha = 0.0F;
      }

      if (keepTriggerArmTuning) {
        disableArmTuning = false;
        suppressAlpha = 0.0F;
      }

      if (keepLatchedTriggerDuringBlend) {
        disableArmTuning = false;
        suppressAlpha = 0.0F;
      }

      float suppressEased;
      if (primaryClipActive) {
        suppressEased = MathHelper.clamp(Easing.easeOutBack(suppressAlpha), 0.0F, 1.0F);
      } else {
        suppressEased = 1.0F - MathHelper.clamp(Easing.easeOutBack(1.0F - suppressAlpha), 0.0F, 1.0F);
      }

      return disableArmTuning ? 0.0F : 1.0F - suppressEased;
    }
  }

  public boolean isPendulumDisabled(float partialTicks, Arm arm) {
    if (this.currentClip != null && this.isPlaying) {
      float renderTime = MathHelper.lerp(partialTicks, this.prevTime, this.currentTime);
      if (this.preBlendInActive) {
        renderTime = 0.0F;
      }

      if (this.currentClip.isEffectActive("use_keyframes_v2", renderTime)) {
        return true;
      } else {
        boolean disablePendulum = this.currentClip.hasEffectAny("disable_pendulum") && this.currentClip.isEffectActive("disable_pendulum", renderTime)
          || this.currentClip.hasEffectAny("disable_pendulum_physics") && this.currentClip.isEffectActive("disable_pendulum_physics", renderTime);
        if (disablePendulum && this.activeArm != null && arm != null && arm != this.activeArm) {
          boolean dualHanded = this.isDualHandedActive(renderTime);
          if (!dualHanded) {
            disablePendulum = false;
          }
        }

        return disablePendulum;
      }
    } else {
      return false;
    }
  }

  public void stop() {
    this.isPlaying = false;
    this.blendRemaining = 0.0F;
    this.prevBlendRemaining = 0.0F;
    this.blendInRemaining = 0.0F;
    this.prevBlendInRemaining = 0.0F;
    this.blendFrom.clear();
    this.blendInFrom.clear();
    this.blendInFromActive = false;
    this.blendInDynamic = false;
    this.blendInClip = null;
    this.blendInTime = 0.0F;
    this.blendInPrevTime = 0.0F;
    this.blendInSpeedMultiplier = 1.0F;
    this.blendOutSlow = 1.8F;
    this.activeArm = null;
    this.clipArm = null;
    this.clipArmFilter = false;
    this.blendArm = null;
    this.blendArmFilter = false;
    this.blendOutDuration = 0.28F;
    if (this.nextBlendInDuration != null) {
      this.blendInDuration = this.nextBlendInDuration;
      this.nextBlendInDuration = null;
    } else {
      this.blendInDuration = 0.2F;
    }

    this.stopAfterCurrent = false;
    this.forceLoop = false;
    this.speedMultiplier = 1.0F;
    this.preBlendInActive = false;
    this.holdOnLastFrame = false;
    this.holdReleasePending = false;
    this.expressionTime = this.currentTime;
    this.prevExpressionTime = this.prevTime;
    this.skipClearOnStop = false;
    this.pendingClearArm = null;
    this.pendingClearArmTick = -1;
    this.pendingSkipArm = null;
    this.pendingSkipArmTick = -1;
    this.forcedSkipArm = null;
    this.nextForcedSkipArm = null;
    this.nextForcedSkipArmSet = false;
    this.clearArmBlend();
    this.frozen = false;
    this.paused = false;
    this.loopSpeedBoost = 1.0F;
    this.resetLoopSpeedParams();
    this.overlapClip = null;
    this.overlapTime = 0.0F;
    this.overlapPrevTime = 0.0F;
    this.overlapSpeedMultiplier = 1.0F;
    this.overlapBlendRemaining = 0.0F;
    this.overlapPrevBlendRemaining = 0.0F;
    this.overlapArm = null;
    this.overlapPaused = false;
    this.overlapCompatIdle = false;
    this.pendingOverlapSourceArm = null;
    this.overlapBlendInDuration = 0.2F;
    this.latchedKeepTriggerArmTuning = false;
    this.latchedTriggerArm = null;
    this.clearArmTuningSuppression();
  }

  public void stopWithBlendOut() {
    if (this.currentClip == null) {
      this.stop();
    } else {
      this.holdOnLastFrame = false;
      if (this.isPlaying) {
        this.requestStopAfterCurrent();
      } else {
        this.beginBlendOut();
      }
    }
  }

  public void stopImmediateWithBlendOut() {
    if (this.currentClip == null) {
      this.stop();
    } else {
      this.holdOnLastFrame = false;
      this.holdReleasePending = false;
      this.skipClearOnStop = false;
      this.pendingClearArm = null;
      this.pendingClearArmTick = -1;
      this.pendingSkipArm = null;
      this.pendingSkipArmTick = -1;
      this.clearArmBlend();
      this.frozen = false;
      this.paused = false;
      this.blendInFrom.clear();
      this.blendInFromActive = false;
      this.blendInDynamic = false;
      this.blendInClip = null;
      this.blendInTime = 0.0F;
      this.blendInPrevTime = 0.0F;
      this.blendInSpeedMultiplier = 1.0F;
      this.blendOutSlow = 1.8F;
      this.beginBlendOut();
      this.overlapClip = null;
      this.overlapTime = 0.0F;
      this.overlapPrevTime = 0.0F;
      this.overlapSpeedMultiplier = 1.0F;
      this.overlapBlendRemaining = 0.0F;
      this.overlapPrevBlendRemaining = 0.0F;
      this.overlapArm = null;
      this.overlapPaused = false;
    }
  }

  public void stopWithoutClear() {
    this.isPlaying = false;
    this.blendRemaining = 0.0F;
    this.prevBlendRemaining = 0.0F;
    this.blendInRemaining = 0.0F;
    this.prevBlendInRemaining = 0.0F;
    this.blendFrom.clear();
    this.blendInFrom.clear();
    this.blendInFromActive = false;
    this.blendInDynamic = false;
    this.blendInClip = null;
    this.blendInTime = 0.0F;
    this.blendInPrevTime = 0.0F;
    this.blendInSpeedMultiplier = 1.0F;
    this.blendOutSlow = 1.8F;
    this.stopAfterCurrent = false;
    this.forceLoop = false;
    this.speedMultiplier = 1.0F;
    this.preBlendInActive = false;
    this.holdOnLastFrame = false;
    this.holdReleasePending = false;
    this.expressionTime = this.currentTime;
    this.prevExpressionTime = this.prevTime;
    this.skipClearOnStop = true;
    this.pendingClearArm = null;
    this.pendingClearArmTick = -1;
    this.pendingSkipArm = null;
    this.pendingSkipArmTick = -1;
    this.clearArmBlend();
    this.frozen = false;
    this.paused = false;
    this.loopSpeedBoost = 1.0F;
    this.resetLoopSpeedParams();
    this.overlapClip = null;
    this.overlapTime = 0.0F;
    this.overlapPrevTime = 0.0F;
    this.overlapSpeedMultiplier = 1.0F;
    this.overlapBlendRemaining = 0.0F;
    this.overlapPrevBlendRemaining = 0.0F;
    this.overlapArm = null;
    this.overlapPaused = false;
    this.overlapCompatIdle = false;
    this.overlapBlendInDuration = 0.2F;
    this.latchedKeepTriggerArmTuning = false;
    this.latchedTriggerArm = null;
    this.clearArmTuningSuppression();
  }

  public void tick(float baseDeltaSeconds, float animationSpeed) {
    this.tickCounter++;
    this.tickArmTuningSuppression(baseDeltaSeconds);
    float effectiveSpeed = animationSpeed;
    float effectiveMultiplier = this.speedMultiplier;
    if (this.isEquipClip(this.currentClip)) {
      effectiveSpeed = 1.0F;
      effectiveMultiplier = 1.0F;
    } else if (this.isConsumeClip(this.currentClip)) {
      effectiveSpeed = 1.0F;
    } else if (this.isFixedSpeedClip(this.currentClip)) {
      effectiveSpeed = 1.0F;
    }

    float timelineSpeed = this.resolveTimelineSpeed(this.currentClip, this.currentTime);
    if (!Float.isNaN(timelineSpeed)) {
      effectiveSpeed = timelineSpeed * this.timelineSpeedScale;
      effectiveMultiplier = 1.0F;
    }

    if (this.isPlaying && this.currentClip != null && (this.currentClip.isLoop() || this.forceLoop) && !this.stopAfterCurrent) {
      boolean var14 = true;
    } else {
      boolean var10000 = false;
    }

    this.loopSpeedBoost = 1.0F;
    float animDelta = baseDeltaSeconds * effectiveSpeed * effectiveMultiplier * this.loopSpeedBoost;
    if (this.blendInDynamic && this.blendInClip != null) {
      float blendDelta = this.computeAnimDelta(this.blendInClip, this.blendInTime, baseDeltaSeconds, animationSpeed, this.blendInSpeedMultiplier);
      this.blendInPrevTime = this.blendInTime;
      this.blendInTime = this.advanceClipTime(this.blendInClip, this.blendInTime, blendDelta);
    }

    if (this.overlapClip != null) {
      float overlapSpeed = animationSpeed;
      float overlapMultiplier = this.overlapSpeedMultiplier;
      if (this.isEquipClip(this.overlapClip)) {
        overlapSpeed = 1.0F;
        overlapMultiplier = 1.0F;
      } else if (this.isConsumeClip(this.overlapClip)) {
        overlapSpeed = 1.0F;
      } else if (this.isFixedSpeedClip(this.overlapClip)) {
        overlapSpeed = 1.0F;
      }

      float overlapTimelineSpeed = this.resolveTimelineSpeed(this.overlapClip, this.overlapTime);
      if (!Float.isNaN(overlapTimelineSpeed)) {
        overlapSpeed = overlapTimelineSpeed * this.timelineSpeedScale;
        overlapMultiplier = 1.0F;
      }

      float overlapDelta = this.overlapPaused ? 0.0F : baseDeltaSeconds * overlapSpeed * overlapMultiplier;
      this.overlapPrevTime = this.overlapTime;
      this.overlapTime += overlapDelta;
      if (this.overlapTime >= this.overlapClip.getLength()) {
        if (this.overlapClip.isLoop() && this.overlapClip.getLength() > 0.0F) {
          this.overlapTime = this.overlapTime % this.overlapClip.getLength();
          this.overlapPrevTime = this.overlapTime;
        } else {
          this.overlapTime = this.overlapClip.getLength();
          if (this.overlapBlendRemaining <= 0.0F) {
            this.overlapBlendRemaining = 0.28F;
            this.overlapPrevBlendRemaining = this.overlapBlendRemaining;
          }
        }
      }

      if (this.overlapBlendRemaining > 0.0F) {
        this.overlapPrevBlendRemaining = this.overlapBlendRemaining;
        this.overlapBlendRemaining = Math.max(0.0F, this.overlapBlendRemaining - baseDeltaSeconds / 1.8F);
        if (this.overlapBlendRemaining == 0.0F) {
          this.overlapClip = null;
          this.overlapArm = null;
          this.overlapBlendFrom.clear();
          this.overlapBlendInRemaining = 0.0F;
          this.overlapPrevBlendInRemaining = 0.0F;
        }
      }

      if (this.overlapBlendInRemaining > 0.0F) {
        this.overlapPrevBlendInRemaining = this.overlapBlendInRemaining;
        this.overlapBlendInRemaining = Math.max(0.0F, this.overlapBlendInRemaining - baseDeltaSeconds / 1.0F);
      }
    }

    if (this.isPlaying && this.currentClip != null) {
      if (this.blendInRemaining > 0.0F) {
        this.prevBlendInRemaining = this.blendInRemaining;
        this.blendInRemaining = Math.max(0.0F, this.blendInRemaining - animDelta / 1.0F);
        if (this.blendInRemaining == 0.0F) {
          this.preBlendInActive = false;
          this.blendInFrom.clear();
          this.blendInFromActive = false;
          this.blendInDynamic = false;
          this.blendInClip = null;
          this.blendInTime = 0.0F;
          this.blendInPrevTime = 0.0F;
          this.blendInSpeedMultiplier = 1.0F;
        }
      }

      this.tickArmBlend(animDelta);
      if (!this.preBlendInActive) {
        if (this.frozen) {
          this.prevTime = 0.0F;
          this.currentTime = 0.0F;
          this.prevExpressionTime = 0.0F;
          this.expressionTime = 0.0F;
        } else {
          float timeDelta = this.paused ? 0.0F : animDelta;
          this.prevTime = this.currentTime;
          this.currentTime += timeDelta;
          this.prevExpressionTime = this.expressionTime;
          this.expressionTime += timeDelta;
        }
      }

      if (this.currentTime >= this.currentClip.getLength()) {
        if (this.holdOnLastFrame) {
          if (!this.holdReleasePending) {
            this.currentTime = this.currentClip.getLength();
            this.prevTime = this.currentTime;
            return;
          }

          this.holdOnLastFrame = false;
          this.holdReleasePending = false;
        }

        if ((this.currentClip.isLoop() || this.forceLoop) && !this.stopAfterCurrent) {
          this.currentTime = this.currentTime % this.currentClip.getLength();
          this.prevTime = this.currentTime - animDelta;
          this.hasLooped = true;
        } else {
          this.beginBlendOut();
          this.stopAfterCurrent = false;
          this.forceLoop = false;
          this.prevBlendRemaining = this.blendRemaining;
          this.blendRemaining = Math.max(0.0F, this.blendRemaining - baseDeltaSeconds / 1.8F);
        }
      }

      if (this.rebaseActive
        && this.rebaseReturnToOrigin
        && this.currentClip != null
        && this.resolveRebaseReturnProgress(this.currentClip, this.expressionTime) >= 1.0F) {
        this.rebaseFrom.clear();
        this.rebaseOrigin.clear();
        this.rebaseActive = false;
        this.rebaseReturnToOrigin = false;
        this.rebaseStartTime = 0.0F;
      }

      if (this.hasLooped && this.currentClip != null && this.activeArm != null) {
        this.hasLooped = false;
        if (!this.isEquipClip(this.currentClip) && !this.isDualHandedActive(0.0F)) {
          MovementStateMachine.get().triggerIdleBalance(this.activeArm == Arm.LEFT ? Arm.RIGHT : Arm.LEFT);
        }
      }
    } else {
      if (this.blendRemaining > 0.0F) {
        this.prevBlendRemaining = this.blendRemaining;
        this.blendRemaining = Math.max(0.0F, this.blendRemaining - baseDeltaSeconds / this.blendOutSlow);
      }
    }
  }

  public boolean isOffhandHiddenIfEmptyActive() {
    return this.currentClip == null ? false : this.isOffhandHiddenIfEmptyActiveAtTime(this.currentTime);
  }

  public boolean isOffhandHiddenIfEmptyActive(float partialTicks) {
    if (this.currentClip == null) {
      return false;
    } else {
      float renderTime = MathHelper.lerp(partialTicks, this.prevTime, this.currentTime);
      if (this.preBlendInActive) {
        renderTime = 0.0F;
      }

      return this.isOffhandHiddenIfEmptyActiveAtTime(renderTime);
    }
  }

  private boolean isOffhandHiddenIfEmptyActiveAtTime(float time) {
    if (this.currentClip != null && this.isRealOffhandEmpty()) {
      float lastHide = this.currentClip.getLastEffectTime("hide_offhand_if_empty", time);
      float lastShow = this.currentClip.getLastEffectTime("show_offhand_if_empty", time);
      boolean hasHide = !Float.isNaN(lastHide);
      boolean hasShow = !Float.isNaN(lastShow);
      return hasHide && (!hasShow || lastHide > lastShow);
    } else {
      return false;
    }
  }

  private Arm resolveTimelineForcedSkipArm(float time, Arm currentForcedArm) {
    if (!this.isOffhandHiddenIfEmptyActiveAtTime(time)) {
      return currentForcedArm;
    } else {
      Arm offhandArm = this.resolvePlayerOffhandArm();
      return offhandArm == null ? currentForcedArm : offhandArm;
    }
  }

  private boolean isRealOffhandEmpty() {
    MinecraftClient client = MinecraftClient.getInstance();
    return client == null || client.player == null || client.player.getOffHandStack().isEmpty();
  }

  private Arm resolvePlayerOffhandArm() {
    MinecraftClient client = MinecraftClient.getInstance();
    if (client != null && client.player != null) {
      Arm mainArm = client.player.getMainArm();
      return mainArm == Arm.RIGHT ? Arm.LEFT : Arm.RIGHT;
    } else {
      return null;
    }
  }

  private boolean isPlayerOffhandArm(Arm arm) {
    return arm != null && arm == this.resolvePlayerOffhandArm();
  }

  private float computeAnimDelta(AnimationClip clip, float time, float baseDeltaSeconds, float animationSpeed, float clipSpeedMultiplier) {
    if (clip == null) {
      return 0.0F;
    } else {
      float effectiveSpeed = animationSpeed;
      float effectiveMultiplier = clipSpeedMultiplier;
      if (this.isEquipClip(clip)) {
        effectiveSpeed = 1.0F;
        effectiveMultiplier = 1.0F;
      } else if (this.isConsumeClip(clip)) {
        effectiveSpeed = 1.0F;
      } else if (this.isFixedSpeedClip(clip)) {
        effectiveSpeed = 1.0F;
      }

      float timelineSpeed = this.resolveTimelineSpeed(clip, time);
      if (!Float.isNaN(timelineSpeed)) {
        effectiveSpeed = timelineSpeed;
        effectiveMultiplier = 1.0F;
      }

      return baseDeltaSeconds * effectiveSpeed * effectiveMultiplier;
    }
  }

  private float advanceClipTime(AnimationClip clip, float time, float delta) {
    if (clip == null) {
      return 0.0F;
    } else {
      float length = clip.getLength();
      if (length <= 0.0F) {
        return 0.0F;
      } else {
        float next = time + delta;
        if (clip.isLoop()) {
          next %= length;
          if (next < 0.0F) {
            next += length;
          }

          return next;
        } else {
          return Math.min(next, length);
        }
      }
    }
  }

  private boolean isEquipClip(AnimationClip clip) {
    if (clip == null) {
      return false;
    } else {
      String name = clip.getName();
      return name != null && (name.equals("hand_in") || name.equals("hand_out") || name.startsWith("hand_in_") || name.startsWith("hand_out_"));
    }
  }

  private boolean isWalkOnWaterClip(AnimationClip clip) {
    return clip != null && clip.getName() != null ? clip.getName().contains("walk_on_water") : false;
  }

  private boolean isConsumeClip(AnimationClip clip) {
    if (clip == null) {
      return false;
    } else {
      String name = clip.getName();
      return "use_eat".equals(name) || "use_drink".equals(name);
    }
  }

  private boolean isIdleLikeClip(AnimationClip clip) {
    if (clip == null) {
      return false;
    } else {
      String name = clip.getName();
      return name == null ? false : "idle".equals(name) || name.startsWith("idle_");
    }
  }

  private boolean isFixedSpeedClip(AnimationClip clip) {
    return clip == null ? false : "falling_in_water".equals(clip.getName());
  }

  private float resolveTimelineSpeed(AnimationClip clip, float time) {
    if (clip == null) {
      return 0.0F / 0.0F;
    } else {
      float resolved = 0.0F / 0.0F;

      for (Entry<Float, Set<String>> entry : clip.getTimelineEffectsUpTo(time)) {
        for (String effect : entry.getValue()) {
          if (effect != null && !effect.isBlank()) {
            String normalized = effect.toLowerCase(Locale.ROOT).trim();
            if (normalized.startsWith("anim_speed_")) {
              String value = normalized.substring("anim_speed_".length());
              if (!value.isEmpty()) {
                try {
                  Matcher matcher = ANIM_SPEED_VALUE_PATTERN.matcher(value);
                  if (matcher.find()) {
                    String numericToken = matcher.group().replace(',', '.');
                    float parsed = Float.parseFloat(numericToken);
                    if (Float.isFinite(parsed)) {
                      resolved = MathHelper.clamp(parsed, 0.5F, 5.5F);
                    }
                  }
                } catch (NumberFormatException var13) {
                }
              }
            }
          }
        }
      }

      return resolved;
    }
  }

  public void releaseHold() {
    if (this.holdOnLastFrame && this.currentClip != null) {
      if (this.currentTime >= this.currentClip.getLength()) {
        this.holdOnLastFrame = false;
      } else {
        this.holdReleasePending = true;
      }
    }
  }

  public void applyTransformations(Map<String, ModelPart> partsMap, float partialTicks) {
    this.applyTransformations(partsMap, partialTicks, true);
  }

  public void applyTransformations(Map<String, ModelPart> partsMap, float partialTicks, boolean clearUnused) {
    if (this.pendingClearArm != null && this.pendingClearArmTick != this.tickCounter) {
      this.pendingClearArm = null;
      this.pendingClearArmTick = -1;
    }

    if (this.pendingSkipArm != null && this.pendingSkipArmTick != this.tickCounter) {
      this.pendingSkipArm = null;
      this.pendingSkipArmTick = -1;
    }

    Arm clearArm = this.pendingClearArm;
    Arm skipArm = this.pendingSkipArm;
    Arm forcedArm = this.forcedSkipArm;
    if (this.currentClip != null || this.overlapCompatIdle && this.overlapClip != null) {
      if (this.currentClip != null && !this.isPlaying && this.blendRemaining <= 0.0F) {
        boolean hasOverlapClip = this.overlapCompatIdle && this.overlapClip != null && this.overlapArm != null;
        if (!this.skipClearOnStop && !hasOverlapClip) {
          if (clearUnused) {
            this.clearTransforms(partsMap);
          } else {
            this.clearTransformsForClipArm(partsMap);
          }
        }

        this.skipClearOnStop = false;
        this.currentClip = null;
        this.activeArm = null;
        this.clipArm = null;
        this.clipArmFilter = false;
        this.blendArm = null;
        this.blendArmFilter = false;
        if (!this.overlapCompatIdle || this.overlapClip == null) {
          return;
        }
      }

      if (clearArm != null) {
        this.clearTransformsForArm(partsMap, clearArm);
      }

      float renderTime = MathHelper.lerp(partialTicks, this.prevTime, this.currentTime);
      float renderEvalTime = MathHelper.lerp(partialTicks, this.prevExpressionTime, this.expressionTime);
      if (this.preBlendInActive) {
        renderTime = 0.0F;
      }

      forcedArm = this.resolveTimelineForcedSkipArm(renderTime, forcedArm);
      if (forcedArm != null && forcedArm != clearArm) {
        this.clearTransformsForArm(partsMap, forcedArm);
      }

      float blendT = 0.0F;
      if (this.blendRemaining > 0.0F) {
        float blendRem = MathHelper.lerp(partialTicks, this.prevBlendRemaining, this.blendRemaining);
        blendT = 1.0F - blendRem / Math.max(1.0E-4F, this.blendOutDuration);
        blendT = Easing.easeOutBack(blendT);
      }

      float blendInT = 1.0F;
      if (this.isPlaying && this.blendInRemaining > 0.0F) {
        float blendInRem = MathHelper.lerp(partialTicks, this.prevBlendInRemaining, this.blendInRemaining);
        blendInT = 1.0F - blendInRem / Math.max(1.0E-4F, this.blendInDuration);
        blendInT = this.applyBlendInEasing(blendInT);
      }

      float blendInRenderTime = MathHelper.lerp(partialTicks, this.blendInPrevTime, this.blendInTime);
      boolean dualHandedActive = this.isDualHandedActive(renderTime);
      float overlapRenderTime = MathHelper.lerp(partialTicks, this.overlapPrevTime, this.overlapTime);
      boolean overlapDualHandedActive = this.overlapClip != null && this.isDualHandedActive(this.overlapClip, overlapRenderTime);
      float overlapBlendT = 0.0F;
      if (this.overlapBlendRemaining > 0.0F) {
        float overlapRem = MathHelper.lerp(partialTicks, this.overlapPrevBlendRemaining, this.overlapBlendRemaining);
        overlapBlendT = 1.0F - overlapRem / Math.max(1.0E-4F, 0.28F);
        overlapBlendT = Easing.easeOutBack(overlapBlendT);
      }

      float overlapBlendInT = 1.0F;
      if (this.overlapBlendInRemaining > 0.0F) {
        float overlapBlendInRem = MathHelper.lerp(partialTicks, this.overlapPrevBlendInRemaining, this.overlapBlendInRemaining);
        overlapBlendInT = 1.0F - overlapBlendInRem / Math.max(1.0E-4F, this.overlapBlendInDuration);
        overlapBlendInT = this.applyBlendInEasing(overlapBlendInT);
      }

      Map<String, PoseHandler.PartPoseSnapshot> baseSnapshots = this.capturePartSnapshots(partsMap);
      if (this.currentClip != null) {
        for (Entry<String, BoneTrack> entry : this.currentClip.getTracks().entrySet()) {
          String boneName = entry.getKey();
          BoneTrack track = entry.getValue();
          if ((clearArm == null || !this.isBoneForArm(boneName, clearArm))
            && (skipArm == null || !this.isBoneForArm(boneName, skipArm))
            && (forcedArm == null || !this.isBoneForArm(boneName, forcedArm))) {
            boolean allowBlendArm = this.blendRemaining > 0.0F
              && this.blendArmFilter
              && this.isBoneForArm(boneName, this.blendArm)
              && (this.activeArm == null || !this.isBoneForArm(boneName, this.activeArm));
            if ((dualHandedActive || !this.isPlaying || this.activeArm == null || this.isBoneForArm(boneName, this.activeArm) || allowBlendArm)
              && (dualHandedActive || this.isPlaying || !(this.blendRemaining > 0.0F) || !this.blendArmFilter || this.isBoneForArm(boneName, this.blendArm))) {
              ModelPart part = partsMap.get(boneName);
              if (part != null) {
                PoseHandler.Sample sample;
                if (!(this.blendRemaining > 0.0F) || this.isPlaying && !allowBlendArm) {
                  sample = this.sampleTrack(track, renderTime, renderEvalTime, this.currentClip);
                  if (this.rebaseActive) {
                    PoseHandler.Sample from = this.rebaseFrom.get(boneName);
                    PoseHandler.Sample origin = this.rebaseOrigin.get(boneName);
                    if (from != null && origin != null) {
                      sample = this.rebaseSampleForCurrentClip(boneName, from, origin, sample, renderEvalTime);
                    }
                  }

                  float combinedBlendInT = blendInT;
                  if (this.isPlaying) {
                    Arm boneArm = this.resolveBoneArm(boneName);
                    if (boneArm != null) {
                      float armBlendT = this.resolveArmBlendInT(boneArm, partialTicks);
                      combinedBlendInT = blendInT * armBlendT;
                    }
                  }

                  if (combinedBlendInT < 1.0F) {
                    if (this.blendInDynamic && this.blendInClip != null) {
                      BoneTrack fromTrack = this.blendInClip.getTracks().get(boneName);
                      PoseHandler.Sample from = fromTrack != null ? this.sampleTrack(fromTrack, blendInRenderTime, blendInRenderTime, this.blendInClip) : null;
                      if (from != null) {
                        sample = this.blendBetweenSamples(from, sample, combinedBlendInT);
                      } else {
                        sample = this.blendFromIdentity(sample, combinedBlendInT);
                      }
                    } else {
                      PoseHandler.Sample from = this.blendInFromActive ? this.blendInFrom.get(boneName) : null;
                      if (from != null) {
                        sample = this.blendBetweenSamples(from, sample, combinedBlendInT);
                      } else {
                        sample = this.blendFromIdentity(sample, combinedBlendInT);
                      }
                    }
                  }
                } else {
                  PoseHandler.Sample from = this.blendFrom.get(boneName);
                  if (from == null) {
                    continue;
                  }

                  sample = this.blendToIdentity(from, blendT);
                }

                boolean useKeyframesV2 = this.currentClip.isEffectActive("use_keyframes_v2", renderTime);
                if (useKeyframesV2) {
                  this.applyV2ToPart(part, baseSnapshots.get(boneName), sample);
                } else if (((Object)part) instanceof TransformablePart transformable) {
                  Matrix4f transform = this.matrixFromSample(sample, false);
                  Matrix4f base = new Matrix4f()
                    .translate(part.pivotX, part.pivotY, part.pivotZ)
                    .rotateZ(part.roll)
                    .rotateY(part.yaw)
                    .rotateX(part.pitch)
                    .scale(part.xScale, part.yScale, part.zScale);
                  transform = base.mul(transform);
                  transformable.punchy$setExplicitTransform(transform);
                }
              }
            }
          }
        }
      }

      if (this.overlapClip != null && this.overlapArm != null) {
        for (Entry<String, BoneTrack> entryx : this.overlapClip.getTracks().entrySet()) {
          String boneName = entryx.getKey();
          if ((overlapDualHandedActive || this.isBoneForArm(boneName, this.overlapArm))
            && (skipArm == null || !this.isBoneForArm(boneName, skipArm))
            && (forcedArm == null || !this.isBoneForArm(boneName, forcedArm))) {
            ModelPart part = partsMap.get(boneName);
            if (part != null) {
              if (this.currentClip != null && this.currentClip.getTracks().containsKey(boneName)) {
                boolean primaryCoversBone = false;
                if (this.isPlaying) {
                  primaryCoversBone = dualHandedActive || this.activeArm == null || this.isBoneForArm(boneName, this.activeArm);
                } else if (!(this.blendRemaining > 0.0F)) {
                  primaryCoversBone = !this.isEquipClip(this.currentClip);
                } else {
                  primaryCoversBone = !this.overlapCompatIdle
                    && !this.isEquipClip(this.currentClip)
                    && (!this.blendArmFilter || this.blendArm == null || this.isBoneForArm(boneName, this.blendArm));
                }

                if (primaryCoversBone) {
                  continue;
                }
              }

              PoseHandler.Sample samplex = this.sampleTrack(entryx.getValue(), overlapRenderTime, overlapRenderTime, this.overlapClip);
              PoseHandler.Sample overlapFrom = this.overlapBlendFrom.get(boneName);
              if (overlapFrom != null && overlapBlendInT < 1.0F) {
                samplex = this.blendBetweenSamples(overlapFrom, samplex, overlapBlendInT);
              }

              Arm boneArm = this.resolveBoneArm(boneName);
              float overlapArmBlendT = this.resolveArmBlendInT(boneArm != null ? boneArm : this.overlapArm, partialTicks);
              if (overlapArmBlendT < 1.0F) {
                samplex = this.blendFromIdentity(samplex, overlapArmBlendT);
              }

              if (this.overlapBlendRemaining > 0.0F) {
                samplex = this.blendToIdentity(samplex, overlapBlendT);
              }

              boolean useKeyframesV2 = this.overlapClip != null && this.overlapClip.isEffectActive("use_keyframes_v2", overlapRenderTime);
              if (useKeyframesV2) {
                this.applyV2ToPart(part, baseSnapshots.get(boneName), samplex);
              } else if (((Object)part) instanceof TransformablePart transformable) {
                Matrix4f transform = this.matrixFromSample(samplex, false);
                Matrix4f base = new Matrix4f()
                  .translate(part.pivotX, part.pivotY, part.pivotZ)
                  .rotateZ(part.roll)
                  .rotateY(part.yaw)
                  .rotateX(part.pitch)
                  .scale(part.xScale, part.yScale, part.zScale);
                transform = base.mul(transform);
                transformable.punchy$setExplicitTransform(transform);
              }
            }
          }
        }
      }

      if (this.isPlaying && this.blendRemaining > 0.0F && this.blendArmFilter && this.blendArm != null) {
        for (Entry<String, PoseHandler.Sample> entryxx : this.blendFrom.entrySet()) {
          String boneName = entryxx.getKey();
          if (this.isBoneForArm(boneName, this.blendArm)
            && (skipArm == null || !this.isBoneForArm(boneName, skipArm))
            && (forcedArm == null || !this.isBoneForArm(boneName, forcedArm))
            && !this.currentClip.getTracks().containsKey(boneName)) {
            ModelPart part = partsMap.get(boneName);
            if (part != null) {
              PoseHandler.Sample samplexx = this.blendToIdentity(entryxx.getValue(), blendT);
              boolean useKeyframesV2 = this.currentClip != null && this.currentClip.isEffectActive("use_keyframes_v2", renderTime);
              if (useKeyframesV2) {
                this.applyV2ToPart(part, baseSnapshots.get(boneName), samplexx);
              } else if (((Object)part) instanceof TransformablePart transformable) {
                Matrix4f transform = this.matrixFromSample(samplexx, false);
                Matrix4f base = new Matrix4f()
                  .translate(part.pivotX, part.pivotY, part.pivotZ)
                  .rotateZ(part.roll)
                  .rotateY(part.yaw)
                  .rotateX(part.pitch)
                  .scale(part.xScale, part.yScale, part.zScale);
                transform = base.mul(transform);
                transformable.punchy$setExplicitTransform(transform);
              }
            }
          }
        }
      }

      if (this.isPlaying) {
        if (!clearUnused) {
          return;
        }

        for (Entry<String, ModelPart> entryxxx : partsMap.entrySet()) {
          String boneName = entryxxx.getKey();
          if (boneName != null
            && (this.overlapClip == null || this.overlapArm == null || !overlapDualHandedActive && !this.isBoneForArm(boneName, this.overlapArm))
            && (clearArm == null || !this.isBoneForArm(boneName, clearArm))
            && (skipArm == null || !this.isBoneForArm(boneName, skipArm))
            && (forcedArm == null || !this.isBoneForArm(boneName, forcedArm))
            && (!(this.blendRemaining > 0.0F) || !this.blendArmFilter || !this.isBoneForArm(boneName, this.blendArm))) {
            if (!dualHandedActive && this.activeArm != null && !this.isBoneForArm(boneName, this.activeArm)) {
              this.clearPartTransform(entryxxx.getValue());
            } else if (!this.currentClip.getTracks().containsKey(boneName)) {
              this.clearPartTransform(entryxxx.getValue());
            }
          }
        }
      } else if (this.blendRemaining > 0.0F) {
        if (!clearUnused) {
          return;
        }

        for (Entry<String, ModelPart> entryxxxx : partsMap.entrySet()) {
          String boneName = entryxxxx.getKey();
          if (boneName != null
            && (this.overlapClip == null || this.overlapArm == null || !overlapDualHandedActive && !this.isBoneForArm(boneName, this.overlapArm))
            && (clearArm == null || !this.isBoneForArm(boneName, clearArm))
            && (skipArm == null || !this.isBoneForArm(boneName, skipArm))
            && (forcedArm == null || !this.isBoneForArm(boneName, forcedArm))) {
            if (!dualHandedActive && this.blendArmFilter && !this.isBoneForArm(boneName, this.blendArm)) {
              this.clearPartTransform(entryxxxx.getValue());
            } else if (!this.blendFrom.containsKey(boneName)) {
              this.clearPartTransform(entryxxxx.getValue());
            }
          }
        }
      } else if (this.overlapCompatIdle && this.overlapClip != null && this.overlapArm != null) {
        if (!clearUnused) {
          return;
        }

        for (Entry<String, ModelPart> entryxxxxx : partsMap.entrySet()) {
          String boneName = entryxxxxx.getKey();
          if (boneName != null
            && (clearArm == null || !this.isBoneForArm(boneName, clearArm))
            && (skipArm == null || !this.isBoneForArm(boneName, skipArm))
            && (forcedArm == null || !this.isBoneForArm(boneName, forcedArm))
            && (!overlapDualHandedActive && !this.isBoneForArm(boneName, this.overlapArm) || !this.overlapClip.getTracks().containsKey(boneName))) {
            this.clearPartTransform(entryxxxxx.getValue());
          }
        }
      }
    } else {
      if (clearUnused) {
        this.clearTransforms(partsMap);
      }
    }
  }

  private void beginBlendOut() {
    if (this.currentClip != null) {
      this.isPlaying = false;
      this.blendInRemaining = 0.0F;
      this.prevBlendInRemaining = 0.0F;
      if (this.nextBlendOutDuration != null) {
        this.blendOutDuration = this.nextBlendOutDuration;
        this.nextBlendOutDuration = null;
      } else {
        this.blendOutDuration = 0.28F;
      }

      if (this.nextBlendOutSlow != null) {
        this.blendOutSlow = this.nextBlendOutSlow;
        this.nextBlendOutSlow = null;
      } else {
        this.blendOutSlow = 1.8F;
      }

      this.prevBlendRemaining = this.blendOutDuration;
      this.blendRemaining = this.blendOutDuration;
      this.blendFrom.clear();
      Arm arm = this.activeArm != null ? this.activeArm : (this.clipArmFilter ? this.clipArm : null);
      boolean dualHandedActive = this.isDualHandedActive(this.currentTime);
      this.blendArm = arm;
      this.blendArmFilter = arm != null && !dualHandedActive;

      for (Entry<String, BoneTrack> entry : this.currentClip.getTracks().entrySet()) {
        if (!this.blendArmFilter || this.isBoneForArm(entry.getKey(), this.blendArm)) {
          PoseHandler.Sample sample = this.sampleTrack(entry.getValue(), this.currentTime, this.expressionTime, this.currentClip);
          if (this.rebaseActive) {
            PoseHandler.Sample from = this.rebaseFrom.get(entry.getKey());
            PoseHandler.Sample origin = this.rebaseOrigin.get(entry.getKey());
            if (from != null && origin != null) {
              sample = this.rebaseSampleForCurrentClip(entry.getKey(), from, origin, sample, this.expressionTime);
            }
          }

          this.blendFrom.put(entry.getKey(), sample);
        }
      }

      this.speedMultiplier = 1.0F;
      this.timelineSpeedScale = 1.0F;
      this.preBlendInActive = false;
      this.holdOnLastFrame = false;
      this.holdReleasePending = false;
      this.clearArmBlend();
    }
  }

  private void beginOverlapBlendOut(Arm arm) {
    if (this.currentClip != null && arm != null) {
      this.blendOutDuration = 0.28F;
      this.prevBlendRemaining = this.blendOutDuration;
      this.blendRemaining = this.blendOutDuration;
      this.blendFrom.clear();
      boolean dualHandedActive = this.isDualHandedActive(this.currentTime);
      this.blendArm = arm;
      this.blendArmFilter = arm != null && !dualHandedActive;

      for (Entry<String, BoneTrack> entry : this.currentClip.getTracks().entrySet()) {
        if (!this.blendArmFilter || this.isBoneForArm(entry.getKey(), this.blendArm)) {
          PoseHandler.Sample sample = this.sampleTrack(entry.getValue(), this.currentTime, this.expressionTime, this.currentClip);
          if (this.rebaseActive) {
            PoseHandler.Sample from = this.rebaseFrom.get(entry.getKey());
            PoseHandler.Sample origin = this.rebaseOrigin.get(entry.getKey());
            if (from != null && origin != null) {
              sample = this.rebaseSampleForCurrentClip(entry.getKey(), from, origin, sample, this.expressionTime);
            }
          }

          this.blendFrom.put(entry.getKey(), sample);
        }
      }
    }
  }

  private void preserveOverlapClip(Arm arm) {
    if (this.currentClip != null && arm != null) {
      this.overlapClip = this.currentClip;
      this.overlapTime = this.currentTime;
      this.overlapPrevTime = this.prevTime;
      this.overlapSpeedMultiplier = this.speedMultiplier;
      this.overlapBlendRemaining = 0.0F;
      this.overlapPrevBlendRemaining = 0.0F;
      this.overlapArm = arm;
    }
  }

  private void captureCurrentArmSamplesInto(Map<String, PoseHandler.Sample> target, Arm arm) {
    if (target != null) {
      target.clear();
      if (arm != null) {
        AnimationClip sourceClip = this.currentClip;
        float sourceTime = this.currentTime;
        float sourceEvalTime = this.expressionTime;
        boolean sourceIsOverlap = false;
        if (sourceClip == null && this.overlapCompatIdle && this.overlapClip != null && this.overlapArm == arm) {
          sourceClip = this.overlapClip;
          sourceTime = this.overlapTime;
          sourceEvalTime = this.overlapTime;
          sourceIsOverlap = true;
        }

        if (sourceClip != null) {
          for (Entry<String, BoneTrack> entry : sourceClip.getTracks().entrySet()) {
            String boneName = entry.getKey();
            if (this.isBoneForArm(boneName, arm)) {
              PoseHandler.Sample sample = this.sampleTrack(entry.getValue(), sourceTime, sourceEvalTime, sourceClip);
              if (!sourceIsOverlap && this.rebaseActive) {
                PoseHandler.Sample from = this.rebaseFrom.get(boneName);
                PoseHandler.Sample origin = this.rebaseOrigin.get(boneName);
                if (from != null && origin != null) {
                  sample = this.rebaseSampleForCurrentClip(boneName, from, origin, sample, this.expressionTime);
                }
              }

              target.put(boneName, sample);
            }
          }
        }
      }
    }
  }

  private void captureVisibleArmSamplesForBlendIn(Arm arm) {
    this.blendInFrom.clear();
    this.blendInFromActive = false;
    if (arm != null) {
      this.captureVisibleArmSamplesInto(this.blendInFrom, arm);
      this.blendInFromActive = !this.blendInFrom.isEmpty();
    }
  }

  private void captureVisibleArmSamplesInto(Map<String, PoseHandler.Sample> target, Arm arm) {
    if (target != null) {
      target.clear();
      if (arm != null) {
        if (this.overlapCompatIdle && this.overlapClip != null && this.overlapArm == arm) {
          for (Entry<String, BoneTrack> entry : this.overlapClip.getTracks().entrySet()) {
            String boneName = entry.getKey();
            if (this.isBoneForArm(boneName, arm)) {
              target.put(boneName, this.sampleTrack(entry.getValue(), this.overlapTime, this.overlapTime, this.overlapClip));
            }
          }

          if (!target.isEmpty()) {
            return;
          }
        }

        this.captureCurrentArmSamplesInto(target, arm);
      }
    }
  }

  private void captureVisibleSamplesForTargetClip(Map<String, PoseHandler.Sample> target, Arm arm, AnimationClip targetClip) {
    this.captureVisibleSamplesForTargetClip(target, arm, targetClip, false);
  }

  private void captureVisibleSamplesForTargetClip(Map<String, PoseHandler.Sample> target, Arm arm, AnimationClip targetClip, boolean armPoseOnlyBlend) {
    if (target != null) {
      target.clear();
      if (arm != null && targetClip != null) {
        AnimationClip previousClip = this.currentClip;
        float previousTime = this.currentTime;
        float previousExpressionTime = this.expressionTime;
        Map<String, PoseHandler.Sample> previousRebaseFrom = this.rebaseFrom;
        Map<String, PoseHandler.Sample> previousRebaseOrigin = this.rebaseOrigin;
        boolean previousRebaseActive = this.rebaseActive;
        boolean previousRebaseReturnToOrigin = this.rebaseReturnToOrigin;
        float previousRebaseStartTime = this.rebaseStartTime;
        float previousRebaseReturnSpeedMultiplier = this.rebaseReturnSpeedMultiplier;
        if (previousClip == null && this.overlapCompatIdle && this.overlapClip != null && this.overlapArm == arm) {
          previousClip = this.overlapClip;
          previousTime = this.overlapTime;
          previousExpressionTime = this.overlapTime;
          previousRebaseFrom = Map.of();
          previousRebaseOrigin = Map.of();
          previousRebaseActive = false;
          previousRebaseReturnToOrigin = false;
          previousRebaseStartTime = 0.0F;
          previousRebaseReturnSpeedMultiplier = 1.7F;
        }

        for (Entry<String, BoneTrack> entry : targetClip.getTracks().entrySet()) {
          String boneName = entry.getKey();
          if (!armPoseOnlyBlend || !this.isItemGripOrHeldItemBone(boneName)) {
            Arm boneArm = this.resolveBoneArm(boneName);
            if (boneArm == null || boneArm == arm) {
              PoseHandler.Sample sample = this.sampleVisibleSourceForRebase(
                boneName,
                boneArm,
                previousClip,
                previousTime,
                previousExpressionTime,
                previousRebaseFrom,
                previousRebaseOrigin,
                previousRebaseActive,
                previousRebaseReturnToOrigin,
                previousRebaseStartTime,
                previousRebaseReturnSpeedMultiplier
              );
              target.put(boneName, sample);
            }
          }
        }
      }
    }
  }

  private boolean isItemGripOrHeldItemBone(String boneName) {
    if (boneName == null) {
      return false;
    } else {
      String normalized = boneName.trim().toLowerCase(Locale.ROOT);
      return normalized.startsWith("item_")
        || normalized.endsWith("_item")
        || normalized.startsWith("itemgrip_")
        || normalized.endsWith("_itemgrip")
        || normalized.contains("itemgrip");
    }
  }

  private boolean shouldForceBlendInFromVisibleSource() {
    return !this.isPlaying && this.blendRemaining <= 0.0F && this.overlapCompatIdle && this.overlapClip != null && this.overlapArm != null;
  }

  private void debugCompatIdle(String phase, String extra) {
  }

  private String clipName(AnimationClip clip) {
    return clip == null ? "null" : clip.getName();
  }

  private Arm resolveVisibleSourceArm() {
    if (this.activeArm != null) {
      return this.activeArm;
    } else if (this.clipArmFilter && this.clipArm != null) {
      return this.clipArm;
    } else {
      return this.overlapCompatIdle && this.overlapArm != null ? this.overlapArm : null;
    }
  }

  private Matrix4f calculateMatrix(BoneTrack track, float time) {
    PoseHandler.Sample sample = this.sampleTrack(track, time, time, this.currentClip);
    return this.matrixFromSample(sample, this.currentClip != null && this.currentClip.isEffectActive("use_keyframes_v2", time));
  }

  private Matrix4f matrixFromKeyframe(Keyframe kf) {
    Vector3f pos = kf.sampledPosition(this.expressionTime);
    Vector3f euler = kf.sampledRotationEuler(this.expressionTime);
    Vector3f scl = kf.sampledScale(this.expressionTime);
    Quaternionf rot = this.quatFromEuler(euler, this.currentClip, this.currentTime);
    return new Matrix4f().translate(pos).rotate(rot).scale(scl);
  }

  private PoseHandler.Sample sampleTrack(BoneTrack track, float time, AnimationClip clip) {
    return this.sampleTrack(track, time, time, clip);
  }

  private PoseHandler.Sample sampleTrack(BoneTrack track, float time, float evalTime, AnimationClip clip) {
    TreeMap<Float, Keyframe> index = track.getTimeIndex();
    boolean useKeyframesV2 = clip != null && clip.isEffectActive("use_keyframes_v2", time);
    Keyframe prevPos = this.findPrevWithPosition(index, time);
    Keyframe nextPos = this.findNextWithPosition(index, time);
    Vector3f pos = this.sampleVectorChannel(
      prevPos, nextPos, time, evalTime, new Vector3f(0.0F, 0.0F, 0.0F), useKeyframesV2 ? (kf, t) -> kf.sampledPositionV2(t) : (kf, t) -> kf.sampledPosition(t)
    );
    Keyframe prevRot = this.findPrevWithRotation(index, time);
    Keyframe nextRot = this.findNextWithRotation(index, time);
    Quaternionf rot = this.sampleRotationChannel(index, prevRot, nextRot, time, evalTime, clip);
    Vector3f rotEulerV2 = useKeyframesV2 ? this.sampleRotationEulerChannelV2(index, prevRot, nextRot, time, evalTime) : null;
    Keyframe prevScale = this.findPrevWithScale(index, time);
    Keyframe nextScale = this.findNextWithScale(index, time);
    Vector3f scl = this.sampleVectorChannel(prevScale, nextScale, time, evalTime, new Vector3f(1.0F, 1.0F, 1.0F), (kf, t) -> kf.sampledScale(t));
    return new PoseHandler.Sample(pos, rot, scl, rotEulerV2);
  }

  private static String fmt(Vector3f v) {
    return v == null ? "null" : String.format(Locale.ROOT, "[%.3f, %.3f, %.3f]", v.x, v.y, v.z);
  }

  private static String fmt(Quaternionf q) {
    return q == null ? "null" : String.format(Locale.ROOT, "[%.5f, %.5f, %.5f, %.5f]", q.x, q.y, q.z, q.w);
  }

  private static String fmt(float value) {
    return String.format(Locale.ROOT, "%.3f", value);
  }

  private Keyframe findPrevWithPosition(TreeMap<Float, Keyframe> index, float time) {
    for (Float key = index.floorKey(time); key != null; key = index.lowerKey(key)) {
      Keyframe kf = index.get(key);
      if (kf != null && (kf.position() != null || kf.positionExpression() != null)) {
        return kf;
      }
    }

    return null;
  }

  private Keyframe findNextWithPosition(TreeMap<Float, Keyframe> index, float time) {
    for (Float key = index.ceilingKey(time); key != null; key = index.higherKey(key)) {
      Keyframe kf = index.get(key);
      if (kf != null && (kf.position() != null || kf.positionExpression() != null)) {
        return kf;
      }
    }

    return null;
  }

  private Keyframe findPrevWithRotation(TreeMap<Float, Keyframe> index, float time) {
    for (Float key = index.floorKey(time); key != null; key = index.lowerKey(key)) {
      Keyframe kf = index.get(key);
      if (kf != null && (kf.rotationEuler() != null || kf.rotationExpression() != null)) {
        return kf;
      }
    }

    return null;
  }

  private Keyframe findNextWithRotation(TreeMap<Float, Keyframe> index, float time) {
    for (Float key = index.ceilingKey(time); key != null; key = index.higherKey(key)) {
      Keyframe kf = index.get(key);
      if (kf != null && (kf.rotationEuler() != null || kf.rotationExpression() != null)) {
        return kf;
      }
    }

    return null;
  }

  private Keyframe findPrevWithScale(TreeMap<Float, Keyframe> index, float time) {
    for (Float key = index.floorKey(time); key != null; key = index.lowerKey(key)) {
      Keyframe kf = index.get(key);
      if (kf != null && (kf.scale() != null || kf.scaleExpression() != null)) {
        return kf;
      }
    }

    return null;
  }

  private Keyframe findNextWithScale(TreeMap<Float, Keyframe> index, float time) {
    for (Float key = index.ceilingKey(time); key != null; key = index.higherKey(key)) {
      Keyframe kf = index.get(key);
      if (kf != null && (kf.scale() != null || kf.scaleExpression() != null)) {
        return kf;
      }
    }

    return null;
  }

  private Vector3f sampleVectorChannel(
    Keyframe prev, Keyframe next, float time, float evalTime, Vector3f fallback, BiFunction<Keyframe, Float, Vector3f> getter
  ) {
    if (prev == null && next == null) {
      return new Vector3f(fallback);
    } else if (prev == null) {
      Vector3f v = getter.apply(next, evalTime);
      return v == null ? new Vector3f(fallback) : new Vector3f(v);
    } else if (next == null) {
      Vector3f v = getter.apply(prev, evalTime);
      return v == null ? new Vector3f(fallback) : new Vector3f(v);
    } else {
      Vector3f v1 = getter.apply(prev, evalTime);
      Vector3f v2 = getter.apply(next, evalTime);
      if (v1 == null && v2 == null) {
        return new Vector3f(fallback);
      } else if (v1 == null) {
        return new Vector3f(v2);
      } else if (v2 == null) {
        return new Vector3f(v1);
      } else {
        float t1 = prev.timeStamp();
        float t2 = next.timeStamp();
        float delta = t2 - t1;
        float progress = delta == 0.0F ? 0.0F : (time - t1) / delta;
        return new Vector3f(v1).lerp(v2, progress);
      }
    }
  }

  private Quaternionf sampleRotationChannel(TreeMap<Float, Keyframe> index, Keyframe prev, Keyframe next, float time, float evalTime, AnimationClip clip) {
    boolean useKeyframesV2 = clip != null && clip.isEffectActive("use_keyframes_v2", time);
    if (useKeyframesV2) {
      return this.sampleRotationChannelV2(index, prev, next, time, evalTime);
    } else if (prev == null && next == null) {
      return new Quaternionf();
    } else if (prev == null) {
      Vector3f euler = next.sampledRotationEuler(evalTime);
      return euler == null ? new Quaternionf() : this.quatFromEuler(euler, clip, time);
    } else if (next == null) {
      Vector3f euler = prev.sampledRotationEuler(evalTime);
      return euler == null ? new Quaternionf() : this.quatFromEuler(euler, clip, time);
    } else {
      Vector3f eulerPrev = prev.sampledRotationEuler(evalTime);
      Vector3f eulerNext = next.sampledRotationEuler(evalTime);
      if (eulerPrev == null && eulerNext == null) {
        return new Quaternionf();
      } else if (eulerPrev == null) {
        return this.quatFromEuler(eulerNext, clip, time);
      } else if (eulerNext == null) {
        return this.quatFromEuler(eulerPrev, clip, time);
      } else {
        float t1 = prev.timeStamp();
        float t2 = next.timeStamp();
        float delta = t2 - t1;
        float progress = delta == 0.0F ? 0.0F : (time - t1) / delta;
        progress = MathHelper.clamp(progress, 0.0F, 1.0F);
        Vector3f out = new Vector3f(
          lerpAngleDegrees(eulerPrev.x, eulerNext.x, progress),
          lerpAngleDegrees(eulerPrev.y, eulerNext.y, progress),
          lerpAngleDegrees(eulerPrev.z, eulerNext.z, progress)
        );
        return this.quatFromEuler(out, clip, time);
      }
    }
  }

  private Quaternionf sampleRotationChannelV2(TreeMap<Float, Keyframe> index, Keyframe prev, Keyframe next, float time, float evalTime) {
    Vector3f euler = this.sampleRotationEulerChannelV2(index, prev, next, time, evalTime);
    return euler == null ? new Quaternionf() : quatFromEulerV2(euler);
  }

  private Vector3f sampleRotationEulerChannelV2(TreeMap<Float, Keyframe> index, Keyframe prev, Keyframe next, float time, float evalTime) {
    if (prev == null && next == null) {
      return null;
    } else if (prev == null) {
      return next.sampledRotationPreEulerV2(evalTime);
    } else if (next == null) {
      return prev.sampledRotationPostEulerV2(evalTime);
    } else if (prev != next && !(Math.abs(prev.timeStamp() - next.timeStamp()) <= 1.0E-4F)) {
      float t1 = prev.timeStamp();
      float t2 = next.timeStamp();
      float delta = t2 - t1;
      float progress = delta == 0.0F ? 0.0F : (time - t1) / delta;
      progress = MathHelper.clamp(progress, 0.0F, 1.0F);
      String fromInterpolation = normalizeInterpolation(prev.interpolation());
      String toInterpolation = normalizeInterpolation(next.interpolation());
      if ("spherical_squad".equals(fromInterpolation) || "spherical_squad".equals(toInterpolation)) {
        Quaternionf rot = this.sampleRotationSphericalSquadV2(index, prev, next, evalTime, progress);
        return rot.getEulerAnglesXYZ(new Vector3f()).mul(57.29578F);
      } else if ("spherical_linear".equals(fromInterpolation) || "spherical_linear".equals(toInterpolation)) {
        Quaternionf from = quatFromEulerV2(prev.sampledRotationPostEulerV2(evalTime));
        Quaternionf to = quatFromEulerV2(next.sampledRotationPreEulerV2(evalTime));
        return from.slerp(to, progress).getEulerAnglesXYZ(new Vector3f()).mul(57.29578F);
      } else if (!"catmullrom".equals(fromInterpolation) && !"catmullrom".equals(toInterpolation)) {
        Vector3f from = prev.sampledRotationPostEulerV2(evalTime);
        Vector3f to = next.sampledRotationPreEulerV2(evalTime);
        if (from == null && to == null) {
          return null;
        } else if (from == null) {
          return to;
        } else {
          return to == null ? from : new Vector3f(from).lerp(to, progress);
        }
      } else {
        return this.sampleRotationCatmullRomEulerV2(index, prev, next, evalTime, progress);
      }
    } else {
      return prev.sampledRotationPreEulerV2(evalTime);
    }
  }

  private Quaternionf sampleRotationCatmullRomV2(TreeMap<Float, Keyframe> index, Keyframe prev, Keyframe next, float evalTime, float progress) {
    Vector3f euler = this.sampleRotationCatmullRomEulerV2(index, prev, next, evalTime, progress);
    return euler == null ? new Quaternionf() : quatFromEulerV2(euler);
  }

  private Vector3f sampleRotationCatmullRomEulerV2(TreeMap<Float, Keyframe> index, Keyframe prev, Keyframe next, float evalTime, float progress) {
    Keyframe beforePrev = this.findPrevWithRotation(index, prev.timeStamp() - 1.0E-4F);
    Keyframe afterNext = this.findNextWithRotation(index, next.timeStamp() + 1.0E-4F);
    Vector3f p0 = this.getRotationValueForSpline(beforePrev != null ? beforePrev : prev, true, evalTime);
    Vector3f p1 = this.getRotationValueForSpline(prev, false, evalTime);
    Vector3f p2 = this.getRotationValueForSpline(next, false, evalTime);
    Vector3f p3 = this.getRotationValueForSpline(afterNext != null ? afterNext : next, false, evalTime);
    return new Vector3f(
      splineCurve(p0.x, p1.x, p2.x, p3.x, progress), splineCurve(p0.y, p1.y, p2.y, p3.y, progress), splineCurve(p0.z, p1.z, p2.z, p3.z, progress)
    );
  }

  private Quaternionf sampleRotationSphericalSquadV2(TreeMap<Float, Keyframe> index, Keyframe prev, Keyframe next, float evalTime, float progress) {
    Keyframe beforePrev = this.findPrevWithRotation(index, prev.timeStamp() - 1.0E-4F);
    Keyframe afterNext = this.findNextWithRotation(index, next.timeStamp() + 1.0E-4F);
    Quaternionf q0 = quatFromEulerV2(this.getRotationValueForSpline(beforePrev != null ? beforePrev : prev, true, evalTime));
    Quaternionf q1 = quatFromEulerV2(this.getRotationValueForSpline(prev, false, evalTime));
    Quaternionf q2 = quatFromEulerV2(this.getRotationValueForSpline(next, false, evalTime));
    Quaternionf q3 = quatFromEulerV2(this.getRotationValueForSpline(afterNext != null ? afterNext : next, false, evalTime));
    return squad(q0, q1, q2, q3, progress);
  }

  private Vector3f getRotationValueForSpline(Keyframe keyframe, boolean useOffset, float evalTime) {
    if (keyframe == null) {
      return new Vector3f();
    } else {
      Vector3f value = useOffset ? keyframe.sampledRotationPostEulerV2(evalTime) : keyframe.sampledRotationPreEulerV2(evalTime);
      return value == null ? new Vector3f() : value;
    }
  }

  private static String normalizeInterpolation(String interpolation) {
    return interpolation != null && !interpolation.isBlank() ? interpolation.trim().toLowerCase(Locale.ROOT) : "linear";
  }

  private static float splineCurve(float y0, float y1, float y2, float y3, float alpha) {
    float v0 = (y2 - y0) * 0.5F;
    float v1 = (y3 - y1) * 0.5F;
    float t2 = alpha * alpha;
    float t3 = alpha * t2;
    float h1 = 2.0F * t3 - 3.0F * t2 + 1.0F;
    float h2 = -2.0F * t3 + 3.0F * t2;
    float h3 = t3 - 2.0F * t2 + alpha;
    float h4 = t3 - t2;
    return h1 * y1 + h2 * y2 + h3 * v0 + h4 * v1;
  }

  private static float lerpAngleDegrees(float a, float b, float t) {
    float delta = b - a;
    float abs = Math.abs(delta);
    if (abs > 180.0F && abs < 359.9999F) {
      delta -= Math.signum(delta) * 360.0F;
    }

    return a + delta * t;
  }

  private PoseHandler.Sample blendToIdentity(PoseHandler.Sample from, float t) {
    Vector3f pos = new Vector3f(from.pos).lerp(new Vector3f(0.0F, 0.0F, 0.0F), t);
    Quaternionf rot = new Quaternionf(from.rot).slerp(new Quaternionf(), t);
    Vector3f scl = new Vector3f(from.scl).lerp(new Vector3f(1.0F, 1.0F, 1.0F), t);
    Vector3f rotEulerV2 = from.rotEulerV2 == null ? null : new Vector3f(from.rotEulerV2).lerp(new Vector3f(), t);
    return new PoseHandler.Sample(pos, rot, scl, rotEulerV2);
  }

  private Quaternionf quatFromEuler(Vector3f eulerDeg, AnimationClip clip, float sampleTime) {
    float rx = (float)Math.toRadians(eulerDeg.x);
    float ry = (float)Math.toRadians(eulerDeg.y);
    float rz = (float)Math.toRadians(eulerDeg.z);
    if (this.javaBlock) {
      float rawX = (float)Math.toRadians(-eulerDeg.x);
      float rawY = (float)Math.toRadians(-eulerDeg.z);
      float rawZ = (float)Math.toRadians(-eulerDeg.y);
      return new Quaternionf().rotationXYZ(rawX, rawY, rawZ);
    } else {
      boolean forceXYZ = clip != null && (clip.isEffectActive("rotation_xyz", sampleTime) || clip.isEffectActive("rot_xyz", sampleTime));
      boolean forceZYX = clip != null && (clip.isEffectActive("rotation_zyx", sampleTime) || clip.isEffectActive("rot_zyx", sampleTime));
      String clipName = clip != null && clip.getName() != null ? clip.getName() : "";
      boolean useXYZ = clip != null && (clipName.contains("mace") || clipName.contains("trident") || clipName.contains("crossbow"));
      if (forceZYX) {
        useXYZ = false;
      } else if (forceXYZ) {
        useXYZ = true;
      }

      return useXYZ ? new Quaternionf().rotationXYZ(rx, ry, rz) : new Quaternionf().rotationZYX(rz, ry, rx);
    }
  }

  private static Quaternionf quatFromEulerV2(Vector3f eulerDeg) {
    if (eulerDeg == null) {
      return new Quaternionf();
    } else {
      float rx = (float)Math.toRadians(eulerDeg.x);
      float ry = (float)Math.toRadians(eulerDeg.y);
      float rz = (float)Math.toRadians(eulerDeg.z);
      return new Quaternionf().rotationXYZ(rx, ry, rz);
    }
  }

  private static Quaternionf squad(Quaternionf q0, Quaternionf q1, Quaternionf q2, Quaternionf q3, float t) {
    Quaternionf a = intermediate(q0, q1, q2);
    Quaternionf b = intermediate(q1, q2, q3);
    Quaternionf slerp1 = new Quaternionf(q1).slerp(q2, t);
    Quaternionf slerp2 = new Quaternionf(a).slerp(b, t);
    return slerp1.slerp(slerp2, 2.0F * t * (1.0F - t));
  }

  private static Quaternionf intermediate(Quaternionf q0, Quaternionf q1, Quaternionf q2) {
    Quaternionf a = new Quaternionf(q0);
    Quaternionf b = new Quaternionf(q2);
    if (q1.dot(a) < 0.0F) {
      a.mul(-1.0F);
    }

    if (q1.dot(b) < 0.0F) {
      b.mul(-1.0F);
    }

    Quaternionf q0Conj = new Quaternionf(a).conjugate();
    Quaternionf q1Conj = new Quaternionf(q1).conjugate();
    Quaternionf m0 = q0Conj.mul(new Quaternionf(q1));
    Quaternionf m1 = q1Conj.mul(new Quaternionf(b));
    Quaternionf m0Log = quaternionLog(m0);
    Quaternionf m1Log = quaternionLog(m1);
    Quaternionf sum = new Quaternionf(m0Log).sub(m1Log).mul(0.25F);
    Quaternionf exp = quaternionExp(sum);
    return new Quaternionf(q1).mul(exp);
  }

  private static Quaternionf quaternionLog(Quaternionf q) {
    double sin = Math.sqrt(q.x * q.x + q.y * q.y + q.z * q.z);
    double theta = Math.atan2(sin, q.w);
    Quaternionf result = new Quaternionf(q);
    if (sin > 5.0E-4) {
      result.mul((float)(theta / sin));
    }

    result.w = 0.0F;
    return result;
  }

  private static Quaternionf quaternionExp(Quaternionf q) {
    double theta = Math.sqrt(q.x * q.x + q.y * q.y + q.z * q.z);
    double cos = Math.cos(theta);
    Quaternionf result = new Quaternionf(q);
    if (cos < 0.9995 && theta > 1.0E-7) {
      result.mul((float)(Math.sin(theta) / theta));
    }

    result.w = (float)cos;
    return result;
  }

  private PoseHandler.Sample blendFromIdentity(PoseHandler.Sample to, float t) {
    Vector3f pos = new Vector3f(0.0F, 0.0F, 0.0F).lerp(to.pos, t);
    Quaternionf rot = new Quaternionf().slerp(to.rot, t);
    Vector3f scl = new Vector3f(1.0F, 1.0F, 1.0F).lerp(to.scl, t);
    Vector3f rotEulerV2 = to.rotEulerV2 == null ? null : new Vector3f(to.rotEulerV2).mul(t);
    return new PoseHandler.Sample(pos, rot, scl, rotEulerV2);
  }

  private PoseHandler.Sample blendBetweenSamples(PoseHandler.Sample from, PoseHandler.Sample to, float t) {
    Vector3f pos = new Vector3f(from.pos).lerp(to.pos, t);
    Quaternionf rot = new Quaternionf(from.rot).slerp(to.rot, t);
    Vector3f scl = new Vector3f(from.scl).lerp(to.scl, t);
    Vector3f rotEulerV2 = null;
    if (from.rotEulerV2 != null || to.rotEulerV2 != null) {
      Vector3f start = from.rotEulerV2 != null ? new Vector3f(from.rotEulerV2) : new Vector3f();
      Vector3f end = to.rotEulerV2 != null ? new Vector3f(to.rotEulerV2) : new Vector3f();
      rotEulerV2 = start.lerp(end, t);
    }

    return new PoseHandler.Sample(pos, rot, scl, rotEulerV2);
  }

  private PoseHandler.Sample rebaseSample(PoseHandler.Sample from, PoseHandler.Sample origin, PoseHandler.Sample target) {
    Vector3f posDelta = new Vector3f(target.pos).sub(origin.pos);
    Vector3f pos = new Vector3f(from.pos).add(posDelta);
    Quaternionf invOrigin = new Quaternionf(origin.rot).invert();
    Quaternionf rotDelta = invOrigin.mul(new Quaternionf(target.rot), new Quaternionf());
    Quaternionf rot = new Quaternionf(from.rot).mul(rotDelta).normalize();
    Vector3f scl = new Vector3f(target.scl);
    return new PoseHandler.Sample(pos, rot, scl, target.rotEulerV2);
  }

  private PoseHandler.Sample rebaseSampleForCurrentClip(
    String boneName, PoseHandler.Sample from, PoseHandler.Sample origin, PoseHandler.Sample target, float evalTime
  ) {
    if (this.shouldBypassRebaseForBone(boneName)) {
      return target;
    } else {
      PoseHandler.Sample rebased = this.rebaseSample(from, origin, target);
      if (this.rebaseReturnToOrigin && this.currentClip != null) {
        float progress = this.resolveRebaseReturnProgress(this.currentClip, evalTime);
        if (progress <= 0.0F) {
          return rebased;
        } else {
          return progress >= 1.0F ? target : this.blendBetweenSamples(rebased, target, progress);
        }
      } else {
        return rebased;
      }
    }
  }

  private boolean shouldBypassRebaseForBone(String boneName) {
    if (boneName != null && !boneName.isBlank()) {
      String normalized = boneName.toLowerCase(Locale.ROOT);
      return normalized.contains("eyelid")
        || normalized.contains("pupil")
        || normalized.startsWith("eye_")
        || normalized.endsWith("_eye")
        || normalized.equals("eye")
        || normalized.contains("fin_")
        || normalized.endsWith("_fin");
    } else {
      return false;
    }
  }

  private float resolveRebaseReturnProgress(AnimationClip clip, float evalTime) {
    if (clip == null) {
      return 0.0F;
    } else {
      float length = clip.getLength();
      if (length <= 0.0F) {
        return 1.0F;
      } else {
        float start = Math.max(0.0F, Math.min(this.rebaseStartTime, length));
        if (evalTime <= start) {
          return 0.0F;
        } else {
          float duration = Math.max(1.0E-4F, length - start);
          float rawProgress = MathHelper.clamp((evalTime - start) / duration * this.rebaseReturnSpeedMultiplier, 0.0F, 1.0F);
          return this.easeOutCubic(rawProgress);
        }
      }
    }
  }

  private float easeOutCubic(float value) {
    float t = MathHelper.clamp(value, 0.0F, 1.0F);
    float inv = 1.0F - t;
    return 1.0F - inv * inv * inv;
  }

  private Matrix4f matrixFromSample(PoseHandler.Sample sample, boolean useKeyframesV2) {
    Vector3f pos = new Vector3f(sample.pos);
    if (!useKeyframesV2 && this.javaBlock) {
      pos.set(-pos.x, -pos.z, -pos.y);
    } else if (!useKeyframesV2 && this.swapTranslationYZ) {
      pos.set(pos.x, pos.z, pos.y);
    }

    pos.x += 0.0F;
    pos.z += 0.0F;
    Matrix4f transform = new Matrix4f().translate(pos);
    if (useKeyframesV2 && sample.rotEulerV2 != null) {
      float rx = (float)Math.toRadians(sample.rotEulerV2.x);
      float ry = (float)Math.toRadians(sample.rotEulerV2.y);
      float rz = (float)Math.toRadians(sample.rotEulerV2.z);
      transform.rotateXYZ(rx, ry, rz);
    } else {
      transform.rotate(sample.rot);
    }

    transform.scale(sample.scl);
    if (!useKeyframesV2 && this.mirrorX) {
      Matrix4f mirror = new Matrix4f().scale(-1.0F, 1.0F, 1.0F);
      transform = new Matrix4f(mirror).mul(transform).mul(mirror);
    }

    return transform;
  }

  private void clearTransforms(Map<String, ModelPart> partsMap) {
    if (partsMap != null && !partsMap.isEmpty()) {
      if (this.currentClip == null) {
        for (ModelPart part : partsMap.values()) {
          this.clearPartTransform(part);
        }
      } else {
        for (String boneName : this.currentClip.getTracks().keySet()) {
          if (!this.isPlaying || this.activeArm == null || this.isBoneForArm(boneName, this.activeArm)) {
            ModelPart part = partsMap.get(boneName);
            this.clearPartTransform(part);
          }
        }
      }
    }
  }

  private void clearTransformsForClipArm(Map<String, ModelPart> partsMap) {
    if (this.currentClip != null) {
      for (String boneName : this.currentClip.getTracks().keySet()) {
        if (!this.clipArmFilter || this.isBoneForArm(boneName, this.clipArm)) {
          ModelPart part = partsMap.get(boneName);
          this.clearPartTransform(part);
        }
      }
    }
  }

  private void clearTransformsForArm(Map<String, ModelPart> partsMap, Arm arm) {
    if (this.currentClip != null && arm != null) {
      for (String boneName : this.currentClip.getTracks().keySet()) {
        if (this.isBoneForArm(boneName, arm)) {
          ModelPart part = partsMap.get(boneName);
          this.clearPartTransform(part);
        }
      }
    }
  }

  private Map<String, PoseHandler.PartPoseSnapshot> capturePartSnapshots(Map<String, ModelPart> partsMap) {
    Map<String, PoseHandler.PartPoseSnapshot> snapshots = new HashMap<>();
    if (partsMap != null && !partsMap.isEmpty()) {
      for (Entry<String, ModelPart> entry : partsMap.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          snapshots.put(entry.getKey(), PoseHandler.PartPoseSnapshot.of(entry.getValue()));
        }
      }

      return snapshots;
    } else {
      return snapshots;
    }
  }

  private void applyV2ToPart(ModelPart part, PoseHandler.PartPoseSnapshot base, PoseHandler.Sample sample) {
    if (part != null && sample != null) {
      PoseHandler.PartPoseSnapshot snapshot = base != null ? base : PoseHandler.PartPoseSnapshot.of(part);
      Vector3f pos = sample.pos != null ? sample.pos : new Vector3f();
      Vector3f rotEuler = sample.rotEulerV2 != null ? sample.rotEulerV2 : new Vector3f();
      part.pivotX = snapshot.x + pos.x;
      part.pivotY = snapshot.y + pos.y;
      part.pivotZ = snapshot.z + pos.z;
      part.pitch = snapshot.xRot + (float)Math.toRadians(rotEuler.x);
      part.yaw = snapshot.yRot + (float)Math.toRadians(rotEuler.y);
      part.roll = snapshot.zRot + (float)Math.toRadians(rotEuler.z);
      part.xScale = snapshot.xScale * sample.scl.x;
      part.yScale = snapshot.yScale * sample.scl.y;
      part.zScale = snapshot.zScale * sample.scl.z;
      this.clearPartTransform(part);
      if (((Object)part) instanceof TransformablePart transformable) {
        transformable.punchy$setDirectPoseBase(snapshot.x, snapshot.y, snapshot.z, snapshot.xRot, snapshot.yRot, snapshot.zRot);
      }
    }
  }

  public Arm getActiveArm() {
    return this.activeArm;
  }

  private void clearPartTransform(ModelPart part) {
    if (part != null && ((Object)part) instanceof TransformablePart transformable) {
      transformable.punchy$setExplicitTransform(null);
      transformable.punchy$clearDirectPoseBase();
    }
  }

  private void clearArmBlend() {
    this.leftArmBlendRemaining = 0.0F;
    this.leftArmBlendPrevRemaining = 0.0F;
    this.rightArmBlendRemaining = 0.0F;
    this.rightArmBlendPrevRemaining = 0.0F;
  }

  private void tickArmBlend(float animDelta) {
    if (this.isPlaying && this.currentClip != null) {
      if (this.leftArmBlendRemaining > 0.0F) {
        this.leftArmBlendPrevRemaining = this.leftArmBlendRemaining;
        this.leftArmBlendRemaining = Math.max(0.0F, this.leftArmBlendRemaining - animDelta / 1.0F);
      }

      if (this.rightArmBlendRemaining > 0.0F) {
        this.rightArmBlendPrevRemaining = this.rightArmBlendRemaining;
        this.rightArmBlendRemaining = Math.max(0.0F, this.rightArmBlendRemaining - animDelta / 1.0F);
      }
    }
  }

  private float resolveArmBlendInT(Arm arm, float partialTicks) {
    float remaining = this.getArmBlendRemaining(arm);
    if (remaining <= 0.0F) {
      return 1.0F;
    } else {
      float prevRemaining = this.getArmBlendPrevRemaining(arm);
      float blendRem = MathHelper.lerp(partialTicks, prevRemaining, remaining);
      float t = 1.0F - blendRem / Math.max(1.0E-4F, 0.2F);
      return this.applyBlendInEasing(t);
    }
  }

  private float applyBlendInEasing(float t) {
    return switch (this.blendInEasing) {
      case BACK -> Easing.easeInBack(t);
      case SMOOTH -> Easing.smoothStep(t);
      case STRONG_OUT_BACK -> Easing.easeOutBackStrong(t);
    };
  }

  private void tickArmTuningSuppression(float deltaSeconds) {
    this.prevArmTuningSuppressAlpha = this.armTuningSuppressAlpha;
    boolean equipClip = this.isPlaying && this.isEquipClip(this.currentClip);
    boolean disableArmTuning = this.isPlaying
      && this.currentClip != null
      && this.currentClip.hasEffectAny("disable_arm_tuning")
      && this.currentClip.isEffectActive("disable_arm_tuning", this.currentTime);
    if (this.isWalkOnWaterClip(this.currentClip)) {
      disableArmTuning = false;
    }

    if (equipClip) {
      String name = this.currentClip != null ? this.currentClip.getName() : "";
      String key = name == null ? "" : name.toLowerCase(Locale.ROOT);
      if (key.equals("hand_in") || key.startsWith("hand_in_")) {
        if (disableArmTuning) {
          this.armTuningSuppressAlpha = 1.0F;
          this.prevArmTuningSuppressAlpha = 1.0F;
        } else {
          this.clearArmTuningSuppression();
        }

        return;
      }
    }

    boolean overlapDisableArmTuning = this.overlapCompatIdle
      && this.overlapClip != null
      && this.overlapClip.hasEffectAny("disable_arm_tuning")
      && this.overlapClip.isEffectActive("disable_arm_tuning", this.overlapTime);
    if (this.isWalkOnWaterClip(this.overlapClip)) {
      overlapDisableArmTuning = false;
    }

    disableArmTuning = disableArmTuning || overlapDisableArmTuning;
    boolean keepArmTuning = this.isArmTuningKeepActive(this.currentTime);
    if (keepArmTuning && !disableArmTuning) {
      this.clearArmTuningSuppression();
    } else {
      boolean shouldSuppress = this.isPlaying && this.currentClip != null && (!equipClip || disableArmTuning) || overlapDisableArmTuning;
      float target = shouldSuppress ? 1.0F : 0.0F;
      float duration = shouldSuppress ? 0.18F : 0.48F;
      float step = duration <= 0.0F ? 1.0F : deltaSeconds / duration;
      step = MathHelper.clamp(step, 0.0F, 1.0F);
      this.armTuningSuppressAlpha = MathHelper.lerp(step, this.armTuningSuppressAlpha, target);
    }
  }

  private void clearArmTuningSuppression() {
    this.armTuningSuppressAlpha = 0.0F;
    this.prevArmTuningSuppressAlpha = 0.0F;
  }

  private boolean isArmTuningKeepActive(float time) {
    if (this.isPlaying && this.currentClip != null) {
      boolean timelineKeep = this.currentClip.hasEffectAny("keep_arm_tuning") && this.currentClip.isEffectActive("keep_arm_tuning", time);
      if (timelineKeep) {
        return true;
      } else {
        return this.overlapCompatIdle
            && this.overlapClip != null
            && this.overlapClip.hasEffectAny("keep_arm_tuning")
            && this.overlapClip.isEffectActive("keep_arm_tuning", this.overlapTime)
          ? true
          : this.isCompatKeepArmTuningActive(time);
      }
    } else {
      return this.overlapCompatIdle
        && this.overlapClip != null
        && this.overlapClip.hasEffectAny("keep_arm_tuning")
        && this.overlapClip.isEffectActive("keep_arm_tuning", this.overlapTime);
    }
  }

  private boolean isCompatKeepArmTuningActive(float time) {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc != null && mc.player != null) {
      ClientPlayerEntity player = mc.player;
      if (this.activeArm == null) {
        return this.hasCompatKeepArmTuning(player, Arm.LEFT) || this.hasCompatKeepArmTuning(player, Arm.RIGHT);
      } else if (this.hasCompatKeepArmTuning(player, this.activeArm)) {
        return true;
      } else if (this.isDualHandedActive(time)) {
        Arm other = this.activeArm == Arm.LEFT ? Arm.RIGHT : Arm.LEFT;
        return this.hasCompatKeepArmTuning(player, other);
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private boolean hasCompatKeepArmTuning(ClientPlayerEntity player, Arm arm) {
    ToolTuning.Profile profile = this.resolveCompatProfileForArm(player, arm);
    return profile != null && Boolean.TRUE.equals(profile.keepArmTuning);
  }

  private boolean isCompatKeepTriggerArmTuningActive(float time, Arm arm) {
    if (!this.isPlaying || this.currentClip == null || arm == null) {
      return false;
    } else if (this.latchedKeepTriggerArmTuning && this.latchedTriggerArm != null) {
      return arm == this.latchedTriggerArm;
    } else {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc != null && mc.player != null) {
        ClientPlayerEntity player = mc.player;
        ToolTuning.Profile profile = this.resolveCompatProfileForArm(player, arm);
        Arm triggerArm = this.activeArm != null ? this.activeArm : PunchyAnimationManager.getSourceArm();
        return profile != null && Boolean.TRUE.equals(profile.keepTriggerArmTuning) && triggerArm != null && arm == triggerArm;
      } else {
        return false;
      }
    }
  }

  private void latchCompatKeepTriggerArmState() {
    this.latchedKeepTriggerArmTuning = false;
    this.latchedTriggerArm = null;
    if (this.isPlaying && this.currentClip != null) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc != null && mc.player != null) {
        Arm triggerArm = this.activeArm != null ? this.activeArm : PunchyAnimationManager.getSourceArm();
        if (triggerArm != null) {
          ToolTuning.Profile profile = this.resolveCompatProfileForArm(mc.player, triggerArm);
          if (profile != null && Boolean.TRUE.equals(profile.keepTriggerArmTuning)) {
            this.latchedKeepTriggerArmTuning = true;
            this.latchedTriggerArm = triggerArm;
          }
        }
      }
    }
  }

  private ToolTuning.Profile resolveCompatProfileForArm(ClientPlayerEntity player, Arm arm) {
    if (player != null && arm != null) {
      boolean mainRight = player.getMainArm() == Arm.RIGHT;
      ItemStack baseStack = arm == Arm.RIGHT
        ? (mainRight ? player.getMainHandStack() : player.getOffHandStack())
        : (mainRight ? player.getOffHandStack() : player.getMainHandStack());
      ItemStack stack = PunchyAnimationManager.resolveRenderStack(player, arm, baseStack);
      boolean left = arm == Arm.LEFT;
      VanillaFirstPersonItemLayer.ToolKind fallbackKind = stack != null && !stack.isEmpty()
        ? VanillaFirstPersonItemLayer.ToolKind.INGREDIENT
        : VanillaFirstPersonItemLayer.ToolKind.EMPTY_HAND;
      VanillaFirstPersonItemLayer.ToolKind kind = ToolKindResolver.resolveItemKind(stack, fallbackKind);
      return ToolTuning.resolveProfile(stack, kind, left);
    } else {
      return null;
    }
  }

  private float getArmBlendRemaining(Arm arm) {
    return arm == Arm.LEFT ? this.leftArmBlendRemaining : this.rightArmBlendRemaining;
  }

  private float getArmBlendPrevRemaining(Arm arm) {
    return arm == Arm.LEFT ? this.leftArmBlendPrevRemaining : this.rightArmBlendPrevRemaining;
  }

  private void setArmBlendRemaining(Arm arm, float value) {
    if (arm == Arm.LEFT) {
      this.leftArmBlendRemaining = value;
    } else {
      this.rightArmBlendRemaining = value;
    }
  }

  private void setArmBlendPrevRemaining(Arm arm, float value) {
    if (arm == Arm.LEFT) {
      this.leftArmBlendPrevRemaining = value;
    } else {
      this.rightArmBlendPrevRemaining = value;
    }
  }

  private boolean isBoneForArm(String boneName, Arm arm) {
    if (boneName == null) {
      return true;
    } else {
      boolean isLeft = this.isLeftBone(boneName);
      boolean isRight = this.isRightBone(boneName);
      if (!isLeft && !isRight) {
        return true;
      } else {
        return arm == Arm.LEFT ? isLeft : isRight;
      }
    }
  }

  private Arm resolveBoneArm(String boneName) {
    if (boneName == null) {
      return null;
    } else {
      boolean isLeft = this.isLeftBone(boneName);
      boolean isRight = this.isRightBone(boneName);
      if (isLeft && !isRight) {
        return Arm.LEFT;
      } else {
        return isRight && !isLeft ? Arm.RIGHT : null;
      }
    }
  }

  private boolean isLeftBone(String name) {
    return name.startsWith("left_") || name.endsWith("_left");
  }

  private boolean isRightBone(String name) {
    return name.startsWith("right_") || name.endsWith("_right");
  }

  private String oppositeBoneName(String name) {
    if (name.startsWith("left_")) {
      return "right_" + name.substring("left_".length());
    } else if (name.startsWith("right_")) {
      return "left_" + name.substring("right_".length());
    } else if (name.endsWith("_left")) {
      return name.substring(0, name.length() - "_left".length()) + "_right";
    } else {
      return name.endsWith("_right") ? name.substring(0, name.length() - "_right".length()) + "_left" : name;
    }
  }

  private boolean isDualHandedActive(float time) {
    return this.isDualHandedActive(this.currentClip, time);
  }

  private boolean isDualHandedActive(AnimationClip clip, float time) {
    if (this.ignoreDualHanded || clip == null) {
      return false;
    } else {
      return !PunchyAnimationManager.isDualHandedActive(clip, time) ? false : this.isConditionalOffhandWindowActive(clip, time);
    }
  }

  private boolean isConditionalOffhandWindowActive(AnimationClip clip, float time) {
    if (clip == null) {
      return false;
    } else if (this.isRealOffhandEmpty()) {
      return true;
    } else {
      float lastStart = this.resolveLastOffhandStartTime(clip, time);
      float lastStop = clip.getLastEffectTime("stop_if_offhand_item", time);
      boolean hasStart = !Float.isNaN(lastStart);
      boolean hasStop = !Float.isNaN(lastStop);
      if (!hasStart && !hasStop) {
        return true;
      } else {
        return !hasStart ? !hasStop : !hasStop || lastStart > lastStop;
      }
    }
  }

  private float resolveLastOffhandStartTime(AnimationClip clip, float time) {
    if (clip == null) {
      return 0.0F / 0.0F;
    } else {
      float canonical = clip.getLastEffectTime("start_here_if_off_hand_item", time);
      float alias = clip.getLastEffectTime("start_if_offhand_item", time);
      if (Float.isNaN(canonical)) {
        return alias;
      } else {
        return Float.isNaN(alias) ? canonical : Math.max(canonical, alias);
      }
    }
  }

  private float resolveFirstOffhandStartTime(AnimationClip clip) {
    if (clip == null) {
      return 0.0F / 0.0F;
    } else {
      float first = 0.0F / 0.0F;

      for (Entry<Float, Set<String>> entry : clip.getTimelineEffects().entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          for (String effect : entry.getValue()) {
            if (effect != null) {
              String normalized = effect.trim().toLowerCase(Locale.ROOT);
              if ("start_here_if_off_hand_item".equals(normalized) || "start_if_offhand_item".equals(normalized)) {
                return entry.getKey();
              }
            }
          }
        }
      }

      return first;
    }
  }

  private float resolveConditionalDualStartTime(AnimationClip clip) {
    if (clip == null || this.isRealOffhandEmpty()) {
      return 0.0F;
    } else if (!PunchyAnimationManager.hasAnyDualHandedEffect(clip)) {
      return 0.0F;
    } else {
      float start = this.resolveFirstOffhandStartTime(clip);
      if (!Float.isNaN(start) && !(start <= 0.0F)) {
        float length = clip.getLength();
        if (length <= 0.0F) {
          return 0.0F;
        } else {
          return clip.isLoop() ? start % length : Math.min(start, length);
        }
      } else {
        return 0.0F;
      }
    }
  }

  public static enum BlendInEasing {
    BACK,
    SMOOTH,
    STRONG_OUT_BACK;

    private BlendInEasing() {
    }
  }

  private static class PartPoseSnapshot {
    final float x;
    final float y;
    final float z;
    final float xRot;
    final float yRot;
    final float zRot;
    final float xScale;
    final float yScale;
    final float zScale;

    private PartPoseSnapshot(float x, float y, float z, float xRot, float yRot, float zRot, float xScale, float yScale, float zScale) {
      this.x = x;
      this.y = y;
      this.z = z;
      this.xRot = xRot;
      this.yRot = yRot;
      this.zRot = zRot;
      this.xScale = xScale;
      this.yScale = yScale;
      this.zScale = zScale;
    }

    private static PoseHandler.PartPoseSnapshot of(ModelPart part) {
      return new PoseHandler.PartPoseSnapshot(
        part.pivotX,
        part.pivotY,
        part.pivotZ,
        part.pitch,
        part.yaw,
        part.roll,
        part.xScale,
        part.yScale,
        part.zScale
      );
    }
  }

  private static class Sample {
    final Vector3f pos;
    final Quaternionf rot;
    final Vector3f scl;
    final Vector3f rotEulerV2;

    private Sample(Vector3f pos, Quaternionf rot, Vector3f scl, Vector3f rotEulerV2) {
      this.pos = pos;
      this.rot = rot;
      this.scl = scl;
      this.rotEulerV2 = rotEulerV2 != null ? new Vector3f(rotEulerV2) : null;
    }

    private static PoseHandler.Sample identity() {
      return new PoseHandler.Sample(new Vector3f(), new Quaternionf(), new Vector3f(1.0F, 1.0F, 1.0F), null);
    }
  }
}
