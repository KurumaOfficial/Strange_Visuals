package ru.method.linkenvisuals.punchy.client.render;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.model.json.Transformation;
import net.minecraft.item.ModelTransformationMode;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import org.joml.Vector3f;

public final class ResourcePackItemTransformResolver {
  private static ResourceManager cachedManager;
  private static final Map<Identifier, JsonObject> ITEM_DEFINITIONS = new HashMap<>();
  private static final Map<Identifier, JsonObject> MODEL_DEFINITIONS = new HashMap<>();

  private ResourcePackItemTransformResolver() {
  }

  public static Transformation resolve(ItemStack stack, ModelTransformationMode context) {
    if (stack != null && !stack.isEmpty() && context != null) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc != null && mc.getResourceManager() != null) {
        ResourceManager manager = mc.getResourceManager();
        if (manager != cachedManager) {
          cachedManager = manager;
          ITEM_DEFINITIONS.clear();
          MODEL_DEFINITIONS.clear();
        }

        Identifier itemId = Registries.ITEM.getId(stack.getItem());
        if (itemId == null) {
          return null;
        } else {
          Identifier itemDefId = Identifier.of(itemId.getNamespace(), "items/" + itemId.getPath() + ".json");
          JsonObject itemDef = loadPreferredResourceJson(manager, itemDefId, ITEM_DEFINITIONS);
          if (itemDef != null && itemDef.has("model") && itemDef.get("model").isJsonObject()) {
            Identifier modelId = resolveModelId(itemDef.getAsJsonObject("model"), stack, context);
            return modelId == null ? null : loadDisplayTransform(manager, modelId, context);
          } else {
            return null;
          }
        }
      } else {
        return null;
      }
    } else {
      return null;
    }
  }

  private static Identifier resolveModelId(JsonObject node, ItemStack stack, ModelTransformationMode context) {
    if (node == null) {
      return null;
    } else {
      String type = getString(node, "type");
      if ("minecraft:model".equals(type)) {
        String model = getString(node, "model");
        return model == null ? null : Identifier.tryParse(model);
      } else if ("minecraft:condition".equals(type)) {
        String property = getString(node, "property");
        if ("minecraft:using_item".equals(property)) {
          Identifier onFalse = resolveBranch(node, "on_false", stack, context);
          return onFalse != null ? onFalse : resolveBranch(node, "on_true", stack, context);
        } else {
          Identifier onFalse = resolveBranch(node, "on_false", stack, context);
          return onFalse != null ? onFalse : resolveBranch(node, "on_true", stack, context);
        }
      } else if ("minecraft:range_dispatch".equals(type)) {
        JsonArray entries = node.getAsJsonArray("entries");
        if (entries != null) {
          for (JsonElement entryEl : entries) {
            if (entryEl.isJsonObject()) {
              JsonObject entry = entryEl.getAsJsonObject();
              if (entry.has("model") && entry.get("model").isJsonObject()) {
                Identifier resolved = resolveModelId(entry.getAsJsonObject("model"), stack, context);
                if (resolved != null) {
                  return resolved;
                }
              }
            }
          }
        }

        return resolveFallback(node, stack, context);
      } else {
        if ("minecraft:select".equals(type)) {
          String property = getString(node, "property");
          if (property == null) {
            return resolveFallback(node, stack, context);
          }

          if ("minecraft:display_context".equals(property)) {
            String contextName = toDisplayContextName(context);
            JsonArray cases = node.getAsJsonArray("cases");
            if (cases != null) {
              for (JsonElement caseEl : cases) {
                if (caseEl.isJsonObject()) {
                  JsonObject caseObj = caseEl.getAsJsonObject();
                  if (matchesDisplayContext(caseObj.get("when"), contextName) && caseObj.has("model") && caseObj.get("model").isJsonObject()) {
                    return resolveModelId(caseObj.getAsJsonObject("model"), stack, context);
                  }
                }
              }
            }

            return resolveFallback(node, stack, context);
          }

          if ("minecraft:component".equals(property)) {
            return resolveFallback(node, stack, context);
          }
        }

        return resolveFallback(node, stack, context);
      }
    }
  }

  private static Identifier resolveFallback(JsonObject node, ItemStack stack, ModelTransformationMode context) {
    return node != null && node.has("fallback") && node.get("fallback").isJsonObject()
      ? resolveModelId(node.getAsJsonObject("fallback"), stack, context)
      : null;
  }

  private static Identifier resolveBranch(JsonObject node, String branchKey, ItemStack stack, ModelTransformationMode context) {
    return node != null && branchKey != null && node.has(branchKey) && node.get(branchKey).isJsonObject()
      ? resolveModelId(node.getAsJsonObject(branchKey), stack, context)
      : null;
  }

  private static boolean matchesDisplayContext(JsonElement whenElement, String contextName) {
    if (whenElement == null || contextName == null) {
      return false;
    } else if (whenElement.isJsonPrimitive()) {
      return contextName.equals(whenElement.getAsString());
    } else {
      if (whenElement.isJsonArray()) {
        for (JsonElement element : whenElement.getAsJsonArray()) {
          if (element != null && element.isJsonPrimitive() && contextName.equals(element.getAsString())) {
            return true;
          }
        }
      }

      return false;
    }
  }

  private static String toDisplayContextName(ModelTransformationMode context) {
    return switch (context) {
      case FIRST_PERSON_LEFT_HAND -> "firstperson_lefthand";
      case FIRST_PERSON_RIGHT_HAND -> "firstperson_righthand";
      case THIRD_PERSON_LEFT_HAND -> "thirdperson_lefthand";
      case THIRD_PERSON_RIGHT_HAND -> "thirdperson_righthand";
      case HEAD -> "head";
      case GUI -> "gui";
      case GROUND -> "ground";
      case FIXED -> "fixed";
      default -> context.name().toLowerCase(Locale.ROOT);
    };
  }

  private static Transformation loadDisplayTransform(ResourceManager manager, Identifier modelId, ModelTransformationMode context) {
    Identifier modelResId = Identifier.of(modelId.getNamespace(), "models/" + modelId.getPath() + ".json");
    JsonObject modelJson = loadPreferredResourceJson(manager, modelResId, MODEL_DEFINITIONS);
    if (modelJson == null) {
      return null;
    } else {
      Transformation direct = parseDisplayTransform(modelJson, context);
      if (direct != null) {
        return direct;
      } else {
        String parent = getString(modelJson, "parent");
        if (parent != null && !parent.isBlank()) {
          Identifier parentId = Identifier.tryParse(parent);
          return parentId != null && !parentId.equals(modelId) ? loadDisplayTransform(manager, parentId, context) : null;
        } else {
          return null;
        }
      }
    }
  }

  private static Transformation parseDisplayTransform(JsonObject modelJson, ModelTransformationMode context) {
    if (modelJson != null && context != null && modelJson.has("display") && modelJson.get("display").isJsonObject()) {
      JsonObject display = modelJson.getAsJsonObject("display");
      String key = toDisplayContextName(context);
      if (display.has(key) && display.get(key).isJsonObject()) {
        JsonObject entry = display.getAsJsonObject(key);
        Vector3f rotation = readVec3(entry, "rotation", new Vector3f());
        Vector3f translation = readVec3(entry, "translation", new Vector3f()).mul(0.0625F);
        Vector3f scale = readVec3(entry, "scale", new Vector3f(1.0F, 1.0F, 1.0F));
        return new Transformation(rotation, translation, scale);
      } else {
        return null;
      }
    } else {
      return null;
    }
  }

  private static JsonObject loadPreferredResourceJson(ResourceManager manager, Identifier id, Map<Identifier, JsonObject> cache) {
    if (manager == null || id == null) {
      return null;
    } else if (cache.containsKey(id)) {
      return cache.get(id);
    } else {
      try {
        List<Resource> stack = manager.getAllResources(id);
        if (stack != null && !stack.isEmpty()) {
          Resource preferred = pickPreferredResource(stack);
          if (preferred == null) {
            cache.put(id, null);
            return null;
          } else {
            JsonObject var7;
            try (InputStreamReader reader = new InputStreamReader(preferred.getInputStream())) {
              JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
              cache.put(id, json);
              var7 = json;
            }

            return var7;
          }
        } else {
          cache.put(id, null);
          return null;
        }
      } catch (Exception var10) {
        cache.put(id, null);
        return null;
      }
    }
  }

  private static Resource pickPreferredResource(List<Resource> stack) {
    if (stack != null && !stack.isEmpty()) {
      Resource fallback = null;

      for (int i = stack.size() - 1; i >= 0; i--) {
        Resource resource = stack.get(i);
        if (resource != null) {
          if (fallback == null) {
            fallback = resource;
          }

          String packId = resource.getPackId();
          if (!isFaPlayerPack(packId)) {
            return resource;
          }
        }
      }

      return fallback;
    } else {
      return null;
    }
  }

  private static boolean isFaPlayerPack(String packId) {
    return packId != null && packId.toLowerCase(Locale.ROOT).contains("faplayer");
  }

  private static Vector3f readVec3(JsonObject obj, String key, Vector3f fallback) {
    if (obj != null && key != null && obj.has(key) && obj.get(key).isJsonArray()) {
      JsonArray array = obj.getAsJsonArray(key);
      return array.size() < 3 ? fallback : new Vector3f(array.get(0).getAsFloat(), array.get(1).getAsFloat(), array.get(2).getAsFloat());
    } else {
      return fallback;
    }
  }

  private static String getString(JsonObject obj, String key) {
    return obj != null && key != null && obj.has(key) && obj.get(key).isJsonPrimitive() ? obj.get(key).getAsString() : null;
  }
}
