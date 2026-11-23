package ru.method.linkenvisuals.punchy.client.debug;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;

public class PunchyTuningIO {
  private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

  public PunchyTuningIO() {
  }

  public static void writeDefaultFromResources(ResourceManager resourceManager) {
    if (resourceManager != null) {
      Identifier id = Identifier.of("punchy", "tuning/default.json");

      try {
        byte[] data = resourceManager.getResourceOrThrow(id).getInputStream().readAllBytes();
        Path path = getDefaultPath();
        Files.createDirectories(path.getParent());
        Files.write(path, data);
      } catch (IOException var4) {
      }
    }
  }

  public static void saveSession() {
    try {
      writeJson(getSessionPath(), buildJson());
    } catch (IOException var1) {
    }
  }

  public static void loadDefaultToDebug() {
    Path path = getDefaultPath();
    if (Files.exists(path)) {
      try {
        String content = Files.readString(path, StandardCharsets.UTF_8);
        JsonObject root = JsonParser.parseString(content).getAsJsonObject();
        applyJson(root);
      } catch (Exception var3) {
      }
    }
  }

  public static Path getSessionPath() {
    return getGameDir().resolve("config").resolve("punchy").resolve("punchy_tuning_session.json");
  }

  public static Path getDefaultPath() {
    return getGameDir().resolve("config").resolve("punchy").resolve("punchy_tuning_default.json");
  }

  private static Path getGameDir() {
    MinecraftClient mc = MinecraftClient.getInstance();
    return mc.runDirectory.toPath();
  }

  private static void writeJson(Path path, JsonObject obj) throws IOException {
    Files.createDirectories(path.getParent());
    byte[] data = GSON.toJson(obj).getBytes(StandardCharsets.UTF_8);
    Files.write(path, data);
  }

  private static void applyJson(JsonObject root) {
    if (root != null) {
      applySection(root.getAsJsonObject("global"), PunchyTuningIO.Section.GLOBAL);
      applySection(root.getAsJsonObject("arm_right"), PunchyTuningIO.Section.ARM_RIGHT);
      applySection(root.getAsJsonObject("arm_left"), PunchyTuningIO.Section.ARM_LEFT);
      applySection(root.getAsJsonObject("item_right"), PunchyTuningIO.Section.ITEM_RIGHT);
      applySection(root.getAsJsonObject("item_left"), PunchyTuningIO.Section.ITEM_LEFT);
    }
  }

  private static void applySection(JsonObject obj, PunchyTuningIO.Section section) {
    if (obj != null) {
      float posX = getFloat(obj, "pos_x", 0.0F);
      float posY = getFloat(obj, "pos_y", 0.0F);
      float posZ = getFloat(obj, "pos_z", 0.0F);
      float rotX = getFloat(obj, "rot_x", 0.0F);
      float rotY = getFloat(obj, "rot_y", 0.0F);
      float rotZ = getFloat(obj, "rot_z", 0.0F);
      float scale = getFloat(obj, "scale", 1.0F);
      float pivotX = getFloat(obj, "pivot_x", 0.0F);
      float pivotY = getFloat(obj, "pivot_y", 0.0F);
      float pivotZ = getFloat(obj, "pivot_z", 0.0F);
      switch (section) {
        case GLOBAL:
          PunchyDebug.POS_X = posX;
          PunchyDebug.POS_Y = posY;
          PunchyDebug.POS_Z = posZ;
          PunchyDebug.ROT_X = rotX;
          PunchyDebug.ROT_Y = rotY;
          PunchyDebug.ROT_Z = rotZ;
          PunchyDebug.SCALE = scale;
          break;
        case ARM_RIGHT:
          PunchyDebug.ARM_R_POS_X = posX;
          PunchyDebug.ARM_R_POS_Y = posY;
          PunchyDebug.ARM_R_POS_Z = posZ;
          PunchyDebug.ARM_R_ROT_X = rotX;
          PunchyDebug.ARM_R_ROT_Y = rotY;
          PunchyDebug.ARM_R_ROT_Z = rotZ;
          PunchyDebug.ARM_R_SCALE_X = scale;
          PunchyDebug.ARM_R_SCALE_Y = scale;
          PunchyDebug.ARM_R_SCALE_Z = scale;
          break;
        case ARM_LEFT:
          PunchyDebug.ARM_L_POS_X = posX;
          PunchyDebug.ARM_L_POS_Y = posY;
          PunchyDebug.ARM_L_POS_Z = posZ;
          PunchyDebug.ARM_L_ROT_X = rotX;
          PunchyDebug.ARM_L_ROT_Y = rotY;
          PunchyDebug.ARM_L_ROT_Z = rotZ;
          PunchyDebug.ARM_L_SCALE_X = scale;
          PunchyDebug.ARM_L_SCALE_Y = scale;
          PunchyDebug.ARM_L_SCALE_Z = scale;
          break;
        case ITEM_RIGHT:
          PunchyDebug.ITEM_R_POS_X = posX;
          PunchyDebug.ITEM_R_POS_Y = posY;
          PunchyDebug.ITEM_R_POS_Z = posZ;
          PunchyDebug.ITEM_R_ROT_X = rotX;
          PunchyDebug.ITEM_R_ROT_Y = rotY;
          PunchyDebug.ITEM_R_ROT_Z = rotZ;
          PunchyDebug.ITEM_R_SCALE_X = scale;
          PunchyDebug.ITEM_R_SCALE_Y = scale;
          PunchyDebug.ITEM_R_SCALE_Z = scale;
          PunchyDebug.ITEM_R_PIVOT_X = pivotX;
          PunchyDebug.ITEM_R_PIVOT_Y = pivotY;
          PunchyDebug.ITEM_R_PIVOT_Z = pivotZ;
          break;
        case ITEM_LEFT:
          PunchyDebug.ITEM_L_POS_X = posX;
          PunchyDebug.ITEM_L_POS_Y = posY;
          PunchyDebug.ITEM_L_POS_Z = posZ;
          PunchyDebug.ITEM_L_ROT_X = rotX;
          PunchyDebug.ITEM_L_ROT_Y = rotY;
          PunchyDebug.ITEM_L_ROT_Z = rotZ;
          PunchyDebug.ITEM_L_SCALE_X = scale;
          PunchyDebug.ITEM_L_SCALE_Y = scale;
          PunchyDebug.ITEM_L_SCALE_Z = scale;
          PunchyDebug.ITEM_L_PIVOT_X = pivotX;
          PunchyDebug.ITEM_L_PIVOT_Y = pivotY;
          PunchyDebug.ITEM_L_PIVOT_Z = pivotZ;
      }
    }
  }

  private static float getFloat(JsonObject obj, String key, float fallback) {
    try {
      if (obj.has(key)) {
        return obj.get(key).getAsFloat();
      }
    } catch (Exception var4) {
    }

    return fallback;
  }

  private static JsonObject buildJson() {
    JsonObject root = new JsonObject();
    root.add("global", globalSection());
    root.add("arm_right", armSection(true));
    root.add("arm_left", armSection(false));
    root.add("item_right", itemSection(true));
    root.add("item_left", itemSection(false));
    return root;
  }

  private static JsonObject globalSection() {
    JsonObject obj = new JsonObject();
    obj.addProperty("pos_x", PunchyDebug.POS_X);
    obj.addProperty("pos_y", PunchyDebug.POS_Y);
    obj.addProperty("pos_z", PunchyDebug.POS_Z);
    obj.addProperty("rot_x", PunchyDebug.ROT_X);
    obj.addProperty("rot_y", PunchyDebug.ROT_Y);
    obj.addProperty("rot_z", PunchyDebug.ROT_Z);
    obj.addProperty("scale", PunchyDebug.SCALE);
    return obj;
  }

  private static JsonObject armSection(boolean right) {
    JsonObject obj = new JsonObject();
    if (right) {
      obj.addProperty("pos_x", PunchyDebug.ARM_R_POS_X);
      obj.addProperty("pos_y", PunchyDebug.ARM_R_POS_Y);
      obj.addProperty("pos_z", PunchyDebug.ARM_R_POS_Z);
      obj.addProperty("rot_x", PunchyDebug.ARM_R_ROT_X);
      obj.addProperty("rot_y", PunchyDebug.ARM_R_ROT_Y);
      obj.addProperty("rot_z", PunchyDebug.ARM_R_ROT_Z);
      obj.addProperty("scale", PunchyDebug.ARM_R_SCALE_X);
    } else {
      obj.addProperty("pos_x", PunchyDebug.ARM_L_POS_X);
      obj.addProperty("pos_y", PunchyDebug.ARM_L_POS_Y);
      obj.addProperty("pos_z", PunchyDebug.ARM_L_POS_Z);
      obj.addProperty("rot_x", PunchyDebug.ARM_L_ROT_X);
      obj.addProperty("rot_y", PunchyDebug.ARM_L_ROT_Y);
      obj.addProperty("rot_z", PunchyDebug.ARM_L_ROT_Z);
      obj.addProperty("scale", PunchyDebug.ARM_L_SCALE_X);
    }

    return obj;
  }

  private static JsonObject itemSection(boolean right) {
    JsonObject obj = new JsonObject();
    if (right) {
      obj.addProperty("pos_x", PunchyDebug.ITEM_R_POS_X);
      obj.addProperty("pos_y", PunchyDebug.ITEM_R_POS_Y);
      obj.addProperty("pos_z", PunchyDebug.ITEM_R_POS_Z);
      obj.addProperty("rot_x", PunchyDebug.ITEM_R_ROT_X);
      obj.addProperty("rot_y", PunchyDebug.ITEM_R_ROT_Y);
      obj.addProperty("rot_z", PunchyDebug.ITEM_R_ROT_Z);
      obj.addProperty("scale", PunchyDebug.ITEM_R_SCALE_X);
      obj.addProperty("pivot_x", PunchyDebug.ITEM_R_PIVOT_X);
      obj.addProperty("pivot_y", PunchyDebug.ITEM_R_PIVOT_Y);
      obj.addProperty("pivot_z", PunchyDebug.ITEM_R_PIVOT_Z);
    } else {
      obj.addProperty("pos_x", PunchyDebug.ITEM_L_POS_X);
      obj.addProperty("pos_y", PunchyDebug.ITEM_L_POS_Y);
      obj.addProperty("pos_z", PunchyDebug.ITEM_L_POS_Z);
      obj.addProperty("rot_x", PunchyDebug.ITEM_L_ROT_X);
      obj.addProperty("rot_y", PunchyDebug.ITEM_L_ROT_Y);
      obj.addProperty("rot_z", PunchyDebug.ITEM_L_ROT_Z);
      obj.addProperty("scale", PunchyDebug.ITEM_L_SCALE_X);
      obj.addProperty("pivot_x", PunchyDebug.ITEM_L_PIVOT_X);
      obj.addProperty("pivot_y", PunchyDebug.ITEM_L_PIVOT_Y);
      obj.addProperty("pivot_z", PunchyDebug.ITEM_L_PIVOT_Z);
    }

    return obj;
  }

  private static enum Section {
    GLOBAL,
    ARM_RIGHT,
    ARM_LEFT,
    ITEM_RIGHT,
    ITEM_LEFT;

    private Section() {
    }
  }
}
