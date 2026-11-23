package ru.method.linkenvisuals.punchy.platform;

import net.fabricmc.loader.api.FabricLoader;
import ru.method.linkenvisuals.punchy.platform.services.IPlatformHelper;

public class FabricPlatformHelper implements IPlatformHelper {
  public FabricPlatformHelper() {
  }

  @Override
  public String getPlatformName() {
    return "Fabric";
  }

  @Override
  public boolean isModLoaded(String modId) {
    return FabricLoader.getInstance().isModLoaded(modId);
  }

  @Override
  public String getModDisplayName(String modId) {
    return modId != null && !modId.isBlank()
      ? FabricLoader.getInstance()
        .getModContainer(modId)
        .map(container -> container.getMetadata().getName())
        .filter(name -> name != null && !name.isBlank())
        .orElse(modId)
      : "";
  }

  @Override
  public boolean isDevelopmentEnvironment() {
    return FabricLoader.getInstance().isDevelopmentEnvironment();
  }
}
