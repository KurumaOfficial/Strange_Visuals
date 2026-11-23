package ru.method.linkenvisuals.punchy.client.render;

import java.util.EnumMap;

public final class EnchantParticleProxyTuning {
  private static final EnumMap<EnchantParticleProxyTuning.Kind, EnchantParticleProxyTuning.Profile> PROFILES_RIGHT = new EnumMap<>(
    EnchantParticleProxyTuning.Kind.class
  );
  private static final EnumMap<EnchantParticleProxyTuning.Kind, EnchantParticleProxyTuning.Profile> PROFILES_LEFT = new EnumMap<>(
    EnchantParticleProxyTuning.Kind.class
  );

  private EnchantParticleProxyTuning() {
  }

  public static EnchantParticleProxyTuning.Profile get(EnchantParticleProxyTuning.Kind kind, boolean left) {
    return (left ? PROFILES_LEFT : PROFILES_RIGHT).get(kind);
  }

  public static void apply(EnchantParticleProxyTuning.Kind kind, boolean left, EnchantParticleProxyTuning.Profile profile) {
    if (kind != null && profile != null) {
      (left ? PROFILES_LEFT : PROFILES_RIGHT).put(kind, profile);
    }
  }

  public static void reset(EnchantParticleProxyTuning.Kind kind, boolean left) {
    if (kind != null) {
      switch (kind) {
        case BOOK:
          EnchantParticleProxyTuning.Profile defaults = new EnchantParticleProxyTuning.Profile(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F);
          (left ? PROFILES_LEFT : PROFILES_RIGHT).put(kind, defaults);
          return;
        default:
          throw new MatchException(null, null);
      }
    }
  }

  static {
    PROFILES_RIGHT.put(EnchantParticleProxyTuning.Kind.BOOK, new EnchantParticleProxyTuning.Profile(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F));
    PROFILES_LEFT.put(EnchantParticleProxyTuning.Kind.BOOK, new EnchantParticleProxyTuning.Profile(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F));
  }

  public static enum Kind {
    BOOK;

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
