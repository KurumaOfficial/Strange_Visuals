package ru.method.linkenvisuals.punchy.client.animation;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.resource.ResourceManager;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import ru.method.linkenvisuals.punchy.client.PunchyClient;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.animation.io.PunchyAnimationLoader;
import ru.method.linkenvisuals.punchy.client.render.UseAnimationSuppressor;
import ru.method.linkenvisuals.punchy.client.state.ConsumeStateMachine;
import ru.method.linkenvisuals.punchy.client.state.HandEquipStateMachine;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public class PunchyAnimationManager {
  private static final String EFFECT_DUAL_HANDED = "dual_handed";
  private static final String EFFECT_DUAL_HANDED_IF_HAS_OFF_ITEM = "dual_handed_if_has_off_item";
  private static final String EFFECT_START_WITH_OFFHAND = "start_here_if_off_hand_item";
  private static final String EFFECT_START_WITH_OFFHAND_ALIAS = "start_if_offhand_item";
  private static final String EFFECT_STOP_WITH_OFFHAND = "stop_if_offhand_item";
  public static final PoseHandler POSE_HANDLER = new PoseHandler();
  public static final PoseHandler SWIM_HANDLER = new PoseHandler();
  public static AnimationClip PUNCH_CLIP;
  public static AnimationClip INTERACT_CLIP;
  public static AnimationClip USE_BOW_RIGHT_CLIP;
  public static AnimationClip USE_BOW_LEFT_CLIP;
  public static AnimationClip ATTACK_CLIP;
  public static AnimationClip ATTACK_SPEAR_CLIP;
  public static AnimationClip ATTACK_TRIDENT_CLIP;
  public static AnimationClip ATTACK_MACE_CLIP;
  public static AnimationClip USE_SPEAR_POSE_1;
  public static AnimationClip USE_SPEAR_POSE_2;
  public static AnimationClip USE_SPEAR_POSE_3_RIGHT;
  public static AnimationClip USE_SPEAR_POSE_3_LEFT;
  public static AnimationClip USE_SHIELD_RIGHT_CLIP;
  public static AnimationClip USE_SHIELD_LEFT_CLIP;
  public static AnimationClip USE_CROSSBOW_RIGHT_CLIP;
  public static AnimationClip USE_CROSSBOW_LEFT_CLIP;
  public static AnimationClip USE_CROSSBOW_SHOT_CLIP;
  public static AnimationClip USE_TRIDENT_CLIP;
  public static AnimationClip USE_TRIDENT_THROW_CLIP;
  public static AnimationClip USE_EAT_CLIP;
  public static AnimationClip USE_DRINK_CLIP;
  public static AnimationClip SWIMING_CLIP;
  public static AnimationClip SWIMING_ABOVE_CLIP;
  public static AnimationClip ROWING_CLIP;
  public static AnimationClip ROWING_BACK_CLIP;
  public static AnimationClip FALLING_IN_WATER_CLIP;
  public static AnimationClip USE_TRIDENT_THROW_LOYALTY_CLIP;
  public static AnimationClip USE_TRIDENT_THROW_RIPTIDE_CLIP;
  public static AnimationClip MINING_FORWARD_CLIP;
  public static AnimationClip MINING_SIDEWAYS_CLIP;
  public static AnimationClip MINING_DIGGING_CLIP;
  public static AnimationClip MINING_USE_FORWARD_CLIP;
  public static AnimationClip MINING_USE_DIGGING_CLIP;
  public static AnimationClip PUT_OUT_FIRE_CLIP;
  public static AnimationClip HAND_IN_CLIP;
  public static AnimationClip HAND_OUT_CLIP;
  public static AnimationClip WAKE_UP_CLIP;
  public static float ANIMATION_SPEED = 5.5F;
  private static final EnumMap<Arm, PunchyAnimationManager.ItemOverrideState> ITEM_OVERRIDES = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, PunchyAnimationManager.EquipOverrideState> EQUIP_OVERRIDES = new EnumMap<>(Arm.class);
  private static Arm activeSourceArm;
  private static AnimationClip lastSoundClip;
  private static float lastSoundTime;
  public static boolean SOUND_ENABLED = false;
  private static boolean suppressOffhandForAttack;
  private static AnimationClip suppressOffhandClip;
  private static final Map<String, AnimationClip> ALL_CLIPS = new HashMap<>();
  private static final Map<String, LinkedHashMap<String, AnimationClip>> ALL_CLIP_VARIANTS = new HashMap<>();
  private static final Map<String, List<String>> TYPE_CLIP_ALIASES = buildTypeClipAliases();
  private static final Map<String, PunchyAnimationManager.ClipResolution> CLIP_RESOLUTION_CACHE = new HashMap<>();
  private static final String LEFT_SWITCH_PREFIX = "left_switch_item_";
  private static final String RIGHT_SWITCH_PREFIX = "right_switch_item_";
  private static final String HIDE_LEFT_SWITCH_PREFIX = "hide_left_switch_item_";
  private static final String HIDE_RIGHT_SWITCH_PREFIX = "hide_right_switch_item_";
  private static final String SHOW_LEFT_SWITCH = "show_left_switch_item";
  private static final String SHOW_RIGHT_SWITCH = "show_right_switch_item";
  private static final String SHOW_LEFT_SWITCH_PREFIX = "show_left_switch_item_";
  private static final String SHOW_RIGHT_SWITCH_PREFIX = "show_right_switch_item_";
  private static final String HIDE_ITEM_EFFECT = "hide_item";
  private static final long MIX_RELOAD_DEBOUNCE_NANOS = 150000000L;
  private static boolean MIX_RELOAD_PENDING = false;
  private static long MIX_RELOAD_DEADLINE_NANOS = 0L;

  public PunchyAnimationManager() {
  }

  private static Map<String, List<String>> buildTypeClipAliases() {
    Map<String, List<String>> aliases = new HashMap<>();
    aliases.put(normalizeTypeKey("attack"), List.of("attack"));
    aliases.put(normalizeTypeKey("mining"), List.of("mining", "mining_foward", "mining_forward", "mining_sideways", "mining_digging"));
    aliases.put(normalizeTypeKey("mining_v2"), List.of("mining", "mining_foward", "mining_forward", "mining_sideways", "mining_digging"));
    aliases.put(
      normalizeTypeKey("useItem"), List.of("use_item", "useitem", "interaction", "interact", "mining_use_foward", "mining_use_forward", "mining_use_digging")
    );
    aliases.put(normalizeTypeKey("interaction"), List.of("interaction", "interact", "use_item", "useitem"));
    aliases.put(
      normalizeTypeKey("spear_charge"),
      List.of(
        "use_spear_pose_1",
        "use_spear_pose_1_left",
        "use_spear_pose_1_right",
        "use_spear_pose_2",
        "use_spear_pose_2_left",
        "use_spear_pose_2_right",
        "use_spear_pose_3",
        "use_spear_pose_3_left",
        "use_spear_pose_3_right"
      )
    );
    aliases.put(normalizeTypeKey("inspect"), List.of("inspect"));
    aliases.put(normalizeTypeKey("hand_in"), List.of("hand_in", "handin"));
    aliases.put(normalizeTypeKey("hand_out"), List.of("hand_out", "handout"));
    aliases.put(normalizeTypeKey("falling"), List.of("falling"));
    aliases.put(normalizeTypeKey("triggerable"), List.of("triggerable"));
    aliases.put(normalizeTypeKey("use_shield"), List.of("use_shield"));
    aliases.put(normalizeTypeKey("use_bow"), List.of("use_bow"));
    aliases.put(normalizeTypeKey("use_crossbow"), List.of("use_crossbow"));
    aliases.put(normalizeTypeKey("use_crossbow_shot"), List.of("use_crossbow_shot"));
    aliases.put(normalizeTypeKey("useEat"), List.of("use_eat", "useeat"));
    aliases.put(normalizeTypeKey("useDrink"), List.of("use_drink", "usedrink"));
    aliases.put(normalizeTypeKey("idle"), List.of("idle"));
    return aliases;
  }

  public static void loadAnimations(ResourceManager manager) {
    ALL_CLIPS.clear();
    ALL_CLIP_VARIANTS.clear();
    CLIP_RESOLUTION_CACHE.clear();
    SOUND_ENABLED = false;
    lastSoundClip = null;
    lastSoundTime = 0.0F;
    POSE_HANDLER.stopImmediateWithBlendOut();
    SWIM_HANDLER.stopImmediateWithBlendOut();
    Map<String, LinkedHashMap<String, AnimationClip>> loadedVariants = PunchyAnimationLoader.loadAllWithPackVariants(manager);

    for (Entry<String, LinkedHashMap<String, AnimationClip>> entry : loadedVariants.entrySet()) {
      if (entry != null && entry.getKey() != null && entry.getValue() != null && !entry.getValue().isEmpty()) {
        LinkedHashMap<String, AnimationClip> variants = new LinkedHashMap<>();

        for (Entry<String, AnimationClip> variant : entry.getValue().entrySet()) {
          if (variant != null && variant.getKey() != null && variant.getValue() != null) {
            if (!variant.getValue().getSoundEffects().isEmpty()) {
              SOUND_ENABLED = true;
            }

            variants.put(variant.getKey(), AnimationClip.copyOf(variant.getValue()));
          }
        }

        if (!variants.isEmpty()) {
          ALL_CLIP_VARIANTS.put(entry.getKey(), variants);
          AnimationClip merged = variants.get("punchy_default");
          if (merged == null) {
            merged = variants.values().iterator().next();
          }

          if (merged != null) {
            ALL_CLIPS.put(entry.getKey(), AnimationClip.copyOf(merged));
          }
        }
      }
    }

    assignKnownClips();
  }

  public static List<String> getMixPackAnimationNames() {
    return PunchyTuningConfig.getMixPackSlotIds();
  }

  public static String getMixPackEntryLabel(String entryId) {
    return PunchyTuningConfig.getMixPackSlotLabel(entryId);
  }

  public static List<PunchyAnimationManager.PackOption> getMixPackOptions(String animationName) {
    List<String> optionIds = PunchyTuningConfig.getMixPackSlotOptionIds(animationName);
    if (optionIds != null && !optionIds.isEmpty()) {
      List<PunchyAnimationManager.PackOption> options = new ArrayList<>();

      for (String optionId : optionIds) {
        if (!"punchy_default".equals(optionId)) {
          options.add(new PunchyAnimationManager.PackOption(optionId, packOptionLabel(optionId)));
        }
      }

      return options;
    } else {
      return List.of();
    }
  }

  public static String getSelectedMixPackOption(String animationName) {
    return PunchyTuningConfig.getMixPackSelectedOption(animationName);
  }

  public static boolean selectMixPackOption(String animationName, String optionId) {
    boolean changed = PunchyTuningConfig.setMixPackSelection(animationName, optionId);
    if (!changed) {
      return false;
    } else {
      scheduleMixReload();
      return true;
    }
  }

  public static List<String> getMixPackEntryTypes(String animationName) {
    return PunchyTuningConfig.getMixPackSlotEntryTypes(animationName);
  }

  public static List<String> getMixPackExpandableEntryTypes(String animationName) {
    return PunchyTuningConfig.getMixPackExpandableEntryTypes(animationName);
  }

  public static List<PunchyAnimationManager.PackOption> getMixPackTypeOptions(String animationName, String entryType) {
    List<String> optionIds = PunchyTuningConfig.getMixPackSlotEntryTypeOptionIds(animationName, entryType);
    if (optionIds == null) {
      return List.of();
    } else {
      List<String> normalizedOptionIds = new ArrayList<>(optionIds);
      String selectedMain = getSelectedMixPackOption(animationName);
      if (selectedMain != null && !selectedMain.isBlank() && !normalizedOptionIds.contains(selectedMain)) {
        normalizedOptionIds.add(0, selectedMain);
      }

      if (normalizedOptionIds.isEmpty()) {
        return List.of();
      } else {
        List<PunchyAnimationManager.PackOption> options = new ArrayList<>();

        for (String optionId : normalizedOptionIds) {
          if (!"punchy_default".equals(optionId)) {
            options.add(new PunchyAnimationManager.PackOption(optionId, packOptionLabel(optionId)));
          }
        }

        return options;
      }
    }
  }

  public static String getSelectedMixPackTypeOption(String animationName, String entryType) {
    return PunchyTuningConfig.getMixPackSelectedEntryTypeOption(animationName, entryType);
  }

  public static boolean hasExplicitMixPackTypeOption(String animationName, String entryType) {
    return PunchyTuningConfig.hasMixPackEntryTypeOverride(animationName, entryType);
  }

  public static boolean selectMixPackTypeOption(String animationName, String entryType, String optionId) {
    boolean changed = PunchyTuningConfig.setMixPackEntryTypeSelection(animationName, entryType, optionId);
    if (!changed) {
      return false;
    } else {
      scheduleMixReload();
      return true;
    }
  }

  public static void resetMixPacksToResourcePackOrder() {
    PunchyTuningConfig.resetMixPackSelectionsToResourcepackOrder();
    scheduleMixReload();
  }

  public static void flushPendingMixReload(MinecraftClient client) {
    if (MIX_RELOAD_PENDING) {
      long now = System.nanoTime();
      if (now >= MIX_RELOAD_DEADLINE_NANOS) {
        applyMixReloadNow(client);
      }
    }
  }

  public static void requestTuningReload() {
    scheduleMixReload();
  }

  private static void scheduleMixReload() {
    MIX_RELOAD_PENDING = true;
    MIX_RELOAD_DEADLINE_NANOS = System.nanoTime() + 150000000L;
  }

  private static void applyMixReloadNow(MinecraftClient client) {
    MIX_RELOAD_PENDING = false;
    MIX_RELOAD_DEADLINE_NANOS = 0L;
    if (client != null && client.getResourceManager() != null) {
      PunchyTuningConfig.reloadActiveProfileFast(client.getResourceManager());
    } else {
      PunchyTuningConfig.reloadActiveProfileFast(null);
    }

    rebuildActiveClipsFromSelections();
  }

  private static void rebuildActiveClipsFromSelections() {
    CLIP_RESOLUTION_CACHE.clear();
    assignKnownClips();
  }

  private static void assignKnownClips() {
    PUNCH_CLIP = ALL_CLIPS.get("punch");
    INTERACT_CLIP = ALL_CLIPS.get("interact");
    USE_BOW_RIGHT_CLIP = ALL_CLIPS.get("use_bow_right");
    USE_BOW_LEFT_CLIP = ALL_CLIPS.get("use_bow_left");
    ATTACK_CLIP = ALL_CLIPS.get("attack");
    ATTACK_SPEAR_CLIP = ALL_CLIPS.get("attack_spear");
    ATTACK_TRIDENT_CLIP = ALL_CLIPS.get("attack_trident");
    ATTACK_MACE_CLIP = ALL_CLIPS.get("attack_mace");
    USE_SPEAR_POSE_1 = ALL_CLIPS.get("use_spear_pose_1");
    USE_SPEAR_POSE_2 = ALL_CLIPS.get("use_spear_pose_2");
    USE_SPEAR_POSE_3_RIGHT = ALL_CLIPS.get("use_spear_pose_3_right");
    USE_SPEAR_POSE_3_LEFT = ALL_CLIPS.get("use_spear_pose_3_left");
    USE_SHIELD_RIGHT_CLIP = ALL_CLIPS.get("use_shield_right");
    USE_SHIELD_LEFT_CLIP = ALL_CLIPS.get("use_shield_left");
    USE_CROSSBOW_RIGHT_CLIP = ALL_CLIPS.get("use_crossbow_right");
    USE_CROSSBOW_LEFT_CLIP = ALL_CLIPS.get("use_crossbow_left");
    USE_CROSSBOW_SHOT_CLIP = ALL_CLIPS.get("use_crossbow_shot");
    USE_TRIDENT_CLIP = ALL_CLIPS.get("use_trident");
    USE_TRIDENT_THROW_CLIP = ALL_CLIPS.get("use_trident_throw");
    USE_EAT_CLIP = ALL_CLIPS.get("use_eat");
    USE_DRINK_CLIP = ALL_CLIPS.get("use_drink");
    SWIMING_CLIP = ALL_CLIPS.get("swiming");
    SWIMING_ABOVE_CLIP = ALL_CLIPS.get("swiming_above");
    ROWING_CLIP = ALL_CLIPS.get("rowing");
    ROWING_BACK_CLIP = ALL_CLIPS.get("rowing_back");
    FALLING_IN_WATER_CLIP = ALL_CLIPS.get("falling_in_water");
    USE_TRIDENT_THROW_LOYALTY_CLIP = ALL_CLIPS.get("use_trident_throw_loyalty");
    USE_TRIDENT_THROW_RIPTIDE_CLIP = ALL_CLIPS.get("use_trident_throw_riptide");
    MINING_FORWARD_CLIP = ALL_CLIPS.get("mining_foward");
    MINING_SIDEWAYS_CLIP = ALL_CLIPS.get("mining_sideways");
    MINING_DIGGING_CLIP = ALL_CLIPS.get("mining_digging");
    MINING_USE_FORWARD_CLIP = ALL_CLIPS.get("mining_use_foward");
    MINING_USE_DIGGING_CLIP = ALL_CLIPS.get("mining_use_digging");
    PUT_OUT_FIRE_CLIP = ALL_CLIPS.get("put_out_fire");
    HAND_IN_CLIP = ALL_CLIPS.get("hand_in");
    HAND_OUT_CLIP = ALL_CLIPS.get("hand_out");
    WAKE_UP_CLIP = ALL_CLIPS.get("wake_up");
  }

  private static String normalizeOptionId(String optionId) {
    return optionId != null && !optionId.isBlank() ? optionId.trim().toLowerCase(Locale.ROOT) : null;
  }

  private static String normalizeTypeKey(String type) {
    if (type != null && !type.isBlank()) {
      String normalized = type.trim().toLowerCase(Locale.ROOT).replace("_", "").replace("-", "").replace(" ", "");
      return !"miningv2".equals(normalized) && !"mining".equals(normalized) ? normalized : "mining";
    } else {
      return "";
    }
  }

  private static String packOptionLabel(String optionId) {
    if (optionId != null && !optionId.isBlank()) {
      if ("pack:punchy:punchy".equals(optionId)) {
        return "\u00a7bPunchy! \u00a7eDefault";
      } else if ("punchy_default".equals(optionId)) {
        return "\u00a77Default";
      } else {
        String cleaned = optionId;
        if (optionId.startsWith("pack:")) {
          cleaned = optionId.substring("pack:".length());
        }

        if (cleaned.startsWith("file/")) {
          cleaned = cleaned.substring("file/".length());
        }

        if (cleaned.startsWith("file\\")) {
          cleaned = cleaned.substring("file\\".length());
        }

        if (cleaned.endsWith(".zip")) {
          cleaned = cleaned.substring(0, cleaned.length() - 4);
        }

        if (cleaned.endsWith(".jar")) {
          cleaned = cleaned.substring(0, cleaned.length() - 4);
        }

        if (cleaned.isBlank()) {
          return "Unknown";
        } else {
          cleaned = cleaned.replace('_', ' ').replace('-', ' ').replace('/', ' ').replace('\\', ' ');
          String[] parts = cleaned.trim().split("\\s+");
          StringBuilder builder = new StringBuilder();

          for (String part : parts) {
            if (part != null && !part.isBlank() && !"file".equalsIgnoreCase(part)) {
              if (!builder.isEmpty()) {
                builder.append(' ');
              }

              String lowered = part.toLowerCase(Locale.ROOT);
              builder.append(Character.toUpperCase(lowered.charAt(0)));
              if (lowered.length() > 1) {
                builder.append(lowered.substring(1));
              }
            }
          }

          return builder.isEmpty() ? "Unknown" : builder.toString();
        }
      }
    } else {
      return "Unknown";
    }
  }

  private static AnimationClip resolveClipByOption(String clipName, String preferredOptionId) {
    return resolveClipByOptionWithSource(clipName, preferredOptionId).clip();
  }

  public static AnimationClip resolveCustomClip(String name) {
    if (name != null && !name.isBlank()) {
      String key = name.trim();
      return ALL_CLIPS.get(key);
    } else {
      return null;
    }
  }

  public static AnimationClip resolveHandedClip(String baseName, MinecraftClient client, Hand hand) {
    return resolveHandedClip(baseName, client, hand, null);
  }

  public static AnimationClip resolveHandedClip(String baseName, MinecraftClient client, Hand hand, String preferredOptionId) {
    if (baseName != null && !baseName.isBlank()) {
      String preferred = preferredOptionId;
      if (preferredOptionId == null || preferredOptionId.isBlank()) {
        preferred = inferPreferredOptionFromHand(client, hand);
      }

      String key = baseName.trim();
      AnimationClip base = resolveClipByOption(key, preferred);
      AnimationClip right = resolveClipByOption(key + "_right", preferred);
      AnimationClip left = resolveClipByOption(key + "_left", preferred);
      boolean hasSuffixed = right != null || left != null;
      if (!hasSuffixed) {
        return base;
      } else if (client != null && client.player != null && hand != null) {
        boolean useRight = hand == Hand.MAIN_HAND == (client.player.getMainArm() == Arm.RIGHT);
        if (useRight) {
          if (right != null) {
            return right;
          } else {
            return base != null ? base : left;
          }
        } else if (left != null) {
          return left;
        } else {
          return base != null ? base : right;
        }
      } else {
        return base != null ? base : (right != null ? right : left);
      }
    } else {
      return null;
    }
  }

  public static AnimationClip resolveNamedClip(String name, MinecraftClient client, Hand hand) {
    return resolveNamedClip(name, client, hand, null);
  }

  public static AnimationClip resolveNamedClip(String name, MinecraftClient client, Hand hand, String preferredOptionId) {
    if (name != null && !name.isBlank()) {
      String preferred = preferredOptionId;
      if (preferredOptionId == null || preferredOptionId.isBlank()) {
        preferred = inferPreferredOptionFromHand(client, hand);
      }

      String key = name.trim();
      return !key.endsWith("_left") && !key.endsWith("_right") ? resolveHandedClip(key, client, hand, preferred) : resolveClipByOption(key, preferred);
    } else {
      return null;
    }
  }

  public static PunchyAnimationManager.ClipResolution resolveNamedClipWithSource(String name, MinecraftClient client, Hand hand, String preferredOptionId) {
    if (name != null && !name.isBlank()) {
      String preferred = preferredOptionId;
      if (preferredOptionId == null || preferredOptionId.isBlank()) {
        preferred = inferPreferredOptionFromHand(client, hand);
      }

      String key = name.trim();
      return !key.endsWith("_left") && !key.endsWith("_right")
        ? resolveHandedClipWithSource(key, client, hand, preferred)
        : resolveClipByOptionWithSource(key, preferred);
    } else {
      return new PunchyAnimationManager.ClipResolution(null, null, "name_blank");
    }
  }

  public static PunchyAnimationManager.ClipResolution resolveHandedClipWithSource(String baseName, MinecraftClient client, Hand hand, String preferredOptionId) {
    if (baseName != null && !baseName.isBlank()) {
      String preferred = preferredOptionId;
      if (preferredOptionId == null || preferredOptionId.isBlank()) {
        preferred = inferPreferredOptionFromHand(client, hand);
      }

      String key = baseName.trim();
      PunchyAnimationManager.ClipResolution base = resolveClipByOptionWithSource(key, preferred);
      PunchyAnimationManager.ClipResolution right = resolveClipByOptionWithSource(key + "_right", preferred);
      PunchyAnimationManager.ClipResolution left = resolveClipByOptionWithSource(key + "_left", preferred);
      boolean hasSuffixed = right.clip() != null || left.clip() != null;
      if (!hasSuffixed) {
        return base;
      } else if (client != null && client.player != null && hand != null) {
        boolean useRight = hand == Hand.MAIN_HAND == (client.player.getMainArm() == Arm.RIGHT);
        if (useRight) {
          if (right.clip() != null) {
            return right;
          } else if (base.clip() != null) {
            return new PunchyAnimationManager.ClipResolution(base.clip(), base.optionId(), "suffixed_main_fallback_base:" + base.note());
          } else {
            return left.clip() != null
              ? new PunchyAnimationManager.ClipResolution(left.clip(), left.optionId(), "suffixed_main_fallback_left:" + left.note())
              : new PunchyAnimationManager.ClipResolution(null, null, "suffixed_main_missing");
          }
        } else if (left.clip() != null) {
          return left;
        } else if (base.clip() != null) {
          return new PunchyAnimationManager.ClipResolution(base.clip(), base.optionId(), "suffixed_off_fallback_base:" + base.note());
        } else {
          return right.clip() != null
            ? new PunchyAnimationManager.ClipResolution(right.clip(), right.optionId(), "suffixed_off_fallback_right:" + right.note())
            : new PunchyAnimationManager.ClipResolution(null, null, "suffixed_off_missing");
        }
      } else if (base.clip() != null) {
        return new PunchyAnimationManager.ClipResolution(base.clip(), base.optionId(), "suffixed_no_context_base:" + base.note());
      } else if (right.clip() != null) {
        return new PunchyAnimationManager.ClipResolution(right.clip(), right.optionId(), "suffixed_no_context_right:" + right.note());
      } else {
        return left.clip() != null
          ? new PunchyAnimationManager.ClipResolution(left.clip(), left.optionId(), "suffixed_no_context_left:" + left.note())
          : new PunchyAnimationManager.ClipResolution(null, null, "suffixed_no_context_missing");
      }
    } else {
      return new PunchyAnimationManager.ClipResolution(null, null, "base_blank");
    }
  }

  public static AnimationClip resolveTypeFallbackClip(String type, MinecraftClient client, Hand hand) {
    return resolveTypeFallbackClip(type, client, hand, null);
  }

  public static AnimationClip resolveTypeFallbackClip(String type, MinecraftClient client, Hand hand, String preferredOptionId) {
    return resolveTypeFallbackClipWithSource(type, client, hand, preferredOptionId).clip();
  }

  public static PunchyAnimationManager.ClipResolution resolveTypeFallbackClipWithSource(
    String type, MinecraftClient client, Hand hand, String preferredOptionId
  ) {
    List<String> candidates = TYPE_CLIP_ALIASES.get(normalizeTypeKey(type));
    if (candidates != null && !candidates.isEmpty()) {
      for (String candidate : candidates) {
        if (candidate != null && !candidate.isBlank()) {
          PunchyAnimationManager.ClipResolution resolution = resolveNamedClipWithSource(candidate, client, hand, preferredOptionId);
          if (resolution != null && resolution.clip() != null) {
            return new PunchyAnimationManager.ClipResolution(resolution.clip(), resolution.optionId(), "type_fallback:" + candidate + ":" + resolution.note());
          }
        }
      }

      return new PunchyAnimationManager.ClipResolution(null, null, "type_missing");
    } else {
      return new PunchyAnimationManager.ClipResolution(null, null, "type_unmapped");
    }
  }

  public static boolean hasTypeFallbackClip(String type, String preferredOptionId) {
    List<String> candidates = TYPE_CLIP_ALIASES.get(normalizeTypeKey(type));
    if (candidates != null && !candidates.isEmpty()) {
      for (String candidate : candidates) {
        if (hasNamedOrHandedClip(candidate, preferredOptionId)) {
          return true;
        }
      }

      return false;
    } else {
      return false;
    }
  }

  private static PunchyAnimationManager.ClipResolution resolveClipByOptionWithSource(String clipName, String preferredOptionId) {
    if (clipName != null && !clipName.isBlank()) {
      String normalized = normalizeOptionId(preferredOptionId);
      String cacheKey = clipName + "|" + (normalized == null ? "__auto__" : normalized);
      PunchyAnimationManager.ClipResolution cached = CLIP_RESOLUTION_CACHE.get(cacheKey);
      if (cached != null) {
        return cached;
      } else {
        LinkedHashMap<String, AnimationClip> variants = ALL_CLIP_VARIANTS.get(clipName);
        PunchyAnimationManager.ClipResolution resolved;
        if (normalized != null && !normalized.isBlank() && !"punchy_default".equals(normalized)) {
          AnimationClip preferred = variants == null ? null : variants.get(normalized);
          if (preferred != null) {
            resolved = new PunchyAnimationManager.ClipResolution(preferred, normalized, "preferred_option_variant");
          } else {
            AnimationClip fallback = ALL_CLIPS.get(clipName);
            resolved = new PunchyAnimationManager.ClipResolution(
              fallback, fallback == null ? null : "punchy_default", fallback == null ? "preferred_option_missing" : "preferred_option_fallback_default"
            );
          }
        } else {
          AnimationClip clip = ALL_CLIPS.get(clipName);
          resolved = new PunchyAnimationManager.ClipResolution(
            clip, clip == null ? null : "punchy_default", clip == null ? "clip_missing" : "resource_order_default"
          );
        }

        CLIP_RESOLUTION_CACHE.put(cacheKey, resolved);
        return resolved;
      }
    } else {
      return new PunchyAnimationManager.ClipResolution(null, null, "clip_blank");
    }
  }

  private static boolean hasNamedOrHandedClip(String clipName, String preferredOptionId) {
    if (clipName == null || clipName.isBlank()) {
      return false;
    } else {
      return resolveClipByOption(clipName, preferredOptionId) != null
        ? true
        : resolveClipByOption(clipName + "_left", preferredOptionId) != null || resolveClipByOption(clipName + "_right", preferredOptionId) != null;
    }
  }

  private static String inferPreferredOptionFromHand(MinecraftClient client, Hand hand) {
    if (client != null && client.player != null && hand != null) {
      ItemStack stack = client.player.getStackInHand(hand);
      return PunchyTuningConfig.getMixPreferredOptionForEntry(stack, null);
    } else {
      return null;
    }
  }

  public static void logMixSelectionTrace(
    String context, String key, String clipName, String preferredOptionId, PunchyAnimationManager.ClipResolution resolution
  ) {
  }

  public static boolean isClipNamed(AnimationClip clip, String baseName) {
    if (clip != null && baseName != null && !baseName.isBlank()) {
      String name = clip.getName();
      String key = baseName.trim();
      return key.equals(name) || (key + "_left").equals(name) || (key + "_right").equals(name);
    } else {
      return false;
    }
  }

  public static boolean isHandBlacklisted(Arm arm) {
    if (arm == null) {
      return false;
    } else {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc != null && mc.player != null) {
        Hand hand = getHandForArm(mc, arm);
        return PunchyConfig.isHandBlacklisted(mc.player, hand);
      } else {
        return false;
      }
    }
  }

  public static boolean isHandBlacklisted(MinecraftClient client, Hand hand) {
    if (client != null && client.player != null) {
      Hand resolved = hand == null ? Hand.MAIN_HAND : hand;
      return PunchyConfig.isHandBlacklisted(client.player, resolved);
    } else {
      return false;
    }
  }

  public static boolean isAnyHandBlacklisted() {
    return isHandBlacklisted(Arm.RIGHT) || isHandBlacklisted(Arm.LEFT);
  }

  public static boolean shouldBlockClip(AnimationClip clip, Arm activeArm) {
    if (clip == null) {
      return false;
    } else if (activeArm != null && isHandBlacklisted(activeArm)) {
      return true;
    } else if (isDualHandedActive(clip, resolveDualHandedEffectTime(clip)) && isAnyHandBlacklisted()) {
      Arm sourceArm = getSourceArm();
      return sourceArm == null ? true : isHandBlacklisted(sourceArm);
    } else {
      return false;
    }
  }

  public static void enforceBlacklist(MinecraftClient client) {
    if (client != null && client.player != null) {
      AnimationClip clip = POSE_HANDLER.getCurrentClip();
      if (clip != null && POSE_HANDLER.isPlaying()) {
        Arm arm = POSE_HANDLER.getActiveArm();
        if (shouldBlockClip(clip, arm)) {
          POSE_HANDLER.setLooping(false);
          POSE_HANDLER.stopImmediateWithBlendOut();
        }
      }
    }
  }

  private static ItemStack getStackForArm(PlayerEntity player, Arm arm) {
    if (player != null && arm != null) {
      boolean mainRight = player.getMainArm() == Arm.RIGHT;
      return arm == Arm.RIGHT ? (mainRight ? player.getMainHandStack() : player.getOffHandStack()) : (mainRight ? player.getOffHandStack() : player.getMainHandStack());
    } else {
      return ItemStack.EMPTY;
    }
  }

  public static void setAnimationSpeed(float speed) {
    ANIMATION_SPEED = MathHelper.clamp(speed, 0.5F, 7.0F);
  }

  public static boolean isDualHandedActive() {
    AnimationClip clip = POSE_HANDLER.getCurrentClip();
    if (clip == null) {
      return false;
    } else {
      float time = POSE_HANDLER.getCurrentTime();
      return isDualHandedActive(clip, time);
    }
  }

  public static boolean hasAnyDualHandedEffect(AnimationClip clip) {
    return clip != null && (clip.hasEffectAny("dual_handed") || clip.hasEffectAny("dual_handed_if_has_off_item"));
  }

  public static boolean isDualHandedActive(AnimationClip clip, float time) {
    return isDualHandedActive(MinecraftClient.getInstance(), clip, time);
  }

  public static boolean isDualHandedActive(MinecraftClient client, AnimationClip clip, float time) {
    if (clip == null) {
      return false;
    } else {
      return clip.isEffectActive("dual_handed", time)
        ? isConditionalOffhandWindowActive(client, clip, time)
        : hasDualHandedOffhandContext(client) && clip.isEffectActive("dual_handed_if_has_off_item", time);
    }
  }

  private static boolean isConditionalOffhandWindowActive(MinecraftClient client, AnimationClip clip, float time) {
    if (clip == null) {
      return false;
    } else if (!hasOffhandItem(client)) {
      return true;
    } else {
      float lastStart = resolveLastOffhandStartTime(clip, time);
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

  private static float resolveLastOffhandStartTime(AnimationClip clip, float time) {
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

  public static boolean isSwimDualHandedActive() {
    if (!SWIM_HANDLER.isPlaying()) {
      return false;
    } else if (SWIM_HANDLER.getActiveArm() != null) {
      return false;
    } else {
      AnimationClip clip = SWIM_HANDLER.getCurrentClip();
      return clip == null ? false : isDualHandedActive(clip, SWIM_HANDLER.getCurrentTime());
    }
  }

  public static boolean isOffhandHiddenIfEmptyActive() {
    return POSE_HANDLER.isOffhandHiddenIfEmptyActive() || SWIM_HANDLER.isOffhandHiddenIfEmptyActive();
  }

  public static boolean isOffhandHiddenIfEmptyActive(float partialTicks) {
    return POSE_HANDLER.isOffhandHiddenIfEmptyActive(partialTicks) || SWIM_HANDLER.isOffhandHiddenIfEmptyActive(partialTicks);
  }

  public static boolean shouldKeepBlacklistedOppositeHandForDualHanded(MinecraftClient client, Hand hand) {
    if (client == null || client.player == null || hand == null) {
      return false;
    } else if (!PunchyConfig.isHandBlacklisted(client.player, hand)) {
      return false;
    } else if (!POSE_HANDLER.isPlaying()) {
      return false;
    } else {
      AnimationClip clip = POSE_HANDLER.getCurrentClip();
      if (!isDualHandedActive(clip, POSE_HANDLER.getCurrentTime())) {
        return false;
      } else {
        Arm sourceArm = getSourceArm();
        return sourceArm == null ? false : getHandForArm(client, sourceArm) != hand;
      }
    }
  }

  public static void updateUseMeshSuppression(MinecraftClient client) {
    if (client != null && client.player != null) {
      if (client.player.isUsingItem() && PunchyConfig.isHandBlacklisted(client.player, client.player.getActiveHand())) {
        UseAnimationSuppressor.clear();
        UseAnimationSuppressor.force(false);
      } else {
        AnimationClip clip = POSE_HANDLER.getCurrentClip();
        if (clip == null) {
          UseAnimationSuppressor.clear();
        } else {
          Hand activeHand = resolveMeshSuppressorHand(client);
          if (activeHand == null) {
            UseAnimationSuppressor.clear();
          } else {
            Hand oppositeHand = activeHand == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND;
            UseAnimationSuppressor.clear(oppositeHand);
            if (!isClipNamed(clip, "use_shield") && !isClipNamed(clip, "use_trident")) {
              float time = POSE_HANDLER.getCurrentTime();
              boolean hasTrigger = clip.hasEffectAny("start_mesh_animation")
                || clip.hasEffectAny("loadstart")
                || clip.hasEffectAny("load_start")
                || clip.hasEffectAny("suppress_mesh_animation");
              if (!hasTrigger) {
                UseAnimationSuppressor.clear();
              } else {
                float lastSuppress = getLastEffectTime(clip, "suppress_mesh_animation", time);
                float lastStart = Math.max(
                  getLastEffectTime(clip, "start_mesh_animation", time),
                  Math.max(getLastEffectTime(clip, "loadstart", time), getLastEffectTime(clip, "load_start", time))
                );
                if (lastSuppress > lastStart) {
                  UseAnimationSuppressor.suppress(activeHand);
                } else {
                  boolean started = lastStart >= 0.0F;
                  if (!started) {
                    UseAnimationSuppressor.suppress(activeHand);
                  } else {
                    int remaining = client.player.isUsingItem() ? client.player.getItemUseTimeLeft() : 0;
                    if (client.player.isUsingItem()) {
                      ItemStack useStack = client.player.getActiveItem();
                      if (!useStack.isEmpty()) {
                        remaining = useStack.getMaxUseTime(client.player);
                      }
                    }

                    UseAnimationSuppressor.release(activeHand, client.world.getTime(), remaining);
                  }
                }
              }
            } else {
              UseAnimationSuppressor.suppress(activeHand);
            }
          }
        }
      }
    } else {
      UseAnimationSuppressor.clear();
    }
  }

  private static Hand resolveMeshSuppressorHand(MinecraftClient client) {
    if (client == null || client.player == null) {
      return null;
    } else if (client.player.isUsingItem()) {
      return client.player.getActiveHand();
    } else {
      return activeSourceArm == null ? null : getHandForArm(client, activeSourceArm);
    }
  }

  private static float getLastEffectTime(AnimationClip clip, String effect, float time) {
    if (clip != null && effect != null && !effect.isEmpty()) {
      if (clip.hasEffect(effect)) {
        return 1.0F / 0.0F;
      } else {
        float lastTime = -1.0F / 0.0F;

        for (Entry<Float, Set<String>> entry : clip.getTimelineEffectsUpTo(time)) {
          if (entry.getValue().contains(effect)) {
            lastTime = entry.getKey();
          }
        }

        return lastTime;
      }
    } else {
      return -1.0F / 0.0F;
    }
  }

  public static void updateItemOverrides(MinecraftClient client) {
    if (client != null && client.player != null) {
      AnimationClip clip = POSE_HANDLER.getCurrentClip();
      if (clip != null && POSE_HANDLER.isPlaying()) {
        float time = POSE_HANDLER.getCurrentTime();
        PunchyAnimationManager.ItemOverrideState left = new PunchyAnimationManager.ItemOverrideState();
        PunchyAnimationManager.ItemOverrideState right = new PunchyAnimationManager.ItemOverrideState();
        applyItemEffectsOrdered(clip.getEffects(), left, right);

        for (Entry<Float, Set<String>> entry : clip.getTimelineEffectsUpTo(time)) {
          applyItemEffectsOrdered(entry.getValue(), left, right);
        }

        ITEM_OVERRIDES.put(Arm.RIGHT, right);
        ITEM_OVERRIDES.put(Arm.LEFT, left);
      } else {
        clearItemOverrides();
      }
    } else {
      clearItemOverrides();
    }
  }

  public static void updateSoundEffects(MinecraftClient client) {
    if (!SOUND_ENABLED) {
      lastSoundClip = null;
      lastSoundTime = 0.0F;
    } else if (client == null) {
      lastSoundClip = null;
      lastSoundTime = 0.0F;
    } else {
      AnimationClip clip = POSE_HANDLER.getCurrentClip();
      if (clip != null && POSE_HANDLER.isPlaying()) {
        float currentTime = POSE_HANDLER.getCurrentTime();
        if (clip != lastSoundClip) {
          lastSoundClip = clip;
          lastSoundTime = 0.0F;
          playSoundsAtTime(clip, 0.0F, client);
        }

        if (currentTime < lastSoundTime) {
          playSoundsBetween(clip, 0.0F, currentTime, client);
        } else {
          playSoundsBetween(clip, lastSoundTime, currentTime, client);
        }

        lastSoundTime = currentTime;
      } else {
        lastSoundClip = null;
        lastSoundTime = 0.0F;
      }
    }
  }

  public static ItemStack resolveRenderStack(PlayerEntity player, Arm arm, ItemStack baseStack) {
    if (player != null && arm != null) {
      PunchyAnimationManager.ItemOverrideState override = ITEM_OVERRIDES.get(arm);
      boolean forceShow = override != null && override.forceShow;
      if (player.isUsingItem()) {
        Hand usedHand = player.getActiveHand();
        Arm usedArm = usedHand == Hand.MAIN_HAND ? player.getMainArm() : opposite(player.getMainArm());
        if (usedArm == arm) {
          return baseStack;
        }
      }

      ItemStack forcedConsumeStack = ConsumeStateMachine.getForcedRenderStack(arm);
      if (forcedConsumeStack != null && !forcedConsumeStack.isEmpty()) {
        return forcedConsumeStack;
      } else {
        if (!forceShow && PunchyClient.shouldSuppressOffhandRender(player)) {
          Arm offArm = player.getMainArm() == Arm.RIGHT ? Arm.LEFT : Arm.RIGHT;
          if (arm == offArm) {
            return ItemStack.EMPTY;
          }
        }

        Arm offArm = player.getMainArm() == Arm.RIGHT ? Arm.LEFT : Arm.RIGHT;
        if (arm == offArm && HandEquipStateMachine.shouldHideOffhandTridentThrowCacheRender()) {
          return ItemStack.EMPTY;
        } else {
          if (arm == offArm && HandEquipStateMachine.isOffhandEquipTransitionActive()) {
            ItemStack visualOffhand = HandEquipStateMachine.getVisualOffhandStack((ClientPlayerEntity)player);
            if (visualOffhand != null && !visualOffhand.isEmpty()) {
              return visualOffhand;
            }
          }

          AnimationClip clip = POSE_HANDLER.getCurrentClip();
          if ((isClipNamed(clip, "use_trident_throw") || isClipNamed(clip, "use_trident_throw_loyalty") || isClipNamed(clip, "use_trident_throw_riptide"))
            && activeSourceArm != null
            && arm == activeSourceArm) {
            return ItemStack.EMPTY;
          } else if (override != null && override.hidden) {
            return ItemStack.EMPTY;
          } else if (override != null && !override.stack.isEmpty()) {
            return override.stack;
          } else {
            PunchyAnimationManager.EquipOverrideState equipOverride = EQUIP_OVERRIDES.get(arm);
            if (equipOverride != null && equipOverride.active) {
              return equipOverride.stack;
            } else {
              return shouldHideBaseItem(player, arm) ? ItemStack.EMPTY : baseStack;
            }
          }
        }
      }
    } else {
      return baseStack;
    }
  }

  private static boolean shouldHideBaseItem(PlayerEntity player, Arm arm) {
    if (player != null && arm != null) {
      PunchyAnimationManager.ItemOverrideState override = ITEM_OVERRIDES.get(arm);
      if (override != null && override.forceShow) {
        return false;
      } else if (!isDualHandedActive()) {
        return false;
      } else if (activeSourceArm == null) {
        return false;
      } else {
        AnimationClip clip = POSE_HANDLER.getCurrentClip();
        return isClipNamed(clip, "use_shield") ? false : arm != activeSourceArm;
      }
    } else {
      return false;
    }
  }

  public static void setSourceHand(MinecraftClient client, Hand hand) {
    activeSourceArm = getUseArm(client, hand);
  }

  public static void clearSourceHand() {
    activeSourceArm = null;
  }

  public static Arm getSourceArm() {
    return activeSourceArm;
  }

  public static void syncSourceHandToActiveClip() {
    AnimationClip clip = POSE_HANDLER.getCurrentClip();
    if (!POSE_HANDLER.isPlaying() || !isDualHandedActive(clip, POSE_HANDLER.getCurrentTime())) {
      activeSourceArm = null;
    }
  }

  private static boolean hasOffhandItem(MinecraftClient client) {
    return client != null && client.player != null && client.player.getOffHandStack() != null && !client.player.getOffHandStack().isEmpty();
  }

  private static boolean hasDualHandedOffhandContext(MinecraftClient client) {
    if (hasOffhandItem(client)) {
      return true;
    } else {
      if (client != null) {
        ClientPlayerEntity var2 = client.player;
        if (var2 instanceof ClientPlayerEntity) {
          return PunchyClient.shouldSuppressOffhandRender(var2)
            || PunchyClient.shouldLowerOffhand(var2)
            || HandEquipStateMachine.shouldKeepOffhandVisibleUntilHandOutEnds()
            || HandEquipStateMachine.isOffhandEquipTransitionActive();
        }
      }

      return false;
    }
  }

  private static float resolveDualHandedEffectTime(AnimationClip clip) {
    if (clip == null) {
      return 0.0F;
    } else if (POSE_HANDLER.getCurrentClip() == clip && POSE_HANDLER.isPlaying()) {
      return POSE_HANDLER.getCurrentTime();
    } else {
      return SWIM_HANDLER.getCurrentClip() == clip && SWIM_HANDLER.isPlaying() ? SWIM_HANDLER.getCurrentTime() : 0.0F;
    }
  }

  public static void setSuppressOffhandForAttack(AnimationClip clip, boolean enable) {
    if (enable && clip != null) {
      suppressOffhandForAttack = true;
      suppressOffhandClip = clip;
    } else {
      suppressOffhandForAttack = false;
      suppressOffhandClip = null;
    }
  }

  public static boolean shouldSuppressOffhandForAttack() {
    if (!suppressOffhandForAttack) {
      return false;
    } else if (!POSE_HANDLER.isPlaying()) {
      suppressOffhandForAttack = false;
      suppressOffhandClip = null;
      return false;
    } else {
      AnimationClip clip = POSE_HANDLER.getCurrentClip();
      if (clip != null && clip == suppressOffhandClip) {
        return true;
      } else {
        suppressOffhandForAttack = false;
        suppressOffhandClip = null;
        return false;
      }
    }
  }

  public static boolean isItemForceShown(Arm arm) {
    if (arm == null) {
      return false;
    } else {
      PunchyAnimationManager.ItemOverrideState state = ITEM_OVERRIDES.get(arm);
      return state != null && state.forceShow;
    }
  }

  private static void clearItemOverrides() {
    ITEM_OVERRIDES.clear();
  }

  private static void playSoundsBetween(AnimationClip clip, float start, float end, MinecraftClient client) {
    if (clip != null && client != null) {
      for (Entry<Float, Set<String>> entry : clip.getSoundEffectsBetween(start, end).entrySet()) {
        for (String name : entry.getValue()) {
          playAnimationSound(name, client);
        }
      }
    }
  }

  private static void playSoundsAtTime(AnimationClip clip, float time, MinecraftClient client) {
    if (clip != null && client != null) {
      for (String name : clip.getSoundEffectsAt(time)) {
        playAnimationSound(name, client);
      }
    }
  }

  private static void playAnimationSound(String name, MinecraftClient client) {
    if (name != null && !name.isBlank() && client != null) {
      String clean = name.trim();
      Identifier fileId = Identifier.of("punchy", "sounds/animationssounds/" + clean + ".ogg");

      try {
        if (client.getResourceManager().getResource(fileId).isEmpty()) {
          return;
        }
      } catch (Exception var6) {
        return;
      }

      Identifier soundId = Identifier.of("punchy", "animationssounds/" + clean);
      SoundEvent event = SoundEvent.of(soundId);
      client.getSoundManager().play(PositionedSoundInstance.master(event, 1.0F));
    }
  }

  public static void setEquipOverride(Arm arm, ItemStack stack) {
    if (arm != null) {
      PunchyAnimationManager.EquipOverrideState state = EQUIP_OVERRIDES.computeIfAbsent(arm, key -> new PunchyAnimationManager.EquipOverrideState());
      state.active = true;
      state.stack = stack == null ? ItemStack.EMPTY : stack;
    }
  }

  public static void clearEquipOverride(Arm arm) {
    if (arm != null) {
      PunchyAnimationManager.EquipOverrideState state = EQUIP_OVERRIDES.get(arm);
      if (state != null) {
        state.active = false;
        state.stack = ItemStack.EMPTY;
      }
    }
  }

  public static void clearAllEquipOverrides() {
    for (Arm arm : Arm.values()) {
      clearEquipOverride(arm);
    }
  }

  public static boolean isEquipOverrideActive(Arm arm) {
    if (arm == null) {
      return false;
    } else {
      PunchyAnimationManager.EquipOverrideState state = EQUIP_OVERRIDES.get(arm);
      return state != null && state.active;
    }
  }

  public static boolean hasRenderableEquipOverride(Arm arm) {
    if (arm == null) {
      return false;
    } else {
      PunchyAnimationManager.EquipOverrideState state = EQUIP_OVERRIDES.get(arm);
      return state != null && state.active && state.stack != null && !state.stack.isEmpty();
    }
  }

  private static void applyItemEffectsOrdered(
    Iterable<String> effects, PunchyAnimationManager.ItemOverrideState left, PunchyAnimationManager.ItemOverrideState right
  ) {
    if (effects != null) {
      for (String effect : effects) {
        if (effect != null && !effect.isBlank()) {
          String normalized = effect.toLowerCase(Locale.ROOT).trim();
          if (normalized.startsWith("left_switch_item_") || normalized.startsWith("right_switch_item_")) {
            applyItemEffect(normalized, left, right);
          }
        }
      }

      for (String effectx : effects) {
        if (effectx != null && !effectx.isBlank()) {
          String normalized = effectx.toLowerCase(Locale.ROOT).trim();
          if (normalized.startsWith("hide_left_switch_item_") || normalized.startsWith("hide_right_switch_item_")) {
            applyItemEffect(normalized, left, right);
          }

          if (normalized.equals("show_left_switch_item")
            || normalized.equals("show_right_switch_item")
            || normalized.startsWith("show_left_switch_item_")
            || normalized.startsWith("show_right_switch_item_")) {
            applyItemEffect(normalized, left, right);
          }

          if ("hide_item".equals(normalized)) {
            applyHideItemEffect(left, right);
          }
        }
      }
    }
  }

  private static void applyItemEffect(String effect, PunchyAnimationManager.ItemOverrideState left, PunchyAnimationManager.ItemOverrideState right) {
    if (effect != null && !effect.isBlank()) {
      String normalized = effect.toLowerCase(Locale.ROOT).trim();
      if (normalized.startsWith("left_switch_item_")) {
        left.stack = resolveItemStack(normalized.substring("left_switch_item_".length()));
        left.hidden = false;
        left.forceShow = true;
      } else if (normalized.startsWith("right_switch_item_")) {
        right.stack = resolveItemStack(normalized.substring("right_switch_item_".length()));
        right.hidden = false;
        right.forceShow = true;
      } else if (normalized.startsWith("hide_left_switch_item_")) {
        left.stack = ItemStack.EMPTY;
        left.hidden = true;
        left.forceShow = false;
      } else if (normalized.startsWith("hide_right_switch_item_")) {
        right.stack = ItemStack.EMPTY;
        right.hidden = true;
        right.forceShow = false;
      } else if (normalized.equals("show_left_switch_item")) {
        left.stack = ItemStack.EMPTY;
        left.hidden = false;
        left.forceShow = true;
      } else if (normalized.equals("show_right_switch_item")) {
        right.stack = ItemStack.EMPTY;
        right.hidden = false;
        right.forceShow = true;
      } else if (normalized.startsWith("show_left_switch_item_")) {
        String suffix = normalized.substring("show_left_switch_item_".length()).trim();
        if (!suffix.isBlank() && !"*".equals(suffix)) {
          left.stack = resolveItemStack(suffix);
        } else {
          left.stack = ItemStack.EMPTY;
        }

        left.hidden = false;
        left.forceShow = true;
      } else if (normalized.startsWith("show_right_switch_item_")) {
        String suffix = normalized.substring("show_right_switch_item_".length()).trim();
        if (!suffix.isBlank() && !"*".equals(suffix)) {
          right.stack = resolveItemStack(suffix);
        } else {
          right.stack = ItemStack.EMPTY;
        }

        right.hidden = false;
        right.forceShow = true;
      }
    }
  }

  private static void applyHideItemEffect(PunchyAnimationManager.ItemOverrideState left, PunchyAnimationManager.ItemOverrideState right) {
    if (activeSourceArm != null) {
      if (activeSourceArm == Arm.RIGHT) {
        left.stack = ItemStack.EMPTY;
        left.hidden = true;
      } else {
        right.stack = ItemStack.EMPTY;
        right.hidden = true;
      }
    }
  }

  private static ItemStack resolveItemStack(String itemId) {
    if (itemId != null && !itemId.isBlank()) {
      Identifier id = Identifier.tryParse(itemId.trim());
      if (id == null) {
        return ItemStack.EMPTY;
      } else {
        Item item = Registries.ITEM.getOptionalValue(id).orElse(Items.AIR);
        return item == Items.AIR ? ItemStack.EMPTY : new ItemStack(item);
      }
    } else {
      return ItemStack.EMPTY;
    }
  }

  public static float clipSpeedMultiplier(AnimationClip clip) {
    if (clip == null) {
      return 1.0F;
    } else if (isClipNamed(clip, "use_bow") || isClipNamed(clip, "use_shield") || isClipNamed(clip, "use_crossbow") || isClipNamed(clip, "use_crossbow_shot")) {
      return 1.0F / Math.max(0.01F, ANIMATION_SPEED);
    } else if (isClipNamed(clip, "use_trident")
      || isClipNamed(clip, "use_trident_throw")
      || isClipNamed(clip, "use_trident_throw_loyalty")
      || isClipNamed(clip, "use_trident_throw_riptide")
      || isClipNamed(clip, "attack_mace")) {
      return 1.0F / Math.max(0.01F, ANIMATION_SPEED);
    } else if (isClipNamed(clip, "use_eat") || isClipNamed(clip, "use_drink")) {
      return 1.0F;
    } else if (clip == SWIMING_CLIP) {
      return 1.0F / Math.max(0.01F, ANIMATION_SPEED);
    } else if (isClipNamed(clip, "falling_in_water")) {
      return 1.0F;
    } else if (isClipNamed(clip, "dry_out")) {
      return 1.0F / Math.max(0.01F, ANIMATION_SPEED);
    } else if (isClipNamed(clip, "hand_in") || isClipNamed(clip, "hand_out")) {
      return 1.0F / Math.max(0.01F, ANIMATION_SPEED);
    } else {
      return isClipNamed(clip, "interact") ? 5.4F / Math.max(0.01F, ANIMATION_SPEED) : 1.0F;
    }
  }

  public static Arm getMiningArm() {
    MinecraftClient mc = MinecraftClient.getInstance();
    return mc.player == null ? Arm.RIGHT : mc.player.getMainArm();
  }

  public static Arm getUseArm(MinecraftClient mc, Hand hand) {
    if (mc != null && mc.player != null) {
      return hand == Hand.OFF_HAND ? opposite(mc.player.getMainArm()) : mc.player.getMainArm();
    } else {
      return Arm.RIGHT;
    }
  }

  public static Hand getHandForArm(MinecraftClient mc, Arm arm) {
    if (mc != null && mc.player != null && arm != null) {
      boolean mainRight = mc.player.getMainArm() == Arm.RIGHT;
      if (arm == Arm.RIGHT) {
        return mainRight ? Hand.MAIN_HAND : Hand.OFF_HAND;
      } else {
        return mainRight ? Hand.OFF_HAND : Hand.MAIN_HAND;
      }
    } else {
      return Hand.MAIN_HAND;
    }
  }

  private static Arm opposite(Arm arm) {
    return arm == Arm.LEFT ? Arm.RIGHT : Arm.LEFT;
  }

  public record ClipResolution(AnimationClip clip, String optionId, String note) {
  }

  private static final class EquipOverrideState {
    ItemStack stack = ItemStack.EMPTY;
    boolean active;

    private EquipOverrideState() {
    }
  }

  private static final class ItemOverrideState {
    ItemStack stack = ItemStack.EMPTY;
    boolean hidden;
    boolean forceShow;

    private ItemOverrideState() {
    }
  }

  public record PackOption(String optionId, String label) {
  }
}
