package ru.method.linkenvisuals.punchy.client.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry.Reference;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import org.joml.Vector3f;

public final class ResourcePackGeoRegistry {
  private static final Map<Identifier, BedrockGeoModel> GEO_MODELS = new HashMap<>();
  private static final Map<Identifier, BedrockGeoModel> MODEL_BONES = new HashMap<>();
  private static final Map<Identifier, Identifier> TARGET_TO_GEO = new HashMap<>();
  private static final Map<Identifier, Identifier> TARGET_TO_MODEL = new HashMap<>();
  private static final Map<Identifier, List<ResourcePackGeoRegistry.ModelCondition>> TARGET_TO_CONDITIONAL_MODEL = new HashMap<>();

  private ResourcePackGeoRegistry() {
  }

  public static void load(ResourceManager manager) {
    GEO_MODELS.clear();
    MODEL_BONES.clear();
    TARGET_TO_GEO.clear();
    TARGET_TO_MODEL.clear();
    TARGET_TO_CONDITIONAL_MODEL.clear();
    if (manager != null) {
      loadGeoModels(manager);
      loadModelBones(manager);
      loadMappings(manager);
    }
  }

  public static BedrockGeoModel getGeoModel(Identifier geoId) {
    return geoId != null ? GEO_MODELS.get(geoId) : null;
  }

  public static Identifier getGeoForTarget(Identifier targetId) {
    return targetId != null ? TARGET_TO_GEO.get(targetId) : null;
  }

  public static Identifier getModelForTarget(Identifier targetId) {
    return targetId != null ? TARGET_TO_MODEL.get(targetId) : null;
  }

  public static Identifier getModelForTarget(ItemStack stack, PlayerEntity player) {
    if (stack != null && !stack.isEmpty() && player != null) {
      Identifier itemId = Registries.ITEM.getId(stack.getItem());
      if (itemId == null) {
        return null;
      } else {
        Identifier targetId = Identifier.of(itemId.getNamespace(), "item/" + itemId.getPath());
        List<ResourcePackGeoRegistry.ModelCondition> conditional = TARGET_TO_CONDITIONAL_MODEL.get(targetId);
        if (conditional != null && !conditional.isEmpty()) {
          for (ResourcePackGeoRegistry.ModelCondition entry : conditional) {
            if (entry != null && entry.modelId != null && (entry.requiredEnchant == null || hasEnchantment(player, stack, entry.requiredEnchant))) {
              return entry.modelId;
            }
          }
        }

        return TARGET_TO_MODEL.get(targetId);
      }
    } else {
      return null;
    }
  }

  public static Collection<Identifier> getMappedModelIds() {
    List<Identifier> ids = new ArrayList<>(TARGET_TO_MODEL.values());

    for (List<ResourcePackGeoRegistry.ModelCondition> entries : TARGET_TO_CONDITIONAL_MODEL.values()) {
      if (entries != null) {
        for (ResourcePackGeoRegistry.ModelCondition entry : entries) {
          if (entry != null && entry.modelId != null) {
            ids.add(entry.modelId);
          }
        }
      }
    }

    return Collections.unmodifiableCollection(ids);
  }

  public static BedrockGeoModel getBonesForTarget(Identifier targetId) {
    Identifier geoId = getGeoForTarget(targetId);
    if (geoId != null) {
      BedrockGeoModel geo = getGeoModel(geoId);
      if (geo != null) {
        return geo;
      }
    }

    Identifier modelId = getModelForTarget(targetId);
    return modelId != null ? MODEL_BONES.get(modelId) : null;
  }

  private static void loadGeoModels(ResourceManager manager) {
    Map<Identifier, Resource> geos = manager.findResources("geo", loc -> loc.getPath().startsWith("geo/") && loc.getPath().endsWith(".geo.json"));

    for (Entry<Identifier, Resource> entry : geos.entrySet()) {
      Identifier id = entry.getKey();

      try {
        JsonObject json = JsonParser.parseReader(new InputStreamReader(entry.getValue().getInputStream())).getAsJsonObject();
        BedrockGeoModel model = parseGeo(json);
        if (model != null) {
          GEO_MODELS.put(id, model);
        }
      } catch (Exception var7) {
      }
    }
  }

  private static void loadModelBones(ResourceManager manager) {
    Map<Identifier, Resource> models = manager.findResources("models", loc -> loc.getPath().startsWith("models/") && loc.getPath().endsWith(".json"));

    for (Entry<Identifier, Resource> entry : models.entrySet()) {
      Identifier id = entry.getKey();

      try {
        JsonObject json = JsonParser.parseReader(new InputStreamReader(entry.getValue().getInputStream())).getAsJsonObject();
        BedrockGeoModel model = parseModelAsBones(json);
        if (model != null) {
          MODEL_BONES.put(id, model);
        }
      } catch (Exception var7) {
      }
    }
  }

  private static BedrockGeoModel parseGeo(JsonObject json) {
    if (json == null) {
      return null;
    } else {
      JsonArray geos = json.getAsJsonArray("minecraft:geometry");
      if (geos != null && !geos.isEmpty()) {
        JsonObject geo = geos.get(0).getAsJsonObject();
        JsonArray bones = geo.getAsJsonArray("bones");
        if (bones == null) {
          return null;
        } else {
          Map<String, float[]> pivotByName = new HashMap<>();

          for (JsonElement boneEl : bones) {
            JsonObject bone = boneEl.getAsJsonObject();
            String name = bone.get("name").getAsString();
            float px = 0.0F;
            float py = 0.0F;
            float pz = 0.0F;
            if (bone.has("pivot")) {
              JsonArray pivot = bone.getAsJsonArray("pivot");
              px = pivot.get(0).getAsFloat();
              py = pivot.get(1).getAsFloat();
              pz = pivot.get(2).getAsFloat();
            }

            pivotByName.put(name, new float[]{px, py, pz});
          }

          BedrockGeoModel model = new BedrockGeoModel();

          for (JsonElement boneEl : bones) {
            JsonObject bone = boneEl.getAsJsonObject();
            String name = bone.get("name").getAsString();
            String parentName = bone.has("parent") ? bone.get("parent").getAsString() : null;
            float px = 0.0F;
            float py = 0.0F;
            float pz = 0.0F;
            float rx = 0.0F;
            float ry = 0.0F;
            float rz = 0.0F;
            if (bone.has("pivot")) {
              JsonArray pivot = bone.getAsJsonArray("pivot");
              px = pivot.get(0).getAsFloat();
              py = pivot.get(1).getAsFloat();
              pz = pivot.get(2).getAsFloat();
            }

            if (bone.has("rotation")) {
              JsonArray rotation = bone.getAsJsonArray("rotation");
              rx = rotation.get(0).getAsFloat();
              ry = rotation.get(1).getAsFloat();
              rz = rotation.get(2).getAsFloat();
            }

            float localX = px;
            float localY = py;
            float localZ = pz;
            if (parentName != null) {
              float[] pPivot = pivotByName.get(parentName);
              if (pPivot != null) {
                localX = px - pPivot[0];
                localY = py - pPivot[1];
                localZ = pz - pPivot[2];
              }
            }

            BedrockBone bedrockBone = new BedrockBone(
              name, parentName, new Vector3f(px, py, pz), new Vector3f(rx, ry, rz), new Vector3f(localX, localY, localZ)
            );
            model.addBone(bedrockBone);
          }

          return model;
        }
      } else {
        return null;
      }
    }
  }

  private static BedrockGeoModel parseModelAsBones(JsonObject json) {
    if (json != null && (json.has("elements") || json.has("groups"))) {
      JsonArray elements = json.getAsJsonArray("elements");
      JsonArray groups = json.getAsJsonArray("groups");
      Map<Integer, String> elementParents = new HashMap<>();
      Map<String, Vector3f> groupPivots = new HashMap<>();
      Map<String, String> groupParents = new HashMap<>();
      BedrockGeoModel model = new BedrockGeoModel();
      if (groups != null) {
        parseGroups(groups, null, groupPivots, groupParents, elementParents, model);
      }

      int index = 0;
      if (elements == null) {
        return model;
      } else {
        for (JsonElement el : elements) {
          JsonObject elem = el.getAsJsonObject();
          String name = elem.has("name") ? elem.get("name").getAsString() : "cube_" + index;
          Vector3f from = readVec3(elem, "from", new Vector3f(0.0F, 0.0F, 0.0F));
          Vector3f to = readVec3(elem, "to", new Vector3f(0.0F, 0.0F, 0.0F));
          Vector3f rotation = new Vector3f(0.0F, 0.0F, 0.0F);
          Vector3f pivot;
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
              JsonArray origin = rot.getAsJsonArray("origin");
              pivot = new Vector3f(origin.get(0).getAsFloat(), origin.get(1).getAsFloat(), origin.get(2).getAsFloat());
            } else {
              pivot = new Vector3f((from.x + to.x) * 0.5F, (from.y + to.y) * 0.5F, (from.z + to.z) * 0.5F);
            }
          } else {
            pivot = new Vector3f((from.x + to.x) * 0.5F, (from.y + to.y) * 0.5F, (from.z + to.z) * 0.5F);
          }

          String parent = elementParents.get(index);
          Vector3f localPivot = pivot;
          if (parent != null) {
            Vector3f parentPivot = groupPivots.get(parent);
            if (parentPivot != null) {
              localPivot = new Vector3f(pivot.x - parentPivot.x, pivot.y - parentPivot.y, pivot.z - parentPivot.z);
            }
          }

          BedrockBone bone = new BedrockBone(name, parent, pivot, rotation, localPivot);
          model.addBone(bone);
          index++;
        }

        return model;
      }
    } else {
      return null;
    }
  }

  private static void parseGroups(
    JsonArray groups,
    String parentName,
    Map<String, Vector3f> groupPivots,
    Map<String, String> groupParents,
    Map<Integer, String> elementParents,
    BedrockGeoModel model
  ) {
    for (JsonElement groupEl : groups) {
      if (groupEl.isJsonObject()) {
        JsonObject group = groupEl.getAsJsonObject();
        if (group.has("name")) {
          String name = group.get("name").getAsString();
          Vector3f origin = readVec3(group, "origin", new Vector3f(0.0F, 0.0F, 0.0F));
          Vector3f rotation = readVec3(group, "rotation", new Vector3f(0.0F, 0.0F, 0.0F));
          Vector3f localPivot = origin;
          if (parentName != null) {
            Vector3f parentPivot = groupPivots.get(parentName);
            if (parentPivot != null) {
              localPivot = new Vector3f(origin.x - parentPivot.x, origin.y - parentPivot.y, origin.z - parentPivot.z);
            }
          }

          groupPivots.put(name, origin);
          if (parentName != null) {
            groupParents.put(name, parentName);
          }

          model.addBone(new BedrockBone(name, parentName, origin, rotation, localPivot));
          if (group.has("children")) {
            for (JsonElement childEl : group.getAsJsonArray("children")) {
              if (childEl.isJsonPrimitive() && childEl.getAsJsonPrimitive().isNumber()) {
                elementParents.put(childEl.getAsInt(), name);
              } else if (childEl.isJsonObject()) {
                JsonArray nested = new JsonArray();
                nested.add(childEl);
                parseGroups(nested, name, groupPivots, groupParents, elementParents, model);
              }
            }
          }
        }
      }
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

  private static void loadMappings(ResourceManager manager) {
    Map<Identifier, Resource> maps = manager.findResources(
      "punchy", loc -> loc.getPath().startsWith("punchy/") && loc.getPath().endsWith("rp_geo_map.json")
    );

    for (Entry<Identifier, Resource> entry : maps.entrySet()) {
      try {
        JsonObject json = JsonParser.parseReader(new InputStreamReader(entry.getValue().getInputStream())).getAsJsonObject();
        JsonArray mappings = json.getAsJsonArray("mappings");
        if (mappings != null) {
          for (JsonElement mapEl : mappings) {
            JsonObject map = mapEl.getAsJsonObject();
            if (map.has("target")) {
              Identifier targetId = Identifier.tryParse(map.get("target").getAsString());
              if (targetId != null) {
                if (map.has("geo")) {
                  Identifier geoId = Identifier.tryParse(map.get("geo").getAsString());
                  if (geoId != null) {
                    TARGET_TO_GEO.put(targetId, geoId);
                  }
                }

                if (map.has("model")) {
                  Identifier modelId = resolveModelId(map.get("model").getAsString());
                  if (modelId != null) {
                    Identifier requiredEnchant = null;
                    if (map.has("require_enchant")) {
                      requiredEnchant = Identifier.tryParse(map.get("require_enchant").getAsString());
                    }

                    if (requiredEnchant != null) {
                      TARGET_TO_CONDITIONAL_MODEL.computeIfAbsent(targetId, key -> new ArrayList<>())
                        .add(new ResourcePackGeoRegistry.ModelCondition(modelId, requiredEnchant));
                    } else {
                      TARGET_TO_MODEL.put(targetId, modelId);
                    }
                  }
                }
              }
            }
          }
        }
      } catch (Exception var12) {
      }
    }
  }

  private static Identifier resolveModelId(String modelId) {
    Identifier raw = Identifier.tryParse(modelId);
    if (raw == null) {
      return null;
    } else {
      String path = raw.getPath();
      if (!path.startsWith("models/")) {
        path = "models/" + path;
      }

      if (!path.endsWith(".json")) {
        path = path + ".json";
      }

      return Identifier.of(raw.getNamespace(), path);
    }
  }

  private static boolean hasEnchantment(PlayerEntity player, ItemStack stack, Identifier enchantId) {
    try {
      if (player != null && stack != null && !stack.isEmpty() && enchantId != null) {
        Registry<Enchantment> registry = player.getWorld().getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT);
        RegistryKey<Enchantment> key = RegistryKey.of(RegistryKeys.ENCHANTMENT, enchantId);
        Reference<Enchantment> holder = registry.getOrThrow(key);
        return EnchantmentHelper.getLevel(holder, stack) > 0;
      } else {
        return false;
      }
    } catch (Throwable var6) {
      return false;
    }
  }

  private static final class ModelCondition {
    private final Identifier modelId;
    private final Identifier requiredEnchant;

    private ModelCondition(Identifier modelId, Identifier requiredEnchant) {
      this.modelId = modelId;
      this.requiredEnchant = requiredEnchant;
    }
  }
}
