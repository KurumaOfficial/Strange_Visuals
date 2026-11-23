package ru.method.linkenvisuals.punchy.client.bedrockitems;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.StringJoiner;
import java.util.Map.Entry;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.text.Text;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.joml.Quaternionf;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.animation.data.BoneTrack;
import ru.method.linkenvisuals.punchy.client.animation.data.Keyframe;
import ru.method.linkenvisuals.punchy.client.render.ToolTuning;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;
import ru.method.linkenvisuals.punchy.util.ResourceLocationCompat;

final class BedrockItemDefinition {
  private static final Gson GSON = new GsonBuilder().create();
  private final Identifier id;
  private final List<String> items;
  private final Identifier geoId;
  private final Identifier textureId;
  private final List<Identifier> animationFiles;
  private final List<PunchyTuningConfig.CustomAnimationEntry> modelPartsAnimation;
  private final List<String> definitionParticleEffects;
  private final Map<Arm, BedrockItemDefinition.DisplayTransform> displayTransforms;
  private final Map<String, Integer> boneEmission;
  private final Map<String, Identifier> boneTextures;
  private final Map<String, BedrockItemDefinition.TextureAnimSpec> boneTextureAnim;
  private final List<BedrockItemDefinition.DynamicBoneTextureSpec> dynamicBoneTextures;
  private final Map<String, BedrockItemDefinition.BoneMirrorSpec> boneMirror;
  private final Map<String, BedrockItemDefinition.BonePhysicsSpec> bonePhysics;
  private final Set<String> disablePhysicsBones;
  private final Set<String> cameraTransparentBones;
  private final boolean boneEmissionBlur;
  private final boolean boneEmissionClamp;
  private final int boneEmissionStrength;
  private final int textureAnimFrames;
  private final int textureAnimFrameTime;
  private final int textureAnimFrameHeight;
  private final boolean physicsFeedback;
  private final String customName;
  private BedrockItemGeoModel geoModel;
  private final Map<Identifier, BedrockItemGeoModel> geoModelCache = new HashMap<>();
  private final Map<String, AnimationClip> animations = new HashMap<>();
  private int texturePixelWidth;
  private int texturePixelHeight;
  private final Map<Identifier, int[]> textureSizeCache = new HashMap<>();

  BedrockItemDefinition(
    Identifier id,
    List<String> items,
    Identifier geoId,
    Identifier textureId,
    List<Identifier> animationFiles,
    List<PunchyTuningConfig.CustomAnimationEntry> modelPartsAnimation,
    List<String> definitionParticleEffects,
    Map<String, Integer> boneEmission,
    Map<String, Identifier> boneTextures,
    Map<String, BedrockItemDefinition.TextureAnimSpec> boneTextureAnim,
    List<BedrockItemDefinition.DynamicBoneTextureSpec> dynamicBoneTextures,
    Map<String, BedrockItemDefinition.BoneMirrorSpec> boneMirror,
    Map<String, BedrockItemDefinition.BonePhysicsSpec> bonePhysics,
    Set<String> disablePhysicsBones,
    Set<String> cameraTransparentBones,
    boolean boneEmissionBlur,
    boolean boneEmissionClamp,
    int boneEmissionStrength,
    int textureAnimFrames,
    int textureAnimFrameTime,
    int textureAnimFrameHeight,
    boolean physicsFeedback,
    Map<Arm, BedrockItemDefinition.DisplayTransform> displayTransforms,
    String customName
  ) {
    this.id = id;
    this.items = items == null ? List.of() : items;
    this.geoId = geoId;
    this.textureId = textureId;
    this.animationFiles = animationFiles == null ? List.of() : animationFiles;
    this.modelPartsAnimation = modelPartsAnimation == null ? List.of() : modelPartsAnimation;
    this.definitionParticleEffects = (List<String>)(definitionParticleEffects == null ? List.of() : new ArrayList<>(definitionParticleEffects));
    this.displayTransforms = displayTransforms == null ? Map.of() : displayTransforms;
    this.boneEmission = (Map<String, Integer>)(boneEmission == null ? Map.of() : new HashMap<>(boneEmission));
    this.boneTextures = (Map<String, Identifier>)(boneTextures == null ? Map.of() : new HashMap<>(boneTextures));
    this.boneTextureAnim = (Map<String, BedrockItemDefinition.TextureAnimSpec>)(boneTextureAnim == null ? Map.of() : new HashMap<>(boneTextureAnim));
    this.dynamicBoneTextures = dynamicBoneTextures == null ? List.of() : List.copyOf(dynamicBoneTextures);
    this.boneMirror = (Map<String, BedrockItemDefinition.BoneMirrorSpec>)(boneMirror == null ? Map.of() : new HashMap<>(boneMirror));
    this.bonePhysics = (Map<String, BedrockItemDefinition.BonePhysicsSpec>)(bonePhysics == null ? Map.of() : new HashMap<>(bonePhysics));
    this.disablePhysicsBones = (Set<String>)(disablePhysicsBones == null ? Set.of() : new HashSet<>(disablePhysicsBones));
    this.cameraTransparentBones = (Set<String>)(cameraTransparentBones == null ? Set.of() : new HashSet<>(cameraTransparentBones));
    this.boneEmissionBlur = boneEmissionBlur;
    this.boneEmissionClamp = boneEmissionClamp;
    this.boneEmissionStrength = MathHelper.clamp(boneEmissionStrength, 0, 100);
    this.textureAnimFrames = textureAnimFrames < 1 ? 1 : textureAnimFrames;
    this.textureAnimFrameTime = textureAnimFrameTime < 1 ? 1 : textureAnimFrameTime;
    this.textureAnimFrameHeight = textureAnimFrameHeight < 1 ? 0 : textureAnimFrameHeight;
    this.physicsFeedback = physicsFeedback;
    this.customName = customName;
  }

  static List<BedrockItemDefinition> loadAll(ResourceManager manager) {
    if (manager == null) {
      return List.of();
    } else {
      Map<Identifier, Resource> found = new HashMap<>();
      found.putAll(
        manager.findResources(
          "punchy/model_parts_items/definitions",
          loc -> loc.getPath().startsWith("punchy/model_parts_items/definitions/") && loc.getPath().endsWith(".json")
        )
      );
      if (found.isEmpty()) {
        return List.of();
      } else {
        List<Identifier> ids = new ArrayList<>(found.keySet());
        ids.sort((a, b) -> a.toString().compareToIgnoreCase(b.toString()));
        List<BedrockItemDefinition> defs = new ArrayList<>();

        for (Identifier id : ids) {
          Resource res = found.get(id);
          if (res != null) {
            BedrockItemDefinition def = parse(id, res);
            if (def != null) {
              defs.add(def);
            }
          }
        }

        return defs;
      }
    }
  }

  private static BedrockItemDefinition parse(Identifier id, Resource res) {
    try {
      BedrockItemDefinition var92;
      try (InputStreamReader reader = new InputStreamReader(res.getInputStream())) {
        JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
        List<String> items = new ArrayList<>();
        if (json.has("items")) {
          JsonArray arr = json.getAsJsonArray("items");
          if (arr != null) {
            for (JsonElement el : arr) {
              if (el != null && el.isJsonPrimitive()) {
                String value = el.getAsString();
                if (value != null && !value.isBlank()) {
                  items.add(value.trim());
                }
              }
            }
          }
        } else if (json.has("item")) {
          String value = json.get("item").getAsString();
          if (value != null && !value.isBlank()) {
            items.add(value.trim());
          }
        }

        Identifier geoId = json.has("geo") ? Identifier.tryParse(json.get("geo").getAsString()) : null;
        Identifier textureId = json.has("texture") ? Identifier.tryParse(json.get("texture").getAsString()) : null;
        if (textureId != null) {
          textureId = normalizeTextureId(textureId);
        }

        List<Identifier> animations = new ArrayList<>();
        if (json.has("animations")) {
          JsonArray arr = json.getAsJsonArray("animations");
          if (arr != null) {
            for (JsonElement elx : arr) {
              if (elx != null && elx.isJsonPrimitive()) {
                Identifier animId = Identifier.tryParse(elx.getAsString());
                if (animId != null) {
                  animations.add(animId);
                }
              }
            }
          }
        } else if (json.has("animation")) {
          Identifier animId = Identifier.tryParse(json.get("animation").getAsString());
          if (animId != null) {
            animations.add(animId);
          }
        }

        List<PunchyTuningConfig.CustomAnimationEntry> modelParts = new ArrayList<>();
        if (json.has("modelPartsAnimation")) {
          JsonArray arr = json.getAsJsonArray("modelPartsAnimation");
          if (arr != null) {
            for (JsonElement elxx : arr) {
              if (elxx != null && elxx.isJsonObject()) {
                PunchyTuningConfig.CustomAnimationEntry entry = (PunchyTuningConfig.CustomAnimationEntry)GSON.fromJson(
                  elxx, PunchyTuningConfig.CustomAnimationEntry.class
                );
                if (entry != null) {
                  modelParts.add(entry);
                }
              }
            }
          }
        }

        Map<Arm, BedrockItemDefinition.DisplayTransform> display = new HashMap<>();
        if (json.has("display")) {
          JsonObject displayObj = json.getAsJsonObject("display");
          BedrockItemDefinition.DisplayTransform right = readDisplay(displayObj, "thirdperson_righthand");
          if (right == null) {
            right = readDisplay(displayObj, "firstperson_righthand");
          }

          if (right != null) {
            display.put(Arm.RIGHT, right);
          }

          BedrockItemDefinition.DisplayTransform left = readDisplay(displayObj, "thirdperson_lefthand");
          if (left == null) {
            left = readDisplay(displayObj, "firstperson_lefthand");
          }

          if (left != null) {
            display.put(Arm.LEFT, left);
          }
        }

        String customName = null;
        if (json.has("customName")) {
          String value = json.get("customName").getAsString();
          if (value != null && !value.isBlank()) {
            customName = value;
          }
        } else if (json.has("name")) {
          String value = json.get("name").getAsString();
          if (value != null && !value.isBlank()) {
            customName = value;
          }
        }

        if (items.isEmpty() || geoId == null || textureId == null) {
          return null;
        }

        boolean physicsFeedback = false;
        if (json.has("physicsFeedback")) {
          JsonElement value = json.get("physicsFeedback");
          if (value != null && value.isJsonPrimitive()) {
            physicsFeedback = value.getAsBoolean();
          }
        } else if (json.has("fallingFeedBack")) {
          JsonElement value = json.get("fallingFeedBack");
          if (value != null && value.isJsonPrimitive()) {
            physicsFeedback = value.getAsBoolean();
          }
        } else if (json.has("fallingFeedback")) {
          JsonElement value = json.get("fallingFeedback");
          if (value != null && value.isJsonPrimitive()) {
            physicsFeedback = value.getAsBoolean();
          }
        }

        Map<String, Integer> boneEmission = Map.of();
        boolean boneEmissionBlur = false;
        boolean boneEmissionClamp = false;
        int boneEmissionStrength = 100;
        int textureAnimFrames = 1;
        int textureAnimFrameTime = 1;
        int textureAnimFrameHeight = 0;
        Map<String, Identifier> boneTextures = Map.of();
        Map<String, BedrockItemDefinition.TextureAnimSpec> boneTextureAnim = Map.of();
        List<BedrockItemDefinition.DynamicBoneTextureSpec> dynamicBoneTextures = List.of();
        Map<String, BedrockItemDefinition.BoneMirrorSpec> boneMirror = Map.of();
        Map<String, BedrockItemDefinition.BonePhysicsSpec> bonePhysics = Map.of();
        Set<String> disablePhysicsBones = Set.of();
        Set<String> cameraTransparentBones = Set.of();
        if (json.has("bone_emission") && json.get("bone_emission").isJsonObject()) {
          JsonObject boneObj = json.getAsJsonObject("bone_emission");
          if (boneObj != null) {
            Map<String, Integer> tmp = new HashMap<>();

            for (Entry<String, JsonElement> entry : boneObj.entrySet()) {
              String key = entry.getKey();
              if (key != null && !key.isBlank()) {
                if ("blur".equalsIgnoreCase(key)) {
                  if (entry.getValue() != null && entry.getValue().isJsonPrimitive()) {
                    boneEmissionBlur = entry.getValue().getAsBoolean();
                  }
                } else if ("clamp".equalsIgnoreCase(key)) {
                  if (entry.getValue() != null && entry.getValue().isJsonPrimitive()) {
                    boneEmissionClamp = entry.getValue().getAsBoolean();
                  }
                } else if (!"strength".equalsIgnoreCase(key) && !"intensity".equalsIgnoreCase(key) && !"brightness".equalsIgnoreCase(key)) {
                  JsonElement value = entry.getValue();
                  if (value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber()) {
                    int emission = value.getAsInt();
                    if (emission < 0) {
                      emission = 0;
                    } else if (emission > 100) {
                      emission = 100;
                    }

                    if (emission > 0) {
                      tmp.put(key, emission);
                    }
                  }
                } else if (entry.getValue() != null && entry.getValue().isJsonPrimitive()) {
                  int strength = entry.getValue().getAsInt();
                  if (strength < 0) {
                    strength = 0;
                  } else if (strength > 100) {
                    strength = 100;
                  }

                  boneEmissionStrength = strength;
                }
              }
            }

            if (!tmp.isEmpty()) {
              boneEmission = tmp;
            }
          }
        }

        if (json.has("bone_textures")) {
          JsonElement boneTexEl = json.get("bone_textures");
          if (boneTexEl.isJsonObject()) {
            JsonObject texObj = boneTexEl.getAsJsonObject();
            Map<String, Identifier> tmp = new HashMap<>();

            for (Entry<String, JsonElement> entryx : texObj.entrySet()) {
              String key = entryx.getKey();
              if (key != null && !key.isBlank() && entryx.getValue() != null && entryx.getValue().isJsonPrimitive()) {
                key = key.trim();
                Identifier texId = Identifier.tryParse(entryx.getValue().getAsString());
                if (texId != null) {
                  texId = normalizeTextureId(texId);
                  tmp.put(key, texId);
                }
              }
            }

            if (!tmp.isEmpty()) {
              boneTextures = tmp;
            }
          } else if (boneTexEl.isJsonArray()) {
            JsonArray arr = boneTexEl.getAsJsonArray();
            Map<String, Identifier> tmp = new HashMap<>();

            for (JsonElement elxxx : arr) {
              if (elxxx != null && elxxx.isJsonObject()) {
                JsonObject obj = elxxx.getAsJsonObject();
                if (obj.has("texture") && obj.get("texture").isJsonPrimitive()) {
                  Identifier texId = Identifier.tryParse(obj.get("texture").getAsString());
                  if (texId != null) {
                    texId = normalizeTextureId(texId);
                    JsonArray bones = obj.has("bones") ? obj.getAsJsonArray("bones") : null;
                    if (bones != null) {
                      for (JsonElement boneEl : bones) {
                        if (boneEl != null && boneEl.isJsonPrimitive()) {
                          String boneName = boneEl.getAsString();
                          if (boneName != null && !boneName.isBlank()) {
                            tmp.put(boneName.trim(), texId);
                          }
                        }
                      }
                    }
                  }
                }
              }
            }

            if (!tmp.isEmpty()) {
              boneTextures = tmp;
            }
          }
        }

        if (json.has("texture_anim") && json.get("texture_anim").isJsonObject()) {
          JsonObject animObj = json.getAsJsonObject("texture_anim");
          if (animObj.has("frames")) {
            textureAnimFrames = Math.max(1, animObj.get("frames").getAsInt());
          }

          if (animObj.has("frametime")) {
            textureAnimFrameTime = Math.max(1, animObj.get("frametime").getAsInt());
          }

          if (animObj.has("frame_height")) {
            textureAnimFrameHeight = Math.max(1, animObj.get("frame_height").getAsInt());
          }
        }

        if (json.has("bone_texture_anim") && json.get("bone_texture_anim").isJsonObject()) {
          JsonObject animObjx = json.getAsJsonObject("bone_texture_anim");
          if (animObjx != null) {
            Map<String, BedrockItemDefinition.TextureAnimSpec> tmp = new HashMap<>();

            for (Entry<String, JsonElement> entryxx : animObjx.entrySet()) {
              String key = entryxx.getKey();
              if (key != null && !key.isBlank() && entryxx.getValue() != null && entryxx.getValue().isJsonObject()) {
                BedrockItemDefinition.TextureAnimSpec spec = BedrockItemDefinition.TextureAnimSpec.fromJson(entryxx.getValue().getAsJsonObject());
                if (spec != null) {
                  tmp.put(key, spec);
                }
              }
            }

            if (!tmp.isEmpty()) {
              boneTextureAnim = tmp;
            }
          }
        }

        if (json.has("dynamic_bone_textures")) {
          dynamicBoneTextures = parseDynamicBoneTextures(json.get("dynamic_bone_textures"));
        } else if (json.has("dynamicBoneTextures")) {
          dynamicBoneTextures = parseDynamicBoneTextures(json.get("dynamicBoneTextures"));
        }

        if (json.has("bone_mirror")) {
          JsonElement mirrorEl = json.get("bone_mirror");
          if (mirrorEl != null && mirrorEl.isJsonObject()) {
            Map<String, BedrockItemDefinition.BoneMirrorSpec> tmp = new HashMap<>();
            JsonObject mirrorObj = mirrorEl.getAsJsonObject();

            for (Entry<String, JsonElement> entryxxx : mirrorObj.entrySet()) {
              String bone = entryxxx.getKey();
              if (bone != null && !bone.isBlank() && entryxxx.getValue() != null) {
                BedrockItemDefinition.BoneMirrorSpec spec = BedrockItemDefinition.BoneMirrorSpec.fromJson(entryxxx.getValue());
                if (spec != null) {
                  tmp.put(bone.trim(), spec);
                }
              }
            }

            if (!tmp.isEmpty()) {
              boneMirror = tmp;
            }
          }
        }

        JsonElement bonePhysicsEl = null;
        if (json.has("bone_physics")) {
          bonePhysicsEl = json.get("bone_physics");
        } else if (json.has("bonePhysics")) {
          bonePhysicsEl = json.get("bonePhysics");
        }

        bonePhysics = parseBonePhysics(bonePhysicsEl);
        JsonElement physicsEl = null;
        if (json.has("disable_physics_bones")) {
          physicsEl = json.get("disable_physics_bones");
        } else if (json.has("disable_pendulum_bones")) {
          physicsEl = json.get("disable_pendulum_bones");
        }

        if (physicsEl != null && physicsEl.isJsonArray()) {
          Set<String> tmp = new HashSet<>();

          for (JsonElement elxxxx : physicsEl.getAsJsonArray()) {
            if (elxxxx != null && elxxxx.isJsonPrimitive()) {
              String name = elxxxx.getAsString();
              if (name != null && !name.isBlank()) {
                tmp.add(name.trim());
              }
            }
          }

          if (!tmp.isEmpty()) {
            disablePhysicsBones = tmp;
          }
        }

        JsonElement cameraTransparentEl = null;
        if (json.has("camera_transparent_bones")) {
          cameraTransparentEl = json.get("camera_transparent_bones");
        } else if (json.has("inside_visible_bones")) {
          cameraTransparentEl = json.get("inside_visible_bones");
        }

        if (cameraTransparentEl != null) {
          Set<String> tmp = parseBoneNameSet(cameraTransparentEl);
          if (!tmp.isEmpty()) {
            cameraTransparentBones = tmp;
          }
        }

        List<String> definitionParticleEffects = readDefinitionParticleEffects(json);
        var92 = new BedrockItemDefinition(
          id,
          items,
          geoId,
          textureId,
          animations,
          modelParts,
          definitionParticleEffects,
          boneEmission,
          boneTextures,
          boneTextureAnim,
          dynamicBoneTextures,
          boneMirror,
          bonePhysics,
          disablePhysicsBones,
          cameraTransparentBones,
          boneEmissionBlur,
          boneEmissionClamp,
          boneEmissionStrength,
          textureAnimFrames,
          textureAnimFrameTime,
          textureAnimFrameHeight,
          physicsFeedback,
          display,
          customName
        );
      }

      return var92;
    } catch (Exception var39) {
      return null;
    }
  }

  static Map<String, BedrockItemDefinition.BonePhysicsSpec> parseBonePhysics(JsonElement element) {
    if (element != null && !element.isJsonNull()) {
      Map<String, BedrockItemDefinition.BonePhysicsSpec> out = new HashMap<>();
      if (element.isJsonObject()) {
        appendBonePhysicsObject(out, element.getAsJsonObject());
      } else if (element.isJsonArray()) {
        for (JsonElement child : element.getAsJsonArray()) {
          if (child != null && child.isJsonObject()) {
            appendBonePhysicsObject(out, child.getAsJsonObject());
          }
        }
      }

      return out.isEmpty() ? Map.of() : out;
    } else {
      return Map.of();
    }
  }

  private static List<BedrockItemDefinition.DynamicBoneTextureSpec> parseDynamicBoneTextures(JsonElement element) {
    if (element != null && !element.isJsonNull()) {
      List<BedrockItemDefinition.DynamicBoneTextureSpec> out = new ArrayList<>();
      if (element.isJsonObject()) {
        BedrockItemDefinition.DynamicBoneTextureSpec spec = BedrockItemDefinition.DynamicBoneTextureSpec.fromJson(element.getAsJsonObject());
        if (spec != null) {
          out.add(spec);
        }
      } else if (element.isJsonArray()) {
        for (JsonElement child : element.getAsJsonArray()) {
          if (child != null && child.isJsonObject()) {
            BedrockItemDefinition.DynamicBoneTextureSpec spec = BedrockItemDefinition.DynamicBoneTextureSpec.fromJson(child.getAsJsonObject());
            if (spec != null) {
              out.add(spec);
            }
          }
        }
      }

      return out.isEmpty() ? List.of() : out;
    } else {
      return List.of();
    }
  }

  private static void appendBonePhysicsObject(Map<String, BedrockItemDefinition.BonePhysicsSpec> out, JsonObject object) {
    if (object != null) {
      for (Entry<String, JsonElement> entry : object.entrySet()) {
        String key = entry.getKey();
        if (key != null && !key.isBlank()) {
          BedrockItemDefinition.BonePhysicsSpec spec = BedrockItemDefinition.BonePhysicsSpec.fromJson(entry.getValue());
          if (spec != null && !spec.isEmpty()) {
            key = key.trim();
            BedrockItemDefinition.BonePhysicsSpec previous = out.get(key);
            out.put(key, previous == null ? spec : previous.merge(spec));
          }
        }
      }
    }
  }

  private static Set<String> parseBoneNameSet(JsonElement element) {
    if (element != null && element.isJsonArray()) {
      Set<String> out = new HashSet<>();

      for (JsonElement el : element.getAsJsonArray()) {
        if (el != null && el.isJsonPrimitive()) {
          String value = el.getAsString();
          if (value != null && !value.isBlank()) {
            out.add(value.trim());
          }
        }
      }

      return out;
    } else {
      return Set.of();
    }
  }

  private static List<String> readDefinitionParticleEffects(JsonObject json) {
    if (json == null) {
      return List.of();
    } else {
      List<String> out = new ArrayList<>();
      appendDefinitionParticleEffects(out, json.get("particle"));
      appendDefinitionParticleEffects(out, json.get("particles"));
      appendDefinitionParticleEffects(out, json.get("particle_effects"));
      appendDefinitionParticleEffects(out, json.get("particle_emission"));
      appendDefinitionParticleEffects(out, json.get("particleEmission"));
      return out.isEmpty() ? List.of() : out;
    }
  }

  private static void appendDefinitionParticleEffects(List<String> out, JsonElement element) {
    if (out != null && element != null && !element.isJsonNull()) {
      if (element.isJsonArray()) {
        for (JsonElement child : element.getAsJsonArray()) {
          appendDefinitionParticleEffects(out, child);
        }
      } else if (element.isJsonObject()) {
        String fromObject = definitionParticleObjectToScript(element.getAsJsonObject());
        if (fromObject != null && !fromObject.isBlank()) {
          out.add(fromObject);
        }
      } else {
        if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
          String normalized = normalizeDefinitionParticleEffect(element.getAsString());
          if (normalized != null && !normalized.isBlank()) {
            out.add(normalized);
          }
        }
      }
    }
  }

  private static String normalizeDefinitionParticleEffect(String raw) {
    if (raw != null && !raw.isBlank()) {
      String trimmed = raw.trim();
      if (trimmed.startsWith("particle(") && trimmed.endsWith(")")) {
        return trimmed;
      } else if (trimmed.contains("=")) {
        return "particle(" + trimmed + ")";
      } else {
        Identifier parsed = Identifier.tryParse(trimmed);
        return parsed != null ? "particle(type=" + parsed + ")" : null;
      }
    } else {
      return null;
    }
  }

  private static String definitionParticleObjectToScript(JsonObject object) {
    if (object == null) {
      return null;
    } else if (object.has("enabled") && object.get("enabled").isJsonPrimitive() && !object.get("enabled").getAsBoolean()) {
      return null;
    } else {
      StringJoiner joiner = new StringJoiner(", ");

      for (Entry<String, JsonElement> entry : object.entrySet()) {
        String key = entry.getKey();
        if (key != null && !key.isBlank() && !"enabled".equalsIgnoreCase(key) && !isIgnoredDefinitionParticleRenderHint(key)) {
          if ("triggers".equalsIgnoreCase(key) && entry.getValue() != null && entry.getValue().isJsonObject()) {
            appendDefinitionTriggerTokens(joiner, entry.getValue().getAsJsonObject());
          } else if ("on_animation".equalsIgnoreCase(key) && entry.getValue() != null && entry.getValue().isJsonObject()) {
            appendOnAnimationTokens(joiner, entry.getValue().getAsJsonObject());
          } else {
            String value = definitionParticleValueToToken(entry.getValue());
            if (value != null && !value.isBlank()) {
              joiner.add(key.trim() + "=" + value);
            }
          }
        }
      }

      String body = joiner.toString();
      return body.isBlank() ? null : "particle(" + body + ")";
    }
  }

  private static boolean isIgnoredDefinitionParticleRenderHint(String key) {
    if (key != null && !key.isBlank()) {
      String normalized = key.trim().toLowerCase(Locale.ROOT);
      return "emissive_strength".equals(normalized)
        || "emission_strength".equals(normalized)
        || "emissive_blur".equals(normalized)
        || "emission_blur".equals(normalized)
        || "emissive_clamp".equals(normalized)
        || "emission_clamp".equals(normalized);
    } else {
      return false;
    }
  }

  private static String definitionParticleValueToToken(JsonElement value) {
    if (value == null || value.isJsonNull()) {
      return null;
    } else if (value.isJsonPrimitive()) {
      return value.getAsString();
    } else if (!value.isJsonArray()) {
      if (value.isJsonObject()) {
        JsonObject obj = value.getAsJsonObject();
        if (obj.has("x") && obj.has("y") && obj.has("z") && obj.get("x").isJsonPrimitive() && obj.get("y").isJsonPrimitive() && obj.get("z").isJsonPrimitive()) {
          return obj.get("x").getAsString() + ":" + obj.get("y").getAsString() + ":" + obj.get("z").getAsString();
        }
      }

      return null;
    } else {
      JsonArray arr = value.getAsJsonArray();
      boolean allPrimitive = true;

      for (JsonElement element : arr) {
        if (element == null || !element.isJsonPrimitive()) {
          allPrimitive = false;
          break;
        }
      }

      if (!allPrimitive) {
        return null;
      } else if (arr.size() == 3) {
        StringJoiner vecJoiner = new StringJoiner(":");

        for (JsonElement elementx : arr) {
          vecJoiner.add(elementx.getAsString());
        }

        return vecJoiner.toString();
      } else {
        StringJoiner listJoiner = new StringJoiner("|");

        for (JsonElement elementx : arr) {
          listJoiner.add(elementx.getAsString());
        }

        return listJoiner.toString();
      }
    }
  }

  private static void appendDefinitionTriggerTokens(StringJoiner joiner, JsonObject triggers) {
    if (joiner != null && triggers != null) {
      appendTrueTrigger(joiner, triggers, "trigger_jump", "jump", "triggerJump");
      appendTrueTrigger(joiner, triggers, "trigger_landing", "landing", "triggerLanding");
      appendTrueTrigger(joiner, triggers, "trigger_walking", "walking", "walkgin", "triggerWalking");
      appendTrueTrigger(joiner, triggers, "trigger_sprinting", "sprinting", "triggerSprinting");
      appendTrueTrigger(joiner, triggers, "trigger_swimming", "swimming", "swiming", "triggerSwimming");
      appendTrueTrigger(joiner, triggers, "trigger_attacking", "attacking", "attack", "triggerAttacking");
      appendTrueTrigger(joiner, triggers, "trigger_mining", "mining", "triggerMining");
      JsonElement falling = triggers.get("falling");
      if (falling != null && !falling.isJsonNull()) {
        if (falling.isJsonPrimitive()) {
          if (readBoolean(falling, false)) {
            joiner.add("trigger_falling=true");
          }
        } else if (falling.isJsonObject()) {
          JsonObject obj = falling.getAsJsonObject();
          joiner.add("trigger_falling=true");
          Float minBlocks = readFallingMinBlocks(obj);
          if (minBlocks != null) {
            joiner.add("trigger_falling_min_blocks=" + minBlocks);
          }
        }
      }

      JsonElement biome = triggers.get("biome");
      List<String> biomeNames = readTriggerBiomeNames(biome);
      if (!biomeNames.isEmpty()) {
        joiner.add("trigger_biomes=" + String.join("|", biomeNames));
      }
    }
  }

  private static void appendOnAnimationTokens(StringJoiner joiner, JsonObject onAnimation) {
    if (joiner != null && onAnimation != null) {
      JsonElement name = onAnimation.get("name");
      JsonElement timecode = onAnimation.get("timecode");
      if (name != null && name.isJsonPrimitive()) {
        String n = name.getAsString();
        if (n != null && !n.isBlank()) {
          joiner.add("on_animation_name=" + n.trim());
        }
      }

      if (timecode != null && timecode.isJsonPrimitive()) {
        joiner.add("on_animation_timecode=" + timecode.getAsString());
      }
    }
  }

  private static void appendTrueTrigger(StringJoiner joiner, JsonObject triggers, String tokenKey, String... keys) {
    if (joiner != null && triggers != null && tokenKey != null && keys != null && keys.length != 0) {
      for (String key : keys) {
        if (key != null && !key.isBlank()) {
          JsonElement element = triggers.get(key);
          if (readBoolean(element, false)) {
            joiner.add(tokenKey + "=true");
            return;
          }
        }
      }
    }
  }

  private static boolean readBoolean(JsonElement element, boolean fallback) {
    if (element != null && !element.isJsonNull() && element.isJsonPrimitive()) {
      try {
        if (element.getAsJsonPrimitive().isBoolean()) {
          return element.getAsBoolean();
        }

        if (element.getAsJsonPrimitive().isNumber()) {
          return element.getAsInt() != 0;
        }

        if (element.getAsJsonPrimitive().isString()) {
          String value = element.getAsString();
          if (value == null) {
            return fallback;
          }

          String normalized = value.trim().toLowerCase(Locale.ROOT);
          if (!"true".equals(normalized) && !"1".equals(normalized) && !"yes".equals(normalized)) {
            if (!"false".equals(normalized) && !"0".equals(normalized) && !"no".equals(normalized)) {
              return fallback;
            }

            return false;
          }

          return true;
        }
      } catch (Exception var4) {
      }

      return fallback;
    } else {
      return fallback;
    }
  }

  private static Float readFallingMinBlocks(JsonObject obj) {
    if (obj == null) {
      return null;
    } else {
      String[] keys = new String[]{"min_blocks", "minBlocks", "min_height", "minHeight", "min"};

      for (String key : keys) {
        JsonElement element = obj.get(key);
        if (element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
          float value = element.getAsFloat();
          return value < 0.0F ? 0.0F : value;
        }
      }

      return null;
    }
  }

  private static List<String> readTriggerBiomeNames(JsonElement biome) {
    if (biome != null && !biome.isJsonNull()) {
      List<String> out = new ArrayList<>();
      if (biome.isJsonPrimitive() && biome.getAsJsonPrimitive().isString()) {
        String value = biome.getAsString();
        if (value != null && !value.isBlank()) {
          out.add(value.trim());
        }

        return out;
      } else if (biome.isJsonArray()) {
        for (JsonElement element : biome.getAsJsonArray()) {
          if (element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
            String value = element.getAsString();
            if (value != null && !value.isBlank()) {
              out.add(value.trim());
            }
          }
        }

        return out;
      } else if (!biome.isJsonObject()) {
        return out;
      } else {
        JsonObject obj = biome.getAsJsonObject();
        JsonElement names = obj.get("names");
        if (names == null) {
          names = obj.get("biomes");
        }

        if (names != null) {
          out.addAll(readTriggerBiomeNames(names));
          return out;
        } else {
          JsonElement one = obj.get("name");
          if (one == null) {
            one = obj.get("biome");
          }

          if (one != null) {
            out.addAll(readTriggerBiomeNames(one));
          }

          return out;
        }
      }
    } else {
      return List.of();
    }
  }

  private static BedrockItemDefinition.DisplayTransform readDisplay(JsonObject displayObj, String key) {
    if (displayObj != null && key != null && displayObj.has(key)) {
      JsonObject entry = displayObj.getAsJsonObject(key);
      return BedrockItemDefinition.DisplayTransform.fromJson(entry);
    } else {
      return null;
    }
  }

  Identifier getId() {
    return this.id;
  }

  List<String> getItems() {
    return this.items;
  }

  Identifier getGeoId() {
    return this.geoId;
  }

  Identifier getTextureId() {
    return this.textureId;
  }

  List<Identifier> getAnimationFiles() {
    return this.animationFiles;
  }

  List<PunchyTuningConfig.CustomAnimationEntry> getModelPartsAnimation() {
    return this.modelPartsAnimation;
  }

  List<String> getDefinitionParticleEffects() {
    return this.definitionParticleEffects;
  }

  Map<String, Integer> getBoneEmission() {
    return this.boneEmission;
  }

  Map<String, Identifier> getBoneTextures() {
    return this.boneTextures;
  }

  Map<String, BedrockItemDefinition.TextureAnimSpec> getBoneTextureAnim() {
    return this.boneTextureAnim;
  }

  List<BedrockItemDefinition.DynamicBoneTextureSpec> getDynamicBoneTextures() {
    return this.dynamicBoneTextures;
  }

  Set<String> getDisablePhysicsBones() {
    return this.disablePhysicsBones;
  }

  Set<String> getCameraTransparentBones() {
    return this.cameraTransparentBones;
  }

  boolean isBoneEmissionBlur() {
    return this.boneEmissionBlur;
  }

  boolean isBoneEmissionClamp() {
    return this.boneEmissionClamp;
  }

  int getBoneEmissionStrength() {
    return this.boneEmissionStrength;
  }

  int getTextureAnimFrames() {
    return this.textureAnimFrames;
  }

  int getTextureAnimFrameTime() {
    return this.textureAnimFrameTime;
  }

  int getTextureAnimFrameHeight() {
    return this.textureAnimFrameHeight;
  }

  boolean isPhysicsFeedbackEnabled() {
    return this.physicsFeedback;
  }

  int getTexturePixelWidth() {
    return this.texturePixelWidth;
  }

  int getTexturePixelHeight() {
    return this.texturePixelHeight;
  }

  int[] getTexturePixelSize(Identifier id) {
    return id == null ? null : this.textureSizeCache.get(id);
  }

  Map<String, BedrockItemDefinition.BonePhysicsSpec> getBonePhysics() {
    return this.bonePhysics;
  }

  boolean hasCreatureBonePhysics() {
    if (this.bonePhysics != null && !this.bonePhysics.isEmpty()) {
      for (BedrockItemDefinition.BonePhysicsSpec spec : this.bonePhysics.values()) {
        if (spec != null && spec.enableCreaturePhysics()) {
          return true;
        }
      }

      return false;
    } else {
      return false;
    }
  }

  boolean hasSlimeBonePhysics() {
    if (this.bonePhysics != null && !this.bonePhysics.isEmpty()) {
      for (BedrockItemDefinition.BonePhysicsSpec spec : this.bonePhysics.values()) {
        if (spec != null && spec.enableSlimePhysics()) {
          return true;
        }
      }

      return false;
    } else {
      return false;
    }
  }

  boolean matchesCustomName(ItemStack stack) {
    if (this.customName == null || this.customName.isBlank()) {
      return true;
    } else if (stack != null && !stack.isEmpty()) {
      Text name = (Text)stack.get(DataComponentTypes.CUSTOM_NAME);
      if (name == null) {
        return false;
      } else {
        String value = name.getString();
        return value == null ? false : value.trim().equalsIgnoreCase(this.customName.trim());
      }
    } else {
      return false;
    }
  }

  boolean hasCustomName() {
    return this.customName != null && !this.customName.isBlank();
  }

  BedrockItemDefinition.DisplayTransform getDisplayTransform(Arm arm) {
    return this.displayTransforms.get(arm);
  }

  void loadResources(ResourceManager manager) {
    this.geoModelCache.clear();
    this.geoModel = this.loadGeoModel(manager, this.geoId);
    this.animations.clear();
    if (manager != null) {
      this.textureSizeCache.clear();
      if (this.textureId != null) {
        this.loadTextureSize(manager, this.textureId);
        int[] size = this.textureSizeCache.get(this.textureId);
        if (size != null) {
          this.texturePixelWidth = size[0];
          this.texturePixelHeight = size[1];
        }
      }

      for (Identifier tex : this.boneTextures.values()) {
        this.loadTextureSize(manager, tex);
      }

      for (BedrockItemDefinition.DynamicBoneTextureSpec spec : this.dynamicBoneTextures) {
        if (spec != null) {
          if (spec.isTextureType()) {
            this.loadTextureSize(manager, spec.fallbackResource());

            for (Identifier tex : spec.resourceMap().values()) {
              this.loadTextureSize(manager, tex);
            }
          } else {
            if (spec.fallbackResource() != null) {
              this.loadGeoModel(manager, spec.fallbackResource());
            }

            for (Identifier geo : spec.resourceMap().values()) {
              this.loadGeoModel(manager, geo);
            }
          }
        }
      }

      for (Identifier animId : this.animationFiles) {
        Map<String, AnimationClip> loaded = BedrockItemAnimationLoader.loadAll(manager, animId);
        if (loaded != null && !loaded.isEmpty()) {
          this.animations.putAll(loaded);
        }
      }

      if (!this.boneMirror.isEmpty()) {
        this.applyBoneMirrorOverrides();
      }
    }
  }

  BedrockItemGeoModel getGeoModel() {
    return this.geoModel;
  }

  BedrockItemGeoModel getGeoModel(Identifier overrideGeoId) {
    return overrideGeoId != null && !overrideGeoId.equals(this.geoId) ? this.geoModelCache.get(overrideGeoId) : this.geoModel;
  }

  Map<String, AnimationClip> getAnimations() {
    return this.animations;
  }

  private void applyBoneMirrorOverrides() {
    for (Entry<String, AnimationClip> clipEntry : this.animations.entrySet()) {
      AnimationClip clip = clipEntry.getValue();
      if (clip != null) {
        for (Entry<String, BoneTrack> trackEntry : clip.getTracks().entrySet()) {
          String boneName = trackEntry.getKey();
          if (boneName != null) {
            BedrockItemDefinition.BoneMirrorSpec spec = this.boneMirror.get(boneName);
            if (spec != null && !spec.isDefault()) {
              BoneTrack track = trackEntry.getValue();
              if (track != null) {
                for (Keyframe key : track.getKeyframes()) {
                  if (key != null) {
                    if (spec.mirrorPosition == Boolean.FALSE && key.position() != null) {
                      key.position().x = -key.position().x;
                    }

                    if (spec.mirrorRotation == Boolean.FALSE && key.rotationEuler() != null) {
                      key.rotationEuler().x = -key.rotationEuler().x;
                      key.rotationEuler().y = -key.rotationEuler().y;
                      if (key.rotation() != null) {
                        float rx = (float)Math.toRadians(key.rotationEuler().x);
                        float ry = (float)Math.toRadians(key.rotationEuler().y);
                        float rz = (float)Math.toRadians(key.rotationEuler().z);
                        key.rotation().set(new Quaternionf().rotationXYZ(rx, ry, rz));
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }

  private BedrockItemGeoModel loadGeoModel(ResourceManager manager, Identifier modelId) {
    if (manager != null && modelId != null) {
      BedrockItemGeoModel cached = this.geoModelCache.get(modelId);
      if (cached != null) {
        return cached;
      } else {
        BedrockItemGeoModel loaded = BedrockItemGeoLoader.load(manager, modelId);
        if (loaded != null) {
          this.geoModelCache.put(modelId, loaded);
        }

        return loaded;
      }
    } else {
      return null;
    }
  }

  private static Identifier normalizeTextureId(Identifier id) {
    if (id == null) {
      return null;
    } else {
      String path = id.getPath();
      if (path != null && !path.isBlank()) {
        String normalized = path;
        if (path.startsWith("punchy/model_parts_items/textures/")) {
          if (!path.endsWith(".png")) {
            normalized = path + ".png";
          }

          return ResourceLocationCompat.fromNamespaceAndPath(id.getNamespace(), normalized);
        } else {
          if (!path.startsWith("textures/")) {
            normalized = "textures/" + path;
          }

          if (!normalized.endsWith(".png")) {
            normalized = normalized + ".png";
          }

          return ResourceLocationCompat.fromNamespaceAndPath(id.getNamespace(), normalized);
        }
      } else {
        return id;
      }
    }
  }

  private static Identifier normalizeGeoId(Identifier id) {
    if (id == null) {
      return null;
    } else {
      String path = id.getPath();
      if (path != null && !path.isBlank()) {
        String normalized = path;
        if (path.startsWith("punchy/model_parts_items/geo/")) {
          if (!path.endsWith(".geo.json")) {
            normalized = path.endsWith(".json") ? path.substring(0, path.length() - 5) + ".geo.json" : path + ".geo.json";
          }

          return ResourceLocationCompat.fromNamespaceAndPath(id.getNamespace(), normalized);
        } else {
          if (!path.startsWith("geo/")) {
            normalized = "geo/" + path;
          }

          if (!normalized.endsWith(".geo.json")) {
            normalized = normalized.endsWith(".json") ? normalized.substring(0, normalized.length() - 5) + ".geo.json" : normalized + ".geo.json";
          }

          return ResourceLocationCompat.fromNamespaceAndPath(id.getNamespace(), normalized);
        }
      } else {
        return id;
      }
    }
  }

  private void loadTextureSize(ResourceManager manager, Identifier id) {
    if (manager != null && id != null && !this.textureSizeCache.containsKey(id)) {
      try {
        Optional<Resource> resourceOpt = manager.getResource(id);
        if (resourceOpt.isEmpty()) {
          return;
        }

        try (InputStream stream = resourceOpt.get().getInputStream()) {
          NativeImage image = NativeImage.read(stream);
          if (image != null) {
            this.textureSizeCache.put(id, new int[]{image.getWidth(), image.getHeight()});
            image.close();
          }
        }
      } catch (Exception var9) {
      }
    }
  }

  static final class BoneMirrorSpec {
    final Boolean mirrorPosition;
    final Boolean mirrorRotation;

    private BoneMirrorSpec(Boolean mirrorPosition, Boolean mirrorRotation) {
      this.mirrorPosition = mirrorPosition;
      this.mirrorRotation = mirrorRotation;
    }

    boolean isDefault() {
      return this.mirrorPosition == null && this.mirrorRotation == null;
    }

    static BedrockItemDefinition.BoneMirrorSpec fromJson(JsonElement el) {
      if (el == null || el.isJsonNull()) {
        return null;
      } else if (el.isJsonPrimitive()) {
        boolean mirror = el.getAsBoolean();
        return new BedrockItemDefinition.BoneMirrorSpec(mirror, mirror);
      } else if (el.isJsonObject()) {
        JsonObject obj = el.getAsJsonObject();
        Boolean pos = obj.has("position") ? obj.get("position").getAsBoolean() : null;
        Boolean rot = obj.has("rotation") ? obj.get("rotation").getAsBoolean() : null;
        return new BedrockItemDefinition.BoneMirrorSpec(pos, rot);
      } else {
        return null;
      }
    }
  }

  record BonePhysicsSpec(
    boolean enableCreaturePhysics,
    boolean enableSlimePhysics,
    ToolTuning.PhysicsMode pendulumMode,
    ToolTuning.PhysicsSettings pendulumSettings,
    float impactInclinationPercent,
    float fallInclinationPercent,
    float impactTranslationPercent,
    float fallTranslationPercent,
    float slimeImpactPercent,
    float slimeFallPercent
  ) {
    private static final float DEFAULT_INCLINATION_PERCENT = 100.0F;

    boolean isEmpty() {
      return !this.enableCreaturePhysics && !this.enableSlimePhysics && (this.pendulumMode == null || this.pendulumMode == ToolTuning.PhysicsMode.NONE);
    }

    float impactInclinationScale() {
      return this.impactInclinationPercent / 100.0F;
    }

    float fallInclinationScale() {
      return this.fallInclinationPercent / 100.0F;
    }

    float impactTranslationScale() {
      return this.impactTranslationPercent / 100.0F;
    }

    float fallTranslationScale() {
      return this.fallTranslationPercent / 100.0F;
    }

    float slimeImpactScale() {
      return this.slimeImpactPercent / 100.0F;
    }

    float slimeFallScale() {
      return this.slimeFallPercent / 100.0F;
    }

    BedrockItemDefinition.BonePhysicsSpec merge(BedrockItemDefinition.BonePhysicsSpec other) {
      return other == null
        ? this
        : new BedrockItemDefinition.BonePhysicsSpec(
          this.enableCreaturePhysics || other.enableCreaturePhysics,
          this.enableSlimePhysics || other.enableSlimePhysics,
          choosePendulumMode(this.pendulumMode, other.pendulumMode),
          mergePendulumSettings(this.pendulumSettings, other.pendulumSettings),
          choosePercent(this.impactInclinationPercent, other.impactInclinationPercent),
          choosePercent(this.fallInclinationPercent, other.fallInclinationPercent),
          choosePercent(this.impactTranslationPercent, other.impactTranslationPercent),
          choosePercent(this.fallTranslationPercent, other.fallTranslationPercent),
          choosePercent(this.slimeImpactPercent, other.slimeImpactPercent),
          choosePercent(this.slimeFallPercent, other.slimeFallPercent)
        );
    }

    static BedrockItemDefinition.BonePhysicsSpec fromJson(JsonElement element) {
      if (element != null && !element.isJsonNull()) {
        if (element.isJsonArray()) {
          BedrockItemDefinition.BonePhysicsSpec merged = null;

          for (JsonElement child : element.getAsJsonArray()) {
            BedrockItemDefinition.BonePhysicsSpec childSpec = fromJson(child);
            if (childSpec != null) {
              merged = merged == null ? childSpec : merged.merge(childSpec);
            }
          }

          return merged;
        } else if (element.isJsonPrimitive()) {
          boolean enabled = BedrockItemDefinition.readBoolean(element, false);
          return new BedrockItemDefinition.BonePhysicsSpec(enabled, enabled, ToolTuning.PhysicsMode.NONE, null, 100.0F, 100.0F, 100.0F, 100.0F, 100.0F, 100.0F);
        } else if (!element.isJsonObject()) {
          return null;
        } else {
          JsonObject obj = element.getAsJsonObject();
          boolean creature = false;
          boolean slime = false;
          if (obj.has("enableCreaturePhysics")) {
            creature = BedrockItemDefinition.readBoolean(obj.get("enableCreaturePhysics"), false);
          } else if (obj.has("creature")) {
            creature = BedrockItemDefinition.readBoolean(obj.get("creature"), false);
          } else if (obj.has("puffer")) {
            creature = BedrockItemDefinition.readBoolean(obj.get("puffer"), false);
          }

          if (obj.has("enableSlimePhysics")) {
            slime = BedrockItemDefinition.readBoolean(obj.get("enableSlimePhysics"), false);
          } else if (obj.has("slime")) {
            slime = BedrockItemDefinition.readBoolean(obj.get("slime"), false);
          }

          ToolTuning.PhysicsMode pendulumMode = readPendulumMode(obj);
          ToolTuning.PhysicsSettings pendulumSettings = readPendulumSettings(obj);
          float impactPercent = readPercent(
            obj,
            "impactInclinationPercent",
            "impact_inclination_percent",
            "impactInclination",
            "impact_inclination",
            "landingInclinationPercent",
            "landing_inclination_percent",
            "landingInclination",
            "landing_inclination"
          );
          float fallPercent = readPercent(
            obj,
            "fallInclinationPercent",
            "fall_inclination_percent",
            "fallInclination",
            "fall_inclination",
            "upwardInclinationPercent",
            "upward_inclination_percent",
            "upwardInclination",
            "upward_inclination"
          );
          float impactTranslationPercent = readPercent(
            obj,
            "impactTranslationPercent",
            "impact_translation_percent",
            "landingTranslationPercent",
            "landing_translation_percent",
            "impactTranslation",
            "impact_translation",
            "landingTranslation",
            "landing_translation"
          );
          float fallTranslationPercent = readPercent(
            obj,
            "fallTranslationPercent",
            "fall_translation_percent",
            "upwardTranslationPercent",
            "upward_translation_percent",
            "fallTranslation",
            "fall_translation",
            "upwardTranslation",
            "upward_translation"
          );
          float slimeImpactPercent = readPercent(
            obj, "slimeImpactPercent", "slime_impact_percent", "impactSlimePercent", "impact_slime_percent", "slimeImpact", "slime_impact"
          );
          float slimeFallPercent = readPercent(
            obj, "slimeFallPercent", "slime_fall_percent", "fallSlimePercent", "fall_slime_percent", "slimeFall", "slime_fall"
          );
          return new BedrockItemDefinition.BonePhysicsSpec(
            creature,
            slime,
            pendulumMode,
            pendulumSettings,
            impactPercent,
            fallPercent,
            impactTranslationPercent,
            fallTranslationPercent,
            slimeImpactPercent,
            slimeFallPercent
          );
        }
      } else {
        return null;
      }
    }

    private static float choosePercent(float current, float other) {
      return other != 100.0F ? other : current;
    }

    private static ToolTuning.PhysicsMode choosePendulumMode(ToolTuning.PhysicsMode current, ToolTuning.PhysicsMode other) {
      return other != null && other != ToolTuning.PhysicsMode.NONE ? other : current;
    }

    private static ToolTuning.PhysicsSettings mergePendulumSettings(ToolTuning.PhysicsSettings current, ToolTuning.PhysicsSettings other) {
      if (current == null) {
        return other == null ? null : other.copy();
      } else if (other == null) {
        return current.copy();
      } else {
        ToolTuning.PhysicsSettings merged = current.copy();
        if (other.limitDeg != null) {
          merged.limitDeg = other.limitDeg;
        }

        if (other.limitDegUp != null) {
          merged.limitDegUp = other.limitDegUp;
        }

        if (other.limitDegDown != null) {
          merged.limitDegDown = other.limitDegDown;
        }

        if (other.force != null) {
          merged.force = other.force;
        }

        if (other.speed != null) {
          merged.speed = other.speed;
        }

        if (other.cameraSens != null) {
          merged.cameraSens = other.cameraSens;
        }

        if (other.gravity != null) {
          merged.gravity = other.gravity;
        }

        if (other.motionSens != null) {
          merged.motionSens = other.motionSens;
        }

        if (other.invert != null) {
          merged.invert = other.invert;
        }

        return merged;
      }
    }

    private static float readPercent(JsonObject obj, String... keys) {
      if (obj != null && keys != null) {
        for (String key : keys) {
          if (key != null && obj.has(key)) {
            JsonElement value = obj.get(key);
            if (value != null && !value.isJsonNull()) {
              try {
                return MathHelper.clamp(value.getAsFloat(), 0.0F, 100.0F);
              } catch (RuntimeException var8) {
              }
            }
          }
        }

        return 100.0F;
      } else {
        return 100.0F;
      }
    }

    private static ToolTuning.PhysicsMode readPendulumMode(JsonObject obj) {
      if (obj == null) {
        return ToolTuning.PhysicsMode.NONE;
      } else {
        ToolTuning.PhysicsMode parsed = parsePendulumMode(obj.get("pendulum_mode"));
        if (parsed != ToolTuning.PhysicsMode.NONE) {
          return parsed;
        } else {
          parsed = parsePendulumMode(obj.get("pendulumMode"));
          if (parsed != ToolTuning.PhysicsMode.NONE) {
            return parsed;
          } else {
            parsed = parsePendulumMode(obj.get("pendulum"));
            return parsed != ToolTuning.PhysicsMode.NONE ? parsed : parsePendulumMode(obj.get("physics_mode"));
          }
        }
      }
    }

    private static ToolTuning.PhysicsMode parsePendulumMode(JsonElement element) {
      if (element != null && !element.isJsonNull()) {
        try {
          if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isBoolean()) {
            return element.getAsBoolean() ? ToolTuning.PhysicsMode.FULL_PENDULUM : ToolTuning.PhysicsMode.NONE;
          } else {
            String value = element.getAsString();
            if (value == null) {
              return ToolTuning.PhysicsMode.NONE;
            } else {
              String normalized = value.trim().toLowerCase(Locale.ROOT).replace('-', '_').replace(' ', '_');

              return switch (normalized) {
                case "full", "pendulum_full", "full_pendulum" -> ToolTuning.PhysicsMode.FULL_PENDULUM;
                case "forward", "foward", "pendulum_forward", "pendulum_foward", "forward_pendulum", "foward_pendulum" -> ToolTuning.PhysicsMode.FORWARD_PENDULUM;
                default -> ToolTuning.PhysicsMode.NONE;
              };
            }
          }
        } catch (RuntimeException var5) {
          return ToolTuning.PhysicsMode.NONE;
        }
      } else {
        return ToolTuning.PhysicsMode.NONE;
      }
    }

    private static ToolTuning.PhysicsSettings readPendulumSettings(JsonObject obj) {
      if (obj == null) {
        return null;
      } else {
        ToolTuning.PhysicsSettings settings = new ToolTuning.PhysicsSettings();
        settings.limitDeg = readOptionalFloat(obj, "limit_deg", "limitDeg", "pendulum_limit_deg", "pendulumLimitDeg");
        settings.limitDegUp = readOptionalFloat(obj, "limit_deg_up", "limitDegUp", "pendulum_limit_deg_up", "pendulumLimitDegUp");
        settings.limitDegDown = readOptionalFloat(obj, "limit_deg_down", "limitDegDown", "pendulum_limit_deg_down", "pendulumLimitDegDown");
        settings.force = readOptionalFloat(obj, "force", "pendulum_force", "pendulumForce");
        settings.speed = readOptionalFloat(obj, "speed", "pendulum_speed", "pendulumSpeed");
        settings.cameraSens = readOptionalFloat(obj, "camera_sens", "cameraSens", "pendulum_camera_sens", "pendulumCameraSens");
        settings.gravity = readOptionalFloat(obj, "gravity", "pendulum_gravity", "pendulumGravity");
        settings.motionSens = readOptionalFloat(obj, "motion_sens", "motionSens", "pendulum_motion_sens", "pendulumMotionSens");
        settings.invert = readOptionalBoolean(obj, "invert", "pendulum_invert", "pendulumInvert");
        return hasPendulumSettings(settings) ? settings : null;
      }
    }

    private static boolean hasPendulumSettings(ToolTuning.PhysicsSettings settings) {
      return settings != null
        && (
          settings.limitDeg != null
            || settings.limitDegUp != null
            || settings.limitDegDown != null
            || settings.force != null
            || settings.speed != null
            || settings.cameraSens != null
            || settings.gravity != null
            || settings.motionSens != null
            || settings.invert != null
        );
    }

    private static Float readOptionalFloat(JsonObject obj, String... keys) {
      if (obj != null && keys != null) {
        for (String key : keys) {
          if (key != null && obj.has(key)) {
            JsonElement value = obj.get(key);
            if (value != null && !value.isJsonNull()) {
              try {
                return value.getAsFloat();
              } catch (RuntimeException var8) {
              }
            }
          }
        }

        return null;
      } else {
        return null;
      }
    }

    private static Boolean readOptionalBoolean(JsonObject obj, String... keys) {
      if (obj != null && keys != null) {
        for (String key : keys) {
          if (key != null && obj.has(key)) {
            JsonElement value = obj.get(key);
            if (value != null && !value.isJsonNull()) {
              try {
                return value.getAsBoolean();
              } catch (RuntimeException var8) {
              }
            }
          }
        }

        return null;
      } else {
        return null;
      }
    }
  }

  static final class DisplayTransform {
    final float rotX;
    final float rotY;
    final float rotZ;
    final float transX;
    final float transY;
    final float transZ;
    final float scaleX;
    final float scaleY;
    final float scaleZ;

    private DisplayTransform(float rotX, float rotY, float rotZ, float transX, float transY, float transZ, float scaleX, float scaleY, float scaleZ) {
      this.rotX = rotX;
      this.rotY = rotY;
      this.rotZ = rotZ;
      this.transX = transX;
      this.transY = transY;
      this.transZ = transZ;
      this.scaleX = scaleX;
      this.scaleY = scaleY;
      this.scaleZ = scaleZ;
    }

    static BedrockItemDefinition.DisplayTransform fromJson(JsonObject obj) {
      if (obj == null) {
        return null;
      } else {
        float[] rot = readVec3(obj, "rotation", 0.0F, 0.0F, 0.0F);
        float[] trans = readVec3(obj, "translation", 0.0F, 0.0F, 0.0F);
        float[] scale = readVec3(obj, "scale", 1.0F, 1.0F, 1.0F);
        return new BedrockItemDefinition.DisplayTransform(rot[0], rot[1], rot[2], trans[0], trans[1], trans[2], scale[0], scale[1], scale[2]);
      }
    }

    private static float[] readVec3(JsonObject obj, String key, float defX, float defY, float defZ) {
      if (obj != null && obj.has(key)) {
        JsonArray arr = obj.getAsJsonArray(key);
        return arr != null && arr.size() >= 3
          ? new float[]{arr.get(0).getAsFloat(), arr.get(1).getAsFloat(), arr.get(2).getAsFloat()}
          : new float[]{defX, defY, defZ};
      } else {
        return new float[]{defX, defY, defZ};
      }
    }
  }

  record DynamicBoneTextureSpec(String type, String bone, String source, Identifier fallbackResource, Map<String, Identifier> resourceMap) {
    static final String TYPE_TEXTURE = "texture";
    static final String TYPE_GEO = "geo";
    static final String SOURCE_AXOL_VARIANTS = "axol_variants";

    DynamicBoneTextureSpec(String type, String bone, String source, Identifier fallbackResource, Map<String, Identifier> resourceMap) {
      type = type != null && !type.isBlank() ? type.trim() : "texture";
      resourceMap = resourceMap == null ? Map.of() : Map.copyOf(resourceMap);
      this.type = type;
      this.bone = bone;
      this.source = source;
      this.fallbackResource = fallbackResource;
      this.resourceMap = resourceMap;
    }

    boolean isTextureType() {
      return !"geo".equalsIgnoreCase(this.type);
    }

    boolean isGeoType() {
      return "geo".equalsIgnoreCase(this.type);
    }

    boolean usesAxolVariants() {
      return "axol_variants".equalsIgnoreCase(this.source);
    }

    static BedrockItemDefinition.DynamicBoneTextureSpec fromJson(JsonObject obj) {
      if (obj == null) {
        return null;
      } else {
        String type = readString(obj, "type");
        if (type == null || type.isBlank()) {
          type = "texture";
        }

        boolean geoType = "geo".equalsIgnoreCase(type);
        String bone = readString(obj, "bone");
        if (geoType || bone != null && !bone.isBlank()) {
          String source = readString(obj, "source");
          if (source != null) {
            source = source.trim();
          }

          Identifier fallback = readResourceId(obj, "fallback", geoType);
          Map<String, Identifier> map = new HashMap<>();
          JsonObject mapObj = obj.has("map") && obj.get("map").isJsonObject() ? obj.getAsJsonObject("map") : null;
          if (mapObj != null) {
            for (Entry<String, JsonElement> entry : mapObj.entrySet()) {
              String key = entry.getKey();
              if (key != null && !key.isBlank() && entry.getValue() != null && entry.getValue().isJsonPrimitive()) {
                Identifier resource = Identifier.tryParse(entry.getValue().getAsString());
                if (resource != null) {
                  map.put(key.trim(), geoType ? BedrockItemDefinition.normalizeGeoId(resource) : BedrockItemDefinition.normalizeTextureId(resource));
                }
              }
            }
          }

          return fallback == null && map.isEmpty()
            ? null
            : new BedrockItemDefinition.DynamicBoneTextureSpec(type.trim(), bone == null ? null : bone.trim(), source, fallback, map);
        } else {
          return null;
        }
      }
    }

    private static String readString(JsonObject obj, String key) {
      if (obj != null && key != null && obj.has(key) && obj.get(key) != null && obj.get(key).isJsonPrimitive()) {
        String value = obj.get(key).getAsString();
        return value != null && !value.isBlank() ? value.trim() : null;
      } else {
        return null;
      }
    }

    private static Identifier readResourceId(JsonObject obj, String key, boolean geoType) {
      String value = readString(obj, key);
      if (value == null) {
        return null;
      } else {
        Identifier id = Identifier.tryParse(value);
        if (id == null) {
          return null;
        } else {
          return geoType ? BedrockItemDefinition.normalizeGeoId(id) : BedrockItemDefinition.normalizeTextureId(id);
        }
      }
    }
  }

  static final class TextureAnimSpec {
    final int frames;
    final int frameTime;
    final int frameHeight;

    private TextureAnimSpec(int frames, int frameTime, int frameHeight) {
      this.frames = frames;
      this.frameTime = frameTime;
      this.frameHeight = frameHeight;
    }

    static BedrockItemDefinition.TextureAnimSpec fromJson(JsonObject obj) {
      if (obj == null) {
        return null;
      } else {
        int frames = obj.has("frames") ? Math.max(1, obj.get("frames").getAsInt()) : 1;
        int frameTime = obj.has("frametime") ? Math.max(1, obj.get("frametime").getAsInt()) : 1;
        int frameHeight = obj.has("frame_height") ? Math.max(1, obj.get("frame_height").getAsInt()) : 0;
        return new BedrockItemDefinition.TextureAnimSpec(frames, frameTime, frameHeight);
      }
    }
  }
}
