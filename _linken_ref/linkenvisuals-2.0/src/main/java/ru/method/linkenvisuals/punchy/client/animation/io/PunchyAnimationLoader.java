package ru.method.linkenvisuals.punchy.client.animation.io;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourcePackManager;
import net.minecraft.util.Identifier;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.method.linkenvisuals.punchy.client.animation.data.AnimationClip;
import ru.method.linkenvisuals.punchy.client.animation.data.BoneTrack;
import ru.method.linkenvisuals.punchy.client.animation.data.Keyframe;

public class PunchyAnimationLoader {
  private static final Logger LOGGER = LoggerFactory.getLogger("Punchy/AnimationLoader");
  public static final String DEFAULT_PACK_OPTION_ID = "punchy_default";
  private static final String BUILTIN_PACK_OPTION_ID = "pack:punchy:punchy";
  private static final List<Identifier> INTERNAL_ANIMATION_IDS = List.of(
    Identifier.of("punchy", "animations/player_3_p.animation.json"), Identifier.of("minecraft", "punchy/animations/player.animation.json")
  );

  public PunchyAnimationLoader() {
  }

  public static AnimationClip load(ResourceManager manager, Identifier id, String animationNameInJson) {
    if (manager != null && id != null && animationNameInJson != null && !animationNameInJson.isBlank()) {
      try {
        Resource resource = manager.getResourceOrThrow(id);
        Map<String, AnimationClip> clips = readClipsFromResource(resource);
        return clips.get(animationNameInJson.trim());
      } catch (Exception var5) {
        return null;
      }
    } else {
      return null;
    }
  }

  public static Map<String, AnimationClip> loadAll(ResourceManager manager) {
    Map<String, AnimationClip> selected = new HashMap<>();
    Map<String, LinkedHashMap<String, AnimationClip>> variants = loadAllWithPackVariants(manager);

    for (Entry<String, LinkedHashMap<String, AnimationClip>> entry : variants.entrySet()) {
      if (entry != null && entry.getKey() != null && entry.getValue() != null && !entry.getValue().isEmpty()) {
        AnimationClip clip = entry.getValue().get("punchy_default");
        if (clip == null) {
          clip = entry.getValue().values().iterator().next();
        }

        if (clip != null) {
          selected.put(entry.getKey(), AnimationClip.copyOf(clip));
        }
      }
    }

    return selected;
  }

  public static Map<String, LinkedHashMap<String, AnimationClip>> loadAllWithPackVariants(ResourceManager manager) {
    Map<String, LinkedHashMap<String, AnimationClip>> result = new HashMap<>();
    if (manager == null) {
      return result;
    } else {
      List<PunchyAnimationLoader.AnimationResourceEntry> entries = collectAnimationResourceEntries(manager);
      Map<String, AnimationClip> selectedByPriority = new HashMap<>();

      for (PunchyAnimationLoader.AnimationResourceEntry entry : entries) {
        if (entry != null && entry.resource != null) {
          Map<String, AnimationClip> clips = readClipsFromResource(entry.resource);
          if (!clips.isEmpty()) {
            String optionId = optionIdForAnimationEntry(entry);

            for (Entry<String, AnimationClip> clipEntry : clips.entrySet()) {
              if (clipEntry != null && clipEntry.getKey() != null && clipEntry.getValue() != null) {
                String clipName = clipEntry.getKey().trim();
                if (!clipName.isBlank()) {
                  LinkedHashMap<String, AnimationClip> variants = result.computeIfAbsent(clipName, ignored -> new LinkedHashMap<>());
                  variants.putIfAbsent(optionId, AnimationClip.copyOf(clipEntry.getValue()));
                  selectedByPriority.putIfAbsent(clipName, AnimationClip.copyOf(clipEntry.getValue()));
                }
              }
            }
          }
        }
      }

      for (Entry<String, AnimationClip> entryx : selectedByPriority.entrySet()) {
        if (entryx != null && entryx.getKey() != null && entryx.getValue() != null) {
          LinkedHashMap<String, AnimationClip> variants = result.computeIfAbsent(entryx.getKey(), ignored -> new LinkedHashMap<>());
          LinkedHashMap<String, AnimationClip> ordered = new LinkedHashMap<>();
          ordered.put("punchy_default", AnimationClip.copyOf(entryx.getValue()));

          for (Entry<String, AnimationClip> variant : variants.entrySet()) {
            if (variant != null && variant.getKey() != null && variant.getValue() != null) {
              ordered.putIfAbsent(variant.getKey(), AnimationClip.copyOf(variant.getValue()));
            }
          }

          result.put(entryx.getKey(), ordered);
        }
      }

      return result;
    }
  }

  private static String optionIdForAnimationEntry(PunchyAnimationLoader.AnimationResourceEntry entry) {
    return entry != null
        && entry.id != null
        && "punchy".equals(entry.id.getNamespace())
        && entry.id.getPath() != null
        && entry.id.getPath().startsWith("animations/")
      ? "pack:punchy:punchy"
      : optionIdFromPackId(entry != null && entry.resource != null ? entry.resource.getPackId() : null);
  }

  private static List<PunchyAnimationLoader.AnimationResourceEntry> collectAnimationResourceEntries(ResourceManager manager) {
    Map<Identifier, Boolean> animationResources = discoverAnimationResourceIds(manager);
    if (animationResources.isEmpty()) {
      return Collections.emptyList();
    } else {
      Map<String, Integer> packPriorities = resolvePackPriorities();
      int nextFallbackPriority = packPriorities.values().stream().mapToInt(Integer::intValue).min().orElse(0) - 1;
      int discoveryOrder = 0;
      List<PunchyAnimationLoader.AnimationResourceEntry> entries = new ArrayList<>();

      for (Identifier id : animationResources.keySet()) {
        List<Resource> stack = tryGetResourceStack(manager, id);
        if (stack != null && !stack.isEmpty()) {
          int stackOrder = 0;

          for (int i = stack.size() - 1; i >= 0; i--) {
            Resource resource = stack.get(i);
            if (resource != null) {
              int priority = packPriorities.getOrDefault(resource.getPackId(), nextFallbackPriority--);
              entries.add(new PunchyAnimationLoader.AnimationResourceEntry(id, resource, priority, discoveryOrder, stackOrder++));
            }
          }

          discoveryOrder++;
        } else {
          try {
            Resource resource = manager.getResourceOrThrow(id);
            int priority = packPriorities.getOrDefault(resource.getPackId(), nextFallbackPriority--);
            entries.add(new PunchyAnimationLoader.AnimationResourceEntry(id, resource, priority, discoveryOrder, 0));
          } catch (Exception var13) {
          }

          discoveryOrder++;
        }
      }

      entries.sort(
        Comparator.<PunchyAnimationLoader.AnimationResourceEntry>comparingInt(entry -> entry.packPriority)
          .reversed()
          .thenComparingInt(entry -> entry.discoveryOrder)
          .thenComparingInt(entry -> entry.stackOrder)
          .thenComparing(entry -> entry.id.toString())
      );
      return entries;
    }
  }

  private static Map<Identifier, Boolean> discoverAnimationResourceIds(ResourceManager manager) {
    Map<Identifier, Boolean> result = new LinkedHashMap<>();
    if (manager == null) {
      return result;
    } else {
      collectAnimationResourceIds(manager, "animations", "punchy", "animations/", result);
      collectAnimationResourceIds(manager, "punchy/animations", "minecraft", "punchy/animations/", result);
      return result;
    }
  }

  private static void collectAnimationResourceIds(ResourceManager manager, String searchPath, String namespace, String prefix, Map<Identifier, Boolean> result) {
    Map<Identifier, Resource> found = manager.findResources(
      searchPath, loc -> loc.getNamespace().equals(namespace) && loc.getPath().startsWith(prefix) && loc.getPath().endsWith(".json")
    );

    for (Identifier id : found.keySet()) {
      result.putIfAbsent(id, Boolean.TRUE);
    }
  }

  private static List<Resource> tryGetResourceStack(ResourceManager manager, Identifier id) {
    if (manager != null && id != null) {
      try {
        List<Resource> stack = manager.getAllResources(id);
        return stack != null && !stack.isEmpty() ? new ArrayList<>(stack) : null;
      } catch (Exception var3) {
        return null;
      }
    } else {
      return null;
    }
  }

  private static Map<String, Integer> resolvePackPriorities() {
    Map<String, Integer> priorities = new HashMap<>();
    List<String> selected = getSelectedResourcePackIdsHighToLow();
    int weight = selected.size();

    for (String packId : selected) {
      if (packId != null && !packId.isBlank()) {
        priorities.putIfAbsent(packId, weight--);
      }
    }

    return priorities;
  }

  private static List<String> getSelectedResourcePackIdsHighToLow() {
    MinecraftClient client = MinecraftClient.getInstance();
    if (client == null) {
      return List.of();
    } else {
      List<String> result = new ArrayList<>();

      try {
        ResourcePackManager repository = client.getResourcePackManager();
        if (repository != null) {
          for (String packId : repository.getEnabledIds()) {
            if (packId != null && !packId.isBlank()) {
              result.add(packId);
            }
          }
        }
      } catch (Exception var5) {
      }

      Collections.reverse(result);
      String builtinPackId = resolveActiveBuiltInPackId(client);
      if (builtinPackId != null && !builtinPackId.isBlank() && !result.contains(builtinPackId)) {
        result.add(0, builtinPackId);
      }

      return result;
    }
  }

  private static String resolveActiveBuiltInPackId(MinecraftClient client) {
    if (client != null && client.getResourceManager() != null) {
      try {
        Identifier id = Identifier.of("minecraft", "punchy/compat/default_tuning.json");
        return client.getResourceManager().getResource(id).<String>map(Resource::getPackId).filter(packId -> packId != null && !packId.isBlank()).orElse(null);
      } catch (Exception var2) {
        return null;
      }
    } else {
      return null;
    }
  }

  private static Map<String, AnimationClip> readClipsFromResource(Resource resource) {
    Map<String, AnimationClip> clips = new HashMap<>();
    if (resource == null) {
      return clips;
    } else {
      try {
        Object var5;
        try (InputStreamReader reader = new InputStreamReader(resource.getInputStream())) {
          JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
          JsonObject animationsObj = json.getAsJsonObject("animations");
          if (animationsObj != null) {
            for (Entry<String, JsonElement> entry : animationsObj.entrySet()) {
              if (entry != null && entry.getKey() != null && entry.getValue().isJsonObject()) {
                AnimationClip clip = buildClip(entry.getKey(), entry.getValue().getAsJsonObject());
                if (clip != null) {
                  clips.put(entry.getKey(), clip);
                }
              }
            }

            return clips;
          }

          var5 = clips;
        }

        return (Map<String, AnimationClip>)var5;
      } catch (Exception var10) {
        return clips;
      }
    }
  }

  private static BoneTrack parseBoneTrack(String boneName, JsonObject data, float animationLength, boolean stretchToLength) {
    BoneTrack track = new BoneTrack(boneName);
    TreeMap<Float, PunchyAnimationLoader.KeyframeBuilder> builders = new TreeMap<>();
    if (data.has("rotation")) {
      JsonElement rotEl = data.get("rotation");
      if (rotEl.isJsonArray()) {
        PunchyAnimationLoader.KeyframeBuilder b = getBuilder(builders, 0.0F);
        b.rotationEuler = parseRotation(rotEl);
        b.rotation = parseEuler(rotEl);
        Vector3f rotV2 = parseRotationV2(rotEl);
        b.rotationPreEulerV2 = rotV2 != null ? new Vector3f(rotV2) : null;
        b.rotationPostEulerV2 = rotV2 != null ? new Vector3f(rotV2) : null;
      } else if (rotEl.isJsonObject()) {
        for (Entry<String, JsonElement> entry : rotEl.getAsJsonObject().entrySet()) {
          PunchyAnimationLoader.KeyframeBuilder b = getBuilder(builders, Float.parseFloat(entry.getKey()));
          b.rotationEuler = parseRotation(entry.getValue());
          b.rotation = parseEuler(entry.getValue());
          Vector3f preV2 = parseRotationEndpointV2(entry.getValue(), "pre");
          Vector3f postV2 = parseRotationEndpointV2(entry.getValue(), "post");
          if (preV2 == null && postV2 == null) {
            Vector3f rotV2 = parseRotationV2(entry.getValue());
            if (rotV2 != null) {
              b.rotationPreEulerV2 = new Vector3f(rotV2);
              b.rotationPostEulerV2 = new Vector3f(rotV2);
            }
          } else {
            b.rotationPreEulerV2 = preV2 != null ? preV2 : (postV2 != null ? new Vector3f(postV2) : null);
            b.rotationPostEulerV2 = postV2 != null ? postV2 : (preV2 != null ? new Vector3f(preV2) : null);
          }

          String interpolation = readInterpolation(entry.getValue());
          if (interpolation != null) {
            b.interpolation = interpolation;
          }
        }
      }
    }

    if (data.has("position")) {
      JsonElement posEl = data.get("position");
      if (posEl.isJsonArray()) {
        PunchyAnimationLoader.KeyframeBuilder bx = getBuilder(builders, 0.0F);
        bx.position = parsePosition(posEl, boneName);
        bx.positionV2 = parsePositionV2(posEl);
      } else if (posEl.isJsonObject()) {
        for (Entry<String, JsonElement> entry : posEl.getAsJsonObject().entrySet()) {
          PunchyAnimationLoader.KeyframeBuilder bx = getBuilder(builders, Float.parseFloat(entry.getKey()));
          bx.position = parsePosition(entry.getValue(), boneName);
          bx.positionV2 = parsePositionV2(entry.getValue());
          String interpolation = readInterpolation(entry.getValue());
          if (interpolation != null) {
            bx.interpolation = interpolation;
          }
        }
      }
    }

    if (data.has("scale")) {
      JsonElement scaleEl = data.get("scale");
      if (scaleEl.isJsonArray()) {
        getBuilder(builders, 0.0F).scale = parseScale(scaleEl, boneName);
      } else if (scaleEl.isJsonObject()) {
        for (Entry<String, JsonElement> entryx : scaleEl.getAsJsonObject().entrySet()) {
          PunchyAnimationLoader.KeyframeBuilder bx = getBuilder(builders, Float.parseFloat(entryx.getKey()));
          bx.scale = parseScale(entryx.getValue(), boneName);
          String interpolation = readInterpolation(entryx.getValue());
          if (interpolation != null) {
            bx.interpolation = interpolation;
          }
        }
      }
    }

    if (stretchToLength && animationLength > 0.0F && !builders.isEmpty()) {
      Float lastTime = builders.lastKey();
      if (lastTime != null && animationLength - lastTime > 1.0E-4F && !builders.containsKey(animationLength)) {
        PunchyAnimationLoader.KeyframeBuilder last = builders.remove(lastTime);
        if (last != null) {
          builders.put(animationLength, last);
        }
      }
    }

    for (Entry<Float, PunchyAnimationLoader.KeyframeBuilder> entryxx : builders.entrySet()) {
      PunchyAnimationLoader.KeyframeBuilder bx = entryxx.getValue();
      Vector3f pos = bx.position != null ? new Vector3f(bx.position) : null;
      Vector3f rotEuler = bx.rotationEuler != null ? new Vector3f(bx.rotationEuler) : null;
      Quaternionf rot = bx.rotation != null ? new Quaternionf(bx.rotation) : null;
      Vector3f scl = bx.scale != null ? new Vector3f(bx.scale) : null;
      String interpolation = bx.interpolation != null ? bx.interpolation : "linear";
      Vector3f posV2 = bx.positionV2 != null ? new Vector3f(bx.positionV2) : null;
      Vector3f rotPreV2 = bx.rotationPreEulerV2 != null ? new Vector3f(bx.rotationPreEulerV2) : null;
      Vector3f rotPostV2 = bx.rotationPostEulerV2 != null ? new Vector3f(bx.rotationPostEulerV2) : null;
      track.addKeyframe(new Keyframe(entryxx.getKey(), pos, rotEuler, rot, scl, interpolation, posV2, rotPreV2, rotPostV2, null, null, null));
    }

    return track;
  }

  private static PunchyAnimationLoader.KeyframeBuilder getBuilder(Map<Float, PunchyAnimationLoader.KeyframeBuilder> map, float time) {
    return map.computeIfAbsent(time, k -> new PunchyAnimationLoader.KeyframeBuilder());
  }

  private static Vector3f parsePosition(JsonElement el, String boneName) {
    JsonElement value = unwrapKeyframeElement(el);
    if (value != null && value.isJsonArray()) {
      float x = value.getAsJsonArray().get(0).getAsFloat();
      float y = value.getAsJsonArray().get(1).getAsFloat();
      float z = value.getAsJsonArray().get(2).getAsFloat();
      return shouldFlipGripZ(boneName) ? new Vector3f(-x, -z, y) : new Vector3f(x, -z, -y);
    } else {
      return new Vector3f(0.0F);
    }
  }

  private static Vector3f parsePositionV2(JsonElement el) {
    JsonElement value = unwrapKeyframeElement(el);
    if (value != null && value.isJsonArray()) {
      float x = value.getAsJsonArray().get(0).getAsFloat();
      float y = value.getAsJsonArray().get(1).getAsFloat();
      float z = value.getAsJsonArray().get(2).getAsFloat();
      return new Vector3f(x, -y, z);
    } else {
      return new Vector3f(0.0F);
    }
  }

  private static Quaternionf parseEuler(JsonElement el) {
    Vector3f e = parseRotation(el);
    float rx = (float)Math.toRadians(e.x);
    float ry = (float)Math.toRadians(e.y);
    float rz = (float)Math.toRadians(e.z);
    return new Quaternionf().rotationZYX(rz, ry, rx);
  }

  private static Vector3f parseRotationEndpoint(JsonElement el, String member) {
    if (el == null || el.isJsonNull()) {
      return null;
    } else if (!el.isJsonObject()) {
      return parseRotation(el);
    } else {
      JsonObject obj = el.getAsJsonObject();
      if (!obj.has(member)) {
        return null;
      } else {
        JsonElement endpoint = obj.get(member);
        return endpoint != null && !endpoint.isJsonNull() ? parseRotation(endpoint) : null;
      }
    }
  }

  private static Vector3f parseRotationEndpointV2(JsonElement el, String member) {
    if (el == null || el.isJsonNull()) {
      return null;
    } else if (!el.isJsonObject()) {
      return parseRotationV2(el);
    } else {
      JsonObject obj = el.getAsJsonObject();
      if (!obj.has(member)) {
        return null;
      } else {
        JsonElement endpoint = obj.get(member);
        return endpoint != null && !endpoint.isJsonNull() ? parseRotationV2(endpoint) : null;
      }
    }
  }

  private static Vector3f parseRotation(JsonElement el) {
    JsonElement value = unwrapKeyframeElement(el);
    if (value != null && value.isJsonArray()) {
      float x = value.getAsJsonArray().get(0).getAsFloat();
      float y = value.getAsJsonArray().get(1).getAsFloat();
      float z = value.getAsJsonArray().get(2).getAsFloat();
      return new Vector3f(x, -z, y);
    } else {
      return new Vector3f(0.0F);
    }
  }

  private static Vector3f parseRotationV2(JsonElement el) {
    JsonElement value = unwrapKeyframeElement(el);
    if (value != null && value.isJsonArray()) {
      float x = value.getAsJsonArray().get(0).getAsFloat();
      float y = value.getAsJsonArray().get(1).getAsFloat();
      float z = value.getAsJsonArray().get(2).getAsFloat();
      return new Vector3f(x, y, z);
    } else {
      return new Vector3f(0.0F);
    }
  }

  private static Vector3f parseScale(JsonElement el, String boneName) {
    JsonElement value = unwrapKeyframeElement(el);
    if (value != null && value.isJsonArray()) {
      float x = value.getAsJsonArray().get(0).getAsFloat();
      float y = value.getAsJsonArray().get(1).getAsFloat();
      float z = value.getAsJsonArray().get(2).getAsFloat();
      return shouldSwapScaleAxes(boneName) ? new Vector3f(x, z, y) : new Vector3f(x, y, z);
    } else {
      return new Vector3f(1.0F, 1.0F, 1.0F);
    }
  }

  private static String readInterpolation(JsonElement el) {
    if (el != null && el.isJsonObject()) {
      JsonObject obj = el.getAsJsonObject();
      if (obj.has("lerp_mode")) {
        return obj.get("lerp_mode").getAsString().trim().toLowerCase(Locale.ROOT);
      } else {
        return obj.has("easing") ? obj.get("easing").getAsString().trim().toLowerCase(Locale.ROOT) : null;
      }
    } else {
      return null;
    }
  }

  private static boolean shouldSwapScaleAxes(String boneName) {
    if (boneName == null) {
      return false;
    } else {
      String name = boneName.toLowerCase(Locale.ROOT);
      return name.contains("item");
    }
  }

  private static boolean shouldFlipGripZ(String boneName) {
    if (boneName == null) {
      return false;
    } else {
      String name = boneName.toLowerCase(Locale.ROOT);
      return name.contains("itemgrip");
    }
  }

  private static JsonElement unwrapKeyframeElement(JsonElement el) {
    if (el == null || el.isJsonNull()) {
      return null;
    } else if (!el.isJsonObject()) {
      return el;
    } else {
      JsonObject obj = el.getAsJsonObject();
      if (obj.has("post")) {
        return obj.get("post");
      } else if (obj.has("vector")) {
        return obj.get("vector");
      } else {
        return obj.has("pre") ? obj.get("pre") : el;
      }
    }
  }

  static void parseEffects(AnimationClip clip, JsonObject animData) {
    if (clip != null && animData != null) {
      if (animData.has("effects")) {
        collectEffectStrings(clip, animData.get("effects"));
      }

      if (animData.has("effect")) {
        collectEffectStrings(clip, animData.get("effect"));
      }

      if (animData.has("events")) {
        collectEffectStrings(clip, animData.get("events"));
      }

      if (animData.has("event")) {
        collectEffectStrings(clip, animData.get("event"));
      }

      if (animData.has("sound_effects")) {
        collectSoundEffects(clip, animData.get("sound_effects"));
      }
    }
  }

  static void parseTimelineEffects(AnimationClip clip, JsonObject animData) {
    if (clip != null && animData != null && animData.has("timeline")) {
      JsonObject timeline = animData.getAsJsonObject("timeline");

      for (Entry<String, JsonElement> entry : timeline.entrySet()) {
        float time = parseTime(entry.getKey());
        collectTimelineEffects(clip, time, entry.getValue());
      }
    }
  }

  private static void collectEffectStrings(AnimationClip clip, JsonElement element) {
    if (clip != null && element != null && !element.isJsonNull()) {
      if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
        String value = element.getAsString();
        if (value != null && !value.isEmpty()) {
          String[] parts = value.split(";");

          for (String part : parts) {
            String trimmed = part.trim();
            if (!trimmed.isEmpty()) {
              clip.addEffect(trimmed.toLowerCase(Locale.ROOT));
            }
          }
        }
      } else if (element.isJsonArray()) {
        for (JsonElement child : element.getAsJsonArray()) {
          collectEffectStrings(clip, child);
        }
      } else {
        if (element.isJsonObject()) {
          JsonObject obj = element.getAsJsonObject();

          for (Entry<String, JsonElement> entry : obj.entrySet()) {
            collectEffectStrings(clip, entry.getValue());
          }
        }
      }
    }
  }

  private static void collectTimelineEffects(AnimationClip clip, float time, JsonElement element) {
    if (clip != null && element != null && !element.isJsonNull()) {
      if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
        String value = element.getAsString();
        if (value != null && !value.isEmpty()) {
          String[] parts = value.split(";");

          for (String part : parts) {
            String trimmed = part.trim();
            if (!trimmed.isEmpty()) {
              clip.addTimelineEffect(time, trimmed.toLowerCase(Locale.ROOT));
            }
          }
        }
      } else if (element.isJsonArray()) {
        for (JsonElement child : element.getAsJsonArray()) {
          collectTimelineEffects(clip, time, child);
        }
      } else {
        if (element.isJsonObject()) {
          JsonObject obj = element.getAsJsonObject();

          for (Entry<String, JsonElement> entry : obj.entrySet()) {
            collectTimelineEffects(clip, time, entry.getValue());
          }
        }
      }
    }
  }

  private static void collectSoundEffects(AnimationClip clip, JsonElement element) {
    if (clip != null && element != null && !element.isJsonNull() && element.isJsonObject()) {
      JsonObject obj = element.getAsJsonObject();

      for (Entry<String, JsonElement> entry : obj.entrySet()) {
        float time = parseTime(entry.getKey());
        JsonElement value = entry.getValue();
        if (value != null && value.isJsonObject()) {
          JsonObject soundObj = value.getAsJsonObject();
          if (soundObj.has("effect")) {
            String effect = soundObj.get("effect").getAsString();
            if (effect != null && !effect.isBlank()) {
              clip.addSoundEffect(time, effect.trim());
            }
          }
        } else if (value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isString()) {
          String effect = value.getAsString();
          if (effect != null && !effect.isBlank()) {
            clip.addSoundEffect(time, effect.trim());
          }
        }
      }
    }
  }

  private static float parseTime(String key) {
    if (key != null && !key.isEmpty()) {
      try {
        return Float.parseFloat(key);
      } catch (NumberFormatException var2) {
        return 0.0F;
      }
    } else {
      return 0.0F;
    }
  }

  private static PunchyAnimationLoader.LoopInfo parseLoopInfo(JsonObject animData) {
    boolean loop = false;
    boolean holdOnLastFrame = false;
    if (animData != null && animData.has("loop")) {
      JsonElement loopEl = animData.get("loop");
      if (loopEl.isJsonPrimitive()) {
        if (loopEl.getAsJsonPrimitive().isBoolean()) {
          loop = loopEl.getAsBoolean();
        } else if (loopEl.getAsJsonPrimitive().isString()) {
          String value = loopEl.getAsString().toLowerCase(Locale.ROOT).trim();
          if ("hold_on_last_frame".equals(value)) {
            holdOnLastFrame = true;
          } else if ("loop".equals(value) || "true".equals(value)) {
            loop = true;
          }
        }
      }
    }

    return new PunchyAnimationLoader.LoopInfo(loop, holdOnLastFrame);
  }

  private static AnimationClip buildClip(String name, JsonObject animData) {
    if (name != null && animData != null) {
      float length = animData.has("animation_length") ? animData.get("animation_length").getAsFloat() : 0.0F;
      PunchyAnimationLoader.LoopInfo loopInfo = parseLoopInfo(animData);
      AnimationClip clip = new AnimationClip(name, length, loopInfo.loop);
      clip.setHoldOnLastFrame(loopInfo.holdOnLastFrame);
      clip.setLengthDefined(animData.has("animation_length"));
      clip.setLoopDefined(animData.has("loop"));
      if (animData.has("bones")) {
        JsonObject bonesObj = animData.getAsJsonObject("bones");

        for (String boneName : bonesObj.keySet()) {
          JsonObject boneData = bonesObj.getAsJsonObject(boneName);
          clip.addTrack(parseBoneTrack(boneName, boneData, length, loopInfo.holdOnLastFrame));
        }
      }

      parseEffects(clip, animData);
      parseTimelineEffects(clip, animData);
      return clip;
    } else {
      return null;
    }
  }

  public static String optionIdFromPackId(String packId) {
    if (packId != null && !packId.isBlank()) {
      String normalized = packId.trim().toLowerCase(Locale.ROOT);
      if (isPunchyBuiltInPackId(normalized)) {
        return "pack:punchy:punchy";
      } else if ("vanilla".equals(normalized) || "mod_resources".equals(normalized)) {
        return "punchy_default";
      } else {
        return normalized.startsWith("pack:") ? normalized : "pack:" + normalized;
      }
    } else {
      return "punchy_default";
    }
  }

  private static boolean isPunchyBuiltInPackId(String packId) {
    if (packId != null && !packId.isBlank()) {
      String normalized = packId.trim().toLowerCase(Locale.ROOT);
      return "punchy".equals(normalized)
        || normalized.startsWith("punchy:")
        || normalized.endsWith(":punchy")
        || normalized.endsWith("/punchy")
        || normalized.endsWith("\\punchy")
        || "builtin/punchy".equals(normalized)
        || "builtin\\punchy".equals(normalized);
    } else {
      return false;
    }
  }

  private record AnimationResourceEntry(Identifier id, Resource resource, int packPriority, int discoveryOrder, int stackOrder) {
  }

  private static class KeyframeBuilder {
    Vector3f position;
    Vector3f positionV2;
    Vector3f rotationEuler;
    Quaternionf rotation;
    Vector3f scale;
    String interpolation;
    Vector3f rotationPreEulerV2;
    Vector3f rotationPostEulerV2;

    private KeyframeBuilder() {
    }
  }

  private record LoopInfo(boolean loop, boolean holdOnLastFrame) {
  }
}
