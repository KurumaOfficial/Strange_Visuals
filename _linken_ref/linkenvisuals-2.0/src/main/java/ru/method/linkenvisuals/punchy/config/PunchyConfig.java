package ru.method.linkenvisuals.punchy.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public final class PunchyConfig {
  private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
  private static final String FILE_NAME = "punchy_config.json";
  public static final float ANIMATION_SPEED_DEFAULT = 5.5F;
  public static final float ANIMATION_SPEED_MIN = 0.5F;
  public static final float ANIMATION_SPEED_MAX = 7.0F;
  public static final float FIRSTPERSON_HIDE_PITCH_DEFAULT = 60.0F;
  public static final float FIRSTPERSON_HIDE_PITCH_MIN = 0.0F;
  public static final float FIRSTPERSON_HIDE_PITCH_MAX = 90.0F;
  public static final float FIRSTPERSON_HIDE_PITCH_NEVER_THRESHOLD = 85.0F;
  public static final float SPRINT_ARM_SWING_INTENSITY_DEFAULT = 1.0F;
  public static final float SPRINT_ARM_SWING_INTENSITY_MIN = -1.0F;
  public static final float SPRINT_ARM_SWING_INTENSITY_MAX = 1.0F;
  public static final float SPRINT_ARM_SWING_SPEED_DEFAULT = 0.0F;
  public static final float SPRINT_ARM_SWING_SPEED_MIN = -1.0F;
  public static final float SPRINT_ARM_SWING_SPEED_MAX = 1.0F;
  private static PunchyConfig.Data DATA = new PunchyConfig.Data();
  // isModEnabled() is queried from several render mixins every frame. Resolve
  // the module toggle at most 20 times per second; this remains responsive to
  // UI changes while avoiding repeated manager lookups and exception guards.
  private static long enabledCacheWindow = Long.MIN_VALUE;
  private static boolean enabledCacheValue;

  private PunchyConfig() {
  }

  public static void load() {
    Path dir = getConfigDirectory().resolve("punchy");
    Path file = dir.resolve("punchy_config.json");
    PunchyConfig.Data loaded = null;

    try {
      Files.createDirectories(dir);
      if (Files.exists(file)) {
        try (FileReader reader = new FileReader(file.toFile())) {
          loaded = (PunchyConfig.Data)GSON.fromJson(reader, PunchyConfig.Data.class);
        }
      }
    } catch (Exception var8) {
    }

    if (loaded == null) {
      loaded = new PunchyConfig.Data();
      write(file, loaded);
    }

    DATA = sanitize(loaded);
  }

  public static boolean renderArmorArmsFP() {
    return DATA != null && DATA.renderArmorArmsFP;
  }

  public static boolean isInteractiveStuffCompatEnabled() {
    return DATA != null && DATA.interactiveStuffCompat;
  }

  public static boolean isBetterCombatCompatEnabled() {
    return DATA != null && DATA.bettercombatCompat;
  }

  public static boolean isSwordBlockingCompatEnabled() {
    return DATA != null && DATA.swordBlockingCompat;
  }

  public static float getAnimationSpeed() {
    return DATA == null ? 5.5F : DATA.animationSpeed;
  }

  public static float getFirstPersonModelHidePitch() {
    return DATA == null ? 60.0F : DATA.firstPersonModelHidePitch;
  }

  public static boolean isFirstPersonModelHideNever() {
    return getFirstPersonModelHidePitch() > 85.0F;
  }

  public static boolean isFirstPersonModelHideEnabled() {
    return DATA == null || DATA.firstPersonModelHideEnabled;
  }

  public static boolean isModEnabled() {
    long window = System.nanoTime() / 50_000_000L;
    if (window == enabledCacheWindow) {
      return enabledCacheValue;
    }
    if (!punchModeActive()) {
      enabledCacheWindow = window;
      enabledCacheValue = false;
      return false;
    }
    enabledCacheWindow = window;
    enabledCacheValue = DATA == null || DATA.enableMod;
    return enabledCacheValue;
  }

  /** Главный рубильник LinkenVisuals: модуль ViewModel включён и в нём включён «Punch Mode». */
  private static boolean punchModeActive() {
    try {
      ru.method.linkenvisuals.LinkenVisuals instance = ru.method.linkenvisuals.LinkenVisuals.getInstance();
      if (instance == null || instance.getModuleManager() == null) {
        return false;
      }
      ru.method.linkenvisuals.modules.impl.render.ViewModel vm =
          instance.getModuleManager().getModule(ru.method.linkenvisuals.modules.impl.render.ViewModel.class);
      if (vm == null || !vm.isToggled()) {
        return false;
      }
      return vm.isPunchModeEnabled();
    } catch (Throwable t) {
      return false;
    }
  }

  public static boolean isTuningEnabled() {
    return DATA != null && DATA.enableTuning;
  }

  public static boolean isItemBlacklisted(ItemStack stack) {
    return DATA != null && DATA.itemBlacklist != null && stack != null && !stack.isEmpty() ? findBlacklistMatch(stack) != null : false;
  }

  public static boolean isItemBlacklistDualHanded(ItemStack stack) {
    if (DATA != null && DATA.blacklistApplyDualHanded != null && stack != null && !stack.isEmpty()) {
      String match = findBlacklistMatch(stack);
      return match == null ? false : Boolean.TRUE.equals(DATA.blacklistApplyDualHanded.get(match));
    } else {
      return false;
    }
  }

  public static boolean isHandBlacklisted(PlayerEntity player, Hand hand) {
    if (player == null) {
      return false;
    } else {
      Hand resolved = hand == null ? Hand.MAIN_HAND : hand;
      ItemStack handStack = player.getStackInHand(resolved);
      if (isItemBlacklisted(handStack)) {
        return true;
      } else {
        Hand opposite = resolved == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND;
        ItemStack oppositeStack = player.getStackInHand(opposite);
        return isItemBlacklistDualHanded(oppositeStack);
      }
    }
  }

  private static boolean matchesBlacklistEntry(String entry, String key, String namespace) {
    if (entry != null && !entry.isBlank()) {
      String trimmed = entry.trim().toLowerCase(Locale.ROOT);
      if (trimmed.endsWith(":")) {
        trimmed = trimmed.substring(0, trimmed.length() - 1);
      }

      if (trimmed.isEmpty()) {
        return false;
      } else {
        boolean hasWildcard = trimmed.indexOf(42) >= 0 || trimmed.indexOf(63) >= 0;
        boolean hasNamespace = trimmed.indexOf(58) >= 0;
        if (hasNamespace) {
          return !hasWildcard ? key.equals(trimmed) : globMatch(trimmed, key);
        } else {
          return !hasWildcard ? namespace.equals(trimmed) : globMatch(trimmed, namespace);
        }
      }
    } else {
      return false;
    }
  }

  private static boolean globMatch(String pattern, String value) {
    if (pattern != null && value != null) {
      StringBuilder regex = new StringBuilder(pattern.length() * 2);

      for (int i = 0; i < pattern.length(); i++) {
        char c = pattern.charAt(i);
        switch (c) {
          case '$':
            regex.append("\\$");
            break;
          case '(':
            regex.append("\\(");
            break;
          case ')':
            regex.append("\\)");
            break;
          case '*':
            regex.append(".*");
            break;
          case '+':
            regex.append("\\+");
            break;
          case '.':
            regex.append("\\.");
            break;
          case '?':
            regex.append('.');
            break;
          case '[':
            regex.append("\\[");
            break;
          case '\\':
            regex.append("\\\\");
            break;
          case ']':
            regex.append("\\]");
            break;
          case '^':
            regex.append("\\^");
            break;
          case '{':
            regex.append("\\{");
            break;
          case '|':
            regex.append("\\|");
            break;
          case '}':
            regex.append("\\}");
            break;
          default:
            regex.append(c);
        }
      }

      return value.matches(regex.toString());
    } else {
      return false;
    }
  }

  public static boolean disableResourcePackModelParts() {
    return DATA != null && DATA.disableResourcePackModelParts;
  }

  public static boolean disableArmPhysics() {
    return DATA != null && DATA.disableArmPhysics;
  }

  public static boolean disableNativeItemPhysics() {
    return DATA != null && DATA.disableNativeItemPhysics;
  }

  public static boolean disableBoatMinecartRaftModels() {
    return DATA != null && (DATA.disableBoatMinecartRaftModels || DATA.interactiveStuffCompat);
  }

  public static boolean disablePistonModels() {
    return DATA != null && (DATA.disablePistonModels || DATA.interactiveStuffCompat);
  }

  public static boolean disableChestModels() {
    return DATA != null && (DATA.disableChestModels || DATA.interactiveStuffCompat);
  }

  public static boolean disableEnchantingTableModels() {
    return DATA != null && (DATA.disableEnchantingTableModels || DATA.interactiveStuffCompat);
  }

  public static boolean disableBoatFirstPersonAnimations() {
    return DATA != null && DATA.disableBoatFirstPersonAnimations;
  }

  public static boolean disableEnhancedFireArmEffects() {
    return DATA != null && DATA.disableEnhancedFireArmEffects;
  }

  public static boolean enableCrawlAnimation() {
    return DATA != null && DATA.enableCrawlAnimation;
  }

  public static boolean enableClimbAnimation() {
    return DATA != null && DATA.enableClimbAnimation;
  }

  public static boolean enableSwimAnimation() {
    return DATA != null && DATA.enableSwimAnimation;
  }

  public static boolean enableElytraFlightAnimation() {
    return DATA == null || DATA.enableElytraFlightAnimation;
  }

  public static boolean enableCustomWalk() {
    return DATA == null || DATA.enableCustomWalk;
  }

  public static boolean enableSprintArmSwing() {
    return DATA == null || DATA.enableSprintArmSwing;
  }

  public static boolean enableFallArmAnimation() {
    return DATA == null || DATA.enableFallArmAnimation;
  }

  public static float getSprintArmSwingIntensity() {
    return DATA == null ? 1.0F : DATA.sprintArmSwingIntensity;
  }

  public static float getSprintArmSwingSpeed() {
    return DATA == null ? 0.0F : DATA.sprintArmSwingSpeed;
  }

  public static boolean enableFreezeShake() {
    return DATA == null || DATA.enableFreezeShake;
  }

  public static boolean enableFreezeArmOverlay() {
    return DATA == null || DATA.enableFreezeArmOverlay;
  }

  public static boolean enableMud() {
    return DATA == null || DATA.enableMud;
  }

  public static boolean enableSweat() {
    return false;
  }

  public static boolean enableBurn() {
    return DATA == null || DATA.enableBurn;
  }

  public static boolean enableParticles() {
    return DATA == null || DATA.enableParticles;
  }

  public static boolean enableModelPartsGlow() {
    return DATA != null && DATA.enableModelPartsGlow;
  }

  public static boolean enableBlurGlowAtDark() {
    return DATA != null && DATA.enableBlurGlowAtDark;
  }

  public static PunchyConfig.Data snapshot() {
    PunchyConfig.Data copy = new PunchyConfig.Data();
    if (DATA != null) {
      copy.renderArmorArmsFP = DATA.renderArmorArmsFP;
      copy.interactiveStuffCompat = DATA.interactiveStuffCompat;
      copy.bettercombatCompat = DATA.bettercombatCompat;
      copy.swordBlockingCompat = DATA.swordBlockingCompat;
      copy.animationSpeed = DATA.animationSpeed;
      copy.enableMod = DATA.enableMod;
      copy.enableTuning = DATA.enableTuning;
      copy.disableResourcePackModelParts = DATA.disableResourcePackModelParts;
      copy.disableArmPhysics = DATA.disableArmPhysics;
      copy.disableNativeItemPhysics = DATA.disableNativeItemPhysics;
      copy.disableBoatMinecartRaftModels = DATA.disableBoatMinecartRaftModels;
      copy.disablePistonModels = DATA.disablePistonModels;
      copy.disableChestModels = DATA.disableChestModels;
      copy.disableEnchantingTableModels = DATA.disableEnchantingTableModels;
      copy.disableBoatFirstPersonAnimations = DATA.disableBoatFirstPersonAnimations;
      copy.disableEnhancedFireArmEffects = DATA.disableEnhancedFireArmEffects;
      copy.enableCrawlAnimation = DATA.enableCrawlAnimation;
      copy.enableClimbAnimation = DATA.enableClimbAnimation;
      copy.enableSwimAnimation = DATA.enableSwimAnimation;
      copy.enableElytraFlightAnimation = DATA.enableElytraFlightAnimation;
      copy.enableCustomWalk = DATA.enableCustomWalk;
      copy.enableSprintArmSwing = DATA.enableSprintArmSwing;
      copy.enableFallArmAnimation = DATA.enableFallArmAnimation;
      copy.sprintArmSwingIntensity = DATA.sprintArmSwingIntensity;
      copy.sprintArmSwingSpeed = DATA.sprintArmSwingSpeed;
      copy.enableFreezeShake = DATA.enableFreezeShake;
      copy.enableFreezeArmOverlay = DATA.enableFreezeArmOverlay;
      copy.enableMud = DATA.enableMud;
      copy.enableSweat = DATA.enableSweat;
      copy.enableBurn = DATA.enableBurn;
      copy.enableParticles = DATA.enableParticles;
      copy.enableModelPartsGlow = DATA.enableModelPartsGlow;
      copy.enableBlurGlowAtDark = DATA.enableBlurGlowAtDark;
      copy.firstPersonModelHideEnabled = DATA.firstPersonModelHideEnabled;
      copy.firstPersonModelHidePitch = DATA.firstPersonModelHidePitch;
      copy.itemBlacklist = DATA.itemBlacklist == null ? new ArrayList<>() : new ArrayList<>(DATA.itemBlacklist);
      copy.blacklistApplyDualHanded = DATA.blacklistApplyDualHanded == null ? new LinkedHashMap<>() : new LinkedHashMap<>(DATA.blacklistApplyDualHanded);
      copy.animationPackSelections = DATA.animationPackSelections == null ? new LinkedHashMap<>() : new LinkedHashMap<>(DATA.animationPackSelections);
      copy.animationPackTypeSelections = DATA.animationPackTypeSelections == null
        ? new LinkedHashMap<>()
        : new LinkedHashMap<>(DATA.animationPackTypeSelections);
      copy.mixSpecificForceOverride = DATA.mixSpecificForceOverride == null ? new LinkedHashMap<>() : new LinkedHashMap<>(DATA.mixSpecificForceOverride);
    }

    return copy;
  }

  public static String getAnimationPackSelection(String animationName) {
    return animationName != null && !animationName.isBlank() && DATA != null && DATA.animationPackSelections != null
      ? DATA.animationPackSelections.get(animationName)
      : null;
  }

  public static void setAnimationPackSelection(String animationName, String optionId) {
    if (animationName != null && !animationName.isBlank()) {
      if (DATA == null) {
        DATA = new PunchyConfig.Data();
      }

      if (DATA.animationPackSelections == null) {
        DATA.animationPackSelections = new LinkedHashMap<>();
      }

      if (optionId != null && !optionId.isBlank()) {
        DATA.animationPackSelections.put(animationName, optionId.trim().toLowerCase(Locale.ROOT));
      } else {
        DATA.animationPackSelections.remove(animationName);
      }

      DATA = sanitize(DATA);
      write(getConfigFile(), DATA);
    }
  }

  public static String getAnimationPackTypeSelection(String slotId, String typeId) {
    return slotId != null && !slotId.isBlank() && typeId != null && !typeId.isBlank() && DATA != null && DATA.animationPackTypeSelections != null
      ? DATA.animationPackTypeSelections.get(slotId + "|" + typeId.trim().toLowerCase(Locale.ROOT))
      : null;
  }

  public static void setAnimationPackTypeSelection(String slotId, String typeId, String optionId) {
    if (slotId != null && !slotId.isBlank() && typeId != null && !typeId.isBlank()) {
      if (DATA == null) {
        DATA = new PunchyConfig.Data();
      }

      if (DATA.animationPackTypeSelections == null) {
        DATA.animationPackTypeSelections = new LinkedHashMap<>();
      }

      String key = slotId + "|" + typeId.trim().toLowerCase(Locale.ROOT);
      if (optionId != null && !optionId.isBlank()) {
        DATA.animationPackTypeSelections.put(key, optionId.trim().toLowerCase(Locale.ROOT));
      } else {
        DATA.animationPackTypeSelections.remove(key);
      }

      DATA = sanitize(DATA);
      write(getConfigFile(), DATA);
    }
  }

  public static void clearAnimationPackTypeSelections(String slotId) {
    if (slotId != null && !slotId.isBlank() && DATA != null && DATA.animationPackTypeSelections != null) {
      String prefix = slotId + "|";
      DATA.animationPackTypeSelections.entrySet().removeIf(entry -> entry != null && entry.getKey() != null && entry.getKey().startsWith(prefix));
      DATA = sanitize(DATA);
      write(getConfigFile(), DATA);
    }
  }

  public static void clearAnimationPackSelections() {
    if (DATA == null) {
      DATA = new PunchyConfig.Data();
    }

    if (DATA.animationPackSelections == null) {
      DATA.animationPackSelections = new LinkedHashMap<>();
    } else {
      DATA.animationPackSelections.clear();
    }

    if (DATA.animationPackTypeSelections == null) {
      DATA.animationPackTypeSelections = new LinkedHashMap<>();
    } else {
      DATA.animationPackTypeSelections.clear();
    }

    if (DATA.mixSpecificForceOverride == null) {
      DATA.mixSpecificForceOverride = new LinkedHashMap<>();
    } else {
      DATA.mixSpecificForceOverride.clear();
    }

    DATA = sanitize(DATA);
    write(getConfigFile(), DATA);
  }

  public static void replaceAnimationPackSelections(Map<String, String> selections, Map<String, String> typeSelections, Map<String, Boolean> forceOverrides) {
    if (DATA == null) {
      DATA = new PunchyConfig.Data();
    }

    DATA.animationPackSelections = selections == null ? new LinkedHashMap<>() : new LinkedHashMap<>(selections);
    DATA.animationPackTypeSelections = typeSelections == null ? new LinkedHashMap<>() : new LinkedHashMap<>(typeSelections);
    DATA.mixSpecificForceOverride = forceOverrides == null ? new LinkedHashMap<>() : new LinkedHashMap<>(forceOverrides);
    DATA = sanitize(DATA);
    write(getConfigFile(), DATA);
  }

  public static boolean isMixSpecificForceOverride(String slotId) {
    return slotId != null && !slotId.isBlank() && DATA != null && DATA.mixSpecificForceOverride != null
      ? Boolean.TRUE.equals(DATA.mixSpecificForceOverride.get(slotId))
      : false;
  }

  public static void setMixSpecificForceOverride(String slotId, boolean forced) {
    if (slotId != null && !slotId.isBlank()) {
      if (DATA == null) {
        DATA = new PunchyConfig.Data();
      }

      if (DATA.mixSpecificForceOverride == null) {
        DATA.mixSpecificForceOverride = new LinkedHashMap<>();
      }

      if (forced) {
        DATA.mixSpecificForceOverride.put(slotId, true);
      } else {
        DATA.mixSpecificForceOverride.remove(slotId);
      }

      DATA = sanitize(DATA);
      write(getConfigFile(), DATA);
    }
  }

  public static void applyAndSave(PunchyConfig.Data data) {
    if (data != null) {
      DATA = sanitize(data);
      write(getConfigFile(), DATA);
    }
  }

  private static void write(Path file, PunchyConfig.Data data) {
    try (FileWriter writer = new FileWriter(file.toFile())) {
      GSON.toJson(data, writer);
    } catch (Exception var7) {
    }
  }

  private static Path getConfigFile() {
    return getConfigDirectory().resolve("punchy").resolve("punchy_config.json");
  }

  private static Path getConfigDirectory() {
    MinecraftClient client = MinecraftClient.getInstance();
    return client != null ? client.runDirectory.toPath().resolve("config") : Path.of("config");
  }

  private static PunchyConfig.Data sanitize(PunchyConfig.Data data) {
    if (data == null) {
      return new PunchyConfig.Data();
    } else {
      data.animationSpeed = MathHelper.clamp(data.animationSpeed, 0.5F, 7.0F);
      data.firstPersonModelHidePitch = MathHelper.clamp(data.firstPersonModelHidePitch, 0.0F, 90.0F);
      data.sprintArmSwingIntensity = MathHelper.clamp(data.sprintArmSwingIntensity, -1.0F, 1.0F);
      data.sprintArmSwingSpeed = MathHelper.clamp(data.sprintArmSwingSpeed, -1.0F, 1.0F);
      if (data.itemBlacklist == null) {
        data.itemBlacklist = new ArrayList<>();
      }

      if (data.blacklistApplyDualHanded == null) {
        data.blacklistApplyDualHanded = new LinkedHashMap<>();
      }

      if (data.animationPackSelections == null) {
        data.animationPackSelections = new LinkedHashMap<>();
      }

      if (data.animationPackTypeSelections == null) {
        data.animationPackTypeSelections = new LinkedHashMap<>();
      }

      if (data.mixSpecificForceOverride == null) {
        data.mixSpecificForceOverride = new LinkedHashMap<>();
      }

      LinkedHashSet<String> normalized = new LinkedHashSet<>();

      for (String entry : data.itemBlacklist) {
        if (entry != null) {
          String trimmed = entry.trim().toLowerCase(Locale.ROOT);
          if (trimmed.endsWith(":")) {
            trimmed = trimmed.substring(0, trimmed.length() - 1);
          }

          if (!trimmed.isEmpty()) {
            normalized.add(trimmed);
          }
        }
      }

      data.itemBlacklist = new ArrayList<>(normalized);
      LinkedHashMap<String, Boolean> normalizedDualInput = new LinkedHashMap<>();

      for (Entry<String, Boolean> entryx : data.blacklistApplyDualHanded.entrySet()) {
        if (entryx != null && entryx.getKey() != null) {
          String key = entryx.getKey().trim().toLowerCase(Locale.ROOT);
          if (key.endsWith(":")) {
            key = key.substring(0, key.length() - 1);
          }

          if (!key.isEmpty()) {
            normalizedDualInput.put(key, Boolean.TRUE.equals(entryx.getValue()));
          }
        }
      }

      LinkedHashMap<String, Boolean> normalizedDual = new LinkedHashMap<>();

      for (String entryxx : data.itemBlacklist) {
        normalizedDual.put(entryxx, Boolean.TRUE.equals(normalizedDualInput.get(entryxx)));
      }

      data.blacklistApplyDualHanded = normalizedDual;
      LinkedHashMap<String, String> normalizedPackSelections = new LinkedHashMap<>();

      for (Entry<String, String> entryxx : data.animationPackSelections.entrySet()) {
        if (entryxx != null && entryxx.getKey() != null && entryxx.getValue() != null) {
          String animation = entryxx.getKey().trim();
          String option = entryxx.getValue().trim().toLowerCase(Locale.ROOT);
          if (!animation.isEmpty() && !option.isEmpty()) {
            normalizedPackSelections.put(animation, option);
          }
        }
      }

      data.animationPackSelections = normalizedPackSelections;
      LinkedHashMap<String, String> normalizedTypePackSelections = new LinkedHashMap<>();

      for (Entry<String, String> entryxxx : data.animationPackTypeSelections.entrySet()) {
        if (entryxxx != null && entryxxx.getKey() != null && entryxxx.getValue() != null) {
          String keyx = entryxxx.getKey().trim().toLowerCase(Locale.ROOT);
          String option = entryxxx.getValue().trim().toLowerCase(Locale.ROOT);
          if (!keyx.isEmpty() && !option.isEmpty() && keyx.contains("|")) {
            normalizedTypePackSelections.put(keyx, option);
          }
        }
      }

      data.animationPackTypeSelections = normalizedTypePackSelections;
      LinkedHashMap<String, Boolean> normalizedSpecificForce = new LinkedHashMap<>();

      for (Entry<String, Boolean> entryxxxx : data.mixSpecificForceOverride.entrySet()) {
        if (entryxxxx != null && entryxxxx.getKey() != null) {
          String keyx = entryxxxx.getKey().trim();
          if (!keyx.isEmpty() && Boolean.TRUE.equals(entryxxxx.getValue())) {
            normalizedSpecificForce.put(keyx, true);
          }
        }
      }

      data.mixSpecificForceOverride = normalizedSpecificForce;
      return data;
    }
  }

  private static String findBlacklistMatch(ItemStack stack) {
    if (DATA != null && DATA.itemBlacklist != null && stack != null && !stack.isEmpty()) {
      Identifier id = Registries.ITEM.getId(stack.getItem());
      if (id == null) {
        return null;
      } else {
        String key = id.toString().toLowerCase(Locale.ROOT);
        String namespace = id.getNamespace().toLowerCase(Locale.ROOT);

        for (String entry : DATA.itemBlacklist) {
          if (matchesBlacklistEntry(entry, key, namespace)) {
            return entry;
          }
        }

        return null;
      }
    } else {
      return null;
    }
  }

  public static final class Data {
    public boolean renderArmorArmsFP = true;
    public boolean interactiveStuffCompat = false;
    @SerializedName(value = "bettercombatCompat", alternate = {"BetterCombatCompat", "betterCombatCompat"})
    public boolean bettercombatCompat = false;
    @SerializedName(value = "swordBlockingCompat", alternate = {"SwordBlockingCompat", "swordblockingCompat"})
    public boolean swordBlockingCompat = false;
    public float animationSpeed = 5.5F;
    public boolean enableMod = true;
    public boolean enableTuning = false;
    public boolean disableResourcePackModelParts = false;
    public boolean disableArmPhysics = false;
    public boolean disableNativeItemPhysics = false;
    public boolean disableBoatMinecartRaftModels = false;
    public boolean disablePistonModels = false;
    public boolean disableChestModels = false;
    public boolean disableEnchantingTableModels = false;
    public boolean disableBoatFirstPersonAnimations = false;
    public boolean disableEnhancedFireArmEffects = false;
    public boolean enableCrawlAnimation = true;
    public boolean enableClimbAnimation = true;
    public boolean enableSwimAnimation = true;
    public boolean enableElytraFlightAnimation = true;
    public boolean enableCustomWalk = true;
    public boolean enableSprintArmSwing = true;
    public boolean enableFallArmAnimation = true;
    public float sprintArmSwingIntensity = 1.0F;
    public float sprintArmSwingSpeed = 0.0F;
    @SerializedName(value = "enableFreezeShake", alternate = "disableFreezeShake")
    public boolean enableFreezeShake = true;
    @SerializedName(value = "enableFreezeArmOverlay", alternate = "disableFreezeArmOverlay")
    public boolean enableFreezeArmOverlay = true;
    public boolean enableMud = true;
    public boolean enableSweat = true;
    public boolean enableBurn = true;
    public boolean enableParticles = true;
    public boolean enableModelPartsGlow = false;
    public boolean enableBlurGlowAtDark = false;
    public boolean firstPersonModelHideEnabled = true;
    public float firstPersonModelHidePitch = 60.0F;
    public List<String> itemBlacklist = new ArrayList<>();
    public Map<String, Boolean> blacklistApplyDualHanded = new LinkedHashMap<>();
    public Map<String, String> animationPackSelections = new LinkedHashMap<>();
    public Map<String, String> animationPackTypeSelections = new LinkedHashMap<>();
    public Map<String, Boolean> mixSpecificForceOverride = new LinkedHashMap<>();

    public Data() {
    }
  }
}
