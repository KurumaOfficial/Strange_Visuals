package me.mioclient;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.client.gl.ScissorState;
import org.joml.Vector4d;
import org.joml.Vector4i;

public final class MioType1636 implements MioContract1416 {
   private static final Deque m$$fBAx7JpE9xLgisfNqmhPcuezGMDKUpKCaCEtWpRhwRamKESQVMuEgwH5rMlenuD7wncagl41NraqdSnCnkpv837ftJxoDnyqs = new ArrayDeque();
   private static int protectionSeed;

   private MioType1636() {
   }

   public static void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
      int var0, int var1, int var2, int var3
   ) {
      MioType1636.MioType1637 var4 = MioType1636.MioType1637.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
         var0, var1, var2, var3
      );
      Vector4i var5 = var4.b();
      m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var5.x, var5.y, var5.z, var5.w);
      m$$fBAx7JpE9xLgisfNqmhPcuezGMDKUpKCaCEtWpRhwRamKESQVMuEgwH5rMlenuD7wncagl41NraqdSnCnkpv837ftJxoDnyqs.addLast(var4);
   }

   public static void m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
      int var0, int var1, int var2, int var3
   ) {
      MioType1636.MioType1637 var4 = (MioType1636.MioType1637)m$$fBAx7JpE9xLgisfNqmhPcuezGMDKUpKCaCEtWpRhwRamKESQVMuEgwH5rMlenuD7wncagl41NraqdSnCnkpv837ftJxoDnyqs.getLast();
      if (var4 != null) {
         Vector4i var5 = var4.a();
         int var6 = Math.max(var5.x, var0);
         int var7 = Math.max(var5.y, var1);
         int var8 = Math.min(var5.x + var5.z, var0 + var2) - var6;
         int var9 = Math.min(var5.y + var5.w, var1 + var3) - var7;
         m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var6, var7, var8, var9);
      } else {
         m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var0, var1, var2, var3);
      }
   }

   public static void m$$u3oNiiYo1UunB9vBY6XHFmZT8RcQ1bPnFA59U0IqEVoG4sDVFePecTU21zpWNJxlnGmjsND7NZd7bfCGw80aA2fuwgmfEM1F0() {
      m$$eGnewnPFvZbVOmeBwASxmFXOxwM9ZtFG8vB4uEAjlJoepbv0DbzGT1WMvWSLgPlx6UeCHBMOywYuvOC2M3jQhyNoFFj4kjbow().disable();
      m$$fBAx7JpE9xLgisfNqmhPcuezGMDKUpKCaCEtWpRhwRamKESQVMuEgwH5rMlenuD7wncagl41NraqdSnCnkpv837ftJxoDnyqs.removeLast();
      if (!m$$fBAx7JpE9xLgisfNqmhPcuezGMDKUpKCaCEtWpRhwRamKESQVMuEgwH5rMlenuD7wncagl41NraqdSnCnkpv837ftJxoDnyqs.isEmpty()) {
         MioType1636.MioType1637 var0 = (MioType1636.MioType1637)m$$fBAx7JpE9xLgisfNqmhPcuezGMDKUpKCaCEtWpRhwRamKESQVMuEgwH5rMlenuD7wncagl41NraqdSnCnkpv837ftJxoDnyqs.getLast();
         Vector4i var1 = var0.b();
         m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var1.x, var1.y, var1.z, var1.w);
      }
   }

   public static void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
      int var0, int var1, int var2, int var3
   ) {
      m$$eGnewnPFvZbVOmeBwASxmFXOxwM9ZtFG8vB4uEAjlJoepbv0DbzGT1WMvWSLgPlx6UeCHBMOywYuvOC2M3jQhyNoFFj4kjbow()
         .enable(var0, var1, Math.max(var2, 0), Math.max(var3, 0));
   }

   private static ScissorState m$$eGnewnPFvZbVOmeBwASxmFXOxwM9ZtFG8vB4uEAjlJoepbv0DbzGT1WMvWSLgPlx6UeCHBMOywYuvOC2M3jQhyNoFFj4kjbow() {
      return RenderSystem.getScissorStateForRenderTypeDraws();
   }

   record MioType1637(Vector4i a, Vector4i b) {
      private static final Vector4d m$$FhEwLfIMmce2m5h6RpVOv81IaLhKbjDOay209Be7QBWCo2t8VtnScVMkuSJMsXnVktpNQnXMxx0ERq3B8zkFU1EW4xJ03ywww = new Vector4d();
      private static int protectionSeed;

      public static MioType1636.MioType1637 m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
         int var0, int var1, int var2, int var3
      ) {
         double var4 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
               .getWindow()
               .getScaleFactor()
            * MioType0375.m$$0g7YwCZd4E77J44KuPc1AFvTFQkSIKkqcsjA1fhmJotUKi6ZtNvzRBbc50Z0lkW7DEgSQaN1Gg5TlBXcIauXLTlU9bggoIYiQ(-1934253305);
         float var6 = (float)(
            MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                  .getWindow()
                  .getFramebufferHeight()
               / var4
         );
         m$$FhEwLfIMmce2m5h6RpVOv81IaLhKbjDOay209Be7QBWCo2t8VtnScVMkuSJMsXnVktpNQnXMxx0ERq3B8zkFU1EW4xJ03ywww.set(var0, var6 - var1 - var3, var2, var3)
            .mul(var4)
            .sub(0.0, 0.0, 0.0, 1.0);
         Vector4i var7 = new Vector4i(var0, var1, var2, var3);
         Vector4i var8 = new Vector4i(m$$FhEwLfIMmce2m5h6RpVOv81IaLhKbjDOay209Be7QBWCo2t8VtnScVMkuSJMsXnVktpNQnXMxx0ERq3B8zkFU1EW4xJ03ywww, 0);
         return new MioType1636.MioType1637(var7, var8);
      }
   }
}
