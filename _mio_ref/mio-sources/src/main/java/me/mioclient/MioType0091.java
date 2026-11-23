package me.mioclient;

import com.mojang.blaze3d.pipeline.CompiledRenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.OptionalInt;
import java.util.function.Supplier;
import net.minecraft.client.gl.Framebuffer;

public final class MioType0091 {
   private static final String a = "mio_\u0001";

   private MioType0091() {
      throw new AssertionError();
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      String var0, MioType0600 var1, MioType0476 var2, Framebuffer var3
   ) {
      int var8 = 1956871205;
      MioType0600 var7 = var1;
      CompiledRenderPipeline var9 = var7.compiled(var8);
      if (var9.isValid()) {
         Framebuffer var11 = var3;
         MioType0476 var10 = var2;
         var10.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var11);
         GpuDevice var12 = RenderSystem.getDevice();
         CommandEncoder var10000 = var12.createCommandEncoder();
         Supplier<String> var10001 = () -> new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(a);
         Framebuffer var13 = var3;
         GpuTextureView var10002 = var13.getColorAttachmentView();
         OptionalInt var17 = OptionalInt.empty();
         GpuTextureView var16 = var10002;
         Supplier<String> lambdaLocal15 = var10001;
         CommandEncoder var14 = var10000;
         RenderPass var4 = var14.createRenderPass(lambdaLocal15, var16, var17);

         try {
            int var19 = 1736807645;
            MioType0600 var18 = var1;
            RenderPipeline var21 = var18.pipeline(var19);
            RenderPass var20 = var4;
            var20.setPipeline(var21);
            int var24 = -1861104453;
            RenderPass var23 = var4;
            MioType0476 var22 = var2;
            var22.bind(var23, var24);
            byte var27 = 3;
            byte var26 = 0;
            RenderPass var25 = var4;
            var25.draw(var26, var27);
         } catch (Throwable var33) {
            if (var4 != null) {
               try {
                  RenderPass var29 = var4;
                  var29.close();
               } catch (Throwable var32) {
                  var33.addSuppressed(var32);
               }
            }

            throw var33;
         }

         if (var4 != null) {
            RenderPass var28 = var4;
            var28.close();
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }
}
