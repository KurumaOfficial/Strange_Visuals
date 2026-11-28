package ru.pulse.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.QuadInstance;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.math.Axis;
import java.awt.Color;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.effects.SpearAnimations;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState.LayerRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.geometry.ItemQuads;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SwingAnimationType;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.he;
import pulse.kC;
import pulse.lB;
import pulse.mB;
import pulse.nS;
import pulse.nT;
import pulse.nV;
import pulse.oP;
import pulse.pp;
import ru.pulse.mixin.accessor.ItemRenderStateAccessor;
import ru.pulse.mixin.accessor.LayerRenderStateAccessor;

@Environment(EnvType.CLIENT)
@Mixin({FirstPersonHandsAndItemsRenderer.class})
public abstract class HeldItemRendererMixin {
   private static final int PULSE_TRAIL_MAX = 14;
   private static final ArrayDeque<Matrix4f>[] pulse$trail = new ArrayDeque[]{new ArrayDeque(), new ArrayDeque()};

   @Shadow
   protected abstract void renderPlayerArm(PoseStack var1, SubmitNodeCollector var2, int var3, float var4, float var5, HumanoidArm var6, PlayerRenderState var7);

   @Shadow
   protected abstract void renderOneHandedMap(
      PoseStack var1,
      SubmitNodeCollector var2,
      int var3,
      float var4,
      HumanoidArm var5,
      float var6,
      ItemStack var7,
      PlayerRenderState var8,
      FirstPersonHandsAndItemsRenderState var9
   );

   @Shadow
   protected abstract void renderTwoHandedMap(
      PoseStack var1, SubmitNodeCollector var2, int var3, float var4, float var5, float var6, PlayerRenderState var7, FirstPersonHandsAndItemsRenderState var8
   );

   @Shadow
   protected abstract void applyEatTransform(PoseStack var1, float var2, HumanoidArm var3, float var4, int var5);

   @Shadow
   private void applyItemArmAttackTransform(PoseStack var1, HumanoidArm var2, float var3) {
   }

   @Shadow
   private void applyItemArmTransform(PoseStack var1, HumanoidArm var2, float var3) {
   }

   @Shadow
   private void applyBrushTransform(PoseStack var1, float var2, HumanoidArm var3, float var4) {
   }

   @Shadow
   private void swingArm(float var1, PoseStack var2, int var3, HumanoidArm var4) {
   }

   @Inject(
      method = {"applyItemArmAttackTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void applySwingOffset_tr(PoseStack var1, HumanoidArm var2, float var3, CallbackInfo var4) {
      mB var5 = kC.f;
      if (var5 != null && var5.l() && var5.p()) {
         int var10 = var2 == HumanoidArm.RIGHT ? 1 : -1;
         float var11 = var5.g.d() * 10.0F;
         float var12 = Mth.sin(var3 * var3 * (float) Math.PI);
         var1.rotate(Axis.YP.rotationDegrees(var10 * (45.0F + var12 * (-var11 / 4.0F))));
         float var9 = Mth.sin(Mth.sqrt(var3) * (float) Math.PI);
         var1.rotate(Axis.ZP.rotationDegrees(var10 * var9 * -(var11 / 4.0F)));
         var1.rotate(Axis.XP.rotationDegrees(var9 * -var11));
         var1.rotate(Axis.YP.rotationDegrees(var10 * -45.0F));
      } else {
         int var6 = var2 == HumanoidArm.RIGHT ? 1 : -1;
         float var7 = Mth.sin(var3 * var3 * (float) Math.PI);
         var1.rotate(Axis.YP.rotationDegrees(var6 * (45.0F + var7 * -20.0F)));
         float var8 = Mth.sin(Mth.sqrt(var3) * (float) Math.PI);
         var1.rotate(Axis.ZP.rotationDegrees(var6 * var8 * -20.0F));
         var1.rotate(Axis.XP.rotationDegrees(var8 * -80.0F));
         var1.rotate(Axis.YP.rotationDegrees(var6 * -45.0F));
      }

      var4.cancel();
   }

   @Inject(
      method = {"applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void applyEquipOffset_tr(PoseStack var1, HumanoidArm var2, float var3, CallbackInfo var4) {
      mB var5 = kC.f;
      int var6 = var2 == HumanoidArm.RIGHT ? 1 : -1;
      boolean var7 = var2 == Minecraft.getInstance().options.mainHand().get();
      float var8 = var5.l() && var5.p() ? 0.0F : -0.6F;
      var1.translate(var6 * 0.56F, -0.52F + var3 * var8, -0.72F);
      float var9 = var5.c(var7).d();
      var1.scale(var9, var9, var9);
      var1.translate(var5.d(var7).d(), var5.e(var7).d(), var5.f(var7).d());
      var4.cancel();
   }

   @Inject(
      method = {"submitArmWithItem(Lnet/minecraft/client/renderer/state/level/PlayerRenderState;Lnet/minecraft/client/renderer/state/level/FirstPersonHandsAndItemsRenderState;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderFirstPersonItem_tr(
      PlayerRenderState var1,
      FirstPersonHandsAndItemsRenderState var2,
      float var3,
      float var4,
      InteractionHand var5,
      float var6,
      ItemStack var7,
      float var8,
      PoseStack var9,
      SubmitNodeCollector var10,
      int var11,
      CallbackInfo var12
   ) {
      AvatarRenderState var13 = var1.avatarRenderState;
      LocalPlayer var14 = Minecraft.getInstance().player;
      if (!var2.isScoping && var13 != null && var14 != null && !he.a(var14, var5)) {
         boolean var15 = var5 == InteractionHand.MAIN_HAND;
         HumanoidArm var16 = var15 ? var13.mainArm : var13.mainArm.getOpposite();
         mB var17 = kC.f;
         int var18 = var15 ? var2.mainHandUseDuration : var2.offHandUseDuration;
         int var19 = var15 ? var2.mainHandChargeDuration : var2.offHandChargeDuration;
         ItemStackRenderState var20 = var15 ? var2.mainHandRenderState : var2.offHandRenderState;
         boolean var21 = var13.isUsingItem && var2.useItemRemainingTicks > 0 && var13.useItemHand == var5;
         var10 = nT.a(var5, var10);
         var9.pushPose();
         if (var7.isEmpty()) {
            if (var15 && !var13.isInvisible) {
               this.renderPlayerArm(var9, var10, var11, var8, var6, var16, var1);
            }
         } else if (var7.is(Items.FILLED_MAP)) {
            if (var15 && var2.offHandItem.isEmpty()) {
               this.renderTwoHandedMap(var9, var10, var11, var4, var8, var6, var1, var2);
            } else {
               this.renderOneHandedMap(var9, var10, var11, var8, var16, var6, var7, var1, var2);
            }
         } else if (var7.is(Items.CROSSBOW)) {
            boolean var22 = CrossbowItem.isCharged(var7);
            boolean var27 = var16 == HumanoidArm.RIGHT;
            int var28 = var27 ? 1 : -1;
            if (var21) {
               this.applyItemArmTransform(var9, var16, var8);
               var9.translate(var28 * -0.4785682F, -0.094387F, 0.05731531F);
               var9.rotate(Axis.XP.rotationDegrees(-11.935F));
               var9.rotate(Axis.YP.rotationDegrees(var28 * 65.3F));
               var9.rotate(Axis.ZP.rotationDegrees(var28 * -9.785F));
               float var23 = var18 - (var2.useItemRemainingTicks - var3 + 1.0F);
               float var24 = var23 / var19;
               if (var24 > 1.0F) {
                  var24 = 1.0F;
               }

               if (var24 > 0.1F) {
                  float var25 = Mth.sin((var23 - 0.1F) * 1.3F);
                  float var26 = var24 - 0.1F;
                  float var29 = var25 * var26;
                  var9.translate(var29 * 0.0F, var29 * 0.004F, var29 * 0.0F);
               }

               var9.translate(var24 * 0.0F, var24 * 0.0F, var24 * 0.04F);
               var9.scale(1.0F, 1.0F, 1.0F + var24 * 0.2F);
               var9.rotate(Axis.YN.rotationDegrees(var28 * 45.0F));
            } else {
               float var37 = -0.4F * Mth.sin(Mth.sqrt(var6) * (float) Math.PI);
               float var42 = 0.2F * Mth.sin(Mth.sqrt(var6) * (float) (Math.PI * 2));
               float var45 = -0.2F * Mth.sin(var6 * (float) Math.PI);
               var9.translate(var28 * var37, var42, var45);
               this.applyItemArmTransform(var9, var16, var8);
               this.applyItemArmAttackTransform(var9, var16, var6);
               if (var22 && var6 < 0.001F && var15) {
                  var9.translate(var28 * -0.641864F, 0.0F, 0.0F);
                  var9.rotate(Axis.YP.rotationDegrees(var28 * 10.0F));
               }
            }

            ItemDisplayContext var56 = var27 ? ItemDisplayContext.FIRST_PERSON_RIGHT_HAND : ItemDisplayContext.FIRST_PERSON_LEFT_HAND;
            this.renderHandTrail(var17, var20, var56, var9, var10, var5);
            this.renderHandOutline(var20, var56, var9);
            if (var17 == null || !var17.l() || !var17.h.d() || !var17.p.d()) {
               var20.submit(var9, var10, var11, OverlayTexture.NO_OVERLAY, 0);
            }

            this.renderHandShader(var17, var20, var56, var9, var10);
         } else {
            boolean var36 = var16 == HumanoidArm.RIGHT;
            if (var21) {
               int var51 = var36 ? 1 : -1;
               ItemUseAnimation var58 = var7.getUseAnimation();
               if (!var58.hasCustomArmTransform()) {
                  this.applyItemArmTransform(var9, var16, var8);
               }

               switch (var58) {
                  case EAT:
                  case DRINK:
                     this.applyEatTransform(var9, var3, var16, var2.useItemRemainingTicks, var18);
                     this.applyItemArmTransform(var9, var16, var8);
                     break;
                  case BOW:
                     var9.translate(var51 * -0.2785682F, 0.18344387F, 0.15731531F);
                     var9.rotate(Axis.XP.rotationDegrees(-13.935F));
                     var9.rotate(Axis.YP.rotationDegrees(var51 * 35.3F));
                     var9.rotate(Axis.ZP.rotationDegrees(var51 * -9.785F));
                     float var55 = var18 - (var2.useItemRemainingTicks - var3 + 1.0F);
                     float var40 = var55 / 20.0F;
                     var40 = (var40 * var40 + var40 * 2.0F) / 3.0F;
                     if (var40 > 1.0F) {
                        var40 = 1.0F;
                     }

                     if (var40 > 0.1F) {
                        float var44 = Mth.sin((var55 - 0.1F) * 1.3F);
                        float var47 = var40 - 0.1F;
                        float var49 = var44 * var47;
                        var9.translate(var49 * 0.0F, var49 * 0.004F, var49 * 0.0F);
                     }

                     var9.translate(var40 * 0.0F, var40 * 0.0F, var40 * 0.04F);
                     var9.scale(1.0F, 1.0F, 1.0F + var40 * 0.2F);
                     var9.rotate(Axis.YN.rotationDegrees(var51 * 45.0F));
                     break;
                  case TRIDENT:
                     var9.translate(var51 * -0.5F, 0.7F, 0.1F);
                     var9.rotate(Axis.XP.rotationDegrees(-55.0F));
                     var9.rotate(Axis.YP.rotationDegrees(var51 * 35.3F));
                     var9.rotate(Axis.ZP.rotationDegrees(var51 * -9.785F));
                     float var54 = var18 - (var2.useItemRemainingTicks - var3 + 1.0F);
                     float var39 = var54 / 10.0F;
                     if (var39 > 1.0F) {
                        var39 = 1.0F;
                     }

                     if (var39 > 0.1F) {
                        float var43 = Mth.sin((var54 - 0.1F) * 1.3F);
                        float var46 = var39 - 0.1F;
                        float var48 = var43 * var46;
                        var9.translate(var48 * 0.0F, var48 * 0.004F, var48 * 0.0F);
                     }

                     var9.translate(0.0F, 0.0F, var39 * 0.2F);
                     var9.scale(1.0F, 1.0F, 1.0F + var39 * 0.2F);
                     var9.rotate(Axis.YN.rotationDegrees(var51 * 45.0F));
                     break;
                  case SPEAR:
                     var9.translate(var51 * 0.56F, -0.52F, -0.72F);
                     float var53 = var18 - (var2.useItemRemainingTicks - var3 + 1.0F);
                     SpearAnimations.firstPersonUse(var13.ticksSinceKineticHitFeedback, var9, var53, var16, var7);
                     break;
                  case BRUSH:
                     this.applyBrushTransform(var9, var3, var16, var2.useItemRemainingTicks);
                     break;
                  case BUNDLE:
                     this.swingArm(var6, var9, var51, var16);
               }
            } else if (var13.isAutoSpinAttack) {
               this.applyItemArmTransform(var9, var16, var8);
               int var50 = var36 ? 1 : -1;
               var9.translate(var50 * -0.4F, 0.8F, 0.3F);
               var9.rotate(Axis.YP.rotationDegrees(var50 * 65.0F));
               var9.rotate(Axis.ZP.rotationDegrees(var50 * -85.0F));
            } else if (var13.currentSwing != null && var13.currentSwing.hand() == var5 && var13.currentSwing.animation().type() != SwingAnimationType.WHACK) {
               this.applyItemArmTransform(var9, var16, var8);
               if (var13.currentSwing.animation().type() == SwingAnimationType.STAB) {
                  SpearAnimations.firstPersonAttack(var6, var9, var36 ? 1 : -1, var16);
               }
            } else {
               float var57 = -0.4F * Mth.sin(Mth.sqrt(var6) * (float) Math.PI);
               float var52 = 0.2F * Mth.sin(Mth.sqrt(var6) * (float) (Math.PI * 2));
               float var38 = -0.2F * Mth.sin(var6 * (float) Math.PI);
               int var30 = var36 ? 1 : -1;
               if (var17 == null || !var17.l() || var17.c.b("Без анимации")) {
                  var9.translate(var30 * var57, var52, var38);
               }

               this.applyItemArmTransform(var9, var16, var8);
               boolean var31 = var5 == InteractionHand.MAIN_HAND;
               if (var17 == null || !var17.l() || !var31) {
                  this.applyItemArmAttackTransform(var9, var16, var6);
               } else if (var17.c.b("Без анимации")) {
                  this.applyItemArmAttackTransform(var9, var16, var6);
               } else if (var17.p()) {
                  var17.a(var9, var6, () -> this.applyItemArmAttackTransform(var9, var16, var6), var16 != Minecraft.getInstance().options.mainHand().get());
               } else {
                  this.applyItemArmAttackTransform(var9, var16, var6);
               }
            }

            ItemDisplayContext var59 = var36 ? ItemDisplayContext.FIRST_PERSON_RIGHT_HAND : ItemDisplayContext.FIRST_PERSON_LEFT_HAND;
            this.renderHandTrail(var17, var20, var59, var9, var10, var5);
            this.renderHandOutline(var20, var59, var9);
            if (var17 == null || !var17.l() || !var17.h.d() || !var17.p.d()) {
               int var60 = this.maceHandTint(var7);
               if (var60 != 0) {
                  lB.b(var60);

                  try {
                     var20.submit(var9, var10, var11, OverlayTexture.NO_OVERLAY, 0);
                  } finally {
                     lB.b(0);
                  }
               } else {
                  var20.submit(var9, var10, var11, OverlayTexture.NO_OVERLAY, 0);
               }
            }

            this.renderHandShader(var17, var20, var59, var9, var10);
         }

         var9.popPose();
         nT.c();
         var12.cancel();
      } else {
         var12.cancel();
      }
   }

   @Inject(
      method = {"submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/PlayerRenderState;Lnet/minecraft/client/renderer/state/level/FirstPersonHandsAndItemsRenderState;)V"},
      at = {@At("HEAD")}
   )
   private void pulse$beginHands(
      float var1, PoseStack var2, SubmitNodeCollector var3, PlayerRenderState var4, FirstPersonHandsAndItemsRenderState var5, CallbackInfo var6
   ) {
      nT.b();
      pp.d();
      AvatarRenderState var7 = var4.avatarRenderState;
      LocalPlayer var8 = Minecraft.getInstance().player;
      int var9 = var7 != null
         ? var7.lightCoords
         : (var8 != null ? Minecraft.getInstance().getEntityRenderDispatcher().getPackedLightCoords(var8, var1) : 15728880);
      he.a((FirstPersonHandsAndItemsRenderer)this, var8, var1, var2, var3, var9);
   }

   @Inject(
      method = {"submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/PlayerRenderState;Lnet/minecraft/client/renderer/state/level/FirstPersonHandsAndItemsRenderState;)V"},
      at = {@At("RETURN")}
   )
   private void pulse$finishHands(
      float var1, PoseStack var2, SubmitNodeCollector var3, PlayerRenderState var4, FirstPersonHandsAndItemsRenderState var5, CallbackInfo var6
   ) {
      nT.e();
      pp.f();
   }

   private int maceHandTint(ItemStack var1) {
      lB var2 = kC.ag;
      if (var2 != null && var2.l() && var2.s() && var2.a(var1)) {
         Color var3 = var2.a(var2.r());
         return 0xFF000000 | var3.getRed() << 16 | var3.getGreen() << 8 | var3.getBlue();
      } else {
         return 0;
      }
   }

   private void renderHandShader(mB var1, ItemStackRenderState var2, ItemDisplayContext var3, PoseStack var4, SubmitNodeCollector var5) {
      if (var1 != null && var1.l() && var1.h.d()) {
         if (!var2.isEmpty()) {
            String var6 = var1.j.d();
            Color var7 = var1.r();
            float var8 = var7.getRed() / 255.0F;
            float var9 = var7.getGreen() / 255.0F;
            float var10 = var7.getBlue() / 255.0F;
            float var11 = var1.o.d();
            long var12 = (long)(System.currentTimeMillis() * 0.2 * var1.n.d()) & 65535L;
            int var14 = (int)(var12 & 255L);
            int var15 = (int)(var12 >> 8 & 255L);
            int var16 = var14 & 65535 | (var15 & 65535) << 16;
            boolean var17 = var3.leftHand();
            ItemRenderStateAccessor var18 = (ItemRenderStateAccessor)var2;
            LayerRenderState[] var19 = var18.pulse$getLayers();
            int var20 = var18.pulse$getLayerCount();

            for (int var21 = 0; var21 < var20; var21++) {
               LayerRenderState var22 = var19[var21];
               if (var22 != null) {
                  LayerRenderStateAccessor var23 = (LayerRenderStateAccessor)var22;
                  ItemQuads var24 = var23.pulse$getQuads();
                  List var25 = var24 != null ? var24.all() : List.of();
                  if (!var25.isEmpty()) {
                     Map var26 = groupByAtlas(var25);
                     var4.pushPose();
                     applyLayerTransform(var23, var17, var4.last());

                     for (Entry var28 : var26.entrySet()) {
                        RenderType var29 = nV.a(var6, (Identifier)var28.getKey());
                        if (oP.b(var29.pipeline()) != null) {
                           List var30 = (List)var28.getValue();
                           var5.submitCustomGeometry(var4, var29, (var6x, var7x) -> {
                              QuadInstance var8x = new QuadInstance();

                              for (BakedQuad var10x : var30) {
                                 nS.a(var7x, var6x, var10x, var8x, var8, var9, var10, var11, var16, OverlayTexture.NO_OVERLAY);
                              }
                           });
                        }
                     }

                     var4.popPose();
                  }
               }
            }
         }
      }
   }

   private void renderHandTrail(mB var1, ItemStackRenderState var2, ItemDisplayContext var3, PoseStack var4, SubmitNodeCollector var5, InteractionHand var6) {
      ArrayDeque var7 = pulse$trail[var6.ordinal()];
      if (var1 != null && var1.l() && var1.k.d() && !var2.isEmpty()) {
         if (!var7.isEmpty()) {
            Color var8 = var1.r();
            float var9 = var8.getRed() / 255.0F;
            float var10 = var8.getGreen() / 255.0F;
            float var11 = var8.getBlue() / 255.0F;
            float var12 = var1.m.d();
            float var13 = var1.l.d();
            boolean var14 = var3.leftHand();
            Matrix4f[] var15 = var7.toArray(new Matrix4f[0]);

            for (int var16 = var15.length - 1; var16 >= 0; var16--) {
               float var17 = var12 * (float)Math.pow(var13, var16 + 1);
               if (!(var17 < 0.02F)) {
                  if (var17 > 1.0F) {
                     var17 = 1.0F;
                  }

                  this.renderHandTrailGhost(var2, var15[var16], var14, var5, var9, var10, var11, var17);
               }
            }
         }

         var7.addFirst(new Matrix4f(var4.last().pose()));

         while (var7.size() > 14) {
            var7.removeLast();
         }
      } else {
         var7.clear();
      }
   }

   private void renderHandOutline(ItemStackRenderState var1, ItemDisplayContext var2, PoseStack var3) {
      if (pp.b()) {
         if (!var1.isEmpty()) {
            boolean var4 = var2.leftHand();
            SubmitNodeCollector var5 = null;
            ItemRenderStateAccessor var6 = (ItemRenderStateAccessor)var1;
            LayerRenderState[] var7 = var6.pulse$getLayers();
            int var8 = var6.pulse$getLayerCount();

            for (int var9 = 0; var9 < var8; var9++) {
               LayerRenderState var10 = var7[var9];
               if (var10 != null) {
                  LayerRenderStateAccessor var11 = (LayerRenderStateAccessor)var10;
                  ItemQuads var12 = var11.pulse$getQuads();
                  List var13 = var12 != null ? var12.all() : List.of();
                  if (!var13.isEmpty()) {
                     Map var14 = groupByAtlas(var13);
                     var3.pushPose();
                     applyLayerTransform(var11, var4, var3.last());

                     for (Entry var16 : var14.entrySet()) {
                        RenderType var17 = nV.b((Identifier)var16.getKey());
                        if (oP.b(var17.pipeline()) != null) {
                           if (var5 == null) {
                              var5 = pp.e();
                           }

                           List var18 = (List)var16.getValue();
                           var5.submitCustomGeometry(var3, var17, (var1x, var2x) -> {
                              QuadInstance var3x = new QuadInstance();

                              for (BakedQuad var5x : var18) {
                                 nS.a(var2x, var1x, var5x, var3x, 1.0F, 1.0F, 1.0F, 1.0F, 0, OverlayTexture.NO_OVERLAY);
                              }
                           });
                        }
                     }

                     var3.popPose();
                  }
               }
            }
         }
      }
   }

   private void renderHandTrailGhost(
      ItemStackRenderState var1, Matrix4f var2, boolean var3, SubmitNodeCollector var4, float var5, float var6, float var7, float var8
   ) {
      ItemRenderStateAccessor var9 = (ItemRenderStateAccessor)var1;
      LayerRenderState[] var10 = var9.pulse$getLayers();
      int var11 = var9.pulse$getLayerCount();
      PoseStack var12 = new PoseStack();
      var12.last().pose().set(var2);

      for (int var13 = 0; var13 < var11; var13++) {
         LayerRenderState var14 = var10[var13];
         if (var14 != null) {
            LayerRenderStateAccessor var15 = (LayerRenderStateAccessor)var14;
            ItemQuads var16 = var15.pulse$getQuads();
            List var17 = var16 != null ? var16.all() : List.of();
            if (!var17.isEmpty()) {
               Map var18 = groupByAtlas(var17);
               var12.pushPose();
               applyLayerTransform(var15, var3, var12.last());
               float var19 = var8;

               for (Entry var21 : var18.entrySet()) {
                  RenderType var22 = nV.a((Identifier)var21.getKey());
                  if (oP.b(var22.pipeline()) != null) {
                     List var23 = (List)var21.getValue();
                     var4.submitCustomGeometry(var12, var22, (var5x, var6x) -> {
                        QuadInstance var7x = new QuadInstance();

                        for (BakedQuad var9x : var23) {
                           nS.a(var6x, var5x, var9x, var7x, var5, var6, var7, var19, 0, OverlayTexture.NO_OVERLAY);
                        }
                     });
                  }
               }

               var12.popPose();
            }
         }
      }
   }

   private static Map<Identifier, List<BakedQuad>> groupByAtlas(List<BakedQuad> var0) {
      HashMap var1 = new HashMap();

      for (BakedQuad var3 : var0) {
         var1.computeIfAbsent(var3.materialInfo().sprite().atlasLocation(), var0x -> new ArrayList<>()).add(var3);
      }

      return var1;
   }

   private static void applyLayerTransform(LayerRenderStateAccessor var0, boolean var1, Pose var2) {
      ItemTransform var3 = var0.pulse$getTransform();
      if (var3 != null) {
         var3.apply(var1, var2);
      }

      Matrix4f var4 = var0.pulse$getLocalTransform();
      if (var4 != null) {
         var2.mulPose(var4);
      }
   }
}
