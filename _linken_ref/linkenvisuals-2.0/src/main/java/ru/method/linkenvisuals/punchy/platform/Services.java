package ru.method.linkenvisuals.punchy.platform;

import ru.method.linkenvisuals.punchy.platform.services.IClientPlatform;
import ru.method.linkenvisuals.punchy.platform.services.IPlatformHelper;

/** ПОРТ: ServiceLoader заменён прямой инстанциацией — мы всегда на Fabric, META-INF/services не тащим. */
public final class Services {
  public static final IPlatformHelper PLATFORM = new FabricPlatformHelper();
  public static final IClientPlatform CLIENT = new FabricClientPlatform();

  private Services() {
  }
}
