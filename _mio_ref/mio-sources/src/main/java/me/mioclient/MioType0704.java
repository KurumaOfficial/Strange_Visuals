package me.mioclient;

import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import java.util.function.Consumer;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.util.crash.CrashException;

public class MioType0704 extends MioType1458 {
   public MioType0704() {
      super(MioType1010.m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r);
short var10000 = -14605;
      
      String var12 = recoveredText$0();
      String var10001 = recoveredText$1();
      String[] var5 = new String[]{recoveredText$2()};
      Object var4 = null;
      String var3 = var10001;
      String var2 = var12;
      MioType0600 var1 = MioType0600.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var2, var3, (BlendFunction)var4, var5
      );
      MioType0704.MioType0705 var7 = new MioType0704.MioType0705(
         var1, true, MioType1010.m$$8bQKA5It4UctDUlrWqVL8QtYMPwg4qRTybN0DcsJZph2PArR2vSygRgSFFEpqjCHoQsEsDK5ltEzzMUr0SzHVN7zhCgzNIyKR
      );
      MioType0704 var6 = this;
      var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7);
      MioType0704.MioType0705 var9 = new MioType0704.MioType0705(
         var1, false, MioType1010.m$$ho5odzwcjYWHGhAoqmdAhe5oQ639MGfArysesHJEqwJIR1ycyfMJfS3FEzLqavXiYFCIi14mgl6QatprqoFBwxoCxepAMMa5G
      );
      MioType0704 var8 = this;
      var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9);
      int var11 = -407808596;
      MioType0704 var10 = this;
      var10.m$$trgu8e2zje34wO7Jnju9WR0uPxWG7CsODwivFaHrBkD31w6bpMw5yd3MEAsXNZZmyvOBJmXH1XNRQrKbQCqZlw2I3D1y5qbvZ(var11);
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "base.vert";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "multi/bloom_mask.frag";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "u_Texture";
   }

   public static class MioType0705 extends MioType1726 {
      private final int m$$rbCaHm2HfGYptv826vEevcFqxUrnzsbiGGijKruO1DFzyGs6r0mkgF4m7ZDuYSGrAbwJZG9iG2bEI0yZMFF5qtereMnF3MqHb;
      private final int m$$V2eNWiWYTj0bl5t9CUMuYnOsreh7CO4QJYrVrrJ1cjfGeccJCRDoFjYkfIk7uF9FvIhyDdg4vwvz57a8ZcpM5IDau8VyRvSuP;

      public MioType0705(MioType0600 var1, boolean var2, Framebuffer var3) {
         super(var1, var3);
         this.m$$rbCaHm2HfGYptv826vEevcFqxUrnzsbiGGijKruO1DFzyGs6r0mkgF4m7ZDuYSGrAbwJZG9iG2bEI0yZMFF5qtereMnF3MqHb = var2 ? 1 : 0;
         this.m$$V2eNWiWYTj0bl5t9CUMuYnOsreh7CO4QJYrVrrJ1cjfGeccJCRDoFjYkfIk7uF9FvIhyDdg4vwvz57a8ZcpM5IDau8VyRvSuP = var2 ? 0 : 1;
      }

      @Override
      public void m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw() {
         super.m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw();
         MioType0476 var10000 = this.m$$wGcCXivZ1GImnSsrlfFjSNiRCZHcmgx8WE82BbCu5S0Le5KPPu8dS258DTUN5S200oDdXUCH9XuklfwmMRJ3IMB0ehtHWHkK6;
         Consumer<Std140Builder> var10001 = var1x -> {
            float var10001x = this.m$$rbCaHm2HfGYptv826vEevcFqxUrnzsbiGGijKruO1DFzyGs6r0mkgF4m7ZDuYSGrAbwJZG9iG2bEI0yZMFF5qtereMnF3MqHb;
            float var4 = this.m$$V2eNWiWYTj0bl5t9CUMuYnOsreh7CO4QJYrVrrJ1cjfGeccJCRDoFjYkfIk7uF9FvIhyDdg4vwvz57a8ZcpM5IDau8VyRvSuP;
            float var3x = var10001x;
            Std140Builder var2x = var1x;
            Std140Builder var10000x = var2x.putVec2(var3x, var4);
            float var6 = MioType1010.m$$s6r7q04v2ZIwNM25Wn9lm5zYlgMdcfl5FW3lpxXmzxCwuFBRyLmwhJfOQFUs2znX0N8budNKL78OXWiojpbnfmN1akL7oH2zQ();
            Std140Builder var5 = var10000x;
            var10000x = var5.putFloat(var6);
            var10001x = MioType1010.m$$s6r7q04v2ZIwNM25Wn9lm5zYlgMdcfl5FW3lpxXmzxCwuFBRyLmwhJfOQFUs2znX0N8budNKL78OXWiojpbnfmN1akL7oH2zQ();
            int var7 = 1056964608;
            float var9 = var10001x * 0.5F;
            Std140Builder var8 = var10000x;
            var10000x = var8.putFloat(var9);
            float var11 = MioType1010.m$$5U3tzBO6j1i3C5C1ipGNLuSSpNSOdShFodciANImdP5beGeJo4RgpDj3YdAHRUdz6TG1MNMioeJEEGyXTNDoWjfrDQgurW5R2();
            Std140Builder var10 = var10000x;
            var10000x = var10.putFloat(var11);
            float var13 = MioType1010.m$$yRUypPeKV00Dnh4Q6gXFGAQr1P2DL190kRwNL2BgmSWk3oCZBZwxDYbomd5ZmFu0l2vYaZ9T4vQg8bXJK63llXggLYTEvFK9z();
            Std140Builder var12 = var10000x;
            var10000x = var12.putFloat(var13);
            float var15 = MioType1010.m$$c7DKi4ssN9GLlTDlP9NpyF3LZAmuWYnEEtoYKKz30zGbqvGxnYvBRLnitgTIoLbVai7dDSfADsHSwHHV3od3gp7r79sPD08zl();
            Std140Builder var14 = var10000x;
            var14.putFloat(var15);
         };
         int var3 = 1193765516;
         Consumer<Std140Builder> lambdaLocal2 = var10001;
         MioType0476 var1 = var10000;
         var1.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(lambdaLocal2, var3);
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
