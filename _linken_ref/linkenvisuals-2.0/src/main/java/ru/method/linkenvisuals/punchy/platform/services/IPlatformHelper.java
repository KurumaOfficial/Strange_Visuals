package ru.method.linkenvisuals.punchy.platform.services;

public interface IPlatformHelper {
  String getPlatformName();

  boolean isModLoaded(String var1);

  default String getModDisplayName(String modId) {
    return modId;
  }

  boolean isDevelopmentEnvironment();
}
