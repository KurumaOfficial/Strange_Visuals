package ru.method.linkenvisuals.punchy.client.tuning;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.client.MinecraftClient;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;

public final class TuningProfileManager {
  private static final String EXT = ".json";
  private static final String ACTIVE_PROFILE_FILE = ".active_profile";

  private TuningProfileManager() {
  }

  static List<String> listProfiles() {
    List<String> out = new ArrayList<>();
    Path dir = profilesDir();

    try {
      Files.createDirectories(dir);

      try (Stream<Path> stream = Files.list(dir)) {
        stream.filter(x$0 -> Files.isRegularFile(x$0))
          .map(path -> path.getFileName().toString())
          .filter(name -> name.toLowerCase().endsWith(".json"))
          .map(name -> name.substring(0, name.length() - ".json".length()))
          .sorted(Comparator.naturalOrder())
          .forEach(out::add);
      }
    } catch (IOException var7) {
    }

    return out;
  }

  static boolean saveCurrentAs(String name) {
    String safe = sanitizeName(name);
    if (safe.isEmpty()) {
      return false;
    } else {
      Path target = profilePath(safe);

      try {
        Files.createDirectories(target.getParent());
        boolean saved = PunchyTuningConfig.saveCurrentProfileDeltaToFile(target);
        return !saved ? false : activateProfile(safe, true);
      } catch (IOException var5) {
        return false;
      }
    }
  }

  static boolean loadProfile(String name) {
    String safe = sanitizeName(name);
    if (safe.isEmpty()) {
      return false;
    } else {
      Path source = profilePath(safe);
      return Files.isRegularFile(source) && activateProfile(safe, true);
    }
  }

  static boolean deleteProfile(String name) {
    String safe = sanitizeName(name);
    if (safe.isEmpty()) {
      return false;
    } else {
      try {
        boolean deleted = Files.deleteIfExists(profilePath(safe));
        if (deleted) {
          Files.deleteIfExists(activeProfilePath());
        }

        return deleted;
      } catch (IOException var3) {
        return false;
      }
    }
  }

  static boolean importProfile(Path source, String targetName) {
    if (source != null && Files.isRegularFile(source)) {
      String fallback = source.getFileName() == null ? "" : source.getFileName().toString();
      if (fallback.toLowerCase().endsWith(".json")) {
        fallback = fallback.substring(0, fallback.length() - ".json".length());
      }

      String safe = sanitizeName(targetName != null && !targetName.isBlank() ? targetName : fallback);
      if (safe.isEmpty()) {
        return false;
      } else {
        Path target = profilePath(safe);

        try {
          Files.createDirectories(target.getParent());
          Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
          return activateProfile(safe, true);
        } catch (IOException var6) {
          return false;
        }
      }
    } else {
      return false;
    }
  }

  public static String getActiveProfileName() {
    Path marker = activeProfilePath();

    try {
      if (!Files.isRegularFile(marker)) {
        return null;
      } else {
        String raw = Files.readString(marker).trim();
        String safe = sanitizeName(raw);
        return safe.isEmpty() ? null : safe;
      }
    } catch (IOException var3) {
      return null;
    }
  }

  public static Path getActiveProfileFilePath() {
    String active = getActiveProfileName();
    if (active != null && !active.isBlank()) {
      Path source = profilePath(active);
      if (Files.isRegularFile(source)) {
        return source;
      } else {
        try {
          Files.deleteIfExists(activeProfilePath());
        } catch (IOException var3) {
        }

        return null;
      }
    } else {
      return null;
    }
  }

  private static String sanitizeName(String raw) {
    if (raw == null) {
      return "";
    } else {
      String cleaned = raw.trim().replaceAll("[^a-zA-Z0-9._-]", "_");

      while (cleaned.startsWith(".")) {
        cleaned = cleaned.substring(1);
      }

      return cleaned;
    }
  }

  private static Path profilesDir() {
    return punchyDir().resolve("profiles");
  }

  static Path profilesDirectoryPath() {
    Path dir = profilesDir();

    try {
      Files.createDirectories(dir);
    } catch (IOException var2) {
    }

    return dir;
  }

  static boolean unloadActiveProfileToDefault() {
    Path marker = activeProfilePath();

    try {
      Files.deleteIfExists(marker);
      MinecraftClient mc = MinecraftClient.getInstance();
      PunchyTuningConfig.reloadActiveProfileFast(mc != null ? mc.getResourceManager() : null);
      return true;
    } catch (IOException var2) {
      return false;
    }
  }

  private static Path activeProfilePath() {
    return profilesDir().resolve(".active_profile");
  }

  private static Path profilePath(String name) {
    return profilesDir().resolve(name + ".json");
  }

  private static Path punchyDir() {
    MinecraftClient mc = MinecraftClient.getInstance();
    Path game = mc != null ? mc.runDirectory.toPath() : Path.of(".");
    return game.resolve("config").resolve("punchy");
  }

  private static boolean activateProfile(String profileName, boolean reloadNow) {
    Path sourceProfile = profilePath(profileName);

    try {
      if (sourceProfile != null && Files.exists(sourceProfile)) {
        Files.createDirectories(activeProfilePath().getParent());
        Files.writeString(activeProfilePath(), sanitizeName(profileName));
        if (reloadNow) {
          MinecraftClient mc = MinecraftClient.getInstance();
          PunchyTuningConfig.reloadActiveProfileFast(mc != null ? mc.getResourceManager() : null);
        }

        return true;
      } else {
        return false;
      }
    } catch (IOException var4) {
      return false;
    }
  }
}
