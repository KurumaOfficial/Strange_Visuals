package ru.method.linkenvisuals.punchy.client.render;

import java.util.EnumMap;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderDispatcher;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.BoatEntityRenderState;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.entity.vehicle.AbstractChestBoatEntity;
import net.minecraft.item.BoatItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import ru.method.linkenvisuals.punchy.compat.EmfEtfCemCompat;
import ru.method.linkenvisuals.punchy.mixin.client.accessor.BoatItemAccessor;
import ru.method.linkenvisuals.punchy.platform.Services;

public final class BoatInHandRenderer {
  private static final String BERYL_MOD_ID = "beryl";
  private static final EnumMap<Hand, BoatInHandRenderer.BoatCache> CACHE = new EnumMap<>(Hand.class);
  private static final EnumMap<Hand, Float> CHEST_LID_OPEN = new EnumMap<>(Hand.class);
  private static final EnumMap<Hand, Long> CHEST_LID_LAST_UPDATE = new EnumMap<>(Hand.class);
  private static final float SCALE = 0.6F;
  private static final float ROT_Y = 3.1415927F;

  private BoatInHandRenderer() {
  }

  public static boolean isBoatStack(ItemStack stack) {
    return stack != null && !stack.isEmpty() && stack.getItem() instanceof BoatItem;
  }

  public static boolean tryRender(ItemStack stack, Hand hand, MatrixStack matrices, VertexConsumerProvider buffer, int light) {
    if (stack.getItem() instanceof BoatItem boatItem) {
      if (shouldUseVanillaBoatRender(stack)) {
        return false;
      } else {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null && client.world != null) {
          BoatInHandRenderer.BoatCache cache = CACHE.computeIfAbsent(hand, h -> new BoatInHandRenderer.BoatCache());
          AbstractBoatEntity boat = cache.resolve(boatItem, stack, client);
          if (boat == null) {
            return false;
          } else {
            AbstractBoatEntity renderBoat = cache.getRenderBoat();
            if (renderBoat == null) {
              return false;
            } else {
              if (client.player != null) {
                double vy = client.player.getVelocity().y;
                boat.setVelocity(0.0, vy, 0.0);
                renderBoat.setVelocity(0.0, vy, 0.0);
              }

              stabilizePose(boat);
              stabilizePose(renderBoat);
              EntityRenderDispatcher dispatcher = client.getEntityRenderDispatcher();
              if (dispatcher == null) {
                return false;
              } else {
                EntityRenderer<? super AbstractBoatEntity, ?> renderer = dispatcher.getRenderer(renderBoat);
                if (renderer == null) {
                  return false;
                } else {
                  BoatInHandContext.push();

                  try {
                    float partialTicks = client.getRenderTickCounter().getTickDelta(true);
                    EntityRenderState renderState = renderer.createRenderState();
                    ((net.minecraft.client.render.entity.EntityRenderer) renderer).updateRenderState(renderBoat, renderState, partialTicks);
                    if (renderState instanceof BoatLidState lidState) {
                      lidState.punchy$setLight(light);
                    }

                    matrices.push();
                    float fallOffset = InHandFallPhysics.update(client.player, hand) * 0.3F;
                    if (fallOffset != 0.0F) {
                      matrices.translate(0.0F, fallOffset, 0.0F);
                    }

                    matrices.scale(0.6F, 0.6F, 0.6F);
                    matrices.multiply(RotationAxis.POSITIVE_Y.rotation(3.1415927F));
                    ((net.minecraft.client.render.entity.EntityRenderer) renderer).render(renderState, matrices, buffer, light);
                    if (boat instanceof AbstractChestBoatEntity) {
                      ChestProxyTuning.Kind chestKind = resolveChestProxyKind(stack);
                      renderChestInBoat(hand, renderState, matrices, buffer, client, chestKind, light);
                    }

                    matrices.pop();
                  } finally {
                    BoatInHandContext.pop();
                  }

                  return true;
                }
              }
            }
          }
        } else {
          return false;
        }
      }
    } else {
      return false;
    }
  }

  private static AbstractBoatEntity createBoat(BoatItem boatItem, MinecraftClient client) {
    if (boatItem != null && client != null && client.world != null) {
      BoatItemAccessor accessor = (BoatItemAccessor)boatItem;
      EntityType<? extends AbstractBoatEntity> type = accessor.punchy$getEntityType();
      if (type == null) {
        return null;
      } else {
        AbstractBoatEntity boat = (AbstractBoatEntity)type.create(client.world, SpawnReason.COMMAND);
        if (boat == null) {
          return null;
        } else {
          boat.setPosition(0.0, 0.0, 0.0);
          boat.setYaw(180.0F);
          return boat;
        }
      }
    } else {
      return null;
    }
  }

  private static EntityType<?> resolveBoatEntityType(BoatItem boatItem) {
    return boatItem == null ? null : ((BoatItemAccessor)boatItem).punchy$getEntityType();
  }

  private static EntityType<?> resolveBaseBoatType(EntityType<?> type) {
    if (type == null) {
      return null;
    } else {
      Identifier id = Registries.ENTITY_TYPE.getId(type);
      if (id == null) {
        return null;
      } else {
        String path = id.getPath();
        String basePath = null;
        if (path.endsWith("_chest_boat")) {
          basePath = path.replace("_chest_boat", "_boat");
        } else if (path.endsWith("_chest_raft")) {
          basePath = path.replace("_chest_raft", "_raft");
        }

        if (basePath == null) {
          return null;
        } else {
          Identifier baseId = Identifier.of(id.getNamespace(), basePath);
          EntityType<?> baseType = (EntityType<?>)Registries.ENTITY_TYPE.get(baseId);
          if (baseType == null) {
            return null;
          } else {
            Identifier resolved = Registries.ENTITY_TYPE.getId(baseType);
            return baseId.equals(resolved) ? baseType : null;
          }
        }
      }
    }
  }

  private static void renderChestInBoat(
    Hand hand,
    EntityRenderState boatRenderState,
    MatrixStack matrices,
    VertexConsumerProvider buffer,
    MinecraftClient client,
    ChestProxyTuning.Kind chestKind,
    int light
  ) {
    if (client != null && client.world != null) {
      BlockEntityRenderDispatcher dispatcher = client.getBlockEntityRenderDispatcher();
      if (dispatcher != null) {
        BlockState state = Blocks.CHEST.getDefaultState();
        BoatInHandRenderer.PunchyChestBlockEntity chest = new BoatInHandRenderer.PunchyChestBlockEntity(BlockPos.ORIGIN, state);
        chest.setWorld(client.world);
        BlockEntityRenderer<BoatInHandRenderer.PunchyChestBlockEntity> renderer = dispatcher.get(chest);
        if (renderer != null) {
          ChestProxyTuning.Profile profile = ChestProxyTuning.get(chestKind != null ? chestKind : ChestProxyTuning.Kind.BOAT);
          if (profile != null) {
            boolean disablePhysics = EmfEtfCemCompat.disableProxyPhysics(EmfEtfCemCompat.ProxyPhysicsTarget.CHEST);
            float open;
            if (disablePhysics) {
              open = 0.0F;
            } else {
              float target = InHandLidPhysics.computeFallTarget(client.player);
              open = InHandLidPhysics.updateLid(CHEST_LID_OPEN, CHEST_LID_LAST_UPDATE, hand, target);
            }

            chest.punchy$setOpen(open);
            matrices.push();
            applyBoatTransforms(boatRenderState, matrices, false);
            applyChestPose(boatRenderState, matrices);
            matrices.translate(profile.offX, profile.offY, profile.offZ);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(profile.rotX));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(profile.rotY));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(profile.rotZ));
            matrices.scale(profile.scale, profile.scale, profile.scale);
            renderer.render(chest, 0.0F, matrices, buffer, light, OverlayTexture.DEFAULT_UV);
            matrices.pop();
          }
        }
      }
    }
  }

  private static ChestProxyTuning.Kind resolveChestProxyKind(ItemStack stack) {
    if (stack != null && !stack.isEmpty()) {
      Identifier id = Registries.ITEM.getId(stack.getItem());
      if (id == null) {
        return ChestProxyTuning.Kind.BOAT;
      } else {
        String path = id.getPath();
        return path.endsWith("_chest_raft") ? ChestProxyTuning.Kind.RAFT : ChestProxyTuning.Kind.BOAT;
      }
    } else {
      return ChestProxyTuning.Kind.BOAT;
    }
  }

  private static void applyBoatTransforms(EntityRenderState renderState, MatrixStack matrices, boolean flip) {
    float yRot = renderState instanceof BoatEntityRenderState boatState ? boatState.yaw : 0.0F;
    matrices.translate(0.0F, 0.375F, 0.0F);
    matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - yRot));
    if (flip) {
      matrices.scale(-1.0F, -1.0F, 1.0F);
    }

    matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90.0F));
  }

  private static void applyChestPose(EntityRenderState renderState, MatrixStack matrices) {
    if (renderState instanceof BoatLidState lidState && lidState.punchy$isChestPoseValid()) {
      float x = lidState.punchy$getChestX() / 16.0F;
      float y = lidState.punchy$getChestY() / 16.0F;
      float z = lidState.punchy$getChestZ() / 16.0F;
      matrices.translate(x, y, z);
      matrices.multiply(RotationAxis.POSITIVE_X.rotation(lidState.punchy$getChestRotX()));
      matrices.multiply(RotationAxis.POSITIVE_Y.rotation(lidState.punchy$getChestRotY()));
      matrices.multiply(RotationAxis.POSITIVE_Z.rotation(lidState.punchy$getChestRotZ()));
    }
  }

  private static void stabilizePose(AbstractBoatEntity boat) {
    if (boat != null) {
      boat.setPosition(0.0, 0.0, 0.0);
      boat.setYaw(180.0F);
      boat.setPitch(0.0F);
      boat.prevYaw = boat.getYaw();
      boat.prevPitch = boat.getPitch();
    }
  }

  private static boolean shouldUseVanillaBoatRender(ItemStack stack) {
    if (stack == null || stack.isEmpty()) {
      return false;
    } else if (Services.PLATFORM != null && Services.PLATFORM.isModLoaded("beryl")) {
      Identifier id = Registries.ITEM.getId(stack.getItem());
      if (id == null) {
        return false;
      } else {
        String path = id.getPath();
        return path.endsWith("_boat") || path.endsWith("_chest_boat");
      }
    } else {
      return false;
    }
  }

  private static final class BoatCache {
    private ItemStack lastStack;
    private AbstractBoatEntity boat;
    private AbstractBoatEntity renderBoat;

    private BoatCache() {
    }

    AbstractBoatEntity resolve(BoatItem boatItem, ItemStack stack, MinecraftClient client) {
      if (this.boat == null || this.lastStack == null || this.lastStack.getItem() != stack.getItem()) {
        this.lastStack = stack;
        this.boat = BoatInHandRenderer.createBoat(boatItem, client);
        this.renderBoat = this.resolveRenderBoat(client, boatItem, this.boat);
      }

      return this.boat;
    }

    AbstractBoatEntity getRenderBoat() {
      return this.renderBoat != null ? this.renderBoat : this.boat;
    }

    private AbstractBoatEntity resolveRenderBoat(MinecraftClient client, BoatItem boatItem, AbstractBoatEntity source) {
      if (source instanceof AbstractChestBoatEntity) {
        EntityType<?> baseType = BoatInHandRenderer.resolveBaseBoatType(BoatInHandRenderer.resolveBoatEntityType(boatItem));
        if (baseType != null) {
          AbstractBoatEntity baseBoat = baseType.create(client.world, SpawnReason.COMMAND) instanceof AbstractBoatEntity created ? created : null;
          if (baseBoat != null) {
            baseBoat.setPosition(0.0, 0.0, 0.0);
            baseBoat.setYaw(180.0F);
            return baseBoat;
          }
        }
      }

      return source;
    }
  }

  private static final class PunchyChestBlockEntity extends ChestBlockEntity {
    private float punchy$open;

    private PunchyChestBlockEntity(BlockPos pos, BlockState state) {
      super(pos, state);
    }

    private void punchy$setOpen(float open) {
      this.punchy$open = open;
    }

    public float getAnimationProgress(float partialTicks) {
      return this.punchy$open;
    }
  }
}
