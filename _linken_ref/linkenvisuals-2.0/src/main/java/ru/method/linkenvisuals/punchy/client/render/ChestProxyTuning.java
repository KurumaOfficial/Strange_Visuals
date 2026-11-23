package ru.method.linkenvisuals.punchy.client.render;

import java.util.EnumMap;

public final class ChestProxyTuning {
  private static final EnumMap<ChestProxyTuning.Kind, ChestProxyTuning.Profile> PROFILES = new EnumMap<>(ChestProxyTuning.Kind.class);

  private ChestProxyTuning() {
  }

  public static ChestProxyTuning.Profile get(ChestProxyTuning.Kind kind) {
    return PROFILES.get(kind);
  }

  public static void apply(ChestProxyTuning.Kind kind, ChestProxyTuning.Profile profile) {
    if (kind != null && profile != null) {
      PROFILES.put(kind, profile);
    }
  }

  public static void reset(ChestProxyTuning.Kind kind) {
    if (kind != null) {
      ChestProxyTuning.Profile defaults = switch (kind) {
        case BOAT -> new ChestProxyTuning.Profile(0.0F, 0.12F, -0.08F, 0.0F, 0.0F, 0.0F, 0.75F);
        case RAFT -> new ChestProxyTuning.Profile(0.0F, 0.12F, -0.08F, 0.0F, 0.0F, 0.0F, 0.75F);
        case MINECART -> new ChestProxyTuning.Profile(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.75F);
      };
      PROFILES.put(kind, defaults);
    }
  }

  static {
    PROFILES.put(ChestProxyTuning.Kind.BOAT, new ChestProxyTuning.Profile(0.0F, 0.12F, -0.08F, 0.0F, 0.0F, 0.0F, 0.75F));
    PROFILES.put(ChestProxyTuning.Kind.RAFT, new ChestProxyTuning.Profile(0.0F, 0.12F, -0.08F, 0.0F, 0.0F, 0.0F, 0.75F));
    PROFILES.put(ChestProxyTuning.Kind.MINECART, new ChestProxyTuning.Profile(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.75F));
  }

  public static enum Kind {
    BOAT,
    RAFT,
    MINECART;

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
