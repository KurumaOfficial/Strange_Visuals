package ru.method.linkenvisuals.punchy.client.render;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.model.CubeFace;
import net.minecraft.client.render.model.CubeFace.Corner;
import net.minecraft.client.render.model.CubeFace.DirectionIds;
import net.minecraft.client.texture.MissingSprite;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import ru.method.linkenvisuals.punchy.client.animation.ItemAnimationManager;
import ru.method.linkenvisuals.punchy.client.model.ItemModelDefinition;
import ru.method.linkenvisuals.punchy.client.modelparts.ModelPartsParticleSystem;
import ru.method.linkenvisuals.punchy.client.modelparts.ModelPartsSystem;
import ru.method.linkenvisuals.punchy.client.modelparts.util.ModelPartMath;
import ru.method.linkenvisuals.punchy.util.ResourceLocationCompat;

public final class CustomItemModelRenderer {
  private static final Identifier ITEM_ATLAS_ID = ResourceLocationCompat.fromNamespaceAndPath("minecraft", "items");
  private static final Identifier ITEM_ATLAS_TEXTURE = ResourceLocationCompat.fromNamespaceAndPath("minecraft", "textures/atlas/items.png");
  private static final float MODEL_UNIT = 0.0625F;
  private static final int MAX_MODEL_EMISSION = 15;

  private CustomItemModelRenderer() {
  }

  public static boolean tryRender(
    ItemStack stack, ClientPlayerEntity player, Arm arm, MatrixStack poseStack, VertexConsumerProvider buffer, int packedLight, float partialTicks
  ) {
    return tryRender(stack, player, arm, poseStack, buffer, packedLight, partialTicks, true);
  }

  public static boolean tryRender(
    ItemStack stack,
    ClientPlayerEntity player,
    Arm arm,
    MatrixStack poseStack,
    VertexConsumerProvider buffer,
    int packedLight,
    float partialTicks,
    boolean applyDisplay
  ) {
    if (stack != null && !stack.isEmpty() && player != null && arm != null) {
      Identifier modelId = ModelPartsSystem.get().resolveItemModelId(stack, player);
      if (modelId == null) {
        return false;
      } else {
        ItemModelDefinition model = ModelPartsSystem.get().getItemModel(modelId);
        if (model != null && !model.getElements().isEmpty()) {
          ItemModelDefinition.Pose pose = model.getPose(arm);
          ItemAnimationManager.applyToParts(arm, pose.getParts(), partialTicks);
          poseStack.push();
          poseStack.scale(0.0625F, 0.0625F, 0.0625F);
          if (applyDisplay) {
            applyDisplayTransform(model, arm, poseStack);
          }

          poseStack.translate(-0.5F, -0.5F, -0.5F);
          Map<String, Matrix4f> particleBoneMatrices = new HashMap<>();
          Map<String, Matrix4f> renderBoneTransforms = collectRenderBoneTransforms(pose, particleBoneMatrices, poseStack.peek().getPositionMatrix());
          ModelPartsParticleSystem.setRenderRoot(arm, poseStack.peek().getPositionMatrix());
          ModelPartsParticleSystem.emitDefinitionForRenderBones(MinecraftClient.getInstance(), arm, renderBoneTransforms, ToolTuning.getParticleEmitters(stack));
          ModelPartsParticleSystem.emitPendingForRenderBones(MinecraftClient.getInstance(), arm, renderBoneTransforms);
          ModelPartsParticleSystem.renderForArm(MinecraftClient.getInstance(), arm, buffer, poseStack, packedLight);
          renderElements(model, pose, poseStack, buffer, packedLight);
          poseStack.pop();
          return true;
        } else {
          return false;
        }
      }
    } else {
      return false;
    }
  }

  private static Map<String, Matrix4f> collectRenderBoneTransforms(ItemModelDefinition.Pose pose, Map<String, Matrix4f> cache, Matrix4f rootRenderMatrix) {
    Map<String, Matrix4f> out = new HashMap<>();
    if (pose != null && rootRenderMatrix != null) {
      for (String boneName : pose.getParts().keySet()) {
        Matrix4f boneMatrix = computeWorldMatrix(boneName, pose, cache);
        if (boneMatrix != null) {
          Matrix4f finalMatrix = new Matrix4f(rootRenderMatrix).mul(boneMatrix);
          out.put(boneName, finalMatrix);
        }
      }

      return out;
    } else {
      return out;
    }
  }

  private static void renderElements(
    ItemModelDefinition model, ItemModelDefinition.Pose pose, MatrixStack poseStack, VertexConsumerProvider buffer, int packedLight
  ) {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc != null) {
      SpriteAtlasTexture atlas;
      try {
        atlas = mc.getBakedModelManager().getAtlas(ITEM_ATLAS_ID);
      } catch (NullPointerException var20) {
        return;
      }

      Sprite missing = atlas.getSprite(MissingSprite.getMissingSpriteId());
      Map<String, Matrix4f> boneMatrices = new HashMap<>();

      for (ItemModelDefinition.Element element : model.getElements()) {
        Matrix4f boneMatrix = computeWorldMatrix(element.getBoneName(), pose, boneMatrices);
        if (boneMatrix != null) {
          EnumMap<Direction, ItemModelDefinition.Face> faces = element.getFaces();
          if (faces != null && !faces.isEmpty()) {
            poseStack.push();
            poseStack.peek().getPositionMatrix().mul(boneMatrix);
            poseStack.peek().getNormalMatrix().mul(new Matrix3f(boneMatrix));
            int elementPackedLight = applyEmission(packedLight, element.getLightEmission());

            for (Entry<Direction, ItemModelDefinition.Face> entry : faces.entrySet()) {
              ItemModelDefinition.Face face = entry.getValue();
              if (face != null) {
                Identifier spriteId = resolveTexture(model, face.getTextureRef());
                Sprite sprite = spriteId != null ? atlas.getSprite(spriteId) : missing;
                if (sprite != null && sprite != missing) {
                  VertexConsumer consumer = buffer.getBuffer(RenderLayer.getEntityTranslucent(ITEM_ATLAS_TEXTURE));
                  emitFace(
                    poseStack.peek(),
                    consumer,
                    entry.getKey(),
                    element.getFrom(),
                    element.getTo(),
                    face,
                    sprite,
                    elementPackedLight,
                    model.getTextureWidth(),
                    model.getTextureHeight()
                  );
                }
              }
            }

            poseStack.pop();
          }
        }
      }
    }
  }

  private static int applyEmission(int packedLight, int emission) {
    if (emission <= 0) {
      return packedLight;
    } else {
      int normalized = Math.round(Math.min(emission, 15) * 1.0F);
      int sky = LightmapTextureManager.getSkyLightCoordinates(packedLight);
      int block = LightmapTextureManager.getBlockLightCoordinates(packedLight);
      int outSky = Math.max(sky, normalized);
      int outBlock = Math.max(block, normalized);
      return LightmapTextureManager.pack(outBlock, outSky);
    }
  }

  private static Matrix4f computeWorldMatrix(String boneName, ItemModelDefinition.Pose pose, Map<String, Matrix4f> cache) {
    if (boneName != null && pose != null) {
      Matrix4f cached = cache.get(boneName);
      if (cached != null) {
        return cached;
      } else {
        Map<String, ModelPart> parts = pose.getParts();
        ModelPart part = parts.get(boneName);
        if (part == null) {
          return null;
        } else {
          Matrix4f local = ModelPartMath.getLocalMatrix(part);
          String parent = pose.getParentByBone().get(boneName);
          Matrix4f world;
          if (parent != null) {
            Matrix4f parentMatrix = computeWorldMatrix(parent, pose, cache);
            if (parentMatrix == null) {
              world = local;
            } else {
              world = new Matrix4f(parentMatrix).mul(local);
            }
          } else {
            world = local;
          }

          cache.put(boneName, world);
          return world;
        }
      }
    } else {
      return null;
    }
  }

  private static void applyDisplayTransform(ItemModelDefinition model, Arm arm, MatrixStack poseStack) {
    ItemModelDefinition.DisplayTransform transform = model.getDisplayTransform(arm);
    if (transform != null) {
      Vector3f translation = transform.getTranslation();
      Vector3f rotation = transform.getRotation();
      Vector3f scale = transform.getScale();
      float tx = translation.x * 0.0625F;
      float ty = translation.y * 0.0625F;
      float tz = translation.z * 0.0625F;
      float rx = rotation.x;
      float ry = rotation.y;
      float rz = rotation.z;
      if (arm == Arm.LEFT) {
        tx = -tx;
        ry = -ry;
        rz = -rz;
      }

      poseStack.translate(tx, ty, tz);
      poseStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(rx));
      poseStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(ry));
      poseStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(rz));
      poseStack.scale(scale.x, scale.y, scale.z);
    }
  }

  private static Identifier resolveTargetId(ItemStack stack) {
    Identifier itemId = Registries.ITEM.getId(stack.getItem());
    return itemId == null ? null : ResourceLocationCompat.fromNamespaceAndPath(itemId.getNamespace(), "item/" + itemId.getPath());
  }

  private static Identifier resolveTexture(ItemModelDefinition model, String ref) {
    if (model != null && ref != null && !ref.isBlank()) {
      String lookup = ref;
      Map<String, String> textures = model.getTextures();

      for (int guard = 0; lookup.startsWith("#") && guard < 6; guard++) {
        String key = lookup.substring(1);
        String next = textures.get(key);
        if (next == null) {
          break;
        }

        lookup = next;
      }

      Identifier id = Identifier.tryParse(lookup);
      return id != null ? id : ResourceLocationCompat.fromNamespaceAndPath(model.getNamespace(), lookup);
    } else {
      return null;
    }
  }

  private static void emitFace(
    net.minecraft.client.util.math.MatrixStack.Entry pose,
    VertexConsumer consumer,
    Direction direction,
    Vector3f from,
    Vector3f to,
    ItemModelDefinition.Face face,
    Sprite sprite,
    int packedLight,
    int textureWidth,
    int textureHeight
  ) {
    float u0 = face.getU0();
    float u1 = face.getU1();
    float v0 = face.getV0();
    float v1 = face.getV1();
    float maxUv = Math.max(Math.max(Math.abs(u0), Math.abs(u1)), Math.max(Math.abs(v0), Math.abs(v1)));
    float scaleU = maxUv > 16.0F && textureWidth > 0 ? 16.0F / textureWidth : 1.0F;
    float scaleV = maxUv > 16.0F && textureHeight > 0 ? 16.0F / textureHeight : 1.0F;
    CubeFace faceInfo = CubeFace.getFace(direction);
    float nx = direction.getOffsetX();
    float ny = direction.getOffsetY();
    float nz = direction.getOffsetZ();

    for (int i = 0; i < 4; i++) {
      Vector3f vertex = selectVertex(faceInfo.getCorner(i), from, to);
      float u = getRotatedU(i, u0 * scaleU, u1 * scaleU, face.getRotation()) / 16.0F;
      float v = getRotatedV(i, v0 * scaleV, v1 * scaleV, face.getRotation()) / 16.0F;
      addVertex(pose, consumer, vertex.x, vertex.y, vertex.z, sprite.getFrameU(u), sprite.getFrameV(v), packedLight, nx, ny, nz);
    }
  }

  private static float getRotatedU(int vertexIndex, float minU, float maxU, int rotation) {
    int rotated = rotateVertexIndex(vertexIndex, rotation);
    return rotated != 0 && rotated != 1 ? maxU : minU;
  }

  private static float getRotatedV(int vertexIndex, float minV, float maxV, int rotation) {
    int rotated = rotateVertexIndex(vertexIndex, rotation);
    return rotated != 0 && rotated != 3 ? maxV : minV;
  }

  private static int rotateVertexIndex(int vertexIndex, int rotation) {
    int normalized = rotation % 360;
    if (normalized < 0) {
      normalized += 360;
    }

    int steps = normalized / 90 % 4;
    return (vertexIndex + steps) % 4;
  }

  private static void addVertex(
    net.minecraft.client.util.math.MatrixStack.Entry pose,
    VertexConsumer consumer,
    float x,
    float y,
    float z,
    float u,
    float v,
    int packedLight,
    float nx,
    float ny,
    float nz
  ) {
    consumer.vertex(pose.getPositionMatrix(), x, y, z)
      .color(255, 255, 255, 255)
      .texture(u, v)
      .overlay(OverlayTexture.DEFAULT_UV)
      .light(packedLight)
      .normal(pose, nx, ny, nz);
  }

  private static Vector3f selectVertex(Corner info, Vector3f from, Vector3f to) {
    float x = info.xSide == DirectionIds.WEST ? from.x : to.x;
    float y = info.ySide == DirectionIds.DOWN ? from.y : to.y;
    float z = info.zSide == DirectionIds.NORTH ? from.z : to.z;
    return new Vector3f(x, y, z);
  }
}
