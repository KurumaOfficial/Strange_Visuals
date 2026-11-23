package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.ItemPhysicModule;
import kotakbaz.rain.render.access.ViewModelTransformAccess;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory.Context;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import net.minecraft.client.render.model.json.Transformation;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.ItemEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.random.Random;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntityRenderer.class)
public abstract class MixinItemEntityRenderer
        extends EntityRenderer<ItemEntity, ItemEntityRenderState> {
    @Unique private static final float rain$rotationStep = 0.25F;
    @Unique private static final double rain$uniqueOffsetStep = 0.007957747154594767;
    @Shadow private Random random;

    @Unique
    private void rain$renderFlatFacingCamera(
            ItemEntityRenderState itementityrenderstate,
            MatrixStack matrixstack,
            OrderedRenderCommandQueue orderedrendercommandqueue) {
        Box box = itementityrenderstate.itemRenderState.getModelBoundingBox();
        float f =
                MathHelper.sin(
                                        itementityrenderstate.age / 10.0F
                                                + itementityrenderstate.uniqueOffset)
                                * 0.1F
                        + 0.1F;
        float f1 = (float) (-box.minY + 0.0625);
        matrixstack.push();
        matrixstack.translate(0.0F, f + f1, 0.0F);
        if (this.dispatcher.camera != null) {
            matrixstack.multiply(this.dispatcher.camera.getRotation());
        }

        ItemEntityRenderer.render(
                matrixstack,
                orderedrendercommandqueue,
                itementityrenderstate.light,
                itementityrenderstate,
                this.random,
                box);
        matrixstack.pop();
    }

    protected MixinItemEntityRenderer(Context context) {
        super(context);
    }

    @Inject(method = "updateRenderState", at = @At("TAIL"))
    private void rain$updatePhysicsState(
            ItemEntity itementity,
            ItemEntityRenderState itementityrenderstate,
            float f,
            CallbackInfo callbackinfo) {
        if (ItemPhysicModule.INSTANCE.isPhysicsMode()
                && !itementityrenderstate.itemRenderState.isEmpty()) {
            ViewModelTransformAccess viewModelTransformAccess =
                    (ViewModelTransformAccess) itementityrenderstate;
            viewModelTransformAccess.rain$setBlock(
                    this.rain$isBlockItem(itementityrenderstate.itemRenderState));
            this.rain$updateRotation(itementity, viewModelTransformAccess.rain$isBlock());
            viewModelTransformAccess.rain$setAdditionalOffset(
                    this.rain$hasAdditionalOffset(itementity));
            viewModelTransformAccess.rain$setXRot(itementity.getPitch());
            viewModelTransformAccess.rain$setYRot(itementity.getYaw());
        }
    }

    @Unique
    private boolean rain$hasAdditionalOffset(ItemEntity itementity) {
        BlockPos blockpos = itementity.getBlockPos();
        BlockState blockstate = itementity.getEntityWorld().getBlockState(blockpos);
        BlockState blockstate1 = itementity.getEntityWorld().getBlockState(blockpos.down());
        return this.rain$requiresOffset(blockstate) || this.rain$requiresOffset(blockstate1);
    }

    @Unique
    private boolean rain$isBlockItem(ItemRenderState itemrenderstate) {
        return itemrenderstate.isSideLit();
    }

    @Unique
    private int rain$getModelCount(int i) {
        if (i > 48) {
            return 5;
        } else if (i > 32) {
            return 4;
        } else if (i > 16) {
            return 3;
        } else {
            return i > 1 ? 2 : 1;
        }
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void rain$renderCustomMode(
            ItemEntityRenderState itementityrenderstate,
            MatrixStack matrixstack,
            OrderedRenderCommandQueue orderedrendercommandqueue,
            CameraRenderState camerarenderstate,
            CallbackInfo callbackinfo) {
        if (!itementityrenderstate.itemRenderState.isEmpty()) {
            if (ItemPhysicModule.INSTANCE.is2DMode()) {
                this.rain$renderFlatFacingCamera(
                        itementityrenderstate, matrixstack, orderedrendercommandqueue);
                super.render(
                        itementityrenderstate,
                        matrixstack,
                        orderedrendercommandqueue,
                        camerarenderstate);
                callbackinfo.cancel();
            } else if (ItemPhysicModule.INSTANCE.isPhysicsMode()) {
                if (this.rain$renderPhysics(
                        itementityrenderstate, matrixstack, orderedrendercommandqueue)) {
                    super.render(
                            itementityrenderstate,
                            matrixstack,
                            orderedrendercommandqueue,
                            camerarenderstate);
                    callbackinfo.cancel();
                }
            }
        }
    }

    @Unique
    private boolean rain$requiresOffset(BlockState blockstate) {
        return blockstate.isOf(Blocks.SNOW)
                || blockstate.isOf(Blocks.SOUL_SAND)
                || blockstate.isOf(Blocks.MUD);
    }

    @Unique
    private void rain$updateRotation(ItemEntity itementity, boolean flag) {
        MinecraftClient minecraftclient = MinecraftClient.getInstance();
        float f = minecraftclient.getRenderTickCounter().getDynamicDeltaTicks() * 0.25F;
        if (minecraftclient.isPaused()) {
            f = 0.0F;
        }

        if (flag) {
            if (!itementity.isOnGround()) {
                itementity.setPitch(itementity.getPitch() + f * 2.0F);
            }
        } else if (itementity.isOnGround()) {
            itementity.setPitch(0.0F);
        } else {
            itementity.setPitch(itementity.getPitch() + f * 2.0F);
        }
    }

    @Unique
    private boolean rain$renderPhysics(
            ItemEntityRenderState itementityrenderstate,
            MatrixStack matrixstack,
            OrderedRenderCommandQueue orderedrendercommandqueue) {
        if (itementityrenderstate.age < 1.0F) {
            return false;
        }

        LayerRenderState layerrenderstate =
                ((ItemRenderStateAccessor) itementityrenderstate.itemRenderState)
                        .rain$callGetFirstLayer();
        if (layerrenderstate == null) {
            return false;
        }

        Transformation transformation =
                ((ItemRenderStateLayerAccessor) layerrenderstate).rain$getTransform();
        if (transformation == null) {
            return false;
        }

        ViewModelTransformAccess viewModelTransformAccess =
                (ViewModelTransformAccess) itementityrenderstate;
        int i = itementityrenderstate.renderedAmount;
        boolean flag = viewModelTransformAccess.rain$isBlock();
        matrixstack.push();
        this.random.setSeed(itementityrenderstate.seed);
        matrixstack.multiply(RotationAxis.POSITIVE_X.rotation((float) (Math.PI / 2)));
        matrixstack.multiply(
                RotationAxis.POSITIVE_Z.rotation(viewModelTransformAccess.rain$getYRot()));
        if (itementityrenderstate.age != 0.0F) {
            if (flag) {
                matrixstack.translate(0.0, -0.2, -0.08);
            } else if (viewModelTransformAccess.rain$hasAdditionalOffset()) {
                matrixstack.translate(
                        0.0,
                        0.0,
                        -0.14 - itementityrenderstate.uniqueOffset * 0.007957747154594767);
            } else {
                matrixstack.translate(
                        0.0,
                        0.0,
                        -0.04 - itementityrenderstate.uniqueOffset * 0.007957747154594767);
            }

            double d0 = transformation.scale().y();
            if (flag) {
                matrixstack.translate(0.0, d0, 0.0);
            }

            matrixstack.multiply(
                    RotationAxis.POSITIVE_Y.rotation(viewModelTransformAccess.rain$getXRot()));
            if (flag) {
                matrixstack.translate(0.0, -d0, 0.0);
            }
        }

        if (!flag) {
            matrixstack.translate(0.0F, 0.0F, -0.09375F * (i - 1) * 0.5F);
        }

        float f5 = transformation.scale().x();
        float f = transformation.scale().y();
        float f1 = transformation.scale().z();

        for (int j = 0; j < i; j++) {
            matrixstack.push();
            if (j > 0 && flag) {
                float f2 = (this.random.nextFloat() * 2.0F - 1.0F) * f5;
                float f3 = (this.random.nextFloat() * 2.0F - 1.0F) * f;
                float f4 = (this.random.nextFloat() * 2.0F - 1.0F) * f1;
                matrixstack.translate(f2, f3, f4);
            }

            itementityrenderstate.itemRenderState.render(
                    matrixstack,
                    orderedrendercommandqueue,
                    itementityrenderstate.light,
                    OverlayTexture.DEFAULT_UV,
                    itementityrenderstate.outlineColor);
            matrixstack.pop();
            if (!flag) {
                matrixstack.translate(0.0F, 0.0F, 0.09375F * f1);
            }
        }

        matrixstack.pop();
        return true;
    }
}
