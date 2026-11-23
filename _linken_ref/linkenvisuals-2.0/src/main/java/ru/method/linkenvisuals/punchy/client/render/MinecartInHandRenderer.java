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
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.MinecartItem;
import net.minecraft.registry.Registries;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import ru.method.linkenvisuals.punchy.compat.EmfEtfCemCompat;
import ru.method.linkenvisuals.punchy.mixin.client.accessor.MinecartItemAccessor;

public final class MinecartInHandRenderer {
  private static final EnumMap<Hand, MinecartInHandRenderer.MinecartCache> CACHE = new EnumMap<>(Hand.class);
  private static final EnumMap<Hand, Float> CHEST_LID_OPEN = new EnumMap<>(Hand.class);
  private static final EnumMap<Hand, Long> CHEST_LID_LAST_UPDATE = new EnumMap<>(Hand.class);
  private static final float SCALE = 0.65F;
  private static final float ROT_Y = 3.1415927F;

  private MinecartInHandRenderer() {
  }

  public static boolean isMinecartStack(ItemStack stack) {
    return stack != null && !stack.isEmpty() && stack.getItem() instanceof MinecartItem;
  }

  public static boolean tryRender(ItemStack stack, Hand hand, MatrixStack matrices, VertexConsumerProvider buffer, int light) {
    if (!(stack.getItem() instanceof MinecartItem minecartItem)) {
      return false;
    } else {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client != null && client.world != null) {
        MinecartInHandRenderer.MinecartCache cache = CACHE.computeIfAbsent(hand, h -> new MinecartInHandRenderer.MinecartCache());
        AbstractMinecartEntity minecart = cache.resolve(minecartItem, stack, client);
        if (minecart == null) {
          return false;
        } else {
          AbstractMinecartEntity renderCart = cache.getRenderCart();
          if (renderCart == null) {
            return false;
          } else {
            double vy = 0.0;
            if (client.player != null) {
              vy = client.player.getVelocity().y;
            }

            minecart.setVelocity(0.0, vy, 0.0);
            renderCart.setVelocity(0.0, vy, 0.0);
            stabilizePose(minecart);
            stabilizePose(renderCart);
            EntityRenderDispatcher dispatcher = client.getEntityRenderDispatcher();
            if (dispatcher == null) {
              return false;
            } else {
              EntityRenderer<? super AbstractMinecartEntity, ?> renderer = dispatcher.getRenderer(renderCart);
              if (renderer == null) {
                return false;
              } else {
                float partialTicks = client.getRenderTickCounter().getTickDelta(true);
                EntityRenderState renderState = renderer.createRenderState();
                ((net.minecraft.client.render.entity.EntityRenderer) renderer).updateRenderState(renderCart, renderState, partialTicks);
                if (renderState instanceof MinecartLightState lightState) {
                  lightState.punchy$setLight(light);
                }

                MinecartInHandContext.push();

                try {
                  MinecartInHandContext.setVy(vy);
                  MinecartInHandContext.setTntOffset(0.0F);
                  MinecartInHandContext.setType(resolveEntityType(minecartItem));
                  matrices.push();
                  float baseFall = InHandFallPhysics.update(client.player, hand);
                  float fallOffset = baseFall * 0.3F;
                  MinecartInHandContext.setTntOffset(isTntMinecart(stack) ? fallOffset * 1.7F : 0.0F);
                  if (fallOffset != 0.0F) {
                    matrices.translate(0.0F, fallOffset, 0.0F);
                  }

                  matrices.scale(0.65F, 0.65F, 0.65F);
                  matrices.multiply(RotationAxis.POSITIVE_Y.rotation(3.1415927F));
                  ((net.minecraft.client.render.entity.EntityRenderer) renderer).render(renderState, matrices, buffer, light);
                  if (isChestMinecart(stack)) {
                    renderChestInMinecart(hand, matrices, buffer, client, light);
                  } else if (isTntMinecart(stack)) {
                    renderTntInMinecart(matrices, buffer, client, light);
                  }

                  matrices.pop();
                } finally {
                  MinecartInHandContext.pop();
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
  }

  private static boolean isChestMinecart(ItemStack stack) {
    Identifier id = Registries.ITEM.getId(stack.getItem());
    return id != null && "chest_minecart".equals(id.getPath());
  }

  private static boolean isTntMinecart(ItemStack stack) {
    Identifier id = Registries.ITEM.getId(stack.getItem());
    return id != null && "tnt_minecart".equals(id.getPath());
  }

  private static EntityType<? extends AbstractMinecartEntity> resolveEntityType(MinecartItem minecartItem) {
    return minecartItem == null ? null : ((MinecartItemAccessor)minecartItem).punchy$getType();
  }

  private static void renderChestInMinecart(Hand hand, MatrixStack matrices, VertexConsumerProvider buffer, MinecraftClient client, int light) {
    if (client != null && client.world != null) {
      BlockEntityRenderDispatcher dispatcher = client.getBlockEntityRenderDispatcher();
      if (dispatcher != null) {
        BlockState state = Blocks.CHEST.getDefaultState();
        MinecartInHandRenderer.PunchyChestBlockEntity chest = new MinecartInHandRenderer.PunchyChestBlockEntity(BlockPos.ORIGIN, state);
        chest.setWorld(client.world);
        BlockEntityRenderer<MinecartInHandRenderer.PunchyChestBlockEntity> renderer = dispatcher.get(chest);
        if (renderer != null) {
          ChestProxyTuning.Profile profile = ChestProxyTuning.get(ChestProxyTuning.Kind.MINECART);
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

  private static void renderTntInMinecart(MatrixStack matrices, VertexConsumerProvider buffer, MinecraftClient client, int light) {
    if (client != null) {
      ChestProxyTuning.Profile profile = ChestProxyTuning.get(ChestProxyTuning.Kind.MINECART);
      if (profile != null) {
        float offset = MinecartInHandContext.getTntOffset();
        matrices.push();
        matrices.translate(profile.offX, profile.offY + offset, profile.offZ);
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(profile.rotX));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(profile.rotY));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(profile.rotZ));
        matrices.scale(profile.scale, profile.scale, profile.scale);
        client.getBlockRenderManager().renderBlockAsEntity(Blocks.TNT.getDefaultState(), matrices, buffer, light, OverlayTexture.DEFAULT_UV);
        matrices.pop();
      }
    }
  }

  private static void stabilizePose(AbstractMinecartEntity minecart) {
    if (minecart != null) {
      minecart.setPosition(0.0, 0.0, 0.0);
      minecart.setYaw(180.0F);
      minecart.setPitch(0.0F);
      minecart.prevYaw = minecart.getYaw();
      minecart.prevPitch = minecart.getPitch();
    }
  }

  private static final class MinecartCache {
    private Item lastItem;
    private AbstractMinecartEntity minecart;
    private AbstractMinecartEntity renderCart;

    private MinecartCache() {
    }

    AbstractMinecartEntity resolve(MinecartItem minecartItem, ItemStack stack, MinecraftClient client) {
      Item item = stack.getItem();
      if (this.minecart == null || this.lastItem != item) {
        this.lastItem = item;
        EntityType<? extends AbstractMinecartEntity> type = MinecartInHandRenderer.resolveEntityType(minecartItem);
        if (type == null) {
          Identifier id = Registries.ITEM.getId(item);
          if (id != null) {
            EntityType<? extends AbstractMinecartEntity> resolved = (EntityType<? extends AbstractMinecartEntity>)Registries.ENTITY_TYPE.get(id);
            type = resolved;
          }
        }

        if (type == null) {
          type = EntityType.MINECART;
        }

        this.minecart = (AbstractMinecartEntity)type.create(client.world, SpawnReason.COMMAND);
        if (this.minecart != null) {
          this.minecart.setPosition(0.0, 0.0, 0.0);
          this.minecart.setYaw(180.0F);
        }

        this.renderCart = this.resolveRenderCart(client, stack, this.minecart);
      }

      return this.minecart;
    }

    AbstractMinecartEntity getRenderCart() {
      return this.renderCart != null ? this.renderCart : this.minecart;
    }

    private AbstractMinecartEntity resolveRenderCart(MinecraftClient client, ItemStack stack, AbstractMinecartEntity source) {
      if (!MinecartInHandRenderer.isChestMinecart(stack) && !MinecartInHandRenderer.isTntMinecart(stack)) {
        return source;
      } else {
        AbstractMinecartEntity base = (AbstractMinecartEntity)EntityType.MINECART.create(client.world, SpawnReason.COMMAND);
        if (base != null) {
          base.setPosition(0.0, 0.0, 0.0);
          base.setYaw(180.0F);
        }

        return base != null ? base : source;
      }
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
