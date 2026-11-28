package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.kC;
import pulse.mA;
import pulse.oP;
import pulse.po;

@Mixin({PreparedRenderType.class})
public abstract class RenderLayerGlintMixin {
   @Shadow
   @Final
   private String name;
   @Unique
   private static boolean pulse$glintFailureLogged;
   @Unique
   private static GpuBufferSlice pulse$glintUniforms;
   @Unique
   private static CompiledRenderPipeline pulse$overlayPipeline;
   @Unique
   private static boolean pulse$replacedWithGlint;

   @ModifyVariable(
      method = {"draw(Lnet/minecraft/client/renderer/StagedVertexBuffer$ExecuteInfo;Lcom/mojang/renderpearl/api/commands/RenderPass;Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;)V"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private RenderPipeline pulse$prepareGlint(RenderPipeline var1) {
      pulse$glintUniforms = null;
      pulse$overlayPipeline = null;
      pulse$replacedWithGlint = false;
      mA var2 = kC.p;
      if (var2 != null && var2.l()) {
         po.a var3 = po.a(var1, this.name);
         if (var3 != null && var2.a(var3)) {
            try {
               RenderPipeline var4 = po.c(var1);
               CompiledRenderPipeline var5 = oP.b(var4);
               if (var5 == null) {
                  return var1;
               } else if (po.a(var1)) {
                  pulse$glintUniforms = po.a(var3, () -> var2.b(var3));
                  if (var2.p()) {
                     pulse$overlayPipeline = var5;
                     return var1;
                  } else {
                     pulse$replacedWithGlint = true;
                     return var4;
                  }
               } else {
                  RenderPipeline var6 = po.b(var1);
                  if (var6 == null) {
                     return var1;
                  } else {
                     RenderPipeline var7 = var2.p() ? var1 : var6;
                     if (var7 != var1 && oP.b(var7) == null) {
                        return var1;
                     } else {
                        pulse$glintUniforms = po.a(var3, () -> var2.b(var3));
                        pulse$overlayPipeline = var5;
                        return var7;
                     }
                  }
               }
            } catch (RuntimeException var8) {
               pulse$glintUniforms = null;
               pulse$overlayPipeline = null;
               pulse$replacedWithGlint = false;
               pulse$logFailure(var8);
               return var1;
            }
         } else {
            return var1;
         }
      } else {
         return var1;
      }
   }

   @Inject(
      method = {"draw(Lnet/minecraft/client/renderer/StagedVertexBuffer$ExecuteInfo;Lcom/mojang/renderpearl/api/commands/RenderPass;Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;bindDefaultUniforms(Lcom/mojang/renderpearl/api/commands/RenderPass;)V",
         shift = Shift.AFTER
      )}
   )
   private void pulse$glintUniforms(ExecuteInfo var1, RenderPass var2, RenderPipeline var3, CallbackInfo var4) {
      if (pulse$replacedWithGlint && pulse$glintUniforms != null) {
         var2.setUniform("PulseGlint", pulse$glintUniforms);
      }
   }

   @WrapOperation(
      method = {"draw(Lnet/minecraft/client/renderer/StagedVertexBuffer$ExecuteInfo;Lcom/mojang/renderpearl/api/commands/RenderPass;Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/api/commands/RenderPass;drawIndexed(IIIII)V"
      )}
   )
   private void pulse$overlayGlint(RenderPass var1, int var2, int var3, int var4, int var5, int var6, Operation<Void> var7) {
      var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
      GpuBufferSlice var8 = pulse$glintUniforms;
      CompiledRenderPipeline var9 = pulse$overlayPipeline;
      pulse$glintUniforms = null;
      pulse$overlayPipeline = null;
      pulse$replacedWithGlint = false;
      if (var8 != null && var9 != null) {
         try {
            var1.setPipeline(var9);
            var1.setUniform("PulseGlint", var8);
            var7.call(new Object[]{var1, var2, var3, var4, var5, var6});
         } catch (RuntimeException var11) {
            pulse$logFailure(var11);
         }
      }
   }

   @Unique
   private static void pulse$logFailure(RuntimeException var0) {
      if (!pulse$glintFailureLogged) {
         pulse$glintFailureLogged = true;
         LoggerFactory.getLogger("Pulse").error("Custom Enchant: блеск рисуется ванильным", var0);
      }
   }
}
