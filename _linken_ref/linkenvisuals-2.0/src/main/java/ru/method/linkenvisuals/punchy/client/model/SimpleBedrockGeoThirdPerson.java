package ru.method.linkenvisuals.punchy.client.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class SimpleBedrockGeoThirdPerson {
  public static Map<String, ModelPart> loadedParts = new HashMap<>();
  public static Map<String, Vector3f> bedrockLocalPivots = new HashMap<>();
  public static Map<String, String> parentByName = new HashMap<>();
  public static Map<String, Matrix4f> restWorldByName = new HashMap<>();

  public SimpleBedrockGeoThirdPerson() {
  }

  public static void load(Identifier geoId) {
    try {
      Resource resource = MinecraftClient.getInstance().getResourceManager().getResourceOrThrow(geoId);
      JsonObject json = JsonParser.parseReader(new InputStreamReader(resource.getInputStream())).getAsJsonObject();
      JsonArray geos = json.getAsJsonArray("minecraft:geometry");
      if (geos == null || geos.isEmpty()) {
        return;
      }

      JsonObject geo = geos.get(0).getAsJsonObject();
      JsonArray bones = geo.getAsJsonArray("bones");
      if (bones == null) {
        return;
      }

      ModelData mesh = new ModelData();
      ModelPartData root = mesh.getRoot();
      Map<String, ModelPartData> definitions = new HashMap<>();
      Map<String, float[]> pivotByName = new HashMap<>();
      bedrockLocalPivots.clear();
      parentByName.clear();

      for (JsonElement boneEl : bones) {
        JsonObject bone = boneEl.getAsJsonObject();
        String name = bone.get("name").getAsString();
        if (bone.has("parent")) {
          parentByName.put(name, bone.get("parent").getAsString());
        }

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

      for (JsonElement boneEl : bones) {
        JsonObject bonex = boneEl.getAsJsonObject();
        String namex = bonex.get("name").getAsString();
        String parentName = bonex.has("parent") ? bonex.get("parent").getAsString() : null;
        float px = 0.0F;
        float py = 0.0F;
        float pz = 0.0F;
        float rx = 0.0F;
        float ry = 0.0F;
        float rz = 0.0F;
        if (bonex.has("pivot")) {
          JsonArray pivot = bonex.getAsJsonArray("pivot");
          px = pivot.get(0).getAsFloat();
          py = pivot.get(1).getAsFloat();
          pz = pivot.get(2).getAsFloat();
        }

        if (bonex.has("rotation")) {
          JsonArray rotation = bonex.getAsJsonArray("rotation");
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

        bedrockLocalPivots.put(namex, new Vector3f(localX, localY, localZ));
        ModelPartBuilder cubes = ModelPartBuilder.create();
        if (bonex.has("cubes")) {
          for (JsonElement cubeEl : bonex.getAsJsonArray("cubes")) {
            JsonObject cube = cubeEl.getAsJsonObject();
            JsonArray origin = cube.getAsJsonArray("origin");
            JsonArray size = cube.getAsJsonArray("size");
            JsonArray uv = cube.getAsJsonArray("uv");
            float ox = origin.get(0).getAsFloat();
            float oy = origin.get(1).getAsFloat();
            float oz = origin.get(2).getAsFloat();
            float sx = size.get(0).getAsFloat();
            float sy = size.get(1).getAsFloat();
            float sz = size.get(2).getAsFloat();
            int u = uv.get(0).getAsInt();
            int v = uv.get(1).getAsInt();
            float mcBoxX = ox - px;
            float mcBoxY = py - (oy + sy);
            float mcBoxZ = oz - pz;
            cubes.uv(u, v).cuboid(mcBoxX, mcBoxY, mcBoxZ, sx, sy, sz);
          }
        }

        ModelPartData parentDef = parentName != null ? definitions.get(parentName) : root;
        if (parentDef == null) {
          parentDef = root;
        }

        float renderPX = px;
        float renderPY = 28.0F - py;
        float renderPZ = pz;
        if (parentName != null) {
          JsonObject pBone = null;

          for (JsonElement el : bones) {
            if (el.getAsJsonObject().get("name").getAsString().equals(parentName)) {
              pBone = el.getAsJsonObject();
              break;
            }
          }

          if (pBone != null && pBone.has("pivot")) {
            JsonArray pPivot = pBone.getAsJsonArray("pivot");
            renderPX = px - pPivot.get(0).getAsFloat();
            renderPY = pPivot.get(1).getAsFloat() - py;
            renderPZ = pPivot.get(2).getAsFloat() - pz;
          }
        }

        renderPZ = -renderPZ;
        float radX = (float)Math.toRadians(rx);
        float radY = (float)Math.toRadians(ry);
        float radZ = (float)Math.toRadians(rz);
        definitions.put(namex, parentDef.addChild(namex, cubes, ModelTransform.of(renderPX, renderPY, renderPZ, radX, radY, radZ)));
      }

      ModelPart rootPart = TexturedModelData.of(mesh, 64, 64).createModel();
      loadedParts.clear();
      restWorldByName.clear();

      for (JsonElement boneEl : bones) {
        JsonObject bonexx = boneEl.getAsJsonObject();
        String namexx = bonexx.get("name").getAsString();

        try {
          ModelPart part = findChildRecursive(rootPart, namexx);
          if (part != null) {
            loadedParts.put(namexx, part);
          }
        } catch (Exception var42) {
        }
      }

      for (String boneName : loadedParts.keySet()) {
        Matrix4f world = buildRestWorldMatrix(boneName, new HashSet<>());
        if (world != null) {
          restWorldByName.put(boneName, world);
        }
      }
    } catch (Exception var43) {
    }
  }

  private static ModelPart findChildRecursive(ModelPart root, String name) {
    if (root != null && name != null) {
      try {
        ModelPart direct = root.getChild(name);
        if (direct != null) {
          return direct;
        }
      } catch (Throwable var6) {
      }

      Map<String, ModelPart> children = getChildren(root);
      if (children != null && !children.isEmpty()) {
        for (Entry<String, ModelPart> entry : children.entrySet()) {
          String key = entry.getKey();
          if (key != null && key.equals(name)) {
            return entry.getValue();
          }
        }

        for (ModelPart child : children.values()) {
          ModelPart found = findChildRecursive(child, name);
          if (found != null) {
            return found;
          }
        }

        return null;
      } else {
        return null;
      }
    } else {
      return null;
    }
  }

  private static Map<String, ModelPart> getChildren(ModelPart part) {
    for (Class<?> type = part.getClass(); type != null && type != Object.class; type = type.getSuperclass()) {
      for (Field field : type.getDeclaredFields()) {
        if (Map.class.isAssignableFrom(field.getType())) {
          try {
            field.setAccessible(true);
            if (field.get(part) instanceof Map<?, ?> map) {
              return (Map<String, ModelPart>)map;
            }
          } catch (IllegalAccessException var8) {
          }
        }
      }
    }

    return null;
  }

  private static Matrix4f buildRestWorldMatrix(String boneName, Set<String> visited) {
    if (boneName != null && !visited.contains(boneName)) {
      visited.add(boneName);
      ModelPart part = loadedParts.get(boneName);
      if (part == null) {
        return null;
      } else {
        Matrix4f local = new Matrix4f()
          .translate(part.pivotX, part.pivotY, part.pivotZ)
          .rotateZ(part.roll)
          .rotateY(part.yaw)
          .rotateX(part.pitch)
          .scale(part.xScale, part.yScale, part.zScale);
        String parent = parentByName.get(boneName);
        if (parent == null) {
          return local;
        } else {
          Matrix4f parentWorld = buildRestWorldMatrix(parent, visited);
          return parentWorld == null ? local : parentWorld.mul(local, new Matrix4f());
        }
      }
    } else {
      return null;
    }
  }
}
