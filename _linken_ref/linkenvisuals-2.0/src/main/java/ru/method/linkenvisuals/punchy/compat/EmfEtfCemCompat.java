package ru.method.linkenvisuals.punchy.compat;

import java.util.EnumSet;
import java.util.Locale;
import java.util.Map;
import net.minecraft.block.AbstractChestBlock;
import net.minecraft.block.Block;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.TrappedChestBlock;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import ru.method.linkenvisuals.punchy.platform.Services;

public final class EmfEtfCemCompat {
  private static final String[] EMF_IDS = new String[]{"entity_model_features", "emf"};
  private static final String[] ETF_IDS = new String[]{"entity_texture_features", "etf"};
  private static final String[] CEM_IDS = new String[]{"cem"};
  private static final String[] CEM_PATHS = new String[]{"emf/cem", "optifine/cem", "cem"};
  private static final String[] ETF_PATHS = new String[]{"etf", "optifine/random/entity", "optifine/emissive"};
  private static final EnumSet<EmfEtfCemCompat.ProxyPhysicsTarget> DISABLED = EnumSet.noneOf(EmfEtfCemCompat.ProxyPhysicsTarget.class);
  private static boolean ACTIVE;

  private EmfEtfCemCompat() {
  }

  public static void onResourceReload(ResourceManager manager) {
    DISABLED.clear();
    ACTIVE = isAnyModLoaded();
    if (ACTIVE && manager != null) {
      for (String path : CEM_PATHS) {
        scan(manager, path, true);
      }

      if (isEtfLoaded()) {
        for (String path : ETF_PATHS) {
          scan(manager, path, false);
        }
      }
    }
  }

  public static boolean disableProxyPhysics(EmfEtfCemCompat.ProxyPhysicsTarget target) {
    return ACTIVE && DISABLED.contains(target);
  }

  public static EmfEtfCemCompat.ProxyPhysicsTarget resolveChestTarget(Block block) {
    if (block instanceof EnderChestBlock) {
      return EmfEtfCemCompat.ProxyPhysicsTarget.ENDER_CHEST;
    } else if (block instanceof TrappedChestBlock) {
      return EmfEtfCemCompat.ProxyPhysicsTarget.TRAPPED_CHEST;
    } else {
      return block instanceof AbstractChestBlock ? EmfEtfCemCompat.ProxyPhysicsTarget.CHEST : null;
    }
  }

  private static boolean isAnyModLoaded() {
    return isEmfLoaded() || isEtfLoaded() || isCemLoaded();
  }

  private static boolean isEmfLoaded() {
    return isAnyLoaded(EMF_IDS);
  }

  private static boolean isEtfLoaded() {
    return isAnyLoaded(ETF_IDS);
  }

  private static boolean isCemLoaded() {
    return isAnyLoaded(CEM_IDS);
  }

  private static boolean isAnyLoaded(String[] ids) {
    if (ids != null && ids.length != 0) {
      for (String id : ids) {
        if (id != null && !id.isBlank() && Services.PLATFORM.isModLoaded(id)) {
          return true;
        }
      }

      return false;
    } else {
      return false;
    }
  }

  private static void scan(ResourceManager manager, String searchPath, boolean modelFilesOnly) {
    Map<Identifier, Resource> found = manager.findResources(searchPath, idx -> true);
    if (found != null && !found.isEmpty()) {
      for (Identifier id : found.keySet()) {
        if (id != null) {
          String path = id.getPath();
          if (path != null) {
            String normalized = path.toLowerCase(Locale.ROOT);
            if (matchesExtension(normalized, modelFilesOnly)) {
              registerMatch(normalized);
            }
          }
        }
      }
    }
  }

  private static boolean matchesExtension(String path, boolean modelFilesOnly) {
    return !path.endsWith(".jem") && !path.endsWith(".jpm") ? !modelFilesOnly && (path.endsWith(".properties") || path.endsWith(".png")) : true;
  }

  private static void registerMatch(String path) {
    String name = stripExtension(fileName(path));
    if (!name.isEmpty()) {
      if (containsAny(name, "ender_chest")) {
        DISABLED.add(EmfEtfCemCompat.ProxyPhysicsTarget.ENDER_CHEST);
      }

      if (containsAny(name, "trapped_chest", "trapped_chest_left", "trapped_chest_right")) {
        DISABLED.add(EmfEtfCemCompat.ProxyPhysicsTarget.TRAPPED_CHEST);
      }

      if (containsAny(name, "chest", "chest_left", "chest_right")) {
        DISABLED.add(EmfEtfCemCompat.ProxyPhysicsTarget.CHEST);
      }

      if (containsAny(name, "enchanting_table", "enchantment_table")) {
        DISABLED.add(EmfEtfCemCompat.ProxyPhysicsTarget.ENCHANTING_TABLE);
      }

      if (containsAny(name, "piston", "sticky_piston")) {
        DISABLED.add(EmfEtfCemCompat.ProxyPhysicsTarget.PISTON);
      }
    }
  }

  private static boolean containsAny(String name, String... tokens) {
    if (tokens != null && tokens.length != 0) {
      for (String token : tokens) {
        if (token != null && !token.isBlank() && name.contains(token)) {
          return true;
        }
      }

      return false;
    } else {
      return false;
    }
  }

  private static String fileName(String path) {
    int slash = path.lastIndexOf(47);
    return slash >= 0 ? path.substring(slash + 1) : path;
  }

  private static String stripExtension(String name) {
    int dot = name.lastIndexOf(46);
    return dot >= 0 ? name.substring(0, dot) : name;
  }

  public static enum ProxyPhysicsTarget {
    ENCHANTING_TABLE,
    PISTON,
    CHEST,
    TRAPPED_CHEST,
    ENDER_CHEST;

    private ProxyPhysicsTarget() {
    }
  }
}
