package ru.method.linkenvisuals.punchy.client.render;

import java.util.EnumMap;

public final class PaddleProxyTuning {
  private static final EnumMap<PaddleProxyTuning.Kind, PaddleProxyTuning.Profile> RIGHT = new EnumMap<>(PaddleProxyTuning.Kind.class);
  private static final EnumMap<PaddleProxyTuning.Kind, PaddleProxyTuning.Profile> LEFT = new EnumMap<>(PaddleProxyTuning.Kind.class);

  private PaddleProxyTuning() {
  }

  public static PaddleProxyTuning.Profile get(PaddleProxyTuning.Kind kind, boolean leftHand) {
    return leftHand ? LEFT.get(kind) : RIGHT.get(kind);
  }

  public static void apply(PaddleProxyTuning.Kind kind, boolean leftHand, PaddleProxyTuning.Profile profile) {
    if (kind != null && profile != null) {
      if (leftHand) {
        LEFT.put(kind, profile);
      } else {
        RIGHT.put(kind, profile);
      }
    }
  }

  public static void reset(PaddleProxyTuning.Kind kind, boolean leftHand) {
    if (kind != null) {
      PaddleProxyTuning.Profile defaults = new PaddleProxyTuning.Profile(0.0F, -0.2F, -0.2F, -10.0F, 20.0F, 0.0F, 0.35F);
      apply(kind, leftHand, leftHand ? mirror(defaults) : defaults);
    }
  }

  public static PaddleProxyTuning.Profile mirror(PaddleProxyTuning.Profile src) {
    return new PaddleProxyTuning.Profile(-src.offX, src.offY, src.offZ, src.rotX, -src.rotY, -src.rotZ, src.scale);
  }

  static {
    PaddleProxyTuning.Profile base = new PaddleProxyTuning.Profile(0.0F, -0.2F, -0.2F, -10.0F, 20.0F, 0.0F, 0.35F);
    RIGHT.put(PaddleProxyTuning.Kind.BOAT, base);
    RIGHT.put(PaddleProxyTuning.Kind.RAFT, base);
    LEFT.put(PaddleProxyTuning.Kind.BOAT, mirror(base));
    LEFT.put(PaddleProxyTuning.Kind.RAFT, mirror(base));
  }

  public static enum Kind {
    BOAT,
    RAFT;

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
