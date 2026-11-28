package ru.pulse.mixin.optimization.skin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.UvMapping;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.nF;
import pulse.nw;
import pulse.qn;

@Mixin({LivingEntityRenderer.class})
public class LivingEntityRendererSkinMixin {
   @WrapOperation(
      method = {"submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/UvMapping;I)V"
      )}
   )
   private void pulse$skinAtlas(
      SubmitNodeCollector var1,
      Model<?> var2,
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
      if (nw.f
         && var9 == null
         && var10 == 0
         && var5 != null
         && var3 instanceof AvatarRenderState var12
         && var1 == ((LevelRendererStorageAccessor)Minecraft.getInstance().levelRenderer).pulse$submitNodeStorage()
         && !qn.a((LivingEntityRenderState)var12)) {
         Identifier var13 = var12.skin.body().texturePath();
         if (var5 == RenderTypes.entityTranslucent(var13)) {
            TextureAtlasSprite var14 = nF.a(var13);
            if (var14 != null) {
               var11.call(new Object[]{var1, var2, var3, var4, RenderTypes.entityTranslucent(nF.a), var6, var7, var8, var14, var10});
               return;
            }
         }
      }

      var11.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10});
   }
}
