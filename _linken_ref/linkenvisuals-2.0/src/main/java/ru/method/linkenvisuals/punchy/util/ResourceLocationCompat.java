package ru.method.linkenvisuals.punchy.util;

import net.minecraft.util.Identifier;

public final class ResourceLocationCompat {
  private ResourceLocationCompat() {
  }

  public static Identifier fromNamespaceAndPath(String namespace, String path) {
    return Identifier.of(namespace, path);
  }
}
