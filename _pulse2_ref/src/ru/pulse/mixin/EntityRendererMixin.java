package ru.pulse.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.nL;
import pulse.nu;
import pulse.pg;
import pulse.rf;
import pulse.sk;

@Environment(EnvType.CLIENT)
@Mixin({AvatarRenderer.class})
public abstract class EntityRendererMixin {
   @Unique
   private static final int PULSE$ICON_SIZE = 8;
   @Unique
   private static final float PULSE$ICON_GAP = 0.5F;
   @Unique
   private static final String PULSE$LABEL_PADDING = "   ";
   @Unique
   private static final float PULSE$SECOND_LABEL_OFFSET = 0.25875F;
   @Unique
   private static final float PULSE$BUBBLE_GAP = 9.0F;
   @Unique
   private static final float PULSE$BUBBLE_SCALE = 0.72F;
   @Unique
   private static final float PULSE$MIN_VISIBLE_ALPHA = 0.06F;
   @Unique
   private static final float PULSE$BUBBLE_ICON_SIZE = 12.0F;
   @Unique
   private static final float PULSE$BUBBLE_ICON_GAP = 5.0F;

   @Inject(
      method = {"submitNameDisplay(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At("HEAD")}
   )
   private void pulse$renderModUserIcon(AvatarRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      if (rf.d().c()) {
         if (var1.nameTag != null && var1.nameTagAttachment != null) {
            String var6 = nu.a(var1.nameTag.getString());
            if (var6 != null) {
               if (rf.d().a(var6)) {
                  Component var7 = var1.nameTag;
                  var1.nameTag = Component.literal("   ").append(var7);
                  int var8 = Minecraft.getInstance().font.width(var1.nameTag);
                  float var9 = -var8 / 2.0F + 0.5F;
                  float var10 = (var1.showExtraEars ? -10.0F : 0.0F) + 0.5F;
                  var2.pushPose();
                  if (var1.scoreText != null) {
                     var2.translate(0.0F, 0.25875F, 0.0F);
                  }

                  var2.translate(var1.nameTagAttachment.x, var1.nameTagAttachment.y + 0.5, var1.nameTagAttachment.z);
                  var2.rotate(var4.orientation);
                  var2.scale(0.025F, -0.025F, 0.025F);
                  Identifier var11 = sk.a(rf.d().c(var6) == 1 ? "logo_free" : "logo");
                  var3.submitCustomGeometry(
                     var2, pg.a(var11, false, !var1.isDiscrete), (var3x, var4x) -> this.pulse$emitIconQuad(var3x.pose(), var4x, var9, var10)
                  );
                  var2.popPose();
               }
            }
         }
      }
   }

   @Inject(
      method = {"submitNameDisplay(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At("HEAD")}
   )
   private void pulse$renderPhraseBubble(AvatarRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      if (nL.a().f()) {
         if (var1.nameTag != null && var1.nameTagAttachment != null) {
            String var6 = nu.a(var1.nameTag.getString());
            if (var6 != null) {
               nL.a var7 = nL.a().a(var6);
               if (var7 != null) {
                  float var8 = var7.c();
                  if (!(var8 <= 0.06F)) {
                     Font var9 = Minecraft.getInstance().font;
                     MutableComponent var10 = Component.literal(var7.d());
                     float var11 = var9.width(var10);
                     float var12 = 9.0F;
                     float var13 = Math.max(var12, 12.0F);
                     float var14 = 17.0F + var11;
                     var2.pushPose();
                     var2.translate(var1.nameTagAttachment.x, var1.nameTagAttachment.y + 0.5, var1.nameTagAttachment.z);
                     var2.rotate(var4.orientation);
                     var2.scale(0.025F, -0.025F, 0.025F);
                     var2.scale(0.72F, 0.72F, 1.0F);
                     float var15 = -12.499999F;
                     float var16 = var15 - var13;
                     float var17 = -var14 / 2.0F;
                     float var18 = var16 + (var13 - 12.0F) / 2.0F;
                     int var19 = (int)(255.0F * var8) << 24 | 16777215;
                     var3.submitText(
                        var2,
                        var17 + 12.0F + 5.0F,
                        var16 + (var13 - var12) / 2.0F,
                        var10.getVisualOrderText(),
                        true,
                        DisplayMode.NORMAL,
                        var1.lightCoords,
                        var19,
                        0,
                        0
                     );
                     Identifier var20 = sk.a("speaker");
                     var3.submitCustomGeometry(
                        var2, pg.a(var20, false, !var1.isDiscrete), (var4x, var5x) -> this.pulse$emitBubbleIconQuad(var4x.pose(), var5x, var17, var18, var8)
                     );
                     var2.popPose();
                  }
               }
            }
         }
      }
   }

   @Unique
   private void pulse$emitBubbleIconQuad(Matrix4f var1, VertexConsumer var2, float var3, float var4, float var5) {
      int var6 = (int)(255.0F * var5);
      float var7 = var3 + 12.0F;
      float var8 = var4 + 12.0F;
      var2.addVertex(var1, var3, var4, 0.0F).setUv(0.0F, 0.0F).setColor(255, 255, 255, var6);
      var2.addVertex(var1, var3, var8, 0.0F).setUv(0.0F, 1.0F).setColor(255, 255, 255, var6);
      var2.addVertex(var1, var7, var8, 0.0F).setUv(1.0F, 1.0F).setColor(255, 255, 255, var6);
      var2.addVertex(var1, var7, var4, 0.0F).setUv(1.0F, 0.0F).setColor(255, 255, 255, var6);
   }

   @Unique
   private void pulse$emitIconQuad(Matrix4f var1, VertexConsumer var2, float var3, float var4) {
      float var5 = var3 + 8.0F;
      float var6 = var4 + 8.0F;
      var2.addVertex(var1, var3, var4, 0.0F).setUv(0.0F, 0.0F).setColor(255, 255, 255, 255);
      var2.addVertex(var1, var3, var6, 0.0F).setUv(0.0F, 1.0F).setColor(255, 255, 255, 255);
      var2.addVertex(var1, var5, var6, 0.0F).setUv(1.0F, 1.0F).setColor(255, 255, 255, 255);
      var2.addVertex(var1, var5, var4, 0.0F).setUv(1.0F, 0.0F).setColor(255, 255, 255, 255);
   }
}
