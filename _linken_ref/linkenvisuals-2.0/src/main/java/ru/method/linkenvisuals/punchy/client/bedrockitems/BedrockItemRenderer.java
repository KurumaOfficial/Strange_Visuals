package ru.method.linkenvisuals.punchy.client.bedrockitems;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import net.minecraft.client.render.model.json.Transformation;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.AxolotlEntity.Variant;
import net.minecraft.item.ModelTransformationMode;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.TriState;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import ru.method.linkenvisuals.punchy.client.modelparts.ModelPartsParticleSystem;
import ru.method.linkenvisuals.punchy.client.modelparts.util.ModelPartMath;
import ru.method.linkenvisuals.punchy.client.render.PendulumPhysics;
import ru.method.linkenvisuals.punchy.client.render.ResourcePackItemTransformResolver;
import ru.method.linkenvisuals.punchy.client.render.SlimeInHandPhysics;
import ru.method.linkenvisuals.punchy.client.render.ToolTuning;
import ru.method.linkenvisuals.punchy.client.render.UseAnimationSuppressor;
import ru.method.linkenvisuals.punchy.config.PunchyTuningConfig;
import ru.method.linkenvisuals.punchy.mixin.client.accessor.ItemStackRenderStateAccessor;
import ru.method.linkenvisuals.punchy.mixin.client.accessor.ItemStackRenderStateLayerAccessor;

final class BedrockItemRenderer {
  private static final EnumMap<Arm, Identifier> LAST_RENDER_DEF_ID = new EnumMap<>(Arm.class);
  private static final float MODEL_UNIT = 0.0625F;
  private static final float EMISSIVE_BLUR_SCALE = 1.08F;
  private static final float EMISSIVE_BLUR_ALPHA = 0.4F;
  private static final float EMISSIVE_BLUR_COLOR = 0.6F;
  private static final float PUFFER_INCLINATION_SCALE = 1.19F;
  private static final float PUFFER_PITCH_BOOST = 1.3F;
  private static final Set<String> AXOL_PHYSICS_BONES = Set.of(
    "fish", "head", "top_gills", "left_gills", "right_gills", "body", "legs_front", "leg1", "leg2", "leg4", "leg5"
  );
  private static final Set<String> PUFFER_PHYSICS_BONES = Set.of(
    "fish", "body", "right_fin", "left_fin", "fin_top", "tail", "eye", "fin_left", "fin_right", "spikes"
  );
  private static final Map<BedrockItemRenderer.EmissiveKey, RenderLayer> EMISSIVE_OVERLAY_TYPES = new HashMap<>();

  private BedrockItemRenderer() {
  }

  static boolean render(
    BedrockItemDefinition def,
    ItemStack stack,
    ClientPlayerEntity player,
    Arm arm,
    MatrixStack poseStack,
    VertexConsumerProvider buffer,
    int packedLight,
    float partialTicks,
    boolean applyDisplay
  ) {
    if (def != null && stack != null && !stack.isEmpty() && player != null && arm != null) {
      Identifier dynamicGeoId = resolveDynamicGeoId(stack, def);
      BedrockItemGeoModel geo = def.getGeoModel(dynamicGeoId);
      if (geo != null && geo.getRoot() != null) {
        Identifier texture = def.getTextureId();
        if (texture == null) {
          return false;
        } else {
          Identifier currentDefId = def.getId();
          Identifier lastDefId = LAST_RENDER_DEF_ID.get(arm);
          if (arm != null) {
            if (lastDefId != null && currentDefId != null && !lastDefId.equals(currentDefId)) {
              ModelPartsParticleSystem.resetArm(arm);
            }

            LAST_RENDER_DEF_ID.put(arm, currentDefId);
          }

          geo.resetPose();
          BedrockItemAnimationManager.applyToParts(arm, geo.getParts(), partialTicks);
          poseStack.push();
          Matrix4f internalTransform = new Matrix4f();
          poseStack.scale(0.0625F, 0.0625F, 0.0625F);
          internalTransform.scale(0.0625F, 0.0625F, 0.0625F);
          poseStack.translate(0.5F, 0.0F, 0.5F);
          internalTransform.translate(0.5F, 0.0F, 0.5F);
          if (applyDisplay) {
            applyDisplayTransform(def, stack, player, arm, poseStack);
            applyDisplayTransformMatrix(def, stack, player, arm, internalTransform);
          }

          Hand interactionHand = resolveInteractionHand(player, arm);
          boolean animMirrorActive = BedrockItemAnimationManager.isAnimMirrorActive(arm);
          if (arm == Arm.LEFT) {
            poseStack.scale(-1.0F, 1.0F, 1.0F);
            internalTransform.scale(-1.0F, 1.0F, 1.0F);
            poseStack.peek().getNormalMatrix().scale(-1.0F, 1.0F, 1.0F);
          }

          poseStack.translate(-0.5F, -0.5F, -0.5F);
          internalTransform.translate(-0.5F, -0.5F, -0.5F);
          Map<String, List<BedrockItemGeoModel.BedrockCube>> cubesByBone = geo.getCubesByBone();
          boolean flipNormalsX = arm == Arm.LEFT;
          if (cubesByBone != null && !cubesByBone.isEmpty()) {
            float animTime = player.age + partialTicks;
            renderCubes(
              stack,
              geo,
              poseStack,
              buffer,
              packedLight,
              texture,
              def.getBoneEmission(),
              def.getBoneTextures(),
              def.getBoneTextureAnim(),
              def.isBoneEmissionBlur(),
              def.isBoneEmissionClamp(),
              def.getBoneEmissionStrength(),
              def.getTextureAnimFrames(),
              def.getTextureAnimFrameTime(),
              def.getTextureAnimFrameHeight(),
              def.getTexturePixelWidth(),
              def.getTexturePixelHeight(),
              animTime,
              partialTicks,
              def,
              arm,
              interactionHand,
              internalTransform,
              flipNormalsX
            );
          } else {
            ModelPart root = geo.getRoot();
            VertexConsumer consumer = buffer.getBuffer(RenderLayer.getEntityTranslucent(texture));
            root.render(poseStack, consumer, packedLight, OverlayTexture.DEFAULT_UV);
          }

          poseStack.pop();
          return true;
        }
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private static void applyDisplayTransform(BedrockItemDefinition def, ItemStack stack, ClientPlayerEntity player, Arm arm, MatrixStack poseStack) {
    BedrockItemDefinition.DisplayTransform transform = def.getDisplayTransform(arm);
    if (transform == null) {
      applyVanillaDisplayTransform(stack, player, arm, poseStack);
    } else {
      float tx = transform.transX * 0.0625F;
      float ty = transform.transY * 0.0625F;
      float tz = transform.transZ * 0.0625F;
      float rx = transform.rotX;
      float ry = transform.rotY;
      float rz = transform.rotZ;
      if (arm == Arm.LEFT) {
        tx = -tx;
        ry = -ry;
        rz = -rz;
      }

      poseStack.translate(tx, ty, tz);
      poseStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(rx));
      poseStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(ry));
      poseStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(rz));
      poseStack.scale(transform.scaleX, transform.scaleY, transform.scaleZ);
    }
  }

  private static void applyDisplayTransformMatrix(BedrockItemDefinition def, ItemStack stack, ClientPlayerEntity player, Arm arm, Matrix4f matrix) {
    if (matrix != null) {
      BedrockItemDefinition.DisplayTransform transform = def.getDisplayTransform(arm);
      if (transform == null) {
        ModelTransformationMode context = arm == Arm.LEFT ? ModelTransformationMode.FIRST_PERSON_LEFT_HAND : ModelTransformationMode.FIRST_PERSON_RIGHT_HAND;
        Transformation vanilla = resolveDisplayTransform(stack, context, player);
        if (vanilla != null) {
          Vector3fc rotation = vanilla.rotation;
          Vector3fc translation = vanilla.translation;
          Vector3fc scale = vanilla.scale;
          if (rotation != null && translation != null && scale != null) {
            matrix.translate(translation.x() * 0.0625F, translation.y() * 0.0625F, translation.z() * 0.0625F);
            matrix.rotateXYZ((float)Math.toRadians(rotation.x()), (float)Math.toRadians(rotation.y()), (float)Math.toRadians(rotation.z()));
            matrix.scale(scale.x(), scale.y(), scale.z());
          }
        }
      } else {
        float tx = transform.transX * 0.0625F;
        float ty = transform.transY * 0.0625F;
        float tz = transform.transZ * 0.0625F;
        float rx = transform.rotX;
        float ry = transform.rotY;
        float rz = transform.rotZ;
        if (arm == Arm.LEFT) {
          tx = -tx;
          ry = -ry;
          rz = -rz;
        }

        matrix.translate(tx, ty, tz);
        matrix.rotateXYZ((float)Math.toRadians(rx), (float)Math.toRadians(ry), (float)Math.toRadians(rz));
        matrix.scale(transform.scaleX, transform.scaleY, transform.scaleZ);
      }
    }
  }

  private static void applyVanillaDisplayTransform(ItemStack stack, ClientPlayerEntity player, Arm arm, MatrixStack poseStack) {
    if (stack != null && !stack.isEmpty() && player != null && arm != null) {
      ModelTransformationMode context = arm == Arm.LEFT ? ModelTransformationMode.FIRST_PERSON_LEFT_HAND : ModelTransformationMode.FIRST_PERSON_RIGHT_HAND;
      Transformation transform = resolveDisplayTransform(stack, context, player);
      if (transform != null) {
        Vector3fc rotation = transform.rotation;
        Vector3fc translation = transform.translation;
        Vector3fc scale = transform.scale;
        if (rotation != null && translation != null && scale != null) {
          poseStack.translate(translation.x() * 0.0625F, translation.y() * 0.0625F, translation.z() * 0.0625F);
          poseStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(rotation.x()));
          poseStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(rotation.y()));
          poseStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(rotation.z()));
          poseStack.scale(scale.x(), scale.y(), scale.z());
        }
      }
    }
  }

  private static Transformation resolveDisplayTransform(ItemStack stack, ModelTransformationMode context, LivingEntity entity) {
    if (stack != null && !stack.isEmpty() && context != null) {
      Transformation resourcePack = ResourcePackItemTransformResolver.resolve(stack, context);
      return resourcePack != null ? resourcePack : resolveVanillaTransform(stack, context, entity);
    } else {
      return null;
    }
  }

  private static Transformation resolveVanillaTransform(ItemStack stack, ModelTransformationMode context, LivingEntity entity) {
    if (stack != null && !stack.isEmpty() && context != null && entity != null) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc == null) {
        return null;
      } else {
        ItemModelManager resolver = mc.getItemModelManager();
        if (resolver == null) {
          return null;
        } else {
          ItemRenderState state = new ItemRenderState();
          boolean prevForced = UseAnimationSuppressor.isForced();
          UseAnimationSuppressor.force(true);

          Object var8;
          try {
            resolver.updateForLivingEntity(state, stack, context,
                context == ModelTransformationMode.FIRST_PERSON_LEFT_HAND || context == ModelTransformationMode.THIRD_PERSON_LEFT_HAND,
                entity);
            return resolveLayerTransform(state);
          } catch (Throwable var12) {
            var8 = null;
          } finally {
            UseAnimationSuppressor.force(prevForced);
          }

          return (Transformation)var8;
        }
      }
    } else {
      return null;
    }
  }

  private static Transformation resolveLayerTransform(ItemRenderState state) {
    if (state == null) {
      return null;
    } else {
      ItemStackRenderStateAccessor accessor = (ItemStackRenderStateAccessor)state;
      LayerRenderState[] layers = accessor.punchy$getLayers();
      int count = accessor.punchy$getActiveLayerCount();
      if (layers != null && count > 0) {
        for (int i = 0; i < count && i < layers.length; i++) {
          LayerRenderState layer = layers[i];
          if (layer != null) {
            Transformation transform = ((ItemStackRenderStateLayerAccessor)layer).punchy$getTransform();
            if (transform != null) {
              return transform;
            }
          }
        }

        return null;
      } else {
        return null;
      }
    }
  }

  private static Hand resolveInteractionHand(ClientPlayerEntity player, Arm arm) {
    if (player != null && arm != null) {
      boolean mainRight = player.getMainArm() == Arm.RIGHT;
      if (arm == Arm.RIGHT) {
        return mainRight ? Hand.MAIN_HAND : Hand.OFF_HAND;
      } else {
        return mainRight ? Hand.OFF_HAND : Hand.MAIN_HAND;
      }
    } else {
      return Hand.MAIN_HAND;
    }
  }

  private static void renderCubes(
    ItemStack stack,
    BedrockItemGeoModel geo,
    MatrixStack poseStack,
    VertexConsumerProvider buffer,
    int packedLight,
    Identifier texture,
    Map<String, Integer> boneEmission,
    Map<String, Identifier> boneTextures,
    Map<String, BedrockItemDefinition.TextureAnimSpec> boneTextureAnim,
    boolean emissiveBlur,
    boolean emissiveClamp,
    int emissiveStrength,
    int textureAnimFrames,
    int textureAnimFrameTime,
    int textureAnimFrameHeight,
    int texturePixelWidth,
    int texturePixelHeight,
    float animTime,
    float partialTicks,
    BedrockItemDefinition def,
    Arm arm,
    Hand interactionHand,
    Matrix4f internalTransform,
    boolean flipNormalsX
  ) {
    Map<String, ModelPart> parts = geo.getParts();
    Map<String, String> parentByBone = geo.getParentByBone();
    Map<String, List<BedrockItemGeoModel.BedrockCube>> cubesByBone = geo.getCubesByBone();
    boolean pufferModel = isPufferModel(parts);
    boolean axolModel = !pufferModel && isAxolModel(parts, cubesByBone);
    Map<String, Matrix4f> matrixCache = new HashMap<>();
    Matrix4f headWorld = axolModel ? computeWorldMatrix("head", parts, parentByBone, matrixCache) : null;
    Matrix4f bodyWorld = axolModel ? computeWorldMatrix("body", parts, parentByBone, matrixCache) : null;
    Matrix4f fishWorld = pufferModel ? computeWorldMatrix("fish", parts, parentByBone, matrixCache) : null;
    int texW = geo.getTextureWidth();
    int texH = geo.getTextureHeight();
    Map<String, Integer> emissionByBone = boneEmission == null ? Map.of() : boneEmission;
    float strengthScale = MathHelper.clamp(emissiveStrength / 100.0F, 0.0F, 1.0F);
    Map<String, Identifier> texturesByBone = mergeDynamicBoneTextures(stack, def, boneTextures);
    Map<String, Identifier> resolvedTextureByBone = new HashMap<>();
    Map<String, BedrockItemDefinition.TextureAnimSpec> animByBone = boneTextureAnim == null ? Map.of() : boneTextureAnim;
    boolean shaderPackInUse = isShaderPackInUse();
    Set<String> cameraTransparentBones = def != null ? def.getCameraTransparentBones() : Set.of();
    Map<String, BedrockItemDefinition.BonePhysicsSpec> bonePhysics = mergeBonePhysics(
      def != null ? def.getBonePhysics() : null, ToolTuning.getSpecificBonePhysics(stack)
    );
    Set<String> noPhysicsBones = null;
    if (arm != null) {
      PunchyTuningConfig.CustomAnimationEntry entry = BedrockItemAnimationManager.getActiveEntry(arm);
      if (entry != null && entry.disable_physics_bones != null) {
        noPhysicsBones = new HashSet<>();

        for (String bone : entry.disable_physics_bones) {
          if (bone != null && !bone.isBlank()) {
            noPhysicsBones.add(bone.trim());
          }
        }
      }
    }

    if (noPhysicsBones == null) {
      noPhysicsBones = def != null ? def.getDisablePhysicsBones() : Set.of();
    }

    Matrix4f physicsRemoval = null;
    if (noPhysicsBones != null && !noPhysicsBones.isEmpty() && arm != null) {
      Matrix4f physicsDelta = BedrockItemSystem.getCurrentPhysicsDelta(arm);
      if (physicsDelta != null) {
        physicsRemoval = new Matrix4f(physicsDelta);
      } else {
        Matrix4f pendulum = PendulumPhysics.get().getLastAppliedMatrix(arm);
        if (pendulum != null) {
          physicsRemoval = new Matrix4f(pendulum).invert();
        }
      }
    }

    Matrix4f internal = internalTransform != null ? new Matrix4f(internalTransform) : new Matrix4f();
    Matrix4f internalInv = new Matrix4f(internal).invert();
    Matrix4f adjustedPhysicsRemoval = null;
    if (physicsRemoval != null) {
      adjustedPhysicsRemoval = new Matrix4f(internalInv).mul(physicsRemoval).mul(internal);
    }

    Matrix4f adjustedRemoval = adjustedPhysicsRemoval == null ? null : new Matrix4f(adjustedPhysicsRemoval);
    BedrockAxolPhysicsStateMachine.FeedbackPose axolPose = null;
    BedrockPufferPhysicsStateMachine.FeedbackPose pufferPose = null;
    if (def != null && def.isPhysicsFeedbackEnabled() && axolModel) {
      axolPose = BedrockItemSystem.get().getAxolPhysicsPose(arm, partialTicks);
      if (axolPose != null && axolPose.isIdentity()) {
        axolPose = null;
      }
    }

    if (def != null && (pufferModel || hasCreatureBonePhysics(bonePhysics))) {
      pufferPose = BedrockItemSystem.get().getPufferPhysicsPose(arm, partialTicks);
      if (pufferPose != null && pufferPose.isIdentity()) {
        pufferPose = null;
      }
    }

    List<Entry<String, List<BedrockItemGeoModel.BedrockCube>>> entries = new ArrayList<>(cubesByBone.entrySet());
    Map<String, Matrix4f> adjustedWorldByBone = new HashMap<>();
    Map<String, Boolean> suppressPhysicsByBone = new HashMap<>();
    Map<String, Matrix4f> renderBoneTransforms = new HashMap<>();
    Matrix4f renderRoot = new Matrix4f(poseStack.peek().getPositionMatrix());
    Set<String> particleBoneNames = new LinkedHashSet<>(parts.keySet());
    particleBoneNames.addAll(cubesByBone.keySet());

    for (String boneName : particleBoneNames) {
      if (boneName != null) {
        Matrix4f world = computeWorldMatrix(boneName, parts, parentByBone, matrixCache);
        if (world != null) {
          boolean suppressBonePhysics = noPhysicsBones != null && isPendulumSuppressed(boneName, parentByBone, noPhysicsBones);
          Matrix4f adjustedWorld = world;
          if (axolPose != null) {
            adjustedWorld = applyAxolPhysicsIfNeeded(world, boneName, axolPose, parentByBone, headWorld, bodyWorld);
          }

          if (pufferPose != null) {
            adjustedWorld = applyPufferPhysicsIfNeeded(adjustedWorld, boneName, pufferPose, parentByBone, fishWorld);
          }

          adjustedWorld = applyCustomBonePhysicsIfNeeded(
            adjustedWorld, boneName, bonePhysics, renderRoot, parts, parentByBone, matrixCache, pufferPose, arm, interactionHand, partialTicks
          );
          adjustedWorldByBone.put(boneName, adjustedWorld);
          suppressPhysicsByBone.put(boneName, suppressBonePhysics);
          Matrix4f finalMatrix = new Matrix4f(renderRoot);
          if (adjustedRemoval != null && suppressBonePhysics) {
            finalMatrix.mul(adjustedRemoval);
          }

          finalMatrix.mul(adjustedWorld);
          renderBoneTransforms.put(boneName, finalMatrix);
        }
      }
    }

    List<String> compatParticleEffects = ToolTuning.getParticleEmitters(stack);
    ModelPartsParticleSystem.setRenderRoot(arm, poseStack.peek().getPositionMatrix());
    List<String> definitionParticleEffects = mergeParticleEffects(def == null ? List.of() : def.getDefinitionParticleEffects(), compatParticleEffects);
    ModelPartsParticleSystem.emitDefinitionForRenderBones(MinecraftClient.getInstance(), arm, renderBoneTransforms, definitionParticleEffects);
    ModelPartsParticleSystem.emitPendingForRenderBones(MinecraftClient.getInstance(), arm, renderBoneTransforms);
    ModelPartsParticleSystem.renderForArm(MinecraftClient.getInstance(), arm, buffer, poseStack, packedLight);

    for (Entry<String, List<BedrockItemGeoModel.BedrockCube>> entry : entries) {
      String boneNamex = entry.getKey();
      List<BedrockItemGeoModel.BedrockCube> cubes = entry.getValue();
      if (boneNamex != null && cubes != null && !cubes.isEmpty()) {
        Identifier boneTexture = resolveBoneTexture(boneNamex, texturesByBone, parentByBone, resolvedTextureByBone, texture);
        if (boneTexture != null) {
          RenderLayer baseRenderType = RenderLayer.getEntityTranslucent(boneTexture);
          BedrockItemRenderer.TextureAnim anim = resolveAnimForBone(
            animByBone.get(boneNamex), textureAnimFrames, textureAnimFrameTime, textureAnimFrameHeight, def, boneTexture, texW, texH, animTime
          );
          Matrix4f adjustedWorldx = adjustedWorldByBone.get(boneNamex);
          if (adjustedWorldx != null) {
            boolean suppressBonePhysicsx = Boolean.TRUE.equals(suppressPhysicsByBone.get(boneNamex));
            poseStack.push();
            if (adjustedRemoval != null && suppressBonePhysicsx) {
              poseStack.peek().getPositionMatrix().mul(adjustedRemoval);
              poseStack.peek().getNormalMatrix().mul(new Matrix3f(adjustedRemoval));
            }

            poseStack.peek().getPositionMatrix().mul(adjustedWorldx);
            poseStack.peek().getNormalMatrix().mul(new Matrix3f(adjustedWorldx));
            boolean cameraTransparent = findBonePhysicsSpec(boneNamex, bonePhysics, parentByBone) == null
              && isCameraTransparentBone(boneNamex, parentByBone, cameraTransparentBones);
            VertexConsumer baseConsumer = buffer.getBuffer(baseRenderType);
            net.minecraft.client.util.math.MatrixStack.Entry basePose = poseStack.peek();

            for (BedrockItemGeoModel.BedrockCube cube : cubes) {
              renderCubeFaces(basePose, baseConsumer, cube, packedLight, texW, texH, 1.0F, 1.0F, anim, flipNormalsX, cameraTransparent);
            }

            poseStack.pop();
          }
        }
      }
    }

    for (Entry<String, List<BedrockItemGeoModel.BedrockCube>> entryx : entries) {
      String boneNamex = entryx.getKey();
      List<BedrockItemGeoModel.BedrockCube> cubes = entryx.getValue();
      if (boneNamex != null && cubes != null && !cubes.isEmpty()) {
        int emission = getBoneEmission(emissionByBone, boneNamex);
        if (emission > 0) {
          Identifier boneTexture = resolveBoneTexture(boneNamex, texturesByBone, parentByBone, resolvedTextureByBone, texture);
          if (boneTexture != null) {
            RenderLayer emissiveRenderType = emissiveOverlay(boneTexture, emissiveBlur, emissiveClamp, shaderPackInUse);
            BedrockItemRenderer.TextureAnim anim = resolveAnimForBone(
              animByBone.get(boneNamex), textureAnimFrames, textureAnimFrameTime, textureAnimFrameHeight, def, boneTexture, texW, texH, animTime
            );
            Matrix4f adjustedWorldx = adjustedWorldByBone.get(boneNamex);
            if (adjustedWorldx != null) {
              boolean suppressBonePhysicsx = Boolean.TRUE.equals(suppressPhysicsByBone.get(boneNamex));
              float baseIntensity = emissionToBaseIntensity(emission) * strengthScale;
              float extraGlow = emissionToExtraGlow(emission) * strengthScale;
              if (!(baseIntensity <= 0.0F) || !(extraGlow <= 0.0F)) {
                float colorScale = Math.min(1.0F, baseIntensity);
                float emissiveAlpha = shaderPackInUse ? 1.0F : Math.min(1.0F, (emissiveBlur ? 0.42F : 0.58F) + extraGlow * 0.18F);
                poseStack.push();
                if (adjustedRemoval != null && suppressBonePhysicsx) {
                  poseStack.peek().getPositionMatrix().mul(adjustedRemoval);
                  poseStack.peek().getNormalMatrix().mul(new Matrix3f(adjustedRemoval));
                }

                poseStack.peek().getPositionMatrix().mul(adjustedWorldx);
                poseStack.peek().getNormalMatrix().mul(new Matrix3f(adjustedWorldx));
                boolean cameraTransparent = findBonePhysicsSpec(boneNamex, bonePhysics, parentByBone) == null
                  && isCameraTransparentBone(boneNamex, parentByBone, cameraTransparentBones);
                VertexConsumer emissiveConsumer = buffer.getBuffer(emissiveRenderType);
                net.minecraft.client.util.math.MatrixStack.Entry emissivePose = poseStack.peek();

                for (BedrockItemGeoModel.BedrockCube cube : cubes) {
                  renderCubeFaces(emissivePose, emissiveConsumer, cube, 15728880, texW, texH, colorScale, emissiveAlpha, anim, flipNormalsX, cameraTransparent);
                }

                poseStack.pop();
                if (emissiveBlur) {
                  float glowBoost = 1.0F + extraGlow * 1.5F;
                  float blurScale = 1.08F + extraGlow * 0.08F;
                  float blurColor = Math.min(1.0F, colorScale * (0.6F + extraGlow * 0.4F));
                  float blurAlpha = Math.min(1.0F, 0.4F * glowBoost);
                  if (!shaderPackInUse) {
                    blurScale += 0.1F + extraGlow * 0.05F;
                    blurColor = Math.min(1.0F, blurColor * 1.06F);
                    blurAlpha = Math.min(1.0F, blurAlpha * 1.18F);
                  }

                  renderEmissiveCubeHalo(
                    poseStack,
                    buffer,
                    emissiveRenderType,
                    cubes,
                    adjustedRemoval,
                    adjustedWorldx,
                    suppressBonePhysicsx,
                    texW,
                    texH,
                    blurColor,
                    blurAlpha,
                    blurScale,
                    anim,
                    flipNormalsX,
                    cameraTransparent,
                    shaderPackInUse
                  );
                }
              }
            }
          }
        }
      }
    }
  }

  private static void renderEmissiveCubeHalo(
    MatrixStack poseStack,
    VertexConsumerProvider buffer,
    RenderLayer emissiveRenderType,
    List<BedrockItemGeoModel.BedrockCube> cubes,
    Matrix4f adjustedRemoval,
    Matrix4f adjustedWorld,
    boolean suppressBonePhysics,
    int texW,
    int texH,
    float blurColor,
    float blurAlpha,
    float blurScale,
    BedrockItemRenderer.TextureAnim anim,
    boolean flipNormalsX,
    boolean cameraTransparent,
    boolean shaderPackInUse
  ) {
    if (poseStack != null && buffer != null && emissiveRenderType != null && cubes != null && !cubes.isEmpty()) {
      float[] alphaWeights = shaderPackInUse ? new float[]{1.0F} : new float[]{0.52F, 0.31F, 0.17F};
      float[] scaleOffsets = shaderPackInUse ? new float[]{0.0F} : new float[]{0.0F, 0.08F, 0.18F};
      VertexConsumer blurConsumer = buffer.getBuffer(emissiveRenderType);

      for (int i = 0; i < alphaWeights.length; i++) {
        float layerAlpha = Math.min(1.0F, blurAlpha * alphaWeights[i]);
        if (!(layerAlpha <= 0.0F)) {
          poseStack.push();
          if (adjustedRemoval != null && suppressBonePhysics) {
            poseStack.peek().getPositionMatrix().mul(adjustedRemoval);
            poseStack.peek().getNormalMatrix().mul(new Matrix3f(adjustedRemoval));
          }

          poseStack.peek().getPositionMatrix().mul(adjustedWorld);
          poseStack.peek().getNormalMatrix().mul(new Matrix3f(adjustedWorld));
          float layerScale = blurScale + scaleOffsets[i];
          poseStack.scale(layerScale, layerScale, layerScale);
          float layerColorScale = shaderPackInUse ? 1.0F : 1.0F - i * 0.08F;
          net.minecraft.client.util.math.MatrixStack.Entry blurPose = poseStack.peek();

          for (BedrockItemGeoModel.BedrockCube cube : cubes) {
            renderCubeFaces(
              blurPose,
              blurConsumer,
              cube,
              15728880,
              texW,
              texH,
              Math.min(1.0F, blurColor * layerColorScale),
              layerAlpha,
              anim,
              flipNormalsX,
              cameraTransparent
            );
          }

          poseStack.pop();
        }
      }
    }
  }

  private static Matrix4f applyAxolPhysicsIfNeeded(
    Matrix4f world,
    String boneName,
    BedrockAxolPhysicsStateMachine.FeedbackPose axolPose,
    Map<String, String> parentByBone,
    Matrix4f headWorld,
    Matrix4f bodyWorld
  ) {
    if (world == null || axolPose == null || boneName == null) {
      return world;
    } else if ("fish".equals(boneName)) {
      return world;
    } else {
      boolean inHeadRig = headWorld != null && ("head".equals(boneName) || isBoneOrDescendantOf(boneName, "head", parentByBone));
      if (inHeadRig) {
        Matrix4f headFeedback = buildAxolPhysicsTransform("head", axolPose);
        Matrix4f invHead = new Matrix4f(headWorld).invert();
        return new Matrix4f(headWorld).mul(headFeedback).mul(invHead).mul(world);
      } else {
        boolean inBodyRig = bodyWorld != null && ("body".equals(boneName) || isBoneOrDescendantOf(boneName, "body", parentByBone));
        if (inBodyRig) {
          Matrix4f bodyFeedback = buildAxolPhysicsTransform("body", axolPose);
          Matrix4f invBody = new Matrix4f(bodyWorld).invert();
          Matrix4f adjusted = new Matrix4f(bodyWorld).mul(bodyFeedback).mul(invBody).mul(world);
          if ("leg1".equals(boneName) || "leg2".equals(boneName) || "leg4".equals(boneName) || "leg5".equals(boneName)) {
            adjusted.mul(buildAxolPhysicsTransform(boneName, axolPose));
          }

          return adjusted;
        } else if (!AXOL_PHYSICS_BONES.contains(boneName)) {
          return world;
        } else {
          Matrix4f fallbackFeedback = buildAxolPhysicsTransform(boneName, axolPose);
          return new Matrix4f(world).mul(fallbackFeedback);
        }
      }
    }
  }

  private static Matrix4f buildAxolPhysicsTransform(String boneName, BedrockAxolPhysicsStateMachine.FeedbackPose axolPose) {
    float tyMul = 1.0F;
    float tzMul = 1.0F;
    float pitchMul = 1.0F;
    float rollMul = 1.0F;
    float scaleMul = 1.0F;
    float extraPitch = 0.0F;
    float extraYaw = 0.0F;
    float extraRoll = 0.0F;
    float extraTranslateX = 0.0F;
    float extraTranslateZ = 0.0F;
    float wf = axolPose.impactWave();
    float armGate = axolPose.armRaiseGate();
    float landingPunch = axolPose.landingPunch();
    float walkPitch = axolPose.walkPitchDeg();
    float walkRollMul = 0.5F;
    if ("head".equals(boneName)) {
      tyMul = 1.0F;
      tzMul = 1.0F;
      pitchMul = 0.975F;
      rollMul = 1.6575F;
      scaleMul = 0.45F;
      walkRollMul = -0.5F;
      extraTranslateX = -walkPitch * 0.035F;
      extraRoll += axolPose.translateXUnits() * 31.2F;
    } else if ("body".equals(boneName) || "legs_front".equals(boneName) || "legs_rear".equals(boneName)) {
      tyMul = 0.65F;
      tzMul = 0.6F;
      pitchMul = 0.4F;
      rollMul = 0.55F;
      scaleMul = 0.35F;
      walkRollMul = 0.3F;
      extraRoll += axolPose.translateXUnits() * 12.0F;
    } else if ("leg1".equals(boneName) || "leg2".equals(boneName) || "leg4".equals(boneName) || "leg5".equals(boneName)) {
      tyMul = 0.25F;
      tzMul = 0.2F;
      pitchMul = 0.25F;
      rollMul = 0.3F;
      scaleMul = 0.2F;
      float side = !"leg2".equals(boneName) && !"leg5".equals(boneName) ? 1.0F : -1.0F;
      extraPitch = 24.0F * armGate;
      extraYaw = 18.0F * armGate * side;
      extraRoll = 12.0F * wf * armGate * side;
      extraTranslateZ = 0.08F * armGate;
    } else if ("tail".equals(boneName)) {
      tyMul = 0.35F;
      tzMul = 0.3F;
      pitchMul = 0.45F;
      rollMul = 0.55F;
      scaleMul = 0.25F;
    }

    float tx = axolPose.translateXUnits();
    float ty = axolPose.translateYUnits() * tyMul + axolPose.highFallLiftUnits();
    float tz = axolPose.translateZUnits() * tzMul;
    float pitchBase = axolPose.pitchDeg();
    if (("body".equals(boneName) || "legs_front".equals(boneName) || "legs_rear".equals(boneName)) && pitchBase < 0.0F) {
      pitchBase *= 0.32F;
    }

    float pitch = pitchBase * pitchMul + extraPitch;
    float roll = axolPose.rollDeg() * rollMul + walkPitch * walkRollMul + extraRoll;
    float sx = 1.0F + (axolPose.scaleX() - 1.0F) * scaleMul;
    float sy = 1.0F + (axolPose.scaleY() - 1.0F) * scaleMul;
    float sz = 1.0F + (axolPose.scaleZ() - 1.0F) * scaleMul;
    return new Matrix4f()
      .translate(extraTranslateX + tx, ty, tz + extraTranslateZ)
      .rotateXYZ((float)Math.toRadians(pitch), (float)Math.toRadians(extraYaw), (float)Math.toRadians(roll))
      .scale(sx, sy, sz);
  }

  private static Matrix4f applyPufferPhysicsIfNeeded(
    Matrix4f world, String boneName, BedrockPufferPhysicsStateMachine.FeedbackPose pufferPose, Map<String, String> parentByBone, Matrix4f fishWorld
  ) {
    if (world != null && boneName != null && pufferPose != null) {
      boolean underFish = isBoneOrDescendantOf(boneName, "fish", parentByBone);
      if (!underFish) {
        return world;
      } else {
        Matrix4f adjusted = new Matrix4f(world);
        if (fishWorld != null) {
          Matrix4f base = buildPufferBaseTransform(pufferPose);
          Matrix4f invFish = new Matrix4f(fishWorld).invert();
          adjusted = new Matrix4f(fishWorld).mul(base).mul(invFish).mul(adjusted);
        }

        if (isPufferFinBone(boneName)) {
          adjusted.mul(buildPufferInverseScaleTransform(pufferPose));
          adjusted.mul(buildPufferFinTransform(boneName, pufferPose));
          return adjusted;
        } else {
          String finAnchor = null;
          if (isBoneOrDescendantOf(boneName, "right_fin", parentByBone)) {
            finAnchor = "right_fin";
          } else if (isBoneOrDescendantOf(boneName, "fin_right", parentByBone)) {
            finAnchor = "fin_right";
          } else if (isBoneOrDescendantOf(boneName, "left_fin", parentByBone)) {
            finAnchor = "left_fin";
          } else if (isBoneOrDescendantOf(boneName, "fin_left", parentByBone)) {
            finAnchor = "fin_left";
          }

          if (finAnchor != null) {
            adjusted.mul(buildPufferInverseScaleTransform(pufferPose));
            adjusted.mul(buildPufferFinTransform(finAnchor, pufferPose));
          }

          return adjusted;
        }
      }
    } else {
      return world;
    }
  }

  private static Matrix4f applyCustomBonePhysicsIfNeeded(
    Matrix4f world,
    String boneName,
    Map<String, BedrockItemDefinition.BonePhysicsSpec> bonePhysics,
    Matrix4f renderRoot,
    Map<String, ModelPart> parts,
    Map<String, String> parentByBone,
    Map<String, Matrix4f> matrixCache,
    BedrockPufferPhysicsStateMachine.FeedbackPose pufferPose,
    Arm arm,
    Hand hand,
    float partialTicks
  ) {
    if (world != null && boneName != null && bonePhysics != null && !bonePhysics.isEmpty()) {
      List<String> lineage = collectBoneLineage(boneName, parentByBone);
      if (lineage.isEmpty()) {
        return world;
      } else {
        Matrix4f adjusted = new Matrix4f(world);
        Matrix4f accumulatedDelta = new Matrix4f();

        for (String currentBone : lineage) {
          BedrockItemDefinition.BonePhysicsSpec spec = bonePhysics.get(currentBone);
          if (spec != null && !spec.isEmpty()) {
            Matrix4f baseWorld = computeWorldMatrix(currentBone, parts, parentByBone, matrixCache);
            if (baseWorld != null) {
              Matrix4f inheritedWorld = new Matrix4f(accumulatedDelta).mul(baseWorld);
              Matrix4f delta = computeCustomBonePhysicsDelta(inheritedWorld, baseWorld, renderRoot, spec, pufferPose, arm, hand, partialTicks, currentBone);
              if (delta != null) {
                adjusted = new Matrix4f(delta).mul(adjusted);
                accumulatedDelta = new Matrix4f(delta).mul(accumulatedDelta);
              }
            }
          }
        }

        return adjusted;
      }
    } else {
      return world;
    }
  }

  private static Matrix4f computeCustomBonePhysicsDelta(
    Matrix4f applicationWorld,
    Matrix4f solverWorld,
    Matrix4f renderRoot,
    BedrockItemDefinition.BonePhysicsSpec spec,
    BedrockPufferPhysicsStateMachine.FeedbackPose pufferPose,
    Arm arm,
    Hand hand,
    float partialTicks,
    String bonePhysicsChannel
  ) {
    if (applicationWorld != null && solverWorld != null && spec != null && !spec.isEmpty()) {
      Matrix4f adjusted = new Matrix4f(applicationWorld);
      if (spec.enableCreaturePhysics() && pufferPose != null) {
        adjusted.mul(buildPufferBaseTransform(pufferPose, spec));
      }

      if (spec.enableSlimePhysics()) {
        float deform = SlimeInHandPhysics.get().sampleSlimeBlockDeform(hand, partialTicks);
        if (Math.abs(deform) > 1.0E-4F) {
          if (deform > 0.0F) {
            deform *= spec.slimeFallScale();
          } else if (deform < 0.0F) {
            deform *= spec.slimeImpactScale();
          }

          float horizontal = SlimeInHandPhysics.horizontalScaleForDeform(deform);
          float vertical = SlimeInHandPhysics.verticalScaleForDeform(deform);
          adjusted.scale(horizontal, vertical, horizontal);
        }
      }

      if (spec.pendulumMode() != null && spec.pendulumMode() != ToolTuning.PhysicsMode.NONE && arm != null) {
        Matrix4f pendulumSolverBasis = new Matrix4f(solverWorld);
        Matrix4f pendulumReference = renderRoot == null ? pendulumSolverBasis : new Matrix4f(renderRoot).mul(pendulumSolverBasis);
        float inheritedPitchDeg = extractInheritedPitchDeg(applicationWorld, solverWorld);
        ToolTuning.PhysicsSettings effectiveSettings = applyRemainingPendulumLimit(spec.pendulumSettings(), inheritedPitchDeg);
        Matrix4f pendulum = PendulumPhysics.get()
          .computeAppliedMatrix(
            pendulumReference, spec.pendulumMode(), new Vector3f(), effectiveSettings, arm, partialTicks, bonePhysicsChannel, inheritedPitchDeg
          );
        if (pendulum != null) {
          adjusted.mul(pendulum);
        }
      }

      return adjusted.mul(new Matrix4f(applicationWorld).invert());
    } else {
      return null;
    }
  }

  private static float extractInheritedPitchDeg(Matrix4f applicationWorld, Matrix4f solverWorld) {
    if (applicationWorld != null && solverWorld != null) {
      Matrix4f inheritedDelta = new Matrix4f(applicationWorld).mul(new Matrix4f(solverWorld).invert());
      Quaternionf rotation = inheritedDelta.getUnnormalizedRotation(new Quaternionf());
      if (rotation.lengthSquared() < 1.0E-8F) {
        return 0.0F;
      } else {
        rotation.normalize();
        Vector3f forward = rotation.transform(new Vector3f(0.0F, 0.0F, 1.0F));
        float horizontalLen = (float)Math.sqrt(forward.x * forward.x + forward.z * forward.z);
        return (float)Math.toDegrees(Math.atan2(-forward.y, horizontalLen));
      }
    } else {
      return 0.0F;
    }
  }

  private static ToolTuning.PhysicsSettings applyRemainingPendulumLimit(ToolTuning.PhysicsSettings settings, float inheritedPitchDeg) {
    if (settings == null) {
      return null;
    } else {
      boolean hasAnyLimit = settings.limitDeg != null || settings.limitDegUp != null || settings.limitDegDown != null;
      if (!hasAnyLimit) {
        return settings;
      } else {
        ToolTuning.PhysicsSettings adjusted = settings.copy();
        float consumed = Math.abs(inheritedPitchDeg);
        if (adjusted.limitDeg != null) {
          adjusted.limitDeg = Math.max(0.0F, adjusted.limitDeg - consumed);
        }

        if (adjusted.limitDegUp != null) {
          adjusted.limitDegUp = Math.max(0.0F, adjusted.limitDegUp - consumed);
        }

        if (adjusted.limitDegDown != null) {
          adjusted.limitDegDown = Math.max(0.0F, adjusted.limitDegDown - consumed);
        }

        return adjusted;
      }
    }
  }

  private static List<String> collectBoneLineage(String boneName, Map<String, String> parentByBone) {
    if (boneName == null) {
      return List.of();
    } else {
      List<String> reversed = new ArrayList<>();
      String current = boneName;

      for (int guard = 0; current != null && guard < 64; guard++) {
        reversed.add(current);
        current = parentByBone != null ? parentByBone.get(current) : null;
      }

      Collections.reverse(reversed);
      return reversed;
    }
  }

  private static BedrockItemDefinition.BonePhysicsSpec findBonePhysicsSpec(
    String boneName, Map<String, BedrockItemDefinition.BonePhysicsSpec> bonePhysics, Map<String, String> parentByBone
  ) {
    if (boneName != null && bonePhysics != null && !bonePhysics.isEmpty()) {
      String current = boneName;

      for (int guard = 0; current != null && guard < 64; guard++) {
        BedrockItemDefinition.BonePhysicsSpec spec = bonePhysics.get(current);
        if (spec != null) {
          return spec;
        }

        current = parentByBone != null ? parentByBone.get(current) : null;
      }

      return null;
    } else {
      return null;
    }
  }

  private static Map<String, BedrockItemDefinition.BonePhysicsSpec> mergeBonePhysics(
    Map<String, BedrockItemDefinition.BonePhysicsSpec> definitionPhysics, JsonElement specificPhysicsJson
  ) {
    Map<String, BedrockItemDefinition.BonePhysicsSpec> parsedSpecific = BedrockItemDefinition.parseBonePhysics(specificPhysicsJson);
    if ((definitionPhysics == null || definitionPhysics.isEmpty()) && parsedSpecific.isEmpty()) {
      return Map.of();
    } else {
      Map<String, BedrockItemDefinition.BonePhysicsSpec> merged = new HashMap<>();
      if (definitionPhysics != null && !definitionPhysics.isEmpty()) {
        merged.putAll(definitionPhysics);
      }

      for (Entry<String, BedrockItemDefinition.BonePhysicsSpec> entry : parsedSpecific.entrySet()) {
        String bone = entry.getKey();
        BedrockItemDefinition.BonePhysicsSpec spec = entry.getValue();
        if (bone != null && !bone.isBlank() && spec != null) {
          BedrockItemDefinition.BonePhysicsSpec previous = merged.get(bone);
          merged.put(bone, previous == null ? spec : previous.merge(spec));
        }
      }

      return merged;
    }
  }

  private static boolean hasCreatureBonePhysics(Map<String, BedrockItemDefinition.BonePhysicsSpec> bonePhysics) {
    if (bonePhysics != null && !bonePhysics.isEmpty()) {
      for (BedrockItemDefinition.BonePhysicsSpec spec : bonePhysics.values()) {
        if (spec != null && spec.enableCreaturePhysics()) {
          return true;
        }
      }

      return false;
    } else {
      return false;
    }
  }

  private static Matrix4f buildPufferBaseTransform(BedrockPufferPhysicsStateMachine.FeedbackPose pufferPose, BedrockItemDefinition.BonePhysicsSpec spec) {
    float pitch = pufferPose.pitchDeg() * 1.19F * 1.3F;
    float translationScale = 1.0F;
    if (spec != null) {
      if (pitch > 0.0F) {
        pitch *= spec.impactInclinationScale();
        translationScale = spec.impactTranslationScale();
      } else if (pitch < 0.0F) {
        pitch *= spec.fallInclinationScale();
        translationScale = spec.fallTranslationScale();
      }
    }

    float tx = pufferPose.translateXUnits();
    float ty = pufferPose.translateYUnits() * translationScale;
    float tz = pufferPose.translateZUnits() * translationScale;
    float roll = pufferPose.rollDeg() * 1.19F;
    float sx = pufferPose.scaleX();
    float sy = pufferPose.scaleY();
    float sz = pufferPose.scaleZ();
    return new Matrix4f().translate(tx, ty, tz).rotateXYZ((float)Math.toRadians(pitch), 0.0F, (float)Math.toRadians(roll)).scale(sx, sy, sz);
  }

  private static Matrix4f buildPufferBaseTransform(BedrockPufferPhysicsStateMachine.FeedbackPose pufferPose) {
    return buildPufferBaseTransform(
      pufferPose, new BedrockItemDefinition.BonePhysicsSpec(true, false, ToolTuning.PhysicsMode.NONE, null, 100.0F, 100.0F, 100.0F, 100.0F, 100.0F, 100.0F)
    );
  }

  private static Matrix4f buildPufferInverseScaleTransform(BedrockPufferPhysicsStateMachine.FeedbackPose pufferPose) {
    float sx = pufferPose.scaleX();
    float sy = pufferPose.scaleY();
    float sz = pufferPose.scaleZ();
    float invX = Math.abs(sx) > 1.0E-4F ? 1.0F / sx : 1.0F;
    float invY = Math.abs(sy) > 1.0E-4F ? 1.0F / sy : 1.0F;
    float invZ = Math.abs(sz) > 1.0E-4F ? 1.0F / sz : 1.0F;
    return new Matrix4f().scale(invX, invY, invZ);
  }

  private static Matrix4f buildPufferFinTransform(String boneName, BedrockPufferPhysicsStateMachine.FeedbackPose pufferPose) {
    boolean rightFin = "right_fin".equals(boneName) || "fin_right".equals(boneName);
    float side = rightFin ? 1.0F : -1.0F;
    float fin = MathHelper.clamp(pufferPose.finLift(), 0.0F, 1.0F);
    float finCurve = fin * fin * (3.0F - 2.0F * fin);
    float liftRoll = 32.0F * finCurve * 1.19F;
    float sideRoll = 6.0F * finCurve * 1.19F;
    float yaw = 0.0F;
    float pitch = 0.0F;
    float roll = (liftRoll + sideRoll) * side;
    return new Matrix4f()
      .translate(0.0F, 0.06F * finCurve, 0.085F * finCurve)
      .rotateXYZ((float)Math.toRadians(pitch), (float)Math.toRadians(yaw), (float)Math.toRadians(roll));
  }

  private static boolean isPufferFinBone(String boneName) {
    return "right_fin".equals(boneName) || "fin_right".equals(boneName) || "left_fin".equals(boneName) || "fin_left".equals(boneName);
  }

  private static boolean isPufferModel(Map<String, ModelPart> parts) {
    return parts != null && !parts.isEmpty()
      ? parts.containsKey("fish")
        && (parts.containsKey("right_fin") || parts.containsKey("fin_right"))
        && (parts.containsKey("left_fin") || parts.containsKey("fin_left"))
      : false;
  }

  private static boolean isAxolModel(Map<String, ModelPart> parts, Map<String, List<BedrockItemGeoModel.BedrockCube>> cubesByBone) {
    boolean hasHeadPart = parts != null && parts.containsKey("head");
    boolean hasBodyPart = parts != null && (parts.containsKey("body") || parts.containsKey("body_root"));
    boolean hasLegPart = parts != null && (parts.containsKey("legs_front") || parts.containsKey("leg1"));
    if (hasHeadPart && hasBodyPart && hasLegPart) {
      return true;
    } else {
      return cubesByBone != null && !cubesByBone.isEmpty()
        ? cubesByBone.containsKey("head")
          && (cubesByBone.containsKey("body") || cubesByBone.containsKey("body_root"))
          && (cubesByBone.containsKey("legs_front") || cubesByBone.containsKey("leg1"))
        : false;
    }
  }

  private static boolean isBoneOrDescendantOf(String boneName, String ancestor, Map<String, String> parentByBone) {
    if (boneName == null || ancestor == null) {
      return false;
    } else if (ancestor.equals(boneName)) {
      return true;
    } else {
      String current = boneName;

      for (int guard = 0; current != null && guard < 128; guard++) {
        current = parentByBone != null ? parentByBone.get(current) : null;
        if (ancestor.equals(current)) {
          return true;
        }
      }

      return false;
    }
  }

  private static Matrix4f computeWorldMatrix(String boneName, Map<String, ModelPart> parts, Map<String, String> parentByBone, Map<String, Matrix4f> cache) {
    Matrix4f cached = cache.get(boneName);
    if (cached != null) {
      return cached;
    } else {
      ModelPart part = parts.get(boneName);
      if (part == null) {
        return null;
      } else {
        Matrix4f local = ModelPartMath.getLocalMatrix(part);
        String parent = parentByBone.get(boneName);
        Matrix4f world;
        if (parent != null) {
          Matrix4f parentMatrix = computeWorldMatrix(parent, parts, parentByBone, cache);
          if (parentMatrix != null) {
            world = new Matrix4f(parentMatrix).mul(local);
          } else {
            world = local;
          }
        } else {
          world = local;
        }

        cache.put(boneName, world);
        return world;
      }
    }
  }

  private static Map<String, Identifier> mergeDynamicBoneTextures(ItemStack stack, BedrockItemDefinition def, Map<String, Identifier> baseTextures) {
    Map<String, Identifier> base = baseTextures == null ? Map.of() : baseTextures;
    if (def != null && !def.getDynamicBoneTextures().isEmpty()) {
      Map<String, Identifier> merged = new HashMap<>(base);
      BedrockItemRenderer.DynamicValueCache cache = new BedrockItemRenderer.DynamicValueCache();

      for (BedrockItemDefinition.DynamicBoneTextureSpec spec : def.getDynamicBoneTextures()) {
        if (spec != null && spec.isTextureType() && spec.bone() != null && !spec.bone().isBlank()) {
          String dynamicKey = resolveDynamicKey(stack, spec, cache);
          Identifier texture = dynamicKey == null ? null : spec.resourceMap().get(dynamicKey);
          if (texture == null) {
            texture = spec.fallbackResource();
          }

          if (texture != null) {
            merged.put(spec.bone().trim(), texture);
          }
        }
      }

      return merged;
    } else {
      return base;
    }
  }

  private static Identifier resolveDynamicGeoId(ItemStack stack, BedrockItemDefinition def) {
    if (def != null && !def.getDynamicBoneTextures().isEmpty()) {
      Identifier resolved = null;
      BedrockItemRenderer.DynamicValueCache cache = new BedrockItemRenderer.DynamicValueCache();

      for (BedrockItemDefinition.DynamicBoneTextureSpec spec : def.getDynamicBoneTextures()) {
        if (spec != null && spec.isGeoType()) {
          String dynamicKey = resolveDynamicKey(stack, spec, cache);
          Identifier geoId = dynamicKey == null ? null : spec.resourceMap().get(dynamicKey);
          if (geoId == null) {
            geoId = spec.fallbackResource();
          }

          if (geoId != null) {
            resolved = geoId;
          }
        }
      }

      return resolved;
    } else {
      return null;
    }
  }

  private static String resolveDynamicKey(ItemStack stack, BedrockItemDefinition.DynamicBoneTextureSpec spec, BedrockItemRenderer.DynamicValueCache cache) {
    if (spec == null) {
      return null;
    } else if (spec.usesAxolVariants()) {
      if (!cache.axolResolved) {
        cache.axolResolved = true;
        cache.axolVariant = resolveAxolotlVariant(stack);
      }

      return cache.axolVariant;
    } else {
      return null;
    }
  }

  private static String resolveAxolotlVariant(ItemStack stack) {
    if (stack != null && !stack.isEmpty()) {
      // ПОРТ 1.21.4: компонента AXOLOTL_VARIANT (1.21.5) нет — вариант лежит в NBT ведра ("Variant").
      Variant variant = null;
      net.minecraft.component.type.NbtComponent bucketData = stack.get(DataComponentTypes.BUCKET_ENTITY_DATA);
      if (bucketData != null) {
        net.minecraft.nbt.NbtCompound nbt = bucketData.copyNbt();
        if (nbt.contains("Variant")) {
          variant = Variant.byId(nbt.getInt("Variant"));
        }
      }
      if (variant == null) {
        return null;
      } else {
        String serialized = variant.asString();
        if (serialized != null && !serialized.isBlank()) {
          return serialized;
        } else {
          String name = variant.getName();
          return name != null && !name.isBlank() ? name : null;
        }
      }
    } else {
      return null;
    }
  }

  private static Identifier resolveBoneTexture(
    String boneName,
    Map<String, Identifier> texturesByBone,
    Map<String, String> parentByBone,
    Map<String, Identifier> resolvedTextureByBone,
    Identifier fallback
  ) {
    if (boneName == null) {
      return fallback;
    } else {
      Identifier direct = findTextureOverride(texturesByBone, boneName);
      if (direct != null) {
        resolvedTextureByBone.put(boneName, direct);
        return direct;
      } else {
        Identifier cached = resolvedTextureByBone.get(boneName);
        if (cached != null) {
          return cached;
        } else {
          String current = boneName;

          for (int guard = 0; current != null && guard < 64; guard++) {
            Identifier found = findTextureOverride(texturesByBone, current);
            if (found != null) {
              resolvedTextureByBone.put(boneName, found);
              return found;
            }

            current = parentByBone != null ? parentByBone.get(current) : null;
          }

          if (fallback != null) {
            resolvedTextureByBone.put(boneName, fallback);
          }

          return fallback;
        }
      }
    }
  }

  private static Identifier findTextureOverride(Map<String, Identifier> texturesByBone, String boneName) {
    if (texturesByBone != null && !texturesByBone.isEmpty() && boneName != null) {
      Identifier direct = texturesByBone.get(boneName);
      if (direct != null) {
        return direct;
      } else {
        String trimmed = boneName.trim();
        if (!trimmed.equals(boneName)) {
          Identifier trimmedMatch = texturesByBone.get(trimmed);
          if (trimmedMatch != null) {
            return trimmedMatch;
          }
        }

        for (Entry<String, Identifier> entry : texturesByBone.entrySet()) {
          String key = entry.getKey();
          if (key != null && key.trim().equalsIgnoreCase(trimmed)) {
            return entry.getValue();
          }
        }

        return null;
      }
    } else {
      return null;
    }
  }

  private static void renderCubeFaces(
    net.minecraft.client.util.math.MatrixStack.Entry pose,
    VertexConsumer consumer,
    BedrockItemGeoModel.BedrockCube cube,
    int packedLight,
    int texW,
    int texH,
    float colorScale,
    float alphaScale,
    BedrockItemRenderer.TextureAnim anim,
    boolean flipNormalsX,
    boolean cameraTransparent
  ) {
    Map<Direction, BedrockItemGeoModel.BedrockFace> faces = cube.faces;
    if (faces != null && !faces.isEmpty()) {
      Map<Direction, Boolean> skipFaces = computeThinFaceSkips(cube, faces);

      for (Entry<Direction, BedrockItemGeoModel.BedrockFace> entry : faces.entrySet()) {
        Direction direction = entry.getKey();
        BedrockItemGeoModel.BedrockFace face = entry.getValue();
        if (direction != null && face != null && (skipFaces == null || !Boolean.TRUE.equals(skipFaces.get(direction)))) {
          emitFace(pose, consumer, direction, cube, face, packedLight, texW, texH, colorScale, alphaScale, anim, flipNormalsX, cameraTransparent);
        }
      }
    }
  }

  private static Map<Direction, Boolean> computeThinFaceSkips(BedrockItemGeoModel.BedrockCube cube, Map<Direction, BedrockItemGeoModel.BedrockFace> faces) {
    if (cube != null && faces != null && !faces.isEmpty()) {
      float dx = Math.abs(cube.x2 - cube.x1);
      float dy = Math.abs(cube.y2 - cube.y1);
      float dz = Math.abs(cube.z2 - cube.z1);
      float eps = 0.001F;
      if (dx > eps && dy > eps && dz > eps) {
        return null;
      } else {
        Map<Direction, Boolean> skip = new HashMap<>();
        boolean thinX = dx <= eps;
        boolean thinY = dy <= eps;
        boolean thinZ = dz <= eps;
        int thinCount = (thinX ? 1 : 0) + (thinY ? 1 : 0) + (thinZ ? 1 : 0);
        if (thinCount >= 2) {
          Direction keep = findLargestFace(faces);

          for (Direction dir : faces.keySet()) {
            if (dir != keep) {
              skip.put(dir, true);
            }
          }

          return skip;
        } else if (thinX) {
          skip.put(Direction.NORTH, true);
          skip.put(Direction.SOUTH, true);
          skip.put(Direction.UP, true);
          skip.put(Direction.DOWN, true);
          return skip;
        } else if (thinY) {
          skip.put(Direction.NORTH, true);
          skip.put(Direction.SOUTH, true);
          skip.put(Direction.EAST, true);
          skip.put(Direction.WEST, true);
          return skip;
        } else if (thinZ) {
          skip.put(Direction.EAST, true);
          skip.put(Direction.WEST, true);
          skip.put(Direction.UP, true);
          skip.put(Direction.DOWN, true);
          return skip;
        } else {
          return skip;
        }
      }
    } else {
      return null;
    }
  }

  private static Direction findLargestFace(Map<Direction, BedrockItemGeoModel.BedrockFace> faces) {
    Direction best = null;
    float bestArea = -1.0F;

    for (Entry<Direction, BedrockItemGeoModel.BedrockFace> entry : faces.entrySet()) {
      BedrockItemGeoModel.BedrockFace face = entry.getValue();
      if (face != null) {
        float area = Math.abs(face.uSize * face.vSize);
        if (area > bestArea) {
          bestArea = area;
          best = entry.getKey();
        }
      }
    }

    return best;
  }

  // Скретч для emitFace/getQuadVertices/rotateUvs: рендер идёт в ОДНОМ потоке (render thread), поэтому
  // переиспользуем статические буферы вместо аллокации ~11 объектов на КАЖДУЮ грань КАЖДЫЙ кадр
  // (8 Vector3f + float[8] uv + normal + две матрицы поворота) — это была основная GC-нагрузка и
  // источник микрофризов. ponytail: только render-thread, без ThreadLocal.
  private static final Vector3f[] SCRATCH_CORNERS = {
    new Vector3f(), new Vector3f(), new Vector3f(), new Vector3f(),
    new Vector3f(), new Vector3f(), new Vector3f(), new Vector3f()
  };
  private static final Vector3f[] SCRATCH_QUAD = new Vector3f[4];
  private static final float[] SCRATCH_UVS = new float[8];
  private static final Vector3f SCRATCH_NORMAL = new Vector3f();
  private static final Matrix4f SCRATCH_ROT_M4 = new Matrix4f();
  private static final Matrix3f SCRATCH_ROT_M3 = new Matrix3f();

  private static void emitFace(
    net.minecraft.client.util.math.MatrixStack.Entry pose,
    VertexConsumer consumer,
    Direction direction,
    BedrockItemGeoModel.BedrockCube cube,
    BedrockItemGeoModel.BedrockFace face,
    int packedLight,
    int texW,
    int texH,
    float colorScale,
    float alphaScale,
    BedrockItemRenderer.TextureAnim anim,
    boolean flipNormalsX,
    boolean cameraTransparent
  ) {
    if (cube != null) {
      float x1 = cube.x1;
      float y1 = cube.y1;
      float z1 = cube.z1;
      float x2 = cube.x2;
      float y2 = cube.y2;
      float z2 = cube.z2;
      float uPx = face.u;
      float vPx = face.v;
      float uSize = face.uSize;
      float vSize = face.vSize;
      int rotation = (face.rotation % 360 + 360) % 360;
      int rotSteps = rotation / 90 % 4;
      float uWidth = texW > 0 ? (uPx + uSize) / texW : 0.0F;
      float vHeight = texH > 0 ? (vPx + vSize) / texH : 0.0F;
      float u = texW > 0 ? uPx / texW : 0.0F;
      float v = texH > 0 ? vPx / texH : 0.0F;
      Vector3f normal = SCRATCH_NORMAL.set(direction.getOffsetX(), direction.getOffsetY(), direction.getOffsetZ());
      if (flipNormalsX) {
        normal.x = -normal.x;
      }

      if (!cube.mirror) {
        float tmp = uWidth;
        uWidth = u;
        u = tmp;
      } else {
        normal.mul(-1.0F, 1.0F, 1.0F);
      }

      float[] uvs = rotateUvs(u, v, uWidth, vHeight, rotSteps);
      Vector3f[] vertices = getQuadVertices(direction, x1, y1, z1, x2, y2, z2, cube.mirror);
      if (vertices != null) {
        if (flipNormalsX) {
          Vector3f tmpV = vertices[1];
          vertices[1] = vertices[3];
          vertices[3] = tmpV;
          float tmpU = uvs[2];
          float tmpVuv = uvs[3];
          uvs[2] = uvs[6];
          uvs[3] = uvs[7];
          uvs[6] = tmpU;
          uvs[7] = tmpVuv;
        }

        if (cube.hasRotation) {
          Matrix4f rotationMatrix = SCRATCH_ROT_M4.identity()
            .translate(cube.pivotX, cube.pivotY, cube.pivotZ)
            .rotateZ(cube.rotZ)
            .rotateY(cube.rotY)
            .rotateX(cube.rotX)
            .translate(-cube.pivotX, -cube.pivotY, -cube.pivotZ);
          Matrix3f normalMatrix = SCRATCH_ROT_M3.identity().rotateZ(cube.rotZ).rotateY(cube.rotY).rotateX(cube.rotX);

          for (Vector3f vertex : vertices) {
            rotationMatrix.transformPosition(vertex);
          }

          normalMatrix.transform(normal);
        }

        if (!cameraTransparent || isInsideVisibleFace(pose, vertices, normal, flipNormalsX)) {
          for (int i = 0; i < 4; i++) {
            Vector3f vertex = vertices[i];
            float uNorm = MathHelper.clamp(uvs[i * 2], 0.0F, 1.0F);
            float vNorm = MathHelper.clamp(uvs[i * 2 + 1], 0.0F, 1.0F);
            if (anim != null) {
              vNorm = (vNorm + anim.frameIndex) * anim.invFrames;
            }

            addVertex(pose, consumer, vertex.x, vertex.y, vertex.z, uNorm, vNorm, packedLight, normal.x, normal.y, normal.z, colorScale, alphaScale);
          }
        }
      }
    }
  }

  private static boolean isInsideVisibleFace(net.minecraft.client.util.math.MatrixStack.Entry pose, Vector3f[] vertices, Vector3f normal, boolean flipNormalsX) {
    if (pose != null && vertices != null && vertices.length >= 4) {
      Vector3f[] transformed = new Vector3f[4];
      Vector3f center = new Vector3f();
      int count = 0;

      for (int i = 0; i < 4; i++) {
        Vector3f vertex = vertices[i];
        if (vertex != null) {
          Vector3f tv = new Vector3f(vertex);
          pose.getPositionMatrix().transformPosition(tv);
          transformed[i] = tv;
          center.add(tv);
          count++;
        }
      }

      if (count < 3) {
        return true;
      } else {
        center.mul(1.0F / count);
        Vector3f worldNormal = null;
        if (transformed[0] != null && transformed[1] != null && transformed[2] != null) {
          Vector3f e1 = new Vector3f(transformed[1]).sub(transformed[0]);
          Vector3f e2 = new Vector3f(transformed[2]).sub(transformed[0]);
          worldNormal = e1.cross(e2, new Vector3f());
        }

        if ((worldNormal == null || worldNormal.lengthSquared() <= 1.0E-6F) && normal != null) {
          worldNormal = new Vector3f(normal);
          pose.getNormalMatrix().transform(worldNormal);
        }

        if (!(worldNormal.lengthSquared() <= 1.0E-6F) && !(center.lengthSquared() <= 1.0E-6F)) {
          worldNormal.normalize();
          Vector3f toCamera = new Vector3f(center).negate().normalize();
          float dot = worldNormal.dot(toCamera);
          return dot >= 0.0F;
        } else {
          return true;
        }
      }
    } else {
      return true;
    }
  }

  private static Vector3f[] getQuadVertices(Direction direction, float x1, float y1, float z1, float x2, float y2, float z2, boolean mirror) {
    if (direction == null) {
      return null;
    }
    // Углы и выходной массив — переиспользуемый скретч (см. SCRATCH_*), без аллокаций на грань.
    Vector3f blb = SCRATCH_CORNERS[0].set(x1, y1, z1);
    Vector3f brb = SCRATCH_CORNERS[1].set(x1, y1, z2);
    Vector3f tlb = SCRATCH_CORNERS[2].set(x1, y2, z1);
    Vector3f trb = SCRATCH_CORNERS[3].set(x1, y2, z2);
    Vector3f tlf = SCRATCH_CORNERS[4].set(x2, y2, z1);
    Vector3f trf = SCRATCH_CORNERS[5].set(x2, y2, z2);
    Vector3f blf = SCRATCH_CORNERS[6].set(x2, y1, z1);
    Vector3f brf = SCRATCH_CORNERS[7].set(x2, y1, z2);
    Vector3f[] a = SCRATCH_QUAD;
    switch (direction) {
      case WEST -> { if (mirror) setQuad(a, tlf, trf, brf, blf); else setQuad(a, trb, tlb, blb, brb); }
      case EAST -> { if (mirror) setQuad(a, trb, tlb, blb, brb); else setQuad(a, tlf, trf, brf, blf); }
      case NORTH -> setQuad(a, tlb, tlf, blf, blb);
      case SOUTH -> setQuad(a, trf, trb, brb, brf);
      case UP -> { if (mirror) setQuad(a, blb, blf, brf, brb); else setQuad(a, trb, trf, tlf, tlb); }
      case DOWN -> { if (mirror) setQuad(a, trb, trf, tlf, tlb); else setQuad(a, blb, blf, brf, brb); }
      default -> throw new MatchException(null, null);
    }
    return a;
  }

  private static void setQuad(Vector3f[] a, Vector3f v0, Vector3f v1, Vector3f v2, Vector3f v3) {
    a[0] = v0;
    a[1] = v1;
    a[2] = v2;
    a[3] = v3;
  }

  private static float[] rotateUvs(float u, float v, float uWidth, float vHeight, int rotSteps) {
    float[] o = SCRATCH_UVS;
    switch (rotSteps & 3) {
      case 0 -> { o[0] = u; o[1] = v; o[2] = uWidth; o[3] = v; o[4] = uWidth; o[5] = vHeight; o[6] = u; o[7] = vHeight; }
      case 1 -> { o[0] = uWidth; o[1] = v; o[2] = uWidth; o[3] = vHeight; o[4] = u; o[5] = vHeight; o[6] = u; o[7] = v; }
      case 2 -> { o[0] = uWidth; o[1] = vHeight; o[2] = u; o[3] = vHeight; o[4] = u; o[5] = v; o[6] = uWidth; o[7] = v; }
      default -> { o[0] = u; o[1] = vHeight; o[2] = u; o[3] = v; o[4] = uWidth; o[5] = v; o[6] = uWidth; o[7] = vHeight; }
    }
    return o;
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
    float nz,
    float colorScale,
    float alphaScale
  ) {
    int color = scaleToColor(colorScale);
    int alpha = scaleToColor(alphaScale);
    consumer.vertex(pose.getPositionMatrix(), x, y, z)
      .color(color, color, color, alpha)
      .texture(u, v)
      .overlay(OverlayTexture.DEFAULT_UV)
      .light(packedLight)
      .normal(pose, nx, ny, nz);
  }

  private static boolean isPendulumSuppressed(String boneName, Map<String, String> parentByBone, Set<String> suppressed) {
    if (boneName != null && suppressed != null && !suppressed.isEmpty()) {
      String current = boneName;

      for (int guard = 0; current != null && guard < 64; guard++) {
        if (suppressed.contains(current)) {
          return true;
        }

        current = parentByBone != null ? parentByBone.get(current) : null;
      }

      return false;
    } else {
      return false;
    }
  }

  private static boolean isCameraTransparentBone(String boneName, Map<String, String> parentByBone, Set<String> cameraTransparentBones) {
    if (boneName != null && cameraTransparentBones != null && !cameraTransparentBones.isEmpty()) {
      String current = boneName;

      for (int guard = 0; current != null && guard < 64; guard++) {
        if (cameraTransparentBones.contains(current)) {
          return true;
        }

        current = parentByBone != null ? parentByBone.get(current) : null;
      }

      return false;
    } else {
      return false;
    }
  }

  private static int getBoneEmission(Map<String, Integer> emissionByBone, String boneName) {
    if (emissionByBone != null && !emissionByBone.isEmpty() && boneName != null) {
      Integer value = emissionByBone.get(boneName);
      return value == null ? 0 : value;
    } else {
      return 0;
    }
  }

  private static float emissionToBaseIntensity(int emission) {
    if (emission <= 0) {
      return 0.0F;
    } else {
      return emission <= 15 ? emission / 15.0F : 1.0F;
    }
  }

  private static float emissionToExtraGlow(int emission) {
    return emission <= 15 ? 0.0F : Math.min(1.0F, (emission - 15) / 85.0F);
  }

  private static int scaleToColor(float scale) {
    if (scale <= 0.0F) {
      return 0;
    } else {
      return scale >= 1.0F ? 255 : Math.max(0, Math.min(255, Math.round(255.0F * scale)));
    }
  }

  private static RenderLayer emissiveOverlay(Identifier texture, boolean blur, boolean clamp, boolean shaderPackInUse) {
    if (shaderPackInUse) {
      return RenderLayer.getEntityTranslucentEmissive(texture);
    } else {
      BedrockItemRenderer.EmissiveKey key = new BedrockItemRenderer.EmissiveKey(texture, blur, clamp);
      RenderLayer cached = EMISSIVE_OVERLAY_TYPES.get(key);
      if (cached != null) {
        return cached;
      } else {
        RenderLayer created = tryCreateEmissiveOverlay(texture, blur, clamp);
        if (created == null) {
          created = RenderLayer.getEntityTranslucentEmissive(texture);
        }

        EMISSIVE_OVERLAY_TYPES.put(key, created);
        return created;
      }
    }
  }

  /**
   * ПОРТ 1.21.5→1.21.4: оригинал строил кастомный RenderPipeline (API 1.21.5) через рефлексию с
   * fallback на ваниль. В 1.21.4 берём ванильные эмиссив-слои: additive-«блюр» → eyes,
   * обычный → entityTranslucentEmissive (тот же фолбэк, что был у оригинала).
   */
  private static RenderLayer tryCreateEmissiveOverlay(Identifier texture, boolean blur, boolean clamp) {
    MinecraftClient client = MinecraftClient.getInstance();
    if (client != null) {
      AbstractTexture boundTexture = client.getTextureManager().getTexture(texture);
      if (boundTexture != null) {
        boundTexture.setFilter(blur ? TriState.TRUE : TriState.FALSE, blur);
        boundTexture.setClamp(clamp);
      }
    }
    return blur ? RenderLayer.getEyes(texture) : RenderLayer.getEntityTranslucentEmissive(texture);
  }

  // Кэш проверки Iris. Раньше isShaderPackInUse() дёргался КАЖДЫЙ кадр на руку и делал два
  // Class.forName + рефлексивный getMethod; при отсутствии Iris каждый кадр бросались два
  // ClassNotFoundException (заполнение стек-трейса очень дорогое) — заметный сток FPS. Теперь
  // резолвим API один раз, а значение опрашиваем не чаще раза в 250мс (смена шейдерпака редка).
  private static boolean irisResolved;
  private static boolean irisPresent;
  private static Object irisApi;
  private static java.lang.reflect.Method irisIsShaderPackInUse;
  private static long irisPollStampMs = Long.MIN_VALUE;
  private static boolean irisShaderPackCached;

  private static boolean isShaderPackInUse() {
    long now = System.currentTimeMillis();
    if (now - irisPollStampMs >= 250L) {
      irisPollStampMs = now;
      irisShaderPackCached = queryIrisShaderPackInUse();
    }
    return irisShaderPackCached;
  }

  private static boolean queryIrisShaderPackInUse() {
    if (!irisResolved) {
      resolveIrisApi();
    }
    if (!irisPresent) {
      return false;
    }
    try {
      return irisIsShaderPackInUse.invoke(irisApi) instanceof Boolean bool && bool;
    } catch (Throwable var1) {
      return false;
    }
  }

  private static void resolveIrisApi() {
    irisResolved = true;
    for (String cls : new String[]{"net.irisshaders.iris.api.v0.IrisApi", "net.coderbot.iris.api.v0.IrisApi"}) {
      try {
        Class<?> apiClass = Class.forName(cls);
        Object api = apiClass.getMethod("getInstance").invoke(null);
        irisIsShaderPackInUse = apiClass.getMethod("isShaderPackInUse");
        irisApi = api;
        irisPresent = true;
        return;
      } catch (Throwable var4) {
      }
    }
    irisPresent = false;
  }

  private static BedrockItemRenderer.TextureAnim resolveTextureAnim(
    int frames, int frameTime, int frameHeightOverride, int texturePixelWidth, int texturePixelHeight, int texW, int texH, float animTime
  ) {
    if (frames > 1 && frameTime > 0 && texturePixelWidth > 0 && texturePixelHeight > 0 && texW > 0 && texH > 0) {
      int frameHeight = frameHeightOverride > 0 ? frameHeightOverride : texH;
      int expectedHeight = frameHeight * frames;
      if (texturePixelHeight != expectedHeight) {
        return null;
      } else {
        int frameIndex = (int)(animTime / frameTime) % frames;
        float invFrames = 1.0F / frames;
        return new BedrockItemRenderer.TextureAnim(frameIndex, invFrames);
      }
    } else {
      return null;
    }
  }

  private static BedrockItemRenderer.TextureAnim resolveAnimForBone(
    BedrockItemDefinition.TextureAnimSpec spec,
    int defaultFrames,
    int defaultFrameTime,
    int defaultFrameHeight,
    BedrockItemDefinition def,
    Identifier textureId,
    int texW,
    int texH,
    float animTime
  ) {
    int frames = defaultFrames;
    int frameTime = defaultFrameTime;
    int frameHeight = defaultFrameHeight;
    if (spec != null) {
      frames = spec.frames;
      frameTime = spec.frameTime;
      frameHeight = spec.frameHeight;
    }

    int[] size = def != null ? def.getTexturePixelSize(textureId) : null;
    int pixelW = size != null ? size[0] : 0;
    int pixelH = size != null ? size[1] : 0;
    return resolveTextureAnim(frames, frameTime, frameHeight, pixelW, pixelH, texW, texH, animTime);
  }

  private static List<String> mergeParticleEffects(List<String> primary, List<String> secondary) {
    if (primary != null && !primary.isEmpty() || secondary != null && !secondary.isEmpty()) {
      List<String> out = new ArrayList<>();
      if (primary != null && !primary.isEmpty()) {
        out.addAll(primary);
      }

      if (secondary != null && !secondary.isEmpty()) {
        out.addAll(secondary);
      }

      return out;
    } else {
      return List.of();
    }
  }

  private static final class DynamicValueCache {
    private boolean axolResolved;
    private String axolVariant;

    private DynamicValueCache() {
    }
  }

  private record EmissiveKey(Identifier texture, boolean blur, boolean clamp) {
  }

  private record TextureAnim(int frameIndex, float invFrames) {
  }
}
