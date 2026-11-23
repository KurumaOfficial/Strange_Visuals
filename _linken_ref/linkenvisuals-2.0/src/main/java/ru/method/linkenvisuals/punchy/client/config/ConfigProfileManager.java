package ru.method.linkenvisuals.punchy.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.client.MinecraftClient;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;

final class ConfigProfileManager {
  private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
  private static final String EXTENSION = ".json";
  private static final String ACTIVE_PROFILE_FILE = "active_profile.txt";

  private ConfigProfileManager() {
  }

  static Path profilesDirectoryPath() {
    MinecraftClient client = MinecraftClient.getInstance();
    Path configDir = client != null ? client.runDirectory.toPath().resolve("config") : Path.of("config");
    return configDir.resolve("punchy").resolve("config_profiles");
  }

  static List<String> listProfiles() {
    Path dir = profilesDirectoryPath();
    List<String> result = new ArrayList<>();

    try {
      Files.createDirectories(dir);

      try (Stream<Path> stream = Files.list(dir)) {
        stream.filter(path -> Files.isRegularFile(path) && path.getFileName().toString().endsWith(".json"))
          .map(path -> stripExtension(path.getFileName().toString()))
          .filter(name -> !name.isBlank())
          .sorted(Comparator.naturalOrder())
          .forEach(result::add);
      }
    } catch (IOException var7) {
    }

    return result;
  }

  static boolean saveCurrentAs(String profileName, PunchyConfig.Data data) {
    String safe = sanitizeProfileName(profileName);
    if (!safe.isBlank() && data != null) {
      Path file = profilePath(safe);

      try {
        Files.createDirectories(file.getParent());
        PunchyConfig.Data snapshot = (PunchyConfig.Data)GSON.fromJson(GSON.toJson(data), PunchyConfig.Data.class);
        if (snapshot == null) {
          return false;
        } else {
          snapshot.animationPackSelections = new LinkedHashMap<>();
          snapshot.animationPackTypeSelections = new LinkedHashMap<>();
          snapshot.mixSpecificForceOverride = new LinkedHashMap<>();

          try (Writer writer = Files.newBufferedWriter(file)) {
            GSON.toJson(snapshot, writer);
          }

          return true;
        }
      } catch (IOException var10) {
        return false;
      }
    } else {
      return false;
    }
  }

  static PunchyConfig.Data load(String profileName) {
    String safe = sanitizeProfileName(profileName);
    if (safe.isBlank()) {
      return null;
    } else {
      Path file = profilePath(safe);
      if (!Files.isRegularFile(file)) {
        return null;
      } else {
        try {
          PunchyConfig.Data var4;
          try (Reader reader = Files.newBufferedReader(file)) {
            var4 = (PunchyConfig.Data)GSON.fromJson(reader, PunchyConfig.Data.class);
          }

          return var4;
        } catch (Exception var8) {
          return null;
        }
      }
    }
  }

  static boolean deleteProfile(String profileName) {
    String safe = sanitizeProfileName(profileName);
    if (safe.isBlank()) {
      return false;
    } else {
      Path file = profilePath(safe);

      try {
        boolean deleted = Files.deleteIfExists(file);
        if (deleted) {
          String active = getActiveProfileName();
          if (safe.equals(active)) {
            setActiveProfileName(null);
          }
        }

        return deleted;
      } catch (IOException var5) {
        return false;
      }
    }
  }

  static String getActiveProfileName() {
    Path file = activeProfilePath();
    if (!Files.isRegularFile(file)) {
      return null;
    } else {
      try {
        String raw = Files.readString(file);
        String safe = sanitizeProfileName(raw);
        return safe.isBlank() ? null : safe;
      } catch (IOException var3) {
        return null;
      }
    }
  }

  static void setActiveProfileName(String profileName) {
    Path file = activeProfilePath();
    String safe = sanitizeProfileName(profileName);

    try {
      Files.createDirectories(file.getParent());
      if (safe.isBlank()) {
        Files.deleteIfExists(file);
        return;
      }

      Files.writeString(file, safe);
    } catch (IOException var4) {
    }
  }

  static String sanitizeProfileName(String input) {
    if (input == null) {
      return "";
    } else {
      String value = input.trim();
      if (value.isBlank()) {
        return "";
      } else {
        value = value.replaceAll("[\\\\/:*?\"<>|]", "_");
        value = value.replaceAll("\\s+", "_");
        if (value.length() > 64) {
          value = value.substring(0, 64);
        }

        return value;
      }
    }
  }

  private static Path profilePath(String safeName) {
    return profilesDirectoryPath().resolve(safeName + ".json");
  }

  private static Path activeProfilePath() {
    return profilesDirectoryPath().resolve("active_profile.txt");
  }

  private static String stripExtension(String fileName) {
    if (fileName == null || fileName.isBlank()) {
      return "";
    } else {
      return fileName.endsWith(".json") ? fileName.substring(0, fileName.length() - ".json".length()) : fileName;
    }
  }
}
