package ru.pulse.mixin.optimization.sign;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.blockentity.AbstractSignRenderer;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.level.block.entity.SignText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.nE;

@Mixin({AbstractSignRenderer.class})
public abstract class SignRendererOptMixin {
   @WrapOperation(
      method = {"submitSignText(Lnet/minecraft/client/renderer/blockentity/state/SignRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/world/level/block/entity/SignText;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/Font;width(Lnet/minecraft/util/FormattedCharSequence;)I"
      )}
   )
   private int pulse$cachedWidth(Font var1, FormattedCharSequence var2, Operation<Integer> var3, @Local(argsOnly = true) SignText var4) {
      nE var5 = (nE)var4;
      int var6 = var5.pulse$width(var2);
      if (var6 < 0) {
         var6 = (Integer)var3.call(new Object[]{var1, var2});
         var5.pulse$width(var2, var6);
      }

      return var6;
   }
}
