package ru.method.linkenvisuals.punchy.client.bedrockitems;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import ru.method.linkenvisuals.punchy.mixin.client.accessor.ModelPartAccessor;

final class BedrockItemGeoLoader {
  private BedrockItemGeoLoader() {
  }

  static BedrockItemGeoModel load(ResourceManager manager, Identifier geoId) {
    if (manager != null && geoId != null) {
      try {
        Resource resource = manager.getResourceOrThrow(geoId);
        JsonObject json = JsonParser.parseReader(new InputStreamReader(resource.getInputStream())).getAsJsonObject();
        JsonArray geos = json.getAsJsonArray("minecraft:geometry");
        if (geos != null && !geos.isEmpty()) {
          JsonObject geo = geos.get(0).getAsJsonObject();
          JsonArray bones = geo.getAsJsonArray("bones");
          if (bones == null) {
            return null;
          } else {
            int texW = 64;
            int texH = 64;
            if (geo.has("description")) {
              JsonObject desc = geo.getAsJsonObject("description");
              if (desc != null) {
                if (desc.has("texture_width")) {
                  texW = desc.get("texture_width").getAsInt();
                }

                if (desc.has("texture_height")) {
                  texH = desc.get("texture_height").getAsInt();
                }
              }
            } else {
              if (geo.has("texture_width")) {
                texW = geo.get("texture_width").getAsInt();
              }

              if (geo.has("texture_height")) {
                texH = geo.get("texture_height").getAsInt();
              }
            }

            ModelData mesh = new ModelData();
            ModelPartData root = mesh.getRoot();
            Map<String, ModelPartData> definitions = new HashMap<>();
            Map<String, float[]> pivotByName = new HashMap<>();
            Map<String, String> parentByBone = new HashMap<>();
            Map<String, List<BedrockItemGeoModel.BedrockCube>> cubesByBone = new HashMap<>();

            for (JsonElement boneEl : bones) {
              JsonObject bone = boneEl.getAsJsonObject();
              String name = bone.get("name").getAsString();
              float px = 0.0F;
              float py = 0.0F;
              float pz = 0.0F;
              if (bone.has("pivot")) {
                JsonArray pivot = bone.getAsJsonArray("pivot");
                px = getFloat(pivot, 0);
                py = getFloat(pivot, 1);
                pz = getFloat(pivot, 2);
              }

              pivotByName.put(name, new float[]{px, py, pz});
            }

            for (JsonElement boneEl : bones) {
              JsonObject bone = boneEl.getAsJsonObject();
              String name = bone.get("name").getAsString();
              String parentName = bone.has("parent") ? bone.get("parent").getAsString() : null;
              if (parentName != null) {
                parentByBone.put(name, parentName);
              }

              float px = 0.0F;
              float py = 0.0F;
              float pz = 0.0F;
              float rx = 0.0F;
              float ry = 0.0F;
              float rz = 0.0F;
              if (bone.has("pivot")) {
                JsonArray pivot = bone.getAsJsonArray("pivot");
                px = getFloat(pivot, 0);
                py = getFloat(pivot, 1);
                pz = getFloat(pivot, 2);
              }

              if (bone.has("rotation")) {
                JsonArray rotation = bone.getAsJsonArray("rotation");
                rx = -getFloat(rotation, 0);
                ry = -getFloat(rotation, 1);
                rz = getFloat(rotation, 2);
              }

              ModelPartBuilder cubes = ModelPartBuilder.create();
              if (bone.has("cubes")) {
                for (JsonElement cubeEl : bone.getAsJsonArray("cubes")) {
                  JsonObject cube = cubeEl.getAsJsonObject();
                  JsonArray origin = cube.getAsJsonArray("origin");
                  JsonArray size = cube.getAsJsonArray("size");
                  if (origin != null && size != null) {
                    float ox = getFloat(origin, 0);
                    float oy = getFloat(origin, 1);
                    float oz = getFloat(origin, 2);
                    float sx = getFloat(size, 0);
                    float sy = getFloat(size, 1);
                    float sz = getFloat(size, 2);
                    float inflate = 0.0F;
                    if (cube.has("inflate")) {
                      inflate = cube.get("inflate").getAsFloat();
                      if (inflate < 0.0F) {
                        inflate = 0.0F;
                      }
                    }

                    boolean mirror = cube.has("mirror") && cube.get("mirror").getAsBoolean();
                    float pivotX = ox;
                    float pivotY = oy;
                    float pivotZ = oz;
                    if (cube.has("pivot")) {
                      JsonArray cubePivot = cube.getAsJsonArray("pivot");
                      if (cubePivot != null && cubePivot.size() >= 3) {
                        pivotX = getFloat(cubePivot, 0);
                        pivotY = getFloat(cubePivot, 1);
                        pivotZ = getFloat(cubePivot, 2);
                      }
                    }

                    float rotX = 0.0F;
                    float rotY = 0.0F;
                    float rotZ = 0.0F;
                    if (cube.has("rotation")) {
                      JsonArray cubeRot = cube.getAsJsonArray("rotation");
                      if (cubeRot != null && cubeRot.size() >= 3) {
                        rotX = -getFloat(cubeRot, 0);
                        rotY = -getFloat(cubeRot, 1);
                        rotZ = getFloat(cubeRot, 2);
                      }
                    }

                    if (inflate > 0.0F) {
                      ox -= inflate;
                      oy -= inflate;
                      oz -= inflate;
                      sx += inflate * 2.0F;
                      sy += inflate * 2.0F;
                      sz += inflate * 2.0F;
                    }

                    float localOx = ox - px;
                    float localOy = oy - py;
                    float localOz = oz - pz;
                    float mcBoxX = toModelX(localOx + sx);
                    float mcBoxY = toModelY(localOy);
                    float mcBoxZ = toModelZ(localOz);
                    float x2 = mcBoxX + sx;
                    float y2 = mcBoxY + sy;
                    float z2 = mcBoxZ + sz;
                    float localPivotX = toModelX(pivotX - px);
                    float localPivotY = toModelY(pivotY - py);
                    float localPivotZ = toModelZ(pivotZ - pz);
                    float radX = (float)Math.toRadians(rotX);
                    float radY = (float)Math.toRadians(rotY);
                    float radZ = (float)Math.toRadians(rotZ);
                    if (cube.has("uv") && cube.get("uv").isJsonObject()) {
                      JsonObject uvObj = cube.getAsJsonObject("uv");
                      Map<Direction, BedrockItemGeoModel.BedrockFace> faces = parseFaces(uvObj);
                      if (!faces.isEmpty()) {
                        cubesByBone.computeIfAbsent(name, key -> new ArrayList<>())
                          .add(
                            new BedrockItemGeoModel.BedrockCube(
                              mcBoxX, mcBoxY, mcBoxZ, x2, y2, z2, faces, mirror, localPivotX, localPivotY, localPivotZ, radX, radY, radZ
                            )
                          );
                        continue;
                      }
                    }

                    if (cube.has("uv") && cube.get("uv").isJsonArray()) {
                      JsonArray uv = cube.getAsJsonArray("uv");
                      if (uv != null && uv.size() >= 2) {
                        int u = uv.get(0).getAsInt();
                        int v = uv.get(1).getAsInt();
                        cubes.uv(u, v).cuboid(mcBoxX, mcBoxY, mcBoxZ, sx, sy, sz);
                      }
                    }
                  }
                }
              }

              ModelPartData parentDef = parentName != null ? definitions.get(parentName) : root;
              if (parentDef == null) {
                parentDef = root;
              }

              float localPX = px;
              float localPY = py;
              float localPZ = pz;
              if (parentName != null) {
                float[] pPivot = pivotByName.get(parentName);
                if (pPivot != null) {
                  localPX = px - pPivot[0];
                  localPY = py - pPivot[1];
                  localPZ = pz - pPivot[2];
                }
              }

              float renderPX = toModelX(localPX);
              float renderPY = toModelY(localPY);
              float renderPZ = toModelZ(localPZ);
              float radXx = (float)Math.toRadians(rx);
              float radYx = (float)Math.toRadians(ry);
              float radZx = (float)Math.toRadians(rz);
              definitions.put(name, parentDef.addChild(name, cubes, ModelTransform.of(renderPX, renderPY, renderPZ, radXx, radYx, radZx)));
            }

            ModelPart rootPart = TexturedModelData.of(mesh, texW, texH).createModel();
            Map<String, ModelPart> parts = new HashMap<>();
            collectParts(rootPart, parts);
            return new BedrockItemGeoModel(rootPart, parts, texW, texH, parentByBone, cubesByBone);
          }
        } else {
          return null;
        }
      } catch (Exception var64) {
        return null;
      }
    } else {
      return null;
    }
  }

  private static float getFloat(JsonArray array, int index) {
    return array != null && index >= 0 && index < array.size() ? array.get(index).getAsFloat() : 0.0F;
  }

  private static float toModelX(float x) {
    return -x;
  }

  private static float toModelY(float y) {
    return y;
  }

  private static float toModelZ(float z) {
    return z;
  }

  private static void collectParts(ModelPart part, Map<String, ModelPart> out) {
    if (part != null) {
      if (((Object)part) instanceof ModelPartAccessor accessor) {
        Map<String, ModelPart> children = accessor.punchy$getChildren();
        if (children != null) {
          for (Entry<String, ModelPart> entry : children.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
              out.put(entry.getKey(), entry.getValue());
              collectParts(entry.getValue(), out);
            }
          }
        }
      }
    }
  }

  private static Map<Direction, BedrockItemGeoModel.BedrockFace> parseFaces(JsonObject uvObj) {
    Map<Direction, BedrockItemGeoModel.BedrockFace> faces = new HashMap<>();
    if (uvObj == null) {
      return faces;
    } else {
      for (Entry<String, JsonElement> entry : uvObj.entrySet()) {
        Direction dir = parseDirection(entry.getKey());
        if (dir != null && entry.getValue().isJsonObject()) {
          JsonObject face = entry.getValue().getAsJsonObject();
          if (face.has("uv") && face.has("uv_size")) {
            JsonArray uv = face.getAsJsonArray("uv");
            JsonArray size = face.getAsJsonArray("uv_size");
            if (uv != null && size != null && uv.size() >= 2 && size.size() >= 2) {
              float u = uv.get(0).getAsFloat();
              float v = uv.get(1).getAsFloat();
              float uSize = size.get(0).getAsFloat();
              float vSize = size.get(1).getAsFloat();
              int rotation = 0;
              if (face.has("uv_rotation")) {
                rotation = face.get("uv_rotation").getAsInt();
              } else if (face.has("rotation")) {
                rotation = face.get("rotation").getAsInt();
              }

              faces.put(dir, new BedrockItemGeoModel.BedrockFace(u, v, uSize, vSize, rotation));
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
}
