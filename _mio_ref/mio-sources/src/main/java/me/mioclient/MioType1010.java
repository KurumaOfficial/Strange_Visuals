package me.mioclient;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;

public final class MioType1010 implements MioContract1416 {
   public static final Framebuffer m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r = MioType0751.m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(
      "mio_blur"
   );
   public static final Framebuffer m$$8bQKA5It4UctDUlrWqVL8QtYMPwg4qRTybN0DcsJZph2PArR2vSygRgSFFEpqjCHoQsEsDK5ltEzzMUr0SzHVN7zhCgzNIyKR = MioType0751.m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(
      "mio_blur_horizontal"
   );
   public static final Framebuffer m$$ho5odzwcjYWHGhAoqmdAhe5oQ639MGfArysesHJEqwJIR1ycyfMJfS3FEzLqavXiYFCIi14mgl6QatprqoFBwxoCxepAMMa5G = MioType0751.m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(
      "mio_blur_vertical"
   );
   private static float m$$i7xO2dgT50KRuwyuOOgjw9vEQnTNThd4noLsaTf2DnJ841OxHaPb7te4d7AHKnSonH56b0oCXpa2XvntOPD5EmA66z0ps9CJI;
   private static float m$$T9rda2waOEvCDeZRFk7shI2RkIpjkaHpvm5ICMEzgIWBR39KHmiB4DG75se4ZxR4p3jevv74Bz4SOjRNP62hybqza2dx8Vqh2;
   private static float m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k;
   private static float m$$2hOLnf83cHHK2hPKcfLDLBn9dbj1GCLaXzsm0bKaN9ccI8r7uUZitMs4dBGvwX24vwwlBqXgjpb7y9FbQtVIV9L2M3eqefgGc;
   private static int protectionSeed;

   public static void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
      float var0, float var1, float var2, float var3
   ) {
      m$$i7xO2dgT50KRuwyuOOgjw9vEQnTNThd4noLsaTf2DnJ841OxHaPb7te4d7AHKnSonH56b0oCXpa2XvntOPD5EmA66z0ps9CJI = var0;
      m$$T9rda2waOEvCDeZRFk7shI2RkIpjkaHpvm5ICMEzgIWBR39KHmiB4DG75se4ZxR4p3jevv74Bz4SOjRNP62hybqza2dx8Vqh2 = var1;
      m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k = var2;
      m$$2hOLnf83cHHK2hPKcfLDLBn9dbj1GCLaXzsm0bKaN9ccI8r7uUZitMs4dBGvwX24vwwlBqXgjpb7y9FbQtVIV9L2M3eqefgGc = var3;
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Runnable var0, float var1) {
      m$$i7xO2dgT50KRuwyuOOgjw9vEQnTNThd4noLsaTf2DnJ841OxHaPb7te4d7AHKnSonH56b0oCXpa2XvntOPD5EmA66z0ps9CJI = var1;
      m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var0);
      m$$kfRAF9Ou0CAfZton5JWmLOyhJeKUK5IDJ2mvYR4SJsbk9b27WyVNTIYiXU0T9KOy75lz8KaF0cRqVuv3ZHyawIM3e5g28AP06("blur_mask");
   }

   public static void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(Runnable var0) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, Color.white);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Runnable var0, Color var1) {
      RenderSystem.assertOnRenderThread();
      Framebuffer var2 = MinecraftClient.getInstance().getFramebuffer();
      if (var0 != null) {
         MioType0910.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r, var1
         );
         MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r
         );
         MioType0590.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
            m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r
         );
         var0.run();
         MioType0590.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var2);
      }
   }

   public static void m$$kfRAF9Ou0CAfZton5JWmLOyhJeKUK5IDJ2mvYR4SJsbk9b27WyVNTIYiXU0T9KOy75lz8KaF0cRqVuv3ZHyawIM3e5g28AP06(String var0) {
      MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, () -> {});
   }

   public static float m$$s6r7q04v2ZIwNM25Wn9lm5zYlgMdcfl5FW3lpxXmzxCwuFBRyLmwhJfOQFUs2znX0N8budNKL78OXWiojpbnfmN1akL7oH2zQ() {
      return m$$i7xO2dgT50KRuwyuOOgjw9vEQnTNThd4noLsaTf2DnJ841OxHaPb7te4d7AHKnSonH56b0oCXpa2XvntOPD5EmA66z0ps9CJI;
   }

   public static float m$$5U3tzBO6j1i3C5C1ipGNLuSSpNSOdShFodciANImdP5beGeJo4RgpDj3YdAHRUdz6TG1MNMioeJEEGyXTNDoWjfrDQgurW5R2() {
      return m$$T9rda2waOEvCDeZRFk7shI2RkIpjkaHpvm5ICMEzgIWBR39KHmiB4DG75se4ZxR4p3jevv74Bz4SOjRNP62hybqza2dx8Vqh2;
   }

   public static float m$$yRUypPeKV00Dnh4Q6gXFGAQr1P2DL190kRwNL2BgmSWk3oCZBZwxDYbomd5ZmFu0l2vYaZ9T4vQg8bXJK63llXggLYTEvFK9z() {
      return m$$2hOLnf83cHHK2hPKcfLDLBn9dbj1GCLaXzsm0bKaN9ccI8r7uUZitMs4dBGvwX24vwwlBqXgjpb7y9FbQtVIV9L2M3eqefgGc;
   }

   public static float m$$c7DKi4ssN9GLlTDlP9NpyF3LZAmuWYnEEtoYKKz30zGbqvGxnYvBRLnitgTIoLbVai7dDSfADsHSwHHV3od3gp7r79sPD08zl() {
      return m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k;
   }
}
