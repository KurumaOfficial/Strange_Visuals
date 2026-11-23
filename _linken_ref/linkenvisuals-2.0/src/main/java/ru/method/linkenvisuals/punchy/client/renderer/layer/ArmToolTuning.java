package ru.method.linkenvisuals.punchy.client.renderer.layer;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public final class ArmToolTuning {
  private static ArmToolTuning.Profile RIGHT_GLOBAL;
  private static ArmToolTuning.Profile LEFT_GLOBAL;
  private static final EnumMap<PlayerArmModelLayer.ToolKind, ArmToolTuning.Profile> PROFILES_RIGHT = new EnumMap<>(PlayerArmModelLayer.ToolKind.class);
  private static final EnumMap<PlayerArmModelLayer.ToolKind, ArmToolTuning.Profile> PROFILES_LEFT = new EnumMap<>(PlayerArmModelLayer.ToolKind.class);
  private static final EnumMap<PlayerArmModelLayer.ToolKind, ArmToolTuning.TransformOverride> OVERRIDES_RIGHT = new EnumMap<>(
    PlayerArmModelLayer.ToolKind.class
  );
  private static final EnumMap<PlayerArmModelLayer.ToolKind, ArmToolTuning.TransformOverride> OVERRIDES_LEFT = new EnumMap<>(PlayerArmModelLayer.ToolKind.class);
  private static final Map<Identifier, ArmToolTuning.SpecificEntry> ITEM_SPECIFICS = new HashMap<>();
  private static final EnumMap<PlayerArmModelLayer.ToolKind, Boolean> ATTACHED_RIGHT = new EnumMap<>(PlayerArmModelLayer.ToolKind.class);
  private static final EnumMap<PlayerArmModelLayer.ToolKind, Boolean> ATTACHED_LEFT = new EnumMap<>(PlayerArmModelLayer.ToolKind.class);

  private ArmToolTuning() {
  }

  public static void resetDefaults() {
    RIGHT_GLOBAL = new ArmToolTuning.Profile(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
    LEFT_GLOBAL = RIGHT_GLOBAL.mirror();
    PROFILES_RIGHT.clear();
    PROFILES_LEFT.clear();
    OVERRIDES_RIGHT.clear();
    OVERRIDES_LEFT.clear();
    ATTACHED_RIGHT.clear();
    ATTACHED_LEFT.clear();

    for (PlayerArmModelLayer.ToolKind kind : PlayerArmModelLayer.ToolKind.values()) {
      PROFILES_RIGHT.put(kind, copyProfile(RIGHT_GLOBAL));
      PROFILES_LEFT.put(kind, copyProfile(LEFT_GLOBAL));
      OVERRIDES_RIGHT.put(kind, new ArmToolTuning.TransformOverride());
      OVERRIDES_LEFT.put(kind, new ArmToolTuning.TransformOverride());
      ATTACHED_RIGHT.put(kind, true);
      ATTACHED_LEFT.put(kind, true);
    }

    ITEM_SPECIFICS.clear();
  }

  public static boolean isKindAttached(PlayerArmModelLayer.ToolKind kind, boolean left) {
    return kind == null ? true : (left ? ATTACHED_LEFT : ATTACHED_RIGHT).getOrDefault(kind, true);
  }

  public static void markKindDetached(PlayerArmModelLayer.ToolKind kind, boolean left) {
    if (kind != null) {
      (left ? ATTACHED_LEFT : ATTACHED_RIGHT).put(kind, false);
    }
  }

  public static void markKindAttached(PlayerArmModelLayer.ToolKind kind, boolean left) {
    if (kind != null) {
      (left ? ATTACHED_LEFT : ATTACHED_RIGHT).put(kind, true);
      refreshKind(kind, left);
    }
  }

  public static ArmToolTuning.Profile get(PlayerArmModelLayer.ToolKind kind, boolean left) {
    return kind == null ? getGlobal(left) : (left ? PROFILES_LEFT : PROFILES_RIGHT).get(kind);
  }

  public static ArmToolTuning.Profile getGlobal(boolean left) {
    return left ? LEFT_GLOBAL : RIGHT_GLOBAL;
  }

  public static void apply(PlayerArmModelLayer.ToolKind kind, boolean left, ArmToolTuning.Profile p) {
    if (p != null) {
      if (kind == null) {
        applyGlobal(left, p);
      } else {
        ArmToolTuning.Profile dst = get(kind, left);
        if (dst != null) {
          dst.copyFrom(p);
          commitKind(kind, left);
        }
      }
    }
  }

  public static void applyGlobal(boolean left, ArmToolTuning.Profile p) {
    if (p != null) {
      getGlobal(left).copyFrom(p);
      refresh(left);
    }
  }

  public static void commitGlobal(boolean left) {
    refresh(left);
  }

  public static ArmToolTuning.Profile snapshot(PlayerArmModelLayer.ToolKind kind, boolean left) {
    ArmToolTuning.Profile s = get(kind, left);
    return copyProfile(s);
  }

  public static ArmToolTuning.Profile snapshotGlobal(boolean left) {
    return snapshot(null, left);
  }

  private static ArmToolTuning.Profile copyProfile(ArmToolTuning.Profile src) {
    return new ArmToolTuning.Profile(src.scale, src.offX, src.offY, src.offZ, src.rotX, src.rotY, src.rotZ);
  }

  public static void commitKind(PlayerArmModelLayer.ToolKind kind, boolean left) {
    ArmToolTuning.Profile base = getGlobal(left);
    ArmToolTuning.Profile dst = get(kind, left);
    ArmToolTuning.TransformOverride override = getOverride(kind, left);
    override.scale = dst.scale - base.scale;
    override.offX = dst.offX - base.offX;
    override.offY = dst.offY - base.offY;
    override.offZ = dst.offZ - base.offZ;
    override.rotX = dst.rotX;
    override.rotY = dst.rotY;
    override.rotZ = dst.rotZ;
  }

  private static ArmToolTuning.TransformOverride getOverride(PlayerArmModelLayer.ToolKind kind, boolean left) {
    return (left ? OVERRIDES_LEFT : OVERRIDES_RIGHT).get(kind);
  }

  private static void refresh(boolean left) {
    for (PlayerArmModelLayer.ToolKind kind : PlayerArmModelLayer.ToolKind.values()) {
      refreshKind(kind, left);
    }
  }

  private static void refreshKind(PlayerArmModelLayer.ToolKind kind, boolean left) {
    ArmToolTuning.Profile dst = get(kind, left);
    ArmToolTuning.Profile base = getGlobal(left);
    if (dst != null && base != null) {
      if (isKindAttached(kind, left)) {
        dst.copyFrom(base);
      } else {
        ArmToolTuning.TransformOverride override = getOverride(kind, left);
        if (override != null) {
          dst.scale = base.scale + override.scale;
          dst.offX = base.offX + override.offX;
          dst.offY = base.offY + override.offY;
          dst.offZ = base.offZ + override.offZ;
          dst.rotX = override.rotX;
          dst.rotY = override.rotY;
          dst.rotZ = override.rotZ;
        }
      }
    }
  }

  private static void refreshSpecifics(boolean left) {
    ITEM_SPECIFICS.values().forEach(entry -> refreshSpecificEntry(entry, left));
  }

  private static void refreshSpecifics(PlayerArmModelLayer.ToolKind kind, boolean left) {
    ITEM_SPECIFICS.values().forEach(entry -> {
      if (entry != null && entry.kind == kind) {
        refreshSpecificEntry(entry, left);
      }
    });
  }

  private static ArmToolTuning.Profile getSpecificBase(boolean left) {
    ArmToolTuning.Profile global = getGlobal(left);
    return global == null
      ? new ArmToolTuning.Profile(1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F)
      : new ArmToolTuning.Profile(global.scale, global.offX, global.offY, global.offZ, 0.0F, 0.0F, 0.0F);
  }

  private static void refreshSpecificEntry(ArmToolTuning.SpecificEntry entry, boolean left) {
    if (entry != null) {
      ArmToolTuning.Profile dst = entry.get(left);
      if (dst != null) {
        ArmToolTuning.Profile base = getSpecificBase(left);
        if (base != null) {
          ArmToolTuning.TransformOverride override = entry.getOverride(left);
          dst.scale = base.scale + override.scale;
          dst.offX = base.offX + override.offX;
          dst.offY = base.offY + override.offY;
          dst.offZ = base.offZ + override.offZ;
          dst.rotX = override.rotX;
          dst.rotY = override.rotY;
          dst.rotZ = override.rotZ;
        }
      }
    }
  }

  public static void commitSpecific(Identifier id, boolean left) {
    if (id != null) {
      ArmToolTuning.SpecificEntry entry = ITEM_SPECIFICS.get(id);
      if (entry != null) {
        ArmToolTuning.Profile profile = entry.get(left);
        if (profile != null) {
          ArmToolTuning.Profile base = getSpecificBase(left);
          if (base != null) {
            ArmToolTuning.TransformOverride override = entry.getOverride(left);
            override.scale = profile.scale - base.scale;
            override.offX = profile.offX - base.offX;
            override.offY = profile.offY - base.offY;
            override.offZ = profile.offZ - base.offZ;
            override.rotX = profile.rotX;
            override.rotY = profile.rotY;
            override.rotZ = profile.rotZ;
            refreshSpecificEntry(entry, left);
            pruneSpecificEntry(id);
          }
        }
      }
    }
  }

  private static Identifier idFor(ItemStack stack) {
    return stack != null && !stack.isEmpty() ? Registries.ITEM.getId(stack.getItem()) : null;
  }

  public static ArmToolTuning.Profile resolveProfile(ItemStack stack, PlayerArmModelLayer.ToolKind kind, boolean left) {
    Identifier id = idFor(stack);
    if (id != null) {
      ArmToolTuning.SpecificEntry entry = ITEM_SPECIFICS.get(id);
      if (entry != null) {
        ArmToolTuning.Profile profile = entry.get(left);
        if (profile != null) {
          refreshSpecificEntry(entry, left);
          return profile;
        }
      }
    }

    return get(kind, left);
  }

  public static boolean hasSpecificProfile(ItemStack stack, boolean left) {
    Identifier id = idFor(stack);
    if (id == null) {
      return false;
    } else {
      ArmToolTuning.SpecificEntry entry = ITEM_SPECIFICS.get(id);
      return entry != null && entry.get(left) != null;
    }
  }

  public static void applySpecific(Identifier id, PlayerArmModelLayer.ToolKind kind, ArmToolTuning.Profile right, ArmToolTuning.Profile left) {
    if (id != null && kind != null) {
      if (right == null && left == null) {
        ITEM_SPECIFICS.remove(id);
      } else {
        ArmToolTuning.SpecificEntry entry = ITEM_SPECIFICS.computeIfAbsent(id, key -> new ArmToolTuning.SpecificEntry(kind));
        entry.kind = kind;
        entry.right = right != null ? copyProfile(right) : null;
        entry.left = left != null ? copyProfile(left) : null;
        if (entry.right != null) {
          ArmToolTuning.Profile base = getSpecificBase(false);
          if (base != null) {
            entry.rightOverride.scale = entry.right.scale - base.scale;
            entry.rightOverride.offX = entry.right.offX - base.offX;
            entry.rightOverride.offY = entry.right.offY - base.offY;
            entry.rightOverride.offZ = entry.right.offZ - base.offZ;
            entry.rightOverride.rotX = entry.right.rotX;
            entry.rightOverride.rotY = entry.right.rotY;
            entry.rightOverride.rotZ = entry.right.rotZ;
          }

          refreshSpecificEntry(entry, false);
        }

        if (entry.left != null) {
          ArmToolTuning.Profile base = getSpecificBase(true);
          if (base != null) {
            entry.leftOverride.scale = entry.left.scale - base.scale;
            entry.leftOverride.offX = entry.left.offX - base.offX;
            entry.leftOverride.offY = entry.left.offY - base.offY;
            entry.leftOverride.offZ = entry.left.offZ - base.offZ;
            entry.leftOverride.rotX = entry.left.rotX;
            entry.leftOverride.rotY = entry.left.rotY;
            entry.leftOverride.rotZ = entry.left.rotZ;
          }

          refreshSpecificEntry(entry, true);
        }

        pruneSpecificEntry(id);
      }
    }
  }

  public static ArmToolTuning.Profile getSpecificProfile(Identifier id, PlayerArmModelLayer.ToolKind kind, boolean left) {
    if (id == null) {
      return null;
    } else {
      ArmToolTuning.SpecificEntry entry = ITEM_SPECIFICS.computeIfAbsent(id, key -> new ArmToolTuning.SpecificEntry(kind));
      if (entry.kind == null) {
        entry.kind = kind;
      }

      ArmToolTuning.Profile profile = entry.get(left);
      if (profile == null) {
        ArmToolTuning.Profile seed = kind != null ? snapshot(kind, left) : getSpecificBase(left);
        profile = seed != null ? copyProfile(seed) : copyProfile(getSpecificBase(left));
        entry.set(left, profile);
        commitSpecific(id, left);
      } else {
        refreshSpecificEntry(entry, left);
      }

      return profile;
    }
  }

  public static Map<Identifier, ArmToolTuning.SpecificSnapshot> snapshotSpecifics() {
    Map<Identifier, ArmToolTuning.SpecificSnapshot> copy = new HashMap<>();
    ITEM_SPECIFICS.forEach(
      (id, entry) -> {
        refreshSpecificEntry(entry, false);
        refreshSpecificEntry(entry, true);
        copy.put(
          id,
          new ArmToolTuning.SpecificSnapshot(
            entry.kind, entry.right != null ? copyProfile(entry.right) : null, entry.left != null ? copyProfile(entry.left) : null
          )
        );
      }
    );
    return copy;
  }

  public static void clearSpecificOverride(Identifier id) {
    if (id != null) {
      ITEM_SPECIFICS.remove(id);
    }
  }

  public static void clearSpecifics() {
    ITEM_SPECIFICS.clear();
  }

  private static void pruneSpecificEntry(Identifier id) {
    ArmToolTuning.SpecificEntry entry = ITEM_SPECIFICS.get(id);
    if (entry != null) {
      if (entry.right == null && entry.left == null) {
        ITEM_SPECIFICS.remove(id);
      }
    }
  }

  private static boolean profileMatchesBase(ArmToolTuning.Profile profile, ArmToolTuning.Profile base) {
    return profile != null && base != null
      ? nearlyEqual(profile.scale, base.scale)
        && nearlyEqual(profile.offX, base.offX)
        && nearlyEqual(profile.offY, base.offY)
        && nearlyEqual(profile.offZ, base.offZ)
        && nearlyEqual(profile.rotX, base.rotX)
        && nearlyEqual(profile.rotY, base.rotY)
        && nearlyEqual(profile.rotZ, base.rotZ)
      : false;
  }

  private static boolean nearlyEqual(float a, float b) {
    return Math.abs(a - b) <= 1.0E-6F;
  }

  static {
    resetDefaults();
  }

  public static final class Profile {
    public float scale;
    public float offX;
    public float offY;
    public float offZ;
    public float rotX;
    public float rotY;
    public float rotZ;

    public Profile(float scale, float offX, float offY, float offZ, float rotX, float rotY, float rotZ) {
      this.scale = scale;
      this.offX = offX;
      this.offY = offY;
      this.offZ = offZ;
      this.rotX = rotX;
      this.rotY = rotY;
      this.rotZ = rotZ;
    }

    public ArmToolTuning.Profile mirror() {
      return new ArmToolTuning.Profile(this.scale, -this.offX, this.offY, this.offZ, this.rotX, -this.rotY, -this.rotZ);
    }

    public void copyFrom(ArmToolTuning.Profile other) {
      this.scale = other.scale;
      this.offX = other.offX;
      this.offY = other.offY;
      this.offZ = other.offZ;
      this.rotX = other.rotX;
      this.rotY = other.rotY;
      this.rotZ = other.rotZ;
    }
  }

  public static final class SpecificEntry {
    PlayerArmModelLayer.ToolKind kind;
    ArmToolTuning.Profile right;
    ArmToolTuning.Profile left;
    ArmToolTuning.TransformOverride rightOverride = new ArmToolTuning.TransformOverride();
    ArmToolTuning.TransformOverride leftOverride = new ArmToolTuning.TransformOverride();

    SpecificEntry(PlayerArmModelLayer.ToolKind kind) {
      this.kind = kind;
    }

    ArmToolTuning.Profile get(boolean leftHand) {
      return leftHand ? this.left : this.right;
    }

    void set(boolean leftHand, ArmToolTuning.Profile profile) {
      if (leftHand) {
        this.left = profile;
      } else {
        this.right = profile;
      }
    }

    ArmToolTuning.TransformOverride getOverride(boolean leftHand) {
      return leftHand ? this.leftOverride : this.rightOverride;
    }

    public PlayerArmModelLayer.ToolKind kind() {
      return this.kind;
    }

    public ArmToolTuning.Profile right() {
      return this.right;
    }

    public ArmToolTuning.Profile left() {
      return this.left;
    }
  }

  public static final class SpecificSnapshot {
    private final PlayerArmModelLayer.ToolKind kind;
    private final ArmToolTuning.Profile right;
    private final ArmToolTuning.Profile left;

    public SpecificSnapshot(PlayerArmModelLayer.ToolKind kind, ArmToolTuning.Profile right, ArmToolTuning.Profile left) {
      this.kind = kind;
      this.right = right;
      this.left = left;
    }

    public PlayerArmModelLayer.ToolKind kind() {
      return this.kind;
    }

    public ArmToolTuning.Profile right() {
      return this.right;
    }

    public ArmToolTuning.Profile left() {
      return this.left;
    }
  }

  private static final class TransformOverride {
    float scale;
    float offX;
    float offY;
    float offZ;
    float rotX;
    float rotY;
    float rotZ;

    private TransformOverride() {
    }

    void set(ArmToolTuning.Profile base, ArmToolTuning.Profile target) {
      this.scale = target.scale - base.scale;
      this.offX = target.offX - base.offX;
      this.offY = target.offY - base.offY;
      this.offZ = target.offZ - base.offZ;
      this.rotX = target.rotX - base.rotX;
      this.rotY = target.rotY - base.rotY;
      this.rotZ = target.rotZ - base.rotZ;
    }
  }
}
