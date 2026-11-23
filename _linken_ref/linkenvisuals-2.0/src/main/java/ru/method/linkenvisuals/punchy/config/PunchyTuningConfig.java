package ru.method.linkenvisuals.punchy.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.awt.Desktop;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.StringJoiner;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourcePackManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.method.linkenvisuals.punchy.Punchy;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.animation.io.PunchyAnimationLoader;
import ru.method.linkenvisuals.punchy.client.render.ChestProxyTuning;
import ru.method.linkenvisuals.punchy.client.render.EnchantParticleProxyTuning;
import ru.method.linkenvisuals.punchy.client.render.FishingLineProxyTuning;
import ru.method.linkenvisuals.punchy.client.render.FluidProxyTuning;
import ru.method.linkenvisuals.punchy.client.render.PaddleProxyTuning;
import ru.method.linkenvisuals.punchy.client.render.ToolKindResolver;
import ru.method.linkenvisuals.punchy.client.render.ToolTuning;
import ru.method.linkenvisuals.punchy.client.renderer.layer.ArmMeshTuning;
import ru.method.linkenvisuals.punchy.client.renderer.layer.ArmToolTuning;
import ru.method.linkenvisuals.punchy.client.renderer.layer.PlayerArmModelLayer;
import ru.method.linkenvisuals.punchy.client.renderer.layer.VanillaFirstPersonItemLayer;
import ru.method.linkenvisuals.punchy.client.state.SpearStateMachine;
import ru.method.linkenvisuals.punchy.client.tuning.TuningProfileManager;

public final class PunchyTuningConfig {
  private static final Logger LOGGER = LoggerFactory.getLogger("Punchy/MixPacks");
  private static final boolean PERF_DEBUG = Boolean.getBoolean("punchy.perfDebug");
  private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
  private static final String FILE_NAME = "punchy_tuning.json";
  private static final String MERGED_ANIMATION_SELECTION_FILE = "merged_animation_selection.json";
  private static final Identifier DEFAULTS_ID = Identifier.of("punchy", "default_tuning.json");
  private static final String COMPAT_DIR_NAME = "minecraft/punchy/compat";
  private static final float EPSILON = 1.0E-6F;
  private static final String[] BUNDLED_COMPAT_PROFILES = new String[]{"items_compat"};
  private static final String ARM_MESH_SIDE_KEY = "global";
  private static final String MIX_DEFAULT_OPTION_ID = "punchy_default";
  private static final String BUILTIN_PACK_OPTION_ID = "pack:punchy:punchy";
  private static final Set<String> MIX_HIDDEN_SPECIFIC_IDS = Set.of("adorablehamsterpets:cheese");
  private static List<String> cachedSelectedResourcePackIdsHighToLow;
  private static ResourceManager cachedSelectedResourcePackResourceManager;
  private static String cachedActiveBuiltInPackId;
  private static ResourceManager cachedActiveBuiltInPackResourceManager;
  private static long selectedPackLookupWindowStartedNanos;
  private static int selectedPackLookupCount;
  private static int selectedPackCacheMissCount;
  private static int builtInPackLookupCount;
  private static PunchyTuningConfig.Data BASELINE_STATE;
  private static PunchyTuningConfig.Data INITIAL_STATE;
  private static PunchyTuningConfig.Data DEFAULTS_RESOURCE_STATE;
  private static boolean APPLYING_COMPAT_OVERLAY;
  private static final Map<String, List<String>> REGISTRY_CUSTOM_GROUPS = new HashMap<>();
  private static PunchyTuningConfig.MixCatalog MIX_CATALOG = new PunchyTuningConfig.MixCatalog();
  private static Set<String> MIX_COMPAT_OPTION_IDS = new LinkedHashSet<>();
  private static Set<String> MIX_PUNCHY_OPTION_IDS = new LinkedHashSet<>();
  private static final EnumMap<VanillaFirstPersonItemLayer.ToolKind, PunchyTuningConfig.ItemRuntimeFlags> GROUP_RUNTIME_FLAGS = new EnumMap<>(
    VanillaFirstPersonItemLayer.ToolKind.class
  );
  private static final Map<Identifier, PunchyTuningConfig.ItemRuntimeFlags> SPECIFIC_RUNTIME_FLAGS = new HashMap<>();
  private static final Set<String> SPEAR_MIX_CLIP_NAMES = Set.of(
    "attack_spear", "use_spear_pose_1", "use_spear_pose_2", "use_spear_pose_3", "use_spear_pose_3_left", "use_spear_pose_3_right"
  );
  private static final Set<String> SWORD_PASSIVE_CLIP_NAMES = Set.of(
    "attack",
    "attack_sword",
    "mining",
    "mining_foward",
    "mining_forward",
    "mining_sideways",
    "mining_digging",
    "mining_use_foward",
    "mining_use_forward",
    "mining_use_digging",
    "use_item",
    "useitem",
    "interaction",
    "interact",
    "inspect",
    "hand_in",
    "hand_out"
  );
  private static final Set<String> GENERIC_PASSIVE_CLIP_NAMES = Set.of(
    "attack", "use_item", "useitem", "interaction", "interact", "inspect", "hand_in", "hand_out"
  );
  private static final Map<String, List<String>> MIX_TYPE_CLIP_ALIASES = createMixTypeClipAliases();

  private PunchyTuningConfig() {
  }

  private static void diag(String message) {
    if (message == null || message.isBlank()) {
      ;
    }
  }

  private static Map<String, List<String>> createMixTypeClipAliases() {
    Map<String, List<String>> aliases = new HashMap<>();
    aliases.put("attack", List.of("attack", "attack_sword", "attack_spear"));
    aliases.put("mining", List.of("mining", "mining_foward", "mining_forward", "mining_sideways", "mining_digging"));
    aliases.put("mining_v2", List.of("mining", "mining_foward", "mining_forward", "mining_sideways", "mining_digging"));
    aliases.put("useitem", List.of("use_item", "useitem", "interaction", "interact", "mining_use_foward", "mining_use_forward", "mining_use_digging"));
    aliases.put("interaction", List.of("interaction", "interact", "use_item", "useitem"));
    aliases.put(
      "spear_charge",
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
    aliases.put("inspect", List.of("inspect"));
    aliases.put("hand_in", List.of("hand_in", "handin"));
    aliases.put("hand_out", List.of("hand_out", "handout"));
    aliases.put("falling", List.of("falling"));
    aliases.put("triggerable", List.of("triggerable"));
    aliases.put("use_shield", List.of("use_shield"));
    aliases.put("use_bow", List.of("use_bow"));
    aliases.put("use_crossbow", List.of("use_crossbow"));
    aliases.put("use_crossbow_shot", List.of("use_crossbow_shot"));
    aliases.put("useeat", List.of("use_eat", "useeat"));
    aliases.put("usedrink", List.of("use_drink", "usedrink"));
    aliases.put("idle", List.of("idle"));
    return aliases;
  }

  private static boolean isMixThePacksEnabled() {
    return true;
  }

  public static List<String> getMixPackSlotIds() {
    if (!isMixThePacksEnabled()) {
      return List.of();
    } else {
      return (List<String>)(MIX_CATALOG.slots.isEmpty() ? List.of() : new ArrayList<>(MIX_CATALOG.slots.keySet()));
    }
  }

  public static String getMixPackSlotLabel(String slotId) {
    if (slotId != null && !slotId.isBlank()) {
      PunchyTuningConfig.MixSlotDef slot = MIX_CATALOG.slots.get(slotId);
      if (slot == null) {
        return slotId;
      } else {
        return slot.type == PunchyTuningConfig.MixSlotType.SPECIFIC && !isSpecificSlotForced(slot) && !shouldAutoUseSpecificSlot(slot)
          ? slot.label + " (Inherit Kind)"
          : slot.label;
      }
    } else {
      return "";
    }
  }

  public static List<String> getMixPackSlotOptionIds(String slotId) {
    PunchyTuningConfig.MixSlotDef slot = MIX_CATALOG.slots.get(slotId);
    if (slot == null) {
      return List.of();
    } else {
      Set<String> activeOptions = getActiveMixPackOptionIds();
      LinkedHashSet<String> unique = new LinkedHashSet<>();
      List<String> ids = new ArrayList<>();
      ids.add("punchy_default");
      unique.add("punchy_default");
      if (slot.optionOrder != null && !slot.optionOrder.isEmpty()) {
        for (String optionId : slot.optionOrder) {
          if (optionId != null
            && !optionId.isBlank()
            && !"punchy_default".equals(optionId)
            && activeOptions.contains(optionId)
            && slotHasOptionPayload(slot, optionId)
            && unique.add(optionId)) {
            ids.add(optionId);
          }
        }
      }

      return ids;
    }
  }

  private static boolean slotHasOptionPayload(PunchyTuningConfig.MixSlotDef slot, String optionId) {
    if (slot != null && optionId != null && !optionId.isBlank() && !"punchy_default".equals(optionId)) {
      PunchyTuningConfig.MixSlotPayload payload = slot.optionPayloads.get(optionId);
      if (payload != null) {
        return true;
      } else {
        Map<Identifier, PunchyTuningConfig.MixSlotPayload> specificPayloads = slot.optionSpecificPayloads.get(optionId);
        return specificPayloads != null && !specificPayloads.isEmpty();
      }
    } else {
      return false;
    }
  }

  public static boolean isMixCompatOption(String optionId) {
    String normalized = normalizeMixOption(optionId);
    return normalized != null && !normalized.isBlank() && !"punchy_default".equals(normalized) ? MIX_COMPAT_OPTION_IDS.contains(normalized) : false;
  }

  private static boolean isUserResourcePackId(String packId) {
    String normalized = normalizeMixOption(packId);
    return normalized != null && !normalized.isBlank() && !"punchy_default".equals(normalized);
  }

  public static String getMixPackSelectedOption(String slotId) {
    PunchyTuningConfig.MixSlotDef slot = MIX_CATALOG.slots.get(slotId);
    if (slot == null) {
      return "punchy_default";
    } else if (slot.type == PunchyTuningConfig.MixSlotType.SPECIFIC && !isSpecificSlotForced(slot) && !shouldAutoUseSpecificSlot(slot)) {
      String inherited = resolveInheritedKindOption(slot);
      return inherited == null ? "punchy_default" : inherited;
    } else {
      return resolveSelectedOption(slot);
    }
  }

  public static boolean setMixPackSelection(String slotId, String optionId) {
    if (!isMixThePacksEnabled()) {
      return false;
    } else {
      PunchyTuningConfig.MixSlotDef slot = MIX_CATALOG.slots.get(slotId);
      if (slot == null) {
        return false;
      } else {
        String normalized = normalizeMixOption(optionId);
        if (normalized == null) {
          return false;
        } else {
          List<String> allowedOptions = getMixPackSlotOptionIds(slotId);
          if (!"punchy_default".equals(normalized) && !allowedOptions.contains(normalized)) {
            return false;
          } else {
            String previous = PunchyConfig.getAnimationPackSelection(slot.slotId);
            PunchyConfig.setAnimationPackSelection(slot.slotId, normalized);
            PunchyConfig.clearAnimationPackTypeSelections(slot.slotId);
            if (slot.type == PunchyTuningConfig.MixSlotType.SPECIFIC) {
              boolean force = !"punchy_default".equals(normalized);
              PunchyConfig.setMixSpecificForceOverride(slot.slotId, force);
            }

            persistMixSelectionsToActiveProfile();
            return true;
          }
        }
      }
    }
  }

  public static List<String> getMixPackSlotEntryTypes(String slotId) {
    PunchyTuningConfig.MixSlotDef slot = MIX_CATALOG.slots.get(slotId);
    if (slot == null) {
      return List.of();
    } else {
      LinkedHashSet<String> types = new LinkedHashSet<>();
      PunchyTuningConfig.MixSlotPayload baseline = baselinePayloadForSlot(slot);
      collectEntryTypes(types, payloadCustomAnimation(baseline));
      collectEntryTypes(types, payloadCustomItemAnimations(baseline));

      for (PunchyTuningConfig.MixSlotPayload payload : slot.optionPayloads.values()) {
        collectEntryTypes(types, payloadCustomAnimation(payload));
        collectEntryTypes(types, payloadCustomItemAnimations(payload));
      }

      return new ArrayList<>(types);
    }
  }

  public static List<String> getMixPackExpandableEntryTypes(String slotId) {
    List<String> types = getMixPackSlotEntryTypes(slotId);
    if (types.isEmpty()) {
      return List.of();
    } else {
      List<String> expandable = new ArrayList<>();

      for (String type : types) {
        if (getMixPackSlotEntryTypeOptionIds(slotId, type).size() > 1) {
          expandable.add(type);
        }
      }

      return expandable;
    }
  }

  public static List<String> getMixPackSlotEntryTypeOptionIds(String slotId, String entryType) {
    PunchyTuningConfig.MixSlotDef slot = MIX_CATALOG.slots.get(slotId);
    String normalizedType = normalizeEntryType(entryType);
    if (slot != null && normalizedType != null) {
      Set<String> activeOptions = getActiveMixPackOptionIds();
      LinkedHashSet<String> ids = new LinkedHashSet<>();
      ids.add("punchy_default");

      for (String optionId : slot.optionOrder) {
        if (activeOptions.contains(optionId) && optionSupportsType(slot, optionId, normalizedType)) {
          ids.add(optionId);
        }
      }

      return new ArrayList<>(ids);
    } else {
      return List.of();
    }
  }

  public static String getMixPackSelectedEntryTypeOption(String slotId, String entryType) {
    PunchyTuningConfig.MixSlotDef slot = MIX_CATALOG.slots.get(slotId);
    String normalizedType = normalizeEntryType(entryType);
    if (slot != null && normalizedType != null) {
      String main = getMixPackSelectedOption(slotId);
      return resolveSelectedTypeOption(slot, normalizedType, main);
    } else {
      return "punchy_default";
    }
  }

  public static boolean hasMixPackEntryTypeOverride(String slotId, String entryType) {
    PunchyTuningConfig.MixSlotDef slot = MIX_CATALOG.slots.get(slotId);
    String normalizedType = normalizeEntryType(entryType);
    if (slot != null && normalizedType != null) {
      String selected = PunchyConfig.getAnimationPackTypeSelection(slot.slotId, normalizedType);
      return selected != null && !selected.isBlank();
    } else {
      return false;
    }
  }

  public static boolean setMixPackEntryTypeSelection(String slotId, String entryType, String optionId) {
    PunchyTuningConfig.MixSlotDef slot = MIX_CATALOG.slots.get(slotId);
    String normalizedType = normalizeEntryType(entryType);
    if (slot != null && normalizedType != null) {
      String normalizedOption = normalizeMixOption(optionId);
      if (normalizedOption == null) {
        return false;
      } else {
        List<String> allowed = getMixPackSlotEntryTypeOptionIds(slotId, normalizedType);
        String mainOption = getMixPackSelectedOption(slotId);
        if (allowed.contains(normalizedOption) || mainOption != null && !mainOption.isBlank() && mainOption.equals(normalizedOption)) {
          String previous = PunchyConfig.getAnimationPackTypeSelection(slot.slotId, normalizedType);
          if (normalizedOption.equals(mainOption)) {
            PunchyConfig.setAnimationPackTypeSelection(slot.slotId, normalizedType, null);
          } else if ("punchy_default".equals(normalizedOption)) {
            PunchyConfig.setAnimationPackTypeSelection(slot.slotId, normalizedType, null);
          } else {
            PunchyConfig.setAnimationPackTypeSelection(slot.slotId, normalizedType, normalizedOption);
          }

          persistMixSelectionsToActiveProfile();
          String effective = PunchyConfig.getAnimationPackTypeSelection(slot.slotId, normalizedType);
          return true;
        } else {
          return false;
        }
      }
    } else {
      return false;
    }
  }

  public static String getMixPreferredOptionForStack(ItemStack stack) {
    PunchyTuningConfig.MixSlotDef slot = resolveMixSlotForStack(stack);
    return slot == null ? "punchy_default" : resolveSelectedOption(slot);
  }

  public static String getGlobalMixPriorityOptionId() {
    for (String packId : getSelectedResourcePackIdsHighToLow()) {
      String optionId = normalizeMixOption(packId);
      if (optionId != null && !optionId.isBlank() && !"punchy_default".equals(optionId)) {
        return optionId;
      }
    }

    return "punchy_default";
  }

  public static String getMixPreferredOptionForType(ItemStack stack, String entryType) {
    PunchyTuningConfig.MixSlotDef slot = resolveMixSlotForStack(stack);
    String normalizedType = normalizeEntryType(entryType);
    return slot != null && normalizedType != null ? resolveSelectedTypeOption(slot, normalizedType, resolveSelectedOption(slot)) : "punchy_default";
  }

  public static String getMixPreferredOptionForEntry(ItemStack stack, PunchyTuningConfig.CustomAnimationEntry entry) {
    if (entry != null && entry.mix_pack_option != null && !entry.mix_pack_option.isBlank()) {
      String normalized = normalizeMixOption(entry.mix_pack_option);
      if (normalized != null && !normalized.isBlank()) {
        return normalized;
      }
    }

    PunchyTuningConfig.MixSlotDef slot = resolveMixSlotForStack(stack);
    return slot == null ? "punchy_default" : resolveSelectedOption(slot);
  }

  private static PunchyTuningConfig.MixSlotDef resolveMixSlotForStack(ItemStack stack) {
    if (MIX_CATALOG == null || MIX_CATALOG.slots.isEmpty()) {
      return null;
    } else if (stack != null && !stack.isEmpty()) {
      Identifier itemId = Registries.ITEM.getId(stack.getItem());
      if (itemId == null) {
        return null;
      } else {
        String specificSlotId = "specific:" + itemId;
        PunchyTuningConfig.MixSlotDef specificSlot = MIX_CATALOG.slots.get(specificSlotId);
        if (specificSlot == null || !isSpecificSlotForced(specificSlot) && !shouldAutoUseSpecificSlot(specificSlot)) {
          VanillaFirstPersonItemLayer.ToolKind kind = resolveMixKindForStack(stack);
          if (kind == null) {
            return null;
          } else {
            String kindSlotId = "kind:" + kind.name().toLowerCase(Locale.ROOT);
            return MIX_CATALOG.slots.get(kindSlotId);
          }
        } else {
          return specificSlot;
        }
      }
    } else {
      return MIX_CATALOG.slots.get("kind:empty_hand");
    }
  }

  public static void resetMixPackSelectionsToResourcepackOrder() {
    PunchyConfig.clearAnimationPackSelections();
    persistMixSelectionsToActiveProfile();
  }

  public static void clearGroupsRegistry() {
    REGISTRY_CUSTOM_GROUPS.clear();
  }

  public static boolean matchesItemList(ItemStack stack, List<String> items) {
    if (stack != null && items != null && !items.isEmpty()) {
      Identifier itemId = Registries.ITEM.getId(stack.getItem());
      String current = itemId == null ? null : itemId.toString();
      if (current != null && !current.isBlank()) {
        for (String entry : items) {
          if (entry != null) {
            String trimmed = entry.trim();
            if (!trimmed.isEmpty()) {
              List<String> groupItems = resolveCustomGroupItems(trimmed);
              if (groupItems != null && groupItems.contains(current)) {
                return true;
              }

              Identifier parsed = Identifier.tryParse(trimmed);
              if (parsed != null && current.equals(parsed.toString())) {
                return true;
              }
            }
          }
        }

        return false;
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private static List<String> resolveCustomGroupItems(String name) {
    if (name == null) {
      return null;
    } else {
      List<String> items = REGISTRY_CUSTOM_GROUPS.get(name);
      if (items != null) {
        return items;
      } else {
        for (Entry<String, List<String>> entry : REGISTRY_CUSTOM_GROUPS.entrySet()) {
          if (entry.getKey() != null && entry.getKey().equalsIgnoreCase(name)) {
            return entry.getValue();
          }
        }

        return null;
      }
    }
  }

  private static void applyItemLevelFishingRodFlags(
    List<PunchyTuningConfig.CustomAnimationEntry> entries, Boolean disableWalkOnWater, Boolean disableDryOut, Boolean disableSwiming
  ) {
    if (entries != null && !entries.isEmpty()) {
      for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
        if (entry != null && entry.type != null) {
          String normalized = entry.type.trim().toLowerCase(Locale.ROOT).replace("_", "").replace("-", "").replace(" ", "");
          if ("fishingrod".equals(normalized)) {
            if (entry.disable_walk_on_water == null && disableWalkOnWater != null) {
              entry.disable_walk_on_water = disableWalkOnWater;
            }

            if (entry.disable_dry_out == null && disableDryOut != null) {
              entry.disable_dry_out = disableDryOut;
            }

            if (entry.disable_swim_animation == null && disableSwiming != null) {
              entry.disable_swim_animation = disableSwiming;
            }
          }
        }
      }
    }
  }

  private static void applyGroupRuntimeFlags(
    VanillaFirstPersonItemLayer.ToolKind kind, Boolean disableWalkOnWater, Boolean disableDryOut, Boolean disableSwiming
  ) {
    if (kind != null) {
      if (disableWalkOnWater != null || disableDryOut != null || disableSwiming != null) {
        PunchyTuningConfig.ItemRuntimeFlags flags = GROUP_RUNTIME_FLAGS.computeIfAbsent(kind, ignored -> new PunchyTuningConfig.ItemRuntimeFlags());
        if (disableWalkOnWater != null) {
          flags.disableWalkOnWater = disableWalkOnWater;
        }

        if (disableDryOut != null) {
          flags.disableDryOut = disableDryOut;
        }

        if (disableSwiming != null) {
          flags.disableSwiming = disableSwiming;
        }
      }
    }
  }

  private static void applySpecificRuntimeFlags(Identifier itemId, Boolean disableWalkOnWater, Boolean disableDryOut, Boolean disableSwiming) {
    if (itemId != null) {
      if (disableWalkOnWater != null || disableDryOut != null || disableSwiming != null) {
        PunchyTuningConfig.ItemRuntimeFlags flags = SPECIFIC_RUNTIME_FLAGS.computeIfAbsent(itemId, ignored -> new PunchyTuningConfig.ItemRuntimeFlags());
        if (disableWalkOnWater != null) {
          flags.disableWalkOnWater = disableWalkOnWater;
        }

        if (disableDryOut != null) {
          flags.disableDryOut = disableDryOut;
        }

        if (disableSwiming != null) {
          flags.disableSwiming = disableSwiming;
        }
      }
    }
  }

  public static boolean isWalkOnWaterDisabledForStack(ItemStack stack) {
    if (stack != null && !stack.isEmpty()) {
      Identifier itemId = Registries.ITEM.getId(stack.getItem());
      if (itemId != null) {
        PunchyTuningConfig.ItemRuntimeFlags specific = SPECIFIC_RUNTIME_FLAGS.get(itemId);
        if (specific != null && Boolean.TRUE.equals(specific.disableWalkOnWater)) {
          return true;
        }
      }

      VanillaFirstPersonItemLayer.ToolKind kind = resolveMixKindForStack(stack);
      if (kind == null) {
        return false;
      } else {
        PunchyTuningConfig.ItemRuntimeFlags group = GROUP_RUNTIME_FLAGS.get(kind);
        return group != null && Boolean.TRUE.equals(group.disableWalkOnWater);
      }
    } else {
      return false;
    }
  }

  public static boolean isDryOutDisabledForStack(ItemStack stack) {
    if (stack != null && !stack.isEmpty()) {
      Identifier itemId = Registries.ITEM.getId(stack.getItem());
      if (itemId != null) {
        PunchyTuningConfig.ItemRuntimeFlags specific = SPECIFIC_RUNTIME_FLAGS.get(itemId);
        if (specific != null && Boolean.TRUE.equals(specific.disableDryOut)) {
          return true;
        }
      }

      VanillaFirstPersonItemLayer.ToolKind kind = resolveMixKindForStack(stack);
      if (kind == null) {
        return false;
      } else {
        PunchyTuningConfig.ItemRuntimeFlags group = GROUP_RUNTIME_FLAGS.get(kind);
        return group != null && Boolean.TRUE.equals(group.disableDryOut);
      }
    } else {
      return false;
    }
  }

  public static boolean isSwimingDisabledForStack(ItemStack stack) {
    if (stack != null && !stack.isEmpty()) {
      Identifier itemId = Registries.ITEM.getId(stack.getItem());
      if (itemId != null) {
        PunchyTuningConfig.ItemRuntimeFlags specific = SPECIFIC_RUNTIME_FLAGS.get(itemId);
        if (specific != null && Boolean.TRUE.equals(specific.disableSwiming)) {
          return true;
        }
      }

      VanillaFirstPersonItemLayer.ToolKind kind = resolveMixKindForStack(stack);
      if (kind == null) {
        return false;
      } else {
        PunchyTuningConfig.ItemRuntimeFlags group = GROUP_RUNTIME_FLAGS.get(kind);
        return group != null && Boolean.TRUE.equals(group.disableSwiming);
      }
    } else {
      return false;
    }
  }

  private static List<String> readCompatParticleEffects(PunchyTuningConfig.SpecificEntry entry) {
    if (entry == null) {
      return null;
    } else {
      List<String> out = new ArrayList<>();
      appendCompatParticleEffects(out, entry.particleEmitters);
      appendCompatParticleEffects(out, entry.particle);
      appendCompatParticleEffects(out, entry.particles);
      appendCompatParticleEffects(out, entry.particleEffects);
      appendCompatParticleEffects(out, entry.particleEmission);
      return out.isEmpty() ? null : out;
    }
  }

  private static List<String> readCompatParticleEffects(PunchyTuningConfig.GroupEntry entry) {
    if (entry == null) {
      return null;
    } else {
      List<String> out = new ArrayList<>();
      appendCompatParticleEffects(out, entry.particleEmitters);
      appendCompatParticleEffects(out, entry.particle);
      appendCompatParticleEffects(out, entry.particles);
      appendCompatParticleEffects(out, entry.particleEffects);
      appendCompatParticleEffects(out, entry.particleEmission);
      return out.isEmpty() ? null : out;
    }
  }

  private static void appendCompatParticleEffects(List<String> out, JsonElement element) {
    if (out != null && element != null && !element.isJsonNull()) {
      if (element.isJsonArray()) {
        for (JsonElement child : element.getAsJsonArray()) {
          appendCompatParticleEffects(out, child);
        }
      } else if (element.isJsonObject()) {
        String script = compatParticleObjectToScript(element.getAsJsonObject());
        if (script != null && !script.isBlank()) {
          out.add(script);
        }
      } else {
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
          String normalized = normalizeCompatParticleEffect(element.getAsString());
          if (normalized != null && !normalized.isBlank()) {
            out.add(normalized);
          }
        }
      }
    }
  }

  private static String normalizeCompatParticleEffect(String raw) {
    if (raw != null && !raw.isBlank()) {
      String trimmed = raw.trim();
      if (trimmed.startsWith("particle(") && trimmed.endsWith(")")) {
        return trimmed;
      } else if (trimmed.contains("=")) {
        return "particle(" + trimmed + ")";
      } else {
        Identifier parsed = Identifier.tryParse(trimmed);
        return parsed != null ? "particle(type=" + parsed + ")" : null;
      }
    } else {
      return null;
    }
  }

  private static String compatParticleObjectToScript(JsonObject object) {
    if (object == null) {
      return null;
    } else if (object.has("enabled") && object.get("enabled").isJsonPrimitive() && !readCompatBoolean(object.get("enabled"), true)) {
      return null;
    } else {
      StringJoiner joiner = new StringJoiner(", ");

      for (Entry<String, JsonElement> entry : object.entrySet()) {
        String key = entry.getKey();
        if (key != null && !key.isBlank() && !"enabled".equalsIgnoreCase(key) && !isIgnoredCompatParticleRenderHint(key)) {
          if ("triggers".equalsIgnoreCase(key) && entry.getValue() != null && !entry.getValue().isJsonNull()) {
            appendCompatTriggerTokens(joiner, entry.getValue());
          } else if ("on_animation".equalsIgnoreCase(key) && entry.getValue() != null && entry.getValue().isJsonObject()) {
            appendCompatOnAnimationTokens(joiner, entry.getValue().getAsJsonObject());
          } else {
            String value = compatParticleValueToToken(entry.getValue());
            if (value != null && !value.isBlank()) {
              joiner.add(key.trim() + "=" + value);
            }
          }
        }
      }

      String body = joiner.toString();
      return body.isBlank() ? null : "particle(" + body + ")";
    }
  }

  private static boolean isIgnoredCompatParticleRenderHint(String key) {
    if (key != null && !key.isBlank()) {
      String normalized = key.trim().toLowerCase(Locale.ROOT);
      return "emissive_strength".equals(normalized)
        || "emission_strength".equals(normalized)
        || "emissive_blur".equals(normalized)
        || "emission_blur".equals(normalized)
        || "emissive_clamp".equals(normalized)
        || "emission_clamp".equals(normalized);
    } else {
      return false;
    }
  }

  private static String compatParticleValueToToken(JsonElement value) {
    if (value == null || value.isJsonNull()) {
      return null;
    } else if (value.isJsonPrimitive()) {
      return value.getAsString();
    } else if (!value.isJsonArray()) {
      if (value.isJsonObject()) {
        JsonObject obj = value.getAsJsonObject();
        if (obj.has("x") && obj.has("y") && obj.has("z") && obj.get("x").isJsonPrimitive() && obj.get("y").isJsonPrimitive() && obj.get("z").isJsonPrimitive()) {
          return obj.get("x").getAsString() + ":" + obj.get("y").getAsString() + ":" + obj.get("z").getAsString();
        }
      }

      return null;
    } else {
      JsonArray arr = value.getAsJsonArray();
      boolean allPrimitive = true;

      for (JsonElement part : arr) {
        if (part == null || !part.isJsonPrimitive()) {
          allPrimitive = false;
          break;
        }
      }

      if (!allPrimitive) {
        return null;
      } else if (arr.size() == 3) {
        StringJoiner vecJoiner = new StringJoiner(":");

        for (JsonElement partx : arr) {
          vecJoiner.add(partx.getAsString());
        }

        return vecJoiner.toString();
      } else {
        StringJoiner listJoiner = new StringJoiner("|");

        for (JsonElement partx : arr) {
          listJoiner.add(partx.getAsString());
        }

        return listJoiner.toString();
      }
    }
  }

  private static void appendCompatOnAnimationTokens(StringJoiner joiner, JsonObject onAnimation) {
    if (joiner != null && onAnimation != null) {
      JsonElement name = onAnimation.get("name");
      JsonElement timecode = onAnimation.get("timecode");
      if (name != null && name.isJsonPrimitive()) {
        String n = name.getAsString();
        if (n != null && !n.isBlank()) {
          joiner.add("on_animation_name=" + n.trim());
        }
      }

      if (timecode != null && timecode.isJsonPrimitive()) {
        joiner.add("on_animation_timecode=" + timecode.getAsString());
      }
    }
  }

  private static void appendCompatTriggerTokens(StringJoiner joiner, JsonElement triggersElement) {
    if (joiner != null && triggersElement != null && !triggersElement.isJsonNull()) {
      if (triggersElement.isJsonObject()) {
        appendCompatTriggerTokens(joiner, triggersElement.getAsJsonObject());
      } else if (triggersElement.isJsonArray()) {
        appendCompatTriggerList(joiner, triggersElement.getAsJsonArray());
      } else {
        if (triggersElement.isJsonPrimitive()) {
          appendCompatNamedTrigger(joiner, triggersElement.getAsString());
        }
      }
    }
  }

  private static void appendCompatTriggerTokens(StringJoiner joiner, JsonObject triggers) {
    if (joiner != null && triggers != null) {
      appendCompatTrueTrigger(joiner, triggers, "trigger_jump", "jump", "trigger_jump", "triggerJump");
      appendCompatTrueTrigger(joiner, triggers, "trigger_landing", "landing", "trigger_landing", "triggerLanding");
      appendCompatTrueTrigger(joiner, triggers, "trigger_walking", "walking", "walkgin", "trigger_walking", "triggerWalking");
      appendCompatTrueTrigger(joiner, triggers, "trigger_sprinting", "sprinting", "trigger_sprinting", "triggerSprinting");
      appendCompatTrueTrigger(joiner, triggers, "trigger_swimming", "swimming", "swiming", "trigger_swimming", "triggerSwimming");
      appendCompatTrueTrigger(joiner, triggers, "trigger_attacking", "attacking", "attack", "trigger_attacking", "triggerAttacking");
      appendCompatTrueTrigger(
        joiner, triggers, "trigger_use_item", "use_item", "useitem", "useItem", "trigger_use_item", "triggerUseItem", "trigger_useitem", "triggerUseitem"
      );
      appendCompatTrueTrigger(joiner, triggers, "trigger_mining", "mining", "trigger_mining", "triggerMining");
      JsonElement falling = triggers.get("falling");
      if (falling != null && !falling.isJsonNull()) {
        if (falling.isJsonPrimitive()) {
          if (readCompatBoolean(falling, false)) {
            joiner.add("trigger_falling=true");
          }
        } else if (falling.isJsonObject()) {
          joiner.add("trigger_falling=true");
          Float minBlocks = readCompatFallingMinBlocks(falling.getAsJsonObject());
          if (minBlocks != null) {
            joiner.add("trigger_falling_min_blocks=" + minBlocks);
          }
        }
      }

      List<String> biomes = readCompatTriggerBiomeNames(triggers.get("biome"));
      if (!biomes.isEmpty()) {
        joiner.add("trigger_biomes=" + String.join("|", biomes));
      }
    }
  }

  private static void appendCompatTriggerList(StringJoiner joiner, JsonArray triggers) {
    if (joiner != null && triggers != null) {
      joiner.add("trigger_mode=any");

      for (JsonElement element : triggers) {
        if (element != null && !element.isJsonNull() && element.isJsonPrimitive()) {
          appendCompatNamedTrigger(joiner, element.getAsString());
        }
      }
    }
  }

  private static void appendCompatNamedTrigger(StringJoiner joiner, String name) {
    if (joiner != null && name != null && !name.isBlank()) {
      String normalized = name.trim().toLowerCase(Locale.ROOT);
      switch (normalized) {
        case "jump":
        case "trigger_jump":
        case "triggerjump":
          joiner.add("trigger_jump=true");
          break;
        case "landing":
        case "trigger_landing":
        case "triggerlanding":
          joiner.add("trigger_landing=true");
          break;
        case "walking":
        case "walkgin":
        case "trigger_walking":
        case "triggerwalking":
          joiner.add("trigger_walking=true");
          break;
        case "sprinting":
        case "trigger_sprinting":
        case "triggersprinting":
          joiner.add("trigger_sprinting=true");
          break;
        case "swimming":
        case "swiming":
        case "trigger_swimming":
        case "triggerswimming":
          joiner.add("trigger_swimming=true");
          break;
        case "attacking":
        case "attack":
        case "trigger_attacking":
        case "triggerattacking":
          joiner.add("trigger_attacking=true");
          break;
        case "use_item":
        case "useitem":
        case "trigger_use_item":
        case "triggeruseitem":
          joiner.add("trigger_use_item=true");
          break;
        case "mining":
        case "trigger_mining":
        case "triggermining":
          joiner.add("trigger_mining=true");
          break;
        case "falling":
        case "trigger_falling":
        case "triggerfalling":
          joiner.add("trigger_falling=true");
      }
    }
  }

  private static void appendCompatTrueTrigger(StringJoiner joiner, JsonObject triggers, String tokenKey, String... keys) {
    if (joiner != null && triggers != null && tokenKey != null && keys != null) {
      for (String key : keys) {
        if (key != null && !key.isBlank() && readCompatBoolean(triggers.get(key), false)) {
          joiner.add(tokenKey + "=true");
          return;
        }
      }
    }
  }

  private static boolean readCompatBoolean(JsonElement element, boolean fallback) {
    if (element != null && !element.isJsonNull() && element.isJsonPrimitive()) {
      try {
        if (element.getAsJsonPrimitive().isBoolean()) {
          return element.getAsBoolean();
        }

        if (element.getAsJsonPrimitive().isNumber()) {
          return element.getAsInt() != 0;
        }

        String value = element.getAsString();
        if (value == null) {
          return fallback;
        }

        String normalized = value.trim().toLowerCase(Locale.ROOT);
        if ("true".equals(normalized) || "1".equals(normalized) || "yes".equals(normalized)) {
          return true;
        }

        if ("false".equals(normalized) || "0".equals(normalized) || "no".equals(normalized)) {
          return false;
        }
      } catch (Exception var4) {
      }

      return fallback;
    } else {
      return fallback;
    }
  }

  private static Float readCompatFallingMinBlocks(JsonObject obj) {
    if (obj == null) {
      return null;
    } else {
      String[] keys = new String[]{"min_blocks", "minBlocks", "min_height", "minHeight", "min"};

      for (String key : keys) {
        JsonElement element = obj.get(key);
        if (element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
          float value = element.getAsFloat();
          return Math.max(0.0F, value);
        }
      }

      return null;
    }
  }

  private static List<String> readCompatTriggerBiomeNames(JsonElement biome) {
    if (biome != null && !biome.isJsonNull()) {
      List<String> out = new ArrayList<>();
      if (biome.isJsonPrimitive() && biome.getAsJsonPrimitive().isString()) {
        String value = biome.getAsString();
        if (value != null && !value.isBlank()) {
          out.add(value.trim());
        }

        return out;
      } else if (biome.isJsonArray()) {
        for (JsonElement el : biome.getAsJsonArray()) {
          if (el != null && el.isJsonPrimitive() && el.getAsJsonPrimitive().isString()) {
            String value = el.getAsString();
            if (value != null && !value.isBlank()) {
              out.add(value.trim());
            }
          }
        }

        return out;
      } else if (!biome.isJsonObject()) {
        return out;
      } else {
        JsonObject obj = biome.getAsJsonObject();
        JsonElement names = obj.has("names") ? obj.get("names") : obj.get("biomes");
        if (names != null) {
          out.addAll(readCompatTriggerBiomeNames(names));
          return out;
        } else {
          JsonElement one = obj.has("name") ? obj.get("name") : obj.get("biome");
          if (one != null) {
            out.addAll(readCompatTriggerBiomeNames(one));
          }

          return out;
        }
      }
    } else {
      return List.of();
    }
  }

  private static File getFile() {
    Path configDir = getConfigDirectory();

    try {
      Files.createDirectories(configDir);
    } catch (Exception var2) {
    }

    return configDir.resolve("punchy").resolve("punchy_tuning.json").toFile();
  }

  public static void loadAndApply() {
    loadAndApply(MinecraftClient.getInstance() != null ? MinecraftClient.getInstance().getResourceManager() : null);
  }

  public static void loadAndApply(ResourceManager resourceManager) {
    try {
      invalidateSelectedResourcePackCache();
      clearGroupsRegistry();
      resetAllTunings();
      DEFAULTS_RESOURCE_STATE = null;
      JsonObject activeProfileJson = null;
      Path activeProfile = TuningProfileManager.getActiveProfileFilePath();
      if (activeProfile != null && Files.isRegularFile(activeProfile)) {
        try (FileReader reader = new FileReader(activeProfile.toFile())) {
          JsonElement profileElement = (JsonElement)GSON.fromJson(reader, JsonElement.class);
          if (profileElement != null && profileElement.isJsonObject()) {
            activeProfileJson = profileElement.getAsJsonObject();
          }
        }
      }

      PunchyTuningConfig.Data baseData = buildBaseDefaults(resourceManager);
      DEFAULTS_RESOURCE_STATE = copyData(baseData);
      if (baseData != null) {
        if (baseData.customGroups != null) {
          for (PunchyTuningConfig.CustomGroupDefinition g : baseData.customGroups) {
            if (g != null && g.name != null && g.items != null) {
              REGISTRY_CUSTOM_GROUPS.put(g.name, g.items);
            }
          }
        }

        applyData(copyData(baseData));
      }

      PunchyTuningConfig.Data activeProfileData = parseData(activeProfileJson);
      if (activeProfileData != null) {
        if (activeProfileData.customGroups != null) {
          for (PunchyTuningConfig.CustomGroupDefinition gx : activeProfileData.customGroups) {
            if (gx != null && gx.name != null && gx.items != null) {
              REGISTRY_CUSTOM_GROUPS.put(gx.name, gx.items);
            }
          }
        }

        applyData(copyData(activeProfileData));
        saveData(activeProfileData);
      }

      Set<Identifier> compatIds = discoverCompatResourceIds(resourceManager).keySet();
      MIX_COMPAT_OPTION_IDS = resolveMixCompatOptionIds(resourceManager, compatIds);
      MIX_PUNCHY_OPTION_IDS = discoverPunchyOptionIds(resourceManager, compatIds);
      MIX_CATALOG = buildMixCatalog(resourceManager, discoverCompatProfilesFromResourcePacks(resourceManager));
      applyMixSelections();
      reapplyActiveProfileSpecificTransforms(activeProfileData);
      rememberBaseline();
      INITIAL_STATE = captureCurrent();
    } catch (Exception var9) {
    }
  }

  public static void reloadActiveProfileFast(ResourceManager resourceManager) {
    try {
      invalidateSelectedResourcePackCache();
      if (DEFAULTS_RESOURCE_STATE == null) {
        loadAndApply(resourceManager);
        return;
      }

      clearGroupsRegistry();
      resetAllTunings();
      PunchyTuningConfig.Data freshBaseData = buildBaseDefaults(resourceManager);
      if (freshBaseData != null) {
        DEFAULTS_RESOURCE_STATE = copyData(freshBaseData);
      }

      PunchyTuningConfig.Data baseData = copyData(DEFAULTS_RESOURCE_STATE);
      if (baseData != null) {
        if (baseData.customGroups != null) {
          for (PunchyTuningConfig.CustomGroupDefinition g : baseData.customGroups) {
            if (g != null && g.name != null && g.items != null) {
              REGISTRY_CUSTOM_GROUPS.put(g.name, g.items);
            }
          }
        }

        applyData(copyData(baseData));
      }

      JsonObject activeProfileJson = null;
      Path activeProfile = TuningProfileManager.getActiveProfileFilePath();
      if (activeProfile != null && Files.isRegularFile(activeProfile)) {
        try (FileReader reader = new FileReader(activeProfile.toFile())) {
          JsonElement profileElement = (JsonElement)GSON.fromJson(reader, JsonElement.class);
          if (profileElement != null && profileElement.isJsonObject()) {
            activeProfileJson = profileElement.getAsJsonObject();
          }
        }
      }

      PunchyTuningConfig.Data activeProfileData = parseData(activeProfileJson);
      if (activeProfileData != null) {
        if (activeProfileData.customGroups != null) {
          for (PunchyTuningConfig.CustomGroupDefinition gx : activeProfileData.customGroups) {
            if (gx != null && gx.name != null && gx.items != null) {
              REGISTRY_CUSTOM_GROUPS.put(gx.name, gx.items);
            }
          }
        }

        applyData(copyData(activeProfileData));
        saveData(activeProfileData);
      }

      applyMixSelections();
      reapplyActiveProfileSpecificTransforms(activeProfileData);
      rememberBaseline();
      INITIAL_STATE = captureCurrent();
    } catch (Exception var10) {
    }
  }

  private static JsonObject loadDefaultsJsonFromResource(ResourceManager resourceManager) {
    if (resourceManager == null) {
      return null;
    } else {
      try {
        Resource resource = resourceManager.getResourceOrThrow(DEFAULTS_ID);

        JsonObject var5;
        try (
          InputStream stream = resource.getInputStream();
          InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8);
        ) {
          JsonElement element = (JsonElement)GSON.fromJson(reader, JsonElement.class);
          if (element == null || !element.isJsonObject()) {
            return null;
          }

          var5 = element.getAsJsonObject();
        }

        return var5;
      } catch (Exception var10) {
        return null;
      }
    }
  }

  private static PunchyTuningConfig.Data buildBaseDefaults(ResourceManager resourceManager) {
    PunchyTuningConfig.Data resourceDefaults = parseData(loadDefaultsJsonFromResource(resourceManager));
    PunchyTuningConfig.Data mergedCompat = buildMergedCompatOverlay(resourceManager);
    return mergeData(copyData(resourceDefaults), copyData(mergedCompat));
  }

  private static boolean isPunchyDefaultPackId(String packId) {
    if (packId != null && !packId.isBlank()) {
      String normalized = packId.trim().toLowerCase(Locale.ROOT);
      return "punchy".equals(normalized)
        || normalized.startsWith("punchy:")
        || normalized.endsWith(":punchy")
        || normalized.endsWith("/punchy")
        || normalized.endsWith("\\punchy")
        || "builtin/punchy".equals(normalized)
        || "builtin\\punchy".equals(normalized);
    } else {
      return false;
    }
  }

  private static PunchyTuningConfig.Data parseData(JsonObject json) {
    return json == null ? null : (PunchyTuningConfig.Data)GSON.fromJson(json, PunchyTuningConfig.Data.class);
  }

  private static JsonObject deepMergeJson(JsonObject base, JsonObject overlay) {
    if (base == null) {
      return overlay == null ? null : overlay.deepCopy();
    } else {
      JsonObject merged = base.deepCopy();
      if (overlay == null) {
        return merged;
      } else {
        for (Entry<String, JsonElement> entry : overlay.entrySet()) {
          JsonElement overlayValue = entry.getValue();
          if (overlayValue != null && !overlayValue.isJsonNull()) {
            JsonElement baseValue = merged.get(entry.getKey());
            if (baseValue != null && baseValue.isJsonObject() && overlayValue.isJsonObject()) {
              merged.add(entry.getKey(), deepMergeJson(baseValue.getAsJsonObject(), overlayValue.getAsJsonObject()));
            } else {
              merged.add(entry.getKey(), overlayValue.deepCopy());
            }
          } else {
            merged.add(entry.getKey(), JsonNull.INSTANCE);
          }
        }

        return merged;
      }
    }
  }

  private static PunchyTuningConfig.PhysicsEntry resolvePhysicsEntry(JsonElement element) {
    if (element != null && !element.isJsonNull()) {
      try {
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
          String name = element.getAsString();
          if (name != null && !name.isBlank()) {
            PunchyTuningConfig.PhysicsEntry entry = new PunchyTuningConfig.PhysicsEntry();
            entry.name = name;
            return entry;
          }

          return null;
        }

        if (element.isJsonObject()) {
          PunchyTuningConfig.PhysicsEntry entry = (PunchyTuningConfig.PhysicsEntry)GSON.fromJson(element, PunchyTuningConfig.PhysicsEntry.class);
          if (entry != null && entry.name != null && entry.name.isBlank()) {
            entry.name = null;
          }

          return entry;
        }

        if (element.isJsonArray()) {
          for (JsonElement entryElement : element.getAsJsonArray()) {
            PunchyTuningConfig.PhysicsEntry entry = resolvePhysicsEntry(entryElement);
            if (entry != null && entry.name != null && !entry.name.isBlank()) {
              return entry;
            }
          }
        }
      } catch (Exception var4) {
      }

      return null;
    } else {
      return null;
    }
  }

  private static ToolTuning.PhysicsMode resolvePhysicsMode(PunchyTuningConfig.PhysicsEntry entry) {
    if (entry != null && entry.name != null && !entry.name.isBlank()) {
      try {
        return ToolTuning.PhysicsMode.valueOf(entry.name.toUpperCase(Locale.ROOT));
      } catch (IllegalArgumentException var2) {
        return null;
      }
    } else {
      return null;
    }
  }

  private static ToolTuning.PhysicsSettings resolvePhysicsSettings(PunchyTuningConfig.PhysicsEntry entry) {
    if (entry == null) {
      return null;
    } else {
      ToolTuning.PhysicsSettings settings = new ToolTuning.PhysicsSettings();
      boolean hasValue = false;
      if (entry.limitDeg != null) {
        settings.limitDeg = entry.limitDeg;
        hasValue = true;
      }

      if (entry.limitDegUp != null) {
        settings.limitDegUp = entry.limitDegUp;
        hasValue = true;
      }

      if (entry.limitDegDown != null) {
        settings.limitDegDown = entry.limitDegDown;
        hasValue = true;
      }

      if (entry.force != null) {
        settings.force = entry.force;
        hasValue = true;
      }

      if (entry.speed != null) {
        settings.speed = entry.speed;
        hasValue = true;
      }

      if (entry.cameraSens != null) {
        settings.cameraSens = entry.cameraSens;
        hasValue = true;
      }

      if (entry.gravity != null) {
        settings.gravity = entry.gravity;
        hasValue = true;
      }

      if (entry.motionSens != null) {
        settings.motionSens = entry.motionSens;
        hasValue = true;
      }

      if (entry.invert != null) {
        settings.invert = entry.invert;
        hasValue = true;
      }

      if (entry.handSpace != null) {
        settings.handSpace = entry.handSpace;
        hasValue = true;
      }

      if (entry.enableCreaturePhysics != null) {
        settings.enableCreaturePhysics = entry.enableCreaturePhysics;
        hasValue = true;
      }

      return hasValue ? settings : null;
    }
  }

  private static void applyData(PunchyTuningConfig.Data data) {
    applyData(data, true);
  }

  private static void applyData(PunchyTuningConfig.Data data, boolean resetRuntimeFlags) {
    if (data != null) {
      if (data.item == null) {
        data.item = new HashMap<>();
      }

      if (resetRuntimeFlags) {
        GROUP_RUNTIME_FLAGS.clear();
        SPECIFIC_RUNTIME_FLAGS.clear();
      }

      for (Entry<String, PunchyTuningConfig.GroupEntry> entry : data.item.entrySet()) {
        String key = entry.getKey();
        PunchyTuningConfig.GroupEntry groupConfig = entry.getValue();
        if (groupConfig != null) {
          List<String> items = REGISTRY_CUSTOM_GROUPS.get(key);
          if (items != null) {
            if (groupConfig.transforms == null && (groupConfig.right != null || groupConfig.left != null)) {
              groupConfig.transforms = new PunchyTuningConfig.SideSet();
              groupConfig.transforms.right = groupConfig.right;
              groupConfig.transforms.left = groupConfig.left;
            }

            applyItemLevelFishingRodFlags(groupConfig.customAnimation, groupConfig.disableWalkOnWater, groupConfig.disableDryOut, groupConfig.disableSwiming);

            for (String itemId : items) {
              Identifier id = Identifier.tryParse(itemId);
              if (id != null) {
                Item item = Registries.ITEM.getOptionalValue(id).orElse(Items.AIR);
                if (item != Items.AIR) {
                  ItemStack dummyStack = new ItemStack(item);
                  VanillaFirstPersonItemLayer.ToolKind resolvedKind = ToolKindResolver.resolveItemKind(
                    dummyStack, VanillaFirstPersonItemLayer.ToolKind.INGREDIENT
                  );
                  applySpecificRuntimeFlags(id, groupConfig.disableWalkOnWater, groupConfig.disableDryOut, groupConfig.disableSwiming);
                  applyGroupRuntimeFlags(resolvedKind, groupConfig.disableWalkOnWater, groupConfig.disableDryOut, groupConfig.disableSwiming);
                  ToolTuning.Profile right = groupConfig.transforms != null && groupConfig.transforms.right != null
                    ? groupConfig.transforms.right.toTool()
                    : null;
                  ToolTuning.Profile left = groupConfig.transforms != null && groupConfig.transforms.left != null ? groupConfig.transforms.left.toTool() : null;
                  PunchyTuningConfig.PhysicsEntry physicsEntry = resolvePhysicsEntry(groupConfig.physics);
                  ToolTuning.PhysicsMode mode = resolvePhysicsMode(physicsEntry);
                  ToolTuning.PhysicsSettings settings = resolvePhysicsSettings(physicsEntry);
                  if (mode != null) {
                    if (right != null) {
                      right.physicsMode = mode;
                      if (settings != null) {
                        right.physicsSettings = settings.copy();
                      }
                    }

                    if (left != null) {
                      left.physicsMode = mode;
                      if (settings != null) {
                        left.physicsSettings = settings.copy();
                      }
                    }
                  }

                  ToolTuning.applySpecific(
                    id,
                    resolvedKind,
                    null,
                    groupConfig.customAnimation,
                    groupConfig.customItemAnimations,
                    readCompatParticleEffects(groupConfig),
                    groupConfig.betterCombat,
                    right,
                    left
                  );
                  if (mode != null) {
                    if (right == null) {
                      ToolTuning.Profile profile = ToolTuning.getSpecificProfile(id, resolvedKind, false);
                      if (profile != null) {
                        profile.physicsMode = mode;
                        if (settings != null) {
                          profile.physicsSettings = settings.copy();
                        }
                      }
                    }

                    if (left == null) {
                      ToolTuning.Profile profile = ToolTuning.getSpecificProfile(id, resolvedKind, true);
                      if (profile != null) {
                        profile.physicsMode = mode;
                        if (settings != null) {
                          profile.physicsSettings = settings.copy();
                        }
                      }
                    }
                  }

                  if (groupConfig.armTransforms != null) {
                    PlayerArmModelLayer.ToolKind armKind = ToolKindResolver.resolveArmKind(dummyStack, PlayerArmModelLayer.ToolKind.AXE);
                    ArmToolTuning.Profile armRight = groupConfig.armTransforms.right != null
                      ? deserializeSpecificArmProfileForRuntime(armKind, false, groupConfig.armTransforms.right.toArm())
                      : null;
                    ArmToolTuning.Profile armLeft = groupConfig.armTransforms.left != null
                      ? deserializeSpecificArmProfileForRuntime(armKind, true, groupConfig.armTransforms.left.toArm())
                      : null;
                    ArmToolTuning.applySpecific(id, armKind, armRight, armLeft);
                  }
                }
              }
            }
          }
        }
      }

      PunchyTuningConfig.SideSet globalItem = resolveGlobalItem(data);
      if (globalItem != null) {
        if (globalItem.right != null) {
          ToolTuning.applyGlobal(false, globalItem.right.toTool());
        }

        if (globalItem.left != null) {
          ToolTuning.applyGlobal(true, globalItem.left.toTool());
        }
      }

      if (data.default_animations != null && !data.default_animations.isEmpty()) {
        List<PunchyTuningConfig.BetterCombatEntry> defaultBetterCombat = extractDefaultBetterCombatFromDefaultAnimations(data.default_animations);
        List<PunchyTuningConfig.CustomAnimationEntry> filteredDefaults = stripBetterCombatFromDefaultAnimations(data.default_animations);
        ToolTuning.setDefaultAnimations(filteredDefaults);
        ToolTuning.setDefaultBetterCombat(defaultBetterCombat);
      }

      for (VanillaFirstPersonItemLayer.ToolKind kind : VanillaFirstPersonItemLayer.ToolKind.values()) {
        PunchyTuningConfig.GroupEntry entryx = data.item.get(kind.name());
        if (entryx != null) {
          applyGroupRuntimeFlags(kind, entryx.disableWalkOnWater, entryx.disableDryOut, entryx.disableSwiming);
          if (entryx.transforms == null && (entryx.right != null || entryx.left != null)) {
            entryx.transforms = new PunchyTuningConfig.SideSet();
            entryx.transforms.right = entryx.right;
            entryx.transforms.left = entryx.left;
          }

          if (entryx.customAnimation != null) {
            applyItemLevelFishingRodFlags(entryx.customAnimation, entryx.disableWalkOnWater, entryx.disableDryOut, entryx.disableSwiming);
            ToolTuning.applyGroupAnimation(kind, entryx.customAnimation);
          }

          if (entryx.customItemAnimations != null) {
            ToolTuning.applyGroupItemAnimation(kind, entryx.customItemAnimations);
          }

          List<String> groupParticles = readCompatParticleEffects(entryx);
          if (groupParticles != null) {
            ToolTuning.applyGroupParticleEmitters(kind, groupParticles);
          }

          if (entryx.betterCombat != null) {
            ToolTuning.applyGroupBetterCombat(kind, entryx.betterCombat);
          }

          PunchyTuningConfig.SideSet set = entryx.transforms;
          PunchyTuningConfig.PhysicsEntry physicsEntryx = resolvePhysicsEntry(entryx.physics);
          ToolTuning.PhysicsMode groupPhysics = resolvePhysicsMode(physicsEntryx);
          ToolTuning.PhysicsSettings groupSettings = resolvePhysicsSettings(physicsEntryx);
          Boolean groupDisableSprintLateralTilt = entryx.disableSprintLateralTilt;
          Boolean groupKeepMainArmTuning = entryx.keepTriggerArmTuning;
          Boolean groupKeepArmTuningRight = resolveSideKeepArmTuning(entryx.keepArmTuning, entryx.keepArmTuningR);
          Boolean groupKeepArmTuningLeft = resolveSideKeepArmTuning(entryx.keepArmTuning, entryx.keepArmTuningL);
          if (groupPhysics != null) {
            if (set != null) {
              if (set.right != null && (set.right.physics == null || set.right.physics.isBlank())) {
                set.right.physics = groupPhysics.name();
              }

              if (set.left != null && (set.left.physics == null || set.left.physics.isBlank())) {
                set.left.physics = groupPhysics.name();
              }
            }

            if (set == null || set.right == null) {
              ToolTuning.Profile profile = ToolTuning.get(kind, false);
              if (profile != null) {
                profile.physicsMode = groupPhysics;
                if (groupSettings != null) {
                  profile.physicsSettings = groupSettings.copy();
                }

                ToolTuning.commitKind(kind, false);
              }
            }

            if (set == null || set.left == null) {
              ToolTuning.Profile profile = ToolTuning.get(kind, true);
              if (profile != null) {
                profile.physicsMode = groupPhysics;
                if (groupSettings != null) {
                  profile.physicsSettings = groupSettings.copy();
                }

                ToolTuning.commitKind(kind, true);
              }
            }
          }

          if (groupDisableSprintLateralTilt != null) {
            if (set != null) {
              if (set.right != null && set.right.disableSprintLateralTilt == null) {
                set.right.disableSprintLateralTilt = groupDisableSprintLateralTilt;
              }

              if (set.left != null && set.left.disableSprintLateralTilt == null) {
                set.left.disableSprintLateralTilt = groupDisableSprintLateralTilt;
              }
            }

            if (set == null || set.right == null) {
              ToolTuning.Profile profile = ToolTuning.get(kind, false);
              if (profile != null) {
                profile.disableSprintLateralTilt = groupDisableSprintLateralTilt;
                ToolTuning.commitKind(kind, false);
              }
            }

            if (set == null || set.left == null) {
              ToolTuning.Profile profile = ToolTuning.get(kind, true);
              if (profile != null) {
                profile.disableSprintLateralTilt = groupDisableSprintLateralTilt;
                ToolTuning.commitKind(kind, true);
              }
            }
          }

          if (groupKeepArmTuningRight != null || groupKeepArmTuningLeft != null) {
            if (set != null) {
              if (set.right != null && set.right.keepArmTuning == null && groupKeepArmTuningRight != null) {
                set.right.keepArmTuning = groupKeepArmTuningRight;
              }

              if (set.left != null && set.left.keepArmTuning == null && groupKeepArmTuningLeft != null) {
                set.left.keepArmTuning = groupKeepArmTuningLeft;
              }
            }

            if ((set == null || set.right == null) && groupKeepArmTuningRight != null) {
              ToolTuning.Profile profile = ToolTuning.get(kind, false);
              if (profile != null) {
                profile.keepArmTuning = groupKeepArmTuningRight;
                ToolTuning.commitKind(kind, false);
              }
            }

            if ((set == null || set.left == null) && groupKeepArmTuningLeft != null) {
              ToolTuning.Profile profile = ToolTuning.get(kind, true);
              if (profile != null) {
                profile.keepArmTuning = groupKeepArmTuningLeft;
                ToolTuning.commitKind(kind, true);
              }
            }
          }

          if (groupKeepMainArmTuning != null) {
            if (set != null) {
              if (set.right != null && set.right.keepTriggerArmTuning == null) {
                set.right.keepTriggerArmTuning = groupKeepMainArmTuning;
              }

              if (set.left != null && set.left.keepTriggerArmTuning == null) {
                set.left.keepTriggerArmTuning = groupKeepMainArmTuning;
              }
            }

            if (set == null || set.right == null) {
              ToolTuning.Profile profile = ToolTuning.get(kind, false);
              if (profile != null) {
                profile.keepTriggerArmTuning = groupKeepMainArmTuning;
                ToolTuning.commitKind(kind, false);
              }
            }

            if (set == null || set.left == null) {
              ToolTuning.Profile profile = ToolTuning.get(kind, true);
              if (profile != null) {
                profile.keepTriggerArmTuning = groupKeepMainArmTuning;
                ToolTuning.commitKind(kind, true);
              }
            }
          }

          if (set != null) {
            if (set.right != null) {
              ToolTuning.Profile profile = set.right.toTool();
              if (groupDisableSprintLateralTilt != null && set.right.disableSprintLateralTilt == null) {
                profile.disableSprintLateralTilt = groupDisableSprintLateralTilt;
              }

              if (groupKeepArmTuningRight != null && set.right.keepArmTuning == null) {
                profile.keepArmTuning = groupKeepArmTuningRight;
              }

              if (groupKeepMainArmTuning != null && set.right.keepTriggerArmTuning == null) {
                profile.keepTriggerArmTuning = groupKeepMainArmTuning;
              }

              if (groupPhysics != null && (set.right.physics == null || set.right.physics.isBlank())) {
                profile.physicsMode = groupPhysics;
              }

              if (groupSettings != null && groupPhysics != null && profile.physicsMode == groupPhysics) {
                profile.physicsSettings = groupSettings.copy();
              }

              ToolTuning.apply(kind, false, profile);
              ToolTuning.markKindDetached(kind, false);
            }

            if (set.left != null) {
              ToolTuning.Profile profilex = set.left.toTool();
              if (groupDisableSprintLateralTilt != null && set.left.disableSprintLateralTilt == null) {
                profilex.disableSprintLateralTilt = groupDisableSprintLateralTilt;
              }

              if (groupKeepArmTuningLeft != null && set.left.keepArmTuning == null) {
                profilex.keepArmTuning = groupKeepArmTuningLeft;
              }

              if (groupKeepMainArmTuning != null && set.left.keepTriggerArmTuning == null) {
                profilex.keepTriggerArmTuning = groupKeepMainArmTuning;
              }

              if (groupPhysics != null && (set.left.physics == null || set.left.physics.isBlank())) {
                profilex.physicsMode = groupPhysics;
              }

              if (groupSettings != null && groupPhysics != null && profilex.physicsMode == groupPhysics) {
                profilex.physicsSettings = groupSettings.copy();
              }

              ToolTuning.apply(kind, true, profilex);
              ToolTuning.markKindDetached(kind, true);
            }
          }

          PunchyTuningConfig.SideSet armSet = entryx.armTransforms;
          if (armSet != null) {
            PlayerArmModelLayer.ToolKind armKind = null;

            try {
              armKind = PlayerArmModelLayer.ToolKind.valueOf(kind.name());
            } catch (IllegalArgumentException var25) {
            }

            if (armKind != null) {
              if (armSet.right != null) {
                ArmToolTuning.apply(armKind, false, deserializeKindArmProfileForRuntime(false, armSet.right.toArm()));
                ArmToolTuning.markKindDetached(armKind, false);
              }

              if (armSet.left != null) {
                ArmToolTuning.apply(armKind, true, deserializeKindArmProfileForRuntime(true, armSet.left.toArm()));
                ArmToolTuning.markKindDetached(armKind, true);
              }
            }
          }
        }
      }

      if (data.emptyHand != null) {
        if (data.emptyHand.customAnimation != null) {
          ToolTuning.applyGroupAnimation(VanillaFirstPersonItemLayer.ToolKind.EMPTY_HAND, data.emptyHand.customAnimation);
        }

        if (data.emptyHand.customItemAnimations != null) {
          ToolTuning.applyGroupItemAnimation(VanillaFirstPersonItemLayer.ToolKind.EMPTY_HAND, data.emptyHand.customItemAnimations);
        }

        if (data.emptyHand.betterCombat != null) {
          ToolTuning.applyGroupBetterCombat(VanillaFirstPersonItemLayer.ToolKind.EMPTY_HAND, data.emptyHand.betterCombat);
        }

        if (data.emptyHand.transforms != null || data.emptyHand.physics != null) {
          VanillaFirstPersonItemLayer.ToolKind kindx = VanillaFirstPersonItemLayer.ToolKind.EMPTY_HAND;
          PunchyTuningConfig.SideSet setx = data.emptyHand.transforms;
          PunchyTuningConfig.PhysicsEntry physicsEntryxx = resolvePhysicsEntry(data.emptyHand.physics);
          ToolTuning.PhysicsMode groupPhysicsx = resolvePhysicsMode(physicsEntryxx);
          ToolTuning.PhysicsSettings groupSettingsx = resolvePhysicsSettings(physicsEntryxx);
          Boolean groupDisableSprintLateralTiltx = data.emptyHand.disableSprintLateralTilt;
          Boolean groupKeepMainArmTuningx = data.emptyHand.keepTriggerArmTuning;
          Boolean groupKeepArmTuningRightx = resolveSideKeepArmTuning(data.emptyHand.keepArmTuning, data.emptyHand.keepArmTuningR);
          Boolean groupKeepArmTuningLeftx = resolveSideKeepArmTuning(data.emptyHand.keepArmTuning, data.emptyHand.keepArmTuningL);
          if (groupPhysicsx != null) {
            if (setx != null) {
              if (setx.right != null && (setx.right.physics == null || setx.right.physics.isBlank())) {
                setx.right.physics = groupPhysicsx.name();
              }

              if (setx.left != null && (setx.left.physics == null || setx.left.physics.isBlank())) {
                setx.left.physics = groupPhysicsx.name();
              }
            }

            if (setx == null || setx.right == null) {
              ToolTuning.Profile profilexx = ToolTuning.get(kindx, false);
              if (profilexx != null) {
                profilexx.physicsMode = groupPhysicsx;
                if (groupSettingsx != null) {
                  profilexx.physicsSettings = groupSettingsx.copy();
                }

                ToolTuning.commitKind(kindx, false);
              }
            }

            if (setx == null || setx.left == null) {
              ToolTuning.Profile profilexx = ToolTuning.get(kindx, true);
              if (profilexx != null) {
                profilexx.physicsMode = groupPhysicsx;
                if (groupSettingsx != null) {
                  profilexx.physicsSettings = groupSettingsx.copy();
                }

                ToolTuning.commitKind(kindx, true);
              }
            }
          }

          if (groupDisableSprintLateralTiltx != null) {
            if (setx != null) {
              if (setx.right != null && setx.right.disableSprintLateralTilt == null) {
                setx.right.disableSprintLateralTilt = groupDisableSprintLateralTiltx;
              }

              if (setx.left != null && setx.left.disableSprintLateralTilt == null) {
                setx.left.disableSprintLateralTilt = groupDisableSprintLateralTiltx;
              }
            }

            if (setx == null || setx.right == null) {
              ToolTuning.Profile profilexx = ToolTuning.get(kindx, false);
              if (profilexx != null) {
                profilexx.disableSprintLateralTilt = groupDisableSprintLateralTiltx;
                ToolTuning.commitKind(kindx, false);
              }
            }

            if (setx == null || setx.left == null) {
              ToolTuning.Profile profilexx = ToolTuning.get(kindx, true);
              if (profilexx != null) {
                profilexx.disableSprintLateralTilt = groupDisableSprintLateralTiltx;
                ToolTuning.commitKind(kindx, true);
              }
            }
          }

          if (groupKeepArmTuningRightx != null || groupKeepArmTuningLeftx != null) {
            if (setx != null) {
              if (setx.right != null && setx.right.keepArmTuning == null && groupKeepArmTuningRightx != null) {
                setx.right.keepArmTuning = groupKeepArmTuningRightx;
              }

              if (setx.left != null && setx.left.keepArmTuning == null && groupKeepArmTuningLeftx != null) {
                setx.left.keepArmTuning = groupKeepArmTuningLeftx;
              }
            }

            if ((setx == null || setx.right == null) && groupKeepArmTuningRightx != null) {
              ToolTuning.Profile profilexx = ToolTuning.get(kindx, false);
              if (profilexx != null) {
                profilexx.keepArmTuning = groupKeepArmTuningRightx;
                ToolTuning.commitKind(kindx, false);
              }
            }

            if ((setx == null || setx.left == null) && groupKeepArmTuningLeftx != null) {
              ToolTuning.Profile profilexx = ToolTuning.get(kindx, true);
              if (profilexx != null) {
                profilexx.keepArmTuning = groupKeepArmTuningLeftx;
                ToolTuning.commitKind(kindx, true);
              }
            }
          }

          if (groupKeepMainArmTuningx != null) {
            if (setx != null) {
              if (setx.right != null && setx.right.keepTriggerArmTuning == null) {
                setx.right.keepTriggerArmTuning = groupKeepMainArmTuningx;
              }

              if (setx.left != null && setx.left.keepTriggerArmTuning == null) {
                setx.left.keepTriggerArmTuning = groupKeepMainArmTuningx;
              }
            }

            if (setx == null || setx.right == null) {
              ToolTuning.Profile profilexx = ToolTuning.get(kindx, false);
              if (profilexx != null) {
                profilexx.keepTriggerArmTuning = groupKeepMainArmTuningx;
                ToolTuning.commitKind(kindx, false);
              }
            }

            if (setx == null || setx.left == null) {
              ToolTuning.Profile profilexx = ToolTuning.get(kindx, true);
              if (profilexx != null) {
                profilexx.keepTriggerArmTuning = groupKeepMainArmTuningx;
                ToolTuning.commitKind(kindx, true);
              }
            }
          }

          if (setx != null) {
            if (setx.right != null) {
              ToolTuning.Profile profilexx = setx.right.toTool();
              if (groupDisableSprintLateralTiltx != null && setx.right.disableSprintLateralTilt == null) {
                profilexx.disableSprintLateralTilt = groupDisableSprintLateralTiltx;
              }

              if (groupKeepArmTuningRightx != null && setx.right.keepArmTuning == null) {
                profilexx.keepArmTuning = groupKeepArmTuningRightx;
              }

              if (groupKeepMainArmTuningx != null && setx.right.keepTriggerArmTuning == null) {
                profilexx.keepTriggerArmTuning = groupKeepMainArmTuningx;
              }

              if (groupPhysicsx != null && (setx.right.physics == null || setx.right.physics.isBlank())) {
                profilexx.physicsMode = groupPhysicsx;
              }

              if (groupSettingsx != null && groupPhysicsx != null && profilexx.physicsMode == groupPhysicsx) {
                profilexx.physicsSettings = groupSettingsx.copy();
              }

              ToolTuning.apply(kindx, false, profilexx);
              ToolTuning.markKindDetached(kindx, false);
            }

            if (setx.left != null) {
              ToolTuning.Profile profilexxx = setx.left.toTool();
              if (groupDisableSprintLateralTiltx != null && setx.left.disableSprintLateralTilt == null) {
                profilexxx.disableSprintLateralTilt = groupDisableSprintLateralTiltx;
              }

              if (groupKeepArmTuningLeftx != null && setx.left.keepArmTuning == null) {
                profilexxx.keepArmTuning = groupKeepArmTuningLeftx;
              }

              if (groupKeepMainArmTuningx != null && setx.left.keepTriggerArmTuning == null) {
                profilexxx.keepTriggerArmTuning = groupKeepMainArmTuningx;
              }

              if (groupPhysicsx != null && (setx.left.physics == null || setx.left.physics.isBlank())) {
                profilexxx.physicsMode = groupPhysicsx;
              }

              if (groupSettingsx != null && groupPhysicsx != null && profilexxx.physicsMode == groupPhysicsx) {
                profilexxx.physicsSettings = groupSettingsx.copy();
              }

              ToolTuning.apply(kindx, true, profilexxx);
              ToolTuning.markKindDetached(kindx, true);
            }
          }
        }

        if (data.emptyHand.armTransforms != null) {
          PunchyTuningConfig.SideSet armSet = data.emptyHand.armTransforms;
          PlayerArmModelLayer.ToolKind armKind = PlayerArmModelLayer.ToolKind.EMPTY_HAND;
          if (armSet.right != null) {
            ArmToolTuning.apply(armKind, false, deserializeKindArmProfileForRuntime(false, armSet.right.toArm()));
            ArmToolTuning.markKindDetached(armKind, false);
          }

          if (armSet.left != null) {
            ArmToolTuning.apply(armKind, true, deserializeKindArmProfileForRuntime(true, armSet.left.toArm()));
            ArmToolTuning.markKindDetached(armKind, true);
          }
        }
      }

      PunchyTuningConfig.SideSet globalArm = resolveGlobalArm(data);
      if (globalArm != null) {
        if (globalArm.right != null) {
          ArmToolTuning.applyGlobal(false, globalArm.right.toArm());
        }

        if (globalArm.left != null) {
          ArmToolTuning.applyGlobal(true, globalArm.left.toArm());
        }

        ArmMeshTuning.resetGlobal(false);
        ArmMeshTuning.resetGlobal(true);
      }

      if (data.armMesh != null) {
        PunchyTuningConfig.SideSet meshSet = data.armMesh.get("global");
        if (meshSet != null) {
          if (meshSet.right != null) {
            ArmMeshTuning.applyGlobal(false, meshSet.right.toArmMesh());
          }

          if (meshSet.left != null) {
            ArmMeshTuning.applyGlobal(true, meshSet.left.toArmMesh());
          }
        }
      }

      if (data.chestProxy != null) {
        applyChestProxy(data.chestProxy);
      }

      if (data.fluidProxy != null) {
        applyFluidProxy(data.fluidProxy);
      }

      if (data.enchantParticleProxy != null) {
        applyEnchantParticleProxy(data.enchantParticleProxy);
      }

      if (data.paddleProxy != null) {
        applyPaddleProxy(data.paddleProxy);
      }

      if (data.fishingLineProxy != null) {
        applyFishingLineProxy(data.fishingLineProxy);
      }

      if (data.itemSpecific != null) {
        for (Entry<String, PunchyTuningConfig.SpecificEntry> entryx : data.itemSpecific.entrySet()) {
          if (entryx != null && entryx.getValue() != null) {
            Identifier id = resolveSpecificItemId(entryx.getKey());
            if (id != null) {
              VanillaFirstPersonItemLayer.ToolKind kindxx = null;
              if (entryx.getValue().kind != null) {
                try {
                  kindxx = VanillaFirstPersonItemLayer.ToolKind.valueOf(entryx.getValue().kind);
                } catch (IllegalArgumentException var24) {
                }
              }

              if (kindxx == null) {
                Item item = Registries.ITEM.getOptionalValue(id).orElse(Items.AIR);
                if (item != Items.AIR) {
                  ItemStack dummyStackx = new ItemStack(item);
                  kindxx = ToolKindResolver.resolveItemKind(dummyStackx, VanillaFirstPersonItemLayer.ToolKind.INGREDIENT);
                }
              }

              PunchyTuningConfig.SideSet transforms = entryx.getValue().transforms;
              ToolTuning.Profile rightx = transforms != null && transforms.right != null ? transforms.right.toTool() : null;
              ToolTuning.Profile leftx = transforms != null && transforms.left != null ? transforms.left.toTool() : null;
              Boolean specificDisableSprintLateralTilt = entryx.getValue().disableSprintLateralTilt;
              Boolean specificKeepMainArmTuning = entryx.getValue().keepTriggerArmTuning;
              Boolean specificKeepArmTuningRight = resolveSideKeepArmTuning(entryx.getValue().keepArmTuning, entryx.getValue().keepArmTuningR);
              Boolean specificKeepArmTuningLeft = resolveSideKeepArmTuning(entryx.getValue().keepArmTuning, entryx.getValue().keepArmTuningL);
              if (specificDisableSprintLateralTilt != null) {
                if (transforms != null) {
                  if (transforms.right != null && transforms.right.disableSprintLateralTilt == null && rightx != null) {
                    rightx.disableSprintLateralTilt = specificDisableSprintLateralTilt;
                  }

                  if (transforms.left != null && transforms.left.disableSprintLateralTilt == null && leftx != null) {
                    leftx.disableSprintLateralTilt = specificDisableSprintLateralTilt;
                  }
                }

                if ((transforms == null || transforms.right == null) && kindxx != null) {
                  ToolTuning.Profile profilexxxx = ToolTuning.getSpecificProfile(id, kindxx, false);
                  if (profilexxxx != null) {
                    profilexxxx.disableSprintLateralTilt = specificDisableSprintLateralTilt;
                  }
                }

                if ((transforms == null || transforms.left == null) && kindxx != null) {
                  ToolTuning.Profile profilexxxx = ToolTuning.getSpecificProfile(id, kindxx, true);
                  if (profilexxxx != null) {
                    profilexxxx.disableSprintLateralTilt = specificDisableSprintLateralTilt;
                  }
                }
              }

              if (specificKeepArmTuningRight != null || specificKeepArmTuningLeft != null) {
                if (transforms != null) {
                  if (transforms.right != null && transforms.right.keepArmTuning == null && rightx != null && specificKeepArmTuningRight != null) {
                    rightx.keepArmTuning = specificKeepArmTuningRight;
                  }

                  if (transforms.left != null && transforms.left.keepArmTuning == null && leftx != null && specificKeepArmTuningLeft != null) {
                    leftx.keepArmTuning = specificKeepArmTuningLeft;
                  }
                }

                if ((transforms == null || transforms.right == null) && specificKeepArmTuningRight != null && kindxx != null) {
                  ToolTuning.Profile profilexxxx = ToolTuning.getSpecificProfile(id, kindxx, false);
                  if (profilexxxx != null) {
                    profilexxxx.keepArmTuning = specificKeepArmTuningRight;
                  }
                }

                if ((transforms == null || transforms.left == null) && specificKeepArmTuningLeft != null && kindxx != null) {
                  ToolTuning.Profile profilexxxx = ToolTuning.getSpecificProfile(id, kindxx, true);
                  if (profilexxxx != null) {
                    profilexxxx.keepArmTuning = specificKeepArmTuningLeft;
                  }
                }
              }

              if (specificKeepMainArmTuning != null) {
                if (transforms != null) {
                  if (transforms.right != null && transforms.right.keepTriggerArmTuning == null && rightx != null) {
                    rightx.keepTriggerArmTuning = specificKeepMainArmTuning;
                  }

                  if (transforms.left != null && transforms.left.keepTriggerArmTuning == null && leftx != null) {
                    leftx.keepTriggerArmTuning = specificKeepMainArmTuning;
                  }
                }

                if ((transforms == null || transforms.right == null) && kindxx != null) {
                  ToolTuning.Profile profilexxxx = ToolTuning.getSpecificProfile(id, kindxx, false);
                  if (profilexxxx != null) {
                    profilexxxx.keepTriggerArmTuning = specificKeepMainArmTuning;
                  }
                }

                if ((transforms == null || transforms.left == null) && kindxx != null) {
                  ToolTuning.Profile profilexxxx = ToolTuning.getSpecificProfile(id, kindxx, true);
                  if (profilexxxx != null) {
                    profilexxxx.keepTriggerArmTuning = specificKeepMainArmTuning;
                  }
                }
              }

              PunchyTuningConfig.PhysicsEntry physicsEntryxxx = resolvePhysicsEntry(entryx.getValue().physics);
              ToolTuning.PhysicsMode specificPhysics = resolvePhysicsMode(physicsEntryxxx);
              ToolTuning.PhysicsSettings specificSettings = resolvePhysicsSettings(physicsEntryxxx);
              if (specificPhysics != null) {
                if (rightx != null && (transforms.right == null || transforms.right.physics == null)) {
                  rightx.physicsMode = specificPhysics;
                }

                if (leftx != null && (transforms.left == null || transforms.left.physics == null)) {
                  leftx.physicsMode = specificPhysics;
                }

                if (kindxx != null) {
                  if (transforms == null || transforms.right == null) {
                    ToolTuning.Profile profilexxxx = ToolTuning.getSpecificProfile(id, kindxx, false);
                    if (profilexxxx != null) {
                      profilexxxx.physicsMode = specificPhysics;
                      if (specificSettings != null) {
                        profilexxxx.physicsSettings = specificSettings.copy();
                      }
                    }
                  }

                  if (transforms == null || transforms.left == null) {
                    ToolTuning.Profile profilexxxx = ToolTuning.getSpecificProfile(id, kindxx, true);
                    if (profilexxxx != null) {
                      profilexxxx.physicsMode = specificPhysics;
                      if (specificSettings != null) {
                        profilexxxx.physicsSettings = specificSettings.copy();
                      }
                    }
                  }
                }
              }

              if (specificSettings != null && specificPhysics != null) {
                if (rightx != null && rightx.physicsMode == specificPhysics) {
                  rightx.physicsSettings = specificSettings.copy();
                }

                if (leftx != null && leftx.physicsMode == specificPhysics) {
                  leftx.physicsSettings = specificSettings.copy();
                }
              }

              if (kindxx != null) {
                applySpecificRuntimeFlags(id, entryx.getValue().disableWalkOnWater, entryx.getValue().disableDryOut, entryx.getValue().disableSwiming);
                applyGroupRuntimeFlags(kindxx, entryx.getValue().disableWalkOnWater, entryx.getValue().disableDryOut, entryx.getValue().disableSwiming);
                applyItemLevelFishingRodFlags(
                  entryx.getValue().customAnimation, entryx.getValue().disableWalkOnWater, entryx.getValue().disableDryOut, entryx.getValue().disableSwiming
                );
                ToolTuning.applySpecific(
                  id,
                  entryx.getValue().customModelData,
                  kindxx,
                  entryx.getValue().renamed,
                  entryx.getValue().model,
                  entryx.getValue().customAnimation,
                  entryx.getValue().customItemAnimations,
                  readCompatParticleEffects(entryx.getValue()),
                  entryx.getValue().betterCombat,
                  entryx.getValue().bonePhysics,
                  rightx,
                  leftx
                );
              }

              PunchyTuningConfig.SideSet armTransforms = entryx.getValue().armTransforms;
              if (armTransforms != null) {
                PlayerArmModelLayer.ToolKind armKindx = null;
                if (entryx.getValue().armKind != null) {
                  try {
                    armKindx = PlayerArmModelLayer.ToolKind.valueOf(entryx.getValue().armKind);
                  } catch (IllegalArgumentException var23) {
                  }
                }

                if (armKindx == null && entryx.getValue().kind != null) {
                  try {
                    armKindx = PlayerArmModelLayer.ToolKind.valueOf(entryx.getValue().kind);
                  } catch (IllegalArgumentException var22) {
                    armKindx = PlayerArmModelLayer.ToolKind.AXE;
                  }
                }

                if (armKindx == null) {
                  armKindx = PlayerArmModelLayer.ToolKind.AXE;
                }

                ArmToolTuning.Profile armRight = armTransforms.right != null
                  ? deserializeSpecificArmProfileFromSource(armKindx, false, armTransforms.right.toArm())
                  : null;
                ArmToolTuning.Profile armLeft = armTransforms.left != null
                  ? deserializeSpecificArmProfileFromSource(armKindx, true, armTransforms.left.toArm())
                  : null;
                ArmToolTuning.applySpecific(id, armKindx, armRight, armLeft);
              }
            }
          }
        }
      }

      ToolTuning.refreshAll();
    }
  }

  private static void applyChestProxy(Map<String, PunchyTuningConfig.Pose> proxyData) {
    if (proxyData != null) {
      for (Entry<String, PunchyTuningConfig.Pose> entry : proxyData.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          ChestProxyTuning.Kind kind = parseChestProxyKind(entry.getKey());
          if (kind != null) {
            ChestProxyTuning.Profile profile = entry.getValue().toChestProxy();
            ChestProxyTuning.apply(kind, profile);
          }
        }
      }
    }
  }

  private static void applyFluidProxy(Map<String, PunchyTuningConfig.Pose> proxyData) {
    if (proxyData != null) {
      for (Entry<String, PunchyTuningConfig.Pose> entry : proxyData.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          FluidProxyTuning.Kind kind = parseFluidProxyKind(entry.getKey());
          if (kind != null) {
            FluidProxyTuning.Profile profile = entry.getValue().toFluidProxy();
            FluidProxyTuning.apply(kind, profile);
          }
        }
      }
    }
  }

  private static void applyEnchantParticleProxy(Map<String, PunchyTuningConfig.Pose> proxyData) {
    if (proxyData != null) {
      for (Entry<String, PunchyTuningConfig.Pose> entry : proxyData.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          PunchyTuningConfig.EnchantParticleProxySide side = parseEnchantParticleProxySide(entry.getKey());
          EnchantParticleProxyTuning.Kind kind = parseEnchantParticleProxyKind(entry.getKey());
          if (kind != null) {
            EnchantParticleProxyTuning.Profile profile = entry.getValue().toEnchantParticleProxy();
            if (side == PunchyTuningConfig.EnchantParticleProxySide.LEFT) {
              EnchantParticleProxyTuning.apply(kind, true, profile);
            } else if (side == PunchyTuningConfig.EnchantParticleProxySide.RIGHT) {
              EnchantParticleProxyTuning.apply(kind, false, profile);
            } else {
              EnchantParticleProxyTuning.apply(kind, false, profile);
              EnchantParticleProxyTuning.apply(kind, true, profile);
            }
          }
        }
      }
    }
  }

  private static void applyPaddleProxy(Map<String, PunchyTuningConfig.Pose> proxyData) {
    if (proxyData != null) {
      for (Entry<String, PunchyTuningConfig.Pose> entry : proxyData.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          PunchyTuningConfig.PaddleProxySide side = parsePaddleProxySide(entry.getKey());
          PaddleProxyTuning.Kind kind = parsePaddleProxyKind(entry.getKey());
          if (kind != null) {
            PaddleProxyTuning.Profile profile = entry.getValue().toPaddleProxy();
            if (side == PunchyTuningConfig.PaddleProxySide.LEFT) {
              PaddleProxyTuning.apply(kind, true, profile);
            } else if (side == PunchyTuningConfig.PaddleProxySide.RIGHT) {
              PaddleProxyTuning.apply(kind, false, profile);
            } else {
              PaddleProxyTuning.apply(kind, false, profile);
              PaddleProxyTuning.apply(kind, true, profile);
            }
          }
        }
      }
    }
  }

  private static void applyFishingLineProxy(Map<String, PunchyTuningConfig.Pose> proxyData) {
    if (proxyData != null) {
      for (Entry<String, PunchyTuningConfig.Pose> entry : proxyData.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          PunchyTuningConfig.FishingLineProxySide side = parseFishingLineProxySide(entry.getKey());
          FishingLineProxyTuning.Kind kind = parseFishingLineProxyKind(entry.getKey());
          if (kind != null) {
            FishingLineProxyTuning.Profile profile = entry.getValue().toFishingLineProxy();
            if (side == PunchyTuningConfig.FishingLineProxySide.LEFT) {
              FishingLineProxyTuning.apply(kind, true, profile);
            } else if (side == PunchyTuningConfig.FishingLineProxySide.RIGHT) {
              FishingLineProxyTuning.apply(kind, false, profile);
            } else {
              FishingLineProxyTuning.apply(kind, false, profile);
              FishingLineProxyTuning.apply(kind, true, profile);
            }
          }
        }
      }
    }
  }

  private static Map<String, PunchyTuningConfig.Pose> captureChestProxy() {
    Map<String, PunchyTuningConfig.Pose> out = new HashMap<>();

    for (ChestProxyTuning.Kind kind : ChestProxyTuning.Kind.values()) {
      ChestProxyTuning.Profile profile = ChestProxyTuning.get(kind);
      if (profile != null) {
        out.put(kind.name().toLowerCase(Locale.ROOT), PunchyTuningConfig.Pose.fromChestProxy(profile));
      }
    }

    return out;
  }

  private static Map<String, PunchyTuningConfig.Pose> captureFluidProxy() {
    Map<String, PunchyTuningConfig.Pose> out = new HashMap<>();

    for (FluidProxyTuning.Kind kind : FluidProxyTuning.Kind.values()) {
      FluidProxyTuning.Profile profile = FluidProxyTuning.get(kind);
      if (profile != null) {
        out.put(kind.name().toLowerCase(Locale.ROOT), PunchyTuningConfig.Pose.fromFluidProxy(profile));
      }
    }

    return out;
  }

  private static Map<String, PunchyTuningConfig.Pose> captureEnchantParticleProxy() {
    Map<String, PunchyTuningConfig.Pose> out = new HashMap<>();

    for (EnchantParticleProxyTuning.Kind kind : EnchantParticleProxyTuning.Kind.values()) {
      EnchantParticleProxyTuning.Profile right = EnchantParticleProxyTuning.get(kind, false);
      EnchantParticleProxyTuning.Profile left = EnchantParticleProxyTuning.get(kind, true);
      if (right != null) {
        out.put(kind.name().toLowerCase(Locale.ROOT) + "_right", PunchyTuningConfig.Pose.fromEnchantParticleProxy(right));
      }

      if (left != null) {
        out.put(kind.name().toLowerCase(Locale.ROOT) + "_left", PunchyTuningConfig.Pose.fromEnchantParticleProxy(left));
      }
    }

    return out;
  }

  private static Map<String, PunchyTuningConfig.Pose> capturePaddleProxy() {
    Map<String, PunchyTuningConfig.Pose> out = new HashMap<>();

    for (PaddleProxyTuning.Kind kind : PaddleProxyTuning.Kind.values()) {
      PaddleProxyTuning.Profile right = PaddleProxyTuning.get(kind, false);
      PaddleProxyTuning.Profile left = PaddleProxyTuning.get(kind, true);
      if (right != null) {
        out.put(kind.name().toLowerCase(Locale.ROOT) + "_right", PunchyTuningConfig.Pose.fromPaddleProxy(right));
      }

      if (left != null) {
        out.put(kind.name().toLowerCase(Locale.ROOT) + "_left", PunchyTuningConfig.Pose.fromPaddleProxy(left));
      }
    }

    return out;
  }

  private static Map<String, PunchyTuningConfig.Pose> captureFishingLineProxy() {
    Map<String, PunchyTuningConfig.Pose> out = new HashMap<>();

    for (FishingLineProxyTuning.Kind kind : FishingLineProxyTuning.Kind.values()) {
      FishingLineProxyTuning.Profile right = FishingLineProxyTuning.get(kind, false);
      FishingLineProxyTuning.Profile left = FishingLineProxyTuning.get(kind, true);
      if (right != null) {
        out.put(kind.name().toLowerCase(Locale.ROOT) + "_right", PunchyTuningConfig.Pose.fromFishingLineProxy(right));
      }

      if (left != null) {
        out.put(kind.name().toLowerCase(Locale.ROOT) + "_left", PunchyTuningConfig.Pose.fromFishingLineProxy(left));
      }
    }

    return out;
  }

  private static ChestProxyTuning.Kind parseChestProxyKind(String raw) {
    if (raw == null) {
      return null;
    } else {
      String key = raw.toLowerCase(Locale.ROOT);

      return switch (key) {
        case "boat" -> ChestProxyTuning.Kind.BOAT;
        case "raft" -> ChestProxyTuning.Kind.RAFT;
        case "minecart" -> ChestProxyTuning.Kind.MINECART;
        default -> null;
      };
    }
  }

  private static FluidProxyTuning.Kind parseFluidProxyKind(String raw) {
    if (raw == null) {
      return null;
    } else {
      String key = raw.toLowerCase(Locale.ROOT);

      return switch (key) {
        case "water" -> FluidProxyTuning.Kind.WATER;
        case "lava" -> FluidProxyTuning.Kind.LAVA;
        case "milk" -> FluidProxyTuning.Kind.MILK;
        default -> null;
      };
    }
  }

  private static EnchantParticleProxyTuning.Kind parseEnchantParticleProxyKind(String raw) {
    if (raw == null) {
      return null;
    } else {
      String key = raw.toLowerCase(Locale.ROOT);
      if (key.endsWith("_right")) {
        key = key.substring(0, key.length() - "_right".length());
      } else if (key.endsWith("_left")) {
        key = key.substring(0, key.length() - "_left".length());
      }

      byte var3 = -1;
      switch (key.hashCode()) {
        case 3029737:
          if (key.equals("book")) {
            var3 = 0;
          }
        default:
          return switch (var3) {
            case 0 -> EnchantParticleProxyTuning.Kind.BOOK;
            default -> null;
          };
      }
    }
  }

  private static PaddleProxyTuning.Kind parsePaddleProxyKind(String raw) {
    if (raw == null) {
      return null;
    } else {
      String key = raw.toLowerCase(Locale.ROOT);
      if (key.endsWith("_right")) {
        key = key.substring(0, key.length() - "_right".length());
      } else if (key.endsWith("_left")) {
        key = key.substring(0, key.length() - "_left".length());
      }
      return switch (key) {
        case "boat" -> PaddleProxyTuning.Kind.BOAT;
        case "raft" -> PaddleProxyTuning.Kind.RAFT;
        default -> null;
      };
    }
  }

  private static FishingLineProxyTuning.Kind parseFishingLineProxyKind(String raw) {
    if (raw == null) {
      return null;
    } else {
      String key = raw.toLowerCase(Locale.ROOT);
      if (key.endsWith("_right")) {
        key = key.substring(0, key.length() - "_right".length());
      } else if (key.endsWith("_left")) {
        key = key.substring(0, key.length() - "_left".length());
      }
      return switch (key) {
        case "rod", "fishing_rod" -> FishingLineProxyTuning.Kind.ROD;
        default -> null;
      };
    }
  }

  private static PunchyTuningConfig.PaddleProxySide parsePaddleProxySide(String raw) {
    if (raw == null) {
      return PunchyTuningConfig.PaddleProxySide.BOTH;
    } else {
      String key = raw.toLowerCase(Locale.ROOT);
      if (key.endsWith("_left")) {
        return PunchyTuningConfig.PaddleProxySide.LEFT;
      } else {
        return key.endsWith("_right") ? PunchyTuningConfig.PaddleProxySide.RIGHT : PunchyTuningConfig.PaddleProxySide.BOTH;
      }
    }
  }

  private static PunchyTuningConfig.FishingLineProxySide parseFishingLineProxySide(String raw) {
    if (raw == null) {
      return PunchyTuningConfig.FishingLineProxySide.BOTH;
    } else {
      String key = raw.toLowerCase(Locale.ROOT);
      if (key.endsWith("_left")) {
        return PunchyTuningConfig.FishingLineProxySide.LEFT;
      } else {
        return key.endsWith("_right") ? PunchyTuningConfig.FishingLineProxySide.RIGHT : PunchyTuningConfig.FishingLineProxySide.BOTH;
      }
    }
  }

  private static PunchyTuningConfig.EnchantParticleProxySide parseEnchantParticleProxySide(String raw) {
    if (raw == null) {
      return PunchyTuningConfig.EnchantParticleProxySide.BOTH;
    } else {
      String key = raw.toLowerCase(Locale.ROOT);
      if (key.endsWith("_left")) {
        return PunchyTuningConfig.EnchantParticleProxySide.LEFT;
      } else {
        return key.endsWith("_right") ? PunchyTuningConfig.EnchantParticleProxySide.RIGHT : PunchyTuningConfig.EnchantParticleProxySide.BOTH;
      }
    }
  }

  public static void saveCurrent() {
    try {
      PunchyTuningConfig.Data data = captureCurrent();
      if (INITIAL_STATE != null) {
        PunchyTuningConfig.Data sessionDelta = computeDelta(INITIAL_STATE, data);
        sessionDelta.globalItem = null;
        sessionDelta.globalArm = null;
        sessionDelta.armMesh = null;
        saveHelperData(sessionDelta);
      }

      String compatTarget = Punchy.ACTIVE_COMPAT_EDIT_TARGET;
      if (compatTarget != null && !compatTarget.isBlank()) {
        PunchyTuningConfig.Data toSave = BASELINE_STATE != null ? computeDelta(BASELINE_STATE, data) : data;
        saveCompatData(compatTarget, toSave);
      } else {
        Path activeProfile = TuningProfileManager.getActiveProfileFilePath();
        if (activeProfile != null) {
          saveCurrentProfileDeltaToFile(activeProfile);
        } else {
          PunchyTuningConfig.Data toSave = INITIAL_STATE != null ? computeDelta(INITIAL_STATE, data) : data;
          saveData(toSave);
        }

        BASELINE_STATE = data;
      }
    } catch (Exception var4) {
    }
  }

  public static boolean saveCurrentDeltaToFile(Path targetFile) {
    if (targetFile == null) {
      return false;
    } else {
      try {
        PunchyTuningConfig.Data current = captureCurrent();
        PunchyTuningConfig.Data toSave = BASELINE_STATE != null ? computeDelta(BASELINE_STATE, current) : current;
        if (toSave == null) {
          toSave = new PunchyTuningConfig.Data();
        }

        pruneEmptyCollections(toSave);
        Path parent = targetFile.getParent();
        if (parent != null) {
          Files.createDirectories(parent);
        }

        try (FileWriter writer = new FileWriter(targetFile.toFile())) {
          GSON.toJson(toSave, writer);
        }

        INITIAL_STATE = copyData(current);
        return true;
      } catch (Exception var9) {
        return false;
      }
    }
  }

  public static boolean saveCurrentProfileDeltaToFile(Path targetFile) {
    if (targetFile == null) {
      return false;
    } else {
      try {
        PunchyTuningConfig.Data current = captureCurrent();
        PunchyTuningConfig.Data toSave = buildProfileSaveData(targetFile, current);
        if (toSave == null) {
          toSave = new PunchyTuningConfig.Data();
        }

        pruneEmptyCollections(toSave);
        Path parent = targetFile.getParent();
        if (parent != null) {
          Files.createDirectories(parent);
        }

        try (FileWriter writer = new FileWriter(targetFile.toFile())) {
          GSON.toJson(toSave, writer);
        }

        return true;
      } catch (Exception var9) {
        return false;
      }
    }
  }

  private static PunchyTuningConfig.Data buildProfileSaveData(Path targetFile, PunchyTuningConfig.Data current) {
    PunchyTuningConfig.Data sessionDelta = INITIAL_STATE != null ? computeDelta(INITIAL_STATE, current) : copyData(current);
    if (sessionDelta == null) {
      sessionDelta = new PunchyTuningConfig.Data();
    }

    PunchyTuningConfig.Data mergedProfile = mergeData(readDataFile(targetFile), copyData(sessionDelta));
    if (mergedProfile == null) {
      mergedProfile = new PunchyTuningConfig.Data();
    }

    if (DEFAULTS_RESOURCE_STATE == null) {
      pruneEmptyCollections(mergedProfile);
      return mergedProfile;
    } else {
      PunchyTuningConfig.Data effective = mergeData(copyData(DEFAULTS_RESOURCE_STATE), copyData(mergedProfile));
      PunchyTuningConfig.Data canonical = computeDelta(DEFAULTS_RESOURCE_STATE, effective);
      if (canonical == null) {
        canonical = new PunchyTuningConfig.Data();
      }

      if (mergedProfile.itemSpecific != null && !mergedProfile.itemSpecific.isEmpty()) {
        canonical.itemSpecific = copySpecificMapForProfile(mergedProfile.itemSpecific);
      }

      pruneEmptyCollections(canonical);
      return canonical;
    }
  }

  private static Map<String, PunchyTuningConfig.SpecificEntry> copySpecificMapForProfile(Map<String, PunchyTuningConfig.SpecificEntry> source) {
    if (source != null && !source.isEmpty()) {
      Map<String, PunchyTuningConfig.SpecificEntry> copy = new HashMap<>();

      for (Entry<String, PunchyTuningConfig.SpecificEntry> entry : source.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          copy.put(entry.getKey(), copySpecificEntryForProfile(entry.getValue()));
        }
      }

      return copy.isEmpty() ? null : copy;
    } else {
      return null;
    }
  }

  private static PunchyTuningConfig.Data readDataFile(Path file) {
    if (file != null && Files.isRegularFile(file)) {
      try {
        PunchyTuningConfig.Data var2;
        try (FileReader reader = new FileReader(file.toFile())) {
          var2 = (PunchyTuningConfig.Data)GSON.fromJson(reader, PunchyTuningConfig.Data.class);
        }

        return var2;
      } catch (Exception var6) {
        return null;
      }
    } else {
      return null;
    }
  }

  private static void applyMixSelectionsFromActiveProfile(JsonObject activeProfileJson) {
  }

  private static void persistMixSelectionsToActiveProfile() {
  }

  private static JsonObject readJsonObjectFile(Path file) {
    if (file != null && Files.isRegularFile(file)) {
      try {
        JsonObject var3;
        try (FileReader reader = new FileReader(file.toFile())) {
          JsonElement element = (JsonElement)GSON.fromJson(reader, JsonElement.class);
          var3 = element != null && element.isJsonObject() ? element.getAsJsonObject() : null;
        }

        return var3;
      } catch (Exception var6) {
        return null;
      }
    } else {
      return null;
    }
  }

  private static void injectMixSelectionsIntoProfileJson(JsonObject root, PunchyConfig.Data snapshot) {
    if (root != null) {
      if (snapshot == null) {
        root.remove("animationPackSelections");
        root.remove("animationPackTypeSelections");
        root.remove("mixSpecificForceOverride");
      } else {
        writeStringMap(root, "animationPackSelections", snapshot.animationPackSelections);
        writeStringMap(root, "animationPackTypeSelections", snapshot.animationPackTypeSelections);
        writeBooleanMap(root, "mixSpecificForceOverride", snapshot.mixSpecificForceOverride);
      }
    }
  }

  private static LinkedHashMap<String, String> readStringMap(JsonObject root, String key) {
    LinkedHashMap<String, String> result = new LinkedHashMap<>();
    if (root != null && key != null && root.has(key) && root.get(key).isJsonObject()) {
      JsonObject obj = root.getAsJsonObject(key);

      for (Entry<String, JsonElement> entry : obj.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null && !entry.getValue().isJsonNull()) {
          try {
            String value = entry.getValue().getAsString();
            if (value != null && !value.isBlank()) {
              result.put(entry.getKey(), value);
            }
          } catch (Exception var7) {
          }
        }
      }

      return result;
    } else {
      return result;
    }
  }

  private static LinkedHashMap<String, Boolean> readBooleanMap(JsonObject root, String key) {
    LinkedHashMap<String, Boolean> result = new LinkedHashMap<>();
    if (root != null && key != null && root.has(key) && root.get(key).isJsonObject()) {
      JsonObject obj = root.getAsJsonObject(key);

      for (Entry<String, JsonElement> entry : obj.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null && !entry.getValue().isJsonNull()) {
          try {
            result.put(entry.getKey(), entry.getValue().getAsBoolean());
          } catch (Exception var7) {
          }
        }
      }

      return result;
    } else {
      return result;
    }
  }

  private static void writeStringMap(JsonObject root, String key, Map<String, String> values) {
    if (root != null && key != null) {
      if (values != null && !values.isEmpty()) {
        JsonObject obj = new JsonObject();

        for (Entry<String, String> entry : values.entrySet()) {
          if (entry != null && entry.getKey() != null && entry.getValue() != null && !entry.getValue().isBlank()) {
            obj.addProperty(entry.getKey(), entry.getValue());
          }
        }

        if (obj.size() == 0) {
          root.remove(key);
        } else {
          root.add(key, obj);
        }
      } else {
        root.remove(key);
      }
    }
  }

  private static void writeBooleanMap(JsonObject root, String key, Map<String, Boolean> values) {
    if (root != null && key != null) {
      if (values != null && !values.isEmpty()) {
        JsonObject obj = new JsonObject();

        for (Entry<String, Boolean> entry : values.entrySet()) {
          if (entry != null && entry.getKey() != null && entry.getValue() != null) {
            obj.addProperty(entry.getKey(), entry.getValue());
          }
        }

        if (obj.size() == 0) {
          root.remove(key);
        } else {
          root.add(key, obj);
        }
      } else {
        root.remove(key);
      }
    }
  }

  public static boolean exportTuningHelperDevAndOpen() {
    try {
      Path exportDir = getConfigDirectory().resolve("punchy").resolve("dev_tuning_helper");
      Files.createDirectories(exportDir);
      Path target = exportDir.resolve("tuning_helper_dev.json");
      if (!saveCurrentDeltaToFile(target)) {
        return false;
      } else {
        Util.getOperatingSystem().open(exportDir);
        return true;
      }
    } catch (Exception var3) {
      try {
        Path exportDirx = getConfigDirectory().resolve("punchy").resolve("dev_tuning_helper");
        if (Desktop.isDesktopSupported()) {
          Desktop.getDesktop().open(exportDirx.toFile());
          return true;
        }
      } catch (Exception var2) {
      }

      return false;
    }
  }

  private static void saveHelperData(PunchyTuningConfig.Data data) {
    Path configDir = getConfigDirectory();

    try {
      Files.createDirectories(configDir.resolve("punchy"));
      File file = configDir.resolve("punchy").resolve("creator_tuning_helper.json").toFile();

      try (FileWriter writer = new FileWriter(file)) {
        GSON.toJson(data, writer);
      }
    } catch (Exception var8) {
    }
  }

  private static PunchyTuningConfig.Data captureCurrent() {
    PunchyTuningConfig.Data d = new PunchyTuningConfig.Data();

    for (VanillaFirstPersonItemLayer.ToolKind kind : VanillaFirstPersonItemLayer.ToolKind.values()) {
      PunchyTuningConfig.GroupEntry entry = new PunchyTuningConfig.GroupEntry();
      boolean hasData = false;
      PunchyTuningConfig.SideSet ss = null;
      if (!ToolTuning.isKindAttached(kind, false)) {
        ss = new PunchyTuningConfig.SideSet();
        ss.right = PunchyTuningConfig.Pose.fromTool(ToolTuning.snapshot(kind, false));
      }

      if (!ToolTuning.isKindAttached(kind, true)) {
        if (ss == null) {
          ss = new PunchyTuningConfig.SideSet();
        }

        ss.left = PunchyTuningConfig.Pose.fromTool(ToolTuning.snapshot(kind, true));
      }

      if (ss != null) {
        entry.transforms = ss;
        hasData = true;
      }

      PlayerArmModelLayer.ToolKind armKind = null;

      try {
        armKind = PlayerArmModelLayer.ToolKind.valueOf(kind.name());
      } catch (IllegalArgumentException var11) {
      }

      if (armKind != null) {
        PunchyTuningConfig.SideSet armSS = null;
        if (!ArmToolTuning.isKindAttached(armKind, false)) {
          ArmToolTuning.Profile rightProfile = ArmToolTuning.snapshot(armKind, false);
          if (!isImplicitEmptyHandArmProfile(armKind, false, rightProfile)) {
            armSS = new PunchyTuningConfig.SideSet();
            armSS.right = PunchyTuningConfig.Pose.fromArm(normalizeKindArmProfileForSerialization(armKind, false, rightProfile));
          }
        }

        if (!ArmToolTuning.isKindAttached(armKind, true)) {
          ArmToolTuning.Profile leftProfile = ArmToolTuning.snapshot(armKind, true);
          if (!isImplicitEmptyHandArmProfile(armKind, true, leftProfile)) {
            if (armSS == null) {
              armSS = new PunchyTuningConfig.SideSet();
            }

            armSS.left = PunchyTuningConfig.Pose.fromArm(normalizeKindArmProfileForSerialization(armKind, true, leftProfile));
          }
        }

        if (armSS != null) {
          entry.armTransforms = armSS;
          hasData = true;
        }
      }

      if (hasData) {
        d.item.put(kind.name(), entry);
      }
    }

    PunchyTuningConfig.SideSet globalItem = new PunchyTuningConfig.SideSet();
    globalItem.right = PunchyTuningConfig.Pose.fromTool(ToolTuning.snapshotGlobal(false));
    globalItem.left = PunchyTuningConfig.Pose.fromTool(ToolTuning.snapshotGlobal(true));
    d.globalItem = globalItem;
    PunchyTuningConfig.SideSet globalArm = new PunchyTuningConfig.SideSet();
    globalArm.right = PunchyTuningConfig.Pose.fromArm(ArmToolTuning.snapshotGlobal(false));
    globalArm.left = PunchyTuningConfig.Pose.fromArm(ArmToolTuning.snapshotGlobal(true));
    d.globalArm = globalArm;
    PunchyTuningConfig.SideSet meshSet = new PunchyTuningConfig.SideSet();
    meshSet.right = PunchyTuningConfig.Pose.fromArmMesh(ArmMeshTuning.snapshotGlobal(false));
    meshSet.left = PunchyTuningConfig.Pose.fromArmMesh(ArmMeshTuning.snapshotGlobal(true));
    d.armMesh.put("global", meshSet);
    d.itemSpecific = captureSpecificCurrent();
    d.chestProxy = captureChestProxy();
    d.fluidProxy = captureFluidProxy();
    d.enchantParticleProxy = captureEnchantParticleProxy();
    d.paddleProxy = capturePaddleProxy();
    d.fishingLineProxy = captureFishingLineProxy();
    return d;
  }

  private static void rememberBaseline() {
    BASELINE_STATE = captureCurrent();
  }

  private static boolean isImplicitEmptyHandArmProfile(PlayerArmModelLayer.ToolKind kind, boolean left, ArmToolTuning.Profile current) {
    if (kind == PlayerArmModelLayer.ToolKind.EMPTY_HAND && current != null) {
      ArmToolTuning.Profile defaultEmpty = getDefaultArmEditorBase(kind, left);
      ArmToolTuning.Profile defaultGlobal = getDefaultGlobalArmBase(left);
      ArmToolTuning.Profile currentGlobal = ArmToolTuning.snapshotGlobal(left);
      return defaultEmpty != null && defaultGlobal != null && currentGlobal != null
        ? nearlyEqual(current.scale, currentGlobal.scale + (defaultEmpty.scale - defaultGlobal.scale))
          && nearlyEqual(current.offX, currentGlobal.offX + (defaultEmpty.offX - defaultGlobal.offX))
          && nearlyEqual(current.offY, currentGlobal.offY + (defaultEmpty.offY - defaultGlobal.offY))
          && nearlyEqual(current.offZ, currentGlobal.offZ + (defaultEmpty.offZ - defaultGlobal.offZ))
          && nearlyEqual(current.rotX, defaultEmpty.rotX)
          && nearlyEqual(current.rotY, defaultEmpty.rotY)
          && nearlyEqual(current.rotZ, defaultEmpty.rotZ)
        : false;
    } else {
      return false;
    }
  }

  public static ArmToolTuning.Profile getDefaultArmEditorBase(PlayerArmModelLayer.ToolKind kind, boolean left) {
    PunchyTuningConfig.Data defaults = DEFAULTS_RESOURCE_STATE;
    if (defaults != null && kind != null) {
      PunchyTuningConfig.SideSet direct = null;
      if (kind == PlayerArmModelLayer.ToolKind.EMPTY_HAND && defaults.emptyHand != null) {
        direct = defaults.emptyHand.armTransforms;
      }

      if (direct == null && defaults.item != null) {
        PunchyTuningConfig.GroupEntry group = defaults.item.get(kind.name());
        if (group != null) {
          direct = group.armTransforms;
        }
      }

      PunchyTuningConfig.Pose pose = direct != null ? (left ? direct.left : direct.right) : null;
      if (pose != null) {
        return pose.toArm();
      } else {
        PunchyTuningConfig.SideSet global = defaults.globalArm;
        PunchyTuningConfig.Pose globalPose = global != null ? (left ? global.left : global.right) : null;
        return globalPose != null ? globalPose.toArm() : new ArmToolTuning.Profile(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      }
    } else {
      return new ArmToolTuning.Profile(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
    }
  }

  public static ArmToolTuning.Profile getDefaultGlobalArmBase(boolean left) {
    PunchyTuningConfig.Data defaults = DEFAULTS_RESOURCE_STATE;
    if (defaults != null && defaults.globalArm != null) {
      PunchyTuningConfig.Pose pose = left ? defaults.globalArm.left : defaults.globalArm.right;
      return pose != null ? pose.toArm() : new ArmToolTuning.Profile(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
    } else {
      return new ArmToolTuning.Profile(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
    }
  }

  private static Map<String, PunchyTuningConfig.SpecificEntry> captureSpecificCurrent() {
    Map<String, PunchyTuningConfig.SpecificEntry> out = new HashMap<>();
    List<ToolTuning.SpecificSnapshotDetailed> itemSnapshotDetailed = ToolTuning.snapshotSpecificsDetailed();
    Map<Identifier, ArmToolTuning.SpecificSnapshot> armSnapshot = ArmToolTuning.snapshotSpecifics();
    Set<Identifier> capturedItemIds = new HashSet<>();

    for (ToolTuning.SpecificSnapshotDetailed itemSpec : itemSnapshotDetailed) {
      if (itemSpec != null && itemSpec.itemId() != null) {
        Identifier id = itemSpec.itemId();
        PunchyTuningConfig.SpecificEntry entry = new PunchyTuningConfig.SpecificEntry();
        VanillaFirstPersonItemLayer.ToolKind resolvedItemKind = itemSpec != null && itemSpec.kind() != null ? itemSpec.kind() : resolveCurrentItemKind(id);
        if (resolvedItemKind != null) {
          entry.kind = resolvedItemKind.name();
        }

        ToolTuning.Profile itemRight = resolveEffectiveSpecificItemProfile(itemSpec.right(), resolvedItemKind, false);
        ToolTuning.Profile itemLeft = resolveEffectiveSpecificItemProfile(itemSpec.left(), resolvedItemKind, true);
        entry.transforms = captureSpecificItemTransforms(itemRight, itemLeft);
        applySpecificToolMetadata(entry, entry.transforms, itemRight, itemLeft);
        entry.customModelData = itemSpec.customModelData();
        entry.renamed = itemSpec.renamed();
        if (itemSpec.model() != null && !itemSpec.model().isBlank()) {
          entry.model = itemSpec.model();
        }

        ArmToolTuning.SpecificSnapshot armSpec = armSnapshot.get(id);
        PlayerArmModelLayer.ToolKind resolvedArmKind = armSpec != null && armSpec.kind() != null ? armSpec.kind() : resolveCurrentArmKind(id);
        if (resolvedArmKind != null) {
          entry.armKind = resolvedArmKind.name();
        }

        ArmToolTuning.Profile armRight = resolveEffectiveSpecificArmProfile(armSpec != null ? armSpec.right() : null, resolvedArmKind, false);
        ArmToolTuning.Profile armLeft = resolveEffectiveSpecificArmProfile(armSpec != null ? armSpec.left() : null, resolvedArmKind, true);
        entry.armTransforms = captureSpecificArmTransforms(resolvedArmKind, armRight, armLeft);
        if (entry.transforms != null || entry.armTransforms != null || entry.kind != null || entry.armKind != null) {
          String key = specificStorageKey(id, entry.customModelData, entry.renamed);
          if (key != null && !key.isBlank()) {
            out.put(key, entry);
            capturedItemIds.add(id);
          }
        }
      }
    }

    for (Entry<Identifier, ArmToolTuning.SpecificSnapshot> armEntry : armSnapshot.entrySet()) {
      Identifier idx = armEntry.getKey();
      ArmToolTuning.SpecificSnapshot armSpecx = armEntry.getValue();
      if (idx != null && armSpecx != null && !capturedItemIds.contains(idx)) {
        String armKey = idx.toString();
        PunchyTuningConfig.SpecificEntry entryx = out.getOrDefault(armKey, new PunchyTuningConfig.SpecificEntry());
        PlayerArmModelLayer.ToolKind resolvedArmKindx = armSpecx.kind() != null ? armSpecx.kind() : resolveCurrentArmKind(idx);
        if (resolvedArmKindx != null) {
          entryx.armKind = resolvedArmKindx.name();
        }

        ArmToolTuning.Profile armRight = resolveEffectiveSpecificArmProfile(armSpecx.right(), resolvedArmKindx, false);
        ArmToolTuning.Profile armLeft = resolveEffectiveSpecificArmProfile(armSpecx.left(), resolvedArmKindx, true);
        entryx.armTransforms = captureSpecificArmTransforms(resolvedArmKindx, armRight, armLeft);
        if (entryx.transforms != null || entryx.armTransforms != null || entryx.kind != null || entryx.armKind != null) {
          out.put(armKey, entryx);
        }
      }
    }

    return out;
  }

  private static String specificStorageKey(Identifier itemId, Integer customModelData, String renamed) {
    if (itemId == null) {
      return null;
    } else {
      StringBuilder key = new StringBuilder(itemId.toString());
      if (customModelData != null) {
        key.append('#').append(customModelData);
      }

      if (renamed != null && !renamed.isBlank()) {
        key.append('|').append(renamed);
      }

      return key.toString();
    }
  }

  private static VanillaFirstPersonItemLayer.ToolKind resolveCurrentItemKind(Identifier id) {
    if (id == null) {
      return null;
    } else {
      Item item = Registries.ITEM.getOptionalValue(id).orElse(Items.AIR);
      if (item == Items.AIR) {
        return null;
      } else {
        ItemStack stack = new ItemStack(item);
        return ToolKindResolver.resolveItemKind(stack, VanillaFirstPersonItemLayer.ToolKind.INGREDIENT);
      }
    }
  }

  private static PlayerArmModelLayer.ToolKind resolveCurrentArmKind(Identifier id) {
    if (id == null) {
      return null;
    } else {
      Item item = Registries.ITEM.getOptionalValue(id).orElse(Items.AIR);
      if (item == Items.AIR) {
        return null;
      } else {
        ItemStack stack = new ItemStack(item);
        return ToolKindResolver.resolveArmKind(stack, PlayerArmModelLayer.ToolKind.AXE);
      }
    }
  }

  private static PunchyTuningConfig.SideSet captureCurrentItemKindTransforms(VanillaFirstPersonItemLayer.ToolKind kind) {
    if (kind == null) {
      return null;
    } else {
      PunchyTuningConfig.SideSet set = new PunchyTuningConfig.SideSet();
      if (shouldCaptureCurrentItemKindSide(kind, false)) {
        set.right = PunchyTuningConfig.Pose.fromTool(ToolTuning.snapshot(kind, false));
      }

      if (shouldCaptureCurrentItemKindSide(kind, true)) {
        set.left = PunchyTuningConfig.Pose.fromTool(ToolTuning.snapshot(kind, true));
      }

      return set.right == null && set.left == null ? null : set;
    }
  }

  private static PunchyTuningConfig.SideSet captureCurrentArmKindTransforms(PlayerArmModelLayer.ToolKind kind) {
    if (kind == null) {
      return null;
    } else {
      PunchyTuningConfig.SideSet set = new PunchyTuningConfig.SideSet();
      if (!ArmToolTuning.isKindAttached(kind, false)) {
        set.right = PunchyTuningConfig.Pose.fromArm(ArmToolTuning.snapshot(kind, false));
      }

      if (!ArmToolTuning.isKindAttached(kind, true)) {
        set.left = PunchyTuningConfig.Pose.fromArm(ArmToolTuning.snapshot(kind, true));
      }

      return set.right == null && set.left == null ? null : set;
    }
  }

  private static boolean shouldCaptureCurrentItemKindSide(VanillaFirstPersonItemLayer.ToolKind kind, boolean left) {
    if (kind == null) {
      return false;
    } else {
      return !ToolTuning.isKindAttached(kind, left) ? true : hasSerializableToolMetadata(ToolTuning.get(kind, left));
    }
  }

  private static boolean hasSerializableToolMetadata(ToolTuning.Profile profile) {
    return profile == null
      ? false
      : profile.disableSprintLateralTilt != null
        || profile.keepArmTuning != null
        || profile.keepTriggerArmTuning != null
        || profile.physicsMode != null && profile.physicsMode != ToolTuning.PhysicsMode.NONE
        || profile.physicsSettings != null;
  }

  private static ToolTuning.Profile resolveEffectiveSpecificItemProfile(ToolTuning.Profile specific, VanillaFirstPersonItemLayer.ToolKind kind, boolean left) {
    ToolTuning.Profile fallback = null;
    if (kind != null && shouldCaptureCurrentItemKindSide(kind, left)) {
      fallback = ToolTuning.snapshot(kind, left);
    }

    if (specific == null) {
      return fallback;
    } else {
      ToolTuning.Profile merged = copyToolProfile(specific);
      if (fallback == null) {
        return merged;
      } else {
        if (merged.disableSprintLateralTilt == null) {
          merged.disableSprintLateralTilt = fallback.disableSprintLateralTilt;
        }

        if (merged.keepArmTuning == null) {
          merged.keepArmTuning = fallback.keepArmTuning;
        }

        if (merged.keepTriggerArmTuning == null) {
          merged.keepTriggerArmTuning = fallback.keepTriggerArmTuning;
        }

        return merged;
      }
    }
  }

  private static ArmToolTuning.Profile resolveEffectiveSpecificArmProfile(ArmToolTuning.Profile specific, PlayerArmModelLayer.ToolKind kind, boolean left) {
    ArmToolTuning.Profile fallback = kind != null ? ArmToolTuning.snapshot(kind, left) : null;
    return specific == null ? fallback : specific;
  }

  private static PunchyTuningConfig.SideSet captureSpecificItemTransforms(ToolTuning.Profile right, ToolTuning.Profile left) {
    if (right == null && left == null) {
      return null;
    } else {
      PunchyTuningConfig.SideSet set = new PunchyTuningConfig.SideSet();
      if (right != null) {
        set.right = PunchyTuningConfig.Pose.fromTool(right);
      }

      if (left != null) {
        set.left = PunchyTuningConfig.Pose.fromTool(left);
      }

      return set;
    }
  }

  private static PunchyTuningConfig.SideSet captureSpecificArmTransforms(
    PlayerArmModelLayer.ToolKind kind, ArmToolTuning.Profile right, ArmToolTuning.Profile left
  ) {
    if (right == null && left == null) {
      return null;
    } else {
      PunchyTuningConfig.SideSet set = new PunchyTuningConfig.SideSet();
      if (right != null) {
        set.right = PunchyTuningConfig.Pose.fromArm(normalizeSpecificArmProfileForSerialization(kind, false, right));
      }

      if (left != null) {
        set.left = PunchyTuningConfig.Pose.fromArm(normalizeSpecificArmProfileForSerialization(kind, true, left));
      }

      return set;
    }
  }

  private static ArmToolTuning.Profile normalizeKindArmProfileForSerialization(PlayerArmModelLayer.ToolKind kind, boolean left, ArmToolTuning.Profile current) {
    return rebaseArmProfileWithGlobalOffsetsOnly(current, ArmToolTuning.getGlobal(left), getDefaultGlobalArmBase(left));
  }

  private static ArmToolTuning.Profile normalizeSpecificArmProfileForSerialization(
    PlayerArmModelLayer.ToolKind kind, boolean left, ArmToolTuning.Profile current
  ) {
    return stripGlobalOffsetsFromSpecificArmProfile(current, ArmToolTuning.getGlobal(left));
  }

  private static ArmToolTuning.Profile deserializeKindArmProfileForRuntime(boolean left, ArmToolTuning.Profile stored) {
    return rebaseArmProfileWithGlobalOffsetsOnly(stored, getDefaultGlobalArmBase(left), ArmToolTuning.getGlobal(left));
  }

  private static ArmToolTuning.Profile deserializeSpecificArmProfileForRuntime(PlayerArmModelLayer.ToolKind kind, boolean left, ArmToolTuning.Profile stored) {
    return applyGlobalOffsetsToSpecificArmProfile(stored, ArmToolTuning.getGlobal(left));
  }

  private static ArmToolTuning.Profile deserializeSpecificArmProfileFromSource(PlayerArmModelLayer.ToolKind kind, boolean left, ArmToolTuning.Profile stored) {
    return stored == null ? null : deserializeSpecificArmProfileForRuntime(kind, left, stored);
  }

  private static ArmToolTuning.Profile rebaseArmProfileWithGlobalOffsetsOnly(
    ArmToolTuning.Profile current, ArmToolTuning.Profile currentBase, ArmToolTuning.Profile targetBase
  ) {
    if (current == null) {
      return null;
    } else {
      ArmToolTuning.Profile sourceBase = currentBase != null ? currentBase : new ArmToolTuning.Profile(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      ArmToolTuning.Profile destBase = targetBase != null ? targetBase : new ArmToolTuning.Profile(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      return new ArmToolTuning.Profile(
        destBase.scale + (current.scale - sourceBase.scale),
        destBase.offX + (current.offX - sourceBase.offX),
        destBase.offY + (current.offY - sourceBase.offY),
        destBase.offZ + (current.offZ - sourceBase.offZ),
        current.rotX,
        current.rotY,
        current.rotZ
      );
    }
  }

  private static ArmToolTuning.Profile stripGlobalOffsetsFromSpecificArmProfile(ArmToolTuning.Profile current, ArmToolTuning.Profile globalBase) {
    if (current == null) {
      return null;
    } else {
      ArmToolTuning.Profile global = globalBase != null ? globalBase : new ArmToolTuning.Profile(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      return new ArmToolTuning.Profile(
        1.0F + (current.scale - global.scale),
        current.offX - global.offX,
        current.offY - global.offY,
        current.offZ - global.offZ,
        current.rotX,
        current.rotY,
        current.rotZ
      );
    }
  }

  private static ArmToolTuning.Profile applyGlobalOffsetsToSpecificArmProfile(ArmToolTuning.Profile stored, ArmToolTuning.Profile globalBase) {
    if (stored == null) {
      return null;
    } else {
      ArmToolTuning.Profile global = globalBase != null ? globalBase : new ArmToolTuning.Profile(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      return new ArmToolTuning.Profile(
        global.scale + (stored.scale - 1.0F),
        global.offX + stored.offX,
        global.offY + stored.offY,
        global.offZ + stored.offZ,
        stored.rotX,
        stored.rotY,
        stored.rotZ
      );
    }
  }

  private static ArmToolTuning.Profile rebaseArmProfile(ArmToolTuning.Profile current, ArmToolTuning.Profile currentBase, ArmToolTuning.Profile targetBase) {
    if (current == null) {
      return null;
    } else {
      ArmToolTuning.Profile sourceBase = currentBase != null ? currentBase : new ArmToolTuning.Profile(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      ArmToolTuning.Profile destBase = targetBase != null ? targetBase : new ArmToolTuning.Profile(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      return new ArmToolTuning.Profile(
        destBase.scale + (current.scale - sourceBase.scale),
        destBase.offX + (current.offX - sourceBase.offX),
        destBase.offY + (current.offY - sourceBase.offY),
        destBase.offZ + (current.offZ - sourceBase.offZ),
        destBase.rotX + (current.rotX - sourceBase.rotX),
        destBase.rotY + (current.rotY - sourceBase.rotY),
        destBase.rotZ + (current.rotZ - sourceBase.rotZ)
      );
    }
  }

  private static void applySpecificToolMetadata(
    PunchyTuningConfig.SpecificEntry entry, PunchyTuningConfig.SideSet transforms, ToolTuning.Profile right, ToolTuning.Profile left
  ) {
    if (entry != null) {
      Boolean rightDisable = right != null ? right.disableSprintLateralTilt : null;
      Boolean leftDisable = left != null ? left.disableSprintLateralTilt : null;
      if (right != null && left != null && Objects.equals(rightDisable, leftDisable) && rightDisable != null) {
        entry.disableSprintLateralTilt = rightDisable;
        clearPoseDisableSprint(transforms);
      }

      Boolean rightKeep = right != null ? right.keepArmTuning : null;
      Boolean leftKeep = left != null ? left.keepArmTuning : null;
      if (right != null && left != null) {
        if (Objects.equals(rightKeep, leftKeep) && rightKeep != null) {
          entry.keepArmTuning = rightKeep;
          clearPoseKeepArmTuning(transforms);
        } else {
          if (rightKeep != null) {
            entry.keepArmTuningR = rightKeep;
            if (transforms != null && transforms.right != null) {
              transforms.right.keepArmTuning = null;
            }
          }

          if (leftKeep != null) {
            entry.keepArmTuningL = leftKeep;
            if (transforms != null && transforms.left != null) {
              transforms.left.keepArmTuning = null;
            }
          }
        }
      }

      Boolean rightTrigger = right != null ? right.keepTriggerArmTuning : null;
      Boolean leftTrigger = left != null ? left.keepTriggerArmTuning : null;
      if (right != null && left != null && Objects.equals(rightTrigger, leftTrigger) && rightTrigger != null) {
        entry.keepTriggerArmTuning = rightTrigger;
        clearPoseKeepTriggerArmTuning(transforms);
      }

      JsonElement physics = buildSharedPhysicsDefinition(right, left);
      if (physics != null) {
        entry.physics = physics;
      }
    }
  }

  private static void clearPoseDisableSprint(PunchyTuningConfig.SideSet transforms) {
    if (transforms != null) {
      if (transforms.right != null) {
        transforms.right.disableSprintLateralTilt = null;
      }

      if (transforms.left != null) {
        transforms.left.disableSprintLateralTilt = null;
      }
    }
  }

  private static void clearPoseKeepArmTuning(PunchyTuningConfig.SideSet transforms) {
    if (transforms != null) {
      if (transforms.right != null) {
        transforms.right.keepArmTuning = null;
      }

      if (transforms.left != null) {
        transforms.left.keepArmTuning = null;
      }
    }
  }

  private static void clearPoseKeepTriggerArmTuning(PunchyTuningConfig.SideSet transforms) {
    if (transforms != null) {
      if (transforms.right != null) {
        transforms.right.keepTriggerArmTuning = null;
      }

      if (transforms.left != null) {
        transforms.left.keepTriggerArmTuning = null;
      }
    }
  }

  private static JsonElement buildSharedPhysicsDefinition(ToolTuning.Profile right, ToolTuning.Profile left) {
    ToolTuning.Profile source = right != null ? right : left;
    if (source == null) {
      return null;
    } else if (right != null && left != null && !samePhysicsDefinition(right, left)) {
      return null;
    } else {
      boolean hasMode = source.physicsMode != null && source.physicsMode != ToolTuning.PhysicsMode.NONE;
      if (!hasMode && source.physicsSettings == null) {
        return null;
      } else {
        JsonObject obj = new JsonObject();
        if (hasMode) {
          obj.addProperty("name", source.physicsMode.name());
        }

        ToolTuning.PhysicsSettings settings = source.physicsSettings;
        if (settings != null) {
          if (settings.limitDeg != null) {
            obj.addProperty("limitDeg", settings.limitDeg);
          }

          if (settings.limitDegUp != null) {
            obj.addProperty("limitDegUp", settings.limitDegUp);
          }

          if (settings.limitDegDown != null) {
            obj.addProperty("limitDegDown", settings.limitDegDown);
          }

          if (settings.force != null) {
            obj.addProperty("force", settings.force);
          }

          if (settings.speed != null) {
            obj.addProperty("speed", settings.speed);
          }

          if (settings.cameraSens != null) {
            obj.addProperty("cameraSens", settings.cameraSens);
          }

          if (settings.gravity != null) {
            obj.addProperty("gravity", settings.gravity);
          }

          if (settings.motionSens != null) {
            obj.addProperty("motionSens", settings.motionSens);
          }

          if (settings.invert != null) {
            obj.addProperty("invert", settings.invert);
          }

          if (settings.handSpace != null) {
            obj.addProperty("handSpace", settings.handSpace);
          }

          if (settings.enableCreaturePhysics != null) {
            obj.addProperty("enableCreaturePhysics", settings.enableCreaturePhysics);
          }
        }

        if (obj.entrySet().isEmpty()) {
          return null;
        } else {
          JsonArray array = new JsonArray();
          array.add(obj);
          return array;
        }
      }
    }
  }

  private static boolean samePhysicsDefinition(ToolTuning.Profile a, ToolTuning.Profile b) {
    if (a == b) {
      return true;
    } else if (a == null || b == null) {
      return false;
    } else if (a.physicsMode != b.physicsMode) {
      return false;
    } else {
      ToolTuning.PhysicsSettings as = a.physicsSettings;
      ToolTuning.PhysicsSettings bs = b.physicsSettings;
      if (as == bs) {
        return true;
      } else {
        return as != null && bs != null
          ? Objects.equals(as.limitDeg, bs.limitDeg)
            && Objects.equals(as.limitDegUp, bs.limitDegUp)
            && Objects.equals(as.limitDegDown, bs.limitDegDown)
            && Objects.equals(as.force, bs.force)
            && Objects.equals(as.speed, bs.speed)
            && Objects.equals(as.cameraSens, bs.cameraSens)
            && Objects.equals(as.gravity, bs.gravity)
            && Objects.equals(as.motionSens, bs.motionSens)
            && Objects.equals(as.invert, bs.invert)
            && Objects.equals(as.handSpace, bs.handSpace)
            && Objects.equals(as.enableCreaturePhysics, bs.enableCreaturePhysics)
          : false;
      }
    }
  }

  private static PunchyTuningConfig.Data computeDelta(PunchyTuningConfig.Data base, PunchyTuningConfig.Data current) {
    if (base == null) {
      return current;
    } else {
      PunchyTuningConfig.Data delta = new PunchyTuningConfig.Data();
      boolean hasData = false;
      delta.globalItem = diffSideSet(current.globalItem, base.globalItem);
      if (delta.globalItem != null) {
        hasData = true;
      }

      delta.globalArm = diffSideSet(current.globalArm, base.globalArm);
      if (delta.globalArm != null) {
        hasData = true;
      }

      Map<String, PunchyTuningConfig.GroupEntry> itemDiff = new HashMap<>();
      if (current.item != null) {
        for (VanillaFirstPersonItemLayer.ToolKind kind : VanillaFirstPersonItemLayer.ToolKind.values()) {
          PunchyTuningConfig.GroupEntry currentEntry = current.item.get(kind.name());
          PunchyTuningConfig.GroupEntry baseEntry = base.item != null ? base.item.get(kind.name()) : null;
          PunchyTuningConfig.SideSet diffTransforms = null;
          PunchyTuningConfig.SideSet diffArmTransforms = null;
          if (currentEntry != null) {
            diffTransforms = diffSideSet(currentEntry.transforms, baseEntry != null ? baseEntry.transforms : null);
            diffArmTransforms = diffSideSet(currentEntry.armTransforms, baseEntry != null ? baseEntry.armTransforms : null);
          }

          if (diffTransforms != null || diffArmTransforms != null) {
            PunchyTuningConfig.GroupEntry diffEntry = new PunchyTuningConfig.GroupEntry();
            diffEntry.transforms = diffTransforms;
            diffEntry.armTransforms = diffArmTransforms;
            itemDiff.put(kind.name(), diffEntry);
            hasData = true;
          }
        }
      }

      delta.item = itemDiff.isEmpty() ? null : itemDiff;
      Map<String, PunchyTuningConfig.SideSet> meshDiff = new HashMap<>();
      if (current.armMesh != null) {
        PunchyTuningConfig.SideSet currentSet = current.armMesh.get("global");
        PunchyTuningConfig.SideSet baseSet = base.armMesh != null ? base.armMesh.get("global") : null;
        PunchyTuningConfig.SideSet diff = diffSideSet(currentSet, baseSet);
        if (diff != null) {
          meshDiff.put("global", diff);
          hasData = true;
        }
      }

      delta.armMesh = meshDiff.isEmpty() ? null : meshDiff;
      Map<String, PunchyTuningConfig.Pose> chestProxyDiff = diffPoseMap(current.chestProxy, base.chestProxy);
      delta.chestProxy = chestProxyDiff != null && !chestProxyDiff.isEmpty() ? chestProxyDiff : null;
      Map<String, PunchyTuningConfig.Pose> fluidProxyDiff = diffPoseMap(current.fluidProxy, base.fluidProxy);
      delta.fluidProxy = fluidProxyDiff != null && !fluidProxyDiff.isEmpty() ? fluidProxyDiff : null;
      Map<String, PunchyTuningConfig.Pose> enchantParticleProxyDiff = diffPoseMap(current.enchantParticleProxy, base.enchantParticleProxy);
      delta.enchantParticleProxy = enchantParticleProxyDiff != null && !enchantParticleProxyDiff.isEmpty() ? enchantParticleProxyDiff : null;
      Map<String, PunchyTuningConfig.Pose> paddleProxyDiff = diffPoseMap(current.paddleProxy, base.paddleProxy);
      delta.paddleProxy = paddleProxyDiff != null && !paddleProxyDiff.isEmpty() ? paddleProxyDiff : null;
      Map<String, PunchyTuningConfig.Pose> fishingLineProxyDiff = diffPoseMap(current.fishingLineProxy, base.fishingLineProxy);
      delta.fishingLineProxy = fishingLineProxyDiff != null && !fishingLineProxyDiff.isEmpty() ? fishingLineProxyDiff : null;
      if (delta.chestProxy != null
        || delta.fluidProxy != null
        || delta.enchantParticleProxy != null
        || delta.paddleProxy != null
        || delta.fishingLineProxy != null) {
        hasData = true;
      }

      Map<String, PunchyTuningConfig.SpecificEntry> specificDiff = new HashMap<>();
      Map<String, PunchyTuningConfig.SpecificEntry> currentSpecific = current.itemSpecific != null ? current.itemSpecific : Collections.emptyMap();
      Map<String, PunchyTuningConfig.SpecificEntry> baseSpecific = base.itemSpecific != null ? base.itemSpecific : Collections.emptyMap();

      for (Entry<String, PunchyTuningConfig.SpecificEntry> entry : currentSpecific.entrySet()) {
        PunchyTuningConfig.SpecificEntry currentEntryx = entry.getValue();
        if (currentEntryx != null) {
          PunchyTuningConfig.SpecificEntry baseEntryx = baseSpecific.get(entry.getKey());
          if (baseEntryx != null || !isRedundantResolvedSpecificEntry(entry.getKey(), currentEntryx)) {
            JsonElement physics = baseEntryx == null ? copyJson(currentEntryx.physics) : diffJson(currentEntryx.physics, baseEntryx.physics);
            boolean physicsDiffers = physics != null;
            Boolean disableSprintLateralTilt = baseEntryx == null
              ? currentEntryx.disableSprintLateralTilt
              : diffNullable(currentEntryx.disableSprintLateralTilt, baseEntryx.disableSprintLateralTilt);
            Boolean keepArmTuning = baseEntryx == null ? currentEntryx.keepArmTuning : diffNullable(currentEntryx.keepArmTuning, baseEntryx.keepArmTuning);
            Boolean keepTriggerArmTuning = baseEntryx == null
              ? currentEntryx.keepTriggerArmTuning
              : diffNullable(currentEntryx.keepTriggerArmTuning, baseEntryx.keepTriggerArmTuning);
            Boolean keepArmTuningL = baseEntryx == null ? currentEntryx.keepArmTuningL : diffNullable(currentEntryx.keepArmTuningL, baseEntryx.keepArmTuningL);
            Boolean keepArmTuningR = baseEntryx == null ? currentEntryx.keepArmTuningR : diffNullable(currentEntryx.keepArmTuningR, baseEntryx.keepArmTuningR);
            PunchyTuningConfig.SideSet transforms;
            if (baseEntryx == null) {
              transforms = copySideSet(currentEntryx.transforms);
            } else {
              transforms = diffSideSet(currentEntryx.transforms, baseEntryx.transforms);
            }

            boolean kindDiffers = baseEntryx == null ? currentEntryx.kind != null : !Objects.equals(currentEntryx.kind, baseEntryx.kind);
            PunchyTuningConfig.SideSet armTransforms;
            if (baseEntryx == null) {
              armTransforms = copySideSet(currentEntryx.armTransforms);
            } else {
              armTransforms = diffSideSet(currentEntryx.armTransforms, baseEntryx.armTransforms);
            }

            boolean armKindDiffers = baseEntryx == null ? currentEntryx.armKind != null : !Objects.equals(currentEntryx.armKind, baseEntryx.armKind);
            if (transforms != null
              || armTransforms != null
              || kindDiffers
              || armKindDiffers
              || physicsDiffers
              || disableSprintLateralTilt != null
              || keepArmTuning != null
              || keepTriggerArmTuning != null
              || keepArmTuningL != null
              || keepArmTuningR != null) {
              PunchyTuningConfig.SpecificEntry diffEntry = new PunchyTuningConfig.SpecificEntry();
              if (kindDiffers) {
                diffEntry.kind = currentEntryx.kind;
              }

              if (armKindDiffers) {
                diffEntry.armKind = currentEntryx.armKind;
              }

              if (physicsDiffers) {
                diffEntry.physics = physics;
              }

              diffEntry.disableSprintLateralTilt = disableSprintLateralTilt;
              diffEntry.keepArmTuning = keepArmTuning;
              diffEntry.keepTriggerArmTuning = keepTriggerArmTuning;
              diffEntry.keepArmTuningL = keepArmTuningL;
              diffEntry.keepArmTuningR = keepArmTuningR;
              diffEntry.transforms = transforms;
              diffEntry.armTransforms = armTransforms;
              specificDiff.put(entry.getKey(), diffEntry);
              hasData = true;
            }
          }
        }
      }

      delta.itemSpecific = specificDiff.isEmpty() ? null : specificDiff;
      pruneEmptyCollections(delta);
      return !hasData && delta.itemSpecific == null && delta.item == null && delta.globalItem == null && delta.globalArm == null
        ? new PunchyTuningConfig.Data()
        : delta;
    }
  }

  private static boolean isRedundantResolvedSpecificEntry(String itemKey, PunchyTuningConfig.SpecificEntry entry) {
    if (entry != null && !hasExplicitSpecificMetadata(entry)) {
      Identifier itemId = Identifier.tryParse(itemKey);
      VanillaFirstPersonItemLayer.ToolKind resolvedItemKind = entry.kind != null ? parseItemKind(entry.kind) : resolveCurrentItemKind(itemId);
      PlayerArmModelLayer.ToolKind resolvedArmKind = entry.armKind != null ? parseArmKind(entry.armKind) : resolveCurrentArmKind(itemId);
      String resolvedItemKindName = resolvedItemKind != null ? resolvedItemKind.name() : null;
      String resolvedArmKindName = resolvedArmKind != null ? resolvedArmKind.name() : null;
      if (!Objects.equals(entry.kind, resolvedItemKindName)) {
        return false;
      } else if (!Objects.equals(entry.armKind, resolvedArmKindName)) {
        return false;
      } else {
        PunchyTuningConfig.SideSet itemBase = captureResolvedSpecificItemBase(resolvedItemKind);
        if (!isSideSetEqual(entry.transforms, itemBase)) {
          return false;
        } else {
          PunchyTuningConfig.SideSet armBase = captureResolvedSpecificArmBase(resolvedArmKind);
          return isSideSetEqual(entry.armTransforms, armBase);
        }
      }
    } else {
      return false;
    }
  }

  private static VanillaFirstPersonItemLayer.ToolKind parseItemKind(String raw) {
    if (raw != null && !raw.isBlank()) {
      try {
        return VanillaFirstPersonItemLayer.ToolKind.valueOf(raw);
      } catch (IllegalArgumentException var2) {
        return null;
      }
    } else {
      return null;
    }
  }

  private static PlayerArmModelLayer.ToolKind parseArmKind(String raw) {
    if (raw != null && !raw.isBlank()) {
      try {
        return PlayerArmModelLayer.ToolKind.valueOf(raw);
      } catch (IllegalArgumentException var2) {
        return null;
      }
    } else {
      return null;
    }
  }

  private static PunchyTuningConfig.SideSet captureResolvedSpecificItemBase(VanillaFirstPersonItemLayer.ToolKind kind) {
    if (kind == null) {
      return null;
    } else {
      PunchyTuningConfig.SideSet set = new PunchyTuningConfig.SideSet();
      set.right = PunchyTuningConfig.Pose.fromTool(ToolTuning.snapshot(kind, false));
      set.left = PunchyTuningConfig.Pose.fromTool(ToolTuning.snapshot(kind, true));
      return set.right == null && set.left == null ? null : set;
    }
  }

  private static PunchyTuningConfig.SideSet captureResolvedSpecificArmBase(PlayerArmModelLayer.ToolKind kind) {
    if (kind == null) {
      return null;
    } else {
      PunchyTuningConfig.SideSet set = new PunchyTuningConfig.SideSet();
      ArmToolTuning.Profile right = ArmToolTuning.get(kind, false);
      ArmToolTuning.Profile left = ArmToolTuning.get(kind, true);
      if (right != null) {
        set.right = PunchyTuningConfig.Pose.fromArm(normalizeSpecificArmProfileForSerialization(kind, false, right));
      }

      if (left != null) {
        set.left = PunchyTuningConfig.Pose.fromArm(normalizeSpecificArmProfileForSerialization(kind, true, left));
      }

      return set.right == null && set.left == null ? null : set;
    }
  }

  private static boolean hasExplicitSpecificMetadata(PunchyTuningConfig.SpecificEntry entry) {
    return entry.renamed != null
      || entry.model != null
      || entry.customModelData != null
      || entry.animation != null
      || entry.customAnimation != null && !entry.customAnimation.isEmpty()
      || entry.customItemAnimations != null && !entry.customItemAnimations.isEmpty()
      || entry.betterCombat != null && !entry.betterCombat.isEmpty()
      || entry.physics != null && !entry.physics.isJsonNull()
      || entry.particleEmitters != null && !entry.particleEmitters.isJsonNull()
      || entry.particle != null && !entry.particle.isJsonNull()
      || entry.particles != null && !entry.particles.isJsonNull()
      || entry.particleEffects != null && !entry.particleEffects.isJsonNull()
      || entry.particleEmission != null && !entry.particleEmission.isJsonNull()
      || entry.disableSprintLateralTilt != null
      || entry.keepArmTuning != null
      || entry.keepTriggerArmTuning != null
      || entry.keepArmTuningL != null
      || entry.keepArmTuningR != null;
  }

  private static PunchyTuningConfig.SideSet diffSideSet(PunchyTuningConfig.SideSet current, PunchyTuningConfig.SideSet base) {
    if (current == null) {
      return null;
    } else {
      PunchyTuningConfig.SideSet diff = new PunchyTuningConfig.SideSet();
      if (current.right != null) {
        diff.right = diffPose(current.right, base != null ? base.right : null);
      }

      if (current.left != null) {
        diff.left = diffPose(current.left, base != null ? base.left : null);
      }

      return diff.right == null && diff.left == null ? null : diff;
    }
  }

  private static Map<String, PunchyTuningConfig.Pose> diffPoseMap(Map<String, PunchyTuningConfig.Pose> current, Map<String, PunchyTuningConfig.Pose> base) {
    if (current == null) {
      return null;
    } else {
      Map<String, PunchyTuningConfig.Pose> diff = new HashMap<>();

      for (Entry<String, PunchyTuningConfig.Pose> entry : current.entrySet()) {
        if (entry != null) {
          PunchyTuningConfig.Pose value = entry.getValue();
          if (value != null) {
            PunchyTuningConfig.Pose baseValue = base != null ? base.get(entry.getKey()) : null;
            PunchyTuningConfig.Pose delta = diffPose(value, baseValue);
            if (delta != null) {
              diff.put(entry.getKey(), delta);
            }
          }
        }
      }

      return diff.isEmpty() ? null : diff;
    }
  }

  private static JsonElement diffJson(JsonElement current, JsonElement base) {
    if (current == null || current.isJsonNull()) {
      return null;
    } else {
      return base != null && !base.isJsonNull() && current.equals(base) ? null : current.deepCopy();
    }
  }

  private static JsonElement copyJson(JsonElement src) {
    return src != null && !src.isJsonNull() ? src.deepCopy() : null;
  }

  private static <T> T diffNullable(T current, T base) {
    return !Objects.equals(current, base) ? current : null;
  }

  private static PunchyTuningConfig.SpecificEntry copySpecificEntryForProfile(PunchyTuningConfig.SpecificEntry src) {
    if (src == null) {
      return null;
    } else {
      PunchyTuningConfig.SpecificEntry copy = new PunchyTuningConfig.SpecificEntry();
      copy.kind = src.kind;
      copy.armKind = src.armKind;
      copy.renamed = src.renamed;
      copy.model = src.model;
      copy.customModelData = src.customModelData;
      copy.animation = src.animation;
      copy.customAnimation = src.customAnimation;
      copy.customItemAnimations = src.customItemAnimations;
      copy.particleEmitters = copyJson(src.particleEmitters);
      copy.particle = copyJson(src.particle);
      copy.particles = copyJson(src.particles);
      copy.particleEffects = copyJson(src.particleEffects);
      copy.particleEmission = copyJson(src.particleEmission);
      copy.betterCombat = src.betterCombat;
      copy.physics = copyJson(src.physics);
      copy.disableSprintLateralTilt = src.disableSprintLateralTilt;
      copy.keepArmTuning = src.keepArmTuning;
      copy.keepTriggerArmTuning = src.keepTriggerArmTuning;
      copy.keepArmTuningL = src.keepArmTuningL;
      copy.keepArmTuningR = src.keepArmTuningR;
      copy.transforms = copySideSet(src.transforms);
      copy.armTransforms = copySideSet(src.armTransforms);
      return copy;
    }
  }

  private static ToolTuning.Profile copyToolProfile(ToolTuning.Profile src) {
    if (src == null) {
      return null;
    } else {
      ToolTuning.Profile copy = new ToolTuning.Profile(
        src.scale, src.offX, src.offY, src.offZ, src.rotX, src.rotY, src.rotZ, src.pivotX, src.pivotY, src.pivotZ, src.physicsMode
      );
      copy.disableSprintLateralTilt = src.disableSprintLateralTilt;
      copy.keepArmTuning = src.keepArmTuning;
      copy.keepTriggerArmTuning = src.keepTriggerArmTuning;
      if (src.physicsSettings != null) {
        copy.physicsSettings = src.physicsSettings.copy();
      }

      return copy;
    }
  }

  private static PunchyTuningConfig.Pose diffPose(PunchyTuningConfig.Pose current, PunchyTuningConfig.Pose base) {
    if (current == null) {
      return null;
    } else {
      return base != null && poseEquals(current, base) ? null : copyPose(current);
    }
  }

  private static PunchyTuningConfig.Pose copyPose(PunchyTuningConfig.Pose src) {
    if (src == null) {
      return null;
    } else {
      PunchyTuningConfig.Pose copy = new PunchyTuningConfig.Pose(
        src.scale, src.offX, src.offY, src.offZ, src.rotX, src.rotY, src.rotZ, src.pivotX, src.pivotY, src.pivotZ, src.physics
      );
      copy.disableSprintLateralTilt = src.disableSprintLateralTilt;
      copy.keepArmTuning = src.keepArmTuning;
      copy.keepTriggerArmTuning = src.keepTriggerArmTuning;
      copy.keepArmTuningL = src.keepArmTuningL;
      copy.keepArmTuningR = src.keepArmTuningR;
      return copy;
    }
  }

  private static PunchyTuningConfig.SideSet copySideSet(PunchyTuningConfig.SideSet src) {
    if (src == null) {
      return null;
    } else {
      PunchyTuningConfig.SideSet copy = new PunchyTuningConfig.SideSet();
      copy.right = copyPose(src.right);
      copy.left = copyPose(src.left);
      return copy.right == null && copy.left == null ? null : copy;
    }
  }

  private static boolean poseEquals(PunchyTuningConfig.Pose a, PunchyTuningConfig.Pose b) {
    if (a == b) {
      return true;
    } else {
      return a != null && b != null
        ? nearlyEqual(a.scale, b.scale)
          && nearlyEqual(a.offX, b.offX)
          && nearlyEqual(a.offY, b.offY)
          && nearlyEqual(a.offZ, b.offZ)
          && nearlyEqual(a.rotX, b.rotX)
          && nearlyEqual(a.rotY, b.rotY)
          && nearlyEqual(a.rotZ, b.rotZ)
          && nearlyEqual(a.pivotX, b.pivotX)
          && nearlyEqual(a.pivotY, b.pivotY)
          && nearlyEqual(a.pivotZ, b.pivotZ)
          && Objects.equals(a.physics, b.physics)
          && Objects.equals(a.disableSprintLateralTilt, b.disableSprintLateralTilt)
          && Objects.equals(a.keepArmTuning, b.keepArmTuning)
          && Objects.equals(a.keepTriggerArmTuning, b.keepTriggerArmTuning)
          && Objects.equals(a.keepArmTuningL, b.keepArmTuningL)
          && Objects.equals(a.keepArmTuningR, b.keepArmTuningR)
        : false;
    }
  }

  private static boolean nearlyEqual(float a, float b) {
    return Math.abs(a - b) <= 1.0E-6F;
  }

  private static Boolean resolveSideKeepArmTuning(Boolean common, Boolean sideSpecific) {
    return sideSpecific != null ? sideSpecific : common;
  }

  private static void pruneEmptyCollections(PunchyTuningConfig.Data data) {
    if (data.item != null && data.item.isEmpty()) {
      data.item = null;
    }

    if (data.armMesh != null && data.armMesh.isEmpty()) {
      data.armMesh = null;
    }

    if (data.chestProxy != null && data.chestProxy.isEmpty()) {
      data.chestProxy = null;
    }

    if (data.fluidProxy != null && data.fluidProxy.isEmpty()) {
      data.fluidProxy = null;
    }

    if (data.enchantParticleProxy != null && data.enchantParticleProxy.isEmpty()) {
      data.enchantParticleProxy = null;
    }

    if (data.paddleProxy != null && data.paddleProxy.isEmpty()) {
      data.paddleProxy = null;
    }

    if (data.fishingLineProxy != null && data.fishingLineProxy.isEmpty()) {
      data.fishingLineProxy = null;
    }

    if (data.itemSpecific != null && data.itemSpecific.isEmpty()) {
      data.itemSpecific = null;
    }
  }

  private static boolean isSideSetEqual(PunchyTuningConfig.SideSet a, PunchyTuningConfig.SideSet b) {
    if (a == b) {
      return true;
    } else {
      return a != null && b != null ? poseEquals(a.right, b.right) && poseEquals(a.left, b.left) : false;
    }
  }

  private static boolean isGroupEntryEqual(PunchyTuningConfig.GroupEntry a, PunchyTuningConfig.GroupEntry b) {
    if (a == b) {
      return true;
    } else {
      return a != null && b != null
        ? isSideSetEqual(a.transforms, b.transforms)
          && isSideSetEqual(a.armTransforms, b.armTransforms)
          && Objects.equals(a.disableSprintLateralTilt, b.disableSprintLateralTilt)
          && Objects.equals(a.keepArmTuning, b.keepArmTuning)
          && Objects.equals(a.keepTriggerArmTuning, b.keepTriggerArmTuning)
          && Objects.equals(a.keepArmTuningL, b.keepArmTuningL)
          && Objects.equals(a.keepArmTuningR, b.keepArmTuningR)
        : false;
    }
  }

  private static boolean isDataEmpty(PunchyTuningConfig.Data data) {
    if (data == null) {
      return true;
    } else {
      boolean globalsEmpty = (data.globalItem == null || data.globalItem.right == null && data.globalItem.left == null)
        && (data.globalArm == null || data.globalArm.right == null && data.globalArm.left == null);
      boolean mapsEmpty = (data.item == null || data.item.isEmpty())
        && (data.itemSpecific == null || data.itemSpecific.isEmpty())
        && (data.chestProxy == null || data.chestProxy.isEmpty())
        && (data.fluidProxy == null || data.fluidProxy.isEmpty())
        && (data.enchantParticleProxy == null || data.enchantParticleProxy.isEmpty())
        && (data.paddleProxy == null || data.paddleProxy.isEmpty())
        && (data.fishingLineProxy == null || data.fishingLineProxy.isEmpty());
      return globalsEmpty && mapsEmpty;
    }
  }

  private static void stripRedundantEntries(PunchyTuningConfig.Data data) {
    if (data != null && BASELINE_STATE != null) {
      if (isSideSetEqual(data.globalItem, BASELINE_STATE.globalItem)) {
        data.globalItem = null;
      }

      if (isSideSetEqual(data.globalArm, BASELINE_STATE.globalArm)) {
        data.globalArm = null;
      }

      if (data.item != null) {
        Map<String, PunchyTuningConfig.GroupEntry> base = BASELINE_STATE.item;
        data.item.entrySet().removeIf(entry -> isGroupEntryEqual(entry.getValue(), base != null ? base.get(entry.getKey()) : null));
        if (data.item.isEmpty()) {
          data.item = null;
        }
      }

      if (data.armMesh != null) {
        Map<String, PunchyTuningConfig.SideSet> base = BASELINE_STATE.armMesh;
        data.armMesh.entrySet().removeIf(entry -> isSideSetEqual(entry.getValue(), base != null ? base.get(entry.getKey()) : null));
        if (data.armMesh.isEmpty()) {
          data.armMesh = null;
        }
      }

      if (data.chestProxy != null) {
        Map<String, PunchyTuningConfig.Pose> base = BASELINE_STATE.chestProxy;
        data.chestProxy.entrySet().removeIf(entry -> poseEquals(entry.getValue(), base != null ? base.get(entry.getKey()) : null));
        if (data.chestProxy.isEmpty()) {
          data.chestProxy = null;
        }
      }

      if (data.fluidProxy != null) {
        Map<String, PunchyTuningConfig.Pose> base = BASELINE_STATE.fluidProxy;
        data.fluidProxy.entrySet().removeIf(entry -> poseEquals(entry.getValue(), base != null ? base.get(entry.getKey()) : null));
        if (data.fluidProxy.isEmpty()) {
          data.fluidProxy = null;
        }
      }

      if (data.enchantParticleProxy != null) {
        Map<String, PunchyTuningConfig.Pose> base = BASELINE_STATE.enchantParticleProxy;
        data.enchantParticleProxy.entrySet().removeIf(entry -> poseEquals(entry.getValue(), base != null ? base.get(entry.getKey()) : null));
        if (data.enchantParticleProxy.isEmpty()) {
          data.enchantParticleProxy = null;
        }
      }

      if (data.paddleProxy != null) {
        Map<String, PunchyTuningConfig.Pose> base = BASELINE_STATE.paddleProxy;
        data.paddleProxy.entrySet().removeIf(entry -> poseEquals(entry.getValue(), base != null ? base.get(entry.getKey()) : null));
        if (data.paddleProxy.isEmpty()) {
          data.paddleProxy = null;
        }
      }

      if (data.fishingLineProxy != null) {
        Map<String, PunchyTuningConfig.Pose> base = BASELINE_STATE.fishingLineProxy;
        data.fishingLineProxy.entrySet().removeIf(entry -> poseEquals(entry.getValue(), base != null ? base.get(entry.getKey()) : null));
        if (data.fishingLineProxy.isEmpty()) {
          data.fishingLineProxy = null;
        }
      }

      if (data.itemSpecific != null) {
        Map<String, PunchyTuningConfig.SpecificEntry> baseSpecific = BASELINE_STATE.itemSpecific;
        data.itemSpecific
          .entrySet()
          .removeIf(
            entry -> {
              PunchyTuningConfig.SpecificEntry base = baseSpecific != null ? baseSpecific.get(entry.getKey()) : null;
              String var10001 = base != null ? base.kind : null;
              boolean kindMatches = Objects.equals(entry.getValue().kind, var10001);
              var10001 = base != null ? base.armKind : null;
              boolean armKindMatches = Objects.equals(entry.getValue().armKind, var10001);
              var10001 = base != null ? base.renamed : null;
              boolean renamedMatches = Objects.equals(entry.getValue().renamed, var10001);
              Boolean var15 = base != null ? base.disableSprintLateralTilt : null;
              boolean disableSprintTiltMatches = Objects.equals(entry.getValue().disableSprintLateralTilt, var15);
              Boolean var16 = base != null ? base.keepArmTuning : null;
              boolean keepArmTuningMatches = Objects.equals(entry.getValue().keepArmTuning, var16);
              Boolean var17 = base != null ? base.keepTriggerArmTuning : null;
              boolean keepTriggerArmTuningMatches = Objects.equals(entry.getValue().keepTriggerArmTuning, var17);
              Boolean var18 = base != null ? base.keepArmTuningL : null;
              boolean keepArmTuningLeftMatches = Objects.equals(entry.getValue().keepArmTuningL, var18);
              Boolean var19 = base != null ? base.keepArmTuningR : null;
              boolean keepArmTuningRightMatches = Objects.equals(entry.getValue().keepArmTuningR, var19);
              PunchyTuningConfig.SideSet var20 = base != null ? base.transforms : null;
              boolean transformsMatch = isSideSetEqual(entry.getValue().transforms, var20);
              PunchyTuningConfig.SideSet var21 = base != null ? base.armTransforms : null;
              boolean armTransformsMatch = isSideSetEqual(entry.getValue().armTransforms, var21);
              return kindMatches
                && armKindMatches
                && renamedMatches
                && disableSprintTiltMatches
                && keepArmTuningMatches
                && keepTriggerArmTuningMatches
                && keepArmTuningLeftMatches
                && keepArmTuningRightMatches
                && transformsMatch
                && armTransformsMatch;
            }
          );
        if (data.itemSpecific.isEmpty()) {
          data.itemSpecific = null;
        }
      }

      pruneEmptyCollections(data);
    }
  }

  private static void saveData(PunchyTuningConfig.Data data) {
    File file = getFile();
    File parent = file.getParentFile();
    if (parent != null && !parent.exists()) {
      parent.mkdirs();
    }

    try (FileWriter writer = new FileWriter(file)) {
      GSON.toJson(data, writer);
    } catch (Exception var8) {
    }
  }

  private static void saveCompatData(String profile, PunchyTuningConfig.Data data) {
    Path compatDir = getCompatDirectory();

    try {
      Files.createDirectories(compatDir);
      Path target = compatDir.resolve(profile + ".json");

      try (FileWriter writer = new FileWriter(target.toFile())) {
        GSON.toJson(data, writer);
      }

      mirrorCompatResource(profile, target);
    } catch (Exception var9) {
    }
  }

  private static void mirrorCompatResource(String profile, Path source) {
    if ("items_compat".equals(profile) && source != null) {
      try {
        Path workspace = Path.of("").toAbsolutePath();
        Path srcRoot = workspace.resolve("src");
        if (!Files.exists(srcRoot)) {
          return;
        }

        Path compatDir = srcRoot.resolve("main").resolve("resources").resolve("assets").resolve("minecraft").resolve("punchy").resolve("compat");
        Files.createDirectories(compatDir);
        Path dest = compatDir.resolve(source.getFileName());
        Files.copy(source, dest, StandardCopyOption.REPLACE_EXISTING);
      } catch (Exception var6) {
      }
    }
  }

  private static void applyCompatOverlays(ResourceManager resourceManager) {
    PunchyTuningConfig.Data baseData = buildBaseDefaults(resourceManager);
    DEFAULTS_RESOURCE_STATE = copyData(baseData);
    if (baseData != null) {
      applyData(copyData(baseData));
    }

    Set<Identifier> compatIds = discoverCompatResourceIds(resourceManager).keySet();
    MIX_COMPAT_OPTION_IDS = resolveMixCompatOptionIds(resourceManager, compatIds);
    MIX_PUNCHY_OPTION_IDS = discoverPunchyOptionIds(resourceManager, compatIds);
    MIX_CATALOG = buildMixCatalog(resourceManager, discoverCompatProfilesFromResourcePacks(resourceManager));
    applyMixSelections();
  }

  private static void reapplyActiveProfilePostCompatOverrides() {
    PunchyTuningConfig.Data activeOverrides = readActiveProfilePostCompatOverrides();
    if (activeOverrides != null && !isDataEmpty(activeOverrides)) {
      try {
        applyData(activeOverrides, false);
      } catch (Exception var2) {
      }
    }
  }

  private static PunchyTuningConfig.Data readActiveProfilePostCompatOverrides() {
    Path activeProfile = TuningProfileManager.getActiveProfileFilePath();
    if (activeProfile != null && Files.isRegularFile(activeProfile)) {
      PunchyTuningConfig.Data active;
      try (FileReader reader = new FileReader(activeProfile.toFile())) {
        active = (PunchyTuningConfig.Data)GSON.fromJson(reader, PunchyTuningConfig.Data.class);
      } catch (Exception var7) {
        return null;
      }

      if (active == null) {
        return null;
      } else {
        PunchyTuningConfig.Data overrides = new PunchyTuningConfig.Data();
        if (hasEmptyHandOverrideData(active.emptyHand)) {
          overrides.emptyHand = copyEmptyHandEntry(active.emptyHand);
        }

        if (active.item != null) {
          PunchyTuningConfig.GroupEntry emptyGroup = active.item.get(VanillaFirstPersonItemLayer.ToolKind.EMPTY_HAND.name());
          if (hasGroupOverrideData(emptyGroup)) {
            overrides.item = new HashMap<>();
            overrides.item.put(VanillaFirstPersonItemLayer.ToolKind.EMPTY_HAND.name(), copyGroupEntry(emptyGroup));
          }
        }

        if (active.itemSpecific != null && !active.itemSpecific.isEmpty()) {
          for (Entry<String, PunchyTuningConfig.SpecificEntry> entry : active.itemSpecific.entrySet()) {
            if (entry != null && entry.getKey() != null && entry.getValue() != null && hasMixPayload(entry.getValue())) {
              if (overrides.itemSpecific == null) {
                overrides.itemSpecific = new HashMap<>();
              }

              overrides.itemSpecific.put(entry.getKey(), copySpecificEntry(entry.getValue()));
            }
          }
        }

        pruneEmptyCollections(overrides);
        return isDataEmpty(overrides) ? null : overrides;
      }
    } else {
      return null;
    }
  }

  private static boolean hasEmptyHandOverrideData(PunchyTuningConfig.EmptyHandEntry entry) {
    return entry != null
      && (
        entry.transforms != null
          || entry.armTransforms != null
          || hasAnimationPayload(entry.customAnimation, entry.customItemAnimations)
          || entry.physics != null && !entry.physics.isJsonNull()
          || entry.disableSprintLateralTilt != null
          || entry.keepArmTuning != null
          || entry.keepTriggerArmTuning != null
          || entry.keepArmTuningL != null
          || entry.keepArmTuningR != null
          || entry.betterCombat != null && !entry.betterCombat.isEmpty()
      );
  }

  private static boolean hasGroupOverrideData(PunchyTuningConfig.GroupEntry entry) {
    return entry != null
      && (
        entry.transforms != null
          || entry.armTransforms != null
          || hasAnimationPayload(entry.customAnimation, entry.customItemAnimations)
          || entry.physics != null && !entry.physics.isJsonNull()
          || entry.disableSprintLateralTilt != null
          || entry.keepArmTuning != null
          || entry.keepTriggerArmTuning != null
          || entry.keepArmTuningL != null
          || entry.keepArmTuningR != null
          || entry.betterCombat != null && !entry.betterCombat.isEmpty()
      );
  }

  private static PunchyTuningConfig.Data buildMergedCompatOverlay(ResourceManager resourceManager) {
    List<PunchyTuningConfig.CompatResourceEntry> entries = collectCompatResourceEntries(resourceManager);
    if (entries.isEmpty()) {
      return null;
    } else {
      PunchyTuningConfig.Data merged = null;

      for (PunchyTuningConfig.CompatResourceEntry entry : entries) {
        if (entry != null && entry.resource != null) {
          PunchyTuningConfig.Data data = readCompatResource(entry.resource);
          if (data != null) {
            merged = mergeDataPreferBase(merged, copyData(data));
          }
        }
      }

      return finalizeCompatData("selected", merged);
    }
  }

  private static List<PunchyTuningConfig.CompatResourceEntry> collectCompatResourceEntries(ResourceManager resourceManager) {
    Map<Identifier, String> compatResources = discoverCompatResourceIds(resourceManager);
    if (compatResources.isEmpty()) {
      return Collections.emptyList();
    } else {
      Map<String, Integer> packPriorities = resolveCompatPackPriorities(resourceManager, compatResources.keySet());
      List<PunchyTuningConfig.CompatResourceEntry> entries = new ArrayList<>();
      AtomicInteger nextFallbackPriority = new AtomicInteger(packPriorities.values().stream().mapToInt(Integer::intValue).min().orElse(0) - 1);
      int discoveryOrder = 0;

      for (Entry<Identifier, String> compatEntry : compatResources.entrySet()) {
        Identifier id = compatEntry.getKey();
        String profile = compatEntry.getValue();
        List<Resource> stack = tryGetResourceStack(resourceManager, id);
        if ((stack == null || stack.isEmpty()) && resourceManager != null) {
          String searchPath = id.getPath().contains("/") ? id.getPath().substring(0, id.getPath().lastIndexOf(47)) : id.getPath();
          Map<Identifier, List<Resource>> stacks = tryListResourceStacks(resourceManager, searchPath);
          if (stacks != null && !stacks.isEmpty()) {
            stack = stacks.get(id);
          }
        }

        if (stack != null && !stack.isEmpty()) {
          int stackOrder = 0;

          for (int i = stack.size() - 1; i >= 0; i--) {
            Resource resource = stack.get(i);
            if (resource != null) {
              int packPriority = getOrAllocatePackPriority(packPriorities, resource.getPackId(), nextFallbackPriority);
              entries.add(new PunchyTuningConfig.CompatResourceEntry(id, profile, resource, packPriority, discoveryOrder, stackOrder++));
            }
          }

          discoveryOrder++;
        } else {
          try {
            Optional<Resource> resource = resourceManager.getResource(id);
            if (resource.isPresent()) {
              Resource resolved = resource.get();
              int packPriority = getOrAllocatePackPriority(packPriorities, resolved.getPackId(), nextFallbackPriority);
              entries.add(new PunchyTuningConfig.CompatResourceEntry(id, profile, resolved, packPriority, discoveryOrder, 0));
            }
          } catch (Exception var15) {
          }

          discoveryOrder++;
        }
      }

      entries.sort(
        Comparator.<PunchyTuningConfig.CompatResourceEntry>comparingInt(entryx -> entryx.packPriority)
          .reversed()
          .thenComparingInt(entryx -> entryx.discoveryOrder)
          .thenComparingInt(entryx -> entryx.stackOrder)
          .thenComparing(entryx -> entryx.id.toString())
      );
      if (!entries.isEmpty()) {
        StringJoiner joiner = new StringJoiner(" | ");

        for (PunchyTuningConfig.CompatResourceEntry entry : entries) {
          if (entry != null && entry.resource != null) {
            joiner.add(
              entry.resource.getPackId()
                + "#"
                + entry.id.getPath()
                + "(p="
                + entry.packPriority
                + ",d="
                + entry.discoveryOrder
                + ",s="
                + entry.stackOrder
                + ")"
            );
          }
        }
      }

      return entries;
    }
  }

  private static int getOrAllocatePackPriority(Map<String, Integer> packPriorities, String packId, AtomicInteger nextFallbackPriority) {
    if (packId != null && !packId.isBlank()) {
      Integer existing = packPriorities.get(packId);
      if (existing != null) {
        return existing;
      } else {
        int allocated = nextFallbackPriority.getAndDecrement();
        packPriorities.put(packId, allocated);
        return allocated;
      }
    } else {
      return nextFallbackPriority.getAndDecrement();
    }
  }

  private static Map<Identifier, String> discoverCompatResourceIds(ResourceManager resourceManager) {
    Map<Identifier, String> result = new LinkedHashMap<>();
    if (resourceManager == null) {
      return result;
    } else {
      collectCompatResourceIds(resourceManager, "punchy/compat", "minecraft", "punchy/compat/", result);
      collectCompatResourceIds(resourceManager, "compat", "punchy", "compat/", result);
      return result;
    }
  }

  private static void collectCompatResourceIds(ResourceManager manager, String searchPath, String namespace, String prefix, Map<Identifier, String> result) {
    Map<Identifier, Resource> found = manager.findResources(
      searchPath, loc -> loc.getNamespace().equals(namespace) && loc.getPath().startsWith(prefix) && loc.getPath().endsWith(".json")
    );

    for (Identifier id : found.keySet()) {
      String path = id.getPath();
      String file = path.substring(prefix.length());
      if (file.endsWith(".json")) {
        file = file.substring(0, file.length() - 5);
      }

      if (!file.isBlank()) {
        result.putIfAbsent(id, file.toLowerCase(Locale.ROOT));
      }
    }
  }

  private static Map<String, Integer> resolveCompatPackPriorities(ResourceManager resourceManager, Set<Identifier> compatIds) {
    Map<String, Integer> priorities = new LinkedHashMap<>();
    List<String> selected = getSelectedResourcePackIdsHighToLow();
    int weight = selected.size();

    for (String packId : selected) {
      if (packId != null && !packId.isBlank()) {
        priorities.putIfAbsent(packId, weight--);
      }
    }

    return priorities;
  }

  private static Set<String> resolveMixCompatOptionIds(ResourceManager resourceManager, Set<Identifier> compatIds) {
    LinkedHashSet<String> result = new LinkedHashSet<>();

    for (PunchyTuningConfig.CompatResourceEntry entry : collectCompatResourceEntries(resourceManager)) {
      if (entry != null && entry.resource != null) {
        String optionId = normalizeMixOption(entry.resource.getPackId());
        if (optionId != null && !optionId.isBlank() && !"punchy_default".equals(optionId)) {
          result.add(optionId);
        }
      }
    }

    return result;
  }

  private static Set<String> discoverPunchyOptionIds(ResourceManager resourceManager, Set<Identifier> compatIds) {
    LinkedHashSet<String> result = new LinkedHashSet<>();

    for (String packId : getSelectedResourcePackIdsHighToLow()) {
      String optionId = normalizeMixOption(packId);
      if (optionId != null && !optionId.isBlank() && !"punchy_default".equals(optionId)) {
        result.add(optionId);
      }
    }

    result.addAll(resolveMixCompatOptionIds(resourceManager, compatIds));
    return result;
  }

  private static List<String> getSelectedResourcePackIds() {
    List<String> highToLow = getSelectedResourcePackIdsHighToLow();
    if (highToLow.isEmpty()) {
      return List.of();
    } else {
      List<String> lowToHigh = new ArrayList<>(highToLow);
      Collections.reverse(lowToHigh);
      return lowToHigh;
    }
  }

  private static List<String> getSelectedResourcePackIdsHighToLow() {
    MinecraftClient client = MinecraftClient.getInstance();
    if (client == null) {
      return List.of();
    } else {
      ResourceManager resourceManager = client.getResourceManager();
      if (cachedSelectedResourcePackIdsHighToLow != null && cachedSelectedResourcePackResourceManager == resourceManager) {
        recordSelectedPackLookup(false);
        return cachedSelectedResourcePackIdsHighToLow;
      } else {
        recordSelectedPackLookup(true);
        List<String> result = new ArrayList<>();

        try {
          ResourcePackManager repository = client.getResourcePackManager();
          if (repository != null) {
            for (String packId : repository.getEnabledIds()) {
              if (packId != null && !packId.isBlank()) {
                result.add(packId);
              }
            }
          }
        } catch (Exception var6) {
        }

        Collections.reverse(result);
        String builtinPackId = resolveActiveBuiltInPackId(client);
        if (builtinPackId != null && !builtinPackId.isBlank() && !result.contains(builtinPackId)) {
          result.add(0, builtinPackId);
        }

        cachedSelectedResourcePackResourceManager = resourceManager;
        cachedSelectedResourcePackIdsHighToLow = List.copyOf(result);
        return cachedSelectedResourcePackIdsHighToLow;
      }
    }
  }

  private static Set<String> getActiveMixPackOptionIds() {
    LinkedHashSet<String> active = new LinkedHashSet<>();

    for (String packId : getSelectedResourcePackIdsHighToLow()) {
      String optionId = normalizeMixOption(packId);
      if (optionId != null && !optionId.isBlank() && !"punchy_default".equals(optionId)) {
        active.add(optionId);
      }
    }

    return active;
  }

  private static String resolveActiveBuiltInPackId(MinecraftClient client) {
    if (client != null && client.getResourceManager() != null) {
      ResourceManager resourceManager = client.getResourceManager();
      if (cachedActiveBuiltInPackResourceManager == resourceManager) {
        return cachedActiveBuiltInPackId;
      } else {
        builtInPackLookupCount++;

        try {
          Identifier id = Identifier.of("minecraft", "punchy/compat/default_tuning.json");
          cachedActiveBuiltInPackResourceManager = resourceManager;
          cachedActiveBuiltInPackId = resourceManager.getResource(id)
            .<String>map(Resource::getPackId)
            .filter(packId -> packId != null && !packId.isBlank())
            .orElse(null);
          return cachedActiveBuiltInPackId;
        } catch (Exception var3) {
          cachedActiveBuiltInPackResourceManager = resourceManager;
          cachedActiveBuiltInPackId = null;
          return null;
        }
      }
    } else {
      return null;
    }
  }

  private static void invalidateSelectedResourcePackCache() {
    if (cachedSelectedResourcePackIdsHighToLow == null && cachedActiveBuiltInPackResourceManager != null) {
    }

    cachedSelectedResourcePackIdsHighToLow = null;
    cachedSelectedResourcePackResourceManager = null;
    cachedActiveBuiltInPackId = null;
    cachedActiveBuiltInPackResourceManager = null;
  }

  private static void recordSelectedPackLookup(boolean cacheMiss) {
    long now = System.nanoTime();
    if (selectedPackLookupWindowStartedNanos == 0L) {
      selectedPackLookupWindowStartedNanos = now;
    }

    selectedPackLookupCount++;
    if (cacheMiss) {
      selectedPackCacheMissCount++;
    }

    if (now - selectedPackLookupWindowStartedNanos >= 1000000000L) {
      if (selectedPackLookupCount <= 120 && selectedPackCacheMissCount <= 1 && builtInPackLookupCount > 0) {
      }

      selectedPackLookupWindowStartedNanos = now;
      selectedPackLookupCount = 0;
      selectedPackCacheMissCount = 0;
      builtInPackLookupCount = 0;
    }
  }

  private static String describeSelectedPackLookupCaller() {
    StackTraceElement[] stack = Thread.currentThread().getStackTrace();

    for (StackTraceElement element : stack) {
      String className = element.getClassName();
      if (!className.equals(PunchyTuningConfig.class.getName()) && !className.equals(Thread.class.getName())) {
        return element.toString();
      }
    }

    return "unknown";
  }

  private static Set<String> discoverCompatProfilesFromResourcePacks(ResourceManager resourceManager) {
    return new LinkedHashSet<>(discoverCompatResourceIds(resourceManager).values());
  }

  private static PunchyTuningConfig.MixCatalog buildMixCatalog(ResourceManager resourceManager, Set<String> profiles) {
    PunchyTuningConfig.MixCatalog catalog = new PunchyTuningConfig.MixCatalog();
    if (DEFAULTS_RESOURCE_STATE != null) {
      collectMixSlotsFromData(catalog, DEFAULTS_RESOURCE_STATE, "punchy_default");
      collectMixSlotsFromData(catalog, copyData(DEFAULTS_RESOURCE_STATE), "pack:punchy:punchy");
    }

    if (profiles != null) {
      for (String profile : profiles) {
        if (profile != null && !profile.isBlank()) {
          collectMixCatalogProfile(resourceManager, catalog, profile, "minecraft", "punchy/compat/" + profile + ".json");
          collectMixCatalogProfile(resourceManager, catalog, profile, "punchy", "compat/" + profile + ".json");
        }
      }
    }

    finalizeMixCatalog(resourceManager, catalog);
    return catalog;
  }

  private static void collectMixCatalogProfile(
    ResourceManager resourceManager, PunchyTuningConfig.MixCatalog catalog, String profile, String namespace, String path
  ) {
    Identifier id = Identifier.of(namespace, path);
    List<Resource> stack = tryGetResourceStack(resourceManager, id);
    if ((stack == null || stack.isEmpty()) && resourceManager != null) {
      String searchPath = path.contains("/") ? path.substring(0, path.lastIndexOf(47)) : path;
      Map<Identifier, List<Resource>> stacks = tryListResourceStacks(resourceManager, searchPath);
      if (stacks != null && !stacks.isEmpty()) {
        stack = stacks.get(id);
      }
    }

    if (stack != null && !stack.isEmpty()) {
      for (int i = 0; i < stack.size(); i++) {
        Resource resource = stack.get(i);
        if (resource != null) {
          PunchyTuningConfig.Data data = readCompatResource(resource);
          if (data != null) {
            String optionId = normalizeMixOption(resource.getPackId());
            collectMixSlotsFromData(catalog, copyData(data), optionId);
          }
        }
      }
    } else {
      try {
        Optional<Resource> resource = resourceManager.getResource(id);
        if (resource.isPresent()) {
          PunchyTuningConfig.Data data = readCompatResource(resource.get());
          if (data != null) {
            String optionId = normalizeMixOption(resource.get().getPackId());
            collectMixSlotsFromData(catalog, data, optionId);
            return;
          }
        }
      } catch (Exception var11) {
      }
    }
  }

  private static void collectMixSlotsFromData(PunchyTuningConfig.MixCatalog catalog, PunchyTuningConfig.Data data, String optionId) {
    if (catalog != null && data != null && optionId != null && !optionId.isBlank()) {
      if (data.item != null) {
        for (Entry<String, PunchyTuningConfig.GroupEntry> entry : data.item.entrySet()) {
          if (entry != null && entry.getKey() != null && entry.getValue() != null) {
            PunchyTuningConfig.GroupEntry group = entry.getValue();
            if (hasAnimationMixPayload(group)) {
              VanillaFirstPersonItemLayer.ToolKind kind = parseToolKind(entry.getKey());
              if (kind != null) {
                String slotId = "kind:" + kind.name().toLowerCase(Locale.ROOT);
                PunchyTuningConfig.MixSlotDef slot = catalog.slots.computeIfAbsent(slotId, key -> {
                  PunchyTuningConfig.MixSlotDef def = new PunchyTuningConfig.MixSlotDef();
                  def.slotId = key;
                  def.type = PunchyTuningConfig.MixSlotType.KIND;
                  def.kind = kind;
                  def.label = prettySlotLabel(kind.name());
                  return def;
                });
                if (!"punchy_default".equals(optionId)) {
                  registerMixSlotOption(slot, optionId);
                  registerMixSlotPayload(slot, optionId, payloadFromGroup(group, kind, optionId));
                }
              }
            }
          }
        }
      }

      if (data.emptyHand != null && hasAnimationMixPayload(data.emptyHand)) {
        VanillaFirstPersonItemLayer.ToolKind kind = VanillaFirstPersonItemLayer.ToolKind.EMPTY_HAND;
        String slotId = "kind:" + kind.name().toLowerCase(Locale.ROOT);
        PunchyTuningConfig.MixSlotDef slot = catalog.slots.computeIfAbsent(slotId, key -> {
          PunchyTuningConfig.MixSlotDef def = new PunchyTuningConfig.MixSlotDef();
          def.slotId = key;
          def.type = PunchyTuningConfig.MixSlotType.KIND;
          def.kind = kind;
          def.label = prettySlotLabel(kind.name());
          return def;
        });
        if (!"punchy_default".equals(optionId)) {
          registerMixSlotOption(slot, optionId);
          registerMixSlotPayload(slot, optionId, payloadFromEmptyHand(data.emptyHand, kind, optionId));
        }
      }

      if (data.itemSpecific != null) {
        for (Entry<String, PunchyTuningConfig.SpecificEntry> entryx : data.itemSpecific.entrySet()) {
          if (entryx != null && entryx.getKey() != null && entryx.getValue() != null) {
            PunchyTuningConfig.SpecificEntry specific = entryx.getValue();
            if (hasAnimationMixPayload(specific)) {
              Identifier itemId = resolveSpecificItemId(entryx.getKey());
              if (itemId != null && !isMixSpecificHidden(itemId)) {
                VanillaFirstPersonItemLayer.ToolKind kind = parseToolKind(specific.kind);
                if (kind == null) {
                  kind = resolveKindForItem(itemId);
                }

                if (kind != null) {
                  VanillaFirstPersonItemLayer.ToolKind resolvedKind = kind;
                  String kindSlotId = "kind:" + kind.name().toLowerCase(Locale.ROOT);
                  PunchyTuningConfig.MixSlotDef slot = catalog.slots.computeIfAbsent(kindSlotId, key -> {
                    PunchyTuningConfig.MixSlotDef def = new PunchyTuningConfig.MixSlotDef();
                    def.slotId = key;
                    def.type = PunchyTuningConfig.MixSlotType.KIND;
                    def.kind = resolvedKind;
                    def.label = prettySlotLabel(resolvedKind.name());
                    return def;
                  });
                  slot.mergedSpecificItems.add(itemId);
                  if (!"punchy_default".equals(optionId)) {
                    registerMixSlotOption(slot, optionId);
                    registerMixSlotSpecificPayload(slot, optionId, itemId, payloadFromSpecific(specific, resolvedKind, optionId));
                  }
                } else {
                  String slotId = "specific:" + itemId;
                  PunchyTuningConfig.MixSlotDef slot = catalog.slots.computeIfAbsent(slotId, key -> {
                    PunchyTuningConfig.MixSlotDef def = new PunchyTuningConfig.MixSlotDef();
                    def.slotId = key;
                    def.type = PunchyTuningConfig.MixSlotType.SPECIFIC;
                    def.itemId = itemId;
                    def.label = "Item Specific: " + itemId;
                    return def;
                  });
                  if (!"punchy_default".equals(optionId)) {
                    registerMixSlotOption(slot, optionId);
                    registerMixSlotPayload(slot, optionId, payloadFromSpecific(specific, null, optionId));
                  }
                }
              }
            }
          }
        }
      }
    }
  }

  private static boolean isMixSpecificHidden(Identifier itemId) {
    return itemId == null ? false : MIX_HIDDEN_SPECIFIC_IDS.contains(itemId.toString().toLowerCase(Locale.ROOT));
  }

  private static void registerMixSlotOption(PunchyTuningConfig.MixSlotDef slot, String optionId) {
    if (slot != null && optionId != null && !optionId.isBlank() && !"punchy_default".equals(optionId)) {
      if (!slot.optionOrder.contains(optionId)) {
        slot.optionOrder.add(optionId);
      }
    }
  }

  private static void finalizeMixCatalog(ResourceManager resourceManager, PunchyTuningConfig.MixCatalog catalog) {
    if (catalog != null && !catalog.slots.isEmpty()) {
      PunchyTuningConfig.MixCatalogOrdering ordering = resolveMixCatalogOrdering(resourceManager);
      registerAnimationOnlyOptions(catalog, ordering, resourceManager);

      for (PunchyTuningConfig.MixSlotDef slot : catalog.slots.values()) {
        if (slot != null && !slot.optionOrder.isEmpty()) {
          List<String> sortedOptions = new ArrayList<>(slot.optionOrder);
          sortedOptions.sort((left, right) -> {
            int leftPriority = ordering.optionPriorities.getOrDefault(left, -2147483648);
            int rightPriority = ordering.optionPriorities.getOrDefault(right, -2147483648);
            return leftPriority != rightPriority ? Integer.compare(rightPriority, leftPriority) : left.compareTo(right);
          });
          slot.optionOrder.clear();
          slot.optionOrder.addAll(sortedOptions);
          slot.resourceOrderOption = resolveResourceOrderOption(sortedOptions, ordering);
        }
      }
    }
  }

  private static String resolveResourceOrderOption(List<String> sortedOptions, PunchyTuningConfig.MixCatalogOrdering ordering) {
    if (sortedOptions != null && !sortedOptions.isEmpty()) {
      if (ordering != null && !ordering.selectedOptionIdsByPriority.isEmpty()) {
        for (String optionId : ordering.selectedOptionIdsByPriority) {
          if (optionId != null && !optionId.isBlank() && !"punchy_default".equals(optionId) && sortedOptions.contains(optionId)) {
            return optionId;
          }
        }
      }

      return sortedOptions.getFirst();
    } else {
      return null;
    }
  }

  private static PunchyTuningConfig.MixCatalogOrdering resolveMixCatalogOrdering(ResourceManager resourceManager) {
    PunchyTuningConfig.MixCatalogOrdering ordering = new PunchyTuningConfig.MixCatalogOrdering();
    List<String> selected = getSelectedResourcePackIdsHighToLow();
    int priority = selected.size();

    for (String packId : selected) {
      String optionId = normalizeMixOption(packId);
      if (optionId != null && !optionId.isBlank() && !"punchy_default".equals(optionId)) {
        ordering.selectedOptionIdsByPriority.add(optionId);
        ordering.optionPriorities.putIfAbsent(optionId, priority--);
      }
    }

    return ordering;
  }

  private static void registerAnimationOnlyOptions(
    PunchyTuningConfig.MixCatalog catalog, PunchyTuningConfig.MixCatalogOrdering ordering, ResourceManager resourceManager
  ) {
    if (catalog != null && ordering != null && resourceManager != null) {
      Map<String, LinkedHashMap<String, AnimationClip>> variants = PunchyAnimationLoader.loadAllWithPackVariants(resourceManager);
      if (!variants.isEmpty()) {
        for (PunchyTuningConfig.MixSlotDef slot : catalog.slots.values()) {
          if (slot != null) {
            Set<String> clipNames = collectReferencedClipNamesForSlot(slot);
            if (!clipNames.isEmpty()) {
              for (String clipName : clipNames) {
                LinkedHashMap<String, AnimationClip> clipVariants = variants.get(clipName);
                if (clipVariants != null && !clipVariants.isEmpty()) {
                  for (String optionId : clipVariants.keySet()) {
                    String normalizedOption = normalizeMixOption(optionId);
                    if (normalizedOption != null && !normalizedOption.isBlank()) {
                      registerMixSlotClipVariant(slot, normalizedOption, clipName);
                      if (!"punchy_default".equals(normalizedOption) && (MIX_PUNCHY_OPTION_IDS.isEmpty() || MIX_PUNCHY_OPTION_IDS.contains(normalizedOption))) {
                        registerMixSlotOption(slot, normalizedOption);
                        ordering.optionPriorities.putIfAbsent(normalizedOption, ordering.optionPriorities.size());
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }

  private static void registerMixSlotClipVariant(PunchyTuningConfig.MixSlotDef slot, String optionId, String clipName) {
    if (slot != null && optionId != null && !optionId.isBlank() && clipName != null) {
      String normalizedClip = clipName.trim().toLowerCase(Locale.ROOT);
      if (!normalizedClip.isBlank()) {
        LinkedHashSet<String> names = slot.optionClipNames.computeIfAbsent(optionId, ignored -> new LinkedHashSet<>());
        names.add(normalizedClip);
      }
    }
  }

  private static Set<String> collectReferencedClipNamesForSlot(PunchyTuningConfig.MixSlotDef slot) {
    if (slot == null) {
      return Set.of();
    } else {
      LinkedHashSet<String> names = new LinkedHashSet<>();
      collectPayloadClipNames(names, baselinePayloadForSlot(slot));

      for (PunchyTuningConfig.MixSlotPayload payload : slot.optionPayloads.values()) {
        collectPayloadClipNames(names, payload);
      }

      if (slot.optionSpecificPayloads != null && !slot.optionSpecificPayloads.isEmpty()) {
        for (Map<Identifier, PunchyTuningConfig.MixSlotPayload> specificMap : slot.optionSpecificPayloads.values()) {
          if (specificMap != null && !specificMap.isEmpty()) {
            for (PunchyTuningConfig.MixSlotPayload payload : specificMap.values()) {
              collectPayloadClipNames(names, payload);
            }
          }
        }
      }

      collectPassiveDefaultClipNamesForSlot(slot, names);
      return names;
    }
  }

  private static void collectPassiveDefaultClipNamesForSlot(PunchyTuningConfig.MixSlotDef slot, Set<String> names) {
    if (slot != null && names != null) {
      names.addAll(GENERIC_PASSIVE_CLIP_NAMES);
      if (slot.kind == VanillaFirstPersonItemLayer.ToolKind.SPEAR) {
        names.addAll(SPEAR_MIX_CLIP_NAMES);
      } else {
        if (slot.kind == VanillaFirstPersonItemLayer.ToolKind.SWORD) {
          names.addAll(SWORD_PASSIVE_CLIP_NAMES);
        }
      }
    }
  }

  private static void collectPayloadClipNames(Set<String> out, PunchyTuningConfig.MixSlotPayload payload) {
    if (out != null && payload != null) {
      collectEntryClipNames(out, payloadCustomAnimation(payload));
      collectEntryClipNames(out, payloadCustomItemAnimations(payload));
    }
  }

  private static void collectEntryClipNames(Set<String> out, List<PunchyTuningConfig.CustomAnimationEntry> entries) {
    if (out != null && entries != null && !entries.isEmpty()) {
      for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
        if (entry != null) {
          addClipName(out, entry.name);
          addClipName(out, entry.animation);
          addClipName(out, entry.start);
          addClipName(out, entry.looping);
          addClipName(out, entry.end);
          addClipName(out, entry.keep_looping);
          addClipName(out, entry.stage_1);
          addClipName(out, entry.stage_2);
          addClipName(out, entry.stage_3);
          addClipName(out, entry.var_1);
          addClipName(out, entry.var_2);
          addClipName(out, entry.var_3);
          addClipName(out, entry.critical_hit);
        }
      }
    }
  }

  private static void addClipName(Set<String> out, String clipName) {
    if (out != null && clipName != null) {
      String normalized = clipName.trim();
      if (!normalized.isBlank()) {
        out.add(normalized);
      }
    }
  }

  private static void registerMixSlotPayload(PunchyTuningConfig.MixSlotDef slot, String optionId, PunchyTuningConfig.MixSlotPayload payload) {
    if (slot != null && optionId != null && !optionId.isBlank() && payload != null) {
      PunchyTuningConfig.MixSlotPayload existing = slot.optionPayloads.get(optionId);
      slot.optionPayloads.put(optionId, mergeMixSlotPayload(existing, payload));
    }
  }

  private static void registerMixSlotSpecificPayload(
    PunchyTuningConfig.MixSlotDef slot, String optionId, Identifier itemId, PunchyTuningConfig.MixSlotPayload payload
  ) {
    if (slot != null && optionId != null && !optionId.isBlank() && itemId != null && payload != null) {
      LinkedHashMap<Identifier, PunchyTuningConfig.MixSlotPayload> items = slot.optionSpecificPayloads.computeIfAbsent(optionId, key -> new LinkedHashMap<>());
      PunchyTuningConfig.MixSlotPayload existing = items.get(itemId);
      items.put(itemId, mergeMixSlotPayload(existing, payload));
    }
  }

  private static PunchyTuningConfig.MixSlotPayload mergeMixSlotPayload(PunchyTuningConfig.MixSlotPayload base, PunchyTuningConfig.MixSlotPayload overlay) {
    if (overlay == null) {
      return base;
    } else if (base == null) {
      PunchyTuningConfig.MixSlotPayload copy = new PunchyTuningConfig.MixSlotPayload();
      copy.kind = overlay.kind;
      copy.groupEntry = copyGroupEntry(overlay.groupEntry);
      copy.emptyHandEntry = copyEmptyHandEntry(overlay.emptyHandEntry);
      copy.specificEntry = copySpecificEntry(overlay.specificEntry);
      return copy;
    } else {
      PunchyTuningConfig.MixSlotPayload merged = new PunchyTuningConfig.MixSlotPayload();
      merged.kind = overlay.kind != null ? overlay.kind : base.kind;
      merged.groupEntry = mergeGroupEntry(copyGroupEntry(base.groupEntry), copyGroupEntry(overlay.groupEntry));
      merged.emptyHandEntry = mergeEmptyHand(copyEmptyHandEntry(base.emptyHandEntry), copyEmptyHandEntry(overlay.emptyHandEntry));
      merged.specificEntry = mergeSpecificEntry(copySpecificEntry(base.specificEntry), copySpecificEntry(overlay.specificEntry));
      return merged;
    }
  }

  private static boolean hasAnimationPayload(
    List<PunchyTuningConfig.CustomAnimationEntry> customAnimation, List<PunchyTuningConfig.CustomAnimationEntry> customItemAnimations
  ) {
    return customAnimation != null && !customAnimation.isEmpty() || customItemAnimations != null && !customItemAnimations.isEmpty();
  }

  private static boolean hasMixPayload(PunchyTuningConfig.GroupEntry entry) {
    return entry != null
      && (
        hasAnimationPayload(entry.customAnimation, entry.customItemAnimations)
          || entry.transforms != null
          || entry.armTransforms != null
          || entry.physics != null && !entry.physics.isJsonNull()
          || entry.disableSprintLateralTilt != null
          || entry.keepArmTuning != null
          || entry.keepTriggerArmTuning != null
          || entry.keepArmTuningL != null
          || entry.keepArmTuningR != null
          || readCompatParticleEffects(entry) != null
          || entry.betterCombat != null && !entry.betterCombat.isEmpty()
      );
  }

  private static boolean hasAnimationMixPayload(PunchyTuningConfig.GroupEntry entry) {
    return entry != null && hasAnimationPayload(entry.customAnimation, entry.customItemAnimations);
  }

  private static boolean hasMixPayload(PunchyTuningConfig.EmptyHandEntry entry) {
    return entry != null
      && (
        hasAnimationPayload(entry.customAnimation, entry.customItemAnimations)
          || entry.transforms != null
          || entry.armTransforms != null
          || entry.physics != null && !entry.physics.isJsonNull()
          || entry.disableSprintLateralTilt != null
          || entry.keepArmTuning != null
          || entry.keepTriggerArmTuning != null
          || entry.keepArmTuningL != null
          || entry.keepArmTuningR != null
          || entry.betterCombat != null && !entry.betterCombat.isEmpty()
      );
  }

  private static boolean hasAnimationMixPayload(PunchyTuningConfig.EmptyHandEntry entry) {
    return entry != null && hasAnimationPayload(entry.customAnimation, entry.customItemAnimations);
  }

  private static boolean hasMixPayload(PunchyTuningConfig.SpecificEntry entry) {
    return entry != null
      && (
        hasAnimationPayload(entry.customAnimation, entry.customItemAnimations)
          || entry.kind != null
          || entry.armKind != null
          || entry.renamed != null
          || entry.model != null
          || entry.customModelData != null
          || entry.physics != null && !entry.physics.isJsonNull()
          || entry.disableSprintLateralTilt != null
          || entry.keepArmTuning != null
          || entry.keepTriggerArmTuning != null
          || entry.keepArmTuningL != null
          || entry.keepArmTuningR != null
          || entry.animation != null && !entry.animation.isEmpty()
          || entry.transforms != null
          || entry.armTransforms != null
          || readCompatParticleEffects(entry) != null
          || entry.betterCombat != null && !entry.betterCombat.isEmpty()
      );
  }

  private static boolean hasAnimationMixPayload(PunchyTuningConfig.SpecificEntry entry) {
    return hasMixPayload(entry);
  }

  private static List<PunchyTuningConfig.CustomAnimationEntry> payloadCustomAnimation(PunchyTuningConfig.MixSlotPayload payload) {
    if (payload == null) {
      return null;
    } else if (payload.groupEntry != null) {
      return payload.groupEntry.customAnimation;
    } else if (payload.emptyHandEntry != null) {
      return payload.emptyHandEntry.customAnimation;
    } else {
      return payload.specificEntry != null ? payload.specificEntry.customAnimation : null;
    }
  }

  private static List<PunchyTuningConfig.CustomAnimationEntry> payloadCustomItemAnimations(PunchyTuningConfig.MixSlotPayload payload) {
    if (payload == null) {
      return null;
    } else if (payload.groupEntry != null) {
      return payload.groupEntry.customItemAnimations;
    } else if (payload.emptyHandEntry != null) {
      return payload.emptyHandEntry.customItemAnimations;
    } else {
      return payload.specificEntry != null ? payload.specificEntry.customItemAnimations : null;
    }
  }

  private static void setPayloadCustomAnimation(PunchyTuningConfig.MixSlotPayload payload, List<PunchyTuningConfig.CustomAnimationEntry> entries) {
    if (payload != null) {
      if (payload.groupEntry != null) {
        payload.groupEntry.customAnimation = entries;
      } else if (payload.emptyHandEntry != null) {
        payload.emptyHandEntry.customAnimation = entries;
      } else if (payload.specificEntry != null) {
        payload.specificEntry.customAnimation = entries;
      }
    }
  }

  private static void setPayloadCustomItemAnimations(PunchyTuningConfig.MixSlotPayload payload, List<PunchyTuningConfig.CustomAnimationEntry> entries) {
    if (payload != null) {
      if (payload.groupEntry != null) {
        payload.groupEntry.customItemAnimations = entries;
      } else if (payload.emptyHandEntry != null) {
        payload.emptyHandEntry.customItemAnimations = entries;
      } else if (payload.specificEntry != null) {
        payload.specificEntry.customItemAnimations = entries;
      }
    }
  }

  private static PunchyTuningConfig.MixSlotPayload payloadFromGroup(
    PunchyTuningConfig.GroupEntry entry, VanillaFirstPersonItemLayer.ToolKind kind, String mixPackOption
  ) {
    PunchyTuningConfig.MixSlotPayload payload = new PunchyTuningConfig.MixSlotPayload();
    payload.kind = kind;
    payload.groupEntry = copyGroupEntry(entry);
    if (payload.groupEntry != null) {
      payload.groupEntry.customAnimation = copyCustomAnimationList(entry.customAnimation, mixPackOption);
      payload.groupEntry.customItemAnimations = copyCustomAnimationList(entry.customItemAnimations, mixPackOption);
    }

    return payload;
  }

  private static PunchyTuningConfig.MixSlotPayload payloadFromEmptyHand(
    PunchyTuningConfig.EmptyHandEntry entry, VanillaFirstPersonItemLayer.ToolKind kind, String mixPackOption
  ) {
    PunchyTuningConfig.MixSlotPayload payload = new PunchyTuningConfig.MixSlotPayload();
    payload.kind = kind;
    payload.emptyHandEntry = copyEmptyHandEntry(entry);
    if (payload.emptyHandEntry != null) {
      payload.emptyHandEntry.customAnimation = copyCustomAnimationList(entry.customAnimation, mixPackOption);
      payload.emptyHandEntry.customItemAnimations = copyCustomAnimationList(entry.customItemAnimations, mixPackOption);
    }

    return payload;
  }

  private static PunchyTuningConfig.MixSlotPayload payloadFromSpecific(
    PunchyTuningConfig.SpecificEntry entry, VanillaFirstPersonItemLayer.ToolKind kind, String mixPackOption
  ) {
    PunchyTuningConfig.MixSlotPayload payload = new PunchyTuningConfig.MixSlotPayload();
    payload.kind = kind;
    payload.specificEntry = copySpecificEntry(entry);
    if (payload.specificEntry != null) {
      payload.specificEntry.customAnimation = copyCustomAnimationList(entry.customAnimation, mixPackOption);
      payload.specificEntry.customItemAnimations = copyCustomAnimationList(entry.customItemAnimations, mixPackOption);
    }

    return payload;
  }

  private static List<PunchyTuningConfig.CustomAnimationEntry> copyCustomAnimationList(
    List<PunchyTuningConfig.CustomAnimationEntry> input, String mixPackOption
  ) {
    if (input != null && !input.isEmpty()) {
      List<PunchyTuningConfig.CustomAnimationEntry> copy = new ArrayList<>(input.size());
      String normalizedOption = normalizeMixOption(mixPackOption);

      for (PunchyTuningConfig.CustomAnimationEntry entry : input) {
        if (entry != null) {
          PunchyTuningConfig.CustomAnimationEntry cloned = (PunchyTuningConfig.CustomAnimationEntry)GSON.fromJson(
            GSON.toJsonTree(entry), PunchyTuningConfig.CustomAnimationEntry.class
          );
          cloned.mix_pack_option = normalizedOption;
          copy.add(cloned);
        }
      }

      return copy.isEmpty() ? null : copy;
    } else {
      return null;
    }
  }

  private static String summarizeEntryTypes(List<PunchyTuningConfig.CustomAnimationEntry> entries) {
    if (entries != null && !entries.isEmpty()) {
      LinkedHashSet<String> types = new LinkedHashSet<>();

      for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
        String type = normalizeEntryType(entry == null ? null : entry.type);
        if (type != null) {
          types.add(type);
        }
      }

      return types.toString();
    } else {
      return "[]";
    }
  }

  private static String summarizeSideSet(PunchyTuningConfig.SideSet set) {
    return set == null ? "none" : "R=" + (set.right != null) + ",L=" + (set.left != null);
  }

  private static String summarizeGroupEntry(PunchyTuningConfig.GroupEntry entry) {
    if (entry == null) {
      return "null";
    } else {
      List<String> particles = readCompatParticleEffects(entry);
      return "transforms{"
        + summarizeSideSet(entry.transforms)
        + "} arm{"
        + summarizeSideSet(entry.armTransforms)
        + "} physics="
        + (entry.physics != null && !entry.physics.isJsonNull())
        + " anim="
        + (entry.customAnimation == null ? 0 : entry.customAnimation.size())
        + summarizeEntryTypes(entry.customAnimation)
        + " itemAnim="
        + (entry.customItemAnimations == null ? 0 : entry.customItemAnimations.size())
        + summarizeEntryTypes(entry.customItemAnimations)
        + " particles="
        + (particles == null ? 0 : particles.size())
        + " betterCombat="
        + (entry.betterCombat == null ? 0 : entry.betterCombat.size())
        + " flags={disable="
        + entry.disableSprintLateralTilt
        + ",keep="
        + entry.keepArmTuning
        + ",keepMain="
        + entry.keepTriggerArmTuning
        + ",keepL="
        + entry.keepArmTuningL
        + ",keepR="
        + entry.keepArmTuningR
        + "}";
    }
  }

  private static String summarizeEmptyHandEntry(PunchyTuningConfig.EmptyHandEntry entry) {
    return entry == null
      ? "null"
      : "transforms{"
        + summarizeSideSet(entry.transforms)
        + "} arm{"
        + summarizeSideSet(entry.armTransforms)
        + "} physics="
        + (entry.physics != null && !entry.physics.isJsonNull())
        + " anim="
        + (entry.customAnimation == null ? 0 : entry.customAnimation.size())
        + summarizeEntryTypes(entry.customAnimation)
        + " itemAnim="
        + (entry.customItemAnimations == null ? 0 : entry.customItemAnimations.size())
        + summarizeEntryTypes(entry.customItemAnimations)
        + " betterCombat="
        + (entry.betterCombat == null ? 0 : entry.betterCombat.size())
        + " flags={disable="
        + entry.disableSprintLateralTilt
        + ",keep="
        + entry.keepArmTuning
        + ",keepMain="
        + entry.keepTriggerArmTuning
        + ",keepL="
        + entry.keepArmTuningL
        + ",keepR="
        + entry.keepArmTuningR
        + "}";
  }

  private static String summarizeSpecificEntry(PunchyTuningConfig.SpecificEntry entry) {
    if (entry == null) {
      return "null";
    } else {
      List<String> particles = readCompatParticleEffects(entry);
      return "kind="
        + entry.kind
        + " armKind="
        + entry.armKind
        + " renamed="
        + entry.renamed
        + " model="
        + entry.model
        + " cmd="
        + entry.customModelData
        + " transforms{"
        + summarizeSideSet(entry.transforms)
        + "} arm{"
        + summarizeSideSet(entry.armTransforms)
        + "} physics="
        + (entry.physics != null && !entry.physics.isJsonNull())
        + " anim="
        + (entry.customAnimation == null ? 0 : entry.customAnimation.size())
        + summarizeEntryTypes(entry.customAnimation)
        + " itemAnim="
        + (entry.customItemAnimations == null ? 0 : entry.customItemAnimations.size())
        + summarizeEntryTypes(entry.customItemAnimations)
        + " particles="
        + (particles == null ? 0 : particles.size())
        + " betterCombat="
        + (entry.betterCombat == null ? 0 : entry.betterCombat.size())
        + " flags={disable="
        + entry.disableSprintLateralTilt
        + ",keep="
        + entry.keepArmTuning
        + ",keepMain="
        + entry.keepTriggerArmTuning
        + ",keepL="
        + entry.keepArmTuningL
        + ",keepR="
        + entry.keepArmTuningR
        + "}";
    }
  }

  private static String summarizePayload(PunchyTuningConfig.MixSlotPayload payload) {
    if (payload == null) {
      return "null";
    } else if (payload.groupEntry != null) {
      return "kind=" + payload.kind + " group{" + summarizeGroupEntry(payload.groupEntry) + "}";
    } else if (payload.emptyHandEntry != null) {
      return "kind=" + payload.kind + " empty{" + summarizeEmptyHandEntry(payload.emptyHandEntry) + "}";
    } else {
      return payload.specificEntry != null
        ? "kind=" + payload.kind + " specific{" + summarizeSpecificEntry(payload.specificEntry) + "}"
        : "kind=" + payload.kind + " emptyPayload=true";
    }
  }

  private static String summarizeData(PunchyTuningConfig.Data data) {
    if (data == null) {
      return "null";
    } else {
      StringJoiner joiner = new StringJoiner("; ");
      if (data.emptyHand != null) {
        joiner.add("emptyHand{" + summarizeEmptyHandEntry(data.emptyHand) + "}");
      }

      if (data.item != null && !data.item.isEmpty()) {
        int count = 0;
        StringJoiner items = new StringJoiner(", ", "items[", "]");

        for (Entry<String, PunchyTuningConfig.GroupEntry> entry : data.item.entrySet()) {
          if (entry != null && entry.getKey() != null && entry.getValue() != null) {
            items.add(entry.getKey() + "{" + summarizeGroupEntry(entry.getValue()) + "}");
            if (++count >= 6) {
              break;
            }
          }
        }

        joiner.add(items.toString());
      }

      if (data.itemSpecific != null && !data.itemSpecific.isEmpty()) {
        int count = 0;
        StringJoiner specifics = new StringJoiner(", ", "specific[", "]");

        for (Entry<String, PunchyTuningConfig.SpecificEntry> entryx : data.itemSpecific.entrySet()) {
          if (entryx != null && entryx.getKey() != null && entryx.getValue() != null) {
            specifics.add(entryx.getKey() + "{" + summarizeSpecificEntry(entryx.getValue()) + "}");
            if (++count >= 6) {
              break;
            }
          }
        }

        joiner.add(specifics.toString());
      }

      return joiner.length() == 0 ? "empty" : joiner.toString();
    }
  }

  private static String prettySlotLabel(String raw) {
    if (raw != null && !raw.isBlank()) {
      String[] parts = raw.toLowerCase(Locale.ROOT).split("_");
      StringBuilder builder = new StringBuilder();

      for (String part : parts) {
        if (part != null && !part.isBlank()) {
          if (!builder.isEmpty()) {
            builder.append(' ');
          }

          builder.append(Character.toUpperCase(part.charAt(0)));
          if (part.length() > 1) {
            builder.append(part.substring(1));
          }
        }
      }

      return builder.toString();
    } else {
      return "";
    }
  }

  private static VanillaFirstPersonItemLayer.ToolKind parseToolKind(String raw) {
    if (raw != null && !raw.isBlank()) {
      try {
        return VanillaFirstPersonItemLayer.ToolKind.valueOf(raw.trim().toUpperCase(Locale.ROOT));
      } catch (Exception var2) {
        return null;
      }
    } else {
      return null;
    }
  }

  private static VanillaFirstPersonItemLayer.ToolKind resolveKindForItem(Identifier itemId) {
    if (itemId == null) {
      return null;
    } else {
      Item item = (Item)Registries.ITEM.getOptionalValue(itemId).orElse(null);
      return item == null ? null : resolveMixKindForStack(new ItemStack(item));
    }
  }

  private static VanillaFirstPersonItemLayer.ToolKind resolveMixKindForStack(ItemStack stack) {
    if (stack == null || stack.isEmpty()) {
      return VanillaFirstPersonItemLayer.ToolKind.INGREDIENT;
    } else {
      return SpearStateMachine.isSpearStack(stack)
        ? VanillaFirstPersonItemLayer.ToolKind.SPEAR
        : ToolKindResolver.resolveItemKind(stack, VanillaFirstPersonItemLayer.ToolKind.INGREDIENT);
    }
  }

  private static String normalizeMixOption(String packId) {
    if (packId != null && !packId.isBlank()) {
      String normalized = packId.trim().toLowerCase(Locale.ROOT);
      if ("punchy_default".equals(normalized)) {
        return "punchy_default";
      } else {
        if (normalized.startsWith("pack:")) {
          normalized = normalized.substring("pack:".length());
        }

        if (isPunchyDefaultPackId(normalized)) {
          return "pack:punchy:punchy";
        } else {
          return !"vanilla".equals(normalized) && !"mod_resources".equals(normalized) ? "pack:" + normalized : "punchy_default";
        }
      }
    } else {
      return "punchy_default";
    }
  }

  private static String resolveSelectedOption(PunchyTuningConfig.MixSlotDef slot) {
    if (slot == null) {
      return "punchy_default";
    } else {
      List<String> allowedOptions = getMixPackSlotOptionIds(slot.slotId);
      String rawSelected = PunchyConfig.getAnimationPackSelection(slot.slotId);
      if (rawSelected != null && !rawSelected.isBlank()) {
        String selected = normalizeMixOption(rawSelected);
        if ("punchy_default".equals(selected)) {
          if (slot.resourceOrderOption != null && allowedOptions.contains(slot.resourceOrderOption)) {
            return slot.resourceOrderOption;
          } else {
            for (String optionId : allowedOptions) {
              if (optionId != null && !optionId.isBlank() && !"punchy_default".equals(optionId)) {
                return optionId;
              }
            }

            return "punchy_default";
          }
        } else if (selected != null && allowedOptions.contains(selected)) {
          return selected;
        } else if (slot.resourceOrderOption != null && allowedOptions.contains(slot.resourceOrderOption)) {
          return slot.resourceOrderOption;
        } else {
          for (String optionIdx : allowedOptions) {
            if (optionIdx != null && !optionIdx.isBlank() && !"punchy_default".equals(optionIdx)) {
              return optionIdx;
            }
          }

          return "punchy_default";
        }
      } else if (slot.resourceOrderOption != null && allowedOptions.contains(slot.resourceOrderOption)) {
        return slot.resourceOrderOption;
      } else {
        for (String optionIdxx : allowedOptions) {
          if (optionIdxx != null && !optionIdxx.isBlank() && !"punchy_default".equals(optionIdxx)) {
            return optionIdxx;
          }
        }

        return "punchy_default";
      }
    }
  }

  private static String resolveSelectedTypeOption(PunchyTuningConfig.MixSlotDef slot, String normalizedType, String selectedMain) {
    if (slot != null && normalizedType != null) {
      PunchyTuningConfig.MixSlotPayload baselinePayload = baselinePayloadForSlot(slot);
      boolean baselineHasType = payloadHasType(baselinePayload, normalizedType);
      boolean enforceGlobalMain = isGlobalHandType(normalizedType);
      String rawSelected = PunchyConfig.getAnimationPackTypeSelection(slot.slotId, normalizedType);
      String selected = rawSelected != null && !rawSelected.isBlank() ? normalizeMixOption(rawSelected) : null;
      if (enforceGlobalMain) {
        if (selected != null
          && !selected.isBlank()
          && !"punchy_default".equals(selected)
          && slot.optionOrder.contains(selected)
          && optionDefinesTypeExactly(slot, selected, normalizedType)) {
          return selected;
        } else if (selectedMain != null && !selectedMain.isBlank() && optionDefinesTypeExactly(slot, selectedMain, normalizedType)) {
          return selectedMain;
        } else {
          String globalOption = getGlobalMixPriorityOptionId();
          return globalOption != null && !globalOption.isBlank() ? globalOption : "punchy_default";
        }
      } else if (selected != null && !selected.isBlank()) {
        if ("punchy_default".equals(selected)) {
          return baselineHasType ? "punchy_default" : "punchy_default";
        } else if (slot.optionOrder.contains(selected) && optionSupportsType(slot, selected, normalizedType)) {
          return selected;
        } else if (selectedMain != null && !selectedMain.isBlank() && !"punchy_default".equals(selectedMain)) {
          return selectedMain;
        } else {
          return baselineHasType ? "punchy_default" : "punchy_default";
        }
      } else if (selectedMain != null
        && !selectedMain.isBlank()
        && !"punchy_default".equals(selectedMain)
        && optionSupportsType(slot, selectedMain, normalizedType)) {
        return selectedMain;
      } else {
        String fallback = resolveAnimationTypeFallbackOption(slot, normalizedType, selectedMain, baselineHasType, optionId -> null);
        if (fallback != null && !fallback.isBlank()) {
          return fallback;
        } else {
          return selectedMain != null && !selectedMain.isBlank() && !"punchy_default".equals(selectedMain) ? selectedMain : "punchy_default";
        }
      }
    } else {
      return "punchy_default";
    }
  }

  private static String resolveSelectedAnimationTypeOption(
    PunchyTuningConfig.MixSlotDef slot,
    String normalizedType,
    String selectedMain,
    List<PunchyTuningConfig.CustomAnimationEntry> baselineEntries,
    Function<String, List<PunchyTuningConfig.CustomAnimationEntry>> entriesForOption
  ) {
    if (slot != null && normalizedType != null && entriesForOption != null) {
      boolean baselineHasType = listHasType(baselineEntries, normalizedType);
      boolean enforceGlobalMain = isGlobalHandType(normalizedType);
      boolean mainHasType = selectedMain != null
        && !selectedMain.isBlank()
        && (listHasType(entriesForOption.apply(selectedMain), normalizedType) || optionSupportsType(slot, selectedMain, normalizedType));
      String rawSelected = PunchyConfig.getAnimationPackTypeSelection(slot.slotId, normalizedType);
      String selected = rawSelected != null && !rawSelected.isBlank() ? normalizeMixOption(rawSelected) : null;
      if (enforceGlobalMain) {
        if (selected != null
          && !selected.isBlank()
          && !"punchy_default".equals(selected)
          && slot.optionOrder.contains(selected)
          && listHasExactType(entriesForOption.apply(selected), normalizedType)) {
          return selected;
        } else if (selectedMain != null && !selectedMain.isBlank() && listHasExactType(entriesForOption.apply(selectedMain), normalizedType)) {
          return selectedMain;
        } else {
          String globalOption = getGlobalMixPriorityOptionId();
          return globalOption != null && !globalOption.isBlank() ? globalOption : "punchy_default";
        }
      } else if (selected != null && !selected.isBlank()) {
        if ("punchy_default".equals(selected)) {
          return baselineHasType ? "punchy_default" : "punchy_default";
        } else if (!slot.optionOrder.contains(selected)
          || !listHasType(entriesForOption.apply(selected), normalizedType) && !optionSupportsType(slot, selected, normalizedType)) {
          if (mainHasType && selectedMain != null && !selectedMain.isBlank()) {
            return selectedMain;
          } else {
            return baselineHasType ? "punchy_default" : "punchy_default";
          }
        } else {
          return selected;
        }
      } else {
        return mainHasType && selectedMain != null && !selectedMain.isBlank()
          ? selectedMain
          : resolveAnimationTypeFallbackOption(slot, normalizedType, selectedMain, baselineHasType, entriesForOption);
      }
    } else {
      return "punchy_default";
    }
  }

  private static String resolveAnimationTypeFallbackOption(
    PunchyTuningConfig.MixSlotDef slot,
    String normalizedType,
    String selectedMain,
    boolean baselineHasType,
    Function<String, List<PunchyTuningConfig.CustomAnimationEntry>> entriesForOption
  ) {
    if (slot != null && normalizedType != null && entriesForOption != null) {
      List<String> orderedOptions = new ArrayList<>(slot.optionOrder);

      for (int i = 0; i < orderedOptions.size(); i++) {
        String optionId = orderedOptions.get(i);
        if (optionId != null && !optionId.isBlank() && !optionId.equals(selectedMain) && listHasType(entriesForOption.apply(optionId), normalizedType)) {
          return optionId;
        }
      }

      for (int ix = 0; ix < orderedOptions.size(); ix++) {
        String optionId = orderedOptions.get(ix);
        if (optionId != null && !optionId.isBlank() && !optionId.equals(selectedMain) && optionSupportsType(slot, optionId, normalizedType)) {
          return optionId;
        }
      }
    }

    return baselineHasType ? "punchy_default" : "punchy_default";
  }

  private static boolean optionSupportsType(PunchyTuningConfig.MixSlotDef slot, String optionId, String normalizedType) {
    if (slot != null && optionId != null && !optionId.isBlank() && normalizedType != null && !normalizedType.isBlank()) {
      if ("punchy_default".equals(optionId)) {
        PunchyTuningConfig.MixSlotPayload baseline = baselinePayloadForSlot(slot);
        if (payloadHasType(baseline, normalizedType)) {
          return true;
        }
      } else {
        PunchyTuningConfig.MixSlotPayload payload = slot.optionPayloads.get(optionId);
        if (payloadHasType(payload, normalizedType)) {
          return true;
        }
      }

      return false;
    } else {
      return false;
    }
  }

  private static boolean slotOptionHasTypeFallbackClip(PunchyTuningConfig.MixSlotDef slot, String optionId, String normalizedType) {
    if (slot != null && optionId != null && !optionId.isBlank() && normalizedType != null && !normalizedType.isBlank()) {
      List<String> aliases = MIX_TYPE_CLIP_ALIASES.get(normalizedType);
      if (aliases != null && !aliases.isEmpty()) {
        Set<String> names = slot.optionClipNames.get(optionId);
        if (names != null && !names.isEmpty()) {
          for (String alias : aliases) {
            if (alias != null && !alias.isBlank() && names.contains(alias.toLowerCase(Locale.ROOT))) {
              return true;
            }
          }

          return false;
        } else {
          return false;
        }
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private static String normalizeEntryType(String entryType) {
    return entryType != null && !entryType.isBlank() ? entryType.trim().toLowerCase(Locale.ROOT) : null;
  }

  private static boolean isGlobalHandType(String normalizedType) {
    return false;
  }

  private static String normalizeEntryTypeFamily(String entryType) {
    String normalized = normalizeEntryType(entryType);
    if (normalized != null && !normalized.isBlank()) {
      String compact = normalized.replace("_", "").replace("-", "").replace(" ", "");
      return !"mining".equals(compact) && !"miningv2".equals(compact) ? compact : "mining";
    } else {
      return null;
    }
  }

  private static boolean isSameEntryTypeFamily(String leftType, String rightType) {
    String leftFamily = normalizeEntryTypeFamily(leftType);
    String rightFamily = normalizeEntryTypeFamily(rightType);
    return leftFamily != null && leftFamily.equals(rightFamily);
  }

  private static void collectEntryTypes(Set<String> out, List<PunchyTuningConfig.CustomAnimationEntry> entries) {
    if (out != null && entries != null && !entries.isEmpty()) {
      for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
        String type = normalizeEntryType(entry == null ? null : entry.type);
        if (type != null) {
          out.add(type);
        }
      }
    }
  }

  private static boolean payloadHasType(PunchyTuningConfig.MixSlotPayload payload, String normalizedType) {
    return payload != null && normalizedType != null
      ? listHasType(payloadCustomAnimation(payload), normalizedType) || listHasType(payloadCustomItemAnimations(payload), normalizedType)
      : false;
  }

  private static boolean listHasType(List<PunchyTuningConfig.CustomAnimationEntry> entries, String normalizedType) {
    if (entries != null && !entries.isEmpty() && normalizedType != null) {
      for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
        if (isSameEntryTypeFamily(normalizedType, entry == null ? null : entry.type)) {
          return true;
        }
      }

      return false;
    } else {
      return false;
    }
  }

  private static List<PunchyTuningConfig.CustomAnimationEntry> composeCustomAnimationByType(
    PunchyTuningConfig.MixSlotDef slot,
    String selectedMain,
    List<PunchyTuningConfig.CustomAnimationEntry> base,
    Function<String, List<PunchyTuningConfig.CustomAnimationEntry>> entriesForOption
  ) {
    if (slot != null && entriesForOption != null) {
      List<PunchyTuningConfig.CustomAnimationEntry> safeBase = base == null ? List.of() : base;
      List<String> entryTypes = getMixPackSlotEntryTypes(slot.slotId);
      if (entryTypes.isEmpty()) {
        return safeBase.isEmpty() ? null : new ArrayList<>(safeBase);
      } else {
        LinkedHashMap<String, List<PunchyTuningConfig.CustomAnimationEntry>> overrides = new LinkedHashMap<>();

        for (String type : entryTypes) {
          String normalizedType = normalizeEntryType(type);
          if (normalizedType != null) {
            String selectedForType = resolveSelectedAnimationTypeOption(slot, normalizedType, selectedMain, safeBase, entriesForOption);
            if (selectedForType != null && !selectedForType.isBlank() && !selectedForType.equals(selectedMain)) {
              List<PunchyTuningConfig.CustomAnimationEntry> source = entriesForOption.apply(selectedForType);
              List<PunchyTuningConfig.CustomAnimationEntry> entriesForType = filterCustomAnimationByType(source, normalizedType);
              if (!entriesForType.isEmpty()) {
                overrides.put(normalizedType, entriesForType);
              }
            }
          }
        }

        return mergeCustomAnimationByType(safeBase, overrides);
      }
    } else {
      return null;
    }
  }

  private static PunchyTuningConfig.MixSlotPayload composePayloadByType(
    PunchyTuningConfig.MixSlotDef slot, String selectedMain, PunchyTuningConfig.MixSlotPayload payload
  ) {
    if (slot != null && payload != null) {
      PunchyTuningConfig.MixSlotPayload composed = mergeMixSlotPayload(null, payload);
      setPayloadCustomAnimation(composed, composeCustomAnimationByType(slot, selectedMain, payloadCustomAnimation(payload), optionId -> {
        PunchyTuningConfig.MixSlotPayload source = "punchy_default".equals(optionId) ? baselinePayloadForSlot(slot) : slot.optionPayloads.get(optionId);
        return payloadCustomAnimation(source);
      }));
      setPayloadCustomItemAnimations(composed, composeCustomAnimationByType(slot, selectedMain, payloadCustomItemAnimations(payload), optionId -> {
        PunchyTuningConfig.MixSlotPayload source = "punchy_default".equals(optionId) ? baselinePayloadForSlot(slot) : slot.optionPayloads.get(optionId);
        return payloadCustomItemAnimations(source);
      }));
      logTypeComposition(slot, selectedMain, payloadCustomAnimation(composed), payloadCustomItemAnimations(composed));
      return composed;
    } else {
      return payload;
    }
  }

  private static PunchyTuningConfig.MixSlotPayload composeMergedSpecificPayloadByType(
    PunchyTuningConfig.MixSlotDef hostSlot, String selectedMain, Identifier itemId, PunchyTuningConfig.MixSlotPayload payload
  ) {
    if (hostSlot != null && itemId != null && payload != null) {
      PunchyTuningConfig.MixSlotPayload composed = mergeMixSlotPayload(null, payload);
      setPayloadCustomAnimation(
        composed,
        composeCustomAnimationByType(
          hostSlot,
          selectedMain,
          payloadCustomAnimation(payload),
          optionId -> {
            Map<Identifier, PunchyTuningConfig.MixSlotPayload> optionPayloads = hostSlot.optionSpecificPayloads.get(optionId);
            PunchyTuningConfig.MixSlotPayload source = "punchy_default".equals(optionId)
              ? baselineSpecificPayloadForItem(itemId, hostSlot.kind)
              : (optionPayloads == null ? null : optionPayloads.get(itemId));
            return payloadCustomAnimation(source);
          }
        )
      );
      setPayloadCustomItemAnimations(
        composed,
        composeCustomAnimationByType(
          hostSlot,
          selectedMain,
          payloadCustomItemAnimations(payload),
          optionId -> {
            Map<Identifier, PunchyTuningConfig.MixSlotPayload> optionPayloads = hostSlot.optionSpecificPayloads.get(optionId);
            PunchyTuningConfig.MixSlotPayload source = "punchy_default".equals(optionId)
              ? baselineSpecificPayloadForItem(itemId, hostSlot.kind)
              : (optionPayloads == null ? null : optionPayloads.get(itemId));
            return payloadCustomItemAnimations(source);
          }
        )
      );
      logTypeComposition(hostSlot, selectedMain, payloadCustomAnimation(composed), payloadCustomItemAnimations(composed));
      return composed;
    } else {
      return payload;
    }
  }

  private static void logTypeComposition(
    PunchyTuningConfig.MixSlotDef slot,
    String selectedMain,
    List<PunchyTuningConfig.CustomAnimationEntry> customAnimation,
    List<PunchyTuningConfig.CustomAnimationEntry> customItemAnimations
  ) {
    if (slot != null) {
      for (String type : getMixPackSlotEntryTypes(slot.slotId)) {
        String normalizedType = normalizeEntryType(type);
        if (normalizedType != null) {
          String selectedType = resolveSelectedTypeOption(slot, normalizedType, selectedMain);
          if (selectedType != null && !selectedType.isBlank() && !selectedType.equals(selectedMain)) {
            int customAnimationCount = filterCustomAnimationByType(customAnimation, normalizedType).size();
            int var9 = filterCustomAnimationByType(customItemAnimations, normalizedType).size();
          }
        }
      }
    }
  }

  private static List<PunchyTuningConfig.CustomAnimationEntry> filterCustomAnimationByType(
    List<PunchyTuningConfig.CustomAnimationEntry> entries, String normalizedType
  ) {
    if (entries != null && !entries.isEmpty() && normalizedType != null) {
      List<PunchyTuningConfig.CustomAnimationEntry> result = new ArrayList<>();

      for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
        if (isSameEntryTypeFamily(normalizedType, entry == null ? null : entry.type)) {
          result.add(entry);
        }
      }

      return result;
    } else {
      return List.of();
    }
  }

  private static List<PunchyTuningConfig.CustomAnimationEntry> mergeCustomAnimationByType(
    List<PunchyTuningConfig.CustomAnimationEntry> base, Map<String, List<PunchyTuningConfig.CustomAnimationEntry>> overrides
  ) {
    List<PunchyTuningConfig.CustomAnimationEntry> safeBase = base == null ? List.of() : base;
    if (overrides != null && !overrides.isEmpty()) {
      List<PunchyTuningConfig.CustomAnimationEntry> result = new ArrayList<>();
      HashSet<String> appliedTypes = new HashSet<>();

      for (PunchyTuningConfig.CustomAnimationEntry entry : safeBase) {
        String type = normalizeEntryType(entry == null ? null : entry.type);
        if (type == null || !overrides.containsKey(type)) {
          result.add(entry);
        } else if (!appliedTypes.contains(type)) {
          List<PunchyTuningConfig.CustomAnimationEntry> replacement = overrides.get(type);
          if (replacement != null && !replacement.isEmpty()) {
            result.addAll(replacement);
          }

          appliedTypes.add(type);
        }
      }

      for (Entry<String, List<PunchyTuningConfig.CustomAnimationEntry>> override : overrides.entrySet()) {
        if (override != null && override.getKey() != null && !appliedTypes.contains(override.getKey())) {
          List<PunchyTuningConfig.CustomAnimationEntry> replacement = override.getValue();
          if (replacement != null && !replacement.isEmpty()) {
            result.addAll(replacement);
          }
        }
      }

      return result.isEmpty() ? null : result;
    } else {
      return safeBase.isEmpty() ? null : new ArrayList<>(safeBase);
    }
  }

  private static String customAnimationMergeKey(PunchyTuningConfig.CustomAnimationEntry entry) {
    String familyType = normalizeEntryTypeFamily(entry == null ? null : entry.type);
    return familyType != null ? familyType : "__untyped__";
  }

  private static List<PunchyTuningConfig.CustomAnimationEntry> mergeCustomAnimationEntryLists(
    List<PunchyTuningConfig.CustomAnimationEntry> base, List<PunchyTuningConfig.CustomAnimationEntry> overlay
  ) {
    List<PunchyTuningConfig.CustomAnimationEntry> safeBase = base == null ? List.of() : base;
    if (overlay != null && !overlay.isEmpty()) {
      LinkedHashMap<String, List<PunchyTuningConfig.CustomAnimationEntry>> overlayGroups = new LinkedHashMap<>();

      for (PunchyTuningConfig.CustomAnimationEntry entry : overlay) {
        String key = customAnimationMergeKey(entry);
        overlayGroups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(entry);
      }

      List<PunchyTuningConfig.CustomAnimationEntry> result = new ArrayList<>();
      HashSet<String> applied = new HashSet<>();

      for (PunchyTuningConfig.CustomAnimationEntry entry : safeBase) {
        String key = customAnimationMergeKey(entry);
        if (overlayGroups.containsKey(key)) {
          if (applied.add(key)) {
            result.addAll(overlayGroups.get(key));
          }
        } else {
          result.add(entry);
        }
      }

      for (Entry<String, List<PunchyTuningConfig.CustomAnimationEntry>> entryx : overlayGroups.entrySet()) {
        if (entryx != null && entryx.getKey() != null && applied.add(entryx.getKey())) {
          result.addAll(entryx.getValue());
        }
      }

      return result.isEmpty() ? null : result;
    } else {
      return safeBase.isEmpty() ? null : new ArrayList<>(safeBase);
    }
  }

  private static List<PunchyTuningConfig.CustomAnimationEntry> mergeCustomAnimationEntryListsPreferBase(
    List<PunchyTuningConfig.CustomAnimationEntry> base, List<PunchyTuningConfig.CustomAnimationEntry> overlay
  ) {
    List<PunchyTuningConfig.CustomAnimationEntry> safeBase = base == null ? List.of() : base;
    if (overlay != null && !overlay.isEmpty()) {
      if (safeBase.isEmpty()) {
        return new ArrayList<>(overlay);
      } else {
        LinkedHashSet<String> existing = new LinkedHashSet<>();

        for (PunchyTuningConfig.CustomAnimationEntry entry : safeBase) {
          existing.add(customAnimationMergeKey(entry));
        }

        List<PunchyTuningConfig.CustomAnimationEntry> result = new ArrayList<>(safeBase);

        for (PunchyTuningConfig.CustomAnimationEntry entry : overlay) {
          if (entry != null) {
            String key = customAnimationMergeKey(entry);
            if (!existing.contains(key)) {
              result.add(entry);
              existing.add(key);
            }
          }
        }

        return result.isEmpty() ? null : result;
      }
    } else {
      return safeBase.isEmpty() ? null : new ArrayList<>(safeBase);
    }
  }

  private static boolean isSpecificSlotForced(PunchyTuningConfig.MixSlotDef slot) {
    return slot != null && slot.type == PunchyTuningConfig.MixSlotType.SPECIFIC ? PunchyConfig.isMixSpecificForceOverride(slot.slotId) : false;
  }

  private static boolean shouldAutoUseSpecificSlot(PunchyTuningConfig.MixSlotDef slot) {
    return slot != null
      && slot.type == PunchyTuningConfig.MixSlotType.SPECIFIC
      && !isSpecificSlotForced(slot)
      && slot.optionOrder.size() == 1
      && slot.resourceOrderOption != null
      && slot.optionOrder.contains(slot.resourceOrderOption);
  }

  private static String resolveInheritedKindOption(PunchyTuningConfig.MixSlotDef slot) {
    if (slot == null) {
      return null;
    } else {
      VanillaFirstPersonItemLayer.ToolKind kind = slot.kind;
      if (kind == null && slot.itemId != null) {
        kind = resolveKindForItem(slot.itemId);
      }

      if (kind == null) {
        return null;
      } else {
        String kindSlotId = "kind:" + kind.name().toLowerCase(Locale.ROOT);
        PunchyTuningConfig.MixSlotDef kindSlot = MIX_CATALOG.slots.get(kindSlotId);
        return kindSlot == null ? "punchy_default" : resolveSelectedOption(kindSlot);
      }
    }
  }

  private static void applyMixSelections() {
    if (MIX_CATALOG != null && !MIX_CATALOG.slots.isEmpty()) {
      for (PunchyTuningConfig.MixSlotDef slot : MIX_CATALOG.slots.values()) {
        if (slot != null && slot.type == PunchyTuningConfig.MixSlotType.KIND && !slot.mergedSpecificItems.isEmpty()) {
          for (Identifier itemId : slot.mergedSpecificItems) {
            if (itemId != null) {
              clearSpecificMixState(itemId);
            }
          }
        }
      }

      for (PunchyTuningConfig.MixSlotDef slotx : MIX_CATALOG.slots.values()) {
        if (slotx != null
          && slotx.type == PunchyTuningConfig.MixSlotType.SPECIFIC
          && slotx.itemId != null
          && !isSpecificSlotForced(slotx)
          && !shouldAutoUseSpecificSlot(slotx)) {
          clearSpecificMixState(slotx.itemId);
        }
      }

      for (PunchyTuningConfig.MixSlotDef slotxx : MIX_CATALOG.slots.values()) {
        if (slotxx != null && slotxx.type == PunchyTuningConfig.MixSlotType.KIND) {
          String selected = resolveSelectedOption(slotxx);
          PunchyTuningConfig.MixSlotPayload payload = resolveSelectedPayload(slotxx, selected);
          PunchyTuningConfig.MixSlotPayload composedPayload = composePayloadByType(slotxx, selected, payload);
          applyMixSlotPayload(slotxx, composedPayload);
          if (!slotxx.mergedSpecificItems.isEmpty()) {
            for (Identifier itemIdx : slotxx.mergedSpecificItems) {
              if (itemIdx != null) {
                PunchyTuningConfig.MixSlotPayload specificPayload = resolveSelectedSpecificPayload(slotxx, selected, itemIdx, slotxx.kind);
                specificPayload = composeMergedSpecificPayloadByType(slotxx, selected, itemIdx, specificPayload);
                applySpecificPayload(itemIdx, slotxx.kind, specificPayload);
              }
            }
          }
        }
      }

      for (PunchyTuningConfig.MixSlotDef slotxxx : MIX_CATALOG.slots.values()) {
        if (slotxxx != null && slotxxx.type == PunchyTuningConfig.MixSlotType.SPECIFIC && (isSpecificSlotForced(slotxxx) || shouldAutoUseSpecificSlot(slotxxx))
          )
         {
          String selected = resolveSelectedOption(slotxxx);
          PunchyTuningConfig.MixSlotPayload payload = resolveSelectedPayload(slotxxx, selected);
          payload = composePayloadByType(slotxxx, selected, payload);
          applyMixSlotPayload(slotxxx, payload);
        }
      }

      writeMergedAnimationSelectionSnapshot();
    } else {
      writeMergedAnimationSelectionSnapshot();
    }
  }

  private static void writeMergedAnimationSelectionSnapshot() {
    try {
      Path outputDir = getConfigDirectory().resolve("punchy");
      Files.createDirectories(outputDir);
      Path output = outputDir.resolve("merged_animation_selection.json");
      JsonObject root = new JsonObject();
      JsonArray selectedAnimations = new JsonArray();
      root.add("selected_animations", selectedAnimations);
      Map<String, Set<String>> exportedItemTypesByKindSlot = new LinkedHashMap<>();
      if (MIX_CATALOG != null && MIX_CATALOG.slots != null && !MIX_CATALOG.slots.isEmpty()) {
        for (PunchyTuningConfig.MixSlotDef slot : MIX_CATALOG.slots.values()) {
          if (slot != null && slot.type == PunchyTuningConfig.MixSlotType.KIND && slot.kind != null) {
            JsonObject animations = collectSelectedAnimationTypesForSlot(slot, null);
            if (animations.size() != 0) {
              JsonObject entry = new JsonObject();
              entry.addProperty("kind", "item");
              entry.addProperty("definition", slot.kind.name());
              entry.add("animations", animations);
              selectedAnimations.add(entry);
              Set<String> keys = new LinkedHashSet<>();

              for (Entry<String, JsonElement> animationEntry : animations.entrySet()) {
                if (animationEntry != null && animationEntry.getKey() != null) {
                  String normalized = normalizeEntryType(animationEntry.getKey());
                  if (normalized != null && !normalized.isBlank()) {
                    keys.add(normalized);
                  }
                }
              }

              exportedItemTypesByKindSlot.put(slot.slotId, keys);
            }
          }
        }

        for (PunchyTuningConfig.MixSlotDef slotx : MIX_CATALOG.slots.values()) {
          if (slotx != null && slotx.type == PunchyTuningConfig.MixSlotType.SPECIFIC && slotx.itemId != null) {
            JsonObject animations = collectSelectedAnimationTypesForSlot(slotx, null);
            if (animations.size() != 0) {
              JsonObject entry = new JsonObject();
              entry.addProperty("kind", "itemSpecific");
              entry.addProperty("definition", slotx.itemId.toString());
              entry.add("animations", animations);
              selectedAnimations.add(entry);
            }
          }
        }
      }

      try (FileWriter writer = new FileWriter(output.toFile())) {
        GSON.toJson(root, writer);
      }
    } catch (Exception var15) {
    }
  }

  private static void reapplyActiveProfileSpecificTransforms(PunchyTuningConfig.Data activeProfileData) {
    if (activeProfileData != null && activeProfileData.itemSpecific != null && !activeProfileData.itemSpecific.isEmpty()) {
      PunchyTuningConfig.Data overrides = new PunchyTuningConfig.Data();
      overrides.itemSpecific = new HashMap<>();

      for (Entry<String, PunchyTuningConfig.SpecificEntry> entry : activeProfileData.itemSpecific.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          PunchyTuningConfig.SpecificEntry src = entry.getValue();
          boolean hasTransforms = hasSideSetData(src.transforms);
          boolean hasArmTransforms = hasSideSetData(src.armTransforms);
          boolean hasPhysics = src.physics != null && !src.physics.isJsonNull();
          boolean hasMetadata = src.disableSprintLateralTilt != null
            || src.keepArmTuning != null
            || src.keepTriggerArmTuning != null
            || src.keepArmTuningL != null
            || src.keepArmTuningR != null;
          if (hasTransforms || hasArmTransforms || hasPhysics || hasMetadata) {
            PunchyTuningConfig.SpecificEntry copy = new PunchyTuningConfig.SpecificEntry();
            copy.kind = src.kind;
            copy.armKind = src.armKind;
            copy.customModelData = src.customModelData;
            copy.renamed = src.renamed;
            copy.model = src.model;
            copy.transforms = copySideSet(src.transforms);
            copy.armTransforms = copySideSet(src.armTransforms);
            copy.physics = copyJson(src.physics);
            copy.disableSprintLateralTilt = src.disableSprintLateralTilt;
            copy.keepArmTuning = src.keepArmTuning;
            copy.keepTriggerArmTuning = src.keepTriggerArmTuning;
            copy.keepArmTuningL = src.keepArmTuningL;
            copy.keepArmTuningR = src.keepArmTuningR;
            overrides.itemSpecific.put(entry.getKey(), copy);
          }
        }
      }

      if (!overrides.itemSpecific.isEmpty()) {
        try {
          applyData(overrides, false);
        } catch (Exception var10) {
        }
      }
    }
  }

  private static JsonObject collectSelectedAnimationTypesForSlot(PunchyTuningConfig.MixSlotDef slot, Set<String> suppressedTypes) {
    JsonObject animations = new JsonObject();
    if (slot != null && slot.slotId != null && !slot.slotId.isBlank()) {
      List<String> types = getMixPackSlotEntryTypes(slot.slotId);
      if (types != null && !types.isEmpty()) {
        for (String type : types) {
          String outputType = type == null ? null : type.trim();
          if (outputType != null && !outputType.isBlank()) {
            String normalizedType = normalizeEntryType(type);
            if (normalizedType != null && !normalizedType.isBlank() && (suppressedTypes == null || !suppressedTypes.contains(normalizedType))) {
              String selectedPack = getMixPackSelectedEntryTypeOption(slot.slotId, normalizedType);
              if (selectedPack != null
                && !selectedPack.isBlank()
                && (isGlobalHandType(normalizedType) || optionDefinesTypeExactly(slot, selectedPack, normalizedType))) {
                animations.addProperty(outputType, selectedPack);
              }
            }
          }
        }

        return animations;
      } else {
        return animations;
      }
    } else {
      return animations;
    }
  }

  private static boolean optionDefinesTypeExactly(PunchyTuningConfig.MixSlotDef slot, String optionId, String normalizedType) {
    if (slot != null && optionId != null && !optionId.isBlank() && normalizedType != null && !normalizedType.isBlank()) {
      PunchyTuningConfig.MixSlotPayload payload = "punchy_default".equals(optionId) ? baselinePayloadForSlot(slot) : slot.optionPayloads.get(optionId);
      return payload == null
        ? false
        : listHasExactType(payloadCustomAnimation(payload), normalizedType) || listHasExactType(payloadCustomItemAnimations(payload), normalizedType);
    } else {
      return false;
    }
  }

  private static boolean listHasExactType(List<PunchyTuningConfig.CustomAnimationEntry> entries, String normalizedType) {
    if (entries != null && !entries.isEmpty() && normalizedType != null && !normalizedType.isBlank()) {
      for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
        if (normalizedType.equals(normalizeEntryType(entry == null ? null : entry.type))) {
          return true;
        }
      }

      return false;
    } else {
      return false;
    }
  }

  private static String summarizeEntryByType(List<PunchyTuningConfig.CustomAnimationEntry> entries, String type) {
    if (entries != null && !entries.isEmpty()) {
      String normalizedType = normalizeEntryType(type);

      for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
        if (entry != null && Objects.equals(normalizedType, normalizeEntryType(entry.type))) {
          StringBuilder builder = new StringBuilder();
          builder.append("type=").append(entry.type);
          if (entry.name != null) {
            builder.append(",name=").append(entry.name);
          }

          if (entry.start != null) {
            builder.append(",start=").append(entry.start);
          }

          if (entry.looping != null) {
            builder.append(",looping=").append(entry.looping);
          }

          if (entry.end != null) {
            builder.append(",end=").append(entry.end);
          }

          if (entry.var_1 != null) {
            builder.append(",var_1=").append(entry.var_1);
          }

          if (entry.mix_pack_option != null) {
            builder.append(",mix=").append(entry.mix_pack_option);
          }

          return builder.toString();
        }
      }

      return "missing";
    } else {
      return "none";
    }
  }

  private static List<PunchyTuningConfig.BetterCombatEntry> extractDefaultBetterCombatFromDefaultAnimations(
    List<PunchyTuningConfig.CustomAnimationEntry> entries
  ) {
    if (entries != null && !entries.isEmpty()) {
      List<PunchyTuningConfig.BetterCombatEntry> out = new ArrayList<>();

      for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
        if (entry != null && entry.betterCombat != null && !entry.betterCombat.isEmpty()) {
          for (PunchyTuningConfig.BetterCombatEntry nested : entry.betterCombat) {
            if (nested != null
              && isMeleeComboType(nested.type)
              && !allBlank(nested.attack_1, nested.attack_2, nested.attack_3, nested.attack_4, nested.attack_5, nested.attack_6)) {
              out.add(nested);
            }
          }
        }

        if (isMeleeComboType(entry == null ? null : entry.type)) {
          PunchyTuningConfig.BetterCombatEntry combo = toBetterCombatEntry(entry);
          if (combo != null) {
            out.add(combo);
          }
        }
      }

      return out.isEmpty() ? null : out;
    } else {
      return null;
    }
  }

  private static List<PunchyTuningConfig.CustomAnimationEntry> stripBetterCombatFromDefaultAnimations(List<PunchyTuningConfig.CustomAnimationEntry> entries) {
    if (entries != null && !entries.isEmpty()) {
      List<PunchyTuningConfig.CustomAnimationEntry> filtered = new ArrayList<>();

      for (PunchyTuningConfig.CustomAnimationEntry entry : entries) {
        if ((entry == null || entry.betterCombat == null || entry.betterCombat.isEmpty()) && !isMeleeComboType(entry == null ? null : entry.type)) {
          filtered.add(entry);
        }
      }

      return filtered.isEmpty() ? null : filtered;
    } else {
      return null;
    }
  }

  private static boolean isMeleeComboType(String type) {
    if (type == null) {
      return false;
    } else {
      String normalized = type.trim().toLowerCase(Locale.ROOT).replace("_", "").replace("-", "").replace(" ", "");
      return "meleecombo".equals(normalized);
    }
  }

  private static PunchyTuningConfig.BetterCombatEntry toBetterCombatEntry(PunchyTuningConfig.CustomAnimationEntry entry) {
    if (entry == null) {
      return null;
    } else {
      PunchyTuningConfig.BetterCombatEntry out = new PunchyTuningConfig.BetterCombatEntry();
      out.type = "melee_combo";
      out.attack_1 = firstNonBlank(entry.attack_1, entry.var_1);
      out.attack_2 = firstNonBlank(entry.attack_2, entry.var_2);
      out.attack_3 = firstNonBlank(entry.attack_3, entry.var_3);
      out.attack_4 = firstNonBlank(entry.attack_4, null);
      out.attack_5 = firstNonBlank(entry.attack_5, null);
      out.attack_6 = firstNonBlank(entry.attack_6, null);
      return allBlank(out.attack_1, out.attack_2, out.attack_3, out.attack_4, out.attack_5, out.attack_6) ? null : out;
    }
  }

  private static String firstNonBlank(String primary, String fallback) {
    if (primary != null && !primary.isBlank()) {
      return primary;
    } else {
      return fallback != null && !fallback.isBlank() ? fallback : null;
    }
  }

  private static boolean allBlank(String... values) {
    if (values != null && values.length != 0) {
      for (String value : values) {
        if (value != null && !value.isBlank()) {
          return false;
        }
      }

      return true;
    } else {
      return true;
    }
  }

  private static String summarizeGroupTypeEntry(PunchyTuningConfig.Data data, VanillaFirstPersonItemLayer.ToolKind kind, String type) {
    if (data != null && kind != null && type != null && data.item != null) {
      PunchyTuningConfig.GroupEntry group = data.item.get(kind.name());
      if (group == null) {
        return "group-missing";
      } else {
        String fromAnim = summarizeEntryByType(group.customAnimation, type);
        String fromItemAnim = summarizeEntryByType(group.customItemAnimations, type);
        return "anim={" + fromAnim + "} itemAnim={" + fromItemAnim + "}";
      }
    } else {
      return "none";
    }
  }

  private static PunchyTuningConfig.MixSlotPayload resolveSelectedPayload(PunchyTuningConfig.MixSlotDef slot, String selected) {
    if (slot != null && selected != null && !selected.isBlank() && !"punchy_default".equals(selected)) {
      int selectedIndex = new ArrayList<>(slot.optionOrder).indexOf(selected);
      if (selectedIndex < 0) {
        PunchyTuningConfig.MixSlotPayload baseline = baselinePayloadForSlot(slot);
        return baseline == null ? null : mergeMixSlotPayload(null, baseline);
      } else {
        PunchyTuningConfig.MixSlotPayload merged = mergeMixSlotPayload(null, baselinePayloadForSlot(slot));
        List<String> orderedOptions = new ArrayList<>(slot.optionOrder);

        for (int index = orderedOptions.size() - 1; index >= selectedIndex; index--) {
          String optionId = orderedOptions.get(index);
          PunchyTuningConfig.MixSlotPayload optionPayload = slot.optionPayloads.get(optionId);
          merged = mergeMixSlotPayload(merged, optionPayload);
        }

        return merged;
      }
    } else {
      return baselinePayloadForSlot(slot);
    }
  }

  private static PunchyTuningConfig.MixSlotPayload resolveSelectedSpecificPayload(
    PunchyTuningConfig.MixSlotDef slot, String selected, Identifier itemId, VanillaFirstPersonItemLayer.ToolKind fallbackKind
  ) {
    if (slot != null && itemId != null) {
      PunchyTuningConfig.MixSlotPayload merged = mergeMixSlotPayload(null, baselineSpecificPayloadForItem(itemId, fallbackKind));
      if (selected != null && !selected.isBlank() && !"punchy_default".equals(selected)) {
        List<String> orderedOptions = new ArrayList<>(slot.optionOrder);
        int selectedIndex = orderedOptions.indexOf(selected);
        if (selectedIndex < 0) {
          return merged;
        } else {
          for (int index = orderedOptions.size() - 1; index >= selectedIndex; index--) {
            String optionId = orderedOptions.get(index);
            Map<Identifier, PunchyTuningConfig.MixSlotPayload> optionPayloads = slot.optionSpecificPayloads.get(optionId);
            PunchyTuningConfig.MixSlotPayload optionPayload = optionPayloads == null ? null : optionPayloads.get(itemId);
            merged = mergeMixSlotPayload(merged, optionPayload);
          }

          return merged;
        }
      } else {
        return merged;
      }
    } else {
      return null;
    }
  }

  private static PunchyTuningConfig.MixSlotPayload baselineSpecificPayloadForItem(Identifier itemId, VanillaFirstPersonItemLayer.ToolKind fallbackKind) {
    if (itemId != null && DEFAULTS_RESOURCE_STATE != null && DEFAULTS_RESOURCE_STATE.itemSpecific != null && !DEFAULTS_RESOURCE_STATE.itemSpecific.isEmpty()) {
      PunchyTuningConfig.SpecificEntry entry = DEFAULTS_RESOURCE_STATE.itemSpecific.get(itemId.toString());
      if (entry == null) {
        for (Entry<String, PunchyTuningConfig.SpecificEntry> candidate : DEFAULTS_RESOURCE_STATE.itemSpecific.entrySet()) {
          if (candidate != null && candidate.getKey() != null && candidate.getValue() != null && specificKeyTargetsItem(candidate.getKey(), itemId)) {
            entry = candidate.getValue();
            break;
          }
        }
      }

      if (entry == null) {
        return null;
      } else {
        VanillaFirstPersonItemLayer.ToolKind kind = parseToolKind(entry.kind);
        if (kind == null) {
          kind = fallbackKind != null ? fallbackKind : resolveKindForItem(itemId);
        }

        return payloadFromSpecific(entry, kind, "punchy_default");
      }
    } else {
      return null;
    }
  }

  private static void applySpecificPayload(Identifier itemId, VanillaFirstPersonItemLayer.ToolKind fallbackKind, PunchyTuningConfig.MixSlotPayload payload) {
    if (itemId != null) {
      clearSpecificMixState(itemId);
      if (payload != null) {
        PunchyTuningConfig.SpecificEntry entry = payload.specificEntry != null ? copySpecificEntry(payload.specificEntry) : null;
        if (entry != null) {
          if ((entry.kind == null || entry.kind.isBlank()) && fallbackKind != null) {
            entry.kind = fallbackKind.name();
          }

          PunchyTuningConfig.Data temp = new PunchyTuningConfig.Data();
          temp.itemSpecific.put(itemId.toString(), entry);
          applyData(temp, false);
        }
      }
    }
  }

  private static PunchyTuningConfig.MixSlotPayload baselinePayloadForSlot(PunchyTuningConfig.MixSlotDef slot) {
    if (slot == null || DEFAULTS_RESOURCE_STATE == null) {
      return null;
    } else if (slot.type == PunchyTuningConfig.MixSlotType.KIND) {
      if (slot.kind == VanillaFirstPersonItemLayer.ToolKind.EMPTY_HAND && DEFAULTS_RESOURCE_STATE.emptyHand != null) {
        return payloadFromEmptyHand(DEFAULTS_RESOURCE_STATE.emptyHand, VanillaFirstPersonItemLayer.ToolKind.EMPTY_HAND, "punchy_default");
      } else if (DEFAULTS_RESOURCE_STATE.item != null && slot.kind != null) {
        PunchyTuningConfig.GroupEntry entry = DEFAULTS_RESOURCE_STATE.item.get(slot.kind.name());
        return entry == null ? null : payloadFromGroup(entry, slot.kind, "punchy_default");
      } else {
        return null;
      }
    } else if (slot.type == PunchyTuningConfig.MixSlotType.SPECIFIC && slot.itemId != null && DEFAULTS_RESOURCE_STATE.itemSpecific != null) {
      PunchyTuningConfig.SpecificEntry entry = DEFAULTS_RESOURCE_STATE.itemSpecific.get(slot.itemId.toString());
      if (entry == null) {
        for (Entry<String, PunchyTuningConfig.SpecificEntry> base : DEFAULTS_RESOURCE_STATE.itemSpecific.entrySet()) {
          if (base != null && base.getKey() != null && base.getValue() != null && specificKeyTargetsItem(base.getKey(), slot.itemId)) {
            entry = base.getValue();
            break;
          }
        }
      }

      if (entry == null) {
        return null;
      } else {
        VanillaFirstPersonItemLayer.ToolKind kind = parseToolKind(entry.kind);
        if (kind == null) {
          kind = slot.kind != null ? slot.kind : resolveKindForItem(slot.itemId);
        }

        return payloadFromSpecific(entry, kind, "punchy_default");
      }
    } else {
      return null;
    }
  }

  private static void applyMixSlotPayload(PunchyTuningConfig.MixSlotDef slot, PunchyTuningConfig.MixSlotPayload payload) {
    if (slot != null) {
      if (slot.type == PunchyTuningConfig.MixSlotType.KIND) {
        if (slot.kind != null) {
          resetKindMixState(slot.kind);
          if (payload != null) {
            PunchyTuningConfig.Data temp = new PunchyTuningConfig.Data();
            if (slot.kind == VanillaFirstPersonItemLayer.ToolKind.EMPTY_HAND) {
              PunchyTuningConfig.EmptyHandEntry emptyPayload = payload.emptyHandEntry != null
                ? copyEmptyHandEntry(payload.emptyHandEntry)
                : emptyHandEntryFromGroup(payload.groupEntry);
              if (emptyPayload == null) {
                return;
              }

              temp.emptyHand = emptyPayload;
            } else {
              if (payload.groupEntry == null) {
                return;
              }

              temp.item.put(slot.kind.name(), copyGroupEntry(payload.groupEntry));
            }

            applyData(temp, false);
          }
        }
      } else {
        if (slot.type == PunchyTuningConfig.MixSlotType.SPECIFIC) {
          if (slot.itemId == null) {
            return;
          }

          clearSpecificMixState(slot.itemId);
          if (payload == null) {
            return;
          }

          PunchyTuningConfig.SpecificEntry entry = payload.specificEntry != null ? copySpecificEntry(payload.specificEntry) : null;
          if (entry == null) {
            return;
          }

          if ((entry.kind == null || entry.kind.isBlank()) && slot.kind != null) {
            entry.kind = slot.kind.name();
          }

          PunchyTuningConfig.Data temp = new PunchyTuningConfig.Data();
          temp.itemSpecific.put(slot.itemId.toString(), entry);
          applyData(temp, false);
        }
      }
    }
  }

  private static PunchyTuningConfig.EmptyHandEntry emptyHandEntryFromGroup(PunchyTuningConfig.GroupEntry group) {
    if (group == null) {
      return null;
    } else {
      try {
        return (PunchyTuningConfig.EmptyHandEntry)GSON.fromJson(GSON.toJsonTree(group), PunchyTuningConfig.EmptyHandEntry.class);
      } catch (Exception var2) {
        return null;
      }
    }
  }

  private static void clearSpecificMixState(Identifier itemId) {
    if (itemId != null) {
      ToolTuning.clearSpecificOverride(itemId);
    }
  }

  private static void resetKindMixState(VanillaFirstPersonItemLayer.ToolKind kind) {
    if (kind != null) {
      ToolTuning.setGroupAnimation(kind, null);
      ToolTuning.setGroupItemAnimation(kind, null);
    }
  }

  private static void collectCompatProfiles(ResourceManager manager, String searchPath, String namespace, String prefix, Set<String> result) {
    Map<Identifier, Resource> found = manager.findResources(
      searchPath, loc -> loc.getNamespace().equals(namespace) && loc.getPath().startsWith(prefix) && loc.getPath().endsWith(".json")
    );

    for (Identifier id : found.keySet()) {
      String path = id.getPath();
      String file = path.substring(prefix.length());
      if (file.endsWith(".json")) {
        file = file.substring(0, file.length() - 5);
      }

      if (!file.isBlank()) {
        result.add(file.toLowerCase(Locale.ROOT));
      }
    }
  }

  private static PunchyTuningConfig.SideSet resolveGlobalArm(PunchyTuningConfig.Data data) {
    return data == null ? null : data.globalArm;
  }

  private static PunchyTuningConfig.SideSet resolveGlobalItem(PunchyTuningConfig.Data data) {
    return data == null ? null : data.globalItem;
  }

  private static PunchyTuningConfig.Data loadCompatProfile(ResourceManager resourceManager, String profile) {
    String normalized = profile.endsWith(".json") ? profile.substring(0, profile.length() - 5) : profile;
    PunchyTuningConfig.Data merged = null;
    Path compatDir = getCompatDirectory();

    try {
      Files.createDirectories(compatDir);
    } catch (Exception var12) {
    }

    Path filePath = compatDir.resolve(normalized + ".json");
    if (Files.exists(filePath)) {
      try (FileReader reader = new FileReader(filePath.toFile())) {
        PunchyTuningConfig.Data local = (PunchyTuningConfig.Data)GSON.fromJson(reader, PunchyTuningConfig.Data.class);
        merged = mergeData(merged, local);
      } catch (Exception var11) {
      }
    }

    return finalizeCompatData(normalized, merged);
  }

  private static PunchyTuningConfig.Data loadCompatProfileFromResource(ResourceManager resourceManager, String namespace, String path, String profile) {
    return null;
  }

  private static List<Resource> tryGetResourceStack(ResourceManager resourceManager, Identifier id) {
    if (resourceManager != null && id != null) {
      try {
        List<Resource> stack = resourceManager.getAllResources(id);
        return stack != null && !stack.isEmpty() ? new ArrayList<>(stack) : null;
      } catch (Exception var3) {
        return null;
      }
    } else {
      return null;
    }
  }

  private static Map<Identifier, List<Resource>> tryListResourceStacks(ResourceManager resourceManager, String searchPath) {
    if (resourceManager != null && searchPath != null && !searchPath.isBlank()) {
      try {
        Map<Identifier, List<Resource>> value = resourceManager.findAllResources(searchPath, loc -> true);
        if (value != null && !value.isEmpty()) {
          Map<Identifier, List<Resource>> result = new LinkedHashMap<>();

          for (Entry<Identifier, List<Resource>> entry : value.entrySet()) {
            Identifier id = entry.getKey();
            List<Resource> list = entry.getValue();
            if (id != null && list != null && !list.isEmpty()) {
              result.put(id, new ArrayList<>(list));
            }
          }

          return result.isEmpty() ? null : result;
        } else {
          return null;
        }
      } catch (Exception var8) {
        return null;
      }
    } else {
      return null;
    }
  }

  private static PunchyTuningConfig.Data readCompatResource(Resource resource) {
    if (resource == null) {
      return null;
    } else {
      try {
        PunchyTuningConfig.Data var3;
        try (
          InputStream stream = resource.getInputStream();
          InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8);
        ) {
          var3 = (PunchyTuningConfig.Data)GSON.fromJson(reader, PunchyTuningConfig.Data.class);
        }

        return var3;
      } catch (Exception var9) {
        return null;
      }
    }
  }

  private static PunchyTuningConfig.Data copyData(PunchyTuningConfig.Data input) {
    return input == null ? null : (PunchyTuningConfig.Data)GSON.fromJson(GSON.toJsonTree(input), PunchyTuningConfig.Data.class);
  }

  private static PunchyTuningConfig.GroupEntry copyGroupEntry(PunchyTuningConfig.GroupEntry input) {
    return input == null ? null : (PunchyTuningConfig.GroupEntry)GSON.fromJson(GSON.toJsonTree(input), PunchyTuningConfig.GroupEntry.class);
  }

  private static PunchyTuningConfig.EmptyHandEntry copyEmptyHandEntry(PunchyTuningConfig.EmptyHandEntry input) {
    return input == null ? null : (PunchyTuningConfig.EmptyHandEntry)GSON.fromJson(GSON.toJsonTree(input), PunchyTuningConfig.EmptyHandEntry.class);
  }

  private static PunchyTuningConfig.SpecificEntry copySpecificEntry(PunchyTuningConfig.SpecificEntry input) {
    return input == null ? null : (PunchyTuningConfig.SpecificEntry)GSON.fromJson(GSON.toJsonTree(input), PunchyTuningConfig.SpecificEntry.class);
  }

  private static PunchyTuningConfig.Data mergeDataPreferBase(PunchyTuningConfig.Data base, PunchyTuningConfig.Data overlay) {
    if (overlay == null) {
      return base;
    } else if (base == null) {
      return overlay;
    } else {
      base.globalItem = mergeSideSetPreferBase(base.globalItem, overlay.globalItem);
      base.globalArm = mergeSideSetPreferBase(base.globalArm, overlay.globalArm);
      base.default_animations = mergeCustomAnimationEntryListsPreferBase(base.default_animations, overlay.default_animations);
      base.emptyHand = mergeEmptyHandPreferBase(base.emptyHand, overlay.emptyHand);
      base.item = mergeGroupEntryMapPreferBase(base.item, overlay.item);
      base.armMesh = mergeSideSetMapPreferBase(base.armMesh, overlay.armMesh);
      base.chestProxy = mergePoseMapPreferBase(base.chestProxy, overlay.chestProxy);
      base.fluidProxy = mergePoseMapPreferBase(base.fluidProxy, overlay.fluidProxy);
      base.enchantParticleProxy = mergePoseMapPreferBase(base.enchantParticleProxy, overlay.enchantParticleProxy);
      base.paddleProxy = mergePoseMapPreferBase(base.paddleProxy, overlay.paddleProxy);
      base.fishingLineProxy = mergePoseMapPreferBase(base.fishingLineProxy, overlay.fishingLineProxy);
      base.itemSpecific = mergeSpecificMapPreferBase(base, base.itemSpecific, overlay.itemSpecific);
      base.customGroups = mergeCustomGroupsPreferBase(base.customGroups, overlay.customGroups);
      return base;
    }
  }

  private static PunchyTuningConfig.SideSet mergeSideSetPreferBase(PunchyTuningConfig.SideSet base, PunchyTuningConfig.SideSet overlay) {
    if (overlay != null && (overlay.right != null || overlay.left != null)) {
      if (base == null) {
        base = new PunchyTuningConfig.SideSet();
      }

      if (base.right == null && overlay.right != null) {
        base.right = overlay.right;
      }

      if (base.left == null && overlay.left != null) {
        base.left = overlay.left;
      }

      return base;
    } else {
      return base;
    }
  }

  private static PunchyTuningConfig.EmptyHandEntry mergeEmptyHandPreferBase(PunchyTuningConfig.EmptyHandEntry base, PunchyTuningConfig.EmptyHandEntry overlay) {
    if (overlay == null) {
      return base;
    } else {
      if (base == null) {
        base = new PunchyTuningConfig.EmptyHandEntry();
      }

      base.transforms = mergeSideSetPreferBase(base.transforms, overlay.transforms);
      if ((base.physics == null || base.physics.isJsonNull()) && overlay.physics != null && !overlay.physics.isJsonNull()) {
        base.physics = overlay.physics;
      }

      if (base.disableSprintLateralTilt == null) {
        base.disableSprintLateralTilt = overlay.disableSprintLateralTilt;
      }

      if (base.keepArmTuning == null) {
        base.keepArmTuning = overlay.keepArmTuning;
      }

      if (base.keepTriggerArmTuning == null) {
        base.keepTriggerArmTuning = overlay.keepTriggerArmTuning;
      }

      if (base.keepArmTuningL == null) {
        base.keepArmTuningL = overlay.keepArmTuningL;
      }

      if (base.keepArmTuningR == null) {
        base.keepArmTuningR = overlay.keepArmTuningR;
      }

      base.armTransforms = mergeSideSetPreferBase(base.armTransforms, overlay.armTransforms);
      base.customAnimation = mergeCustomAnimationEntryListsPreferBase(base.customAnimation, overlay.customAnimation);
      base.customItemAnimations = mergeCustomAnimationEntryListsPreferBase(base.customItemAnimations, overlay.customItemAnimations);
      if ((base.betterCombat == null || base.betterCombat.isEmpty()) && overlay.betterCombat != null && !overlay.betterCombat.isEmpty()) {
        base.betterCombat = overlay.betterCombat;
      }

      return base;
    }
  }

  private static Map<String, PunchyTuningConfig.SideSet> mergeSideSetMapPreferBase(
    Map<String, PunchyTuningConfig.SideSet> base, Map<String, PunchyTuningConfig.SideSet> overlay
  ) {
    if (overlay != null && !overlay.isEmpty()) {
      if (base == null) {
        base = new HashMap<>();
      }

      for (Entry<String, PunchyTuningConfig.SideSet> entry : overlay.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          PunchyTuningConfig.SideSet existing = base.get(entry.getKey());
          if (existing == null) {
            base.put(entry.getKey(), entry.getValue());
          } else {
            base.put(entry.getKey(), mergeSideSetPreferBase(existing, entry.getValue()));
          }
        }
      }

      return base;
    } else {
      return base;
    }
  }

  private static Map<String, PunchyTuningConfig.Pose> mergePoseMapPreferBase(
    Map<String, PunchyTuningConfig.Pose> base, Map<String, PunchyTuningConfig.Pose> overlay
  ) {
    if (overlay != null && !overlay.isEmpty()) {
      if (base == null) {
        base = new HashMap<>();
      }

      for (Entry<String, PunchyTuningConfig.Pose> entry : overlay.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          base.putIfAbsent(entry.getKey(), entry.getValue());
        }
      }

      return base;
    } else {
      return base;
    }
  }

  private static Map<String, PunchyTuningConfig.GroupEntry> mergeGroupEntryMapPreferBase(
    Map<String, PunchyTuningConfig.GroupEntry> base, Map<String, PunchyTuningConfig.GroupEntry> overlay
  ) {
    if (overlay != null && !overlay.isEmpty()) {
      if (base == null) {
        base = new HashMap<>();
      }

      for (Entry<String, PunchyTuningConfig.GroupEntry> entry : overlay.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          PunchyTuningConfig.GroupEntry merged = mergeGroupEntryPreferBase(base.get(entry.getKey()), entry.getValue());
          base.put(entry.getKey(), merged);
        }
      }

      return base;
    } else {
      return base;
    }
  }

  private static PunchyTuningConfig.GroupEntry mergeGroupEntryPreferBase(PunchyTuningConfig.GroupEntry base, PunchyTuningConfig.GroupEntry overlay) {
    if (overlay == null) {
      return base;
    } else if (base == null) {
      return overlay;
    } else {
      if (overlay.transforms == null && (overlay.right != null || overlay.left != null)) {
        overlay.transforms = new PunchyTuningConfig.SideSet();
        overlay.transforms.right = overlay.right;
        overlay.transforms.left = overlay.left;
      }

      base.transforms = mergeSideSetPreferBase(base.transforms, overlay.transforms);
      base.armTransforms = mergeSideSetPreferBase(base.armTransforms, overlay.armTransforms);
      if ((base.physics == null || base.physics.isJsonNull()) && overlay.physics != null && !overlay.physics.isJsonNull()) {
        base.physics = overlay.physics;
      }

      if (base.disableSprintLateralTilt == null) {
        base.disableSprintLateralTilt = overlay.disableSprintLateralTilt;
      }

      if (base.keepArmTuning == null) {
        base.keepArmTuning = overlay.keepArmTuning;
      }

      if (base.keepTriggerArmTuning == null) {
        base.keepTriggerArmTuning = overlay.keepTriggerArmTuning;
      }

      if (base.keepArmTuningL == null) {
        base.keepArmTuningL = overlay.keepArmTuningL;
      }

      if (base.keepArmTuningR == null) {
        base.keepArmTuningR = overlay.keepArmTuningR;
      }

      if (base.disableWalkOnWater == null) {
        base.disableWalkOnWater = overlay.disableWalkOnWater;
      }

      if (base.disableDryOut == null) {
        base.disableDryOut = overlay.disableDryOut;
      }

      if (base.disableSwiming == null) {
        base.disableSwiming = overlay.disableSwiming;
      }

      base.customAnimation = mergeCustomAnimationEntryListsPreferBase(base.customAnimation, overlay.customAnimation);
      base.customItemAnimations = mergeCustomAnimationEntryListsPreferBase(base.customItemAnimations, overlay.customItemAnimations);
      if ((base.particleEmitters == null || base.particleEmitters.isJsonNull()) && overlay.particleEmitters != null && !overlay.particleEmitters.isJsonNull()) {
        base.particleEmitters = overlay.particleEmitters;
      }

      if ((base.particle == null || base.particle.isJsonNull()) && overlay.particle != null && !overlay.particle.isJsonNull()) {
        base.particle = overlay.particle;
      }

      if ((base.particles == null || base.particles.isJsonNull()) && overlay.particles != null && !overlay.particles.isJsonNull()) {
        base.particles = overlay.particles;
      }

      if ((base.particleEffects == null || base.particleEffects.isJsonNull()) && overlay.particleEffects != null && !overlay.particleEffects.isJsonNull()) {
        base.particleEffects = overlay.particleEffects;
      }

      if ((base.particleEmission == null || base.particleEmission.isJsonNull()) && overlay.particleEmission != null && !overlay.particleEmission.isJsonNull()) {
        base.particleEmission = overlay.particleEmission;
      }

      if ((base.betterCombat == null || base.betterCombat.isEmpty()) && overlay.betterCombat != null && !overlay.betterCombat.isEmpty()) {
        base.betterCombat = overlay.betterCombat;
      }

      return base;
    }
  }

  private static Map<String, PunchyTuningConfig.SpecificEntry> mergeSpecificMapPreferBase(
    PunchyTuningConfig.Data baseData, Map<String, PunchyTuningConfig.SpecificEntry> base, Map<String, PunchyTuningConfig.SpecificEntry> overlay
  ) {
    if (overlay != null && !overlay.isEmpty()) {
      if (base == null) {
        base = new HashMap<>();
      }

      for (Entry<String, PunchyTuningConfig.SpecificEntry> entry : overlay.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          Identifier itemId = resolveSpecificItemId(entry.getKey());
          boolean protectedTransforms = hasHigherPriorityTransformsForItem(baseData, itemId);
          boolean protectedArmTransforms = hasHigherPriorityArmTransformsForItem(baseData, itemId);
          PunchyTuningConfig.SpecificEntry merged = mergeSpecificEntryPreferBase(
            base.get(entry.getKey()), entry.getValue(), protectedTransforms, protectedArmTransforms
          );
          base.put(entry.getKey(), merged);
        }
      }

      return base;
    } else {
      return base;
    }
  }

  private static PunchyTuningConfig.SpecificEntry mergeSpecificEntryPreferBase(PunchyTuningConfig.SpecificEntry base, PunchyTuningConfig.SpecificEntry overlay) {
    return mergeSpecificEntryPreferBase(base, overlay, false, false);
  }

  private static PunchyTuningConfig.SpecificEntry mergeSpecificEntryPreferBase(
    PunchyTuningConfig.SpecificEntry base, PunchyTuningConfig.SpecificEntry overlay, boolean protectTransforms, boolean protectArmTransforms
  ) {
    if (overlay == null) {
      return base;
    } else if (base == null) {
      if (!protectTransforms && !protectArmTransforms) {
        return overlay;
      } else {
        PunchyTuningConfig.SpecificEntry copy = copySpecificEntry(overlay);
        if (protectTransforms) {
          copy.transforms = null;
        }

        if (protectArmTransforms) {
          copy.armTransforms = null;
        }

        return copy;
      }
    } else if (protectTransforms && protectArmTransforms) {
      return base;
    } else {
      if (base.kind == null) {
        base.kind = overlay.kind;
      }

      if (base.armKind == null) {
        base.armKind = overlay.armKind;
      }

      if (base.renamed == null) {
        base.renamed = overlay.renamed;
      }

      if (base.model == null) {
        base.model = overlay.model;
      }

      if (base.customModelData == null) {
        base.customModelData = overlay.customModelData;
      }

      if ((base.physics == null || base.physics.isJsonNull()) && overlay.physics != null && !overlay.physics.isJsonNull()) {
        base.physics = overlay.physics;
      }

      if (base.disableSprintLateralTilt == null) {
        base.disableSprintLateralTilt = overlay.disableSprintLateralTilt;
      }

      if (base.keepArmTuning == null) {
        base.keepArmTuning = overlay.keepArmTuning;
      }

      if (base.keepTriggerArmTuning == null) {
        base.keepTriggerArmTuning = overlay.keepTriggerArmTuning;
      }

      if (base.keepArmTuningL == null) {
        base.keepArmTuningL = overlay.keepArmTuningL;
      }

      if (base.keepArmTuningR == null) {
        base.keepArmTuningR = overlay.keepArmTuningR;
      }

      if (base.disableWalkOnWater == null) {
        base.disableWalkOnWater = overlay.disableWalkOnWater;
      }

      if (base.disableDryOut == null) {
        base.disableDryOut = overlay.disableDryOut;
      }

      if (base.disableSwiming == null) {
        base.disableSwiming = overlay.disableSwiming;
      }

      if ((base.animation == null || base.animation.isEmpty()) && overlay.animation != null && !overlay.animation.isEmpty()) {
        base.animation = overlay.animation;
      }

      base.customAnimation = mergeCustomAnimationEntryListsPreferBase(base.customAnimation, overlay.customAnimation);
      base.customItemAnimations = mergeCustomAnimationEntryListsPreferBase(base.customItemAnimations, overlay.customItemAnimations);
      if ((base.particleEmitters == null || base.particleEmitters.isJsonNull()) && overlay.particleEmitters != null && !overlay.particleEmitters.isJsonNull()) {
        base.particleEmitters = overlay.particleEmitters;
      }

      if ((base.particle == null || base.particle.isJsonNull()) && overlay.particle != null && !overlay.particle.isJsonNull()) {
        base.particle = overlay.particle;
      }

      if ((base.particles == null || base.particles.isJsonNull()) && overlay.particles != null && !overlay.particles.isJsonNull()) {
        base.particles = overlay.particles;
      }

      if ((base.particleEffects == null || base.particleEffects.isJsonNull()) && overlay.particleEffects != null && !overlay.particleEffects.isJsonNull()) {
        base.particleEffects = overlay.particleEffects;
      }

      if ((base.particleEmission == null || base.particleEmission.isJsonNull()) && overlay.particleEmission != null && !overlay.particleEmission.isJsonNull()) {
        base.particleEmission = overlay.particleEmission;
      }

      if ((base.betterCombat == null || base.betterCombat.isEmpty()) && overlay.betterCombat != null && !overlay.betterCombat.isEmpty()) {
        base.betterCombat = overlay.betterCombat;
      }

      if (!protectTransforms) {
        base.transforms = mergeSideSetPreferBase(base.transforms, overlay.transforms);
      }

      if (!protectArmTransforms) {
        base.armTransforms = mergeSideSetPreferBase(base.armTransforms, overlay.armTransforms);
      }

      return base;
    }
  }

  private static boolean hasHigherPriorityTransformsForItem(PunchyTuningConfig.Data data, Identifier itemId) {
    if (data != null && itemId != null) {
      if (data.itemSpecific != null && !data.itemSpecific.isEmpty()) {
        for (Entry<String, PunchyTuningConfig.SpecificEntry> entry : data.itemSpecific.entrySet()) {
          if (entry != null && entry.getValue() != null && specificKeyTargetsItem(entry.getKey(), itemId) && hasSideSetData(entry.getValue().transforms)) {
            return true;
          }
        }
      }

      PunchyTuningConfig.GroupEntry group = resolveHighestPriorityGroupEntryForItem(data, itemId);
      return group != null && hasSideSetData(group.transforms);
    } else {
      return false;
    }
  }

  private static boolean hasHigherPriorityArmTransformsForItem(PunchyTuningConfig.Data data, Identifier itemId) {
    if (data != null && itemId != null) {
      if (data.itemSpecific != null && !data.itemSpecific.isEmpty()) {
        for (Entry<String, PunchyTuningConfig.SpecificEntry> entry : data.itemSpecific.entrySet()) {
          if (entry != null && entry.getValue() != null && specificKeyTargetsItem(entry.getKey(), itemId) && hasSideSetData(entry.getValue().armTransforms)) {
            return true;
          }
        }
      }

      PunchyTuningConfig.GroupEntry group = resolveHighestPriorityGroupEntryForItem(data, itemId);
      return group != null && hasSideSetData(group.armTransforms);
    } else {
      return false;
    }
  }

  private static PunchyTuningConfig.GroupEntry resolveHighestPriorityGroupEntryForItem(PunchyTuningConfig.Data data, Identifier itemId) {
    if (data != null && itemId != null && data.item != null && !data.item.isEmpty()) {
      String itemKey = itemId.toString();

      for (Entry<String, PunchyTuningConfig.GroupEntry> entry : data.item.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null && groupEntryMatchesItem(data, entry.getKey(), itemKey, itemId)) {
          return entry.getValue();
        }
      }

      return null;
    } else {
      return null;
    }
  }

  private static boolean groupEntryMatchesItem(PunchyTuningConfig.Data data, String groupKey, String itemKey, Identifier itemId) {
    if (groupKey != null && itemKey != null && itemId != null) {
      List<String> customGroupItems = resolveCustomGroupItems(data != null ? data.customGroups : null, groupKey);
      if (customGroupItems != null && customGroupItems.contains(itemKey)) {
        return true;
      } else {
        try {
          VanillaFirstPersonItemLayer.ToolKind kind = VanillaFirstPersonItemLayer.ToolKind.valueOf(groupKey);
          Item item = Registries.ITEM.getOptionalValue(itemId).orElse(Items.AIR);
          if (item == Items.AIR) {
            return false;
          } else {
            ItemStack stack = new ItemStack(item);
            VanillaFirstPersonItemLayer.ToolKind resolvedKind = stack != null
              ? ToolKindResolver.resolveItemKind(stack, VanillaFirstPersonItemLayer.ToolKind.INGREDIENT)
              : VanillaFirstPersonItemLayer.ToolKind.INGREDIENT;
            return resolvedKind == kind;
          }
        } catch (IllegalArgumentException var9) {
          return false;
        }
      }
    } else {
      return false;
    }
  }

  private static List<String> resolveCustomGroupItems(List<PunchyTuningConfig.CustomGroupDefinition> customGroups, String name) {
    if (customGroups != null && !customGroups.isEmpty() && name != null) {
      for (PunchyTuningConfig.CustomGroupDefinition entry : customGroups) {
        if (entry != null && entry.name != null && entry.items != null && entry.name.equalsIgnoreCase(name)) {
          return entry.items;
        }
      }

      return null;
    } else {
      return null;
    }
  }

  private static boolean hasSideSetData(PunchyTuningConfig.SideSet set) {
    return set != null && (set.right != null || set.left != null);
  }

  private static List<PunchyTuningConfig.CustomGroupDefinition> mergeCustomGroupsPreferBase(
    List<PunchyTuningConfig.CustomGroupDefinition> base, List<PunchyTuningConfig.CustomGroupDefinition> overlay
  ) {
    if (overlay != null && !overlay.isEmpty()) {
      if (base == null) {
        base = new ArrayList<>();
      }

      Set<String> knownNames = new HashSet<>();

      for (PunchyTuningConfig.CustomGroupDefinition entry : base) {
        if (entry != null && entry.name != null && !entry.name.isBlank()) {
          knownNames.add(entry.name.toLowerCase(Locale.ROOT));
        }
      }

      for (PunchyTuningConfig.CustomGroupDefinition entryx : overlay) {
        if (entryx != null) {
          if (entryx.name != null && !entryx.name.isBlank()) {
            String key = entryx.name.toLowerCase(Locale.ROOT);
            if (knownNames.add(key)) {
              base.add(entryx);
            }
          } else {
            base.add(entryx);
          }
        }
      }

      return base;
    } else {
      return base;
    }
  }

  private static PunchyTuningConfig.Data mergeData(PunchyTuningConfig.Data base, PunchyTuningConfig.Data overlay) {
    if (overlay == null) {
      return base;
    } else if (base == null) {
      return overlay;
    } else {
      base.globalItem = mergeSideSet(base.globalItem, overlay.globalItem);
      base.globalArm = mergeSideSet(base.globalArm, overlay.globalArm);
      base.default_animations = mergeCustomAnimationEntryLists(base.default_animations, overlay.default_animations);
      base.emptyHand = mergeEmptyHand(base.emptyHand, overlay.emptyHand);
      base.item = mergeGroupEntryMap(base.item, overlay.item);
      base.armMesh = mergeSideSetMap(base.armMesh, overlay.armMesh);
      base.chestProxy = mergePoseMap(base.chestProxy, overlay.chestProxy);
      base.fluidProxy = mergePoseMap(base.fluidProxy, overlay.fluidProxy);
      base.enchantParticleProxy = mergePoseMap(base.enchantParticleProxy, overlay.enchantParticleProxy);
      base.paddleProxy = mergePoseMap(base.paddleProxy, overlay.paddleProxy);
      base.fishingLineProxy = mergePoseMap(base.fishingLineProxy, overlay.fishingLineProxy);
      base.itemSpecific = mergeSpecificMap(base.itemSpecific, overlay.itemSpecific);
      if (overlay.customGroups != null && !overlay.customGroups.isEmpty()) {
        if (base.customGroups == null) {
          base.customGroups = new ArrayList<>();
        }

        base.customGroups.addAll(overlay.customGroups);
      }

      return base;
    }
  }

  private static PunchyTuningConfig.SideSet mergeSideSet(PunchyTuningConfig.SideSet base, PunchyTuningConfig.SideSet overlay) {
    if (overlay != null && (overlay.right != null || overlay.left != null)) {
      if (base == null) {
        base = new PunchyTuningConfig.SideSet();
      }

      if (overlay.right != null) {
        base.right = overlay.right;
      }

      if (overlay.left != null) {
        base.left = overlay.left;
      }

      return base;
    } else {
      return base;
    }
  }

  private static PunchyTuningConfig.EmptyHandEntry mergeEmptyHand(PunchyTuningConfig.EmptyHandEntry base, PunchyTuningConfig.EmptyHandEntry overlay) {
    if (overlay == null) {
      return base;
    } else {
      if (base == null) {
        base = new PunchyTuningConfig.EmptyHandEntry();
      }

      base.transforms = mergeSideSet(base.transforms, overlay.transforms);
      if (overlay.physics != null && !overlay.physics.isJsonNull()) {
        base.physics = overlay.physics;
      }

      if (overlay.disableSprintLateralTilt != null) {
        base.disableSprintLateralTilt = overlay.disableSprintLateralTilt;
      }

      if (overlay.keepArmTuning != null) {
        base.keepArmTuning = overlay.keepArmTuning;
      }

      if (overlay.keepTriggerArmTuning != null) {
        base.keepTriggerArmTuning = overlay.keepTriggerArmTuning;
      }

      if (overlay.keepArmTuningL != null) {
        base.keepArmTuningL = overlay.keepArmTuningL;
      }

      if (overlay.keepArmTuningR != null) {
        base.keepArmTuningR = overlay.keepArmTuningR;
      }

      base.armTransforms = mergeSideSet(base.armTransforms, overlay.armTransforms);
      base.customAnimation = mergeCustomAnimationEntryLists(base.customAnimation, overlay.customAnimation);
      base.customItemAnimations = mergeCustomAnimationEntryLists(base.customItemAnimations, overlay.customItemAnimations);
      if (overlay.betterCombat != null && !overlay.betterCombat.isEmpty()) {
        base.betterCombat = overlay.betterCombat;
      }

      return base;
    }
  }

  private static Map<String, PunchyTuningConfig.SideSet> mergeSideSetMap(
    Map<String, PunchyTuningConfig.SideSet> base, Map<String, PunchyTuningConfig.SideSet> overlay
  ) {
    if (overlay != null && !overlay.isEmpty()) {
      if (base == null) {
        base = new HashMap<>();
      }

      for (Entry<String, PunchyTuningConfig.SideSet> entry : overlay.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          base.put(entry.getKey(), entry.getValue());
        }
      }

      return base;
    } else {
      return base;
    }
  }

  private static Map<String, PunchyTuningConfig.Pose> mergePoseMap(Map<String, PunchyTuningConfig.Pose> base, Map<String, PunchyTuningConfig.Pose> overlay) {
    if (overlay != null && !overlay.isEmpty()) {
      if (base == null) {
        base = new HashMap<>();
      }

      for (Entry<String, PunchyTuningConfig.Pose> entry : overlay.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          base.put(entry.getKey(), entry.getValue());
        }
      }

      return base;
    } else {
      return base;
    }
  }

  private static Map<String, PunchyTuningConfig.GroupEntry> mergeGroupEntryMap(
    Map<String, PunchyTuningConfig.GroupEntry> base, Map<String, PunchyTuningConfig.GroupEntry> overlay
  ) {
    if (overlay != null && !overlay.isEmpty()) {
      if (base == null) {
        base = new HashMap<>();
      }

      for (Entry<String, PunchyTuningConfig.GroupEntry> entry : overlay.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          PunchyTuningConfig.GroupEntry merged = mergeGroupEntry(base.get(entry.getKey()), entry.getValue());
          base.put(entry.getKey(), merged);
        }
      }

      return base;
    } else {
      return base;
    }
  }

  private static PunchyTuningConfig.GroupEntry mergeGroupEntry(PunchyTuningConfig.GroupEntry base, PunchyTuningConfig.GroupEntry overlay) {
    if (overlay == null) {
      return base;
    } else if (base == null) {
      return overlay;
    } else {
      if (overlay.transforms == null && (overlay.right != null || overlay.left != null)) {
        overlay.transforms = new PunchyTuningConfig.SideSet();
        overlay.transforms.right = overlay.right;
        overlay.transforms.left = overlay.left;
      }

      base.transforms = mergeSideSet(base.transforms, overlay.transforms);
      base.armTransforms = mergeSideSet(base.armTransforms, overlay.armTransforms);
      if (overlay.physics != null && !overlay.physics.isJsonNull()) {
        base.physics = overlay.physics;
      }

      if (overlay.disableSprintLateralTilt != null) {
        base.disableSprintLateralTilt = overlay.disableSprintLateralTilt;
      }

      if (overlay.keepArmTuning != null) {
        base.keepArmTuning = overlay.keepArmTuning;
      }

      if (overlay.keepTriggerArmTuning != null) {
        base.keepTriggerArmTuning = overlay.keepTriggerArmTuning;
      }

      if (overlay.keepArmTuningL != null) {
        base.keepArmTuningL = overlay.keepArmTuningL;
      }

      if (overlay.keepArmTuningR != null) {
        base.keepArmTuningR = overlay.keepArmTuningR;
      }

      if (overlay.disableWalkOnWater != null) {
        base.disableWalkOnWater = overlay.disableWalkOnWater;
      }

      if (overlay.disableDryOut != null) {
        base.disableDryOut = overlay.disableDryOut;
      }

      if (overlay.disableSwiming != null) {
        base.disableSwiming = overlay.disableSwiming;
      }

      base.customAnimation = mergeCustomAnimationEntryLists(base.customAnimation, overlay.customAnimation);
      base.customItemAnimations = mergeCustomAnimationEntryLists(base.customItemAnimations, overlay.customItemAnimations);
      if (overlay.particleEmitters != null && !overlay.particleEmitters.isJsonNull()) {
        base.particleEmitters = overlay.particleEmitters;
      }

      if (overlay.particle != null && !overlay.particle.isJsonNull()) {
        base.particle = overlay.particle;
      }

      if (overlay.particles != null && !overlay.particles.isJsonNull()) {
        base.particles = overlay.particles;
      }

      if (overlay.particleEffects != null && !overlay.particleEffects.isJsonNull()) {
        base.particleEffects = overlay.particleEffects;
      }

      if (overlay.particleEmission != null && !overlay.particleEmission.isJsonNull()) {
        base.particleEmission = overlay.particleEmission;
      }

      if (overlay.betterCombat != null && !overlay.betterCombat.isEmpty()) {
        base.betterCombat = overlay.betterCombat;
      }

      return base;
    }
  }

  private static Map<String, PunchyTuningConfig.SpecificEntry> mergeSpecificMap(
    Map<String, PunchyTuningConfig.SpecificEntry> base, Map<String, PunchyTuningConfig.SpecificEntry> overlay
  ) {
    if (overlay != null && !overlay.isEmpty()) {
      if (base == null) {
        base = new HashMap<>();
      }

      for (Entry<String, PunchyTuningConfig.SpecificEntry> entry : overlay.entrySet()) {
        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
          PunchyTuningConfig.SpecificEntry merged = mergeSpecificEntry(base.get(entry.getKey()), entry.getValue());
          base.put(entry.getKey(), merged);
        }
      }

      return base;
    } else {
      return base;
    }
  }

  private static PunchyTuningConfig.SpecificEntry mergeSpecificEntry(PunchyTuningConfig.SpecificEntry base, PunchyTuningConfig.SpecificEntry overlay) {
    if (overlay == null) {
      return base;
    } else if (base == null) {
      return overlay;
    } else {
      if (overlay.kind != null) {
        base.kind = overlay.kind;
      }

      if (overlay.armKind != null) {
        base.armKind = overlay.armKind;
      }

      if (overlay.renamed != null) {
        base.renamed = overlay.renamed;
      }

      if (overlay.model != null) {
        base.model = overlay.model;
      }

      if (overlay.customModelData != null) {
        base.customModelData = overlay.customModelData;
      }

      if (overlay.physics != null && !overlay.physics.isJsonNull()) {
        base.physics = overlay.physics;
      }

      if (overlay.disableSprintLateralTilt != null) {
        base.disableSprintLateralTilt = overlay.disableSprintLateralTilt;
      }

      if (overlay.keepArmTuning != null) {
        base.keepArmTuning = overlay.keepArmTuning;
      }

      if (overlay.keepTriggerArmTuning != null) {
        base.keepTriggerArmTuning = overlay.keepTriggerArmTuning;
      }

      if (overlay.keepArmTuningL != null) {
        base.keepArmTuningL = overlay.keepArmTuningL;
      }

      if (overlay.keepArmTuningR != null) {
        base.keepArmTuningR = overlay.keepArmTuningR;
      }

      if (overlay.disableWalkOnWater != null) {
        base.disableWalkOnWater = overlay.disableWalkOnWater;
      }

      if (overlay.disableDryOut != null) {
        base.disableDryOut = overlay.disableDryOut;
      }

      if (overlay.disableSwiming != null) {
        base.disableSwiming = overlay.disableSwiming;
      }

      if (overlay.animation != null && !overlay.animation.isEmpty()) {
        base.animation = overlay.animation;
      }

      base.customAnimation = mergeCustomAnimationEntryLists(base.customAnimation, overlay.customAnimation);
      base.customItemAnimations = mergeCustomAnimationEntryLists(base.customItemAnimations, overlay.customItemAnimations);
      if (overlay.particleEmitters != null && !overlay.particleEmitters.isJsonNull()) {
        base.particleEmitters = overlay.particleEmitters;
      }

      if (overlay.particle != null && !overlay.particle.isJsonNull()) {
        base.particle = overlay.particle;
      }

      if (overlay.particles != null && !overlay.particles.isJsonNull()) {
        base.particles = overlay.particles;
      }

      if (overlay.particleEffects != null && !overlay.particleEffects.isJsonNull()) {
        base.particleEffects = overlay.particleEffects;
      }

      if (overlay.particleEmission != null && !overlay.particleEmission.isJsonNull()) {
        base.particleEmission = overlay.particleEmission;
      }

      if (overlay.betterCombat != null && !overlay.betterCombat.isEmpty()) {
        base.betterCombat = overlay.betterCombat;
      }

      base.transforms = mergeSideSet(base.transforms, overlay.transforms);
      base.armTransforms = mergeSideSet(base.armTransforms, overlay.armTransforms);
      return base;
    }
  }

  private static Identifier resolveSpecificItemId(String rawKey) {
    if (rawKey != null && !rawKey.isBlank()) {
      String trimmed = rawKey.trim();
      Identifier direct = Identifier.tryParse(trimmed);
      if (direct != null) {
        return direct;
      } else {
        int cut = -1;
        int hash = trimmed.indexOf(35);
        int pipe = trimmed.indexOf(124);
        int at = trimmed.indexOf(64);
        if (hash > 0) {
          cut = hash;
        }

        if (pipe > 0 && (cut < 0 || pipe < cut)) {
          cut = pipe;
        }

        if (at > 0 && (cut < 0 || at < cut)) {
          cut = at;
        }

        return cut <= 0 ? null : Identifier.tryParse(trimmed.substring(0, cut).trim());
      }
    } else {
      return null;
    }
  }

  private static boolean specificKeyTargetsItem(String rawKey, Identifier itemId) {
    if (itemId == null) {
      return false;
    } else {
      Identifier parsed = resolveSpecificItemId(rawKey);
      return parsed != null && parsed.equals(itemId);
    }
  }

  private static PunchyTuningConfig.Data finalizeCompatData(String profile, PunchyTuningConfig.Data data) {
    return data;
  }

  private static Path getCompatDirectory() {
    Path configDir = getConfigDirectory();
    return configDir.resolve("minecraft/punchy/compat");
  }

  private static void resetAllTunings() {
    ToolTuning.resetDefaults();
    ArmToolTuning.resetDefaults();
    ArmMeshTuning.resetDefaults();

    for (ChestProxyTuning.Kind kind : ChestProxyTuning.Kind.values()) {
      ChestProxyTuning.reset(kind);
    }

    for (FluidProxyTuning.Kind kind : FluidProxyTuning.Kind.values()) {
      FluidProxyTuning.reset(kind);
    }

    for (EnchantParticleProxyTuning.Kind kind : EnchantParticleProxyTuning.Kind.values()) {
      EnchantParticleProxyTuning.reset(kind, false);
      EnchantParticleProxyTuning.reset(kind, true);
    }

    for (PaddleProxyTuning.Kind kind : PaddleProxyTuning.Kind.values()) {
      PaddleProxyTuning.reset(kind, false);
      PaddleProxyTuning.reset(kind, true);
    }

    for (FishingLineProxyTuning.Kind kind : FishingLineProxyTuning.Kind.values()) {
      FishingLineProxyTuning.reset(kind, false);
      FishingLineProxyTuning.reset(kind, true);
    }
  }

  private static Path getConfigDirectory() {
    MinecraftClient client = MinecraftClient.getInstance();
    return client != null ? client.runDirectory.toPath().resolve("config") : Path.of("config");
  }

  private static void installBundledCompatProfiles() {
    for (String profile : BUNDLED_COMPAT_PROFILES) {
      copyBundledCompatProfile(profile);
    }
  }

  private static void copyBundledCompatProfile(String profile) {
    try {
      try (InputStream stream = openBundledCompatStream(profile)) {
        if (stream != null) {
          Path compatDir = getCompatDirectory();
          Files.createDirectories(compatDir);
          Path target = compatDir.resolve(profile + ".json");
          Files.copy(stream, target, StandardCopyOption.REPLACE_EXISTING);
          return;
        }
      }
    } catch (Exception var6) {
    }
  }

  private static InputStream openBundledCompatStream(String profile) {
    return null;
  }

  public static final class AnimationRef {
    public String type;
    public String name;

    public AnimationRef() {
    }
  }

  public static final class BetterCombatEntry {
    public String type;
    public String attack_1;
    public String attack_2;
    public String attack_3;
    public String attack_4;
    public String attack_5;
    public String attack_6;

    public BetterCombatEntry() {
    }
  }

  public static final class BiomeDetection {
    public String biome;
    public List<String> biomes;
    public Integer radius;
    public Integer offsetX;
    public Integer offsetY;
    public Integer offsetZ;

    public BiomeDetection() {
    }
  }

  public static final class BlockDetection {
    public String block;
    public List<String> blocks;
    public Integer radius;
    public Integer offsetX;
    public Integer offsetY;
    public Integer offsetZ;

    public BlockDetection() {
    }
  }

  private static final class CompatResourceEntry {
    final Identifier id;
    final String profile;
    final Resource resource;
    final int packPriority;
    final int discoveryOrder;
    final int stackOrder;

    CompatResourceEntry(Identifier id, String profile, Resource resource, int packPriority, int discoveryOrder, int stackOrder) {
      this.id = id;
      this.profile = profile;
      this.resource = resource;
      this.packPriority = packPriority;
      this.discoveryOrder = discoveryOrder;
      this.stackOrder = stackOrder;
    }
  }

  public static final class CustomAnimationEntry {
    public String type;
    public List<PunchyTuningConfig.BetterCombatEntry> betterCombat;
    public String key;
    @SerializedName(value = "min_blocks", alternate = {"minBlocks", "falling_min_blocks", "trigger_falling_min_blocks"})
    public Float min_blocks;
    public String var_1;
    public String var_2;
    public String var_3;
    public String attack_1;
    public String attack_2;
    public String attack_3;
    public String attack_4;
    public String attack_5;
    public String attack_6;
    public String critical_hit;
    public String name;
    public String animation;
    public String start;
    public String looping;
    public String end;
    @SerializedName(value = "throw", alternate = {"throw_animation", "cast", "start_cast"})
    public String throw_animation;
    @SerializedName(value = "pull", alternate = {"pull_animation", "reel", "reel_in"})
    public String pull_animation;
    @SerializedName(value = "disable_walk_on_water", alternate = {"disable_walkonwater", "disable_walk_on_water_v2", "disable_walk_on_water_animation"})
    public Boolean disable_walk_on_water;
    @SerializedName(value = "disable_dry_out", alternate = {"disable_dryout", "disable_dryout_animation"})
    public Boolean disable_dry_out;
    @SerializedName(value = "stage_1", alternate = "stage1")
    public String stage_1;
    @SerializedName(value = "stage_2", alternate = "stage2")
    public String stage_2;
    @SerializedName(value = "stage_3", alternate = "stage3")
    public String stage_3;
    public String keep_looping;
    public List<String> items;
    public JsonObject blockState;
    public Boolean in_water;
    public Boolean inside_water;
    public PunchyTuningConfig.BlockDetection block_detection;
    public PunchyTuningConfig.WeatherDetection weather_detection;
    public PunchyTuningConfig.TimeDetection time_detection;
    public PunchyTuningConfig.BiomeDetection biome_detection;
    public Boolean skip_blend_in;
    public Boolean skip_blend_out;
    @SerializedName(value = "blend_from_current_origin", alternate = {"blendFromCurrentOrigin", "rebase_blend_in", "rebaseBlendIn"})
    public Boolean blend_from_current_origin;
    public Boolean disable_swim_animation;
    public Boolean disable_all_particles;
    @SerializedName(value = "disable_physics_bones", alternate = "disable_pendulum_bones")
    public List<String> disable_physics_bones;
    public Float interfaceDelay;
    public Boolean stop_immediate;
    @SerializedName(value = "skip_hand_equip", alternate = {"disable_hand_equip", "no_hand_equip"})
    public Boolean skip_hand_equip;
    public Float loop_speed_max;
    public Float loop_speed_ramp;
    public Boolean isJavaBlock;
    public transient String mix_pack_option;
    public PunchyTuningConfig.CustomFlags customFlags;

    public CustomAnimationEntry() {
    }
  }

  public static final class CustomFlags {
    @SerializedName(value = "sync_procedural_arm_animations", alternate = "syncProceduralArmAnimations")
    public Boolean syncProceduralArmAnimations;
    @SerializedName(value = "walk_and_sprint_force", alternate = "walkAndSprintForce")
    public Integer walkAndSprintForce;
    @SerializedName(value = "remaining_procedural_animations_force", alternate = "remainingProceduralAnimationsForce")
    public Integer remainingProceduralAnimationsForce;

    public CustomFlags() {
    }
  }

  public static final class CustomGroupDefinition {
    public String name;
    public List<String> items;

    public CustomGroupDefinition() {
    }
  }

  public static final class Data {
    public Map<String, PunchyTuningConfig.GroupEntry> item = new HashMap<>();
    @SerializedName(value = "default_animations", alternate = "defaultAnimations")
    public List<PunchyTuningConfig.CustomAnimationEntry> default_animations;
    public Map<String, PunchyTuningConfig.SideSet> armMesh = new HashMap<>();
    public PunchyTuningConfig.SideSet globalItem;
    public PunchyTuningConfig.SideSet globalArm;
    public PunchyTuningConfig.EmptyHandEntry emptyHand;
    public Map<String, PunchyTuningConfig.Pose> chestProxy = new HashMap<>();
    public Map<String, PunchyTuningConfig.Pose> fluidProxy = new HashMap<>();
    public Map<String, PunchyTuningConfig.Pose> enchantParticleProxy = new HashMap<>();
    public Map<String, PunchyTuningConfig.Pose> paddleProxy = new HashMap<>();
    public Map<String, PunchyTuningConfig.Pose> fishingLineProxy = new HashMap<>();
    public Map<String, PunchyTuningConfig.SpecificEntry> itemSpecific = new HashMap<>();
    @SerializedName(value = "customGroups", alternate = "custom_groups")
    public List<PunchyTuningConfig.CustomGroupDefinition> customGroups;

    public Data() {
    }
  }

  public static final class EmptyHandEntry {
    public PunchyTuningConfig.SideSet transforms;
    public JsonElement physics;
    @SerializedName(value = "disable_sprint_lateral_tilt", alternate = "disableSprintLateralTilt")
    public Boolean disableSprintLateralTilt;
    @SerializedName(value = "keep_arm_tuning", alternate = "keepArmTuning")
    public Boolean keepArmTuning;
    @SerializedName(value = "keep_trigger_arm_tuning", alternate = {"keepTriggerArmTuning", "keep_main_arm_tuning", "keepMainArmTuning"})
    public Boolean keepTriggerArmTuning;
    @SerializedName(value = "keep_arm_tuning_l", alternate = "keepArmTuningL")
    public Boolean keepArmTuningL;
    @SerializedName(value = "keep_arm_tuning_r", alternate = "keepArmTuningR")
    public Boolean keepArmTuningR;
    public PunchyTuningConfig.SideSet armTransforms;
    public List<PunchyTuningConfig.CustomAnimationEntry> customAnimation;
    public List<PunchyTuningConfig.CustomAnimationEntry> customItemAnimations;
    public List<PunchyTuningConfig.BetterCombatEntry> betterCombat;

    public EmptyHandEntry() {
    }
  }

  private static enum EnchantParticleProxySide {
    LEFT,
    RIGHT,
    BOTH;

    private EnchantParticleProxySide() {
    }
  }

  private static enum FishingLineProxySide {
    LEFT,
    RIGHT,
    BOTH;

    private FishingLineProxySide() {
    }
  }

  public static final class GroupEntry {
    public PunchyTuningConfig.SideSet transforms;
    public PunchyTuningConfig.SideSet armTransforms;
    public JsonElement physics;
    @SerializedName(value = "disable_sprint_lateral_tilt", alternate = "disableSprintLateralTilt")
    public Boolean disableSprintLateralTilt;
    @SerializedName(value = "keep_arm_tuning", alternate = "keepArmTuning")
    public Boolean keepArmTuning;
    @SerializedName(value = "keep_trigger_arm_tuning", alternate = {"keepTriggerArmTuning", "keep_main_arm_tuning", "keepMainArmTuning"})
    public Boolean keepTriggerArmTuning;
    @SerializedName(value = "keep_arm_tuning_l", alternate = "keepArmTuningL")
    public Boolean keepArmTuningL;
    @SerializedName(value = "keep_arm_tuning_r", alternate = "keepArmTuningR")
    public Boolean keepArmTuningR;
    public List<PunchyTuningConfig.CustomAnimationEntry> customAnimation;
    public List<PunchyTuningConfig.CustomAnimationEntry> customItemAnimations;
    @SerializedName(value = "disable_walk_on_water", alternate = {"disable_walkonwater", "disable_walk_on_water_v2", "disable_walk_on_water_animation"})
    public Boolean disableWalkOnWater;
    @SerializedName(value = "disable_dry_out", alternate = {"disable_dryout", "disable_dryout_animation"})
    public Boolean disableDryOut;
    @SerializedName(value = "disable_swiming", alternate = {"disable_swimming", "disable_swim", "disable_swim_animation"})
    public Boolean disableSwiming;
    @SerializedName(value = "particle_emitters", alternate = "particleEmitters")
    public JsonElement particleEmitters;
    public JsonElement particle;
    public JsonElement particles;
    @SerializedName(value = "particle_effects", alternate = "particleEffects")
    public JsonElement particleEffects;
    @SerializedName(value = "particle_emission", alternate = "particleEmission")
    public JsonElement particleEmission;
    public List<PunchyTuningConfig.BetterCombatEntry> betterCombat;
    public PunchyTuningConfig.Pose right;
    public PunchyTuningConfig.Pose left;

    public GroupEntry() {
    }
  }

  private static final class ItemRuntimeFlags {
    Boolean disableWalkOnWater;
    Boolean disableDryOut;
    Boolean disableSwiming;

    private ItemRuntimeFlags() {
    }
  }

  private static final class MixCatalog {
    final LinkedHashMap<String, PunchyTuningConfig.MixSlotDef> slots = new LinkedHashMap<>();

    private MixCatalog() {
    }
  }

  private static final class MixCatalogOrdering {
    final LinkedHashMap<String, Integer> optionPriorities = new LinkedHashMap<>();
    final ArrayList<String> selectedOptionIdsByPriority = new ArrayList<>();

    private MixCatalogOrdering() {
    }
  }

  private static final class MixSlotDef {
    String slotId;
    String label;
    PunchyTuningConfig.MixSlotType type;
    VanillaFirstPersonItemLayer.ToolKind kind;
    Identifier itemId;
    final LinkedHashSet<String> optionOrder = new LinkedHashSet<>();
    final LinkedHashMap<String, PunchyTuningConfig.MixSlotPayload> optionPayloads = new LinkedHashMap<>();
    final LinkedHashSet<Identifier> mergedSpecificItems = new LinkedHashSet<>();
    final LinkedHashMap<String, LinkedHashMap<Identifier, PunchyTuningConfig.MixSlotPayload>> optionSpecificPayloads = new LinkedHashMap<>();
    final LinkedHashMap<String, LinkedHashSet<String>> optionClipNames = new LinkedHashMap<>();
    String resourceOrderOption;

    private MixSlotDef() {
    }
  }

  private static final class MixSlotPayload {
    VanillaFirstPersonItemLayer.ToolKind kind;
    PunchyTuningConfig.GroupEntry groupEntry;
    PunchyTuningConfig.EmptyHandEntry emptyHandEntry;
    PunchyTuningConfig.SpecificEntry specificEntry;

    private MixSlotPayload() {
    }
  }

  private static enum MixSlotType {
    KIND,
    SPECIFIC;

    private MixSlotType() {
    }
  }

  private static enum PaddleProxySide {
    LEFT,
    RIGHT,
    BOTH;

    private PaddleProxySide() {
    }
  }

  public static final class PhysicsEntry {
    public String name;
    public Float limitDeg;
    public Float limitDegUp;
    public Float limitDegDown;
    public Float force;
    public Float speed;
    public Float cameraSens;
    public Float gravity;
    public Float motionSens;
    public Boolean invert;
    public Boolean handSpace;
    public Boolean enableCreaturePhysics;

    public PhysicsEntry() {
    }
  }

  public static final class Pose {
    public float scale;
    public float offX;
    public float offY;
    public float offZ;
    public float rotX;
    public float rotY;
    public float rotZ;
    public float pivotX;
    public float pivotY;
    public float pivotZ;
    public String physics;
    @SerializedName(value = "disable_sprint_lateral_tilt", alternate = "disableSprintLateralTilt")
    public Boolean disableSprintLateralTilt;
    @SerializedName(value = "keep_arm_tuning", alternate = "keepArmTuning")
    public Boolean keepArmTuning;
    @SerializedName(value = "keep_trigger_arm_tuning", alternate = {"keepTriggerArmTuning", "keep_main_arm_tuning", "keepMainArmTuning"})
    public Boolean keepTriggerArmTuning;
    @SerializedName(value = "keep_arm_tuning_l", alternate = "keepArmTuningL")
    public Boolean keepArmTuningL;
    @SerializedName(value = "keep_arm_tuning_r", alternate = "keepArmTuningR")
    public Boolean keepArmTuningR;

    public Pose() {
    }

    public Pose(float scale, float offX, float offY, float offZ, float rotX, float rotY, float rotZ) {
      this(scale, offX, offY, offZ, rotX, rotY, rotZ, 0.0F, 0.0F, 0.0F, null);
    }

    public Pose(float scale, float offX, float offY, float offZ, float rotX, float rotY, float rotZ, float pivotX, float pivotY, float pivotZ) {
      this(scale, offX, offY, offZ, rotX, rotY, rotZ, pivotX, pivotY, pivotZ, null);
    }

    public Pose(float scale, float offX, float offY, float offZ, float rotX, float rotY, float rotZ, float pivotX, float pivotY, float pivotZ, String physics) {
      this.scale = scale;
      this.offX = offX;
      this.offY = offY;
      this.offZ = offZ;
      this.rotX = rotX;
      this.rotY = rotY;
      this.rotZ = rotZ;
      this.pivotX = pivotX;
      this.pivotY = pivotY;
      this.pivotZ = pivotZ;
      this.physics = physics;
    }

    public static PunchyTuningConfig.Pose fromTool(ToolTuning.Profile p) {
      String phys = p.physicsMode != null && p.physicsMode != ToolTuning.PhysicsMode.NONE ? p.physicsMode.name() : null;
      PunchyTuningConfig.Pose pose = new PunchyTuningConfig.Pose(p.scale, p.offX, p.offY, p.offZ, p.rotX, p.rotY, p.rotZ, p.pivotX, p.pivotY, p.pivotZ, phys);
      pose.disableSprintLateralTilt = p.disableSprintLateralTilt;
      pose.keepArmTuning = p.keepArmTuning;
      pose.keepTriggerArmTuning = p.keepTriggerArmTuning;
      return pose;
    }

    public static PunchyTuningConfig.Pose fromArm(ArmToolTuning.Profile p) {
      return new PunchyTuningConfig.Pose(p.scale, p.offX, p.offY, p.offZ, p.rotX, p.rotY, p.rotZ);
    }

    public ToolTuning.Profile toTool() {
      ToolTuning.PhysicsMode mode = ToolTuning.PhysicsMode.NONE;
      if (this.physics != null && !this.physics.isBlank()) {
        try {
          mode = ToolTuning.PhysicsMode.valueOf(this.physics.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException var3) {
        }
      }

      ToolTuning.Profile profile = new ToolTuning.Profile(
        this.scale, this.offX, this.offY, this.offZ, this.rotX, this.rotY, this.rotZ, this.pivotX, this.pivotY, this.pivotZ, mode
      );
      profile.disableSprintLateralTilt = this.disableSprintLateralTilt;
      profile.keepArmTuning = this.keepArmTuning != null ? this.keepArmTuning : (this.keepArmTuningL != null ? this.keepArmTuningL : this.keepArmTuningR);
      profile.keepTriggerArmTuning = this.keepTriggerArmTuning;
      return profile;
    }

    public ArmToolTuning.Profile toArm() {
      return new ArmToolTuning.Profile(this.scale, this.offX, this.offY, this.offZ, this.rotX, this.rotY, this.rotZ);
    }

    public static PunchyTuningConfig.Pose fromArmMesh(ArmMeshTuning.Profile p) {
      return p == null ? null : new PunchyTuningConfig.Pose(p.scale, p.offX, p.offY, p.offZ, p.rotX, p.rotY, p.rotZ);
    }

    public ArmMeshTuning.Profile toArmMesh() {
      return new ArmMeshTuning.Profile(this.scale, this.offX, this.offY, this.offZ, this.rotX, this.rotY, this.rotZ);
    }

    public static PunchyTuningConfig.Pose fromChestProxy(ChestProxyTuning.Profile p) {
      return p == null ? null : new PunchyTuningConfig.Pose(p.scale, p.offX, p.offY, p.offZ, p.rotX, p.rotY, p.rotZ);
    }

    public ChestProxyTuning.Profile toChestProxy() {
      return new ChestProxyTuning.Profile(this.offX, this.offY, this.offZ, this.rotX, this.rotY, this.rotZ, this.scale);
    }

    public static PunchyTuningConfig.Pose fromFluidProxy(FluidProxyTuning.Profile p) {
      return p == null ? null : new PunchyTuningConfig.Pose(p.scale, p.offX, p.offY, p.offZ, p.rotX, p.rotY, p.rotZ);
    }

    public FluidProxyTuning.Profile toFluidProxy() {
      return new FluidProxyTuning.Profile(this.offX, this.offY, this.offZ, this.rotX, this.rotY, this.rotZ, this.scale);
    }

    public static PunchyTuningConfig.Pose fromEnchantParticleProxy(EnchantParticleProxyTuning.Profile p) {
      return p == null ? null : new PunchyTuningConfig.Pose(p.scale, p.offX, p.offY, p.offZ, p.rotX, p.rotY, p.rotZ);
    }

    public EnchantParticleProxyTuning.Profile toEnchantParticleProxy() {
      return new EnchantParticleProxyTuning.Profile(this.offX, this.offY, this.offZ, this.rotX, this.rotY, this.rotZ, this.scale);
    }

    public static PunchyTuningConfig.Pose fromPaddleProxy(PaddleProxyTuning.Profile p) {
      return p == null ? null : new PunchyTuningConfig.Pose(p.scale, p.offX, p.offY, p.offZ, p.rotX, p.rotY, p.rotZ);
    }

    public PaddleProxyTuning.Profile toPaddleProxy() {
      return new PaddleProxyTuning.Profile(this.offX, this.offY, this.offZ, this.rotX, this.rotY, this.rotZ, this.scale);
    }

    public static PunchyTuningConfig.Pose fromFishingLineProxy(FishingLineProxyTuning.Profile p) {
      return p == null ? null : new PunchyTuningConfig.Pose(p.scale, p.offX, p.offY, p.offZ, p.rotX, p.rotY, p.rotZ);
    }

    public FishingLineProxyTuning.Profile toFishingLineProxy() {
      return new FishingLineProxyTuning.Profile(this.offX, this.offY, this.offZ, this.rotX, this.rotY, this.rotZ, this.scale);
    }
  }

  public static final class SideSet {
    public PunchyTuningConfig.Pose right;
    public PunchyTuningConfig.Pose left;

    public SideSet() {
    }
  }

  public static final class SpecificEntry {
    public String kind;
    public String armKind;
    public String renamed;
    public JsonElement physics;
    @SerializedName(value = "disable_sprint_lateral_tilt", alternate = "disableSprintLateralTilt")
    public Boolean disableSprintLateralTilt;
    @SerializedName(value = "keep_arm_tuning", alternate = "keepArmTuning")
    public Boolean keepArmTuning;
    @SerializedName(value = "keep_trigger_arm_tuning", alternate = {"keepTriggerArmTuning", "keep_main_arm_tuning", "keepMainArmTuning"})
    public Boolean keepTriggerArmTuning;
    @SerializedName(value = "keep_arm_tuning_l", alternate = "keepArmTuningL")
    public Boolean keepArmTuningL;
    @SerializedName(value = "keep_arm_tuning_r", alternate = "keepArmTuningR")
    public Boolean keepArmTuningR;
    public String model;
    @SerializedName(value = "customModelData", alternate = {"custom_model_data", "custommodeldata"})
    public Integer customModelData;
    public List<PunchyTuningConfig.AnimationRef> animation;
    public List<PunchyTuningConfig.CustomAnimationEntry> customAnimation;
    public List<PunchyTuningConfig.CustomAnimationEntry> customItemAnimations;
    @SerializedName(value = "disable_walk_on_water", alternate = {"disable_walkonwater", "disable_walk_on_water_v2", "disable_walk_on_water_animation"})
    public Boolean disableWalkOnWater;
    @SerializedName(value = "disable_dry_out", alternate = {"disable_dryout", "disable_dryout_animation"})
    public Boolean disableDryOut;
    @SerializedName(value = "disable_swiming", alternate = {"disable_swimming", "disable_swim", "disable_swim_animation"})
    public Boolean disableSwiming;
    @SerializedName(value = "particle_emitters", alternate = "particleEmitters")
    public JsonElement particleEmitters;
    public JsonElement particle;
    public JsonElement particles;
    @SerializedName(value = "particle_effects", alternate = "particleEffects")
    public JsonElement particleEffects;
    @SerializedName(value = "particle_emission", alternate = "particleEmission")
    public JsonElement particleEmission;
    public List<PunchyTuningConfig.BetterCombatEntry> betterCombat;
    @SerializedName(value = "bone_physics", alternate = "bonePhysics")
    public JsonElement bonePhysics;
    public PunchyTuningConfig.SideSet transforms;
    public PunchyTuningConfig.SideSet armTransforms;

    public SpecificEntry() {
    }
  }

  public static final class TimeDetection {
    public Integer min;
    public Integer max;
    public List<Integer> range;

    public TimeDetection() {
    }
  }

  public static final class WeatherDetection {
    public Boolean raining;
    public Boolean thundering;
    public Boolean clear;

    public WeatherDetection() {
    }
  }
}
