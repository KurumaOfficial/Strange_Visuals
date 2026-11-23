package ru.method.linkenvisuals.punchy.client.render;

import java.util.EnumMap;

public final class FluidProxyTuning {
  private static final EnumMap<FluidProxyTuning.Kind, FluidProxyTuning.Profile> PROFILES = new EnumMap<>(FluidProxyTuning.Kind.class);

  private FluidProxyTuning() {
  }

  public static FluidProxyTuning.Profile get(FluidProxyTuning.Kind kind) {
    return PROFILES.get(kind);
  }

  public static void apply(FluidProxyTuning.Kind kind, FluidProxyTuning.Profile profile) {
    if (kind != null && profile != null) {
      PROFILES.put(kind, profile);
    }
  }

  public static void reset(FluidProxyTuning.Kind kind) {
    if (kind != null) {
      switch (kind) {
        case WATER:
        case LAVA:
        case MILK:
          FluidProxyTuning.Profile defaults = new FluidProxyTuning.Profile(0.0F, 0.06F, 0.0F, 0.0F, 0.0F, 0.0F, 0.58F);
          PROFILES.put(kind, defaults);
          return;
        default:
          throw new MatchException(null, null);
      }
    }
  }

  static {
    PROFILES.put(FluidProxyTuning.Kind.WATER, new FluidProxyTuning.Profile(0.0F, 0.06F, 0.0F, 0.0F, 0.0F, 0.0F, 0.58F));
    PROFILES.put(FluidProxyTuning.Kind.LAVA, new FluidProxyTuning.Profile(0.0F, 0.06F, 0.0F, 0.0F, 0.0F, 0.0F, 0.58F));
    PROFILES.put(FluidProxyTuning.Kind.MILK, new FluidProxyTuning.Profile(0.0F, 0.06F, 0.0F, 0.0F, 0.0F, 0.0F, 0.58F));
  }

  public static enum Kind {
    WATER,
    LAVA,
    MILK;

    private Kind() {
    }
  }

  public static final class Profile {
    public float offX;
    public float offY;
    public float offZ;
    public float rotX;
    public float rotY;
    public float rotZ;
    public float scale;

    public Profile(float offX, float offY, float offZ, float rotX, float rotY, float rotZ, float scale) {
      this.offX = offX;
      this.offY = offY;
      this.offZ = offZ;
      this.rotX = rotX;
      this.rotY = rotY;
      this.rotZ = rotZ;
      this.scale = scale;
    }
  }
}
