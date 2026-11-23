package ru.method.linkenvisuals.punchy.client.render;

import java.util.EnumMap;
import net.minecraft.block.AbstractChestBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.TrappedChestBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.block.entity.TrappedChestBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderDispatcher;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import ru.method.linkenvisuals.punchy.compat.EmfEtfCemCompat;

public final class ChestInHandRenderer {
  private static final BlockPos ORIGIN = BlockPos.ORIGIN;
  private static final EnumMap<Hand, Float> LID_OPEN = new EnumMap<>(Hand.class);
  private static final EnumMap<Hand, Long> LID_LAST_UPDATE = new EnumMap<>(Hand.class);

  private ChestInHandRenderer() {
  }

  public static boolean isChestStack(ItemStack stack) {
    return isChest(stack);
  }

  public static boolean tryRender(ItemStack stack, Hand hand, MatrixStack matrices, VertexConsumerProvider buffer, int light) {
    if (!isChest(stack)) {
      return false;
    } else {
      BlockState state = chestState(stack);
      if (state == null) {
        return false;
      } else {
        BlockEntity blockEntity = createBlockEntity(state);
        if (blockEntity == null) {
          return false;
        } else {
          MinecraftClient client = MinecraftClient.getInstance();
          if (client == null) {
            return false;
          } else {
            World level = client.world;
            if (level != null) {
              blockEntity.setWorld(level);
            }

            BlockEntityRenderDispatcher dispatcher = client.getBlockEntityRenderDispatcher();
            if (dispatcher == null) {
              return false;
            } else {
              BlockEntityRenderer<BlockEntity> renderer = dispatcher.get(blockEntity);
              if (renderer == null) {
                return false;
              } else {
                EmfEtfCemCompat.ProxyPhysicsTarget proxyTarget = EmfEtfCemCompat.resolveChestTarget(state.getBlock());
                boolean disablePhysics = proxyTarget != null && EmfEtfCemCompat.disableProxyPhysics(proxyTarget);
                float open;
                if (disablePhysics) {
                  open = 0.0F;
                } else {
                  float target = InHandLidPhysics.computeFallTarget(client.player);
                  open = InHandLidPhysics.updateLid(LID_OPEN, LID_LAST_UPDATE, hand, target);
                }

                if (blockEntity instanceof ChestInHandRenderer.PunchyChestBlockEntity chest) {
                  chest.punchy$setOpen(open);
                } else if (blockEntity instanceof ChestInHandRenderer.PunchyTrappedChestBlockEntity trapped) {
                  trapped.punchy$setOpen(open);
                } else if (blockEntity instanceof ChestInHandRenderer.PunchyEnderChestBlockEntity ender) {
                  ender.punchy$setOpen(open);
                }

                ChestInHandContext.push();

                try {
                  renderer.render(blockEntity, 0.0F, matrices, buffer, light, OverlayTexture.DEFAULT_UV);
                } finally {
                  ChestInHandContext.pop();
                }

                return true;
              }
            }
          }
        }
      }
    }
  }

  private static boolean isChest(ItemStack stack) {
    if (stack != null && !stack.isEmpty()) {
      if (!(stack.getItem() instanceof BlockItem blockItem)) {
        return false;
      } else {
        Block block = blockItem.getBlock();
        return block instanceof AbstractChestBlock || block instanceof EnderChestBlock || block instanceof TrappedChestBlock;
      }
    } else {
      return false;
    }
  }

  private static BlockState chestState(ItemStack stack) {
    if (stack.getItem() instanceof BlockItem blockItem) {
      Block block = blockItem.getBlock();
      return block.getDefaultState();
    } else {
      return null;
    }
  }

  private static BlockEntity createBlockEntity(BlockState state) {
    Block block = state.getBlock();
    if (block == Blocks.ENDER_CHEST) {
      return new ChestInHandRenderer.PunchyEnderChestBlockEntity(ORIGIN, state);
    } else if (block == Blocks.TRAPPED_CHEST) {
      return new ChestInHandRenderer.PunchyTrappedChestBlockEntity(ORIGIN, state);
    } else if (block == Blocks.CHEST) {
      return new ChestInHandRenderer.PunchyChestBlockEntity(ORIGIN, state);
    } else {
      return block instanceof BlockEntityProvider entityBlock ? entityBlock.createBlockEntity(ORIGIN, state) : null;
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

  private static final class PunchyEnderChestBlockEntity extends EnderChestBlockEntity {
    private float punchy$open;

    private PunchyEnderChestBlockEntity(BlockPos pos, BlockState state) {
      super(pos, state);
    }

    private void punchy$setOpen(float open) {
      this.punchy$open = open;
    }

    public float getAnimationProgress(float partialTicks) {
      return this.punchy$open;
    }
  }

  private static final class PunchyTrappedChestBlockEntity extends TrappedChestBlockEntity {
    private float punchy$open;

    private PunchyTrappedChestBlockEntity(BlockPos pos, BlockState state) {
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
