package ru.method.linkenvisuals.punchy.client.render;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.PistonBlock;
import net.minecraft.block.PistonHeadBlock;
import net.minecraft.block.entity.EnchantingTableBlockEntity;
import net.minecraft.block.enums.PistonType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.block.entity.BlockEntityRenderDispatcher;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.texture.MissingSprite;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import ru.method.linkenvisuals.punchy.client.debug.PunchyDebug;
import ru.method.linkenvisuals.punchy.compat.EmfEtfCemCompat;
import ru.method.linkenvisuals.punchy.compat.entityculling.EntityCullingCompat;
import ru.method.linkenvisuals.punchy.config.PunchyConfig;

public final class InHandBlockEntityRenderer {
  private static final float ENCHANT_TABLE_SCALE = 0.52F;
  private static final float ENCHANT_TABLE_Y_OFFSET = -0.15F;
  private static final float ENCHANT_TABLE_Z_OFFSET = 0.05F;
  private static final float ENCHANT_TABLE_TILT_DEG = 45.0F;
  private static final float ENCHANT_BOOK_FLOAT_MAX = 0.65F;
  private static final float ENCHANT_BOOK_RISE_LERP = 0.1F;
  private static final float ENCHANT_BOOK_FALL_LERP = 0.06F;
  private static final int ENCHANT_OPEN_DELAY_TICKS = 20;
  private static final int ENCHANT_REEQUIP_RESET_TICKS = 4;
  private static final float ENCHANT_BOOK_SCALE = 1.25F;
  private static final float BOOK_ATTRACT_X = 0.0F;
  private static final float BOOK_ATTRACT_Y = 0.75F;
  private static final float BOOK_ATTRACT_Z = 0.0F;
  private static final float PISTON_SCALE = 0.62F;
  private static final float PISTON_Y_OFFSET = -0.12F;
  private static final float PISTON_Z_OFFSET = 0.08F;
  private static final float PISTON_EXTEND_DISTANCE = 1.0F;
  private static final float PISTON_FALL_MAX = 0.65F;
  private static final float PISTON_FALL_SPEED_MAX = 0.6F;
  private static final float PISTON_FALL_DISTANCE_MAX = 6.0F;
  private static final float PISTON_FALL_RISE_LERP = 0.08F;
  private static final float PISTON_FALL_DROP_LERP = 0.35F;
  private static final Identifier PARTICLE_ATLAS_ID = SpriteAtlasTexture.PARTICLE_ATLAS_TEXTURE;
  private static final EnumMap<Arm, EnchantingTableBlockEntity> ENCHANT_ENTITIES = new EnumMap<>(Arm.class);
  private static BlockState enchantingState = Blocks.ENCHANTING_TABLE.getDefaultState();
  private static final EnumMap<Arm, InHandBlockEntityRenderer.HeldBookState> ENCHANT_STATES = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, InHandBlockEntityRenderer.HeldPistonState> PISTON_STATES = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Vec3d> HELD_PIVOT_WORLD = new EnumMap<>(Arm.class);
  private static final EnumMap<Arm, Long> HELD_PIVOT_TICK = new EnumMap<>(Arm.class);
  private static final List<InHandBlockEntityRenderer.HandEnchantParticle> HAND_PARTICLES = new ArrayList<>();
  private static long lastParticleUpdateTick = -1L;

  private InHandBlockEntityRenderer() {
  }

  public static boolean renderIfSupported(
    ItemStack stack, ClientPlayerEntity player, Arm arm, MatrixStack poseStack, VertexConsumerProvider buffer, int combinedLight, float partialTicks
  ) {
    if (stack == null || stack.isEmpty() || player == null) {
      return false;
    } else if (stack.isOf(Items.ENCHANTING_TABLE)) {
      return PunchyConfig.disableEnchantingTableModels() ? false : renderEnchantingTable(player, arm, poseStack, buffer, combinedLight, partialTicks);
    } else if (!stack.isOf(Items.PISTON) && !stack.isOf(Items.STICKY_PISTON)) {
      return false;
    } else {
      return PunchyConfig.disablePistonModels() ? false : renderPiston(player, arm, stack, poseStack, buffer, combinedLight);
    }
  }

  private static boolean renderEnchantingTable(
    ClientPlayerEntity player, Arm arm, MatrixStack poseStack, VertexConsumerProvider buffer, int combinedLight, float partialTicks
  ) {
    MinecraftClient mc = MinecraftClient.getInstance();
    Camera camera = mc.gameRenderer.getCamera();
    World level = player.getWorld();
    if (level == null) {
      return false;
    } else {
      EnchantingTableBlockEntity enchantingTableEntity = ensureEnchantingTable(level, player.getBlockPos(), arm != null ? arm : Arm.RIGHT);
      if (enchantingTableEntity == null) {
        return false;
      } else {
        BlockEntityRenderDispatcher dispatcher = mc.getBlockEntityRenderDispatcher();
        dispatcher.configure(level, camera, mc.crosshairTarget);
        BlockEntityRenderer<EnchantingTableBlockEntity> renderer = dispatcher.get(enchantingTableEntity);
        if (renderer == null) {
          return false;
        } else {
          poseStack.push();
          poseStack.translate(0.0F, -0.15F, 0.05F);
          poseStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(45.0F));
          poseStack.scale(0.52F, 0.52F, 0.52F);
          poseStack.translate(-0.5F, -0.5F, -0.5F);
          BlockRenderManager blockRenderer = mc.getBlockRenderManager();
          blockRenderer.renderBlockAsEntity(enchantingState, poseStack, buffer, combinedLight, OverlayTexture.DEFAULT_UV);
          poseStack.push();
          InHandBlockEntityRenderer.HeldBookState state = ENCHANT_STATES.computeIfAbsent(
            arm != null ? arm : Arm.RIGHT, k -> new InHandBlockEntityRenderer.HeldBookState()
          );
          boolean disablePhysics = EmfEtfCemCompat.disableProxyPhysics(EmfEtfCemCompat.ProxyPhysicsTarget.ENCHANTING_TABLE);
          if (disablePhysics) {
            state.bookOffset = 0.0F;
            resetEnchantingBookState(enchantingTableEntity);
          }

          if (state.bookOffset != 0.0F) {
            poseStack.translate(0.0F, state.bookOffset, 0.0F);
          }

          poseStack.translate(0.5F, 0.75F, 0.5F);
          poseStack.scale(1.25F, 1.25F, 1.25F);
          poseStack.translate(-0.5F, -0.75F, -0.5F);
          Vector3f baseTarget = new Vector3f(0.0F, 0.75F, 0.0F);
          Vector3f localTarget = applyParticleProxy(new Vector3f(baseTarget), arm);
          if (PunchyDebug.DEBUG_POSITION_ENABLED && localTarget != null) {
            poseStack.push();
            poseStack.translate(localTarget.x, localTarget.y, localTarget.z);
            renderDebugMarker(buffer, poseStack, combinedLight);
            poseStack.pop();
          }

          Vec3d pivotPos = resolvePoseWorld(poseStack, camera, baseTarget);
          Vector3f targetLocal = localTarget != null ? localTarget : baseTarget;
          if (!disablePhysics) {
            updateEnchantingBook(player, state, enchantingTableEntity, level.getTime(), pivotPos);
            renderHandParticles(buffer, camera, partialTicks, combinedLight, arm, poseStack, targetLocal);
          }

          EntityCullingCompat.withBlockEntityFrustumCullingDisabled(() -> {
            renderer.render(enchantingTableEntity, partialTicks, poseStack, buffer, combinedLight, OverlayTexture.DEFAULT_UV);
            return null;
          });
          poseStack.pop();
          poseStack.pop();
          return true;
        }
      }
    }
  }

  private static boolean renderPiston(
    ClientPlayerEntity player, Arm arm, ItemStack stack, MatrixStack poseStack, VertexConsumerProvider buffer, int combinedLight
  ) {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc == null) {
      return false;
    } else {
      World level = player.getWorld();
      if (level == null) {
        return false;
      } else {
        InHandBlockEntityRenderer.HeldPistonState state = PISTON_STATES.computeIfAbsent(
          arm != null ? arm : Arm.RIGHT, k -> new InHandBlockEntityRenderer.HeldPistonState()
        );
        boolean sticky = stack.isOf(Items.STICKY_PISTON);
        boolean powered = isRedstoneBlock(level.getBlockState(player.getBlockPos().down()));
        boolean disablePhysics = EmfEtfCemCompat.disableProxyPhysics(EmfEtfCemCompat.ProxyPhysicsTarget.PISTON);
        if (disablePhysics) {
          state.extension = 0.0F;
          state.fallOffset = 0.0F;
          state.extended = false;
        } else {
          state.update(player, level, powered, player.isOnGround(), (float)player.fallDistance, (float)player.getVelocity().y);
        }

        boolean showHead = state.extension > 0.01F || state.fallOffset > 0.01F;
        BlockState baseState = (BlockState)((BlockState)(sticky ? Blocks.STICKY_PISTON : Blocks.PISTON)
            .getDefaultState()
            .with(PistonBlock.EXTENDED, showHead))
          .with(PistonBlock.FACING, Direction.UP);
        BlockState headState = (BlockState)((BlockState)Blocks.PISTON_HEAD.getDefaultState().with(PistonHeadBlock.FACING, Direction.UP))
          .with(PistonHeadBlock.TYPE, sticky ? PistonType.STICKY : PistonType.DEFAULT);
        poseStack.push();
        poseStack.translate(0.0F, -0.12F, 0.08F);
        poseStack.scale(0.62F, 0.62F, 0.62F);
        poseStack.translate(-0.5F, -0.5F, -0.5F);
        BlockRenderManager blockRenderer = mc.getBlockRenderManager();
        blockRenderer.renderBlockAsEntity(baseState, poseStack, buffer, combinedLight, OverlayTexture.DEFAULT_UV);
        if (showHead) {
          poseStack.push();
          poseStack.translate(0.0F, state.extension * 1.0F + state.fallOffset, 0.0F);
          blockRenderer.renderBlockAsEntity(headState, poseStack, buffer, combinedLight, OverlayTexture.DEFAULT_UV);
          poseStack.pop();
        }

        poseStack.pop();
        return true;
      }
    }
  }

  private static boolean isRedstoneBlock(BlockState state) {
    return state == null
      ? false
      : state.isOf(Blocks.REDSTONE_BLOCK)
        || state.isOf(Blocks.REDSTONE_TORCH)
        || state.isOf(Blocks.REDSTONE_WALL_TORCH)
        || state.isOf(Blocks.REDSTONE_WIRE)
        || state.isOf(Blocks.REPEATER)
        || state.isOf(Blocks.COMPARATOR)
        || state.isOf(Blocks.LEVER)
        || state.isOf(Blocks.OBSERVER)
        || state.isOf(Blocks.DAYLIGHT_DETECTOR)
        || state.isOf(Blocks.TARGET)
        || state.isOf(Blocks.TRIPWIRE_HOOK)
        || state.isOf(Blocks.NOTE_BLOCK)
        || state.isOf(Blocks.DISPENSER)
        || state.isOf(Blocks.DROPPER)
        || state.isOf(Blocks.HOPPER)
        || state.isOf(Blocks.LIGHTNING_ROD)
        || state.isOf(Blocks.POWERED_RAIL)
        || state.isOf(Blocks.DETECTOR_RAIL)
        || state.isOf(Blocks.ACTIVATOR_RAIL)
        || state.isOf(Blocks.SCULK_SENSOR)
        || state.isOf(Blocks.CALIBRATED_SCULK_SENSOR)
        || state.isIn(BlockTags.BUTTONS)
        || state.isIn(BlockTags.PRESSURE_PLATES);
  }

  private static void updateEnchantingBook(
    ClientPlayerEntity player, InHandBlockEntityRenderer.HeldBookState state, EnchantingTableBlockEntity enchantingTableEntity, long tick, Vec3d pivotPos
  ) {
    state.onSeen(tick);
    state.updateFallPhysics(player.isOnGround(), (float)player.fallDistance, (float)player.getVelocity().y);
    enchantingTableEntity.pageTurningSpeed = enchantingTableEntity.nextPageTurningSpeed;
    enchantingTableEntity.lastBookRotation = enchantingTableEntity.bookRotation;
    enchantingTableEntity.pageAngle = enchantingTableEntity.nextPageAngle;
    float targetOpen = state.shouldOpen(tick) ? 1.0F : 0.0F;
    enchantingTableEntity.nextPageTurningSpeed = MathHelper.lerp(0.18F, enchantingTableEntity.nextPageTurningSpeed, targetOpen);
    enchantingTableEntity.targetBookRotation = 0.0F;
    enchantingTableEntity.bookRotation = 0.0F;
    enchantingTableEntity.lastBookRotation = 0.0F;
    boolean particlesThisTick = false;
    if (state.shouldOpen(tick) && state.lastParticleTick != tick) {
      state.lastParticleTick = tick;
      BlockPos centerPos = player.getBlockPos();

      for (int dx = -2; dx <= 2; dx++) {
        for (int dz = -2; dz <= 2; dz++) {
          if (dx > -2 && dx < 2 && dz == -1) {
            dz = 2;
          }

          if (player.getRandom().nextInt(16) == 0) {
            for (int dy = 0; dy <= 1; dy++) {
              BlockPos shelfPos = centerPos.add(dx, dy, dz);
              if (player.getWorld().getBlockState(shelfPos).isOf(Blocks.BOOKSHELF)
                && player.getWorld().isAir(centerPos.add(dx / 2, dy, dz / 2))) {
                double sX = shelfPos.getX() + player.getRandom().nextDouble();
                double sY = shelfPos.getY() + player.getRandom().nextDouble();
                double sZ = shelfPos.getZ() + player.getRandom().nextDouble();
                spawnHandParticle(pivotPos, new Vec3d(sX, sY, sZ));
                particlesThisTick = true;
              }
            }
          }
        }
      }
    }

    if (state.lastFlipTick != tick) {
      state.lastFlipTick = tick;
      if (particlesThisTick && state.shouldOpen(tick)) {
        enchantingTableEntity.flipRandom = enchantingTableEntity.flipRandom + (player.getRandom().nextFloat() - 0.5F) * 0.6F;
      } else {
        enchantingTableEntity.flipRandom *= 0.6F;
      }

      float delta = enchantingTableEntity.flipRandom - enchantingTableEntity.nextPageAngle;
      enchantingTableEntity.flipTurn += delta * 0.4F;
      enchantingTableEntity.flipTurn *= 0.9F;
      enchantingTableEntity.nextPageAngle = enchantingTableEntity.nextPageAngle + enchantingTableEntity.flipTurn;
    }

    enchantingTableEntity.ticks++;
  }

  private static void resetEnchantingBookState(EnchantingTableBlockEntity enchantingTableEntity) {
    if (enchantingTableEntity != null) {
      enchantingTableEntity.nextPageTurningSpeed = 0.0F;
      enchantingTableEntity.pageTurningSpeed = 0.0F;
      enchantingTableEntity.bookRotation = 0.0F;
      enchantingTableEntity.lastBookRotation = 0.0F;
      enchantingTableEntity.nextPageAngle = 0.0F;
      enchantingTableEntity.pageAngle = 0.0F;
      enchantingTableEntity.flipTurn = 0.0F;
      enchantingTableEntity.flipRandom = 0.0F;
      enchantingTableEntity.targetBookRotation = 0.0F;
      enchantingTableEntity.ticks = 0;
    }
  }

  private static EnchantingTableBlockEntity ensureEnchantingTable(World level, BlockPos desiredPos, Arm arm) {
    if (desiredPos == null) {
      desiredPos = BlockPos.ORIGIN;
    }

    if (arm == null) {
      arm = Arm.RIGHT;
    }

    EnchantingTableBlockEntity current = ENCHANT_ENTITIES.get(arm);
    if (current == null) {
      enchantingState = Blocks.ENCHANTING_TABLE.getDefaultState();
      current = new EnchantingTableBlockEntity(desiredPos, enchantingState);
      ENCHANT_ENTITIES.put(arm, current);
    } else if (!desiredPos.equals(current.getPos())) {
      enchantingState = Blocks.ENCHANTING_TABLE.getDefaultState();
      EnchantingTableBlockEntity next = new EnchantingTableBlockEntity(desiredPos, enchantingState);
      next.ticks = current.ticks;
      next.nextPageAngle = current.nextPageAngle;
      next.pageAngle = current.pageAngle;
      next.flipRandom = current.flipRandom;
      next.flipTurn = current.flipTurn;
      next.nextPageTurningSpeed = current.nextPageTurningSpeed;
      next.pageTurningSpeed = current.pageTurningSpeed;
      next.bookRotation = current.bookRotation;
      next.lastBookRotation = current.lastBookRotation;
      next.targetBookRotation = current.targetBookRotation;
      current = next;
      ENCHANT_ENTITIES.put(arm, next);
    }

    current.setWorld(level);
    return current;
  }

  public static void updateHeldPivot(ClientPlayerEntity player, Arm arm, MatrixStack poseStack) {
    if (player != null && poseStack != null && player.getWorld() != null) {
      if (arm == null) {
        arm = Arm.RIGHT;
      }

      Camera camera = MinecraftClient.getInstance().gameRenderer.getCamera();
      Vec3d worldPos = resolvePoseWorld(poseStack, camera);
      if (worldPos != null) {
        HELD_PIVOT_WORLD.put(arm, worldPos);
        HELD_PIVOT_TICK.put(arm, player.getWorld().getTime());
      }
    }
  }

  private static Vec3d getHeldPivotWorld(Arm arm, long tick) {
    if (arm == null) {
      arm = Arm.RIGHT;
    }

    Vec3d stored = HELD_PIVOT_WORLD.get(arm);
    if (stored == null) {
      return null;
    } else {
      Long lastTick = HELD_PIVOT_TICK.get(arm);
      return lastTick != null && lastTick == tick ? stored : stored;
    }
  }

  private static Vec3d resolvePoseWorld(MatrixStack poseStack, Camera camera) {
    if (poseStack != null && camera != null) {
      Matrix4f pose = new Matrix4f(poseStack.peek().getPositionMatrix());
      Vector4f center = new Vector4f(0.0F, 0.0F, 0.0F, 1.0F);
      pose.transform(center);
      Vector3f viewOffset = new Vector3f(center.x(), center.y(), center.z());
      viewOffset.rotate(camera.getRotation());
      return camera.getPos().add(viewOffset.x(), viewOffset.y(), viewOffset.z());
    } else {
      return null;
    }
  }

  private static Vec3d resolvePoseWorld(MatrixStack poseStack, Camera camera, Vector3f local) {
    if (poseStack != null && camera != null && local != null) {
      Matrix4f pose = new Matrix4f(poseStack.peek().getPositionMatrix());
      Vector4f point = new Vector4f(local.x, local.y, local.z, 1.0F);
      pose.transform(point);
      Vector3f viewOffset = new Vector3f(point.x(), point.y(), point.z());
      viewOffset.rotate(camera.getRotation());
      return camera.getPos().add(viewOffset.x(), viewOffset.y(), viewOffset.z());
    } else {
      return null;
    }
  }

  private static Vector3f applyParticleProxy(Vector3f base, Arm arm) {
    if (base == null) {
      return null;
    } else {
      boolean left = arm == Arm.LEFT;
      EnchantParticleProxyTuning.Profile profile = EnchantParticleProxyTuning.get(EnchantParticleProxyTuning.Kind.BOOK, left);
      if (profile == null) {
        return base;
      } else {
        Matrix4f transform = new Matrix4f()
          .scale(profile.scale)
          .rotateX((float)Math.toRadians(profile.rotX))
          .rotateY((float)Math.toRadians(profile.rotY))
          .rotateZ((float)Math.toRadians(profile.rotZ))
          .translate(profile.offX, profile.offY, profile.offZ);
        Vector4f point = new Vector4f(base.x, base.y, base.z, 1.0F);
        transform.transform(point);
        return new Vector3f(point.x, point.y, point.z);
      }
    }
  }

  private static void renderDebugMarker(VertexConsumerProvider buffer, MatrixStack poseStack, int combinedLight) {
    MinecraftClient mc = MinecraftClient.getInstance();
    if (mc != null) {
      poseStack.push();
      poseStack.scale(0.15F, 0.15F, 0.15F);
      poseStack.translate(-0.5F, -0.5F, -0.5F);
      BlockRenderManager blockRenderer = mc.getBlockRenderManager();
      blockRenderer.renderBlockAsEntity(Blocks.RED_CONCRETE.getDefaultState(), poseStack, buffer, combinedLight, OverlayTexture.DEFAULT_UV);
      poseStack.pop();
    }
  }

  private static void spawnHandParticle(Vec3d pivotPos, Vec3d shelfPos) {
    if (pivotPos != null && shelfPos != null) {
      int lifetime = 30 + (int)(Math.random() * 10.0);
      HAND_PARTICLES.add(new InHandBlockEntityRenderer.HandEnchantParticle(shelfPos, lifetime));
    }
  }

  private static void tickHandParticles(long tick) {
    if (tick != lastParticleUpdateTick) {
      lastParticleUpdateTick = tick;
      Iterator<InHandBlockEntityRenderer.HandEnchantParticle> it = HAND_PARTICLES.iterator();

      while (it.hasNext()) {
        InHandBlockEntityRenderer.HandEnchantParticle p = it.next();
        p.age++;
        if (p.age >= p.lifetime) {
          it.remove();
        }
      }
    }
  }

  private static void renderHandParticles(
    VertexConsumerProvider buffer, Camera camera, float partialTicks, int combinedLight, Arm arm, MatrixStack poseStack, Vector3f targetLocal
  ) {
    if (camera != null && buffer != null) {
      long tick = MinecraftClient.getInstance().world != null ? MinecraftClient.getInstance().world.getTime() : -1L;
      if (tick >= 0L) {
        tickHandParticles(tick);
      }

      if (!HAND_PARTICLES.isEmpty()) {
        if (poseStack != null && targetLocal != null) {
          Matrix4f localToView = new Matrix4f(poseStack.peek().getPositionMatrix());
          Matrix4f viewToLocal = new Matrix4f(localToView).invert();
          Quaternionf invLocalRot = localToView.getNormalizedRotation(new Quaternionf()).invert();
          Quaternionf invCam = new Quaternionf(camera.getRotation()).invert();
          Vec3d camPos = camera.getPos();

          for (InHandBlockEntityRenderer.HandEnchantParticle p : HAND_PARTICLES) {
            Sprite sprite = getGlyphSprite(p.spriteId);
            if (sprite != null) {
              float age = p.age + partialTicks;
              float t = age / p.lifetime;
              t = MathHelper.clamp(t, 0.0F, 1.0F);
              float inv = 1.0F - t;
              float curve = 1.0F - inv;
              curve *= curve;
              curve *= curve;
              Vec3d shelfDelta = p.shelf.subtract(camPos);
              Vector3f shelfView = new Vector3f((float)shelfDelta.x, (float)shelfDelta.y, (float)shelfDelta.z);
              shelfView.rotate(invCam);
              Vector4f shelfLocal4 = new Vector4f(shelfView.x, shelfView.y, shelfView.z, 1.0F);
              viewToLocal.transform(shelfLocal4);
              Vector3f shelfLocal = new Vector3f(shelfLocal4.x, shelfLocal4.y, shelfLocal4.z);
              Vector3f deltaLocal = new Vector3f(shelfLocal).sub(targetLocal);
              float x = targetLocal.x + deltaLocal.x * inv;
              float y = targetLocal.y + deltaLocal.y * inv - curve * 1.2F;
              float z = targetLocal.z + deltaLocal.z * inv;
              poseStack.push();
              poseStack.translate(x, y, z);
              poseStack.multiply(invLocalRot);
              renderParticleQuad(buffer, poseStack, sprite, 0.04F, 15728880);
              poseStack.pop();
            }
          }
        }
      }
    }
  }

  private static void renderParticleQuad(VertexConsumerProvider buffer, MatrixStack poseStack, Sprite sprite, float size, int packedLight) {
    float half = size * 0.5F;
    float u0 = sprite.getMinU();
    float u1 = sprite.getMaxU();
    float v0 = sprite.getMinV();
    float v1 = sprite.getMaxV();
    VertexConsumer consumer = buffer.getBuffer(RenderLayer.getEntityTranslucent(SpriteAtlasTexture.PARTICLE_ATLAS_TEXTURE));
    Entry pose = poseStack.peek();
    consumer.vertex(pose.getPositionMatrix(), -half, -half, 0.0F)
      .color(255, 255, 255, 255)
      .texture(u0, v1)
      .overlay(OverlayTexture.DEFAULT_UV)
      .light(packedLight)
      .normal(pose, 0.0F, 0.0F, 1.0F);
    consumer.vertex(pose.getPositionMatrix(), half, -half, 0.0F)
      .color(255, 255, 255, 255)
      .texture(u1, v1)
      .overlay(OverlayTexture.DEFAULT_UV)
      .light(packedLight)
      .normal(pose, 0.0F, 0.0F, 1.0F);
    consumer.vertex(pose.getPositionMatrix(), half, half, 0.0F)
      .color(255, 255, 255, 255)
      .texture(u1, v0)
      .overlay(OverlayTexture.DEFAULT_UV)
      .light(packedLight)
      .normal(pose, 0.0F, 0.0F, 1.0F);
    consumer.vertex(pose.getPositionMatrix(), -half, half, 0.0F)
      .color(255, 255, 255, 255)
      .texture(u0, v0)
      .overlay(OverlayTexture.DEFAULT_UV)
      .light(packedLight)
      .normal(pose, 0.0F, 0.0F, 1.0F);
  }

  private static Sprite getGlyphSprite(Identifier id) {
    if (id == null) {
      return null;
    } else {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc == null) {
        return null;
      } else {
        Function<Identifier, Sprite> atlas = mc.getSpriteAtlas(PARTICLE_ATLAS_ID);
        if (atlas == null) {
          return null;
        } else {
          Sprite missing = atlas.apply(MissingSprite.getMissingSpriteId());
          Sprite sprite = atlas.apply(id);
          if (sprite != null && sprite != missing) {
            return sprite;
          } else {
            Identifier fallback = Identifier.of("minecraft", "enchanted_hit");
            Sprite fallbackSprite = atlas.apply(fallback);
            return fallbackSprite != null && fallbackSprite != missing ? fallbackSprite : null;
          }
        }
      }
    }
  }

  private static Identifier randomGlyphId() {
    int idx = (int)(Math.random() * 26.0);
    char letter = (char)(97 + idx);
    return Identifier.of("minecraft", "sga_" + letter);
  }

  private static final class HandEnchantParticle {
    private final Vec3d shelf;
    private final int lifetime;
    private final Identifier spriteId;
    private int age;

    private HandEnchantParticle(Vec3d shelf, int lifetime) {
      this.shelf = shelf;
      this.lifetime = lifetime;
      this.spriteId = InHandBlockEntityRenderer.randomGlyphId();
    }
  }

  private static final class HeldBookState {
    private long lastEquipTick;
    private long lastSeenTick;
    private long lastParticleTick;
    private float bookOffset;
    private boolean wasOnGround = true;
    private long lastFlipTick = -9223372036854775808L;

    private HeldBookState() {
    }

    private void onSeen(long tick) {
      if (tick - this.lastSeenTick > 4L) {
        this.lastEquipTick = tick;
      }

      this.lastSeenTick = tick;
    }

    private boolean shouldOpen(long tick) {
      return tick - this.lastEquipTick >= 20L;
    }

    private void updateFallPhysics(boolean onGround, float fallDistance, float deltaY) {
      float targetOffset = 0.0F;
      if (!onGround) {
        float fallSpeed = MathHelper.clamp(-deltaY, 0.0F, 0.3F);
        float speedFactor = fallSpeed / 0.3F;
        float distanceFactor = MathHelper.clamp(fallDistance / 2.0F, 0.0F, 1.0F);
        targetOffset = 0.65F * MathHelper.clamp(speedFactor + distanceFactor * 0.75F, 0.0F, 1.0F);
      }

      float lerp = targetOffset > this.bookOffset ? 0.1F : 0.06F;
      this.bookOffset = MathHelper.lerp(lerp, this.bookOffset, targetOffset);
      this.wasOnGround = onGround;
    }
  }

  private static final class HeldPistonState {
    private boolean extended;
    private float extension;
    private float fallOffset;
    private long lastUpdateTime = System.nanoTime();

    private HeldPistonState() {
    }

    private void update(ClientPlayerEntity player, World level, boolean powered, boolean onGround, float fallDistance, float deltaY) {
      if (player != null && level != null) {
        long now = System.nanoTime();
        float dt = (float)(now - this.lastUpdateTime) / 1.0E9F;
        this.lastUpdateTime = now;
        if (!(dt <= 0.0F)) {
          if (dt > 0.1F) {
            dt = 0.1F;
          }

          float tickLerp = dt * 20.0F;
          float extendLerp = 1.0F - (float)Math.pow(0.25, tickLerp);
          float riseLerp = 1.0F - (float)Math.pow(0.9200000166893005, tickLerp);
          float dropLerp = 1.0F - (float)Math.pow(0.6499999761581421, tickLerp);
          float target = powered ? 0.95F : 0.0F;
          this.extension = MathHelper.lerp(extendLerp, this.extension, target);
          float targetFall = 0.0F;
          if (!onGround) {
            float fallSpeed = MathHelper.clamp(-deltaY, 0.0F, 0.6F);
            float speedFactor = fallSpeed / 0.6F;
            float distanceFactor = MathHelper.clamp(fallDistance / 6.0F, 0.0F, 1.0F);
            targetFall = 0.65F * Math.max(speedFactor, distanceFactor) * 1.15F;
          }

          float lerp = targetFall > this.fallOffset ? riseLerp : dropLerp;
          if (onGround && this.fallOffset > 0.0F && targetFall == 0.0F) {
            lerp = Math.min(1.0F, lerp * 1.5F);
          }

          this.fallOffset = MathHelper.lerp(lerp, this.fallOffset, targetFall);
          if (powered != this.extended) {
            this.extended = powered;
            float volume = 0.3F;
            float pitch = powered ? 0.7F : 0.6F;
            level.playSound(
              player.getX(),
              player.getY(),
              player.getZ(),
              powered ? SoundEvents.BLOCK_PISTON_EXTEND : SoundEvents.BLOCK_PISTON_CONTRACT,
              SoundCategory.BLOCKS,
              volume,
              pitch,
              false
            );
          }
        }
      }
    }
  }
}
