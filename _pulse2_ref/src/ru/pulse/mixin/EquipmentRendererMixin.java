package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.UvMapping;
import net.minecraft.client.resources.model.EquipmentClientInfo.LayerType;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.bJ;
import pulse.bL;
import pulse.bz;
import pulse.kC;
import pulse.mH;
import pulse.mq;
import pulse.mr;
import pulse.ms;
import pulse.rD;

@Mixin({EquipmentLayerRenderer.class})
public class EquipmentRendererMixin {
   @Unique
   private static final double PULSE$BASE_BIAS = 0.06;
   @Unique
   private static final double PULSE$TRIM_BIAS = 0.09;
   @Unique
   private static int pulse$pieceColor;
   @Unique
   private static int pulse$pendingTint;
   @Unique
   private static Identifier pulse$pendingPaint;
   @Unique
   private static int pulse$pendingPaintColor;

   @Unique
   private static float pulse$biasScale(double var0, double var2) {
      double var4 = Math.sqrt(Math.max(var2, 1.0E-4));
      return (float)Math.max(0.5, 1.0 - var0 / Math.max(var4, var0 * 2.0));
   }

   @Unique
   private static int pulse$armorHitColor(int var0) {
      mH var1 = kC.m;
      return var1 != null && var1.r() && rD.a() ? var1.b(var0) : var0;
   }

   @Inject(
      method = {"renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"},
      at = {@At("HEAD")}
   )
   private void pulse$beginArmorPiece(
      LayerType var1,
      ResourceKey<?> var2,
      Model<?> var3,
      Object var4,
      ItemStack var5,
      PoseStack var6,
      SubmitNodeCollector var7,
      int var8,
      Identifier var9,
      int var10,
      int var11,
      CallbackInfo var12
   ) {
      pulse$pieceColor = 0;
      pulse$pendingTint = 0;
      pulse$pendingPaint = null;
      if (var1 == LayerType.HUMANOID || var1 == LayerType.HUMANOID_LEGGINGS || var1 == LayerType.HUMANOID_BABY) {
         pulse$pieceColor = pulse$paintColor(var5);
      }
   }

   @Unique
   private static int pulse$paintColor(ItemStack var0) {
      mq var1 = kC.o;
      if (var1 != null) {
         int var2 = var1.a(var0);
         if (var2 != 0) {
            return var2;
         }
      }

      mr var3 = kC.n;
      return var3 == null ? 0 : var3.a(var0);
   }

   @Inject(
      method = {"renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"},
      at = {@At("RETURN")}
   )
   private void pulse$endArmorPiece(CallbackInfo var1) {
      pulse$pieceColor = 0;
      pulse$pendingTint = 0;
      pulse$pendingPaint = null;
   }

   @ModifyArg(
      method = {"renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"
      )}
   )
   private Identifier pulse$tintTexture(Identifier var1) {
      pulse$pendingTint = 0;
      pulse$pendingPaint = null;
      if (pulse$pieceColor == 0) {
         return var1;
      } else {
         Identifier var2 = ms.a(var1);
         if (var2 == null) {
            return var1;
         } else if (pulse$pieceColor >>> 24 == 255) {
            pulse$pendingTint = pulse$pieceColor;
            return var2;
         } else {
            pulse$pendingPaint = var2;
            pulse$pendingPaintColor = pulse$pieceColor;
            return var1;
         }
      }
   }

   @ModifyArg(
      method = {"renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCullGlint(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"
      )}
   )
   private Identifier pulse$tintGlintTexture(Identifier var1) {
      return this.pulse$tintTexture(var1);
   }

   @WrapOperation(
      method = {"renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/UvMapping;I)V"
      )}
   )
   private void pulse$splitLegs(
      OrderedSubmitNodeCollector var1,
      Model<Object> var2,
      Object var3,
      PoseStack var4,
      RenderType var5,
      int var6,
      int var7,
      int var8,
      UvMapping var9,
      int var10,
      Operation<Void> var11
   ) {
      Identifier var12 = pulse$pendingPaint;
      pulse$pendingPaint = null;
      if (pulse$pendingTint != 0) {
         var8 = pulse$pendingTint;
         pulse$pendingTint = 0;
      }

      var8 = pulse$armorHitColor(var8);
      this.pulse$submitLayer(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
      if (var12 != null) {
         this.pulse$submitLayer(var1, var2, var3, var4, ms.b(var12), var6, var7, pulse$armorHitColor(pulse$pendingPaintColor), var9, var10, var11);
      }
   }

   @Unique
   private void pulse$submitLayer(
      OrderedSubmitNodeCollector var1,
      Model<Object> var2,
      Object var3,
      PoseStack var4,
      RenderType var5,
      int var6,
      int var7,
      int var8,
      UvMapping var9,
      int var10,
      Operation<Void> var11
   ) {
      boolean var12 = pulse$isEmotingPlayer(var3);
      if (var12) {
         double var13 = var3 instanceof AvatarRenderState var15 ? var15.distanceToCameraSq : 1.0;
         float var18 = pulse$biasScale(var9 != null ? 0.09 : 0.06, var13);
         var4.pushPose();
         Matrix4f var16 = var4.last().pose();
         var16.set(new Matrix4f().scaling(var18).mul(var16));
         var11.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10});
         var4.popPose();
      } else {
         var11.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10});
      }

      if (bJ.c() && var2 instanceof HumanoidModel && pulse$isEmotingPlayer(var3) && var3 instanceof AvatarRenderState var17 && bL.c(var17.id)) {
         boolean var14 = bJ.d();
         boolean var19 = var9 != null;
         float[] var20 = bJ.e();
         var1.submitCustomGeometry(var4, var5, (var7x, var8x) -> {
            VertexConsumer var9x = var19 ? var9.wrap(var8x) : var8x;
            bJ.a(var20);
            bJ.a(var7x, var9x, var6, var7, var8, var14, var19);
         });
      }
   }

   @Unique
   private static boolean pulse$isEmotingPlayer(Object var0) {
      if (var0 instanceof AvatarRenderState var1) {
         if (!bz.a().h()) {
            return false;
         } else {
            Minecraft var2 = Minecraft.getInstance();
            if (var2.level == null) {
               return false;
            } else {
               return var2.level.getEntity(var1.id) instanceof AbstractClientPlayer var3 ? bz.a().c(var3) != null : false;
            }
         }
      } else {
         return false;
      }
   }
}
