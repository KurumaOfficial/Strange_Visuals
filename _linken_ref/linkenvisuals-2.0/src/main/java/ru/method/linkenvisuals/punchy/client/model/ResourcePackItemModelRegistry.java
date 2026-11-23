package ru.method.linkenvisuals.punchy.client.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import org.joml.Vector3f;

public final class ResourcePackItemModelRegistry {
  private static final Map<Identifier, ItemModelDefinition> MODELS = new HashMap<>();

  private ResourcePackItemModelRegistry() {
  }

  public static void load(ResourceManager manager) {
    MODELS.clear();
    if (manager != null) {
      for (Identifier modelId : ResourcePackGeoRegistry.getMappedModelIds()) {
        if (modelId != null) {
          try {
            Resource resource = manager.getResourceOrThrow(modelId);
            JsonObject json = JsonParser.parseReader(new InputStreamReader(resource.getInputStream())).getAsJsonObject();
            ItemModelDefinition model = parseModel(modelId, json);
            if (model != null) {
              MODELS.put(modelId, model);
            }
          } catch (Exception var6) {
          }
        }
      }
    }
  }

  public static ItemModelDefinition getModel(Identifier modelId) {
    return modelId == null ? null : MODELS.get(modelId);
  }

  private static ItemModelDefinition parseModel(Identifier modelId, JsonObject json) {
    if (modelId != null && json != null && json.has("elements")) {
      int texWidth = 16;
      int texHeight = 16;
      if (json.has("texture_size")) {
        JsonArray texSize = json.getAsJsonArray("texture_size");
        if (texSize != null && texSize.size() >= 2) {
          texWidth = texSize.get(0).getAsInt();
          texHeight = texSize.get(1).getAsInt();
        }
      }

      Map<String, String> textures = new HashMap<>();
      if (json.has("textures")) {
        JsonObject texturesObj = json.getAsJsonObject("textures");

        for (Entry<String, JsonElement> entry : texturesObj.entrySet()) {
          if (entry.getValue().isJsonPrimitive()) {
            textures.put(entry.getKey(), entry.getValue().getAsString());
          }
        }
      }

      Map<Integer, String> elementParents = new HashMap<>();
      Map<String, Vector3f> groupPivots = new HashMap<>();
      Map<String, Vector3f> groupRotations = new HashMap<>();
      Map<String, String> groupParents = new HashMap<>();
      Map<String, ItemModelDefinition.BoneDef> bones = new LinkedHashMap<>();
      Map<String, String> parentByBone = new HashMap<>();
      Set<String> usedNames = new HashSet<>();
      if (json.has("groups")) {
        parseGroups(json.getAsJsonArray("groups"), null, groupPivots, groupRotations, groupParents, elementParents);

        for (Entry<String, Vector3f> entryx : groupPivots.entrySet()) {
          String name = entryx.getKey();
          String parent = groupParents.get(name);
          Vector3f rot = groupRotations.getOrDefault(name, new Vector3f());
          bones.put(name, new ItemModelDefinition.BoneDef(name, parent, entryx.getValue(), rot));
          parentByBone.put(name, parent);
          usedNames.add(name);
        }
      }

      JsonArray elements = json.getAsJsonArray("elements");
      List<ItemModelDefinition.Element> modelElements = new ArrayList<>();
      if (elements != null) {
        int index = 0;

        for (JsonElement el : elements) {
          JsonObject elem = el.getAsJsonObject();
          String rawName = elem.has("name") ? elem.get("name").getAsString() : "cube_" + index;
          String name = uniqueName(rawName, usedNames, index);
          Vector3f from = readVec3(elem, "from", new Vector3f(0.0F, 0.0F, 0.0F));
          Vector3f to = readVec3(elem, "to", new Vector3f(0.0F, 0.0F, 0.0F));
          Vector3f pivot = new Vector3f((from.x + to.x) * 0.5F, (from.y + to.y) * 0.5F, (from.z + to.z) * 0.5F);
          Vector3f rotation = new Vector3f(0.0F, 0.0F, 0.0F);
          if (elem.has("rotation")) {
            JsonObject rot = elem.getAsJsonObject("rotation");
            float angle = rot.has("angle") ? rot.get("angle").getAsFloat() : 0.0F;
            String axis = rot.has("axis") ? rot.get("axis").getAsString() : "y";
            if ("x".equals(axis)) {
              rotation.x = angle;
            }

            if ("y".equals(axis)) {
              rotation.y = angle;
            }

            if ("z".equals(axis)) {
              rotation.z = angle;
            }

            if (rot.has("origin")) {
              pivot = readVec3(rot, "origin", pivot);
            }
          }

          String parent = elementParents.get(index);
          bones.put(name, new ItemModelDefinition.BoneDef(name, parent, pivot, rotation));
          parentByBone.put(name, parent);
          usedNames.add(name);
          Vector3f localFrom = new Vector3f(from.x - pivot.x, from.y - pivot.y, from.z - pivot.z);
          Vector3f localTo = new Vector3f(to.x - pivot.x, to.y - pivot.y, to.z - pivot.z);
          EnumMap<Direction, ItemModelDefinition.Face> faces = parseFaces(elem.getAsJsonObject("faces"));
          int lightEmission = 0;
          if (elem.has("light_emission")) {
            lightEmission = elem.get("light_emission").getAsInt();
            if (lightEmission < 0) {
              lightEmission = 0;
            } else if (lightEmission > 15) {
              lightEmission = 15;
            }
          }

          boolean worldLight = elem.has("world_light") && elem.get("world_light").getAsBoolean();
          modelElements.add(new ItemModelDefinition.Element(name, localFrom, localTo, faces, lightEmission, worldLight));
          index++;
        }
      }

      ItemModelDefinition model = new ItemModelDefinition(
        modelId.getNamespace(), texWidth, texHeight, textures, modelElements, bones, parentByBone, ItemModelDefinition.buildPaths(parentByBone)
      );
      parseDisplay(json, model);
      return model;
    } else {
      return null;
    }
  }

  private static void parseGroups(
    JsonArray groups,
    String parentName,
    Map<String, Vector3f> groupPivots,
    Map<String, Vector3f> groupRotations,
    Map<String, String> groupParents,
    Map<Integer, String> elementParents
  ) {
    if (groups != null) {
      for (JsonElement groupEl : groups) {
        if (groupEl.isJsonObject()) {
          JsonObject group = groupEl.getAsJsonObject();
          if (group.has("name")) {
            String name = group.get("name").getAsString();
            Vector3f origin = readVec3(group, "origin", new Vector3f(0.0F, 0.0F, 0.0F));
            Vector3f rotation = readVec3(group, "rotation", new Vector3f(0.0F, 0.0F, 0.0F));
            groupPivots.put(name, origin);
            groupRotations.put(name, rotation);
            if (parentName != null) {
              groupParents.put(name, parentName);
            }

            if (group.has("children")) {
              for (JsonElement child : group.getAsJsonArray("children")) {
                if (child.isJsonPrimitive() && child.getAsJsonPrimitive().isNumber()) {
                  elementParents.put(child.getAsInt(), name);
                } else if (child.isJsonObject()) {
                  JsonArray nested = new JsonArray();
                  nested.add(child);
                  parseGroups(nested, name, groupPivots, groupRotations, groupParents, elementParents);
                }
              }
            }
          }
        }
      }
    }
  }

  private static EnumMap<Direction, ItemModelDefinition.Face> parseFaces(JsonObject facesObj) {
    EnumMap<Direction, ItemModelDefinition.Face> faces = new EnumMap<>(Direction.class);
    if (facesObj == null) {
      return faces;
    } else {
      for (Entry<String, JsonElement> entry : facesObj.entrySet()) {
        Direction dir = parseDirection(entry.getKey());
        if (dir != null && entry.getValue().isJsonObject()) {
          JsonObject faceObj = entry.getValue().getAsJsonObject();
          if (faceObj.has("uv") && faceObj.has("texture")) {
            JsonArray uv = faceObj.getAsJsonArray("uv");
            if (uv != null && uv.size() >= 4) {
              float u0 = uv.get(0).getAsFloat();
              float v0 = uv.get(1).getAsFloat();
              float u1 = uv.get(2).getAsFloat();
              float v1 = uv.get(3).getAsFloat();
              int rotation = faceObj.has("rotation") ? faceObj.get("rotation").getAsInt() : 0;
              String texture = faceObj.get("texture").getAsString();
              faces.put(dir, new ItemModelDefinition.Face(u0, v0, u1, v1, rotation, texture));
            }
          }
        }
      }

      return faces;
    }
  }

  private static Direction parseDirection(String name) {
    if (name == null) {
      return null;
    } else {
      String var1 = name.toLowerCase();

      return switch (var1) {
        case "north" -> Direction.NORTH;
        case "south" -> Direction.SOUTH;
        case "east" -> Direction.EAST;
        case "west" -> Direction.WEST;
        case "up" -> Direction.UP;
        case "down" -> Direction.DOWN;
        default -> null;
      };
    }
  }

  private static Vector3f readVec3(JsonObject obj, String key, Vector3f fallback) {
    if (!obj.has(key)) {
      return fallback;
    } else {
      JsonArray arr = obj.getAsJsonArray(key);
      return arr != null && arr.size() >= 3 ? new Vector3f(arr.get(0).getAsFloat(), arr.get(1).getAsFloat(), arr.get(2).getAsFloat()) : fallback;
    }
  }

  private static void parseDisplay(JsonObject json, ItemModelDefinition model) {
    if (json != null && model != null && json.has("display")) {
      JsonObject display = json.getAsJsonObject("display");
      boolean rightThird = parseDisplayEntry(display, "thirdperson_righthand", Arm.RIGHT, model);
      boolean leftThird = parseDisplayEntry(display, "thirdperson_lefthand", Arm.LEFT, model);
      if (!rightThird) {
        parseDisplayEntry(display, "firstperson_righthand", Arm.RIGHT, model);
      }

      if (!leftThird) {
        parseDisplayEntry(display, "firstperson_lefthand", Arm.LEFT, model);
      }
    }
  }

  private static boolean parseDisplayEntry(JsonObject display, String key, Arm arm, ItemModelDefinition model) {
    if (!display.has(key)) {
      return false;
    } else {
      JsonObject entry = display.getAsJsonObject(key);
      Vector3f rot = readVec3(entry, "rotation", new Vector3f(0.0F, 0.0F, 0.0F));
      Vector3f trans = readVec3(entry, "translation", new Vector3f(0.0F, 0.0F, 0.0F));
      Vector3f scale = readVec3(entry, "scale", new Vector3f(1.0F, 1.0F, 1.0F));
      model.setDisplayTransform(arm, new ItemModelDefinition.DisplayTransform(rot, trans, scale));
      return true;
    }
  }

  private static String uniqueName(String name, Set<String> used, int index) {
    if (name == null || name.isBlank()) {
      name = "cube_" + index;
    }

    if (!used.contains(name)) {
      return name;
    } else {
      String candidate = name + "_" + index;
      if (!used.contains(candidate)) {
        return candidate;
      } else {
        candidate = "cube_" + index;
        used.add(candidate);
        return candidate;
      }
    }
  }
}
