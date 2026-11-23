package ru.method.linkenvisuals.punchy.client.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import org.joml.Vector3f;

public class SimpleBedrockGeo {
  public static Map<String, ModelPart> loadedParts = new HashMap<>();
  public static Map<String, Vector3f> bedrockLocalPivots = new HashMap<>();

  public SimpleBedrockGeo() {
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

        bedrockLocalPivots.put(name, new Vector3f(localX, localY, localZ));
        ModelPartBuilder cubes = ModelPartBuilder.create();
        if (bone.has("cubes")) {
          for (JsonElement cubeEl : bone.getAsJsonArray("cubes")) {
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
        definitions.put(name, parentDef.addChild(name, cubes, ModelTransform.of(renderPX, renderPY, renderPZ, radX, radY, radZ)));
      }

      ModelPart rootPart = TexturedModelData.of(mesh, 64, 64).createModel();
      loadedParts.clear();

      try {
        ModelPart cameraAnimation = rootPart.getChild("camera_animation");
        ModelPart camera = cameraAnimation != null ? cameraAnimation.getChild("camera") : null;
        if (camera == null) {
          camera = rootPart.getChild("camera");
        }

        if (cameraAnimation == null) {
          cameraAnimation = camera;
        }

        ModelPart body = camera != null ? camera.getChild("body") : null;
        loadedParts.put("camera_animation", cameraAnimation);
        loadedParts.put("camera", camera);
        loadedParts.put("body", body);
        if (body != null) {
          ModelPart rightArm = body.getChild("right_arm");
          ModelPart leftArm = body.getChild("left_arm");
          loadedParts.put("right_arm", rightArm);
          loadedParts.put("left_arm", leftArm);
          loadedParts.put("torso", body.getChild("torso"));
          loadedParts.put("head", body.getChild("head"));
          if (rightArm != null) {
            try {
              loadedParts.put("item_right", rightArm.getChild("item_right"));
              ModelPart itemRight = loadedParts.get("item_right");
              if (itemRight != null) {
                loadedParts.put("itemgrip_right", itemRight.getChild("itemgrip_right"));
                ModelPart gripRight = loadedParts.get("itemgrip_right");
                if (gripRight != null) {
                  try {
                    loadedParts.put("itembase_right", gripRight.getChild("bone"));
                  } catch (Exception var46) {
                  }

                  try {
                    loadedParts.put("itemtop_right", gripRight.getChild("top2"));
                  } catch (Exception var45) {
                  }
                }
              }
            } catch (Exception var47) {
            }
          }

          if (leftArm != null) {
            try {
              loadedParts.put("item_left", leftArm.getChild("item_left"));
              ModelPart itemLeft = loadedParts.get("item_left");
              if (itemLeft != null) {
                loadedParts.put("itemgrip_left", itemLeft.getChild("itemgrip_left"));
                ModelPart gripLeft = loadedParts.get("itemgrip_left");
                if (gripLeft != null) {
                  try {
                    loadedParts.put("itembase_left", gripLeft.getChild("base"));
                  } catch (Exception var43) {
                  }

                  try {
                    loadedParts.put("itemtop_left", gripLeft.getChild("top"));
                  } catch (Exception var42) {
                  }
                }
              }
            } catch (Exception var44) {
            }
          }
        }
      } catch (Exception var48) {
      }
    } catch (Exception var49) {
    }
  }
}
