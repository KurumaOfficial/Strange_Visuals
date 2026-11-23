package me.mioclient;

import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import java.util.function.Consumer;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.util.crash.CrashException;

public class MioType1640 extends MioType1458 {
   public MioType1640() {
      super(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getFramebuffer());
short var10000 = 14119;
      
      String var10 = recoveredText$0();
      String var10001 = recoveredText$1();
      String[] var5 = new String[]{recoveredText$2(), recoveredText$3()};
      Object var4 = null;
      String var3 = var10001;
      String var2 = var10;
      MioType0600 var1 = MioType0600.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var2, var3, (BlendFunction)var4, var5
      );
      MioType1640.MioType1641 var7 = new MioType1640.MioType1641(
         var1, false, MioType1010.m$$ho5odzwcjYWHGhAoqmdAhe5oQ639MGfArysesHJEqwJIR1ycyfMJfS3FEzLqavXiYFCIi14mgl6QatprqoFBwxoCxepAMMa5G
      );
      MioType1640 var6 = this;
      var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7);
      MioType1640.MioType1641 var9 = new MioType1640.MioType1641(
         var1, true, MioType1010.m$$8bQKA5It4UctDUlrWqVL8QtYMPwg4qRTybN0DcsJZph2PArR2vSygRgSFFEpqjCHoQsEsDK5ltEzzMUr0SzHVN7zhCgzNIyKR
      );
      MioType1640 var8 = this;
      var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9);
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "base.vert";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "multi/blur_mask.frag";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "u_Texture";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "u_Mask";
   }

   public static class MioType1641 extends MioType1726 {
      private final int m$$cNXOGkv7PygHB9WVH9NsXcBVRKRHPcalUlG2qeRh2usr9k8bRoakD0RHqqQrLmGbaIcuwMSg3RbkWmnOOz1irGL8cQ9VG8IwB;
      private final int m$$ZLfLKwWmkLLMqJKBf7LaXR8o92z4ycWYmOwPCQlDeHe1EiSyep1hLPrebX5PF4VNTzBuBv1PupfdMOm0ER4nFYOIDVWp2sfvr;
      private static final String d = "u_Mask";

      public MioType1641(MioType0600 var1, boolean var2, Framebuffer var3) {
         super(var1, var3);
         this.m$$cNXOGkv7PygHB9WVH9NsXcBVRKRHPcalUlG2qeRh2usr9k8bRoakD0RHqqQrLmGbaIcuwMSg3RbkWmnOOz1irGL8cQ9VG8IwB = var2 ? 1 : 0;
         this.m$$ZLfLKwWmkLLMqJKBf7LaXR8o92z4ycWYmOwPCQlDeHe1EiSyep1hLPrebX5PF4VNTzBuBv1PupfdMOm0ER4nFYOIDVWp2sfvr = var2 ? 0 : 1;
      }

      @Override
      public void m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw() {
         super.m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw();
         Framebuffer var3 = MioType1010.m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r;
         String var2 = d;
         MioType0476 var1 = this.m$$wGcCXivZ1GImnSsrlfFjSNiRCZHcmgx8WE82BbCu5S0Le5KPPu8dS258DTUN5S200oDdXUCH9XuklfwmMRJ3IMB0ehtHWHkK6;
         var1.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2, var3);
         MioType0476 var10000 = this.m$$wGcCXivZ1GImnSsrlfFjSNiRCZHcmgx8WE82BbCu5S0Le5KPPu8dS258DTUN5S200oDdXUCH9XuklfwmMRJ3IMB0ehtHWHkK6;
         Consumer<Std140Builder> var10001 = var1x -> {
            float var10001x = this.m$$cNXOGkv7PygHB9WVH9NsXcBVRKRHPcalUlG2qeRh2usr9k8bRoakD0RHqqQrLmGbaIcuwMSg3RbkWmnOOz1irGL8cQ9VG8IwB;
            float var4x = this.m$$ZLfLKwWmkLLMqJKBf7LaXR8o92z4ycWYmOwPCQlDeHe1EiSyep1hLPrebX5PF4VNTzBuBv1PupfdMOm0ER4nFYOIDVWp2sfvr;
            float var3x = var10001x;
            Std140Builder var2x = var1x;
            Std140Builder var10000x = var2x.putVec2(var3x, var4x);
            float var6x = MioType1010.m$$s6r7q04v2ZIwNM25Wn9lm5zYlgMdcfl5FW3lpxXmzxCwuFBRyLmwhJfOQFUs2znX0N8budNKL78OXWiojpbnfmN1akL7oH2zQ();
            Std140Builder var5x = var10000x;
            var10000x = var5x.putFloat(var6x);
            int var7 = 1065353216;
            float var10002 = MioType1010.m$$s6r7q04v2ZIwNM25Wn9lm5zYlgMdcfl5FW3lpxXmzxCwuFBRyLmwhJfOQFUs2znX0N8budNKL78OXWiojpbnfmN1akL7oH2zQ();
            int var8 = 1069547520;
            float var10 = 1.0F + var10002 / 1.5F;
            Std140Builder var9 = var10000x;
            var9.putFloat(var10);
         };
         int var6 = 1193765516;
         Consumer<Std140Builder> lambdaLocal5 = var10001;
         MioType0476 var4 = var10000;
         var4.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(lambdaLocal5, var6);
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
