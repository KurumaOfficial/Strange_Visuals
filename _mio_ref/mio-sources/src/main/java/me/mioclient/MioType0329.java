package me.mioclient;

import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.function.Consumer;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.SamplerCache;
import net.minecraft.util.crash.CrashException;

public class MioType0329 extends MioType1458 {
   private static AmbienceModule ambience;

   public MioType0329() {
      super(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getFramebuffer());
short var10000 = -27262;
      
      String var10 = recoveredText$0();
      String var10001 = recoveredText$1();
      String[] var5 = new String[]{recoveredText$2(), recoveredText$3()};
      Object var4 = null;
      String var3 = var10001;
      String var2 = var10;
      MioType0600 var1 = MioType0600.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var2, var3, (BlendFunction)var4, var5
      );
      MioType0329.MioType0330 var7 = new MioType0329.MioType0330(
         var1, false, MioType1010.m$$ho5odzwcjYWHGhAoqmdAhe5oQ639MGfArysesHJEqwJIR1ycyfMJfS3FEzLqavXiYFCIi14mgl6QatprqoFBwxoCxepAMMa5G
      );
      MioType0329 var6 = this;
      var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7);
      MioType0329.MioType0330 var9 = new MioType0329.MioType0330(
         var1, true, MioType1010.m$$8bQKA5It4UctDUlrWqVL8QtYMPwg4qRTybN0DcsJZph2PArR2vSygRgSFFEpqjCHoQsEsDK5ltEzzMUr0SzHVN7zhCgzNIyKR
      );
      MioType0329 var8 = this;
      var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9);
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "base.vert";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "multi/dof.frag";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "DepthSampler";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "u_Texture";
   }

   public static class MioType0330 extends MioType1726 {
      private final int m$$G0IJzDTAHFoH5OSFZH5bam4cDYH9vEIqlV5yfkYXhAgvioVT2DVqlJKDQjWKlQh5roxyXaFz89zKAXZCfVVwiYh3VTdaK4zCZ;
      private final int m$$VhugoKOMsWNmh8AWMmAlO1IBGFprjmkl4KoDh5Pb7YsvyF4NDajNhHbiNe8INVU0qmiez5VQ0PWO3Z0c5D0ZDa6nUZtbUayNE;
      private static final String d = "DepthSampler";

      public MioType0330(MioType0600 var1, boolean var2, Framebuffer var3) {
         super(var1, var3);
         this.m$$G0IJzDTAHFoH5OSFZH5bam4cDYH9vEIqlV5yfkYXhAgvioVT2DVqlJKDQjWKlQh5roxyXaFz89zKAXZCfVVwiYh3VTdaK4zCZ = var2 ? 1 : 0;
         this.m$$VhugoKOMsWNmh8AWMmAlO1IBGFprjmkl4KoDh5Pb7YsvyF4NDajNhHbiNe8INVU0qmiez5VQ0PWO3Z0c5D0ZDa6nUZtbUayNE = var2 ? 0 : 1;
      }

      @Override
      public void m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw() {
         super.m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw();
         MioType0476 var10000 = this.m$$wGcCXivZ1GImnSsrlfFjSNiRCZHcmgx8WE82BbCu5S0Le5KPPu8dS258DTUN5S200oDdXUCH9XuklfwmMRJ3IMB0ehtHWHkK6;
         String var10001 = d;
         AmbienceModule var10002 = (AmbienceModule)NativeBridge.module(AmbienceModule.class);
         int var2 = -536953614;
         AmbienceModule var1 = var10002;
         Framebuffer var3 = var1.m$$1o9NdsBsriCqwkhvW8zhKSLS8NKlU3pZC6xq9jh6iUlgHWBtEc4wRIqnH9kRfMLK2PnPbZ0J9AfsOxqwPenJGeFBiYuLrwH5V(var2);
         GpuTextureView var15 = var3.getDepthAttachmentView();
         SamplerCache var10003 = RenderSystem.getSamplerCache();
         FilterMode var5 = FilterMode.NEAREST;
         SamplerCache var4 = var10003;
         GpuSampler var9 = var4.get(var5);
         GpuTextureView var8 = var15;
         String var7 = var10001;
         MioType0476 var6 = var10000;
         var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8, var9);
         var10000 = this.m$$wGcCXivZ1GImnSsrlfFjSNiRCZHcmgx8WE82BbCu5S0Le5KPPu8dS258DTUN5S200oDdXUCH9XuklfwmMRJ3IMB0ehtHWHkK6;
         Consumer<Std140Builder> var14 = var1x -> {
            float var10001x = this.m$$G0IJzDTAHFoH5OSFZH5bam4cDYH9vEIqlV5yfkYXhAgvioVT2DVqlJKDQjWKlQh5roxyXaFz89zKAXZCfVVwiYh3VTdaK4zCZ;
            float var4x = this.m$$VhugoKOMsWNmh8AWMmAlO1IBGFprjmkl4KoDh5Pb7YsvyF4NDajNhHbiNe8INVU0qmiez5VQ0PWO3Z0c5D0ZDa6nUZtbUayNE;
            float var3x = var10001x;
            Std140Builder var2x = var1x;
            Std140Builder var10000x = var2x.putVec2(var3x, var4x);
            int var5x = 1065319662;
            float var7x = 0.998F;
            Std140Builder var6x = var10000x;
            var10000x = var6x.putFloat(var7x);
            MioType0042 var8x = ((AmbienceModule)NativeBridge.module(AmbienceModule.class)).m$$9SDTC7p08zel6lOXaQeyXR73cVQnpXwZnZpFYIQ3rGUtgINbkYPBRz4esfaI4tVNeDrB48yHOIUd7X4RxW2HcB5J3P39jQ788;
            Float var9x = (Float)var8x.getValue();
            var10001x = var9x;
            int var10x = 1092616192;
            float var12x = var10001x * 10.0F;
            Std140Builder var11x = var10000x;
            var11x.putFloat(var12x);
         };
         int var12 = 1193765516;
         Consumer<Std140Builder> lambdaLocal11 = var14;
         MioType0476 var10 = var10000;
         var10.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(lambdaLocal11, var12);
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
