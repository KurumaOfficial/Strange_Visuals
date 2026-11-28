package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.ItemEntityRenderer;
import net.minecraft.client.renderer.entity.state.ItemClusterRenderState;
import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.jV;
import pulse.jW;
import pulse.kC;
import pulse.lI;
import pulse.mK;
import pulse.nw;
import ru.pulse.mixin.accessor.ItemRenderStateAccessor;
import ru.pulse.mixin.accessor.LayerRenderStateAccessor;

@Environment(EnvType.CLIENT)
@Mixin({ItemEntityRenderer.class})
public abstract class ItemEntityRendererMixin extends EntityRenderer<ItemEntity, ItemEntityRenderState> {
   @Unique
   private static final float ITEM_THICKNESS = 0.0625F;
   @Unique
   private static final float SPRITE_SIZE = 0.5F;
   @Unique
   private static final float SPRITE_LIFT = 0.02F;
   @Unique
   private static final RandomSource pulse$random = RandomSource.create();
   @Unique
   private static final ThreadLocal<ItemEntityRenderState> pulse$activeState = new ThreadLocal<>();

   protected ItemEntityRendererMixin() {
      super(null);
   }

   @Inject(
      method = {"extractRenderState(Lnet/minecraft/world/entity/item/ItemEntity;Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;F)V"},
      at = {@At("HEAD")}
   )
   private void pulse$captureState(ItemEntity var1, ItemEntityRenderState var2, float var3, CallbackInfo var4) {
      pulse$activeState.set(var2);
   }

   @Inject(
      method = {"extractRenderState(Lnet/minecraft/world/entity/item/ItemEntity;Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;F)V"},
      at = {@At("TAIL")}
   )
   private void pulse$finalizeState(ItemEntity var1, ItemEntityRenderState var2, float var3, CallbackInfo var4) {
      ((jV)var2).pulse$setOnGround(var1.onGround());
      pulse$activeState.set(null);
   }

   @ModifyExpressionValue(
      method = {"extractRenderState(Lnet/minecraft/world/entity/item/ItemEntity;Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;F)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/item/ItemEntity;getItem()Lnet/minecraft/world/item/ItemStack;"
      )}
   )
   private ItemStack pulse$swapToRedShulker(ItemStack var1) {
      ItemEntityRenderState var2 = pulse$activeState.get();
      if (var2 == null) {
         return var1;
      } else {
         lI var3 = kC.aB;
         jV var4 = (jV)var2;
         if (var3 != null && var3.l() && var3.p() && lI.a(var1) && lI.c(var1)) {
            var4.pulse$setShouldScale(true);
            return new ItemStack((ItemLike)Items.DYED_SHULKER_BOX.pick(DyeColor.RED), var1.getCount());
         } else {
            var4.pulse$setShouldScale(false);
            return var1;
         }
      }
   }

   @Inject(
      method = {"submit(Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At("HEAD")}
   )
   private void pulse$scaleNonEmptyShulker(ItemEntityRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      jV var6 = (jV)var1;
      if (var6.pulse$isShouldScale() && (kC.C == null || !kC.C.l())) {
         var2.scale(2.0F, 2.0F, 2.0F);
         var6.pulse$setShouldScale(false);
      }
   }

   @WrapOperation(
      method = {"extractRenderState(Lnet/minecraft/world/entity/item/ItemEntity;Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;F)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;extractItemGroupRenderState(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/client/renderer/item/ItemModelResolver;)V"
      )}
   )
   private void pulse$guiModelFor2D(ItemEntityRenderState var1, Entity var2, ItemStack var3, ItemModelResolver var4, Operation<Void> var5) {
      mK var6 = kC.C;
      if (var6 != null && var6.l() && var6.p()) {
         var4.updateForNonLiving(var1.item, var3, ItemDisplayContext.GUI, var2);
         var1.count = nw.l ? 1 : ItemClusterRenderState.getRenderedAmount(var3.getCount());
         var1.seed = ItemClusterRenderState.getSeedForItemStack(var3);
      } else {
         var5.call(new Object[]{var1, var2, var3, var4});
      }
   }

   @Inject(
      method = {"extractRenderState(Lnet/minecraft/world/entity/item/ItemEntity;Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;F)V"},
      at = {@At("TAIL")}
   )
   private void pulse$capturePhysic(ItemEntity var1, ItemEntityRenderState var2, float var3, CallbackInfo var4) {
      mK var5 = kC.C;
      if (var5 != null && var5.l()) {
         mK.a var6 = ((jW)var1).pulse$getPhysic();
         var6.c(var5.c(pulse$hasDepth(var2.item)));
         ((jV)var2).pulse$setPhysic(var6.a(var3), var6.b(var3));
      }
   }

   @Inject(
      method = {"submit(Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$renderPhysic(ItemEntityRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      mK var6 = kC.C;
      if (var6 != null && var6.l()) {
         var5.cancel();
         if (!var1.item.isEmpty()) {
            jV var7 = (jV)var1;
            pulse$random.setSeed(var1.seed);
            var2.pushPose();
            if (var7.pulse$isShouldScale()) {
               var2.scale(2.0F, 2.0F, 2.0F);
               var7.pulse$setShouldScale(false);
            }

            if (var6.p()) {
               this.pulse$renderSprite(var1, var2, var3, var4);
            } else {
               this.pulse$renderLying(var1, var2, var3);
            }

            var2.popPose();
            super.submit(var1, var2, var3, var4);
         }
      }
   }

   @Unique
   private void pulse$renderLying(ItemEntityRenderState var1, PoseStack var2, SubmitNodeCollector var3) {
      ItemStackRenderState var4 = var1.item;
      ItemTransform var5 = pulse$transformation(var4);
      Vector3fc var6 = var5.scale();
      int var7 = var1.count;
      jV var8 = (jV)var1;
      float var9 = var8.pulse$getPhysicAngle();
      float var10 = var9 * (float) (Math.PI / 180.0);
      float var11 = Math.abs(Mth.sin(var10));
      float var12 = Math.abs(Mth.cos(var10));
      var2.rotate(Axis.YP.rotationDegrees(var8.pulse$getPhysicYaw()));
      if (pulse$hasDepth(var4)) {
         float var13 = 0.5F * (var6.y() * var12 + var6.z() * var11);

         for (int var14 = 0; var14 < var7; var14++) {
            var2.pushPose();
            if (var14 > 0) {
               var2.translate(this.pulse$spread(0.35F * var6.x()), pulse$random.nextFloat() * 0.4F * var6.y(), this.pulse$spread(0.35F * var6.z()));
            }

            var2.translate(0.0F, var13, 0.0F);
            var2.rotate(Axis.XP.rotationDegrees(var9));
            pulse$renderModel(var1, var5, var2, var3);
            var2.popPose();
         }
      } else {
         float var17 = 0.075F * var6.z();
         float var18 = 0.0625F * var6.z() + var17 * (var7 - 1);
         float var15 = 0.5F * (var6.y() * var11 + var18 * var12);
         var2.translate(0.0F, var15, 0.0F);
         var2.rotate(Axis.XP.rotationDegrees(90.0F + var9));

         for (int var16 = 0; var16 < var7; var16++) {
            var2.pushPose();
            if (var16 > 0) {
               var2.translate(this.pulse$spread(0.15F * var6.x()), this.pulse$spread(0.15F * var6.y()), 0.0F);
            }

            var2.translate(0.0F, 0.0F, var17 * (var16 - (var7 - 1) * 0.5F));
            pulse$renderModel(var1, var5, var2, var3);
            var2.popPose();
         }
      }
   }

   @Unique
   private void pulse$renderSprite(ItemEntityRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4) {
      ItemStackRenderState var5 = var1.item;
      int var6 = var1.count;
      var2.translate(0.0F, 0.02F, 0.0F);
      var2.rotate(var4.orientation);
      var2.translate(0.0F, 0.25F, 0.0F);
      var2.rotate(Axis.ZP.rotationDegrees(((jV)var1).pulse$getPhysicAngle()));
      var2.scale(0.5F, 0.5F, 0.5F);

      for (int var7 = 0; var7 < var6; var7++) {
         var2.pushPose();
         if (var7 > 0) {
            var2.translate(this.pulse$spread(0.12F), pulse$random.nextFloat() * 0.12F, -0.08F * var7);
         }

         var5.submit(var2, var3, var1.lightCoords, OverlayTexture.NO_OVERLAY, var1.outlineColor);
         var2.popPose();
      }
   }

   @Unique
   private static void pulse$renderModel(ItemEntityRenderState var0, ItemTransform var1, PoseStack var2, SubmitNodeCollector var3) {
      Vector3fc var4 = var1.translation();
      var2.translate(-var4.x(), -var4.y(), -var4.z());
      var0.item.submit(var2, var3, var0.lightCoords, OverlayTexture.NO_OVERLAY, var0.outlineColor);
   }

   @Unique
   private static ItemTransform pulse$transformation(ItemStackRenderState var0) {
      ItemRenderStateAccessor var1 = (ItemRenderStateAccessor)var0;
      if (var1.pulse$getLayerCount() <= 0) {
         return ItemTransform.NO_TRANSFORM;
      } else {
         ItemTransform var2 = ((LayerRenderStateAccessor)var1.pulse$getLayers()[0]).pulse$getTransform();
         return var2 != null ? var2 : ItemTransform.NO_TRANSFORM;
      }
   }

   @Unique
   private static boolean pulse$hasDepth(ItemStackRenderState var0) {
      return !var0.isEmpty() && (float)var0.getModelBoundingBox().getZsize() > 0.0625F;
   }

   @Unique
   private float pulse$spread(float var1) {
      return (pulse$random.nextFloat() * 2.0F - 1.0F) * var1;
   }
}
